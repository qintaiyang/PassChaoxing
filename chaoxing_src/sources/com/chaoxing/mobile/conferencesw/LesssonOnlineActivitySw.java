package com.chaoxing.mobile.conferencesw;

import af.C0139f;
import android.R;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.viewpager.widget.ViewPager;
import ax.C2815a;
import bf.C2970w;
import bi.C2981f;
import bi.C2983h;
import com.airbnb.lottie.LottieAnimationView;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.libhtmleditor.manager.C7685b;
import com.chaoxing.library.app.DialogC8106g;
import com.chaoxing.library.app.InterfaceC8101b;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseActivity2;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttChatGroup;
import com.chaoxing.mobile.attachment.model.AttWebPage;
import com.chaoxing.mobile.chat.C8560b;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.manager.C8698c2;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.p217ui.ChattingFragment;
import com.chaoxing.mobile.chat.p217ui.CourseChatFragment;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.common.SelectPersonFragment;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.chaoxing.mobile.conferencesw.LiveCallApplyAdapter;
import com.chaoxing.mobile.conferencesw.barrage.LessonBarrageFragment;
import com.chaoxing.mobile.conferencesw.bean.ActiveLink;
import com.chaoxing.mobile.conferencesw.bean.ActiveLinkItem;
import com.chaoxing.mobile.conferencesw.bean.AgoraAudioVolumeInfo;
import com.chaoxing.mobile.conferencesw.bean.C11276b;
import com.chaoxing.mobile.conferencesw.bean.CourseTeacher;
import com.chaoxing.mobile.conferencesw.bean.CourseTeacherData;
import com.chaoxing.mobile.conferencesw.bean.HelpMessage;
import com.chaoxing.mobile.conferencesw.bean.LessonGroup;
import com.chaoxing.mobile.conferencesw.bean.LessonGroupData;
import com.chaoxing.mobile.conferencesw.bean.MeetAuth;
import com.chaoxing.mobile.conferencesw.bean.MeetClass;
import com.chaoxing.mobile.conferencesw.bean.MeetExtend;
import com.chaoxing.mobile.conferencesw.bean.MeetGroupInfo;
import com.chaoxing.mobile.conferencesw.bean.MeetGroupSetting;
import com.chaoxing.mobile.conferencesw.bean.MeetRecordData;
import com.chaoxing.mobile.conferencesw.bean.MeetRole;
import com.chaoxing.mobile.conferencesw.bean.MeetingBean;
import com.chaoxing.mobile.conferencesw.bean.RaiseHandsPerson;
import com.chaoxing.mobile.conferencesw.bean.RecordData;
import com.chaoxing.mobile.conferencesw.bean.TeacherBean;
import com.chaoxing.mobile.conferencesw.bean.TeacherPerson;
import com.chaoxing.mobile.conferencesw.bean.TokenInfo;
import com.chaoxing.mobile.conferencesw.layout.DialogC11328e;
import com.chaoxing.mobile.conferencesw.layout.DialogC11329f;
import com.chaoxing.mobile.conferencesw.layout.MeetingPageAdapter;
import com.chaoxing.mobile.conferencesw.view.C11415c;
import com.chaoxing.mobile.conferencesw.view.C11417e;
import com.chaoxing.mobile.conferencesw.view.HelpMessageItemView;
import com.chaoxing.mobile.conferencesw.view.HelpMessageView;
import com.chaoxing.mobile.conferencesw.view.LessonGroupView;
import com.chaoxing.mobile.conferencesw.view.LessonOnlineDialog;
import com.chaoxing.mobile.conferencesw.view.MainView;
import com.chaoxing.mobile.conferencesw.view.MeetMainView;
import com.chaoxing.mobile.conferencesw.view.MeetViewPager;
import com.chaoxing.mobile.conferencesw.view.MicStatusView;
import com.chaoxing.mobile.conferencesw.view.PwdEnterConfirmDialog;
import com.chaoxing.mobile.conferencesw.view.RaiseHandListView;
import com.chaoxing.mobile.course.bean.CourseInfo;
import com.chaoxing.mobile.course.persistence.C11559b;
import com.chaoxing.mobile.course.persistence.C11575f;
import com.chaoxing.mobile.fanya.p229ui.ClassTopicDiscussionActivity;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.p238ui.CreateNote4VideoFragment;
import com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18500d;
import com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18530k1;
import com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18574x;
import com.chaoxing.mobile.note.util.C18595m;
import com.chaoxing.mobile.note.util.C18599q;
import com.chaoxing.mobile.study.util.C22674c;
import com.chaoxing.mobile.util.C22794t;
import com.chaoxing.mobile.util.C22799v0;
import com.chaoxing.mobile.webapp.C23366y;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.jsprotocal.web.C23252g;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.InterfaceC24110v;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.chaoxing.study.contacts.manager.C24197p;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26103i;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.google.android.material.appbar.AppBarLayout;
import com.hyphenate.EMCallBack;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMGroup;
import com.hyphenate.exceptions.HyphenateException;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.rkcloud.conferenceengine.constants.RKConfErrorCode;
import com.rkcloud.data.AudioSpeakModel;
import com.umeng.analytics.pro.C30777bt;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import com.viewpagerindicator.CirclePageIndicator;
import de.C32518b;
import de.C32535s;
import eg.C32813c;
import eg.InterfaceC32814d;
import ga.C33328b;
import ie.C33960f;
import io.agora.rtc2.IRtcEngineEventHandler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.webrtc.EglRenderer;
import org.webrtc.SurfaceViewRenderer;
import p010a9.InterfaceC0113c;
import p045b9.C2929l;
import p045b9.InterfaceC2930m;
import p1063wv.C41243d;
import p1084xf.C41383b;
import p1084xf.C41387f;
import p1084xf.C41388g;
import p1084xf.C41392k;
import p1084xf.C41393l;
import p1084xf.C41394m;
import p1119yd.C41628a;
import p1155zf.InterfaceC41931a;
import p20.C38875b;
import p20.C38876c;
import p514df.C32586y;
import p548ek.C32825f;
import p571fa.HandlerC33023b;
import p693js.C35189c;
import p740le.C37446k;
import p921rh.C39569b;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import r40.InterfaceC39432g;
import wf.C41201c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class LesssonOnlineActivitySw extends BaseActivity2 implements InterfaceC2930m, LessonOnlineManager.InterfaceC10943b5, MeetingPageAdapter.InterfaceC11323e, ViewPager.OnPageChangeListener, LessonGroupView.InterfaceC11361a, HelpMessageItemView.InterfaceC11359a, LessonOnlineDialog.InterfaceC11366d, RaiseHandListView.InterfaceC11406e, C7685b.e {

    /* renamed from: F2 */
    public static final int f37552F2 = 1002;

    /* renamed from: G2 */
    public static final int f37553G2 = 1008;

    /* renamed from: H2 */
    public static final int f37554H2 = 1009;

    /* renamed from: I2 */
    public static final int f37555I2 = 1014;

    /* renamed from: J2 */
    public static final int f37556J2 = 1000;

    /* renamed from: K2 */
    public static final int f37557K2 = 300;

    /* renamed from: L2 */
    public static final String f37558L2 = "display_features";

    /* renamed from: M2 */
    public static final int f37559M2 = 5;

    /* renamed from: A */
    public RelativeLayout f37560A;

    /* renamed from: A1 */
    public TextView f37561A1;

    /* renamed from: B */
    public RelativeLayout f37563B;

    /* renamed from: B1 */
    public RaiseHandListView f37564B1;

    /* renamed from: B2 */
    public LessonBarrageFragment f37565B2;

    /* renamed from: C */
    public LinearLayout f37566C;

    /* renamed from: C0 */
    public RelativeLayout f37567C0;

    /* renamed from: C1 */
    public LinearLayout f37568C1;

    /* renamed from: C2 */
    public boolean f37569C2;

    /* renamed from: D */
    public LinearLayout f37570D;

    /* renamed from: D1 */
    public View f37571D1;

    /* renamed from: D2 */
    public boolean f37572D2;

    /* renamed from: E */
    public LinearLayout f37573E;

    /* renamed from: E1 */
    public RelativeLayout f37574E1;

    /* renamed from: F */
    public TextView f37576F;

    /* renamed from: F1 */
    public ImageView f37577F1;

    /* renamed from: G */
    public TextView f37578G;

    /* renamed from: H */
    public LinearLayout f37580H;

    /* renamed from: I */
    public LinearLayout f37582I;

    /* renamed from: J */
    public TextView f37584J;

    /* renamed from: K */
    public TextView f37586K;

    /* renamed from: K1 */
    public LinearLayout f37587K1;

    /* renamed from: L */
    public View f37588L;

    /* renamed from: L1 */
    public LinearLayout f37589L1;

    /* renamed from: M */
    public RelativeLayout f37590M;

    /* renamed from: M1 */
    public CreateNote4VideoFragment f37591M1;

    /* renamed from: N */
    public TextView f37592N;

    /* renamed from: N1 */
    public View f37593N1;

    /* renamed from: O */
    public RelativeLayout f37594O;

    /* renamed from: P */
    public LinearLayout f37596P;

    /* renamed from: P0 */
    public int f37597P0;

    /* renamed from: P1 */
    public ViewOnClickListenerC18530k1 f37598P1;

    /* renamed from: Q */
    public RelativeLayout f37599Q;

    /* renamed from: Q1 */
    public View f37600Q1;

    /* renamed from: R */
    public MeetViewPager f37601R;

    /* renamed from: R1 */
    public View f37602R1;

    /* renamed from: S1 */
    public TextView f37604S1;

    /* renamed from: T */
    public MeetingPageAdapter f37605T;

    /* renamed from: T1 */
    public TextView f37606T1;

    /* renamed from: U */
    public ImageView f37607U;

    /* renamed from: U1 */
    public FrameLayout f37608U1;

    /* renamed from: V */
    public CirclePageIndicator f37609V;

    /* renamed from: V1 */
    public RelativeLayout f37611V1;

    /* renamed from: W */
    public TextView f37612W;

    /* renamed from: W0 */
    public ImageView f37613W0;

    /* renamed from: W1 */
    public RelativeLayout f37614W1;

    /* renamed from: X */
    public LessonOnlineManager f37615X;

    /* renamed from: X0 */
    public ImageView f37616X0;

    /* renamed from: Y */
    public String f37618Y;

    /* renamed from: Y0 */
    public ViewOnClickListenerC18574x f37619Y0;

    /* renamed from: Z */
    public AppBarLayout f37621Z;

    /* renamed from: Z0 */
    public int f37622Z0;

    /* renamed from: a0 */
    public RelativeLayout f37624a0;

    /* renamed from: a1 */
    public int f37625a1;

    /* renamed from: a2 */
    public float f37626a2;

    /* renamed from: b0 */
    public RelativeLayout f37627b0;

    /* renamed from: b1 */
    public int f37628b1;

    /* renamed from: c0 */
    public LinearLayout f37631c0;

    /* renamed from: c1 */
    public int f37632c1;

    /* renamed from: d2 */
    public C18595m.g f37636d2;

    /* renamed from: e2 */
    public C18595m.g f37639e2;

    /* renamed from: f1 */
    public View f37641f1;

    /* renamed from: g1 */
    public SensorManager f37644g1;

    /* renamed from: g2 */
    public boolean f37645g2;

    /* renamed from: h1 */
    public Sensor f37647h1;

    /* renamed from: h2 */
    public int f37648h2;

    /* renamed from: i */
    public LesssonOnlineActivitySw f37649i;

    /* renamed from: j */
    public ImageView f37652j;

    /* renamed from: j2 */
    public int f37654j2;

    /* renamed from: k */
    public TextView f37655k;

    /* renamed from: k2 */
    public int f37657k2;

    /* renamed from: l */
    public TextView f37658l;

    /* renamed from: l1 */
    public ConstraintLayout f37659l1;

    /* renamed from: m */
    public TextView f37661m;

    /* renamed from: m1 */
    public String f37662m1;

    /* renamed from: m2 */
    public C11356u1 f37663m2;

    /* renamed from: n */
    public MicStatusView f37664n;

    /* renamed from: n1 */
    public String f37665n1;

    /* renamed from: n2 */
    public Handler f37666n2;

    /* renamed from: o */
    public MicStatusView f37667o;

    /* renamed from: o1 */
    public String f37668o1;

    /* renamed from: o2 */
    public HandlerThread f37669o2;

    /* renamed from: p */
    public TextView f37670p;

    /* renamed from: p1 */
    public LessonGroupView f37671p1;

    /* renamed from: q */
    public TextView f37673q;

    /* renamed from: q1 */
    public HelpMessageView f37674q1;

    /* renamed from: r */
    public TextView f37676r;

    /* renamed from: r1 */
    public TextView f37677r1;

    /* renamed from: s */
    public C38876c f37679s;

    /* renamed from: s1 */
    public LinearLayout f37680s1;

    /* renamed from: t */
    public TextView f37682t;

    /* renamed from: t1 */
    public ImageView f37683t1;

    /* renamed from: u */
    public TextView f37685u;

    /* renamed from: u1 */
    public LottieAnimationView f37686u1;

    /* renamed from: v */
    public String f37688v;

    /* renamed from: v1 */
    public TextView f37689v1;

    /* renamed from: v2 */
    public ChattingFragment f37690v2;

    /* renamed from: w */
    public String f37691w;

    /* renamed from: w1 */
    public LessonOnlineDialog f37692w1;

    /* renamed from: x */
    public TextView f37694x;

    /* renamed from: x1 */
    public RelativeLayout f37695x1;

    /* renamed from: x2 */
    public ViewOnClickListenerC18500d f37696x2;

    /* renamed from: y */
    public RelativeLayout f37697y;

    /* renamed from: y1 */
    public ImageView f37698y1;

    /* renamed from: z */
    public RelativeLayout f37700z;

    /* renamed from: z1 */
    public ImageView f37701z1;

    /* renamed from: z2 */
    public C11417e f37702z2;

    /* renamed from: c */
    public final String f37630c = getClass().getSimpleName();

    /* renamed from: d */
    public final int f37634d = 1003;

    /* renamed from: e */
    public final int f37637e = 1010;

    /* renamed from: f */
    public final int f37640f = 1011;

    /* renamed from: g */
    public final int f37643g = 1012;

    /* renamed from: h */
    public final int f37646h = 1013;

    /* renamed from: S */
    public ArrayList<PageViewData> f37603S = new ArrayList<>();

    /* renamed from: V0 */
    public boolean f37610V0 = false;

    /* renamed from: d1 */
    public boolean f37635d1 = false;

    /* renamed from: e1 */
    public boolean f37638e1 = false;

    /* renamed from: i1 */
    public volatile long f37650i1 = 0;

    /* renamed from: j1 */
    public volatile float f37653j1 = 0.0f;

    /* renamed from: k1 */
    public volatile float f37656k1 = 0.0f;

    /* renamed from: G1 */
    public boolean f37579G1 = true;

    /* renamed from: H1 */
    public boolean f37581H1 = false;

    /* renamed from: I1 */
    public boolean f37583I1 = false;

    /* renamed from: J1 */
    public boolean f37585J1 = false;

    /* renamed from: O1 */
    public boolean f37595O1 = false;

    /* renamed from: X1 */
    public List<String> f37617X1 = new ArrayList();

    /* renamed from: Y1 */
    public List<AgoraAudioVolumeInfo> f37620Y1 = Collections.synchronizedList(new ArrayList());

    /* renamed from: Z1 */
    public boolean f37623Z1 = false;

    /* renamed from: b2 */
    public final ValueAnimator f37629b2 = new ValueAnimator();

    /* renamed from: c2 */
    public final ValueAnimator f37633c2 = new ValueAnimator();

    /* renamed from: f2 */
    public boolean f37642f2 = false;

    /* renamed from: i2 */
    public boolean f37651i2 = false;

    /* renamed from: l2 */
    public Handler f37660l2 = new HandlerC11120k(this);

    /* renamed from: p2 */
    public InterfaceC8101b f37672p2 = new C11101d1();

    /* renamed from: q2 */
    public final int f37675q2 = 1001;

    /* renamed from: r2 */
    public SensorEventListener f37678r2 = new C11105f();

    /* renamed from: s2 */
    public boolean f37681s2 = false;

    /* renamed from: t2 */
    public ViewTreeObserver.OnGlobalLayoutListener f37684t2 = new ViewTreeObserverOnGlobalLayoutListenerC11132o();

    /* renamed from: u2 */
    public View.OnClickListener f37687u2 = new ViewOnClickListenerC11135p();

    /* renamed from: w2 */
    public ChattingFragment.InterfaceC9144k3 f37693w2 = new C11094b0();

    /* renamed from: y2 */
    public long f37699y2 = 0;

    /* renamed from: A2 */
    public LiveCallApplyAdapter.InterfaceC11179b f37562A2 = new LiveCallApplyAdapter.InterfaceC11179b() { // from class: com.chaoxing.mobile.conferencesw.x0
        @Override // com.chaoxing.mobile.conferencesw.LiveCallApplyAdapter.InterfaceC11179b
        /* renamed from: a */
        public final void mo42789a(View view, int i11, ContactPersonInfo contactPersonInfo) {
            LesssonOnlineActivitySw.m42497u5(this.f38943a, view, i11, contactPersonInfo);
        }
    };

    /* renamed from: E2 */
    public final ValueAnimator f37575E2 = new ValueAnimator();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$a */
    public class C11090a implements Observer<C32518b<TData<MeetingBean>>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$a$a */
        public class a implements InterfaceC0113c<Boolean> {

            /* renamed from: a */
            public final /* synthetic */ MeetingBean f37704a;

            public a(final MeetingBean val$meetingBean) {
                this.f37704a = val$meetingBean;
            }

            @Override // p010a9.InterfaceC0113c
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public void onSuccess(Boolean result) {
                if (result.booleanValue()) {
                    MeetClass meetClass = this.f37704a.meetClass;
                    if (meetClass == null || TextUtils.isEmpty(meetClass.courseId)) {
                        LesssonOnlineActivitySw.this.m42624Z9(this.f37704a);
                        return;
                    }
                    LesssonOnlineActivitySw lesssonOnlineActivitySw = LesssonOnlineActivitySw.this;
                    MeetingBean meetingBean = this.f37704a;
                    lesssonOnlineActivitySw.m42597Sa(meetingBean.meetClass.courseId, meetingBean);
                    return;
                }
                LesssonOnlineActivitySw.this.finish();
            }

            @Override // p010a9.InterfaceC0113c
            /* renamed from: a */
            public void mo575a(int code, String msg) {
            }
        }

        public C11090a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<MeetingBean>> tDataApiResponse) {
            String strM168537a = "";
            String str = "获取信息失败，请退出重试";
            if (tDataApiResponse.m132376g()) {
                TData<MeetingBean> tData = tDataApiResponse.f125855c;
                if (tData != null && tData.getResult() == 1) {
                    MeetingBean data = tData.getData();
                    if (data != null) {
                        C6335d.m22919d().m23008u().mo22905d(LesssonOnlineActivitySw.this.f37630c, "meetingBean.joinMeetNeedEnterPwd->" + data.joinMeetNeedEnterPwd);
                        if (data.joinMeetNeedEnterPwd) {
                            new PwdEnterConfirmDialog(LesssonOnlineActivitySw.this.f37649i, LesssonOnlineActivitySw.this.f37691w, LesssonOnlineActivitySw.this.f37688v, new a(data)).show();
                            return;
                        }
                        MeetClass meetClass = data.meetClass;
                        if (meetClass == null || TextUtils.isEmpty(meetClass.courseId)) {
                            LesssonOnlineActivitySw.this.m42624Z9(data);
                            return;
                        } else {
                            LesssonOnlineActivitySw.this.m42597Sa(data.meetClass.courseId, data);
                            return;
                        }
                    }
                    C6518a.m23606k(LesssonOnlineActivitySw.this, "获取信息失败，请退出重试").m23623s();
                    LesssonOnlineActivitySw.this.finish();
                    return;
                }
                if (tData != null) {
                    strM168537a = tData.getErrorMsg();
                }
                if (!TextUtils.isEmpty(strM168537a)) {
                    str = strM168537a;
                }
                C6518a.m23606k(LesssonOnlineActivitySw.this, str).m23623s();
                LesssonOnlineActivitySw.this.finish();
                return;
            }
            if (tDataApiResponse.m132373d()) {
                Throwable th2 = tDataApiResponse.f125856d;
                if (th2 != null) {
                    strM168537a = C41628a.m168537a(th2);
                }
                if (!TextUtils.isEmpty(strM168537a)) {
                    str = strM168537a;
                }
                C6518a.m23606k(LesssonOnlineActivitySw.this, str).m23623s();
                LesssonOnlineActivitySw.this.finish();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$a0 */
    public class C11091a0 implements InterfaceC40498c<EMGroup> {
        public C11091a0() {
        }

        /* renamed from: a */
        public EMGroup m42723a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                EMGroup eMGroupM33300o0 = C8717g0.m33300o0(LesssonOnlineActivitySw.this.f37615X.f37286t);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return eMGroupM33300o0;
            } catch (HyphenateException e11) {
                C6335d.m22919d().m23008u().mo22903b(LesssonOnlineActivitySw.this.f37630c, "checkChatServer error=", e11);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ EMGroup doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            EMGroup eMGroupM42723a = m42723a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return eMGroupM42723a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$a1 */
    public class RunnableC11092a1 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$page;

        public RunnableC11092a1(final int val$page) {
            this.val$page = val$page;
        }

        @Override // java.lang.Runnable
        public void run() throws Resources.NotFoundException {
            NBSRunnableInstrumentation.preRunMethod(this);
            LesssonOnlineActivitySw.this.f37597P0 = this.val$page;
            LesssonOnlineActivitySw.this.f37601R.setCurrentItem(this.val$page, true);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$b */
    public class C11093b extends C2815a<MeetGroupSetting> {
        public C11093b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$b0 */
    public class C11094b0 implements ChattingFragment.InterfaceC9144k3 {
        public C11094b0() {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.ChattingFragment.InterfaceC9144k3
        /* renamed from: a */
        public void mo35722a() {
            C6335d.m22919d().m23008u().mo22909i(LesssonOnlineActivitySw.this.f37630c, "onCloseClick remove chat");
            LesssonOnlineActivitySw.this.m42571M9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$b1 */
    public class RunnableC11095b1 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ LessonGroup val$lessonGroup;

        public RunnableC11095b1(final LessonGroup val$lessonGroup) {
            this.val$lessonGroup = val$lessonGroup;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LesssonOnlineActivitySw.this.m42644ea(this.val$lessonGroup);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$c */
    public class C11096c implements Observer<LessonGroupData> {

        /* renamed from: a */
        public final /* synthetic */ int f37709a;

        public C11096c(final int val$groupType) {
            this.f37709a = val$groupType;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable LessonGroupData lessonGroupData) {
            if (lessonGroupData != null && LessonOnlineManager.m41732W3(LesssonOnlineActivitySw.this).f37205O == null) {
                LessonOnlineManager.m41732W3(LesssonOnlineActivitySw.this).f37205O = lessonGroupData;
            }
            if (C11350s1.m43557a0(C11350s1.m43547D(AccountManager.m97946E().m97969F().getPuid()))) {
                LesssonOnlineActivitySw.this.f37671p1.m43640b();
                LesssonOnlineActivitySw.this.m42549Gb();
                LesssonOnlineActivitySw.this.m42662ic();
            } else {
                long jM41871G3 = LessonOnlineManager.m41732W3(LesssonOnlineActivitySw.this).m41871G3();
                C6335d.m22919d().m23008u().mo22909i("entergroup", "-------checkHasGroupTalk-------groupId===" + jM41871G3);
                if (jM41871G3 >= 0 && jM41871G3 >= 0) {
                    if (LesssonOnlineActivitySw.this.f37619Y0 != null && LesssonOnlineActivitySw.this.f37619Y0.isShowing()) {
                        LesssonOnlineActivitySw.this.f37619Y0.dismiss();
                    }
                    int i11 = this.f37709a;
                    if (i11 == 0 || i11 == 1 || i11 == 2) {
                        LessonOnlineManager.m41732W3(LesssonOnlineActivitySw.this).m42093g9();
                    }
                }
            }
            LessonOnlineManager.m41732W3(LesssonOnlineActivitySw.this).m42044b4().removeObserver(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$c0 */
    public class DialogInterfaceOnClickListenerC11097c0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC11097c0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$c1 */
    public class C11098c1 implements InterfaceC41931a {
        public C11098c1() {
        }

        @Override // p1155zf.InterfaceC41931a
        public void onChange() {
            LesssonOnlineActivitySw.this.m42610Vc();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$d */
    public class C11099d implements C18595m.g {

        /* renamed from: a */
        public final /* synthetic */ int f37713a;

        public C11099d(final int val$exitClassChat) {
            this.f37713a = val$exitClassChat;
        }

        @Override // com.chaoxing.mobile.note.util.C18595m.g
        /* renamed from: a */
        public void mo25897a() {
            C6335d.m22919d().m23008u().mo22909i(LesssonOnlineActivitySw.this.f37630c, "onDirectFinish..." + this.f37713a);
            C7685b.m29117f(LesssonOnlineActivitySw.this.getApplicationContext()).m29129c();
            LesssonOnlineActivitySw.this.f37615X.m41832B5(false, this.f37713a);
            LesssonOnlineActivitySw.this.finish();
        }

        @Override // com.chaoxing.mobile.note.util.C18595m.g
        /* renamed from: b */
        public void mo25898b() {
            C6335d.m22919d().m23008u().mo22909i(LesssonOnlineActivitySw.this.f37630c, "onSave..." + this.f37713a);
            C7685b.m29117f(LesssonOnlineActivitySw.this.getApplicationContext()).m29129c();
            LesssonOnlineActivitySw.this.f37615X.m41832B5(false, this.f37713a);
            LesssonOnlineActivitySw.this.finish();
        }

        @Override // com.chaoxing.mobile.note.util.C18595m.g
        /* renamed from: c */
        public void mo25899c() {
            C6335d.m22919d().m23008u().mo22909i(LesssonOnlineActivitySw.this.f37630c, "onSaveCancel..." + this.f37713a);
            C7685b.m29117f(LesssonOnlineActivitySw.this.getApplicationContext()).m29129c();
            LesssonOnlineActivitySw.this.f37615X.m41832B5(false, this.f37713a);
            LesssonOnlineActivitySw.this.finish();
        }

        @Override // com.chaoxing.mobile.note.util.C18595m.g
        public void onCancel() {
            C6335d.m22919d().m23008u().mo22909i(LesssonOnlineActivitySw.this.f37630c, "onCancel..." + this.f37713a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$d0 */
    public class DialogInterfaceOnDismissListenerC11100d0 implements DialogInterface.OnDismissListener {
        public DialogInterfaceOnDismissListenerC11100d0() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$d1 */
    public class C11101d1 implements InterfaceC8101b {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$d1$a */
        public class a implements InterfaceC0113c {

            /* renamed from: a */
            public final /* synthetic */ JSONObject f37717a;

            /* renamed from: b */
            public final /* synthetic */ String f37718b;

            public a(final JSONObject val$joInfo, final String val$pushUrl) {
                this.f37717a = val$joInfo;
                this.f37718b = val$pushUrl;
            }

            @Override // p010a9.InterfaceC0113c
            /* renamed from: a */
            public void mo575a(int code, String msg) {
                C6335d.m22919d().m23008u().mo22909i(LesssonOnlineActivitySw.this.f37630c, "startRtmpStream code = " + code);
                LesssonOnlineActivitySw.this.m42670lb(false);
            }

            @Override // p010a9.InterfaceC0113c
            public void onSuccess(Object data) {
                C6335d.m22919d().m23008u().mo22909i(LesssonOnlineActivitySw.this.f37630c, "startRtmp onSuccess..");
                LesssonOnlineActivitySw.this.m42670lb(true);
                String strOptString = this.f37717a.optString("id");
                String strOptString2 = this.f37717a.optString("qrcode");
                String strOptString3 = this.f37717a.optString(C2970w.f3125f);
                String strOptString4 = this.f37717a.optString("liveQrcodeUrl");
                LesssonOnlineActivitySw.this.m42672ma().m41884H8(this.f37718b, strOptString, strOptString2, this.f37717a.optString("liveUrl"), strOptString4, strOptString3);
            }
        }

        public C11101d1() {
        }

        @Override // com.chaoxing.library.app.InterfaceC8101b
        /* renamed from: J3 */
        public void mo27068J3(Activity activity, int what, Bundle message) {
            int iM106650u;
            if (what != 14720 || message == null) {
                return;
            }
            try {
                String string = message.getString("value");
                if (C26117w.m106867s(string)) {
                    return;
                }
                JSONObject jSONObject = new JSONObject(string);
                String strOptString = jSONObject.optString("typeflag");
                if (C26117w.m106852d(C23252g.f85751H, strOptString)) {
                    JSONObject jSONObject2 = new JSONObject(jSONObject.optString(C39569b.a.f143600m));
                    int iOptInt = jSONObject2.optInt("agoraRtmSendType", 0);
                    String strOptString2 = jSONObject2.optString("agoraRtmMessage");
                    String strOptString3 = jSONObject2.optString("puid");
                    if (!TextUtils.isEmpty(strOptString2) && strOptString2.contains(C41201c.f149584c)) {
                        C6335d.m22919d().m23008u().mo22909i(LesssonOnlineActivitySw.this.f37630c, "onReceive setMeet");
                        LessonOnlineManager.m41732W3(LesssonOnlineActivitySw.this).m42168p4(true);
                    }
                    if (iOptInt == 0) {
                        if (C26117w.m106867s(strOptString2)) {
                            return;
                        }
                        LessonOnlineManager.m41732W3(LesssonOnlineActivitySw.this).m42065d8(strOptString2);
                        return;
                    } else {
                        if (iOptInt != 1) {
                            if (iOptInt != 2 || C26117w.m106867s(strOptString2)) {
                                return;
                            }
                            LessonOnlineManager.m41732W3(LesssonOnlineActivitySw.this).m42092g8(strOptString2, null);
                            return;
                        }
                        if (!C26117w.m106867s(strOptString2) && !C26117w.m106867s(strOptString3) && (iM106650u = C26103i.m106650u(strOptString3, -1)) >= 0) {
                            LessonOnlineManager.m41732W3(LesssonOnlineActivitySw.this).m42110i8(iM106650u, strOptString2);
                            return;
                        }
                        return;
                    }
                }
                if (!C26117w.m106852d(C23252g.f85752I, strOptString)) {
                    if (TextUtils.equals(strOptString, C23252g.f85753J)) {
                        JSONObject jSONObject3 = new JSONObject(jSONObject.optString(C39569b.a.f143600m));
                        String strOptString4 = jSONObject3.optString("pushUrl");
                        LesssonOnlineActivitySw.this.m42672ma().m41989U9(strOptString4, new a(jSONObject3, strOptString4));
                        return;
                    } else {
                        if (TextUtils.equals(strOptString, C23252g.f85754K)) {
                            LessonOnlineManager.m41732W3(LesssonOnlineActivitySw.this).m42059ca(new JSONObject(jSONObject.optString(C39569b.a.f143600m)).optString("pushUrl"));
                            LesssonOnlineActivitySw.this.m42670lb(false);
                            return;
                        }
                        return;
                    }
                }
                UserStatusData userStatusDataM43568B = C11350s1.m43545A().m43568B();
                if (userStatusDataM43568B == null || userStatusDataM43568B.getRole() != MeetRole.SPECTATOR) {
                    JSONObject jSONObject4 = new JSONObject(jSONObject.optString(C39569b.a.f143600m));
                    JSONObject jSONObjectOptJSONObject = jSONObject4.optJSONObject("groupToPeer");
                    if (jSONObjectOptJSONObject != null) {
                        int iOptInt2 = jSONObjectOptJSONObject.optInt("action");
                        int iOptInt3 = jSONObjectOptJSONObject.optInt("activityGroupType", 2);
                        String strOptString5 = jSONObjectOptJSONObject.optString("activityTitle");
                        long jOptLong = jSONObjectOptJSONObject.optLong("activityId");
                        if (iOptInt2 == 1) {
                            LessonOnlineManager.m41732W3(LesssonOnlineActivitySw.this).m42080f5(LesssonOnlineActivitySw.this.f37615X.m41976T4(), LesssonOnlineActivitySw.this.f37615X.m42184r3(), jOptLong, LesssonOnlineActivitySw.this.f37615X.m42150n4(), iOptInt3, strOptString5);
                            LesssonOnlineActivitySw.this.m42641da();
                            return;
                        } else {
                            if (iOptInt2 == 2) {
                                LessonOnlineManager.m41732W3(LesssonOnlineActivitySw.this).m42109i7();
                                return;
                            }
                            return;
                        }
                    }
                    if (jSONObject4.optJSONObject("groupManagerDiscussToPeer") != null) {
                        LessonOnlineManager.m41732W3(LesssonOnlineActivitySw.this).m41905K5();
                        return;
                    }
                    String strOptString6 = jSONObject4.optString("meet_uuid");
                    String strOptString7 = jSONObject4.optString("meet_classId");
                    long jOptLong2 = jSONObject4.optLong("activityId");
                    long jOptLong3 = jSONObject4.optLong("meet_activityId");
                    String strOptString8 = jSONObject4.optString("type", "-1");
                    try {
                        LessonOnlineManager.m41732W3(LesssonOnlineActivitySw.this.getApplicationContext()).m42080f5(strOptString6, strOptString7, jOptLong2, jOptLong3, C26103i.m106649t(strOptString8), jSONObject4.optString("title"));
                        LesssonOnlineActivitySw.this.f37671p1.m43640b();
                        LesssonOnlineActivitySw.this.m42549Gb();
                        LesssonOnlineActivitySw.this.m42662ic();
                    } catch (Exception unused) {
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$e */
    public class RunnableC11102e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ C32586y val$event;

        public RunnableC11102e(final C32586y val$event) {
            this.val$event = val$event;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (TextUtils.equals(this.val$event.m132487a(), LesssonOnlineActivitySw.this.f37615X.f37286t)) {
                LesssonOnlineActivitySw.this.m42632ad();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$e0 */
    public class C11103e0 implements ViewOnClickListenerC18574x.a {
        public C11103e0() {
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18574x.a
        /* renamed from: W */
        public void mo42725W() {
            if (LesssonOnlineActivitySw.this.f37615X.f37205O == null) {
                C6335d.m22919d().m23008u().mo22907e(LesssonOnlineActivitySw.this.f37630c, "onEndGroup...error");
                return;
            }
            C6335d.m22919d().m23008u().mo22909i(LesssonOnlineActivitySw.this.f37630c, "onEndGroup...");
            LesssonOnlineActivitySw.this.f37615X.m42050ba();
            LesssonOnlineActivitySw.this.f37671p1.setMode(0);
            LesssonOnlineActivitySw.this.m42549Gb();
            LesssonOnlineActivitySw lesssonOnlineActivitySw = LesssonOnlineActivitySw.this;
            lesssonOnlineActivitySw.m42613Wb(lesssonOnlineActivitySw.f37671p1, 8);
            LesssonOnlineActivitySw lesssonOnlineActivitySw2 = LesssonOnlineActivitySw.this;
            lesssonOnlineActivitySw2.m42598Sb(lesssonOnlineActivitySw2.f37655k, C8207R.string.course_online_chaoxing_class);
            LesssonOnlineActivitySw.this.f37655k.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.icon_meeting_qrcode, 0, 0, 0);
            LesssonOnlineActivitySw.this.f37655k.setCompoundDrawablePadding((int) C6514d.m23592a(LesssonOnlineActivitySw.this, 5.0f));
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18574x.a
        /* renamed from: b */
        public void mo42727b() {
            if (LesssonOnlineActivitySw.this.f37615X.f37209Q == null) {
                LesssonOnlineActivitySw.this.m42605Ua(-1);
                return;
            }
            C6335d.m22919d().m23008u().mo22909i(LesssonOnlineActivitySw.this.f37630c, "showExistPopWindow...reEnterClass");
            if (C11350s1.m43557a0(C11350s1.m43547D(AccountManager.m97946E().m97969F().getPuid()))) {
                LesssonOnlineActivitySw.this.f37615X.m41961R5(LesssonOnlineActivitySw.this.f37615X.f37209Q.getGroupid(), -1);
            }
            LesssonOnlineActivitySw.this.f37615X.m42109i7();
            if (C11350s1.m43557a0(C11350s1.m43547D(AccountManager.m97946E().m97969F().getPuid()))) {
                LesssonOnlineActivitySw.this.m42662ic();
                LesssonOnlineActivitySw.this.f37671p1.setMode(0);
                LesssonOnlineActivitySw.this.m42549Gb();
            } else {
                LesssonOnlineActivitySw lesssonOnlineActivitySw = LesssonOnlineActivitySw.this;
                lesssonOnlineActivitySw.m42613Wb(lesssonOnlineActivitySw.f37671p1, 8);
            }
            LesssonOnlineActivitySw.this.m42555Hc();
            LesssonOnlineActivitySw lesssonOnlineActivitySw2 = LesssonOnlineActivitySw.this;
            lesssonOnlineActivitySw2.m42598Sb(lesssonOnlineActivitySw2.f37655k, C8207R.string.course_online_chaoxing_class);
            LesssonOnlineActivitySw.this.f37655k.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.icon_meeting_qrcode, 0, 0, 0);
            LesssonOnlineActivitySw.this.f37655k.setCompoundDrawablePadding((int) C6514d.m23592a(LesssonOnlineActivitySw.this, 5.0f));
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18574x.a
        /* renamed from: c */
        public void mo42728c() {
            if (C11350s1.m43558b0(AccountManager.m97946E().m97969F().getPuid())) {
                LesssonOnlineActivitySw.this.m42646ec();
            } else if (C11330m.f38430b != 0) {
                LesssonOnlineActivitySw.this.m42605Ua(0);
            } else {
                LesssonOnlineActivitySw.this.m42523Ac();
            }
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18574x.a
        /* renamed from: a */
        public void mo42726a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$e1 */
    public class RunnableC11104e1 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ LessonGroup val$lessonGroup;

        public RunnableC11104e1(final LessonGroup val$lessonGroup) {
            this.val$lessonGroup = val$lessonGroup;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LesssonOnlineActivitySw.this.m42619Y9(this.val$lessonGroup);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$f */
    public class C11105f implements SensorEventListener {
        public C11105f() {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent event) {
            if (event.sensor.getType() == 1) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - LesssonOnlineActivitySw.this.f37650i1 < 1000) {
                    return;
                }
                LesssonOnlineActivitySw.this.f37650i1 = jCurrentTimeMillis;
                float[] fArr = event.values;
                float f11 = fArr[0];
                float f12 = fArr[1];
                if (LessonOnlineManager.m41779m3(LesssonOnlineActivitySw.this.getContentResolver()) && Math.abs(LesssonOnlineActivitySw.this.f37653j1) > 0.0f && Math.abs(LesssonOnlineActivitySw.this.f37656k1) > 0.0f && ((Math.abs(f12 - LesssonOnlineActivitySw.this.f37656k1) > 8.0f || Math.abs(f11 - LesssonOnlineActivitySw.this.f37653j1) > 8.0f) && LesssonOnlineActivitySw.this.f37649i.getRequestedOrientation() != -1)) {
                    C6335d.m22919d().m23008u().mo22909i(LesssonOnlineActivitySw.this.f37630c, "onSensorChanged = ");
                    LesssonOnlineActivitySw.this.f37649i.setRequestedOrientation(-1);
                }
                LesssonOnlineActivitySw.this.f37653j1 = f11;
                LesssonOnlineActivitySw.this.f37656k1 = f12;
            }
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int accuracy) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$f0 */
    public class C11106f0 implements C18595m.g {
        public C11106f0() {
        }

        @Override // com.chaoxing.mobile.note.util.C18595m.g
        /* renamed from: a */
        public void mo25897a() {
            C6335d.m22919d().m23008u().mo22909i(LesssonOnlineActivitySw.this.f37630c, "onDirectFinish...");
            C7685b.m29117f(LesssonOnlineActivitySw.this.getApplicationContext()).m29129c();
            LesssonOnlineActivitySw.this.m42633ba();
        }

        @Override // com.chaoxing.mobile.note.util.C18595m.g
        /* renamed from: b */
        public void mo25898b() {
            C6335d.m22919d().m23008u().mo22909i(LesssonOnlineActivitySw.this.f37630c, "onSave...");
            C7685b.m29117f(LesssonOnlineActivitySw.this.getApplicationContext()).m29129c();
            LesssonOnlineActivitySw.this.m42633ba();
        }

        @Override // com.chaoxing.mobile.note.util.C18595m.g
        /* renamed from: c */
        public void mo25899c() {
            C6335d.m22919d().m23008u().mo22909i(LesssonOnlineActivitySw.this.f37630c, "onSaveCancel...");
            C7685b.m29117f(LesssonOnlineActivitySw.this.getApplicationContext()).m29129c();
            LesssonOnlineActivitySw.this.m42633ba();
        }

        @Override // com.chaoxing.mobile.note.util.C18595m.g
        public void onCancel() {
            C6335d.m22919d().m23008u().mo22909i(LesssonOnlineActivitySw.this.f37630c, "onCancel...");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$f1 */
    public class RunnableC11107f1 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC11107f1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LesssonOnlineActivitySw.this.m42620Ya();
            if (LesssonOnlineActivitySw.this.f37692w1 != null) {
                LesssonOnlineActivitySw.this.f37692w1.m43673C();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$g */
    public class C11108g implements MeetViewPager.InterfaceC11395a {
        public C11108g() {
        }

        @Override // com.chaoxing.mobile.conferencesw.view.MeetViewPager.InterfaceC11395a
        /* renamed from: a */
        public boolean mo42729a() {
            if (LesssonOnlineActivitySw.this.f37595O1) {
                return false;
            }
            LesssonOnlineActivitySw.this.m42571M9();
            LessonBarrageFragment lessonBarrageFragment = LesssonOnlineActivitySw.this.f37565B2;
            if (lessonBarrageFragment != null) {
                lessonBarrageFragment.m42974L9(false);
            }
            if (LesssonOnlineActivitySw.this.f37671p1.getVisibility() == 0 && LesssonOnlineActivitySw.this.f37671p1.getMode() == 1) {
                LesssonOnlineActivitySw lesssonOnlineActivitySw = LesssonOnlineActivitySw.this;
                lesssonOnlineActivitySw.m42613Wb(lesssonOnlineActivitySw.f37671p1, 8);
                LesssonOnlineActivitySw.this.f37655k.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.icon_lesson_group_down_arrow, 0);
                return false;
            }
            boolean zMo42730b = mo42730b();
            if (zMo42730b || LesssonOnlineActivitySw.this.f37635d1 || LesssonOnlineActivitySw.this.m42692sa() > 1) {
                LesssonOnlineActivitySw.this.m42520A9();
                return zMo42730b || LesssonOnlineActivitySw.this.m42692sa() <= 1;
            }
            LesssonOnlineActivitySw.this.m42524B9(false);
            return false;
        }

        @Override // com.chaoxing.mobile.conferencesw.view.MeetViewPager.InterfaceC11395a
        /* renamed from: b */
        public boolean mo42730b() {
            UserStatusData userStatusDataM43569G = C11350s1.m43545A().m43569G();
            if (userStatusDataM43569G != null && C11350s1.m43545A().f38514j != userStatusDataM43569G.mUid) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$g0 */
    public class RunnableC11109g0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC11109g0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ConstraintLayout.LayoutParams layoutParams;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (LesssonOnlineActivitySw.this.f37631c0.getLayoutParams() != null) {
                layoutParams = (ConstraintLayout.LayoutParams) LesssonOnlineActivitySw.this.f37631c0.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (layoutParams == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            if (LesssonOnlineActivitySw.this.m42368Ka() && !LesssonOnlineActivitySw.this.f37638e1) {
                int height = LesssonOnlineActivitySw.this.f37631c0.getHeight();
                Rect rect = new Rect();
                LesssonOnlineActivitySw.this.f37631c0.getGlobalVisibleRect(rect);
                int iHeight = rect.height();
                if (iHeight < height) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = height - iHeight;
                }
            } else {
                ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = 0;
            }
            LesssonOnlineActivitySw.this.f37631c0.setLayoutParams(layoutParams);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$g1 */
    public class C11110g1 implements InterfaceC0113c {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f37724a;

        public C11110g1(final ContactPersonInfo val$info) {
            this.f37724a = val$info;
        }

        @Override // p010a9.InterfaceC0113c
        /* renamed from: a */
        public void mo575a(int code, String msg) {
            C6335d.m22919d().m23008u().mo22909i(LesssonOnlineActivitySw.this.f37630c, "onItemViewClick...errorInfo = " + code);
        }

        @Override // p010a9.InterfaceC0113c
        public void onSuccess(Object o11) {
            C6335d.m22919d().m23008u().mo22909i(LesssonOnlineActivitySw.this.f37630c, "onItemViewClick... onAgreeLinkLiveHost onSuccess");
            this.f37724a.setStatus(1);
            LessonOnlineManager.m41732W3(LesssonOnlineActivitySw.this).m42187r6(this.f37724a);
            LesssonOnlineActivitySw.this.m42620Ya();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$h */
    public class C11111h implements Observer<List<UserStatusData>> {
        public C11111h() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<UserStatusData> userStatusData) throws Resources.NotFoundException {
            int size;
            if (LessonOnlineManager.m41729V3().f37250h == null) {
                LesssonOnlineActivitySw.this.m42590Qc(C11350s1.m43545A().m43568B());
            }
            if (LesssonOnlineActivitySw.this.f37615X.m41872G4() == LessonOnlineManager.f37142Z1) {
                LesssonOnlineActivitySw lesssonOnlineActivitySw = LesssonOnlineActivitySw.this;
                if (userStatusData == null) {
                    size = 0;
                } else {
                    size = userStatusData.size();
                }
                lesssonOnlineActivitySw.onMemberCountUpdated(size);
            }
            if (C11350s1.m43545A().m43569G() != null && LesssonOnlineActivitySw.this.f37595O1) {
                LesssonOnlineActivitySw.this.f37577F1.setAlpha(1.0f);
            } else {
                LesssonOnlineActivitySw.this.f37577F1.setAlpha(0.0f);
            }
            LesssonOnlineActivitySw.this.m42563Jc(userStatusData);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$h0 */
    public class C11112h0 implements InterfaceC24110v {
        public C11112h0() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            if (C26119y.m106919e0(LesssonOnlineActivitySw.this)) {
                return;
            }
            LesssonOnlineActivitySw.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$h1 */
    public class C11113h1 implements InterfaceC0113c {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f37728a;

        public C11113h1(final ContactPersonInfo val$info) {
            this.f37728a = val$info;
        }

        @Override // p010a9.InterfaceC0113c
        /* renamed from: a */
        public void mo575a(int code, String msg) {
            C6335d.m22919d().m23008u().mo22909i(LesssonOnlineActivitySw.this.f37630c, "onItemViewClick...errorInfo = " + code);
        }

        @Override // p010a9.InterfaceC0113c
        public void onSuccess(Object o11) {
            C6335d.m22919d().m23008u().mo22909i(LesssonOnlineActivitySw.this.f37630c, "onItemViewClick... onEndLinkLive onSuccess");
            LessonOnlineManager.m41732W3(LesssonOnlineActivitySw.this).m42259z6(this.f37728a.getPuid());
            LesssonOnlineActivitySw.this.m42620Ya();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$i */
    public class ViewOnTouchListenerC11114i implements View.OnTouchListener {
        public ViewOnTouchListenerC11114i() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent event) {
            event.getRawX();
            float rawY = event.getRawY();
            int action = event.getAction();
            if (action == 0) {
                LesssonOnlineActivitySw.this.f37626a2 = rawY;
                return true;
            }
            if (action == 2) {
                LesssonOnlineActivitySw lesssonOnlineActivitySw = LesssonOnlineActivitySw.this;
                lesssonOnlineActivitySw.m42595Rc(rawY - lesssonOnlineActivitySw.f37626a2);
                LesssonOnlineActivitySw.this.f37626a2 = rawY;
                return true;
            }
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$i0 */
    public class DialogInterfaceOnClickListenerC11115i0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC11115i0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            if (which == 0) {
                LesssonOnlineActivitySw.this.f37615X.m42067da();
                LesssonOnlineActivitySw.this.f37615X.m42206t7(true);
            } else {
                try {
                    dialog.dismiss();
                } catch (Exception unused) {
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$i1 */
    public class RunnableC11116i1 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ boolean val$isOpen;

        public RunnableC11116i1(final boolean val$isOpen) {
            this.val$isOpen = val$isOpen;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LesssonOnlineActivitySw lesssonOnlineActivitySw = LesssonOnlineActivitySw.this;
            lesssonOnlineActivitySw.m42617Xb(lesssonOnlineActivitySw.f37588L, this.val$isOpen);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$j */
    public class C11117j implements Observer<List<RaiseHandsPerson>> {
        public C11117j() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<RaiseHandsPerson> handsPersonList) {
            if (handsPersonList == null || handsPersonList.isEmpty()) {
                LesssonOnlineActivitySw lesssonOnlineActivitySw = LesssonOnlineActivitySw.this;
                lesssonOnlineActivitySw.m42613Wb(lesssonOnlineActivitySw.f37573E, 8);
                if ((LesssonOnlineActivitySw.this.f37615X.m41919M3() == null || LesssonOnlineActivitySw.this.f37615X.m41919M3().isEmpty()) && (LesssonOnlineActivitySw.this.f37615X.m41935O3() == null || LesssonOnlineActivitySw.this.f37615X.m41935O3().isEmpty())) {
                    LesssonOnlineActivitySw lesssonOnlineActivitySw2 = LesssonOnlineActivitySw.this;
                    lesssonOnlineActivitySw2.m42613Wb(lesssonOnlineActivitySw2.f37564B1, 8);
                }
            } else {
                LesssonOnlineActivitySw.this.m42698tc(handsPersonList);
            }
            LesssonOnlineActivitySw.this.m42712xc();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$j0 */
    public class C11118j0 implements Observer<UserStatusData> {
        public C11118j0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable UserStatusData userStatusData) {
            LesssonOnlineActivitySw.this.m42678nc(C11350s1.m43547D(AccountManager.m97946E().m97969F().getPuid()));
            LesssonOnlineActivitySw.this.m42587Pc(userStatusData);
            LesssonOnlineActivitySw.this.m42636bd(userStatusData);
            LesssonOnlineActivitySw.this.m42614Wc();
            LesssonOnlineActivitySw.this.m42682oc(userStatusData);
            LesssonOnlineActivitySw.this.m42639cc(userStatusData);
            LesssonOnlineActivitySw.this.m42527Bc(C11350s1.m43545A().m43576O());
            LesssonOnlineActivitySw lesssonOnlineActivitySw = LesssonOnlineActivitySw.this;
            lesssonOnlineActivitySw.m42705vc(lesssonOnlineActivitySw.f37615X.m41919M3());
            LesssonOnlineActivitySw.this.m42712xc();
            if (TextUtils.isEmpty(LessonOnlineManager.m41732W3(LesssonOnlineActivitySw.this).m42158o3())) {
                return;
            }
            LesssonOnlineActivitySw.this.m42709x9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$j1 */
    public class RunnableC11119j1 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Bundle val$bundle;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$j1$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() throws Resources.NotFoundException {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (C26119y.m106919e0(LesssonOnlineActivitySw.this)) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                RunnableC11119j1 runnableC11119j1 = RunnableC11119j1.this;
                LesssonOnlineActivitySw.this.m42707wb(runnableC11119j1.val$bundle);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public RunnableC11119j1(final Bundle val$bundle) {
            this.val$bundle = val$bundle;
        }

        @Override // java.lang.Runnable
        public void run() throws Resources.NotFoundException {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C26119y.m106919e0(LesssonOnlineActivitySw.this)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            if (!LesssonOnlineActivitySw.this.m42368Ka()) {
                LesssonOnlineActivitySw.this.m42707wb(this.val$bundle);
            } else {
                LesssonOnlineActivitySw.this.setRequestedOrientation(1);
                LesssonOnlineActivitySw.this.f37660l2.postDelayed(new a(), 100L);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$k */
    public class HandlerC11120k extends HandlerC33023b {
        public HandlerC11120k(LifecycleOwner lifecycleOwner) {
            super(lifecycleOwner);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) throws Resources.NotFoundException {
            int i11 = msg.what;
            if (i11 == 1008) {
                LesssonOnlineActivitySw.this.m42618Xc();
            } else if (i11 == 1009) {
                LesssonOnlineActivitySw.this.m42717z9();
            } else {
                if (i11 != 1014) {
                    return;
                }
                LesssonOnlineActivitySw.this.m42556I9();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$k0 */
    public class DialogInterfaceOnClickListenerC11121k0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC11121k0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$k1 */
    public class C11122k1 implements Observer<NoteBook> {
        public C11122k1() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(NoteBook noteBook) {
            Bundle bundle = new Bundle();
            bundle.putString("releateId", LessonOnlineManager.m41729V3().m41976T4());
            bundle.putBoolean("isReadNoteDraft", true);
            C6335d.m22919d().m23008u().mo22909i(LesssonOnlineActivitySw.this.f37630c, "meetNoteCid==" + LessonOnlineManager.m41729V3().m42124k4());
            C6335d.m22919d().m23008u().mo22909i(LesssonOnlineActivitySw.this.f37630c, "meetUuid==" + LessonOnlineManager.m41729V3().m41976T4());
            bundle.putParcelable("noteBook", noteBook);
            bundle.putBoolean("isSaveDraft", true);
            LesssonOnlineActivitySw.this.f37591M1.setArguments(bundle);
            LesssonOnlineActivitySw.this.f37605T.m43414q(LesssonOnlineActivitySw.this.f37595O1);
            if (LesssonOnlineActivitySw.this.f37591M1.isAdded()) {
                return;
            }
            LesssonOnlineActivitySw.this.getSupportFragmentManager().beginTransaction().add(C8207R.id.fl_note_editor, LesssonOnlineActivitySw.this.f37591M1).commitAllowingStateLoss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$l */
    public class C11123l implements Observer<List<RaiseHandsPerson>> {
        public C11123l() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<RaiseHandsPerson> handsPersonList) {
            if (handsPersonList == null || handsPersonList.isEmpty()) {
                LesssonOnlineActivitySw lesssonOnlineActivitySw = LesssonOnlineActivitySw.this;
                lesssonOnlineActivitySw.m42613Wb(lesssonOnlineActivitySw.f37570D, 8);
                if ((LesssonOnlineActivitySw.this.f37615X.m41919M3() == null || LesssonOnlineActivitySw.this.f37615X.m41919M3().isEmpty()) && (LesssonOnlineActivitySw.this.f37615X.m41927N3() == null || LesssonOnlineActivitySw.this.f37615X.m41927N3().isEmpty())) {
                    LesssonOnlineActivitySw lesssonOnlineActivitySw2 = LesssonOnlineActivitySw.this;
                    lesssonOnlineActivitySw2.m42613Wb(lesssonOnlineActivitySw2.f37564B1, 8);
                }
            } else {
                LesssonOnlineActivitySw.this.m42701uc(handsPersonList);
            }
            LesssonOnlineActivitySw.this.m42712xc();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$l0 */
    public class DialogInterfaceOnClickListenerC11124l0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC11124l0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            LesssonOnlineActivitySw.this.m42605Ua(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$l1 */
    public class C11125l1 implements LessonBarrageFragment.InterfaceC11234h {
        @Override // com.chaoxing.mobile.conferencesw.barrage.LessonBarrageFragment.InterfaceC11234h
        /* renamed from: a */
        public void mo42736a(boolean show) {
            if (show) {
                LesssonOnlineActivitySw.this.m42522Ab();
                LesssonOnlineActivitySw.this.m42565Kb(0);
                LesssonOnlineActivitySw lesssonOnlineActivitySw = LesssonOnlineActivitySw.this;
                lesssonOnlineActivitySw.m42613Wb(lesssonOnlineActivitySw.f37631c0, 8);
                LesssonOnlineActivitySw lesssonOnlineActivitySw2 = LesssonOnlineActivitySw.this;
                lesssonOnlineActivitySw2.m42613Wb(lesssonOnlineActivitySw2.f37611V1, 8);
                return;
            }
            LesssonOnlineActivitySw.this.m42525Ba();
            LesssonOnlineActivitySw lesssonOnlineActivitySw3 = LesssonOnlineActivitySw.this;
            lesssonOnlineActivitySw3.m42613Wb(lesssonOnlineActivitySw3.f37631c0, !LesssonOnlineActivitySw.this.f37635d1 ? 0 : 8);
            LesssonOnlineActivitySw lesssonOnlineActivitySw4 = LesssonOnlineActivitySw.this;
            lesssonOnlineActivitySw4.m42613Wb(lesssonOnlineActivitySw4.f37611V1, LesssonOnlineActivitySw.this.f37635d1 ? 0 : 8);
            LesssonOnlineActivitySw lesssonOnlineActivitySw5 = LesssonOnlineActivitySw.this;
            lesssonOnlineActivitySw5.f37565B2.m42981S9(lesssonOnlineActivitySw5.f37635d1);
        }

        public C11125l1() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$m */
    public class C11126m implements Observer<List<ContactPersonInfo>> {
        public C11126m() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<ContactPersonInfo> contactPersonInfos) {
            if (contactPersonInfos == null || contactPersonInfos.isEmpty()) {
                LesssonOnlineActivitySw lesssonOnlineActivitySw = LesssonOnlineActivitySw.this;
                lesssonOnlineActivitySw.m42613Wb(lesssonOnlineActivitySw.f37582I, 8);
            } else {
                LesssonOnlineActivitySw.this.m42527Bc(contactPersonInfos);
            }
            LesssonOnlineActivitySw.this.m42712xc();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$m0 */
    public class DialogInterfaceOnClickListenerC11127m0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC11127m0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$m1 */
    public class C11128m1 implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        public final /* synthetic */ float f37741a;

        public C11128m1(final float val$tY) {
            this.f37741a = val$tY;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@NonNull ValueAnimator animation) {
            float fFloatValue = ((Float) animation.getAnimatedValue()).floatValue();
            LesssonOnlineActivitySw.this.f37621Z.setTranslationY(-fFloatValue);
            if (fFloatValue == this.f37741a) {
                LesssonOnlineActivitySw lesssonOnlineActivitySw = LesssonOnlineActivitySw.this;
                lesssonOnlineActivitySw.m42613Wb(lesssonOnlineActivitySw.f37621Z, 4);
                LesssonOnlineActivitySw.this.m42521Aa();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$n */
    public class C11129n implements Observer<List<RaiseHandsPerson>> {
        public C11129n() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<RaiseHandsPerson> raiseHandsPeople) {
            if (raiseHandsPeople == null || raiseHandsPeople.isEmpty()) {
                LesssonOnlineActivitySw lesssonOnlineActivitySw = LesssonOnlineActivitySw.this;
                lesssonOnlineActivitySw.m42613Wb(lesssonOnlineActivitySw.f37566C, 8);
                if ((LesssonOnlineActivitySw.this.f37615X.m41935O3() == null || LesssonOnlineActivitySw.this.f37615X.m41935O3().isEmpty()) && (LesssonOnlineActivitySw.this.f37615X.m41927N3() == null || LesssonOnlineActivitySw.this.f37615X.m41927N3().isEmpty())) {
                    LesssonOnlineActivitySw lesssonOnlineActivitySw2 = LesssonOnlineActivitySw.this;
                    lesssonOnlineActivitySw2.m42613Wb(lesssonOnlineActivitySw2.f37564B1, 8);
                }
            } else {
                LesssonOnlineActivitySw.this.m42705vc(raiseHandsPeople);
            }
            LesssonOnlineActivitySw.this.m42712xc();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$n0 */
    public class RunnableC11130n0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC11130n0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LesssonOnlineActivitySw lesssonOnlineActivitySw = LesssonOnlineActivitySw.this;
            lesssonOnlineActivitySw.m42613Wb(lesssonOnlineActivitySw.f37616X0, 8);
            if (C11350s1.m43563i0(C11350s1.m43547D(AccountManager.m97946E().m97969F().getPuid()))) {
                LesssonOnlineActivitySw.this.f37674q1.m43638c();
                LesssonOnlineActivitySw lesssonOnlineActivitySw2 = LesssonOnlineActivitySw.this;
                lesssonOnlineActivitySw2.m42613Wb(lesssonOnlineActivitySw2.f37674q1, 0);
            } else {
                LesssonOnlineActivitySw lesssonOnlineActivitySw3 = LesssonOnlineActivitySw.this;
                lesssonOnlineActivitySw3.m42613Wb(lesssonOnlineActivitySw3.f37674q1, 8);
            }
            LesssonOnlineActivitySw.this.mo33183H7();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$n1 */
    public class C11131n1 implements ValueAnimator.AnimatorUpdateListener {
        public C11131n1() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@NonNull ValueAnimator animation) {
            LesssonOnlineActivitySw.this.f37700z.setTranslationY(-((Float) animation.getAnimatedValue()).floatValue());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$o */
    public class ViewTreeObserverOnGlobalLayoutListenerC11132o implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserverOnGlobalLayoutListenerC11132o() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (LesssonOnlineActivitySw.this.f37621Z.getMeasuredHeight() != 0) {
                LesssonOnlineActivitySw.this.m42549Gb();
                LesssonOnlineActivitySw.this.m42586Pb();
                LesssonOnlineActivitySw.this.m42544Fb();
                LesssonOnlineActivitySw.this.f37621Z.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$o0 */
    public class RunnableC11133o0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC11133o0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LesssonOnlineActivitySw.this.m42574Mc();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$o1 */
    public class C11134o1 implements ValueAnimator.AnimatorUpdateListener {
        public C11134o1() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@NonNull ValueAnimator animation) {
            LesssonOnlineActivitySw.this.f37700z.setTranslationY(-((Float) animation.getAnimatedValue()).floatValue());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$p */
    public class ViewOnClickListenerC11135p implements View.OnClickListener {
        public ViewOnClickListenerC11135p() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) throws Resources.NotFoundException {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C33960f.m137134j(1000L)) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            if (v11 == LesssonOnlineActivitySw.this.f37607U) {
                LesssonOnlineActivitySw.this.m42642db();
            } else if (v11 == LesssonOnlineActivitySw.this.f37655k) {
                if (LesssonOnlineActivitySw.this.f37671p1.getMode() == 1 && LesssonOnlineActivitySw.this.f37671p1.getVisibility() == 0) {
                    LesssonOnlineActivitySw lesssonOnlineActivitySw = LesssonOnlineActivitySw.this;
                    lesssonOnlineActivitySw.m42613Wb(lesssonOnlineActivitySw.f37671p1, 8);
                    LesssonOnlineActivitySw.this.f37655k.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.icon_lesson_group_down_arrow, 0);
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
                if (LesssonOnlineActivitySw.this.f37671p1.getMode() != 1 || LessonOnlineManager.m41732W3(LesssonOnlineActivitySw.this).m42044b4().getValue() == null) {
                    LesssonOnlineActivitySw.this.m42684pc();
                } else {
                    LesssonOnlineActivitySw.this.f37671p1.m43640b();
                    LesssonOnlineActivitySw.this.m42549Gb();
                    LesssonOnlineActivitySw.this.m42662ic();
                    LesssonOnlineActivitySw.this.f37655k.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.icon_lesson_group_up_arrow, 0);
                    LessonOnlineManager.m41732W3(LesssonOnlineActivitySw.this).m41905K5();
                }
            } else if (v11 == LesssonOnlineActivitySw.this.f37596P) {
                if (LesssonOnlineActivitySw.this.f37670p.isActivated()) {
                    C6335d.m22919d().m23008u().mo22909i(LesssonOnlineActivitySw.this.f37630c, "voice vg_mic click true...");
                    LesssonOnlineActivitySw.this.m42640cd(true);
                } else {
                    C6335d.m22919d().m23008u().mo22909i(LesssonOnlineActivitySw.this.f37630c, "voice vg_mic click false...");
                    LesssonOnlineActivitySw.this.m42640cd(false);
                }
            } else if (v11 == LesssonOnlineActivitySw.this.f37563B) {
                LesssonOnlineActivitySw.this.m42683pb();
            } else if (v11 == LesssonOnlineActivitySw.this.f37661m) {
                C8162a.m31301a(LesssonOnlineActivitySw.this.f37661m);
                if (LessonOnlineManager.m41729V3().m42095h2()) {
                    LesssonOnlineActivitySw.this.m42650fc();
                } else if (C11350s1.m43554W(AccountManager.m97946E().m97969F().getPuid()) && C11330m.f38430b == 0 && LessonOnlineManager.m41732W3(LesssonOnlineActivitySw.this.getApplicationContext()).f37209Q == null) {
                    LesssonOnlineActivitySw.this.m42523Ac();
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                } else if (!C11350s1.m43554W(AccountManager.m97946E().m97969F().getPuid()) || LessonOnlineManager.m41732W3(LesssonOnlineActivitySw.this.getApplicationContext()).f37209Q == null || LessonOnlineManager.m41732W3(LesssonOnlineActivitySw.this.getApplicationContext()).m41887I3() == null || LessonOnlineManager.m41732W3(LesssonOnlineActivitySw.this.getApplicationContext()).m41887I3().getAllowMember() != 1) {
                    LesssonOnlineActivitySw.this.m42694sc();
                } else {
                    LesssonOnlineActivitySw.this.m42650fc();
                }
            } else if (v11 == LesssonOnlineActivitySw.this.f37652j) {
                LesssonOnlineActivitySw.this.onBackPressed();
            } else if (v11 == LesssonOnlineActivitySw.this.f37560A) {
                LesssonOnlineActivitySw.this.m42671lc(false);
            } else if (v11 == LesssonOnlineActivitySw.this.f37697y) {
                LesssonOnlineActivitySw.this.m42658hb();
            } else if (v11 == LesssonOnlineActivitySw.this.f37590M) {
                LesssonOnlineActivitySw.this.m42690rb();
            } else if (v11 == LesssonOnlineActivitySw.this.f37613W0) {
                LesssonOnlineActivitySw.this.mo42647f3();
            } else if (v11 == LesssonOnlineActivitySw.this.f37599Q) {
                if (LesssonOnlineActivitySw.this.f37615X != null) {
                    LesssonOnlineActivitySw.this.f37615X.m42139la();
                }
            } else if (v11 == LesssonOnlineActivitySw.this.f37594O) {
                LesssonOnlineActivitySw.this.m42674mc();
            } else if (v11 == LesssonOnlineActivitySw.this.f37616X0) {
                if (!LessonOnlineManager.m41732W3(LesssonOnlineActivitySw.this).m42063d5()) {
                    LesssonOnlineActivitySw.this.m42668kc();
                }
            } else if (v11 == LesssonOnlineActivitySw.this.f37671p1) {
                if (C11350s1.m43557a0(C11350s1.m43547D(AccountManager.m97946E().m97969F().getPuid()))) {
                    LesssonOnlineActivitySw lesssonOnlineActivitySw2 = LesssonOnlineActivitySw.this;
                    lesssonOnlineActivitySw2.m42613Wb(lesssonOnlineActivitySw2.f37671p1, 8);
                }
            } else if (v11 == LesssonOnlineActivitySw.this.f37695x1 || v11 == LesssonOnlineActivitySw.this.f37701z1) {
                LesssonOnlineActivitySw.this.m42665jc();
            } else if (v11 == LesssonOnlineActivitySw.this.f37566C || v11 == LesssonOnlineActivitySw.this.f37570D || v11 == LesssonOnlineActivitySw.this.f37573E) {
                LesssonOnlineActivitySw.this.m42586Pb();
                LesssonOnlineActivitySw lesssonOnlineActivitySw3 = LesssonOnlineActivitySw.this;
                lesssonOnlineActivitySw3.m42613Wb(lesssonOnlineActivitySw3.f37564B1, 0);
            } else if (v11 == LesssonOnlineActivitySw.this.f37582I) {
                LesssonOnlineActivitySw.this.m42671lc(true);
            } else if (v11 == LesssonOnlineActivitySw.this.f37574E1) {
                LesssonOnlineActivitySw lesssonOnlineActivitySw4 = LesssonOnlineActivitySw.this;
                lesssonOnlineActivitySw4.m42613Wb(lesssonOnlineActivitySw4.f37568C1, 0);
                LesssonOnlineActivitySw lesssonOnlineActivitySw5 = LesssonOnlineActivitySw.this;
                lesssonOnlineActivitySw5.m42613Wb(lesssonOnlineActivitySw5.f37574E1, 8);
                LesssonOnlineActivitySw.this.f37579G1 = false;
            } else if (v11 == LesssonOnlineActivitySw.this.f37580H) {
                LesssonOnlineActivitySw lesssonOnlineActivitySw6 = LesssonOnlineActivitySw.this;
                lesssonOnlineActivitySw6.m42613Wb(lesssonOnlineActivitySw6.f37568C1, 8);
                LesssonOnlineActivitySw lesssonOnlineActivitySw7 = LesssonOnlineActivitySw.this;
                lesssonOnlineActivitySw7.m42613Wb(lesssonOnlineActivitySw7.f37574E1, 0);
                LesssonOnlineActivitySw lesssonOnlineActivitySw8 = LesssonOnlineActivitySw.this;
                lesssonOnlineActivitySw8.m42613Wb(lesssonOnlineActivitySw8.f37571D1, 8);
                LessonOnlineManager.f37163u2 = true;
                LesssonOnlineActivitySw.this.f37579G1 = true;
            } else if (v11 == LesssonOnlineActivitySw.this.f37680s1 || v11 == LesssonOnlineActivitySw.this.f37683t1) {
                LesssonOnlineActivitySw.this.m42708wc();
            } else if (v11 == LesssonOnlineActivitySw.this.f37577F1) {
                LesssonOnlineActivitySw.this.m42689ra();
            } else if (v11 == LesssonOnlineActivitySw.this.f37606T1) {
                if (LessonOnlineManager.m41732W3(LesssonOnlineActivitySw.this.getApplicationContext()).f37209Q != null) {
                    LessonOnlineManager.m41732W3(LesssonOnlineActivitySw.this.getApplicationContext()).m41849D5();
                }
            } else if (v11 == LesssonOnlineActivitySw.this.f37606T1) {
                if (LessonOnlineManager.m41732W3(LesssonOnlineActivitySw.this.getApplicationContext()).f37209Q != null) {
                    LessonOnlineManager.m41732W3(LesssonOnlineActivitySw.this.getApplicationContext()).m41849D5();
                }
            } else if (v11 == LesssonOnlineActivitySw.this.f37602R1) {
                if (LessonOnlineManager.m41732W3(LesssonOnlineActivitySw.this.getApplicationContext()).f37205O != null) {
                    LessonOnlineManager.m41732W3(LesssonOnlineActivitySw.this.getApplicationContext()).m42069e3();
                }
                LesssonOnlineActivitySw lesssonOnlineActivitySw9 = LesssonOnlineActivitySw.this;
                lesssonOnlineActivitySw9.m42613Wb(lesssonOnlineActivitySw9.f37602R1, 8);
            } else if (v11 == LesssonOnlineActivitySw.this.f37611V1) {
                C6335d.m22919d().m23008u().mo22909i(LesssonOnlineActivitySw.this.f37630c, "voice click rl_mic_status...");
                LesssonOnlineActivitySw.this.m42673mb();
            } else if (v11 == LesssonOnlineActivitySw.this.f37589L1) {
                LesssonOnlineActivitySw lesssonOnlineActivitySw10 = LesssonOnlineActivitySw.this;
                lesssonOnlineActivitySw10.mo29144p2(C7685b.m29117f(lesssonOnlineActivitySw10.getApplicationContext()).m29131e());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$p0 */
    public class RunnableC11136p0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC11136p0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LesssonOnlineActivitySw lesssonOnlineActivitySw = LesssonOnlineActivitySw.this;
            lesssonOnlineActivitySw.m42613Wb(lesssonOnlineActivitySw.f37641f1, 0);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$p1 */
    public class C11137p1 implements ValueAnimator.AnimatorUpdateListener {
        public C11137p1() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@NonNull ValueAnimator animation) {
            float fFloatValue = ((Float) animation.getAnimatedValue()).floatValue();
            LesssonOnlineActivitySw.this.f37621Z.setTranslationY(-fFloatValue);
            if (fFloatValue == 0.0f) {
                LesssonOnlineActivitySw.this.m42720zc();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$q */
    public class C11138q implements ViewOnClickListenerC18530k1.a {
        public C11138q() {
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18530k1.a
        /* renamed from: Z */
        public void mo42739Z() {
            LesssonOnlineActivitySw.this.f37615X.m42073e7();
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18530k1.a
        /* renamed from: a0 */
        public void mo42740a0() {
            LesssonOnlineActivitySw.this.m42567L9();
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18530k1.a
        /* renamed from: b0 */
        public void mo42741b0() {
            LesssonOnlineActivitySw.this.f37615X.m42175q2();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$q0 */
    public class RunnableC11139q0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC11139q0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LesssonOnlineActivitySw lesssonOnlineActivitySw = LesssonOnlineActivitySw.this;
            lesssonOnlineActivitySw.m42613Wb(lesssonOnlineActivitySw.f37641f1, 8);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$q1 */
    public class C11140q1 implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        public final /* synthetic */ float f37750a;

        public C11140q1(final float val$tY) {
            this.f37750a = val$tY;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@NonNull ValueAnimator animation) {
            float fFloatValue = ((Float) animation.getAnimatedValue()).floatValue();
            LesssonOnlineActivitySw.this.f37631c0.setTranslationY(fFloatValue);
            LesssonOnlineActivitySw.this.f37627b0.setTranslationY(fFloatValue);
            if (fFloatValue == this.f37750a) {
                LesssonOnlineActivitySw lesssonOnlineActivitySw = LesssonOnlineActivitySw.this;
                lesssonOnlineActivitySw.m42613Wb(lesssonOnlineActivitySw.f37631c0, 4);
                LesssonOnlineActivitySw.this.m42560J9();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$r */
    public class C11141r implements EglRenderer.FrameListener {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$r$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Bitmap val$bitmap;

            public a(final Bitmap val$bitmap) {
                this.val$bitmap = val$bitmap;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (this.val$bitmap != null && LesssonOnlineActivitySw.this.f37591M1 != null) {
                    LesssonOnlineActivitySw.this.f37591M1.m68482gd(this.val$bitmap);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C11141r() {
        }

        @Override // org.webrtc.EglRenderer.FrameListener
        public void onFrame(Bitmap bitmap) {
            LesssonOnlineActivitySw.this.f37660l2.post(new a(bitmap));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$r0 */
    public class RunnableC11142r0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC11142r0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int measuredHeight;
            NBSRunnableInstrumentation.preRunMethod(this);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) LesssonOnlineActivitySw.this.f37614W1.getLayoutParams();
            if (marginLayoutParams != null) {
                if (LesssonOnlineActivitySw.this.m42368Ka()) {
                    marginLayoutParams.topMargin = 0;
                    marginLayoutParams.bottomMargin = 0;
                } else {
                    if (LesssonOnlineActivitySw.this.f37621Z != null) {
                        measuredHeight = LesssonOnlineActivitySw.this.f37621Z.getMeasuredHeight();
                    } else {
                        measuredHeight = 0;
                    }
                    marginLayoutParams.topMargin = measuredHeight;
                    if (LesssonOnlineActivitySw.this.f37645g2) {
                        marginLayoutParams.bottomMargin = 0;
                    } else {
                        marginLayoutParams.bottomMargin = LesssonOnlineActivitySw.this.f37648h2;
                    }
                }
                LesssonOnlineActivitySw.this.f37614W1.setLayoutParams(marginLayoutParams);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$r1 */
    public class C11143r1 implements ValueAnimator.AnimatorUpdateListener {
        public C11143r1() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@NonNull ValueAnimator animation) {
            float fFloatValue = ((Float) animation.getAnimatedValue()).floatValue();
            LesssonOnlineActivitySw.this.f37631c0.setTranslationY(fFloatValue);
            LesssonOnlineActivitySw.this.f37627b0.setTranslationY(fFloatValue);
            if (fFloatValue == 0.0f) {
                Log.e("fxa", "onAnimationUpdate end");
                LesssonOnlineActivitySw.this.f37638e1 = false;
                LesssonOnlineActivitySw.this.m42648fa();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$s */
    public class DialogInterfaceOnClickListenerC11144s implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC11144s() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            LesssonOnlineActivitySw.this.f37615X.m41979T7(true, !LesssonOnlineActivitySw.this.f37615X.f37245f0, System.currentTimeMillis());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$s0 */
    public class RunnableC11145s0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$uid;

        public RunnableC11145s0(final int val$uid) {
            this.val$uid = val$uid;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            EventBus.getDefault().post(new C41394m(this.val$uid, LesssonOnlineActivitySw.this.f37597P0));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$s1 */
    public class C11146s1 implements Observer<C32518b<TData<CourseTeacherData>>> {

        /* renamed from: a */
        public final /* synthetic */ MeetingBean f37755a;

        public C11146s1(final MeetingBean val$meetingBean) {
            this.f37755a = val$meetingBean;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<CourseTeacherData>> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    TData<CourseTeacherData> tData = apiResponse.f125855c;
                    if (tData != null && tData.getResult() == 1 && tData.getData() != null && tData.getData().count > 0) {
                        LesssonOnlineActivitySw.this.m42703va(tData);
                        LesssonOnlineActivitySw.this.m42624Z9(this.f37755a);
                        return;
                    } else {
                        C6518a.m23606k(LesssonOnlineActivitySw.this, "获取信息失败，请退出重试").m23623s();
                        LesssonOnlineActivitySw.this.finish();
                        return;
                    }
                }
                if (apiResponse.m132373d()) {
                    C6518a.m23606k(LesssonOnlineActivitySw.this, "获取信息失败，请退出重试").m23623s();
                    LesssonOnlineActivitySw.this.finish();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$t */
    public class DialogInterfaceOnDismissListenerC11147t implements DialogInterface.OnDismissListener {
        public DialogInterfaceOnDismissListenerC11147t() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
            LesssonOnlineActivitySw.this.f37689v1.setCompoundDrawablesWithIntrinsicBounds(0, C8207R.drawable.lesson_online_icon_more_down, 0, 0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$t0 */
    public class RunnableC11148t0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC11148t0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C11330m.m43460j() == 1 && C11330m.m43457g() != 1 && C11330m.m43455e() != 0 && C11350s1.m43554W(AccountManager.m97946E().m97969F().getPuid()) && !LesssonOnlineActivitySw.this.f37615X.f37254i0) {
                if (LesssonOnlineActivitySw.this.f37615X.f37263l0) {
                    C6335d.m22919d().m23008u().mo22905d(LesssonOnlineActivitySw.this.f37630c, "isApplyResult true,isShowHandup");
                    LesssonOnlineActivitySw lesssonOnlineActivitySw = LesssonOnlineActivitySw.this;
                    lesssonOnlineActivitySw.m42613Wb(lesssonOnlineActivitySw.f37596P, 0);
                    LesssonOnlineActivitySw.this.f37664n.m43785b(C11350s1.m43545A().m43568B());
                    LesssonOnlineActivitySw lesssonOnlineActivitySw2 = LesssonOnlineActivitySw.this;
                    lesssonOnlineActivitySw2.m42613Wb(lesssonOnlineActivitySw2.f37695x1, 8);
                    LesssonOnlineActivitySw lesssonOnlineActivitySw3 = LesssonOnlineActivitySw.this;
                    lesssonOnlineActivitySw3.m42613Wb(lesssonOnlineActivitySw3.f37667o, 0);
                    LesssonOnlineActivitySw.this.f37667o.m43785b(C11350s1.m43545A().m43568B());
                    LesssonOnlineActivitySw lesssonOnlineActivitySw4 = LesssonOnlineActivitySw.this;
                    lesssonOnlineActivitySw4.m42613Wb(lesssonOnlineActivitySw4.f37701z1, 8);
                    LesssonOnlineActivitySw.this.m42537E9();
                } else {
                    LesssonOnlineActivitySw lesssonOnlineActivitySw5 = LesssonOnlineActivitySw.this;
                    lesssonOnlineActivitySw5.m42613Wb(lesssonOnlineActivitySw5.f37596P, 8);
                    LesssonOnlineActivitySw lesssonOnlineActivitySw6 = LesssonOnlineActivitySw.this;
                    lesssonOnlineActivitySw6.m42613Wb(lesssonOnlineActivitySw6.f37695x1, 0);
                    LesssonOnlineActivitySw lesssonOnlineActivitySw7 = LesssonOnlineActivitySw.this;
                    lesssonOnlineActivitySw7.m42613Wb(lesssonOnlineActivitySw7.f37667o, 8);
                    LesssonOnlineActivitySw lesssonOnlineActivitySw8 = LesssonOnlineActivitySw.this;
                    lesssonOnlineActivitySw8.m42613Wb(lesssonOnlineActivitySw8.f37701z1, 0);
                    LesssonOnlineActivitySw.this.m42640cd(false);
                    C6335d.m22919d().m23008u().mo22905d(LesssonOnlineActivitySw.this.f37630c, "fxa rl_handup VISIBLE,voiceControl false");
                }
            } else {
                LesssonOnlineActivitySw lesssonOnlineActivitySw9 = LesssonOnlineActivitySw.this;
                lesssonOnlineActivitySw9.m42613Wb(lesssonOnlineActivitySw9.f37596P, 0);
                LesssonOnlineActivitySw.this.f37664n.m43785b(C11350s1.m43545A().m43568B());
                LesssonOnlineActivitySw lesssonOnlineActivitySw10 = LesssonOnlineActivitySw.this;
                lesssonOnlineActivitySw10.m42613Wb(lesssonOnlineActivitySw10.f37695x1, 8);
                LesssonOnlineActivitySw lesssonOnlineActivitySw11 = LesssonOnlineActivitySw.this;
                lesssonOnlineActivitySw11.m42613Wb(lesssonOnlineActivitySw11.f37667o, 0);
                LesssonOnlineActivitySw.this.f37667o.m43785b(C11350s1.m43545A().m43568B());
                LesssonOnlineActivitySw lesssonOnlineActivitySw12 = LesssonOnlineActivitySw.this;
                lesssonOnlineActivitySw12.m42613Wb(lesssonOnlineActivitySw12.f37701z1, 8);
                LesssonOnlineActivitySw.this.m42537E9();
            }
            C6335d.m22919d().m23008u().mo22909i(LesssonOnlineActivitySw.this.f37630c, "iv_handup_status = " + LesssonOnlineActivitySw.this.f37701z1.getVisibility());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$t1 */
    public class C11149t1 implements Observer<LessonGroupData> {
        public C11149t1() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable LessonGroupData lessonGroupData) {
            if (lessonGroupData != null && LessonOnlineManager.m41732W3(LesssonOnlineActivitySw.this).f37205O == null) {
                LessonOnlineManager.m41732W3(LesssonOnlineActivitySw.this).f37205O = lessonGroupData;
            }
            long jM41871G3 = LessonOnlineManager.m41732W3(LesssonOnlineActivitySw.this).m41871G3();
            C6335d.m22919d().m23008u().mo22909i("entergroup", "-------enterGroupDirect-------groupId===" + jM41871G3);
            if (jM41871G3 >= 0 && jM41871G3 >= 0) {
                if (LesssonOnlineActivitySw.this.f37619Y0 != null && LesssonOnlineActivitySw.this.f37619Y0.isShowing()) {
                    LesssonOnlineActivitySw.this.f37619Y0.dismiss();
                }
                LessonOnlineManager.m41732W3(LesssonOnlineActivitySw.this).m42069e3();
            }
            LessonOnlineManager.m41732W3(LesssonOnlineActivitySw.this).m42044b4().removeObserver(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$u */
    public class C11150u implements Observer<Clazz> {
        public C11150u() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Clazz clazz) {
            if (clazz != null) {
                LesssonOnlineActivitySw.this.m42550Gc(clazz);
            } else {
                LesssonOnlineActivitySw.this.m42588Qa();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$u0 */
    public class RunnableC11151u0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC11151u0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (LesssonOnlineActivitySw.this.f37615X != null && LesssonOnlineActivitySw.this.f37615X.f37245f0) {
                LesssonOnlineActivitySw.this.f37698y1.setImageResource(C8207R.drawable.ic_conference_handdown);
                LesssonOnlineActivitySw.this.f37701z1.setImageResource(C8207R.drawable.ic_conference_handdown);
                LesssonOnlineActivitySw lesssonOnlineActivitySw = LesssonOnlineActivitySw.this;
                lesssonOnlineActivitySw.m42602Tb(lesssonOnlineActivitySw.f37561A1, LesssonOnlineActivitySw.this.getString(C8207R.string.course_online_handdown));
            } else {
                LesssonOnlineActivitySw.this.f37698y1.setImageResource(C8207R.drawable.ic_conference_handup);
                LesssonOnlineActivitySw.this.f37701z1.setImageResource(C8207R.drawable.ic_conference_handup);
                LesssonOnlineActivitySw lesssonOnlineActivitySw2 = LesssonOnlineActivitySw.this;
                lesssonOnlineActivitySw2.m42602Tb(lesssonOnlineActivitySw2.f37561A1, LesssonOnlineActivitySw.this.getString(C8207R.string.course_online_handup));
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$u1 */
    public class DialogInterfaceOnClickListenerC11152u1 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ArrayList f37760a;

        public DialogInterfaceOnClickListenerC11152u1(final ArrayList val$mPermissionList) {
            this.f37760a = val$mPermissionList;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            if (this.f37760a.isEmpty()) {
                return;
            }
            ActivityCompat.requestPermissions(LesssonOnlineActivitySw.this, (String[]) this.f37760a.toArray(new String[0]), 1001);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$v */
    public class C11153v implements OnApplyWindowInsetsListener {

        /* renamed from: a */
        public final /* synthetic */ AppBarLayout f37762a;

        /* renamed from: b */
        public final /* synthetic */ int f37763b;

        /* renamed from: c */
        public final /* synthetic */ int f37764c;

        /* renamed from: d */
        public final /* synthetic */ int f37765d;

        /* renamed from: e */
        public final /* synthetic */ View f37766e;

        /* renamed from: f */
        public final /* synthetic */ int f37767f;

        /* renamed from: g */
        public final /* synthetic */ int f37768g;

        /* renamed from: h */
        public final /* synthetic */ int f37769h;

        /* renamed from: i */
        public final /* synthetic */ View f37770i;

        public C11153v(final AppBarLayout val$appBarLayout, final int val$paddingAppBarStart, final int val$paddingAppBarTop, final int val$paddingAppBarEnd, final View val$ll_bottom, final int val$paddingBottomNavigationStart, final int val$paddingBottomNavigationEnd, final int val$paddingBottomNavigationBottom, final View val$ll_note_editor) {
            this.f37762a = val$appBarLayout;
            this.f37763b = val$paddingAppBarStart;
            this.f37764c = val$paddingAppBarTop;
            this.f37765d = val$paddingAppBarEnd;
            this.f37766e = val$ll_bottom;
            this.f37767f = val$paddingBottomNavigationStart;
            this.f37768g = val$paddingBottomNavigationEnd;
            this.f37769h = val$paddingBottomNavigationBottom;
            this.f37770i = val$ll_note_editor;
        }

        @Override // androidx.core.view.OnApplyWindowInsetsListener
        @NonNull
        public WindowInsetsCompat onApplyWindowInsets(@NonNull View v11, @NonNull WindowInsetsCompat insets) {
            ViewGroup.MarginLayoutParams marginLayoutParams;
            ViewGroup.MarginLayoutParams marginLayoutParams2;
            int iM42481pa = LesssonOnlineActivitySw.this.m42481pa();
            Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            LesssonOnlineActivitySw.this.f37648h2 = insets2.bottom;
            if (C2983h.m4438g(LesssonOnlineActivitySw.this) && iM42481pa == 1) {
                C6335d.m22919d().m23008u().mo22905d(LesssonOnlineActivitySw.this.f37630c, "NotchScreen");
                int iM23592a = (int) C6514d.m23592a(LesssonOnlineActivitySw.this, 6.0f);
                AppBarLayout appBarLayout = this.f37762a;
                appBarLayout.setPadding(this.f37763b + insets2.left, iM23592a + this.f37764c + insets2.f152649top, this.f37765d + insets2.right, appBarLayout.getPaddingBottom());
            } else {
                C6335d.m22919d().m23008u().mo22905d(LesssonOnlineActivitySw.this.f37630c, "not NotchScreen");
                AppBarLayout appBarLayout2 = this.f37762a;
                appBarLayout2.setPadding(this.f37763b + insets2.left, this.f37764c + insets2.f152649top, this.f37765d + insets2.right, appBarLayout2.getPaddingBottom());
            }
            View view = this.f37766e;
            view.setPadding(this.f37767f + insets2.left, view.getPaddingTop(), this.f37768g, this.f37769h + insets2.bottom);
            LesssonOnlineActivitySw.this.f37645g2 = insets.isVisible(WindowInsetsCompat.Type.ime());
            if (LesssonOnlineActivitySw.this.f37645g2) {
                LesssonOnlineActivitySw.this.f37654j2 = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.ime()).bottom;
                if (!LesssonOnlineActivitySw.this.f37651i2) {
                    LesssonOnlineActivitySw.this.m42607Uc();
                    LesssonOnlineActivitySw lesssonOnlineActivitySw = LesssonOnlineActivitySw.this;
                    lesssonOnlineActivitySw.m42667kb(lesssonOnlineActivitySw.f37654j2);
                    LesssonOnlineActivitySw.this.f37651i2 = true;
                }
            } else {
                LesssonOnlineActivitySw.this.f37651i2 = false;
                LesssonOnlineActivitySw.this.m42607Uc();
            }
            if (LesssonOnlineActivitySw.this.f37659l1 != null && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) LesssonOnlineActivitySw.this.f37659l1.getLayoutParams()) != null) {
                if (iM42481pa == 2) {
                    marginLayoutParams2.rightMargin = insets2.right;
                    marginLayoutParams2.bottomMargin = 0;
                } else {
                    marginLayoutParams2.rightMargin = 0;
                    if (LesssonOnlineActivitySw.this.f37645g2) {
                        marginLayoutParams2.bottomMargin = 0;
                    } else {
                        marginLayoutParams2.bottomMargin = 0;
                    }
                }
            }
            View view2 = this.f37770i;
            if (view2 != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams()) != null) {
                if (iM42481pa == 2 || LesssonOnlineActivitySw.this.f37645g2) {
                    marginLayoutParams.bottomMargin = 0;
                } else {
                    marginLayoutParams.bottomMargin = insets2.bottom;
                }
            }
            C6335d.m22919d().mo22909i("NavigationSlideAnimator", this.f37762a.getHeight() + "----appBarLayout.getHeight()---" + this.f37762a.getMeasuredHeight());
            LesssonOnlineActivitySw.this.m42586Pb();
            LesssonOnlineActivitySw.this.m42549Gb();
            LesssonOnlineActivitySw.this.m42544Fb();
            LesssonOnlineActivitySw.this.m42589Qb();
            if (LesssonOnlineActivitySw.this.mo42551H() == 0) {
                LesssonOnlineActivitySw.this.m42648fa();
            }
            return insets;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$v0 */
    public class RunnableC11154v0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC11154v0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C11350s1.m43545A().m43568B() != null && !C11350s1.m43545A().m43568B().containStatus(1)) {
                LesssonOnlineActivitySw lesssonOnlineActivitySw = LesssonOnlineActivitySw.this;
                lesssonOnlineActivitySw.m42613Wb(lesssonOnlineActivitySw.f37599Q, 0);
                LesssonOnlineActivitySw.this.f37592N.setActivated(false);
                LesssonOnlineActivitySw.this.f37592N.setTextColor(LesssonOnlineActivitySw.this.getResources().getColor(C8207R.color.white));
                LesssonOnlineActivitySw lesssonOnlineActivitySw2 = LesssonOnlineActivitySw.this;
                lesssonOnlineActivitySw2.m42602Tb(lesssonOnlineActivitySw2.f37592N, LesssonOnlineActivitySw.this.getString(C8207R.string.course_online_close_video));
                LesssonOnlineActivitySw.this.f37592N.setCompoundDrawablesWithIntrinsicBounds(0, C8207R.drawable.ic_conference_video, 0, 0);
            } else {
                LesssonOnlineActivitySw.this.f37592N.setActivated(true);
                LesssonOnlineActivitySw lesssonOnlineActivitySw3 = LesssonOnlineActivitySw.this;
                lesssonOnlineActivitySw3.m42613Wb(lesssonOnlineActivitySw3.f37599Q, 8);
                if (C11330m.m43459i() == 1 && C11330m.m43458h() == 0 && C11350s1.m43554W(AccountManager.m97946E().m97969F().getPuid())) {
                    if (C11330m.m43456f() == 1) {
                        if (LesssonOnlineActivitySw.this.f37615X != null && LesssonOnlineActivitySw.this.f37615X.f37248g0 && !LesssonOnlineActivitySw.this.f37615X.f37257j0) {
                            LesssonOnlineActivitySw lesssonOnlineActivitySw4 = LesssonOnlineActivitySw.this;
                            lesssonOnlineActivitySw4.m42602Tb(lesssonOnlineActivitySw4.f37592N, LesssonOnlineActivitySw.this.getString(C8207R.string.course_online_cancel_apply_open_video));
                        } else {
                            LesssonOnlineActivitySw lesssonOnlineActivitySw5 = LesssonOnlineActivitySw.this;
                            lesssonOnlineActivitySw5.m42602Tb(lesssonOnlineActivitySw5.f37592N, LesssonOnlineActivitySw.this.getString(C8207R.string.course_online_open_video));
                        }
                        LesssonOnlineActivitySw.this.f37592N.setTextColor(LesssonOnlineActivitySw.this.getResources().getColor(C8207R.color.white));
                        LesssonOnlineActivitySw.this.f37592N.setCompoundDrawablesWithIntrinsicBounds(0, C8207R.drawable.ic_conference_video_closed, 0, 0);
                    } else {
                        LesssonOnlineActivitySw lesssonOnlineActivitySw6 = LesssonOnlineActivitySw.this;
                        lesssonOnlineActivitySw6.m42602Tb(lesssonOnlineActivitySw6.f37592N, LesssonOnlineActivitySw.this.getString(C8207R.string.course_online_open_video));
                        LesssonOnlineActivitySw.this.f37592N.setTextColor(1291845631);
                        LesssonOnlineActivitySw.this.f37592N.setCompoundDrawablesWithIntrinsicBounds(0, C8207R.drawable.ic_conference_video_cant_open, 0, 0);
                    }
                } else {
                    LesssonOnlineActivitySw lesssonOnlineActivitySw7 = LesssonOnlineActivitySw.this;
                    lesssonOnlineActivitySw7.m42602Tb(lesssonOnlineActivitySw7.f37592N, LesssonOnlineActivitySw.this.getString(C8207R.string.course_online_open_video));
                    LesssonOnlineActivitySw.this.f37592N.setTextColor(LesssonOnlineActivitySw.this.getResources().getColor(C8207R.color.white));
                    LesssonOnlineActivitySw.this.f37592N.setCompoundDrawablesWithIntrinsicBounds(0, C8207R.drawable.ic_conference_video_closed, 0, 0);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$w */
    public class C11155w implements Observer<C32518b<DataModel<CourseInfo>>> {
        public C11155w() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<DataModel<CourseInfo>> apiResponse) {
            if (apiResponse.m132376g()) {
                if (apiResponse.f125855c != null) {
                    C6335d.m22919d().m23008u().mo22909i(LesssonOnlineActivitySw.this.f37630c, "loadClazzFromServer sucess");
                    LesssonOnlineActivitySw.this.m42550Gc(LesssonOnlineActivitySw.this.m42699ua(apiResponse.f125855c.getData()));
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                C6335d.m22919d().m23008u().mo22909i(LesssonOnlineActivitySw.this.f37630c, "loadClazzFromServer error=" + apiResponse.f125856d);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$w0 */
    public class RunnableC11156w0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC11156w0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LesssonOnlineActivitySw.this.m42582Oc();
            LesssonOnlineActivitySw.this.m42555Hc();
            LesssonOnlineActivitySw.this.m42574Mc();
            LesssonOnlineActivitySw.this.m42627Zc();
            LesssonOnlineActivitySw.this.m42570Lc();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$x */
    public class DialogInterfaceOnClickListenerC11157x implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC11157x() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            LessonOnlineManager.m41732W3(LesssonOnlineActivitySw.this).m42021Y7();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$x0 */
    public class RunnableC11158x0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$count;

        public RunnableC11158x0(final int val$count) {
            this.val$count = val$count;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LesssonOnlineActivitySw.this.m42581Ob(this.val$count);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$y */
    public class C11159y implements EMCallBack {
        public C11159y() {
        }

        @Override // com.hyphenate.EMCallBack
        public void onError(int code, String error) {
            if (code == 206) {
                C8717g0.m33312u0(LesssonOnlineActivitySw.this).m33349U1(LesssonOnlineActivitySw.this);
                return;
            }
            C6518a.m23606k(LesssonOnlineActivitySw.this, "互动连接失败！" + error).m23623s();
        }

        @Override // com.hyphenate.EMCallBack
        public void onProgress(int progress, String status) {
            C6518a.m23606k(LesssonOnlineActivitySw.this, "互动连接中...").m23623s();
        }

        @Override // com.hyphenate.EMCallBack
        public void onSuccess() {
            LesssonOnlineActivitySw.this.m42542F9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$y0 */
    public class RunnableC11160y0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ IRtcEngineEventHandler.AudioVolumeInfo[] val$audioVolumeInfos;

        public RunnableC11160y0(final IRtcEngineEventHandler.AudioVolumeInfo[] val$audioVolumeInfos) {
            this.val$audioVolumeInfos = val$audioVolumeInfos;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i11;
            UserStatusData userStatusDataM43568B;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C26119y.m106919e0(LesssonOnlineActivitySw.this)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            IRtcEngineEventHandler.AudioVolumeInfo[] audioVolumeInfoArr = this.val$audioVolumeInfos;
            if (audioVolumeInfoArr != null && audioVolumeInfoArr.length > 0) {
                int i12 = 0;
                while (true) {
                    IRtcEngineEventHandler.AudioVolumeInfo[] audioVolumeInfoArr2 = this.val$audioVolumeInfos;
                    if (i12 >= audioVolumeInfoArr2.length) {
                        break;
                    }
                    IRtcEngineEventHandler.AudioVolumeInfo audioVolumeInfo = audioVolumeInfoArr2[i12];
                    if (!C11350s1.m43560d0(audioVolumeInfo.uid) && (((i11 = audioVolumeInfo.uid) != 0 && i11 != C11350s1.m43545A().f38513i) || (userStatusDataM43568B = C11350s1.m43545A().m43568B()) == null || !userStatusDataM43568B.containStatus(2))) {
                        String str = audioVolumeInfo.uid + "";
                        if (str.length() > 1 && audioVolumeInfo.volume > LessonOnlineManager.m41732W3(LesssonOnlineActivitySw.this).m41847D3() && !TextUtils.isEmpty(str)) {
                            AgoraAudioVolumeInfo agoraAudioVolumeInfoM42657ha = LesssonOnlineActivitySw.this.m42657ha(audioVolumeInfo.uid);
                            if (agoraAudioVolumeInfoM42657ha != null) {
                                agoraAudioVolumeInfoM42657ha.volume = audioVolumeInfo.volume;
                                agoraAudioVolumeInfoM42657ha.updateTime = System.currentTimeMillis();
                            } else {
                                LesssonOnlineActivitySw.this.f37620Y1.add(new AgoraAudioVolumeInfo(audioVolumeInfo.uid, audioVolumeInfo.volume, System.currentTimeMillis()));
                            }
                            if (!LesssonOnlineActivitySw.this.f37623Z1) {
                                LesssonOnlineActivitySw.this.f37660l2.sendEmptyMessage(1008);
                            }
                        }
                    }
                    i12++;
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$z */
    public class C11161z implements InterfaceC40499d<EMGroup> {
        public C11161z() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(EMGroup emGroup) {
            if (emGroup != null && !TextUtils.isEmpty(emGroup.getOwner())) {
                LesssonOnlineActivitySw.this.m42693sb();
            } else {
                LesssonOnlineActivitySw lesssonOnlineActivitySw = LesssonOnlineActivitySw.this;
                C6518a.m23606k(lesssonOnlineActivitySw, lesssonOnlineActivitySw.getString(C8207R.string.course_online_other_class_tip)).m23623s();
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw$z0 */
    public class C11162z0 implements C24197p.h {
        public C11162z0() {
        }

        @Override // com.chaoxing.study.contacts.manager.C24197p.h
        /* renamed from: b */
        public void mo40634b(ContactPersonInfo personInfo) {
            if (C26119y.m106919e0(LesssonOnlineActivitySw.this) || personInfo == null) {
                return;
            }
            String string = LesssonOnlineActivitySw.this.f37676r.getText().toString();
            if (TextUtils.isEmpty(string)) {
                return;
            }
            if (!string.contains(",")) {
                if (TextUtils.equals(personInfo.getPuid(), string)) {
                    String showName = personInfo.getShowName();
                    LesssonOnlineActivitySw lesssonOnlineActivitySw = LesssonOnlineActivitySw.this;
                    lesssonOnlineActivitySw.m42602Tb(lesssonOnlineActivitySw.f37676r, showName);
                    return;
                }
                return;
            }
            if (string.contains("," + personInfo.getPuid() + ",")) {
                string = string.replace("," + personInfo.getPuid() + ",", "," + personInfo.getShowName() + ",");
            } else {
                if (string.endsWith("," + personInfo.getPuid())) {
                    string = string.substring(0, string.length() - ("," + personInfo.getPuid()).length()).concat("," + personInfo.getShowName());
                } else {
                    if (string.startsWith(personInfo.getPuid() + ",")) {
                        string = string.replaceFirst(personInfo.getPuid() + ",", personInfo.getShowName() + ",");
                    }
                }
            }
            LesssonOnlineActivitySw lesssonOnlineActivitySw2 = LesssonOnlineActivitySw.this;
            lesssonOnlineActivitySw2.m42602Tb(lesssonOnlineActivitySw2.f37676r, string);
        }

        @Override // com.chaoxing.study.contacts.manager.C24197p.h
        /* renamed from: a */
        public void mo40633a() {
        }
    }

    private void init() throws Resources.NotFoundException {
        this.f37649i = this;
        this.f37593N1 = findViewById(C8207R.id.main);
        ImageView imageView = (ImageView) findViewById(C8207R.id.ivShot);
        this.f37577F1 = imageView;
        imageView.setAlpha(0.0f);
        this.f37659l1 = (ConstraintLayout) findViewById(C8207R.id.layout_root);
        this.f37621Z = (AppBarLayout) findViewById(C8207R.id.appBarLayout);
        m42713y9();
        this.f37624a0 = (RelativeLayout) findViewById(C8207R.id.rl_title);
        this.f37627b0 = (RelativeLayout) findViewById(C8207R.id.rlIndecator);
        this.f37587K1 = (LinearLayout) findViewById(C8207R.id.ll_note_editor);
        this.f37631c0 = (LinearLayout) findViewById(C8207R.id.ll_bottom);
        this.f37613W0 = (ImageView) findViewById(C8207R.id.iv_oritation);
        ImageView imageView2 = (ImageView) findViewById(C8207R.id.iv_help);
        this.f37616X0 = imageView2;
        m42613Wb(imageView2, 8);
        this.f37616X0.setOnClickListener(this.f37687u2);
        HelpMessageView helpMessageView = (HelpMessageView) findViewById(C8207R.id.helpView);
        this.f37674q1 = helpMessageView;
        helpMessageView.setListener(this);
        this.f37589L1 = (LinearLayout) findViewById(C8207R.id.ll_addNote);
        this.f37695x1 = (RelativeLayout) findViewById(C8207R.id.rl_handup);
        this.f37698y1 = (ImageView) findViewById(C8207R.id.iv_handup);
        this.f37701z1 = (ImageView) findViewById(C8207R.id.iv_handup_status);
        this.f37561A1 = (TextView) findViewById(C8207R.id.tv_handup);
        this.f37567C0 = (RelativeLayout) findViewById(C8207R.id.rl_center);
        ImageView imageView3 = (ImageView) findViewById(C8207R.id.iv_voice);
        this.f37607U = imageView3;
        imageView3.setOnClickListener(this.f37687u2);
        this.f37652j = (ImageView) findViewById(C8207R.id.iv_back);
        TextView textView = (TextView) findViewById(C8207R.id.tv_tile);
        this.f37655k = textView;
        textView.setActivated(false);
        this.f37658l = (TextView) findViewById(C8207R.id.tv_time);
        TextView textView2 = (TextView) findViewById(C8207R.id.tv_right);
        this.f37661m = textView2;
        m42598Sb(textView2, C8207R.string.course_online_leave);
        this.f37664n = (MicStatusView) findViewById(C8207R.id.iv_mic);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(C8207R.id.rl_mic_status);
        this.f37611V1 = relativeLayout;
        relativeLayout.setOnClickListener(this.f37687u2);
        this.f37667o = (MicStatusView) findViewById(C8207R.id.iv_mic_status);
        TextView textView3 = (TextView) findViewById(C8207R.id.tv_mic);
        this.f37670p = textView3;
        textView3.setActivated(true);
        this.f37599Q = (RelativeLayout) findViewById(C8207R.id.rl_camera);
        View viewFindViewById = findViewById(C8207R.id.viewBackGroup);
        this.f37602R1 = viewFindViewById;
        m42613Wb(viewFindViewById, 8);
        RelativeLayout relativeLayout2 = (RelativeLayout) findViewById(C8207R.id.rl_more);
        this.f37594O = relativeLayout2;
        m42613Wb(relativeLayout2, 8);
        this.f37594O.setOnClickListener(this.f37687u2);
        this.f37677r1 = (TextView) findViewById(C8207R.id.tv_recordStatus);
        this.f37680s1 = (LinearLayout) findViewById(C8207R.id.ll_recordStatus);
        this.f37683t1 = (ImageView) findViewById(C8207R.id.ic_arrow_record);
        this.f37680s1.setOnClickListener(this.f37687u2);
        this.f37683t1.setOnClickListener(this.f37687u2);
        this.f37686u1 = (LottieAnimationView) findViewById(C8207R.id.lottieAnimationView);
        View viewFindViewById2 = findViewById(C8207R.id.viewLeaveGroup);
        this.f37600Q1 = viewFindViewById2;
        this.f37604S1 = (TextView) viewFindViewById2.findViewById(C8207R.id.tv_counting_time_tip);
        this.f37606T1 = (TextView) this.f37600Q1.findViewById(C8207R.id.tv_immite_back);
        m42613Wb(this.f37600Q1, 8);
        this.f37689v1 = (TextView) findViewById(C8207R.id.tv_more);
        this.f37599Q.setOnClickListener(this.f37687u2);
        m42613Wb(this.f37599Q, 8);
        this.f37673q = (TextView) findViewById(C8207R.id.tv_screen_share);
        RelativeLayout relativeLayout3 = (RelativeLayout) findViewById(C8207R.id.rl_video_bottom);
        this.f37590M = relativeLayout3;
        m42613Wb(relativeLayout3, 0);
        this.f37590M.setOnClickListener(this.f37687u2);
        TextView textView4 = (TextView) findViewById(C8207R.id.tv_video_bottom);
        this.f37592N = textView4;
        textView4.setActivated(true);
        m42538Ea();
        this.f37694x = (TextView) findViewById(C8207R.id.tv_member);
        View viewFindViewById3 = findViewById(C8207R.id.viewLoading);
        this.f37641f1 = viewFindViewById3;
        m42613Wb(viewFindViewById3, 8);
        this.f37609V = (CirclePageIndicator) findViewById(C8207R.id.vIndicator);
        this.f37612W = (TextView) findViewById(C8207R.id.vIndicatorText);
        this.f37601R = (MeetViewPager) findViewById(C8207R.id.viewPager);
        this.f37697y = (RelativeLayout) findViewById(C8207R.id.rl_chat);
        this.f37700z = (RelativeLayout) findViewById(C8207R.id.rl_speak_request);
        this.f37560A = (RelativeLayout) findViewById(C8207R.id.rl_member);
        this.f37563B = (RelativeLayout) findViewById(C8207R.id.rl_screen_share);
        this.f37568C1 = (LinearLayout) findViewById(C8207R.id.ll_request);
        View viewFindViewById4 = findViewById(C8207R.id.v_request_tip);
        this.f37571D1 = viewFindViewById4;
        m42613Wb(viewFindViewById4, 8);
        RelativeLayout relativeLayout4 = (RelativeLayout) findViewById(C8207R.id.rl_request_tip);
        this.f37574E1 = relativeLayout4;
        m42613Wb(relativeLayout4, 8);
        this.f37574E1.setOnClickListener(this.f37687u2);
        m42613Wb(this.f37568C1, 8);
        LinearLayout linearLayout = (LinearLayout) findViewById(C8207R.id.ll_raiseHand);
        this.f37566C = linearLayout;
        m42613Wb(linearLayout, 8);
        LinearLayout linearLayout2 = (LinearLayout) findViewById(C8207R.id.ll_raiseHand4Video);
        this.f37570D = linearLayout2;
        m42613Wb(linearLayout2, 8);
        this.f37576F = (TextView) findViewById(C8207R.id.tv_raiseHand4Video);
        LinearLayout linearLayout3 = (LinearLayout) findViewById(C8207R.id.ll_raiseHand4Screen);
        this.f37573E = linearLayout3;
        m42613Wb(linearLayout3, 8);
        this.f37578G = (TextView) findViewById(C8207R.id.tv_raiseHand4Screen);
        LinearLayout linearLayout4 = (LinearLayout) findViewById(C8207R.id.ll_close);
        this.f37580H = linearLayout4;
        linearLayout4.setOnClickListener(this.f37687u2);
        LinearLayout linearLayout5 = (LinearLayout) findViewById(C8207R.id.ll_waitingMember);
        this.f37582I = linearLayout5;
        m42613Wb(linearLayout5, 8);
        this.f37584J = (TextView) findViewById(C8207R.id.tv_waitingMembers);
        RaiseHandListView raiseHandListView = (RaiseHandListView) findViewById(C8207R.id.raiseHandListView);
        this.f37564B1 = raiseHandListView;
        m42613Wb(raiseHandListView, 8);
        this.f37564B1.setOnOperateRaiseHandListener(this);
        this.f37586K = (TextView) findViewById(C8207R.id.tv_raiseHand);
        LessonGroupView lessonGroupView = (LessonGroupView) findViewById(C8207R.id.groupView);
        this.f37671p1 = lessonGroupView;
        m42613Wb(lessonGroupView, 8);
        this.f37614W1 = (RelativeLayout) findViewById(C8207R.id.chat_container);
        this.f37566C.setOnClickListener(this.f37687u2);
        this.f37570D.setOnClickListener(this.f37687u2);
        this.f37573E.setOnClickListener(this.f37687u2);
        this.f37582I.setOnClickListener(this.f37687u2);
        this.f37577F1.setOnClickListener(this.f37687u2);
        this.f37671p1.setOnGroupClickListener(this);
        this.f37671p1.f38585k.setChecked(false);
        m42558Ib();
        this.f37596P = (LinearLayout) findViewById(C8207R.id.vg_mic);
        this.f37697y.setOnClickListener(this.f37687u2);
        this.f37560A.setOnClickListener(this.f37687u2);
        this.f37563B.setOnClickListener(this.f37687u2);
        this.f37596P.setOnClickListener(this.f37687u2);
        this.f37695x1.setOnClickListener(this.f37687u2);
        this.f37701z1.setOnClickListener(this.f37687u2);
        this.f37606T1.setOnClickListener(this.f37687u2);
        MeetingPageAdapter meetingPageAdapter = new MeetingPageAdapter(this);
        this.f37605T = meetingPageAdapter;
        meetingPageAdapter.m43417t(this);
        this.f37605T.m43418u(this.f37617X1);
        this.f37605T.m43416s(this.f37603S);
        this.f37601R.setAdapter(this.f37605T);
        this.f37601R.setViewTouchListener(new C11108g());
        this.f37601R.setOffscreenPageLimit(1);
        this.f37609V.setViewPager(this.f37601R);
        this.f37609V.setOnPageChangeListener(this);
        TextView textView5 = (TextView) findViewById(C8207R.id.tv_speeker_list);
        this.f37676r = textView5;
        textView5.setAlpha(0.0f);
        this.f37652j.setOnClickListener(this.f37687u2);
        this.f37661m.setOnClickListener(this.f37687u2);
        this.f37602R1.setOnClickListener(this.f37687u2);
        this.f37589L1.setOnClickListener(this.f37687u2);
        this.f37613W0.setOnClickListener(this.f37687u2);
        this.f37682t = (TextView) findViewById(C8207R.id.tv_unread);
        this.f37685u = (TextView) findViewById(C8207R.id.tv_unread2);
        LessonOnlineManager lessonOnlineManagerM41732W3 = LessonOnlineManager.m41732W3(this);
        this.f37615X = lessonOnlineManagerM41732W3;
        lessonOnlineManagerM41732W3.m42006X1(this);
        mo33203p5();
        m42543Fa();
        m42534Da();
        mo33212z7();
        C11350s1.m43545A().m43616w().observe(this, new C11111h());
        m42634bb();
        m42630ab();
        m42625Za();
        m42638cb();
        this.f37608U1 = (FrameLayout) findViewById(C8207R.id.fl_barrage);
        findViewById(C8207R.id.viewPager).setOnTouchListener(new View.OnTouchListener() { // from class: com.chaoxing.mobile.conferencesw.s0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return LesssonOnlineActivitySw.m42509x5(this.f38497a, view, motionEvent);
            }
        });
        m42616Xa();
    }

    /* renamed from: Ca */
    public final void m42529Ca() {
        LessonOnlineManager.f37151i2 = 1;
        m42613Wb(this.f37674q1, 8);
        if (this.f37610V0) {
            m42678nc(C11350s1.m43547D(AccountManager.m97946E().m97969F().getPuid()));
            m42558Ib();
            if (C11350s1.m43557a0(C11350s1.m43547D(AccountManager.m97946E().m97969F().getPuid()))) {
                LessonOnlineManager lessonOnlineManager = this.f37615X;
                if (lessonOnlineManager.f37209Q == null && lessonOnlineManager.f37205O != null) {
                    if (C11350s1.m43563i0(C11350s1.m43547D(AccountManager.m97946E().m97969F().getPuid()))) {
                        this.f37674q1.m43638c();
                        m42613Wb(this.f37674q1, 0);
                    }
                    this.f37671p1.m43640b();
                    m42662ic();
                    m42549Gb();
                }
            } else {
                LessonOnlineManager lessonOnlineManager2 = this.f37615X;
                if (lessonOnlineManager2.f37209Q == null && lessonOnlineManager2.f37205O != null) {
                    LessonOnlineManager.m41732W3(this).m41905K5();
                    m42552H9(this.f37615X.m42087g3());
                }
            }
            m42712xc();
            m42581Ob(C11350s1.m43545A().m43573L().size());
            UserStatusData userStatusDataM43570I = C11350s1.m43545A().m43570I(C11350s1.m43545A().f38513i);
            if (C11350s1.m43557a0(userStatusDataM43570I == null ? MeetRole.STUDENT : userStatusDataM43570I.getRole())) {
                this.f37655k.setActivated(false);
            } else {
                this.f37655k.setActivated(true);
            }
            m42590Qc(userStatusDataM43570I);
            if (userStatusDataM43570I != null) {
                m42587Pc(userStatusDataM43570I);
                m42636bd(userStatusDataM43570I);
                m42682oc(userStatusDataM43570I);
            }
            m42614Wc();
            m42574Mc();
        }
    }

    /* renamed from: La */
    public final boolean m42568La(List<UserStatusData> list) {
        if (list != null && !list.isEmpty()) {
            Iterator<UserStatusData> it = list.iterator();
            while (it.hasNext()) {
                if (!it.next().containStatus(1)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: Lb */
    public final void m42569Lb(boolean mIsFullScreen) {
        if (mIsFullScreen) {
            if (this.f37565B2 != null) {
                m42617Xb(this.f37611V1, !r4.f38063x);
            } else {
                m42617Xb(this.f37611V1, true);
            }
        } else {
            m42617Xb(this.f37611V1, false);
        }
        if (this.f37611V1.getLayoutParams() == null) {
            return;
        }
        if (m42368Ka()) {
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.f37611V1.getLayoutParams();
            ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = (Math.max(C6515e.m23596a(this).getWidth(), C6515e.m23596a(this).getHeight()) - C6515e.m23599d(this)) - ((int) C6514d.m23592a(this, getResources().getDimension(C8207R.dimen.dp_16_lesson_mic_status)));
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = (int) C6514d.m23592a(this, 20.0f);
            this.f37611V1.setLayoutParams(layoutParams);
            return;
        }
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) this.f37611V1.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = 0;
        ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = (int) C6514d.m23592a(this, 70.0f);
        this.f37611V1.setLayoutParams(layoutParams2);
    }

    @Override // com.chaoxing.mobile.conferencesw.view.RaiseHandListView.InterfaceC11406e
    /* renamed from: P2 */
    public void mo42583P2(int selectType) {
        if (selectType == 0) {
            LessonOnlineManager.m41732W3(this).m42162o7(1);
        } else if (selectType == 1) {
            LessonOnlineManager.m41732W3(this).m42179q7(1);
        } else if (selectType == 2) {
            LessonOnlineManager.m41732W3(this).m42171p7(1);
        }
    }

    /* renamed from: Pc */
    public final void m42587Pc(UserStatusData userStatusData) {
        if (userStatusData.containStatus(2)) {
            if (this.f37670p.isActivated()) {
                return;
            }
            this.f37671p1.f38585k.setChecked(false);
            this.f37670p.setActivated(true);
            m42602Tb(this.f37670p, getString(C8207R.string.course_online_unmute_voice));
            return;
        }
        if (this.f37670p.isActivated()) {
            this.f37671p1.f38585k.setChecked(true);
            this.f37670p.setActivated(false);
            if (C11330m.m43460j() == 1 && C11330m.m43457g() != 1 && C11330m.m43455e() != 0 && C11350s1.m43554W(AccountManager.m97946E().m97969F().getPuid())) {
                LessonOnlineManager lessonOnlineManager = this.f37615X;
                if (lessonOnlineManager.f37254i0) {
                    m42602Tb(this.f37670p, getString(lessonOnlineManager.f37263l0 ? C8207R.string.course_online_mute_voice : C8207R.string.course_online_exit_voice));
                    return;
                }
            }
            m42602Tb(this.f37670p, getString(C8207R.string.course_online_mute_voice));
        }
    }

    /* renamed from: Wa */
    public final boolean m42612Wa(List<PageViewData> tempPageViewData) {
        if (tempPageViewData == null || this.f37603S.size() != tempPageViewData.size()) {
            return true;
        }
        for (int i11 = 0; i11 < this.f37603S.size(); i11++) {
            PageViewData pageViewData = this.f37603S.get(i11);
            PageViewData pageViewData2 = tempPageViewData.get(i11);
            if (pageViewData == null || pageViewData2 == null || pageViewData2.isEmpty() || pageViewData.isChangeUser(pageViewData2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: X9 */
    public final void m42615X9() {
        LessonOnlineManager.f37151i2 = 1;
        LessonOnlineManager lessonOnlineManager = this.f37615X;
        lessonOnlineManager.m42219v2(lessonOnlineManager.m41872G4());
        m42581Ob(C11350s1.m43545A().m43573L().size());
    }

    /* renamed from: bd */
    public final void m42636bd(UserStatusData userStatusData) {
        if (!userStatusData.containStatus(1)) {
            if (this.f37592N.isActivated()) {
                m42613Wb(this.f37599Q, 0);
                this.f37592N.setActivated(false);
                this.f37592N.setTextColor(getResources().getColor(C8207R.color.white));
                m42602Tb(this.f37592N, getString(C8207R.string.course_online_close_video));
                this.f37592N.setCompoundDrawablesWithIntrinsicBounds(0, C8207R.drawable.ic_conference_video, 0, 0);
                return;
            }
            return;
        }
        if (this.f37592N.isActivated()) {
            return;
        }
        this.f37592N.setActivated(true);
        m42613Wb(this.f37599Q, 8);
        if (C11330m.m43459i() != 1 || C11330m.m43458h() != 0 || !C11350s1.m43554W(AccountManager.m97946E().m97969F().getPuid())) {
            m42602Tb(this.f37592N, getString(C8207R.string.course_online_open_video));
            this.f37592N.setTextColor(getResources().getColor(C8207R.color.white));
            this.f37592N.setCompoundDrawablesWithIntrinsicBounds(0, C8207R.drawable.ic_conference_video_closed, 0, 0);
        } else {
            if (C11330m.m43456f() != 1) {
                m42602Tb(this.f37592N, getString(C8207R.string.course_online_open_video));
                this.f37592N.setTextColor(1291845631);
                this.f37592N.setCompoundDrawablesWithIntrinsicBounds(0, C8207R.drawable.ic_conference_video_cant_open, 0, 0);
                return;
            }
            LessonOnlineManager lessonOnlineManager = this.f37615X;
            if (lessonOnlineManager == null || !lessonOnlineManager.f37248g0) {
                m42602Tb(this.f37592N, getString(C8207R.string.course_online_open_video));
            } else {
                m42602Tb(this.f37592N, getString(C8207R.string.course_online_cancel_apply_open_video));
            }
            this.f37592N.setTextColor(getResources().getColor(C8207R.color.white));
            this.f37592N.setCompoundDrawablesWithIntrinsicBounds(0, C8207R.drawable.ic_conference_video_closed, 0, 0);
        }
    }

    @Override // com.chaoxing.mobile.conferencesw.view.RaiseHandListView.InterfaceC11406e
    /* renamed from: h2 */
    public void mo42655h2(int selectType) {
        if (selectType == 0) {
            LessonOnlineManager.m41732W3(this).m42162o7(2);
        } else if (selectType == 1) {
            LessonOnlineManager.m41732W3(this).m42179q7(2);
        } else if (selectType == 2) {
            LessonOnlineManager.m41732W3(this).m42171p7(2);
        }
    }

    /* renamed from: ib */
    public final void m42661ib() {
        m42659hc(false);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        this.f37585J1 = true;
        super.onPause();
        LessonOnlineManager.m41732W3(getApplicationContext()).m42215u7();
        m42536Dc();
        m42522Ab();
        LessonOnlineDialog lessonOnlineDialog = this.f37692w1;
        if (lessonOnlineDialog == null || !lessonOnlineDialog.isShowing()) {
            return;
        }
        this.f37692w1.dismiss();
    }

    /* renamed from: ua */
    public final Clazz m42699ua(CourseInfo data) {
        Clazz clazz = null;
        if (data == null) {
            return null;
        }
        if (!C33960f.m137127c(data.getClassId())) {
            clazz = new Clazz();
            clazz.setId(data.getClassId());
            clazz.name = data.getClazzName();
            clazz.chatid = data.getChatid();
            clazz.bbsid = data.getBbsid();
            clazz.roletype = data.getRole();
            Course course = new Course();
            course.f23564id = data.getCourseId();
            course.name = data.getCourseName();
            course.bbsid = data.getBbsid();
            course.role = data.getRole();
            course.teacherfactor = data.getTeacherfactor();
            course.personid = data.getPersonid();
            clazz.course = course;
            course.isCourseSquare = data.getIsCourseSquare();
            course.courseSquareUrl = data.getCourseSquareUrl();
            Course course2 = clazz.course;
            if (course2 != null && !C26117w.m106867s(course2.f23564id) && course.isCourseSquare != 1) {
                C11559b.m44301l(this).m44308m(clazz);
            }
        }
        return clazz;
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: w7 */
    public void mo33210w7(int role, TokenInfo tokenInfo, LessonGroupData lessonGroupData) {
        if (role == 1) {
            if (tokenInfo == null && lessonGroupData != null) {
                m42617Xb(this.f37671p1, true);
            }
        } else if (tokenInfo == null) {
            m42617Xb(this.f37671p1, false);
        }
        m42682oc(C11350s1.m43545A().m43568B());
        m42558Ib();
    }

    /* renamed from: s5 */
    public static /* synthetic */ void m42489s5(LesssonOnlineActivitySw lesssonOnlineActivitySw) {
        C11417e c11417e = lesssonOnlineActivitySw.f37702z2;
        if (c11417e != null) {
            c11417e.m43846c(LessonOnlineManager.m41732W3(lesssonOnlineActivitySw).m42062d4());
        }
    }

    /* renamed from: x5 */
    public static /* synthetic */ boolean m42509x5(LesssonOnlineActivitySw lesssonOnlineActivitySw, View view, MotionEvent motionEvent) {
        LessonBarrageFragment lessonBarrageFragment = lesssonOnlineActivitySw.f37565B2;
        if (lessonBarrageFragment == null) {
            return false;
        }
        lessonBarrageFragment.m42975M9(view, motionEvent);
        return false;
    }

    /* renamed from: y5 */
    public static /* synthetic */ void m42513y5(LesssonOnlineActivitySw lesssonOnlineActivitySw, boolean z11, DialogInterface dialogInterface, int i11) {
        if (z11) {
            lesssonOnlineActivitySw.finish();
        } else {
            lesssonOnlineActivitySw.getClass();
        }
    }

    /* renamed from: A9 */
    public final void m42520A9() {
        m42524B9(!this.f37635d1);
    }

    /* renamed from: Ac */
    public void m42523Ac() {
        DialogC8106g dialogC8106g = new DialogC8106g(this);
        dialogC8106g.m31044y(C8207R.string.course_online_teacher_not_allowed_leave);
        dialogC8106g.m31026K(C8207R.string.common_dialog_know, new DialogInterfaceOnClickListenerC11127m0());
        dialogC8106g.show();
    }

    /* renamed from: Bb */
    public final void m42526Bb() {
        AppBarLayout appBarLayout = this.f37621Z;
        if (appBarLayout == null || appBarLayout.getViewTreeObserver() == null) {
            return;
        }
        this.f37621Z.getViewTreeObserver().removeOnGlobalLayoutListener(this.f37684t2);
    }

    /* renamed from: Bc */
    public final void m42527Bc(List<ContactPersonInfo> contactPersonInfos) {
        if (contactPersonInfos == null || contactPersonInfos.isEmpty()) {
            m42613Wb(this.f37582I, 8);
            return;
        }
        String str = contactPersonInfos.size() + "人正在 等候室";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-1), str.length() - 3, str.length(), 34);
        this.f37584J.setText(spannableStringBuilder);
        m42613Wb(this.f37582I, 0);
    }

    /* renamed from: C9 */
    public final void m42528C9(boolean fullSceen, boolean checkDeskPage) {
        LessonGroupView lessonGroupView = this.f37671p1;
        if (lessonGroupView != null && lessonGroupView.getVisibility() == 0 && fullSceen) {
            this.f37660l2.sendEmptyMessageDelayed(1009, 3000L);
            return;
        }
        if (fullSceen && checkDeskPage) {
            fullSceen = false;
        }
        this.f37660l2.removeMessages(1009);
        if (fullSceen) {
            m42613Wb(this.f37574E1, 8);
            m42613Wb(this.f37568C1, 8);
        } else {
            m42712xc();
        }
        if (C11350s1.m43563i0(C11350s1.m43547D(AccountManager.m97946E().m97969F().getPuid())) || LessonOnlineManager.m41732W3(this).f37209Q == null || fullSceen) {
            m42613Wb(this.f37616X0, 8);
        } else {
            m42613Wb(this.f37616X0, 0);
        }
        m42613Wb(this.f37589L1, fullSceen ? 8 : 0);
        this.f37635d1 = fullSceen;
        m42651ga(Boolean.valueOf(fullSceen));
        if (!fullSceen) {
            this.f37660l2.sendEmptyMessageDelayed(1009, 3000L);
        }
        m42533D9();
        m42578Nc();
        m42599Sc();
    }

    /* renamed from: Cb */
    public final void m42530Cb() {
        ArrayList<String> arrayList = new ArrayList<>();
        if (Build.VERSION.SDK_INT >= 31) {
            if (ContextCompat.checkSelfPermission(this, "android.permission.ACCESS_COARSE_LOCATION") != 0 || ContextCompat.checkSelfPermission(this, "android.permission.ACCESS_FINE_LOCATION") != 0) {
                arrayList.add("android.permission.ACCESS_COARSE_LOCATION");
                arrayList.add("android.permission.ACCESS_FINE_LOCATION");
            }
            if (ContextCompat.checkSelfPermission(this, "android.permission.BLUETOOTH_SCAN") == 0 && ContextCompat.checkSelfPermission(this, "android.permission.BLUETOOTH_ADVERTISE") == 0 && ContextCompat.checkSelfPermission(this, "android.permission.BLUETOOTH_CONNECT") == 0) {
                arrayList.clear();
            } else {
                arrayList.add("android.permission.BLUETOOTH_SCAN");
                arrayList.add("android.permission.BLUETOOTH_ADVERTISE");
                arrayList.add("android.permission.BLUETOOTH_CONNECT");
            }
        } else if (ContextCompat.checkSelfPermission(this, "android.permission.ACCESS_COARSE_LOCATION") != 0 || ContextCompat.checkSelfPermission(this, "android.permission.ACCESS_FINE_LOCATION") != 0) {
            arrayList.add("android.permission.ACCESS_COARSE_LOCATION");
            arrayList.add("android.permission.ACCESS_FINE_LOCATION");
        }
        if (arrayList.isEmpty()) {
            m42535Db();
        } else {
            m42626Zb(arrayList);
        }
    }

    @Override // com.chaoxing.mobile.conferencesw.view.LessonOnlineDialog.InterfaceC11366d
    /* renamed from: D0 */
    public void mo42532D0(String text) {
        if (TextUtils.equals(text, getString(C8207R.string.course_online_chat))) {
            m42658hb();
            return;
        }
        if (TextUtils.equals(text, getString(C8207R.string.group_live))) {
            m42564K9();
            return;
        }
        if (TextUtils.equals(text, getString(C8207R.string.course_online_audio_request))) {
            m42585Pa();
            return;
        }
        if (TextUtils.equals(text, getString(C8207R.string.course_online_record))) {
            m42567L9();
            return;
        }
        if (TextUtils.equals(text, getString(C8207R.string.course_online_person_compare))) {
            SelectPersonFragment.m41472y9(this, m42669la());
            return;
        }
        if (TextUtils.equals(text, getString(C8207R.string.common_feedback))) {
            m42653gc();
            return;
        }
        if (TextUtils.equals(text, getString(C8207R.string.common_setting))) {
            m42686qb();
            return;
        }
        if (TextUtils.equals(text, getString(C8207R.string.course_task_sign))) {
            m42604U9();
            return;
        }
        if (TextUtils.equals(text, getString(C8207R.string.course_task_vote))) {
            m42611W9();
            return;
        }
        if (TextUtils.equals(text, getString(C8207R.string.course_task_select_person))) {
            m42600T9();
            return;
        }
        if (TextUtils.equals(text, getString(C8207R.string.course_task_topic_discuss))) {
            m42592R9();
            return;
        }
        if (TextUtils.equals(text, getString(C8207R.string.attach_test_mission))) {
            m42407V9();
            return;
        }
        if (TextUtils.equals(text, getString(C8207R.string.course_task_question))) {
            m42596S9();
            return;
        }
        if (TextUtils.equals(text, getString(C8207R.string.course_online_group_talk))) {
            C23366y.m93668b(this, String.format(LessonMemberSwFragment.f37047a1, LessonOnlineManager.m41732W3(getApplicationContext()).m41976T4(), LessonOnlineManager.m41732W3(getApplicationContext()).m42184r3()));
        } else if (TextUtils.equals(text, getString(C8207R.string.course_task_active_list))) {
            m42387Q9();
        } else if (TextUtils.equals(text, getString(C8207R.string.common_float_view))) {
            m42661ib();
        } else if (TextUtils.equals(text, getString(C8207R.string.course_online_activity))) {
            m42664jb();
        }
    }

    /* renamed from: D9 */
    public final void m42533D9() {
        MeetMainView meetMainViewM43409l;
        MeetingPageAdapter meetingPageAdapter = this.f37605T;
        if (meetingPageAdapter == null || (meetMainViewM43409l = meetingPageAdapter.m43409l()) == null) {
            return;
        }
        meetMainViewM43409l.setIsFullScreen(this.f37635d1);
    }

    /* renamed from: Db */
    public final void m42535Db() {
        if (ContextCompat.checkSelfPermission(this, "android.permission.READ_PHONE_STATE") != 0) {
            C6335d.m22919d().m23008u().mo22909i(this.f37630c, "READ_PHONE_STATE = !PERMISSION_GRANTED");
        }
        this.f37679s.m158743q("android.permission.READ_PHONE_STATE").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.conferencesw.k0
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                LesssonOnlineActivitySw.m42437f5(this.f38370a, (Boolean) obj);
            }
        });
    }

    /* renamed from: Dc */
    public void m42536Dc() {
        if (this.f37647h1 == null || !this.f37681s2) {
            return;
        }
        this.f37644g1.unregisterListener(this.f37678r2);
        this.f37681s2 = false;
    }

    /* renamed from: Ea */
    public final void m42538Ea() {
        this.f37588L = findViewById(C8207R.id.tv_live_status);
    }

    /* renamed from: Ec */
    public final void m42540Ec(boolean fullSceen) {
        if (this.f37629b2.isRunning() || this.f37633c2.isRunning()) {
            return;
        }
        if (!fullSceen) {
            m42621Yb();
            m42631ac();
            return;
        }
        m42710xa();
        RelativeLayout relativeLayout = this.f37614W1;
        if (relativeLayout == null || relativeLayout.getVisibility() != 0) {
            m42714ya();
        } else {
            m42631ac();
        }
    }

    @Override // com.chaoxing.mobile.conferencesw.layout.MeetingPageAdapter.InterfaceC11323e
    /* renamed from: F */
    public void mo42541F(UserStatusData statusData) {
        if (this.f37597P0 != 0) {
            LessonOnlineManager.m41732W3(getApplicationContext()).m42215u7();
            return;
        }
        if (getLifecycle() != null && getLifecycle().getCurrentState() != null) {
            Lifecycle.State currentState = getLifecycle().getCurrentState();
            if (!currentState.isAtLeast(Lifecycle.State.STARTED) && !currentState.isAtLeast(Lifecycle.State.RESUMED)) {
                C6335d.m22919d().mo22907e(this.f37630c, "showMiniumVideo not isAtLeast = " + currentState);
                return;
            }
        }
        if (statusData == null) {
            LessonOnlineManager.m41732W3(getApplicationContext()).m42215u7();
        } else {
            LessonOnlineManager.m41732W3(getApplicationContext()).m42120j9(statusData, LessonOnlineManager.f37151i2);
        }
    }

    /* renamed from: F9 */
    public final void m42542F9() {
        C0139f c0139fM33295m0 = C8717g0.m33295m0(this.f37615X.f37286t);
        if (c0139fM33295m0 == null || TextUtils.isEmpty(c0139fM33295m0.m698j())) {
            m42547G9();
        } else {
            m42693sb();
        }
    }

    /* renamed from: Fa */
    public final void m42543Fa() {
        this.f37664n.setFrom(1);
        this.f37667o.setFrom(1);
        if (this.f37610V0) {
            return;
        }
        if (this.f37622Z0 == 1) {
            this.f37664n.setVolume(0);
            this.f37667o.setVolume(0);
            m42598Sb(this.f37670p, C8207R.string.course_online_mute_voice);
        } else {
            this.f37664n.setVolume(-1);
            this.f37667o.setVolume(-1);
            m42598Sb(this.f37670p, C8207R.string.course_online_unmute_voice);
        }
    }

    /* renamed from: Fb */
    public final void m42544Fb() {
        RelativeLayout relativeLayout = this.f37614W1;
        if (relativeLayout != null) {
            relativeLayout.post(new RunnableC11142r0());
        }
    }

    /* renamed from: Fc */
    public final void m42545Fc(String toString) {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(LessonOnlineManager.f37156n2, LessonOnlineManager.m41732W3(this).m41976T4()));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setPostFields(m42685qa(toString));
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: Ga */
    public final void m42548Ga() {
        if (this.f37610V0) {
            initData();
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(this.f37630c, "initPermissions...");
        this.f37679s = new C38876c(this);
        final ArrayList arrayList = new ArrayList(2);
        this.f37679s.m158744r("android.permission.CAMERA", "android.permission.RECORD_AUDIO").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.conferencesw.q0
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                LesssonOnlineActivitySw.m42501v5(this.f38480a, arrayList, (C38875b) obj);
            }
        });
    }

    /* renamed from: Gb */
    public final void m42549Gb() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        LessonGroupView lessonGroupView = this.f37671p1;
        if (lessonGroupView == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) lessonGroupView.getLayoutParams()) == null) {
            return;
        }
        if (m42368Ka()) {
            marginLayoutParams.topMargin = 0;
        } else {
            marginLayoutParams.topMargin = this.f37621Z.getMeasuredHeight();
            marginLayoutParams.bottomMargin = this.f37631c0.getPaddingBottom();
        }
    }

    /* renamed from: Gc */
    public final void m42550Gc(Clazz clazz) {
        if (clazz != null) {
            Intent intent = new Intent(this, (Class<?>) ClassTopicDiscussionActivity.class);
            Bundle bundle = new Bundle();
            bundle.putParcelable("course", clazz.course);
            bundle.putParcelable("curClazz", clazz);
            intent.putExtras(bundle);
            startActivity(intent);
        }
    }

    @Override // com.chaoxing.mobile.conferencesw.layout.MeetingPageAdapter.InterfaceC11323e
    /* renamed from: H */
    public int mo42551H() {
        MeetViewPager meetViewPager = this.f37601R;
        if (meetViewPager != null) {
            return meetViewPager.getCurrentItem();
        }
        return 0;
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: H7 */
    public void mo33183H7() {
        runOnUiThread(new RunnableC11148t0());
    }

    /* renamed from: Ha */
    public void m42553Ha() {
        SensorManager sensorManager = (SensorManager) getSystemService(C30777bt.f117979ac);
        this.f37644g1 = sensorManager;
        this.f37647h1 = sensorManager.getDefaultSensor(1);
    }

    /* renamed from: Hb */
    public final void m42554Hb(int position) {
        MeetingPageAdapter meetingPageAdapter = this.f37605T;
        if (meetingPageAdapter != null) {
            int i11 = position + 1;
            int count = meetingPageAdapter.getCount();
            int i12 = i11 >= 1 ? i11 : 1;
            if (i12 > count) {
                i12 = count;
            }
            C6784m.m24777m(this.f37612W, i12 + "/" + count);
        }
    }

    /* renamed from: Ia */
    public final boolean m42557Ia() {
        if (this.f37597P0 != 0) {
            return false;
        }
        UserStatusData userStatusDataM43569G = C11350s1.m43545A().m43569G();
        UserStatusData userStatusDataM43619y = C11350s1.m43545A().m43619y();
        if (userStatusDataM43569G == null && userStatusDataM43619y == null) {
            return true;
        }
        return userStatusDataM43569G != null && C11350s1.m43559c0(userStatusDataM43569G.mUid);
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: J6 */
    public void mo33184J6() {
        this.f37660l2.post(new RunnableC11156w0());
    }

    /* renamed from: J9 */
    public final void m42560J9() {
        if (this.f37631c0.getLayoutParams() != null) {
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.f37631c0.getLayoutParams();
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = 0;
            this.f37631c0.setLayoutParams(layoutParams);
        }
    }

    /* renamed from: Ja */
    public final boolean m42561Ja(int contentWidth) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int iMin = Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels);
        C6335d.m22919d().mo22909i("updateRootViewHeight", displayMetrics.heightPixels + "----isHalfWindowShow---" + displayMetrics.widthPixels + "----contentWidth===" + contentWidth);
        if (iMin - contentWidth <= 200) {
            return false;
        }
        C6335d.m22919d().mo22909i("updateRootViewHeight", "----isHalfWindowShow---true");
        return true;
    }

    /* renamed from: Jb */
    public final void m42562Jb() {
        MeetMainView meetMainViewM43409l;
        MeetingPageAdapter meetingPageAdapter = this.f37605T;
        if (meetingPageAdapter == null || (meetMainViewM43409l = meetingPageAdapter.m43409l()) == null) {
            return;
        }
        meetMainViewM43409l.setScreenOrientation(LessonOnlineManager.f37151i2);
    }

    /* renamed from: Kb */
    public void m42565Kb(int dp2) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f37608U1.getLayoutParams();
        marginLayoutParams.bottomMargin = (int) C6514d.m23592a(this, dp2);
        this.f37608U1.setLayoutParams(marginLayoutParams);
    }

    /* renamed from: Kc */
    public final void m42566Kc(List<UserStatusData> userStatusData, boolean refresh) throws Resources.NotFoundException {
        if (!refresh) {
            C6335d.m22919d().m23008u().mo22909i(this.f37630c, "updateData...return");
            return;
        }
        C6335d.m22919d().mo22905d("meetingPageAdapter", "------updateData----");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(userStatusData);
        if (C11330m.f38454z != 1) {
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                UserStatusData userStatusData2 = arrayList2.get(size);
                if (userStatusData2 == null || (userStatusData2.containStatus(1) && userStatusData2.containStatus(2))) {
                    arrayList2.remove(size);
                }
            }
        }
        boolean z11 = false;
        int i11 = 0;
        while (true) {
            int i12 = i11 + 1;
            if (i11 >= 5) {
                return;
            }
            try {
                Collections.sort(arrayList2, new LessonOnlineManager.C11077x4(null));
                UserStatusData userStatusDataM43569G = C11350s1.m43545A().m43569G();
                PageViewData pageViewData = new PageViewData();
                arrayList.add(pageViewData);
                if (userStatusDataM43569G != null) {
                    pageViewData.add(0, userStatusDataM43569G);
                }
                for (int i13 = 0; i13 < arrayList2.size(); i13 += 4) {
                    PageViewData pageViewData2 = new PageViewData();
                    arrayList.add(pageViewData2);
                    for (int i14 = 0; i14 < 4; i14++) {
                        int i15 = i13 + i14;
                        if (i15 < arrayList2.size()) {
                            pageViewData2.add(arrayList2.get(i15));
                        }
                    }
                }
                if (m42612Wa(arrayList)) {
                    C6335d.m22919d().mo22905d("meetingPageAdapter", "------updateData----needUpdateView");
                    this.f37603S.clear();
                    this.f37603S.addAll(arrayList);
                    if (LessonOnlineManager.f37151i2 == 1 && C11350s1.m43545A().m43619y() == null && C11350s1.m43545A().m43569G() == null && this.f37603S.size() > 1 && !this.f37642f2 && this.f37597P0 == 0 && m42568La(arrayList2)) {
                        this.f37597P0 = 1;
                        z11 = true;
                    }
                    this.f37642f2 = m42568La(arrayList2);
                    m42622Yc();
                    if (!z11) {
                        this.f37605T.m43412o();
                        this.f37609V.notifyDataSetChanged();
                        return;
                    } else {
                        C6335d.m22919d().mo22909i("meetingPageAdapter", "------updateData----isScroll");
                        this.f37605T.notifyDataSetChanged();
                        this.f37609V.notifyDataSetChanged();
                        this.f37601R.setCurrentItem(this.f37597P0, true);
                        return;
                    }
                }
                return;
            } catch (Exception e11) {
                e11.printStackTrace();
                i11 = i12;
            }
        }
    }

    /* renamed from: L9 */
    public final void m42567L9() {
        if (this.f37615X.m42133l4() != null) {
            LessonOnlineManager lessonOnlineManager = this.f37615X;
            if (lessonOnlineManager.f37212R0 == 1) {
                C6518a.m23606k(this, "单位管理员已设置不允许结束录制").m23618n(17, 0, 0).m23623s();
                return;
            } else {
                lessonOnlineManager.m42043b3(this, true);
                return;
            }
        }
        if (this.f37615X.m41831B4() == 0) {
            this.f37615X.m41827A9();
            return;
        }
        LessonOnlineManager lessonOnlineManager2 = this.f37615X;
        if (lessonOnlineManager2.f37212R0 == 1) {
            C6518a.m23606k(this, "单位管理员已设置不允许结束录制").m23618n(17, 0, 0).m23623s();
            return;
        }
        if (lessonOnlineManager2.m42230w4() == null || this.f37615X.m42230w4().mRecordData == null) {
            C6335d.m22919d().mo22905d(this.f37630c, "clickRecord return MeetRecordData null");
            C6518a.m23606k(this, "仅开启录制人能结束当前录制").m23618n(17, 0, 0).m23623s();
            return;
        }
        String str = this.f37615X.m42230w4().mRecordData.recordPuid;
        if (TextUtils.isEmpty(str)) {
            C6335d.m22919d().mo22905d(this.f37630c, "clickRecord return recordPuid empty");
            C6518a.m23606k(this, "仅开启录制人能结束当前录制").m23618n(17, 0, 0).m23623s();
            return;
        }
        UserStatusData userStatusDataM43571J = C11350s1.m43545A().m43571J(str);
        UserStatusData userStatusDataM43568B = C11350s1.m43545A().m43568B();
        boolean z11 = userStatusDataM43571J != null && C11350s1.m43551S(userStatusDataM43571J.getRole());
        boolean z12 = userStatusDataM43568B != null && C11350s1.m43563i0(userStatusDataM43568B.getRole());
        boolean z13 = z12 && z11;
        boolean zIsEmpty = TextUtils.isEmpty(this.f37615X.m42230w4().mRecordData.recoding_id);
        boolean z14 = !zIsEmpty;
        if (z13 && !zIsEmpty) {
            this.f37615X.m42043b3(this, false);
            return;
        }
        AbstractC6346o abstractC6346oM22919d = C6335d.m22919d();
        String str2 = this.f37630c;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("clickRecord return ctrl:");
        sb2.append(z13);
        sb2.append(" hasRecordingInfo:");
        sb2.append(z14);
        sb2.append(" isMySelfTeacher:");
        sb2.append(z12);
        sb2.append(" isOtherAssistant:");
        sb2.append(z11);
        sb2.append(" userStatusData:");
        sb2.append(userStatusDataM43571J == null);
        abstractC6346oM22919d.mo22905d(str2, sb2.toString());
        C6518a.m23606k(this, "仅开启录制人能结束当前录制").m23618n(17, 0, 0).m23623s();
    }

    /* renamed from: M9 */
    public final void m42571M9() {
        m42617Xb(findViewById(C8207R.id.chat_container), false);
        if (this.f37690v2 != null) {
            C6335d.m22919d().m23008u().mo22909i(this.f37630c, "closeChatFragment");
            getSupportFragmentManager().beginTransaction().remove(this.f37690v2).commitAllowingStateLoss();
            this.f37690v2 = null;
        }
        if (this.f37635d1) {
            m42617Xb(this.f37631c0, false);
        } else {
            m42617Xb(this.f37631c0, true);
            m42621Yb();
        }
    }

    /* renamed from: Ma */
    public final boolean m42572Ma() {
        RecordData recordData;
        LessonOnlineManager lessonOnlineManager = this.f37615X;
        if (lessonOnlineManager == null) {
            return false;
        }
        MeetRecordData meetRecordDataM42133l4 = lessonOnlineManager.m42133l4();
        return (meetRecordDataM42133l4 == null || (recordData = meetRecordDataM42133l4.mRecordData) == null || !TextUtils.equals(recordData.recordPuid, AccountManager.m97946E().m97969F().getPuid())) ? false : true;
    }

    /* renamed from: Mb */
    public final void m42573Mb(IRtcEngineEventHandler.AudioVolumeInfo[] audioVolumeInfos, int totalVolume) {
        C11417e c11417e = this.f37702z2;
        if (c11417e == null || !c11417e.isShowing() || audioVolumeInfos == null) {
            return;
        }
        for (ContactPersonInfo contactPersonInfo : LessonOnlineManager.m41732W3(this).m42062d4()) {
            String puid = contactPersonInfo.getPuid();
            int i11 = 0;
            for (IRtcEngineEventHandler.AudioVolumeInfo audioVolumeInfo : audioVolumeInfos) {
                if (TextUtils.equals(puid, audioVolumeInfo.uid + "")) {
                    i11 = audioVolumeInfo.volume;
                }
            }
            contactPersonInfo.setCata(i11);
            m42620Ya();
        }
    }

    /* renamed from: Nb */
    public final void m42577Nb(IRtcEngineEventHandler.AudioVolumeInfo[] audioVolumeInfos, int totalVolume) {
        runOnUiThread(new RunnableC11160y0(audioVolumeInfos));
    }

    /* renamed from: Nc */
    public final void m42578Nc() {
        MeetingPageAdapter meetingPageAdapter = this.f37605T;
        if (meetingPageAdapter == null) {
            m42606Ub(this.f37609V, 8);
            m42606Ub(this.f37612W, 8);
        } else {
            if (meetingPageAdapter.getCount() <= 1) {
                m42609Vb(this.f37609V, false);
                m42609Vb(this.f37612W, false);
                return;
            }
            if (this.f37605T.getCount() > 5) {
                m42606Ub(this.f37609V, 8);
                m42609Vb(this.f37612W, true);
            } else {
                m42606Ub(this.f37609V, 0);
                m42609Vb(this.f37612W, false);
            }
            m42554Hb(this.f37597P0);
        }
    }

    /* renamed from: O9 */
    public final void m42579O9() {
        CreateNote4VideoFragment createNote4VideoFragment = this.f37591M1;
        if (createNote4VideoFragment != null && createNote4VideoFragment.isAdded()) {
            getSupportFragmentManager().beginTransaction().remove(this.f37591M1).commitAllowingStateLoss();
        }
        this.f37577F1.setAlpha(0.0f);
        this.f37591M1 = null;
        m42613Wb(this.f37587K1, 8);
        this.f37595O1 = false;
        this.f37605T.m43414q(false);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f37567C0.getLayoutParams();
        if (marginLayoutParams != null) {
            marginLayoutParams.height = -1;
        }
        m42524B9(false);
    }

    /* renamed from: Oa */
    public final boolean m42580Oa() {
        return this.f37690v2 != null;
    }

    /* renamed from: Ob */
    public final void m42581Ob(int count) {
        if (count <= 0) {
            m42602Tb(this.f37694x, getString(C8207R.string.course_online_member));
            return;
        }
        if (count > 500) {
            m42602Tb(this.f37694x, getString(C8207R.string.course_online_member) + "(500+)");
            return;
        }
        m42602Tb(this.f37694x, getString(C8207R.string.course_online_member) + "(" + count + ")");
    }

    /* renamed from: P9 */
    public void m42584P9() {
        boolean zM42166p2 = this.f37615X.m42166p2();
        C6335d.m22919d().m23008u().mo22909i(this.f37630c, "----closeSpeaker----" + zM42166p2);
        if (zM42166p2) {
            this.f37615X.m41954Q6();
            this.f37607U.setImageResource(C8207R.drawable.ic_conferencesw_speeker_ear);
            this.f37607U.setActivated(false);
        }
    }

    /* renamed from: Pb */
    public final void m42586Pb() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        RaiseHandListView raiseHandListView = this.f37564B1;
        if (raiseHandListView == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) raiseHandListView.getLayoutParams()) == null) {
            return;
        }
        marginLayoutParams.topMargin = this.f37621Z.getMeasuredHeight();
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: Q2 */
    public void mo33188Q2(int uid) {
        this.f37660l2.postDelayed(new RunnableC11145s0(uid), 50L);
    }

    /* renamed from: Qb */
    public final void m42589Qb() {
        MeetMainView meetMainViewM43409l;
        MeetingPageAdapter meetingPageAdapter = this.f37605T;
        if (meetingPageAdapter == null || (meetMainViewM43409l = meetingPageAdapter.m43409l()) == null) {
            return;
        }
        meetMainViewM43409l.setScreenSharePersonBottomMargin(this.f37631c0.getMeasuredHeight());
    }

    /* renamed from: Qc */
    public final void m42590Qc(UserStatusData userStatusData) {
        if (userStatusData != null) {
            UserStatusData userStatusData2 = LessonOnlineManager.m41729V3().f37250h;
            if (userStatusData2 != null) {
                userStatusData2.getLiveDataStatus().removeObservers(this);
            }
            LessonOnlineManager.m41729V3().f37250h = userStatusData;
            this.f37664n.setNomalStaus(true);
            this.f37664n.setUserId(userStatusData.getUid());
            this.f37664n.setClickable(false);
            this.f37664n.setFrom(1);
            this.f37667o.setFrom(1);
            this.f37667o.setNomalStaus(true);
            this.f37667o.setUserId(userStatusData.getUid());
            this.f37667o.setClickable(false);
            userStatusData.getLiveDataStatus().observe(this, new C11118j0());
        }
    }

    @Override // com.chaoxing.mobile.conferencesw.view.HelpMessageItemView.InterfaceC11359a
    /* renamed from: R2 */
    public void mo42591R2(int action, HelpMessage helpMessage) {
        if (helpMessage == null) {
            return;
        }
        LessonOnlineManager.m41732W3(this).m41959R3().remove(helpMessage);
        this.f37674q1.m43638c();
        LessonOnlineManager.m41732W3(this).m42039a8(action, helpMessage);
        LessonGroup lessonGroupM42035a4 = LessonOnlineManager.m41732W3(this).m42035a4(helpMessage.getGroupId());
        if (lessonGroupM42035a4 != null && action == 1) {
            this.f37660l2.postDelayed(new RunnableC11104e1(lessonGroupM42035a4), 200L);
        }
    }

    /* renamed from: Rb */
    public final void m42594Rb(boolean isActive) {
        if (isActive == this.f37673q.isActivated()) {
            return;
        }
        this.f37673q.setActivated(isActive);
        if (!isActive) {
            this.f37673q.setCompoundDrawablesWithIntrinsicBounds(0, C8207R.drawable.ic_conference_screen_unshare, 0, 0);
            m42602Tb(this.f37673q, getString(C8207R.string.course_online_screen_share));
        } else {
            this.f37673q.setCompoundDrawablesWithIntrinsicBounds(0, C8207R.drawable.ic_conference_screen_share, 0, 0);
            m42602Tb(this.f37673q, getString(C8207R.string.course_online_screen_share_now));
            m42677nb();
        }
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: S5 */
    public void mo33190S5() {
        runOnUiThread(new RunnableC11154v0());
    }

    /* renamed from: Sa */
    public final void m42597Sa(String courseid, MeetingBean meetingBean) {
        ((InterfaceC32814d) C32535s.m132434f("https://k.chaoxing.com/").m160426g(InterfaceC32814d.class)).m133451D(courseid, meetingBean.uuid, meetingBean.qrcode).observe(this, new C11146s1(meetingBean));
    }

    /* renamed from: Sc */
    public final void m42599Sc() {
        m42617Xb(this.f37613W0, !this.f37635d1);
    }

    /* renamed from: Tb */
    public final void m42602Tb(TextView textView, String text) {
        if (text == null || text.equals(String.valueOf(textView.getText()))) {
            return;
        }
        textView.setText(text);
    }

    /* renamed from: Ub */
    public void m42606Ub(View view, int visibility) {
        view.setAlpha(visibility == 0 ? 1.0f : 0.0f);
    }

    /* renamed from: Uc */
    public final void m42607Uc() {
        View childAt;
        int iMax;
        getWindow().getDecorView().getWindowVisibleDisplayFrame(new Rect());
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.content);
        if (frameLayout == null || (childAt = frameLayout.getChildAt(0)) == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        Rect rect = new Rect();
        childAt.getWindowVisibleDisplayFrame(rect);
        if (rect.bottom - rect.top == this.f37657k2 || childAt.getRootView().getHeight() == 0 || childAt.getRootView().getWidth() == 0) {
            return;
        }
        C6335d.m22919d().mo22909i("updateRootViewHeight", childAt.getRootView().getHeight() + "----updateRootViewHeight---" + childAt.getRootView().getWidth());
        if (m42368Ka()) {
            iMax = m42561Ja(childAt.getRootView().getWidth()) ? childAt.getRootView().getHeight() : Math.min(childAt.getRootView().getHeight(), childAt.getRootView().getWidth());
        } else if ("DBY-W09".equals(Build.MODEL)) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            iMax = displayMetrics.heightPixels;
        } else {
            iMax = Math.max(childAt.getRootView().getHeight(), childAt.getRootView().getWidth());
        }
        C6335d.m22919d().mo22909i("updateRootViewHeight", "----usableHeightPrevious---" + this.f37657k2);
        if (this.f37645g2) {
            if (layoutParams != null) {
                layoutParams.height = iMax - this.f37654j2;
                childAt.requestLayout();
            }
            this.f37657k2 = iMax - this.f37654j2;
            return;
        }
        if (layoutParams != null) {
            layoutParams.height = -1;
            childAt.requestLayout();
        }
        this.f37657k2 = iMax;
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: V4 */
    public void mo33191V4(int action) {
        if (action == 0) {
            if (!C11350s1.m43557a0(C11350s1.m43547D(AccountManager.m97946E().m97969F().getPuid())) || LessonOnlineManager.m41732W3(this).f37205O == null) {
                m42613Wb(this.f37671p1, 8);
            } else {
                m42549Gb();
                m42662ic();
            }
        }
        C11350s1.m43545A().m43609s0(null);
        C11350s1.m43545A().m43613u0(false);
        MeetingPageAdapter meetingPageAdapter = this.f37605T;
        if (meetingPageAdapter != null) {
            meetingPageAdapter.notifyDataSetChanged();
        }
    }

    /* renamed from: Va */
    public void m42608Va(UserStatusData mStatusData, boolean mute) {
        if (mStatusData == null || mStatusData.containStatus(1)) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(this.f37630c, "------muteVideo---------mute===" + mute + "----uid===" + mStatusData.mUid);
        LessonOnlineManager.m41732W3(this).m42121ja(mStatusData.mUid, mute);
    }

    /* renamed from: Vb */
    public final void m42609Vb(View view, boolean show) {
        m42606Ub(view, show ? 0 : 8);
    }

    /* renamed from: Vc */
    public final void m42610Vc() {
        MeetMainView meetMainViewM43409l;
        MainView mainView;
        MeetingPageAdapter meetingPageAdapter = this.f37605T;
        if (meetingPageAdapter == null || (meetMainViewM43409l = meetingPageAdapter.m43409l()) == null || (mainView = meetMainViewM43409l.getMainView()) == null) {
            return;
        }
        mainView.m43709A();
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: W */
    public void mo33192W() {
        m42613Wb(this.f37671p1, 8);
        m42598Sb(this.f37655k, C8207R.string.course_online_chaoxing_class);
        this.f37655k.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.icon_meeting_qrcode, 0, 0, 0);
        this.f37655k.setCompoundDrawablePadding((int) C6514d.m23592a(this, 5.0f));
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: W8 */
    public void mo33193W8() {
        if (this.f37615X.m41872G4() == LessonOnlineManager.f37141Y1) {
            m42711xb(false);
        }
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: X8 */
    public void mo33194X8() {
        runOnUiThread(new Runnable() { // from class: com.chaoxing.mobile.conferencesw.t0
            @Override // java.lang.Runnable
            public final void run() {
                LesssonOnlineActivitySw.m42424c5(this.f38534a);
            }
        });
    }

    /* renamed from: Xa */
    public final void m42616Xa() {
        this.f37587K1.setOnTouchListener(new ViewOnTouchListenerC11114i());
    }

    /* renamed from: Xb */
    public final void m42617Xb(View view, boolean show) {
        m42613Wb(view, show ? 0 : 8);
    }

    /* renamed from: Xc */
    public final void m42618Xc() throws Resources.NotFoundException {
        List<AgoraAudioVolumeInfo> list = this.f37620Y1;
        if (list == null || list.isEmpty()) {
            m42602Tb(this.f37676r, "");
            this.f37617X1.clear();
            this.f37676r.setAlpha(0.0f);
            m42563Jc(C11350s1.m43545A().m43573L());
            LessonOnlineManager.m41729V3().m41826A8();
            this.f37660l2.removeMessages(1008);
            this.f37623Z1 = false;
            return;
        }
        ArrayList arrayList = new ArrayList();
        String strSubstring = "";
        int i11 = 0;
        while (i11 < this.f37620Y1.size()) {
            AgoraAudioVolumeInfo agoraAudioVolumeInfo = this.f37620Y1.get(i11);
            if (System.currentTimeMillis() - agoraAudioVolumeInfo.updateTime > C23470c.f86893b) {
                LessonOnlineManager.m41729V3().m42243x8(agoraAudioVolumeInfo.uid);
                this.f37620Y1.remove(i11);
                i11--;
            } else {
                String str = agoraAudioVolumeInfo.uid + "";
                ContactPersonInfo contactPersonInfoM42593Ra = m42593Ra(str);
                if (contactPersonInfoM42593Ra == null) {
                    m42601Ta(str);
                    contactPersonInfoM42593Ra = new ContactPersonInfo();
                    contactPersonInfoM42593Ra.setUid(str);
                }
                arrayList.add(str);
                strSubstring = strSubstring.concat(contactPersonInfoM42593Ra.getShowName()).concat(",");
            }
            i11++;
        }
        if (!TextUtils.isEmpty(strSubstring)) {
            strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
        }
        if (TextUtils.isEmpty(strSubstring)) {
            m42602Tb(this.f37676r, "");
            this.f37676r.setAlpha(0.0f);
        } else {
            m42602Tb(this.f37676r, getString(C8207R.string.course_online_speeking) + strSubstring);
            this.f37676r.setAlpha(1.0f);
        }
        this.f37617X1.clear();
        this.f37617X1.addAll(arrayList);
        m42563Jc(C11350s1.m43545A().m43573L());
        List<AgoraAudioVolumeInfo> list2 = this.f37620Y1;
        if (list2 == null || list2.isEmpty()) {
            this.f37660l2.sendEmptyMessageDelayed(1008, 0L);
        } else {
            this.f37660l2.sendEmptyMessageDelayed(1008, C23470c.f86893b);
        }
        this.f37623Z1 = true;
    }

    /* renamed from: Y9 */
    public final void m42619Y9(LessonGroup lessonGroup) {
        if (lessonGroup == null || lessonGroup.getMoocGroupId() == -1) {
            return;
        }
        if (!(this.f37615X.m41872G4() == LessonOnlineManager.f37142Z1 ? C11312j1.m43298M(this).f38298s : LessonOnlineManager.f37159q2)) {
            m42644ea(lessonGroup);
            return;
        }
        C6335d.m22919d().mo22909i(this.f37630c, "dealEnterGroup: 当前已在分组中，先离开当前分组");
        this.f37615X.m41857E5();
        this.f37660l2.postDelayed(new RunnableC11095b1(lessonGroup), 1000L);
    }

    /* renamed from: Ya */
    public final void m42620Ya() {
        runOnUiThread(new Runnable() { // from class: com.chaoxing.mobile.conferencesw.l0
            @Override // java.lang.Runnable
            public final void run() {
                LesssonOnlineActivitySw.m42489s5(this.f38372a);
            }
        });
    }

    /* renamed from: Yb */
    public final void m42621Yb() {
        if (this.f37621Z.getVisibility() == 0 && !this.f37629b2.isRunning()) {
            this.f37621Z.setTranslationY(0.0f);
            m42720zc();
            return;
        }
        if (this.f37629b2.isRunning()) {
            this.f37629b2.cancel();
        }
        m42613Wb(this.f37621Z, 0);
        float fAbs = Math.abs(this.f37621Z.getTranslationY());
        long measuredHeight = (long) ((this.f37621Z.getMeasuredHeight() / 300.0f) * fAbs);
        this.f37629b2.removeAllUpdateListeners();
        this.f37629b2.setFloatValues(fAbs, 0.0f);
        this.f37629b2.setDuration(measuredHeight).addUpdateListener(new C11137p1());
        this.f37629b2.start();
        m42716yc(measuredHeight);
    }

    /* renamed from: Yc */
    public final void m42622Yc() {
        PageViewData pageViewData;
        ArrayList<PageViewData> arrayList = this.f37603S;
        if (arrayList == null || arrayList.size() <= 1) {
            return;
        }
        for (int i11 = 0; i11 < this.f37603S.size(); i11++) {
            if (i11 != 0 && (pageViewData = this.f37603S.get(i11)) != null) {
                Iterator<UserStatusData> it = pageViewData.iterator();
                while (it.hasNext()) {
                    UserStatusData next = it.next();
                    if (this.f37597P0 == 0 && next != null && C11350s1.m43545A().m43619y() != null) {
                        if (TextUtils.equals(C11350s1.m43545A().m43619y().mUid + "", next.mUid + "")) {
                            m42608Va(next, false);
                        }
                    }
                    if (i11 == this.f37597P0) {
                        m42608Va(next, false);
                    } else {
                        m42608Va(next, true);
                    }
                }
            }
        }
    }

    @Override // com.chaoxing.mobile.conferencesw.view.RaiseHandListView.InterfaceC11406e
    /* renamed from: Z0 */
    public void mo42623Z0(RaiseHandsPerson handsPerson, int selectType) {
        if (handsPerson == null) {
            return;
        }
        if (selectType == 0) {
            LessonOnlineManager.m41732W3(this).m41995V7(handsPerson.getHandPuid(), handsPerson.getHandName(), 2);
        } else if (selectType == 1) {
            LessonOnlineManager.m41732W3(this).m42012X7(handsPerson.getHandPuid(), handsPerson.getHandName(), 2);
        } else if (selectType == 2) {
            LessonOnlineManager.m41732W3(this).m42003W7(handsPerson.getHandPuid(), handsPerson.getHandName(), 2);
        }
    }

    /* renamed from: Z9 */
    public final void m42624Z9(MeetingBean meetingBean) {
        String str;
        int i11;
        meetingBean.jobUrl = this.f37662m1;
        this.f37615X.m41916L8(meetingBean);
        this.f37615X.m41860E8(meetingBean.groupSetting);
        this.f37615X.m41998W1(MeetingBean.getGroupSettingMap(meetingBean.groupSetting));
        if (meetingBean.recordData == null) {
            C6335d.m22919d().m23008u().mo22909i(this.f37630c, "fxa meetingBean.recordData null,roomId:" + meetingBean.qrcode);
        } else {
            C6335d.m22919d().m23008u().mo22909i(this.f37630c, "fxa meetingBean recordStatus:" + meetingBean.recordData.recordStatus + " roomId:" + meetingBean.qrcode);
            if (meetingBean.recordData.recordStatus == 1) {
                C6335d.m22919d().m23008u().mo22909i(this.f37630c, "fxa recordStatus 1");
                MeetRecordData meetRecordData = new MeetRecordData();
                RecordData recordData = meetingBean.recordData;
                meetRecordData.mRecordData = recordData;
                meetRecordData.idStr = recordData.recoding_id;
                this.f37615X.m41929N5(meetRecordData);
            }
            if (meetingBean.recordData.recordStatus == 2) {
                C6335d.m22919d().m23008u().mo22909i(this.f37630c, "fxa recordStatus 2");
                this.f37615X.m41876G8(2);
                MeetRecordData meetRecordData2 = new MeetRecordData();
                RecordData recordData2 = meetingBean.recordData;
                meetRecordData2.mRecordData = recordData2;
                meetRecordData2.idStr = recordData2.recoding_id;
                this.f37615X.m41937O5(meetRecordData2);
            }
        }
        if (C11350s1.m43563i0(C11350s1.m43547D(AccountManager.m97946E().m97969F().getPuid()))) {
            this.f37674q1.m43638c();
            m42613Wb(this.f37674q1, 0);
        } else {
            m42613Wb(this.f37674q1, 8);
        }
        MeetClass meetClass = meetingBean.meetClass;
        if (meetClass != null) {
            str = meetClass.chatId;
            this.f37618Y = meetClass.classId;
            i11 = meetClass.clazzMemberRole;
            C6335d.m22919d().m23008u().mo22909i(this.f37630c, "dealMeetingBean meetClass = " + meetClass);
        } else {
            str = null;
            i11 = 0;
        }
        MeetExtend meetExtend = meetingBean.meetExtend;
        if (meetExtend != null) {
            LessonOnlineManager.m41729V3().f37212R0 = meetExtend.unableStopRecording;
            C11330m.m43466p(meetExtend.isAllowToLeave, meetExtend.isAllowUnmuteSelf, meetExtend.isLockMeet, meetExtend.isMuteAll, meetExtend.isAllowExitChat, meetExtend.isCloseVideoAll, meetExtend.isAllowVideoSelf, meetExtend.isCloseScreenAll, meetExtend.isAllowScreenSelf, meetExtend.waterMark, meetExtend.dynamicWaterMark, meetExtend.roomBgNowForMobile, meetExtend.onWaitRoom, meetExtend.isAllowStudentHandsUpSpeak, meetExtend.isAllowStudentHandsUpVideo, meetExtend.isAllowStudentHandsUpShare, meetExtend.isAllowStudentShare, meetExtend.memberIntoMute, meetExtend.isAllowStudentJoinBeforeTeacher, meetExtend.isAllowTeacherEndMeet, meetExtend.customWaterMarkText, meetExtend.customWaterMarkSwitch, meetExtend.customWaterMarkImgUrl, meetingBean.setAllowShowMembers);
            m42558Ib();
        }
        if (!TextUtils.isEmpty(str)) {
            this.f37615X.m41835B8(str);
            this.f37615X.m42098h5(str);
        }
        String str2 = meetingBean.tokens;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str2);
            String strOptString = jSONObject.optString(CmdMeetRtcBroadcastScreenActivity.f37006z);
            String strOptString2 = jSONObject.optString(CmdMeetRtcBroadcastScreenActivity.f36991A);
            String strOptString3 = jSONObject.optString(CmdMeetRtcBroadcastScreenActivity.f36992B);
            String strOptString4 = jSONObject.optString(CmdMeetRtcBroadcastScreenActivity.f36993C);
            String strOptString5 = jSONObject.optString("rongke_wait_token");
            String strOptString6 = jSONObject.optString(CmdMeetRtcBroadcastScreenActivity.f37005y);
            if (this.f37628b1 == 0 && meetExtend != null) {
                this.f37622Z0 = meetExtend.autoOpenMic;
                this.f37625a1 = meetExtend.autoOpenVideo;
                C6335d.m22919d().m23008u().mo22905d(this.f37630c, "dealMeetingBean setAudioAndVideo 0,audioStatus->" + this.f37622Z0 + " videoStatus:" + this.f37625a1);
            }
            this.f37615X.m42071e5(strOptString6, strOptString, strOptString3, strOptString2, strOptString4, this.f37688v, this.f37622Z0, this.f37625a1, this.f37632c1, this.f37665n1, "", 0, strOptString5);
            if (!TextUtils.isEmpty(strOptString)) {
                if (C11330m.f38452x == 0 && !C11350s1.m43558b0(AccountManager.m97946E().m97969F().getPuid()) && !this.f37583I1 && meetingBean.jumpMiddlePage) {
                    LesssonOnlineWaitingTeacherActivitySw.m42777W4(this, this.f37691w, this.f37688v, this.f37618Y, this.f37665n1);
                    finish();
                    return;
                }
                if (C11330m.f38446r == 1 && !C11350s1.m43558b0(AccountManager.m97946E().m97969F().getPuid()) && !this.f37581H1) {
                    LesssonOnlineWaitingRoomActivitySw.m42747A5(this, this.f37691w, this.f37688v, this.f37618Y, this.f37665n1);
                    finish();
                    return;
                }
                m42615X9();
                mo33183H7();
                mo33203p5();
                mo33190S5();
                mo33202n7();
                this.f37615X.m42009X4();
                LessonOnlineManager.m41729V3().m42086g2();
            }
            MeetGroupInfo meetGroupInfo = meetingBean.groupInfo;
            boolean zM43558b0 = C11350s1.m43558b0(AccountManager.m97946E().m97969F().getPuid());
            if (meetGroupInfo != null && (i11 != 3 || zM43558b0)) {
                if (!TextUtils.isEmpty(meetGroupInfo.settings)) {
                    this.f37615X.m41852D8((MeetGroupSetting) C41243d.m166798a().m107936s(meetGroupInfo.settings, new C11093b().m2969g()));
                }
                this.f37615X.m41905K5();
                m42552H9(this.f37615X.m42087g3());
            }
            MeetAuth meetAuth = meetingBean.meetAuth;
            if (meetAuth != null && meetAuth.autoRecord == 1 && this.f37615X.m41831B4() == 0) {
                this.f37615X.m41827A9();
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
            C6518a.m23606k(this, "获取信息失败，请退出重试").m23623s();
            finish();
        }
    }

    /* renamed from: Zb */
    public final void m42626Zb(ArrayList<String> mPermissionList) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24879v(getString(C8207R.string.course_online_apply_bluetooth_permission));
        customerDialog.m24858C(getString(C8207R.string.course_online_apply_bluetooth_permission_tip));
        customerDialog.m24862G(C8207R.string.course_online_refuse_apply_bluetooth_permission, null);
        customerDialog.m24867L(C8207R.string.course_online_agree_apply_bluetooth_permission, new DialogInterfaceOnClickListenerC11152u1(mPermissionList));
        customerDialog.show();
    }

    /* renamed from: aa */
    public final void m42629aa() {
        ViewOnClickListenerC18500d viewOnClickListenerC18500d = this.f37696x2;
        if (viewOnClickListenerC18500d == null || !viewOnClickListenerC18500d.isShowing()) {
            return;
        }
        this.f37696x2.dismiss();
    }

    /* renamed from: ac */
    public final void m42631ac() {
        if (this.f37631c0.getVisibility() == 0 && !this.f37633c2.isRunning()) {
            this.f37631c0.setTranslationY(0.0f);
            this.f37627b0.setTranslationY(0.0f);
            m42648fa();
            return;
        }
        if (this.f37633c2.isRunning()) {
            this.f37633c2.cancel();
        }
        m42613Wb(this.f37631c0, 0);
        float fAbs = Math.abs(this.f37631c0.getTranslationY());
        this.f37633c2.removeAllUpdateListeners();
        this.f37633c2.setFloatValues(fAbs, 0.0f);
        this.f37633c2.setDuration((long) ((this.f37631c0.getMeasuredHeight() / 300.0f) * fAbs)).addUpdateListener(new C11143r1());
        this.f37638e1 = true;
        this.f37633c2.start();
    }

    /* renamed from: ad */
    public final void m42632ad() {
        int unreadMsgCount;
        String str = this.f37615X.f37286t;
        if (!TextUtils.isEmpty(str)) {
            EMConversation conversation = EMClient.getInstance().chatManager().getConversation(str);
            if (conversation == null || (unreadMsgCount = conversation.getUnreadMsgCount()) <= 0) {
                m42613Wb(this.f37682t, 8);
                m42613Wb(this.f37685u, 8);
            } else {
                String strValueOf = unreadMsgCount > 99 ? "99+" : String.valueOf(unreadMsgCount);
                m42602Tb(this.f37682t, strValueOf);
                m42602Tb(this.f37685u, strValueOf);
                m42613Wb(this.f37685u, 0);
                m42613Wb(this.f37682t, 0);
            }
        }
        LessonOnlineDialog lessonOnlineDialog = this.f37692w1;
        if (lessonOnlineDialog != null) {
            lessonOnlineDialog.m43673C();
        }
    }

    /* renamed from: ba */
    public final void m42633ba() {
        this.f37615X.m41999W2(new C11112h0());
    }

    /* renamed from: bb */
    public final void m42634bb() {
        this.f37615X.m42097h4().observe(this, new C11129n());
    }

    /* renamed from: cd */
    public final void m42640cd(boolean open) {
        this.f37615X.m42099h6(!open, false);
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: d3 */
    public void mo33198d3(String time) {
        this.f37658l.setText(time);
        LessonOnlineManager.m41729V3().f37231a1 = time;
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: d7 */
    public void mo33199d7() {
        runOnUiThread(new Runnable() { // from class: com.chaoxing.mobile.conferencesw.o0
            @Override // java.lang.Runnable
            public final void run() {
                LesssonOnlineActivitySw.m42432e5(this.f38477a);
            }
        });
    }

    /* renamed from: dc */
    public final void m42643dc() {
        DialogC8106g dialogC8106g = new DialogC8106g(this);
        dialogC8106g.m31017B(this.f37649i.getString(C8207R.string.course_online_chat_member_limit_tip));
        dialogC8106g.m31026K(C8207R.string.common_dialog_know, new DialogInterfaceOnClickListenerC11097c0());
        dialogC8106g.setOnDismissListener(new DialogInterfaceOnDismissListenerC11100d0());
        dialogC8106g.show();
    }

    /* renamed from: ea */
    public final void m42644ea(LessonGroup lessonGroup) {
        m42613Wb(this.f37671p1, 8);
        this.f37615X.m42078f3(lessonGroup.getGroupId());
        this.f37615X.m41961R5(lessonGroup.getGroupId(), 1);
        m42678nc(MeetRole.STUDENT);
        m42632ad();
    }

    /* renamed from: fa */
    public final void m42648fa() {
        this.f37631c0.post(new RunnableC11109g0());
    }

    /* renamed from: fc */
    public final void m42650fc() {
        if (this.f37619Y0 == null) {
            this.f37619Y0 = new ViewOnClickListenerC18574x(this);
        }
        this.f37619Y0.m73015a(new C11103e0());
        this.f37619Y0.showAtLocation(getWindow().getDecorView(), 80, 0, 0);
        C6778g.m24682d().m24684b(this.f37619Y0);
    }

    @Override // com.chaoxing.library.app.BaseActivity, android.app.Activity
    public void finish() {
        if (!this.f37595O1 || this.f37591M1 == null) {
            super.finish();
        } else {
            m42579O9();
        }
    }

    /* renamed from: ga */
    public void m42651ga(Boolean fullSceen) {
        LessonBarrageFragment lessonBarrageFragment = this.f37565B2;
        if (lessonBarrageFragment != null) {
            lessonBarrageFragment.m42981S9(fullSceen.booleanValue());
        }
        m42525Ba();
        m42569Lb(fullSceen.booleanValue());
        m42540Ec(fullSceen.booleanValue());
        m42544Fb();
    }

    /* renamed from: gc */
    public final void m42653gc() {
        String strM41839C3 = this.f37615X.m41839C3();
        if (TextUtils.isEmpty(strM41839C3)) {
            return;
        }
        m42700ub(strM41839C3.contains("?") ? strM41839C3.concat("&qrcode=").concat(this.f37615X.m42149n3()).concat("&meetViewUuid=").concat(this.f37615X.m42141m4()) : strM41839C3.concat("?qrcode=").concat(this.f37615X.m42149n3()).concat("&meetViewUuid=").concat(this.f37615X.m42141m4()), "问题反馈");
    }

    @Override // com.chaoxing.mobile.conferencesw.view.LessonGroupView.InterfaceC11361a
    /* renamed from: h1 */
    public void mo42654h1() {
        if (this.f37671p1.f38585k.isChecked()) {
            C6335d.m22919d().m23008u().mo22909i(this.f37630c, "voice onTeacherVoiceShareClick true...");
            m42640cd(true);
        } else {
            C6335d.m22919d().m23008u().mo22909i(this.f37630c, "voice onTeacherVoiceShareClick false...");
            m42640cd(false);
        }
    }

    /* renamed from: ha */
    public final AgoraAudioVolumeInfo m42657ha(int uid) {
        for (AgoraAudioVolumeInfo agoraAudioVolumeInfo : this.f37620Y1) {
            if (agoraAudioVolumeInfo.uid == uid) {
                return agoraAudioVolumeInfo;
            }
        }
        return null;
    }

    /* renamed from: hc */
    public final void m42659hc(final boolean cancelToFinish) {
        if (C33328b.m135101a(this.f37649i)) {
            this.f37615X.m42111i9();
            finish();
        } else {
            CustomerDialog customerDialog = new CustomerDialog(this);
            customerDialog.m24883z(C8207R.string.alert_message_float_window_permission_lesson).m24862G(C8207R.string.alert_cancel_float_window_permission_lesson, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.conferencesw.u0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    LesssonOnlineActivitySw.m42513y5(this.f38537a, cancelToFinish, dialogInterface, i11);
                }
            }).m24867L(C8207R.string.alert_ok_float_window_permission, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.conferencesw.v0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    LesssonOnlineActivitySw.m42421b5(this.f38550a, dialogInterface, i11);
                }
            }).setCancelable(false);
            customerDialog.show();
        }
    }

    /* renamed from: ia */
    public final void m42660ia() {
        if (this.f37565B2 == null) {
            LessonBarrageFragment lessonBarrageFragmentM42954F9 = LessonBarrageFragment.m42954F9(LessonOnlineManager.m41732W3(this).m42158o3());
            this.f37565B2 = lessonBarrageFragmentM42954F9;
            lessonBarrageFragmentM42954F9.m42980R9(new C11125l1());
            LinearLayout linearLayout = this.f37631c0;
            this.f37572D2 = linearLayout != null && linearLayout.getVisibility() == 0;
            getSupportFragmentManager().beginTransaction().replace(C8207R.id.fl_barrage, this.f37565B2).commitAllowingStateLoss();
        }
        m42525Ba();
    }

    /* renamed from: ic */
    public final void m42662ic() {
        m42613Wb(this.f37671p1, 0);
        m42524B9(false);
        int mode = this.f37671p1.getMode();
        if (mode == 0) {
            this.f37615X.m41953Q5(mode);
        }
    }

    /* renamed from: ja */
    public final C11417e m42663ja() {
        if (this.f37702z2 == null) {
            this.f37702z2 = new C11417e(this, this.f37562A2);
        }
        m42620Ya();
        return this.f37702z2;
    }

    /* renamed from: jc */
    public final void m42665jc() {
        LessonOnlineManager lessonOnlineManager = this.f37615X;
        boolean z11 = lessonOnlineManager.f37245f0;
        if (z11) {
            lessonOnlineManager.m41979T7(true, !z11, System.currentTimeMillis());
            return;
        }
        DialogC8106g dialogC8106g = new DialogC8106g(this);
        dialogC8106g.m31017B(getString(C8207R.string.course_online_call_student_handup_tip));
        dialogC8106g.m31021F(C8207R.string.cancel, null).m31026K(C8207R.string.course_online_handup, new DialogInterfaceOnClickListenerC11144s());
        dialogC8106g.show();
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: k5 */
    public void mo33200k5() {
        this.f37660l2.post(new RunnableC11133o0());
    }

    /* renamed from: kb */
    public void m42667kb(int keyBordHeight) {
        int i11;
        if (this.f37595O1) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f37587K1.getLayoutParams();
            int iM23592a = (int) C6514d.m23592a(this, 211.0f);
            if (marginLayoutParams != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f37567C0.getLayoutParams();
                if (marginLayoutParams2 != null) {
                    int i12 = marginLayoutParams2.height;
                    int iM23592a2 = (int) (iM23592a + C6514d.m23592a(this, 10.0f));
                    marginLayoutParams2.height = iM23592a2;
                    this.f37567C0.setLayoutParams(marginLayoutParams2);
                    i11 = (iM23592a2 - i12) / 2;
                } else {
                    i11 = 0;
                }
                marginLayoutParams.topMargin = iM23592a;
                this.f37587K1.requestLayout();
                this.f37605T.m43419v(i11);
            }
        }
    }

    /* renamed from: kc */
    public final void m42668kc() {
        DialogC8106g dialogC8106g = new DialogC8106g(this);
        dialogC8106g.m31017B(getString(C8207R.string.course_online_call_teacher_help_tip));
        dialogC8106g.m31021F(C8207R.string.cancel, null).m31026K(C8207R.string.course_online_call_teacher_help, new DialogInterfaceOnClickListenerC11157x());
        dialogC8106g.show();
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: l6 */
    public void mo33201l6() {
        this.f37660l2.post(new RunnableC11130n0());
    }

    /* renamed from: la */
    public final JSONObject m42669la() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("from", "contrast");
            jSONObject.put("maxPerson", this.f37615X.m42211u3());
            jSONObject.put("title", getString(C8207R.string.course_online_compare_title));
            jSONObject.put("channel", this.f37615X.m42149n3());
            return jSONObject;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return jSONObject;
        }
    }

    /* renamed from: lc */
    public final void m42671lc(boolean waitting) {
        Intent intent = new Intent(this, (Class<?>) LessonMemberSwActivity.class);
        intent.putExtra("currentPage", waitting ? 2 : 1);
        intent.addFlags(131072);
        startActivityForResult(intent, 1003);
    }

    /* renamed from: ma */
    public final LessonOnlineManager m42672ma() {
        if (this.f37615X == null) {
            this.f37615X = LessonOnlineManager.m41732W3(this);
        }
        return this.f37615X;
    }

    /* renamed from: mb */
    public void m42673mb() {
        if (this.f37670p.isActivated()) {
            C6335d.m22919d().m23008u().mo22909i(this.f37630c, "voice onMicClick true...");
            m42640cd(true);
        } else {
            C6335d.m22919d().m23008u().mo22909i(this.f37630c, "voice onMicClick true...");
            m42640cd(false);
        }
    }

    /* renamed from: mc */
    public final void m42674mc() {
        this.f37692w1 = new LessonOnlineDialog(this);
        ArrayList arrayList = new ArrayList();
        boolean zM43558b0 = C11350s1.m43558b0(AccountManager.m97946E().m97969F().getPuid());
        if (zM43558b0 && this.f37615X.f37209Q == null) {
            arrayList.add(getString(C8207R.string.course_task_sign));
            arrayList.add(getString(C8207R.string.course_task_select_person));
            arrayList.add(getString(C8207R.string.attach_test_mission));
            if (this.f37615X.m41960R4() != 9) {
                arrayList.add(getString(C8207R.string.course_task_topic_discuss));
            }
            arrayList.add(getString(C8207R.string.course_task_question));
            arrayList.add(getString(C8207R.string.course_task_vote));
            arrayList.add(getString(C8207R.string.course_online_group_talk));
            arrayList.add(getString(C8207R.string.course_task_active_list));
        }
        ArrayList arrayList2 = new ArrayList();
        if (!zM43558b0 && this.f37615X.m41960R4() == 9) {
            arrayList2.add(getString(C8207R.string.course_online_activity));
        }
        if (C11350s1.m43547D(AccountManager.m97946E().m97969F().getPuid()) != MeetRole.SPECTATOR) {
            arrayList2.add(getString(C8207R.string.course_online_chat));
        }
        if (zM43558b0 && this.f37615X.f37209Q == null) {
            arrayList2.add(getString(C8207R.string.course_online_record));
        }
        if (zM43558b0 && this.f37615X.f37209Q == null) {
            arrayList2.add(getString(C8207R.string.course_online_person_compare));
        }
        arrayList2.add(getString(C8207R.string.common_feedback));
        arrayList2.add(getString(C8207R.string.common_float_view));
        arrayList2.add(getString(C8207R.string.common_setting));
        this.f37692w1.m43676z(arrayList);
        this.f37692w1.m43672B(arrayList2);
        this.f37692w1.m43671A(this);
        this.f37692w1.setCanceledOnTouchOutside(true);
        this.f37692w1.setOnDismissListener(new DialogInterfaceOnDismissListenerC11147t());
        this.f37692w1.show();
        this.f37689v1.setCompoundDrawablesWithIntrinsicBounds(0, C8207R.drawable.lesson_online_icon_more_up, 0, 0);
    }

    @Override // com.chaoxing.mobile.conferencesw.layout.MeetingPageAdapter.InterfaceC11323e
    /* renamed from: n2 */
    public void mo42675n2(int page) {
        this.f37601R.post(new RunnableC11092a1(page));
    }

    /* renamed from: na */
    public final void m42676na() {
        C32813c.m133421k(this, this.f37691w, this.f37618Y, this.f37688v, this.f37665n1, this.f37668o1, new C11090a());
    }

    /* renamed from: nb */
    public final void m42677nb() {
        MeetMainView meetMainViewM43409l;
        MeetingPageAdapter meetingPageAdapter = this.f37605T;
        if (meetingPageAdapter == null || (meetMainViewM43409l = meetingPageAdapter.m43409l()) == null) {
            return;
        }
        meetMainViewM43409l.m43763g();
    }

    /* renamed from: nc */
    public final void m42678nc(MeetRole role) {
        MeetRole meetRole = MeetRole.SPECTATOR;
        if (role != meetRole) {
            m42613Wb(this.f37594O, 0);
            m42613Wb(this.f37697y, 8);
            return;
        }
        m42613Wb(this.f37594O, 8);
        if (role != meetRole) {
            m42613Wb(this.f37697y, 0);
        } else {
            m42613Wb(this.f37697y, 8);
        }
    }

    @Override // com.chaoxing.mobile.conferencesw.view.LessonGroupView.InterfaceC11361a
    /* renamed from: o2 */
    public void mo42679o2(int mode) {
        if (mode == 0) {
            m42696ta();
        } else {
            m42684pc();
        }
    }

    /* renamed from: oa */
    public final String m42680oa() {
        StringBuilder sb2 = new StringBuilder();
        ArrayList arrayList = new ArrayList(C11350s1.m43545A().m43573L());
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            sb2.append(((UserStatusData) arrayList.get(i11)).mUid);
            if (i11 != size - 1) {
                sb2.append(",");
            }
        }
        return sb2.toString();
    }

    /* renamed from: ob */
    public final void m42681ob() {
        if (this.f37597P0 == 0) {
            m42524B9(false);
        }
    }

    /* renamed from: oc */
    public final void m42682oc(UserStatusData userStatusData) {
        MeetRole role = userStatusData == null ? MeetRole.STUDENT : userStatusData.getRole();
        if (C11350s1.m43557a0(role) || LessonOnlineManager.m41729V3().m42195s5()) {
            if (this.f37655k.isActivated()) {
                return;
            }
            m42678nc(role);
            this.f37655k.setOnClickListener(this.f37687u2);
            this.f37655k.setActivated(true);
            this.f37655k.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.icon_meeting_qrcode, 0, 0, 0);
            this.f37655k.setCompoundDrawablePadding((int) C6514d.m23592a(this, 5.0f));
            return;
        }
        if (this.f37655k.isActivated()) {
            m42678nc(role);
            this.f37655k.setOnClickListener(null);
            this.f37655k.setActivated(false);
            this.f37655k.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            this.f37655k.setCompoundDrawablePadding(0);
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        SelPersonInfo selPersonInfo;
        super.onActivityResult(requestCode, resultCode, data);
        C6335d.m22919d().m23008u().mo22909i(this.f37630c, "onActivityResult: " + requestCode + ", result code: " + resultCode);
        if (requestCode == 1002 && Build.VERSION.SDK_INT >= 23) {
            if (!C33328b.m135101a(this)) {
                C6518a.m23606k(this.f37649i, getString(C8207R.string.alert_window_permission_denied)).m23623s();
                return;
            } else {
                this.f37615X.m42111i9();
                finish();
                return;
            }
        }
        if (requestCode == 1003 && resultCode == -1) {
            UserStatusData userStatusDataM43568B = C11350s1.m43545A().m43568B();
            if (userStatusDataM43568B != null && userStatusDataM43568B.getRole() == MeetRole.SPECTATOR) {
                return;
            }
            if (data != null) {
                try {
                    LessonOnlineManager.m41732W3(this).m42080f5(data.getStringExtra("meet_uuid"), data.getStringExtra("meet_classId"), Long.parseLong(data.getStringExtra("activityId")), Long.parseLong(data.getStringExtra("meet_activityId")), data.getIntExtra("type", -1), data.getStringExtra("theme"));
                    this.f37671p1.m43640b();
                    m42549Gb();
                    m42662ic();
                } catch (Exception unused) {
                }
            }
        }
        if (requestCode == 10086) {
            if (data == null) {
                C11312j1.m43298M(getApplicationContext()).m43341K0(this);
            } else {
                RKConfErrorCode rKConfErrorCodeM41966S2 = this.f37615X.m41966S2(true, data);
                if (rKConfErrorCodeM41966S2 == null || rKConfErrorCodeM41966S2.getCode() != RKConfErrorCode.SUCCESS.getCode()) {
                    C6518a.m23606k(this.f37649i, getString(C8207R.string.control_failed)).m23623s();
                    C11312j1.m43298M(getApplicationContext()).m43341K0(this);
                }
            }
        }
        if (requestCode == 1010 && Build.VERSION.SDK_INT >= 23) {
            if (!C33328b.m135101a(this)) {
                C6518a.m23606k(this.f37649i, getString(C8207R.string.alert_window_permission_denied)).m23623s();
                return;
            } else {
                this.f37615X.m42111i9();
                C18599q.m73201E(this, null, 11, this.f37615X.m42149n3(), null, false, true, true, true, true, null, false, -1, "", null, null, "", "", "", 0, "");
                return;
            }
        }
        if (requestCode == 1011) {
            this.f37605T.notifyDataSetChanged();
            return;
        }
        if (requestCode != 65299) {
            if (requestCode != 1012 || Build.VERSION.SDK_INT < 23) {
                return;
            }
            if (C33328b.m135101a(this)) {
                m42530Cb();
                initData();
                return;
            } else {
                C6518a.m23606k(this.f37649i, getString(C8207R.string.alert_window_permission_denied)).m23623s();
                finish();
                return;
            }
        }
        if (resultCode != -1 || data == null) {
            return;
        }
        String stringExtra = data.getStringExtra(SelectPersonFragment.f36769E);
        if (TextUtils.isEmpty(stringExtra) || (selPersonInfo = (SelPersonInfo) DataHolder.m31229e(stringExtra, SelPersonInfo.class).m31236f()) == null) {
            return;
        }
        SelPersonInfo.ArrayListObj<ContactPersonInfo> arrayListObj = selPersonInfo.list_person;
        SelPersonInfo.ArrayListObj<ContactsDepartmentInfo> arrayListObj2 = selPersonInfo.list_dept;
        SelPersonInfo.ArrayListObj<Clazz> arrayListObj3 = selPersonInfo.list_clazz;
        SelPersonInfo.ArrayListObj<Group> arrayListObj4 = selPersonInfo.list_group;
        SelPersonInfo.ArrayListObj<AttChatGroup> arrayListObj5 = selPersonInfo.list_chat_group;
        try {
            JSONObject jSONObject = new JSONObject();
            if (arrayListObj != null && !arrayListObj.isEmpty()) {
                JSONArray jSONArray = new JSONArray();
                Iterator<ContactPersonInfo> it = arrayListObj.iterator();
                while (it.hasNext()) {
                    ContactPersonInfo next = it.next();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("name", next.getName());
                    jSONObject2.put("pic", next.getPic());
                    jSONObject2.put("puid", next.getPuid());
                    jSONArray.put(jSONObject2);
                }
                jSONObject.put("personList", jSONArray);
            }
            if (arrayListObj2 != null && !arrayListObj2.isEmpty()) {
                JSONArray jSONArray2 = new JSONArray();
                Iterator<ContactsDepartmentInfo> it2 = arrayListObj2.iterator();
                while (it2.hasNext()) {
                    ContactsDepartmentInfo next2 = it2.next();
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("id", next2.getId());
                    jSONObject3.put("name", next2.getName());
                    jSONObject3.put("custom", next2.getCustom());
                    jSONArray2.put(jSONObject3);
                }
                jSONObject.put("deptList", jSONArray2);
            }
            if (arrayListObj3 != null && !arrayListObj3.isEmpty()) {
                JSONArray jSONArray3 = new JSONArray();
                Iterator<Clazz> it3 = arrayListObj3.iterator();
                while (it3.hasNext()) {
                    Clazz next3 = it3.next();
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("id", next3.f23564id);
                    jSONObject4.put("name", next3.name);
                    jSONArray3.put(jSONObject4);
                }
                jSONObject.put("clazzList", jSONArray3);
            }
            if (arrayListObj4 != null && !arrayListObj4.isEmpty()) {
                JSONArray jSONArray4 = new JSONArray();
                Iterator<Group> it4 = arrayListObj4.iterator();
                while (it4.hasNext()) {
                    Group next4 = it4.next();
                    JSONObject jSONObject5 = new JSONObject();
                    jSONObject5.put("id", next4.getId());
                    jSONObject5.put("name", next4.getName());
                    jSONObject5.put("bbsid", next4.getBbsid());
                    if (next4.getLogo_img() != null) {
                        jSONObject5.put("pic", next4.getLogo_img().getImgUrl());
                    }
                    jSONArray4.put(jSONObject5);
                }
                jSONObject.put("groupList", jSONArray4);
            }
            if (arrayListObj5 != null && !arrayListObj5.isEmpty()) {
                JSONArray jSONArray5 = new JSONArray();
                Iterator<AttChatGroup> it5 = arrayListObj5.iterator();
                while (it5.hasNext()) {
                    AttChatGroup next5 = it5.next();
                    JSONObject jSONObject6 = new JSONObject();
                    jSONObject6.put("id", next5.getGroupId());
                    jSONObject6.put("name", next5.getGroupName());
                    if (next5.getListPic() != null && !next5.getListPic().isEmpty()) {
                        JSONArray jSONArray6 = new JSONArray();
                        for (int i11 = 0; i11 < next5.getListPic().size(); i11++) {
                            jSONArray6.put(next5.getListPic().get(i11));
                        }
                        jSONObject6.put("avatar", jSONArray6);
                    }
                    jSONArray5.put(jSONObject6);
                }
                jSONObject.put("chatGroupList", jSONArray5);
            }
            if (jSONObject.length() > 0) {
                JSONObject jSONObject7 = new JSONObject();
                jSONObject7.put("meetMembers", m42680oa());
                jSONObject7.put("contactSelection", jSONObject);
                m42545Fc(jSONObject7.toString());
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public void onFloatViewOnClick(C41383b event) {
        if (event == null) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(this.f37630c, "onFloatViewOnClick..." + event.f150586a);
        EventBus.getDefault().removeStickyEvent(event);
        int i11 = event.f150586a;
        if (i11 == 1001) {
            C6335d.m22919d().m23008u().mo22909i(this.f37630c, "voice onFloatViewOnClick onMicClick");
            m42673mb();
        } else if (i11 == 1002) {
            m42665jc();
        } else if (i11 == 1003) {
            m42690rb();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMeetingEnd(C41393l event) {
        CreateNote4VideoFragment createNote4VideoFragment;
        if (!event.f150594a || !this.f37595O1 || (createNote4VideoFragment = this.f37591M1) == null) {
            finish();
        } else {
            createNote4VideoFragment.mo68477Ob();
            this.f37595O1 = false;
        }
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    public void onMemberCountUpdated(int count) {
        runOnUiThread(new RunnableC11158x0(count));
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int state) {
        if (state == 0) {
            C6335d.m22919d().m23008u().mo22909i(this.f37630c, "onPageScrollStateChanged idle,currentPage:" + this.f37597P0);
            m42622Yc();
            this.f37605T.m43415r(this.f37597P0);
            EventBus.getDefault().post(new C41392k(this.f37597P0));
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int position) {
        this.f37597P0 = position;
        if (m42557Ia()) {
            m42524B9(false);
        } else {
            this.f37660l2.sendEmptyMessageDelayed(1009, 3000L);
        }
        m42599Sc();
        m42554Hb(position);
    }

    @Override // com.chaoxing.library.app.BaseActivity, com.chaoxing.library.app.InterfaceC8100a
    public boolean onReceiveMessage(int what, Bundle message) {
        ChattingFragment chattingFragment = this.f37690v2;
        if (chattingFragment != null) {
            chattingFragment.m35668kd(what, message);
        }
        return super.onReceiveMessage(what, message);
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: p5 */
    public void mo33203p5() {
        runOnUiThread(new RunnableC11151u0());
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: q8 */
    public void mo33205q8(int state, boolean isSelf) {
        if (!isSelf || state == LessonOnlineManager.NetWorkQuality.QUALITY_POOR.ordinal()) {
            return;
        }
        if (state == LessonOnlineManager.NetWorkQuality.QUALITY_BAD.ordinal()) {
            runOnUiThread(new RunnableC11136p0());
        } else {
            runOnUiThread(new RunnableC11139q0());
        }
    }

    /* renamed from: qa */
    public HashMap<String, String> m42685qa(String s11) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("compareData", s11);
        return linkedHashMap;
    }

    @Override // com.chaoxing.mobile.conferencesw.view.RaiseHandListView.InterfaceC11406e
    /* renamed from: r2 */
    public void mo42688r2(RaiseHandsPerson handsPerson, int selectType) {
        if (handsPerson == null) {
            return;
        }
        if (selectType == 0) {
            LessonOnlineManager.m41732W3(this).m41995V7(handsPerson.getHandPuid(), handsPerson.getHandName(), 1);
        } else if (selectType == 1) {
            LessonOnlineManager.m41732W3(this).m42012X7(handsPerson.getHandPuid(), handsPerson.getHandName(), 1);
        } else if (selectType == 2) {
            LessonOnlineManager.m41732W3(this).m42003W7(handsPerson.getHandPuid(), handsPerson.getHandName(), 1);
        }
    }

    /* renamed from: sa */
    public final int m42692sa() {
        MeetViewPager meetViewPager = this.f37601R;
        if (meetViewPager == null) {
            return 0;
        }
        return meetViewPager.getChildCount();
    }

    /* renamed from: sb */
    public final void m42693sb() {
        String strM42167p3 = this.f37615X.m42167p3();
        EMGroup group = EMClient.getInstance().groupManager().getGroup(strM42167p3);
        m42617Xb(this.f37631c0, true);
        m42631ac();
        Bundle bundle = new Bundle();
        bundle.putString("imGroupName", strM42167p3);
        if (group == null) {
            C6335d.m22919d().m23008u().mo22909i(this.f37630c, "获取群聊信息失败");
            if (TextUtils.isEmpty(strM42167p3)) {
                return;
            }
            ChattingFragment chattingFragment = new ChattingFragment();
            this.f37690v2 = chattingFragment;
            chattingFragment.setArguments(bundle);
            this.f37690v2.m35683qe(this.f37693w2);
            if (m42368Ka()) {
                m42521Aa();
                m42617Xb(this.f37621Z, false);
            }
            getSupportFragmentManager().beginTransaction().replace(C8207R.id.chat_container, this.f37690v2).commitAllowingStateLoss();
            m42544Fb();
            m42617Xb(findViewById(C8207R.id.chat_container), true);
            return;
        }
        if (group.getGroupPermissionType() == EMGroup.EMGroupPermissionType.none && C8717g0.m33289k0(group) >= group.getMaxUserCount()) {
            m42643dc();
            return;
        }
        if (C8768q1.m33767p1(group) || C8768q1.m33757l1(group) || C8768q1.m33775t1(group)) {
            bundle.putParcelable("chatCourseInfo", m42666ka(strM42167p3));
            bundle.putInt(C10883e.f36843a, C10883e.f36873p);
            this.f37690v2 = new CourseChatFragment();
        } else {
            this.f37690v2 = new ChattingFragment();
        }
        if (m42368Ka()) {
            m42521Aa();
            m42617Xb(this.f37621Z, false);
        }
        this.f37690v2.setArguments(bundle);
        this.f37690v2.m35683qe(this.f37693w2);
        getSupportFragmentManager().beginTransaction().replace(C8207R.id.chat_container, this.f37690v2).commitAllowingStateLoss();
        m42544Fb();
        m42617Xb(findViewById(C8207R.id.chat_container), true);
    }

    /* renamed from: sc */
    public final void m42694sc() {
        DialogC8106g dialogC8106g = new DialogC8106g(this);
        dialogC8106g.m31017B(getString(C8207R.string.course_online_sure_to_leave));
        dialogC8106g.setCancelable(false);
        dialogC8106g.m31021F(C8207R.string.cancel, new DialogInterfaceOnClickListenerC11121k0());
        dialogC8106g.m31026K(C8207R.string.course_online_leave, new DialogInterfaceOnClickListenerC11124l0()).show();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void startActivityForResult(@NonNull Intent intent, int requestCode) {
        if (intent.hasExtra("webViewerParams")) {
            try {
                WebViewerParams webViewerParams = (WebViewerParams) intent.getParcelableExtra("webViewerParams");
                if (webViewerParams != null && !TextUtils.isEmpty(webViewerParams.getUrl())) {
                    C2981f.m4422e().m4428g(webViewerParams.getUrl(), 0, toString());
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        } else if (intent.hasExtra("cloudFile")) {
            try {
                CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) intent.getParcelableExtra("cloudFile");
                if (cloudDiskFile1 != null) {
                    String strM4426d = C2981f.m4422e().m4426d(cloudDiskFile1);
                    if (!TextUtils.isEmpty(strM4426d)) {
                        C2981f.m4422e().m4428g(strM4426d, 0, toString());
                    }
                }
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
        super.startActivityForResult(intent, requestCode);
    }

    @Override // com.chaoxing.mobile.conferencesw.layout.MeetingPageAdapter.InterfaceC11323e
    /* renamed from: t3 */
    public void mo42695t3(View view1, MotionEvent motionEvent) {
        LessonBarrageFragment lessonBarrageFragment = this.f37565B2;
        if (lessonBarrageFragment != null) {
            lessonBarrageFragment.m42975M9(view1, motionEvent);
        }
    }

    /* renamed from: ta */
    public final void m42696ta() {
        m42715yb(String.format("https://k.chaoxing.com/res/app/meet/group/manageActivity.html?uuid=%s&activityId=%s&meet_activityId=%s&type=all&classId=%s", this.f37615X.m41976T4(), this.f37615X.m42096h3() + "", this.f37615X.m42150n4() + "", this.f37615X.m42184r3()), getString(C8207R.string.course_online_group_manage));
    }

    /* renamed from: tc */
    public final void m42698tc(List<RaiseHandsPerson> handsPersonList) {
        if (handsPersonList == null || handsPersonList.isEmpty()) {
            m42613Wb(this.f37573E, 8);
            return;
        }
        String str = handsPersonList.size() + "人正在申请 共享屏幕";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-1), str.length() - 4, str.length(), 34);
        this.f37578G.setText(spannableStringBuilder);
        m42613Wb(this.f37573E, 0);
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: u2 */
    public void mo33207u2() {
        runOnUiThread(new Runnable() { // from class: com.chaoxing.mobile.conferencesw.c1
            @Override // java.lang.Runnable
            public final void run() {
                LesssonOnlineActivitySw.m42441g5(this.f38113a);
            }
        });
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: u4 */
    public void mo33208u4() {
        runOnUiThread(new Runnable() { // from class: com.chaoxing.mobile.conferencesw.w0
            @Override // java.lang.Runnable
            public final void run() {
                LesssonOnlineActivitySw.m42419a5(this.f38940a);
            }
        });
    }

    /* renamed from: uc */
    public final void m42701uc(List<RaiseHandsPerson> handsPersonList) {
        if (handsPersonList == null || handsPersonList.isEmpty()) {
            m42613Wb(this.f37570D, 8);
            return;
        }
        String str = handsPersonList.size() + "人正在申请 开启视频";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-1), str.length() - 4, str.length(), 34);
        this.f37576F.setText(spannableStringBuilder);
        m42613Wb(this.f37570D, 0);
    }

    /* renamed from: va */
    public final void m42703va(TData<CourseTeacherData> data) {
        CourseTeacherData data2;
        List<CourseTeacher> list;
        List<TeacherBean> data3;
        if (data == null || (data2 = data.getData()) == null || (list = data2.data) == null || list.isEmpty()) {
            return;
        }
        for (CourseTeacher courseTeacher : list) {
            TeacherPerson person = courseTeacher.getPerson();
            if (person != null && (data3 = person.getData()) != null && !data3.isEmpty()) {
                for (TeacherBean teacherBean : data3) {
                    if (teacherBean != null && !TextUtils.isEmpty(teacherBean.getUserid())) {
                        C11276b c11276b = new C11276b();
                        C6335d.m22919d().m23008u().mo22909i(this.f37630c, "MeetTeacherRoleBean = " + teacherBean.getUserid());
                        c11276b.m43074d(teacherBean.getUserid());
                        c11276b.m43073c(courseTeacher.getRole());
                        C11350s1.m43550H().add(c11276b);
                    }
                }
            }
        }
        C11350s1.m43545A().m43615v0();
    }

    /* renamed from: vc */
    public final void m42705vc(List<RaiseHandsPerson> handsPersonList) {
        if (handsPersonList == null || handsPersonList.isEmpty()) {
            m42613Wb(this.f37566C, 8);
            return;
        }
        String str = handsPersonList.size() + "人正在 举手";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-1), str.length() - 2, str.length(), 34);
        this.f37586K.setText(spannableStringBuilder);
        m42613Wb(this.f37566C, 0);
    }

    /* renamed from: wb */
    public final void m42707wb(Bundle bundle) throws Resources.NotFoundException {
        this.f37601R.setCurrentItem(0);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f37567C0.getLayoutParams();
        if (marginLayoutParams != null) {
            marginLayoutParams.height = (int) C6514d.m23592a(getApplicationContext(), 221.0f);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f37587K1.getLayoutParams();
        if (marginLayoutParams2 != null) {
            marginLayoutParams2.topMargin = (int) C6514d.m23592a(getApplicationContext(), 211.0f);
        }
        m42613Wb(this.f37587K1, 0);
        UserStatusData userStatusDataM43569G = C11350s1.m43545A().m43569G();
        if (userStatusDataM43569G == null || C11350s1.m43559c0(userStatusDataM43569G.mUid)) {
            this.f37577F1.setAlpha(0.0f);
        } else {
            this.f37577F1.setAlpha(1.0f);
        }
        if (this.f37591M1 == null) {
            this.f37591M1 = new CreateNote4VideoFragment();
        }
        if (bundle == null) {
            C32825f.m133578j().m133591i(getApplicationContext(), "").observe(this, new C11122k1());
            return;
        }
        this.f37591M1.setArguments(bundle);
        this.f37605T.m43414q(this.f37595O1);
        if (this.f37591M1.isAdded()) {
            return;
        }
        getSupportFragmentManager().beginTransaction().add(C8207R.id.fl_note_editor, this.f37591M1).commitAllowingStateLoss();
    }

    /* renamed from: xa */
    public final void m42710xa() {
        if (this.f37621Z.getVisibility() == 0 || this.f37629b2.isRunning()) {
            if (this.f37629b2.isRunning()) {
                this.f37629b2.cancel();
            }
            float fAbs = Math.abs(this.f37621Z.getMeasuredHeight() + this.f37621Z.getTranslationY());
            long measuredHeight = (long) ((this.f37621Z.getMeasuredHeight() / 300.0f) * fAbs);
            this.f37629b2.removeAllUpdateListeners();
            this.f37629b2.setFloatValues(0.0f, fAbs);
            this.f37629b2.setDuration(measuredHeight).addUpdateListener(new C11128m1(fAbs));
            this.f37629b2.start();
            m42718za(measuredHeight);
        }
    }

    /* renamed from: xb */
    public void m42711xb(boolean refreshUi) {
        boolean zM42002W6 = this.f37615X.m42002W6();
        C6335d.m22919d().m23008u().mo22909i(this.f37630c, "----openSpeaker----" + zM42002W6);
        if (zM42002W6) {
            this.f37615X.m41954Q6();
            if (refreshUi) {
                this.f37607U.setImageResource(C8207R.drawable.ic_conferencesw_speeker);
            }
            this.f37607U.setActivated(true);
        }
    }

    /* renamed from: y9 */
    public final void m42713y9() {
        AppBarLayout appBarLayout = this.f37621Z;
        if (appBarLayout == null || appBarLayout.getViewTreeObserver() == null) {
            return;
        }
        this.f37621Z.getViewTreeObserver().addOnGlobalLayoutListener(this.f37684t2);
    }

    /* renamed from: ya */
    public final void m42714ya() {
        if (this.f37631c0.getVisibility() != 0 && !this.f37633c2.isRunning()) {
            C6335d.m22919d().m23008u().mo22907e(this.f37630c, "hideBottomNavigation = " + this.f37631c0.getVisibility());
            return;
        }
        if (this.f37633c2.isRunning()) {
            this.f37633c2.cancel();
        }
        float fAbs = Math.abs(this.f37631c0.getMeasuredHeight() - this.f37631c0.getTranslationY());
        this.f37633c2.removeAllUpdateListeners();
        this.f37633c2.setFloatValues(0.0f, fAbs);
        this.f37633c2.setDuration((long) ((this.f37631c0.getMeasuredHeight() / 300.0f) * fAbs)).addUpdateListener(new C11140q1(fAbs));
        this.f37633c2.start();
    }

    /* renamed from: yc */
    public final void m42716yc(long duration) {
        if (this.f37575E2.isRunning()) {
            this.f37575E2.cancel();
        }
        C6514d.m23592a(this, 10.0f);
        float fAbs = Math.abs(this.f37700z.getTranslationY());
        this.f37575E2.removeAllUpdateListeners();
        this.f37575E2.setFloatValues(fAbs, 0.0f);
        this.f37575E2.setDuration(duration).addUpdateListener(new C11134o1());
        this.f37575E2.start();
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: z7 */
    public void mo33212z7() {
        LessonOnlineManager lessonOnlineManager = this.f37615X;
        if (lessonOnlineManager.f37209Q != null) {
            m42613Wb(this.f37677r1, 8);
            m42613Wb(this.f37680s1, 8);
            m42613Wb(this.f37683t1, 8);
            C6335d.m22919d().m23008u().mo22909i(this.f37630c, "fxa updateRecordButton gone 1");
            return;
        }
        if (lessonOnlineManager.m42133l4() != null) {
            m42613Wb(this.f37677r1, 0);
            m42613Wb(this.f37680s1, 0);
            m42603Tc();
            C6335d.m22919d().m23008u().mo22909i(this.f37630c, "fxa updateRecordButton visible 1");
        } else if (this.f37615X.m41831B4() != 0) {
            m42613Wb(this.f37677r1, 0);
            m42613Wb(this.f37680s1, 0);
            m42603Tc();
            C6335d.m22919d().m23008u().mo22909i(this.f37630c, "fxa updateRecordButton visible 2");
        } else {
            m42613Wb(this.f37677r1, 8);
            m42613Wb(this.f37680s1, 8);
            m42613Wb(this.f37683t1, 8);
            C6335d.m22919d().m23008u().mo22909i(this.f37630c, "fxa updateRecordButton gone 2");
        }
        LessonOnlineDialog lessonOnlineDialog = this.f37692w1;
        if (lessonOnlineDialog != null) {
            lessonOnlineDialog.m43673C();
        }
    }

    /* renamed from: z9 */
    public final void m42717z9() {
        LessonGroupView lessonGroupView = this.f37671p1;
        if ((lessonGroupView == null || lessonGroupView.getVisibility() != 0) && !m42557Ia()) {
            ViewOnClickListenerC18500d viewOnClickListenerC18500d = this.f37696x2;
            if (viewOnClickListenerC18500d == null || !viewOnClickListenerC18500d.isShowing()) {
                this.f37660l2.removeMessages(1009);
                if (C11350s1.m43545A().m43589f0() || m42692sa() > 1) {
                    m42613Wb(this.f37574E1, 8);
                    m42613Wb(this.f37568C1, 8);
                    m42613Wb(this.f37589L1, 8);
                    m42522Ab();
                    m42613Wb(this.f37616X0, 8);
                    m42651ga(Boolean.TRUE);
                    m42533D9();
                    m42578Nc();
                    m42599Sc();
                    ViewOnClickListenerC18530k1 viewOnClickListenerC18530k1 = this.f37598P1;
                    if (viewOnClickListenerC18530k1 != null && viewOnClickListenerC18530k1.isShowing()) {
                        this.f37598P1.dismiss();
                    }
                    this.f37635d1 = true;
                }
            }
        }
    }

    /* renamed from: za */
    public final void m42718za(long duration) {
        if (this.f37575E2.isRunning()) {
            this.f37575E2.cancel();
        }
        float fM23592a = C6514d.m23592a(this, 10.0f);
        float fAbs = Math.abs(C6515e.m23599d(this));
        if (m42368Ka()) {
            fAbs -= fM23592a;
        }
        this.f37575E2.removeAllUpdateListeners();
        this.f37575E2.setFloatValues(0.0f, fAbs);
        this.f37575E2.setDuration(duration).addUpdateListener(new C11131n1());
        this.f37575E2.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ka */
    public boolean m42368Ka() {
        if (m42481pa() == 2) {
            return true;
        }
        return false;
    }

    /* renamed from: Q9 */
    private void m42387Q9() {
        MeetingBean meetingBeanM42159o4;
        ActiveLink activeLink;
        UserStatusData userStatusDataM43568B = C11350s1.m43545A().m43568B();
        if (userStatusDataM43568B != null && C11350s1.m43557a0(userStatusDataM43568B.getRole()) && (meetingBeanM42159o4 = LessonOnlineManager.m41729V3().m42159o4()) != null && (activeLink = meetingBeanM42159o4.activeLink) != null && activeLink.getTeaClassActivity() != null) {
            ActiveLinkItem teaClassActivity = meetingBeanM42159o4.activeLink.getTeaClassActivity();
            C22674c.m90871b(this, teaClassActivity.getName(), teaClassActivity.getUrl());
        }
    }

    /* renamed from: V9 */
    private void m42407V9() {
        ActiveLink activeLink;
        C6335d.m22919d().m23008u().mo22909i(this.f37630c, "courseTestMission");
        MeetingBean meetingBeanM42159o4 = LessonOnlineManager.m41729V3().m42159o4();
        if (meetingBeanM42159o4 != null && (activeLink = meetingBeanM42159o4.activeLink) != null && activeLink.getPractice() != null) {
            m42697tb(meetingBeanM42159o4.activeLink.getPractice().getUrl());
        }
    }

    /* renamed from: a5 */
    public static /* synthetic */ void m42419a5(LesssonOnlineActivitySw lesssonOnlineActivitySw) {
        lesssonOnlineActivitySw.getClass();
        if (C26119y.m106919e0(lesssonOnlineActivitySw)) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(lesssonOnlineActivitySw.f37630c, "onAudioRouteEarpiece...");
        lesssonOnlineActivitySw.m42629aa();
        lesssonOnlineActivitySw.f37615X.m42077f2();
        lesssonOnlineActivitySw.f37607U.setClickable(true);
        lesssonOnlineActivitySw.f37607U.setOnClickListener(lesssonOnlineActivitySw.f37687u2);
        lesssonOnlineActivitySw.f37607U.setImageResource(C8207R.drawable.ic_conferencesw_speeker_ear);
        lesssonOnlineActivitySw.f37607U.setActivated(false);
    }

    /* renamed from: b5 */
    public static /* synthetic */ void m42421b5(LesssonOnlineActivitySw lesssonOnlineActivitySw, DialogInterface dialogInterface, int i11) {
        lesssonOnlineActivitySw.getClass();
        lesssonOnlineActivitySw.startActivityForResult(C33328b.m135102b(lesssonOnlineActivitySw), 1002);
    }

    /* renamed from: c5 */
    public static /* synthetic */ void m42424c5(LesssonOnlineActivitySw lesssonOnlineActivitySw) {
        lesssonOnlineActivitySw.getClass();
        if (C26119y.m106919e0(lesssonOnlineActivitySw)) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(lesssonOnlineActivitySw.f37630c, "onAudioRouteSpeakerPhone...");
        lesssonOnlineActivitySw.m42629aa();
        lesssonOnlineActivitySw.f37615X.m42077f2();
        lesssonOnlineActivitySw.f37607U.setClickable(true);
        lesssonOnlineActivitySw.f37607U.setOnClickListener(lesssonOnlineActivitySw.f37687u2);
        lesssonOnlineActivitySw.f37607U.setImageResource(C8207R.drawable.ic_conferencesw_speeker);
        lesssonOnlineActivitySw.f37607U.setActivated(true);
    }

    /* renamed from: e5 */
    public static /* synthetic */ void m42432e5(LesssonOnlineActivitySw lesssonOnlineActivitySw) {
        lesssonOnlineActivitySw.getClass();
        if (C26119y.m106919e0(lesssonOnlineActivitySw)) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(lesssonOnlineActivitySw.f37630c, "onAudioRouteBluetooth...");
        lesssonOnlineActivitySw.m42629aa();
        lesssonOnlineActivitySw.f37615X.m42077f2();
        lesssonOnlineActivitySw.f37607U.setClickable(true);
        lesssonOnlineActivitySw.f37607U.setOnClickListener(lesssonOnlineActivitySw.f37687u2);
        lesssonOnlineActivitySw.f37607U.setImageResource(C8207R.drawable.ic_lesson_audio_bluetooth);
    }

    /* renamed from: f5 */
    public static /* synthetic */ void m42437f5(LesssonOnlineActivitySw lesssonOnlineActivitySw, Boolean bool) {
        lesssonOnlineActivitySw.getClass();
        C6335d.m22919d().m23008u().mo22909i(lesssonOnlineActivitySw.f37630c, "READ_PHONE_STATE = " + bool);
    }

    /* renamed from: g5 */
    public static /* synthetic */ void m42441g5(LesssonOnlineActivitySw lesssonOnlineActivitySw) {
        lesssonOnlineActivitySw.getClass();
        if (C26119y.m106919e0(lesssonOnlineActivitySw)) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(lesssonOnlineActivitySw.f37630c, "----onAudioRouteHeadset----");
        lesssonOnlineActivitySw.m42629aa();
        lesssonOnlineActivitySw.f37615X.m42077f2();
        lesssonOnlineActivitySw.f37607U.setImageResource(C8207R.drawable.ic_headset);
        lesssonOnlineActivitySw.f37607U.setClickable(true);
        lesssonOnlineActivitySw.f37607U.setOnClickListener(lesssonOnlineActivitySw.f37687u2);
    }

    /* renamed from: i5 */
    public static /* synthetic */ void m42450i5(LesssonOnlineActivitySw lesssonOnlineActivitySw, C11415c c11415c, View view) {
        lesssonOnlineActivitySw.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        C26117w.m106850b(lesssonOnlineActivitySw, lesssonOnlineActivitySw.m42672ma().f37177C1);
        C6518a.m23606k(lesssonOnlineActivitySw, lesssonOnlineActivitySw.getString(C8207R.string.course_online_clipboard_tip)).m23623s();
        c11415c.dismiss();
        NBSActionInstrumentation.onClickEventExit();
    }

    private void initData() {
        C6335d.m22919d().m23008u().mo22909i(this.f37630c, "initData..." + LessonOnlineManager.m41792q5());
        if (!this.f37610V0) {
            C11350s1.m43550H().clear();
            m42676na();
            return;
        }
        m42529Ca();
        mo33183H7();
        mo33190S5();
        mo33202n7();
        m42582Oc();
        LessonOnlineManager.m41729V3().m42086g2();
    }

    /* renamed from: j5 */
    public static /* synthetic */ void m42455j5(LesssonOnlineActivitySw lesssonOnlineActivitySw, C11415c c11415c, View view) {
        lesssonOnlineActivitySw.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        C26117w.m106850b(lesssonOnlineActivitySw, lesssonOnlineActivitySw.m42672ma().m42239x4());
        C6518a.m23606k(lesssonOnlineActivitySw, lesssonOnlineActivitySw.getString(C8207R.string.course_online_clipboard_tip)).m23623s();
        c11415c.dismiss();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: l5 */
    public static /* synthetic */ void m42463l5(LesssonOnlineActivitySw lesssonOnlineActivitySw, C11415c c11415c, View view) {
        lesssonOnlineActivitySw.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        lesssonOnlineActivitySw.m42691rc();
        c11415c.dismiss();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: n5 */
    public static /* synthetic */ void m42470n5(LesssonOnlineActivitySw lesssonOnlineActivitySw, DialogInterface dialogInterface, int i11) {
        lesssonOnlineActivitySw.getClass();
        dialogInterface.dismiss();
        lesssonOnlineActivitySw.m42637ca();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: pa */
    public int m42481pa() {
        if (getRequestedOrientation() == 0 || getResources().getConfiguration().orientation == 2) {
            return 2;
        }
        return 1;
    }

    /* renamed from: q5 */
    public static /* synthetic */ void m42482q5(LesssonOnlineActivitySw lesssonOnlineActivitySw, C11415c c11415c, View view) {
        lesssonOnlineActivitySw.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        lesssonOnlineActivitySw.m42687qc();
        c11415c.dismiss();
        NBSActionInstrumentation.onClickEventExit();
    }

    private void setSystemUI() {
        Window window = getWindow();
        if (Build.VERSION.SDK_INT >= 28) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.layoutInDisplayCutoutMode = 1;
            window.setAttributes(attributes);
        }
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        WindowCompat.setDecorFitsSystemWindows(window, false);
        WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());
        insetsController.setAppearanceLightStatusBars(false);
        insetsController.setAppearanceLightNavigationBars(false);
        AppBarLayout appBarLayout = (AppBarLayout) findViewById(C8207R.id.appBarLayout);
        View viewFindViewById = findViewById(C8207R.id.ll_bottom);
        View viewFindViewById2 = findViewById(C8207R.id.ll_note_editor);
        int paddingTop = appBarLayout.getPaddingTop();
        int paddingStart = appBarLayout.getPaddingStart();
        int paddingEnd = appBarLayout.getPaddingEnd();
        int paddingBottom = viewFindViewById.getPaddingBottom();
        ViewCompat.setOnApplyWindowInsetsListener(getWindow().getDecorView(), new C11153v(appBarLayout, paddingStart, paddingTop, paddingEnd, viewFindViewById, viewFindViewById.getPaddingStart(), viewFindViewById.getPaddingEnd(), paddingBottom, viewFindViewById2));
    }

    /* renamed from: u5 */
    public static /* synthetic */ void m42497u5(LesssonOnlineActivitySw lesssonOnlineActivitySw, View view, int i11, ContactPersonInfo contactPersonInfo) {
        lesssonOnlineActivitySw.getClass();
        if (contactPersonInfo != null) {
            C6335d.m22919d().m23008u().mo22909i(lesssonOnlineActivitySw.f37630c, "onItemViewClick..." + contactPersonInfo.getStatus());
            if (contactPersonInfo.getStatus() == 0) {
                LessonOnlineManager.m41732W3(lesssonOnlineActivitySw).m42196s6(contactPersonInfo, lesssonOnlineActivitySw.new C11110g1(contactPersonInfo));
            } else if (contactPersonInfo.getStatus() == 2) {
                LessonOnlineManager.m41732W3(lesssonOnlineActivitySw).m42250y6(contactPersonInfo, lesssonOnlineActivitySw.new C11113h1(contactPersonInfo));
            }
        }
    }

    /* renamed from: v5 */
    public static /* synthetic */ void m42501v5(LesssonOnlineActivitySw lesssonOnlineActivitySw, List list, C38875b c38875b) {
        lesssonOnlineActivitySw.getClass();
        list.add(c38875b);
        if (list.size() == 2) {
            if (((C38875b) list.get(0)).f141759b && ((C38875b) list.get(1)).f141759b) {
                lesssonOnlineActivitySw.m42530Cb();
                lesssonOnlineActivitySw.initData();
                return;
            }
            if ("android.permission.CAMERA".equals(((C38875b) list.get(0)).f141758a) & (!((C38875b) list.get(0)).f141759b)) {
                C6518a.m23605j(lesssonOnlineActivitySw, C8207R.string.public_permission_camera).m23623s();
            }
            if ("android.permission.RECORD_AUDIO".equals(((C38875b) list.get(1)).f141758a) & (!((C38875b) list.get(1)).f141759b)) {
                C6518a.m23605j(lesssonOnlineActivitySw, C8207R.string.public_permission_record_audio).m23623s();
            }
            lesssonOnlineActivitySw.finish();
        }
    }

    /* renamed from: Aa */
    public final void m42521Aa() {
        WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView()).hide(WindowInsetsCompat.Type.statusBars());
    }

    /* renamed from: Ab */
    public final void m42522Ab() {
        C7685b.m29117f(this).m29134r();
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: B2 */
    public void mo33182B2() {
        C6335d.m22919d().m23008u().mo22909i(this.f37630c, "onStartScreenShareSuccess...");
        m42594Rb(true);
        LessonOnlineManager.m41732W3(this).m42215u7();
        m42659hc(true);
    }

    /* renamed from: B9 */
    public final void m42524B9(boolean fullSceen) {
        m42528C9(fullSceen, m42557Ia());
    }

    /* renamed from: Ba */
    public final void m42525Ba() {
        if (C26119y.m106919e0(getBaseContext())) {
            return;
        }
        int iM23593b = (int) C6514d.m23593b(getBaseContext(), this.f37631c0.getMeasuredHeight());
        if (iM23593b <= 56) {
            iM23593b = 56;
        }
        int i11 = iM23593b + 26;
        if (this.f37635d1 && m42368Ka()) {
            i11 = 25;
        }
        LessonBarrageFragment lessonBarrageFragment = this.f37565B2;
        if (lessonBarrageFragment != null && lessonBarrageFragment.f38063x) {
            i11 = 0;
        }
        m42565Kb(i11);
    }

    /* renamed from: Cc */
    public void m42531Cc() {
        Sensor sensor;
        if (LessonOnlineManager.m41779m3(getContentResolver()) && (sensor = this.f37647h1) != null && !this.f37681s2) {
            this.f37644g1.registerListener(this.f37678r2, sensor, 3, this.f37666n2);
            this.f37681s2 = true;
        }
    }

    /* renamed from: Da */
    public final void m42534Da() {
        if (LessonOnlineManager.m41792q5()) {
            this.f37615X.m42205t6(LessonOnlineManager.m41732W3(this).m42132l3());
            return;
        }
        boolean zM91463d = C22794t.m91463d();
        LessonOnlineManager.m41732W3(this).m41872G4();
        boolean zM91462c = C22794t.m91462c();
        C6335d.m22919d().m23008u().mo22909i(this.f37630c, "initIcVoice = " + zM91463d);
        if (zM91462c) {
            mo33199d7();
        } else if (zM91463d) {
            mo33207u2();
        } else {
            mo33194X8();
        }
    }

    /* renamed from: E9 */
    public void m42537E9() {
        if (C11330m.m43460j() == 1 && C11330m.m43457g() != 1 && C11330m.m43455e() == 0 && C11350s1.m43554W(String.valueOf(C11350s1.m43545A().f38513i))) {
            UserStatusData userStatusDataM43568B = C11350s1.m43545A().m43568B();
            if (userStatusDataM43568B != null && !userStatusDataM43568B.containStatus(2)) {
                this.f37670p.setTextColor(getResources().getColor(C8207R.color.white));
                return;
            } else {
                this.f37670p.setTextColor(1291845631);
                return;
            }
        }
        this.f37670p.setTextColor(getResources().getColor(C8207R.color.white));
    }

    /* renamed from: Eb */
    public final void m42539Eb() {
        C6335d.m22919d().m23008u().mo22909i(this.f37630c, "resetAdapter...");
        if (getRequestedOrientation() == 0) {
            setRequestedOrientation(1);
        } else {
            setRequestedOrientation(0);
        }
    }

    @Override // com.chaoxing.mobile.conferencesw.layout.MeetingPageAdapter.InterfaceC11323e
    /* renamed from: G3 */
    public void mo42546G3() {
        m42683pb();
    }

    /* renamed from: G9 */
    public final void m42547G9() {
        C40496a.m164887c().mo31222a(new C11091a0()).mo31204a(this, new C11161z());
    }

    /* renamed from: H9 */
    public final void m42552H9(int groupType) {
        LessonOnlineManager.m41732W3(this).m42044b4().observe(this, new C11096c(groupType));
    }

    /* renamed from: Hc */
    public final void m42555Hc() {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (!C11350s1.m43558b0(puid) && !C11350s1.m43562h0(puid)) {
            LessonOnlineManager lessonOnlineManager = this.f37615X;
            if (lessonOnlineManager != null && lessonOnlineManager.f37205O != null) {
                if (lessonOnlineManager.f37209Q != null) {
                    m42613Wb(this.f37602R1, 8);
                    return;
                } else {
                    m42613Wb(this.f37602R1, 0);
                    return;
                }
            }
            m42613Wb(this.f37602R1, 8);
            return;
        }
        m42613Wb(this.f37602R1, 8);
    }

    /* renamed from: I9 */
    public void m42556I9() {
        if (LessonOnlineManager.m41779m3(getContentResolver())) {
            m42531Cc();
        } else {
            m42536Dc();
        }
    }

    /* renamed from: Ib */
    public void m42558Ib() {
        if (LessonOnlineManager.m41729V3().m42095h2()) {
            m42598Sb(this.f37661m, C8207R.string.ys_end);
        } else {
            m42598Sb(this.f37661m, C8207R.string.course_online_leave);
        }
        if (C11350s1.m43563i0(C11350s1.m43547D(AccountManager.m97946E().m97969F().getPuid()))) {
            this.f37661m.setTextColor(-700859);
        } else if (C11330m.f38430b == 1) {
            this.f37661m.setTextColor(-700859);
        } else {
            this.f37661m.setTextColor(1291144773);
        }
    }

    /* renamed from: Ic */
    public final void m42559Ic() {
        m42599Sc();
        m42578Nc();
    }

    /* renamed from: Jc */
    public final void m42563Jc(List<UserStatusData> userStatusData) throws Resources.NotFoundException {
        m42566Kc(userStatusData, m42576Na());
    }

    /* renamed from: K9 */
    public final void m42564K9() {
        if (!LessonOnlineManager.m41732W3(this).f37294v1) {
            m42704vb();
        } else {
            m42575N9();
        }
    }

    @Override // p045b9.InterfaceC2930m
    /* renamed from: L0 */
    public /* synthetic */ LiveData mo4115L0() {
        return C2929l.m4112a(this);
    }

    /* renamed from: Lc */
    public final void m42570Lc() {
        if (!C11350s1.m43558b0(AccountManager.m97946E().m97969F().getPuid())) {
            m42613Wb(this.f37671p1, 8);
            return;
        }
        LessonOnlineManager lessonOnlineManager = this.f37615X;
        if (lessonOnlineManager != null && lessonOnlineManager.f37205O != null) {
            if (lessonOnlineManager.f37209Q != null) {
                m42613Wb(this.f37671p1, 8);
                return;
            } else {
                m42662ic();
                return;
            }
        }
        m42613Wb(this.f37671p1, 8);
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: M8 */
    public void mo33185M8() {
        m42681ob();
    }

    /* renamed from: Mc */
    public final void m42574Mc() {
        if (!C11350s1.m43563i0(C11350s1.m43547D(AccountManager.m97946E().m97969F().getPuid()))) {
            if (LessonOnlineManager.m41732W3(this).f37209Q != null) {
                if (!C11350s1.m43545A().m43579R()) {
                    if (LessonOnlineManager.m41732W3(this).m42063d5()) {
                        this.f37616X0.setImageResource(C8207R.drawable.icon_calling_teacher);
                    } else {
                        this.f37616X0.setImageResource(C8207R.drawable.icon_call_teacher);
                    }
                    this.f37616X0.setClickable(true);
                } else {
                    this.f37616X0.setClickable(false);
                    this.f37616X0.setImageResource(C8207R.drawable.icon_call_teacher_unable);
                }
                if (!this.f37635d1) {
                    m42613Wb(this.f37616X0, 0);
                }
            } else {
                m42613Wb(this.f37616X0, 8);
            }
            m42613Wb(this.f37674q1, 8);
            return;
        }
        m42613Wb(this.f37616X0, 8);
        if (C11350s1.m43563i0(C11350s1.m43547D(AccountManager.m97946E().m97969F().getPuid()))) {
            m42613Wb(this.f37674q1, 0);
            this.f37674q1.m43638c();
        } else {
            m42613Wb(this.f37674q1, 8);
        }
    }

    /* renamed from: N9 */
    public final void m42575N9() {
        C6335d.m22919d().m23008u().mo22909i(this.f37630c, "closeLive...");
        C22799v0.m91521c(this, "", "https://k.chaoxing.com/app/live/infoPage?uuid=" + this.f37615X.m41976T4() + "&liveId=" + LessonOnlineManager.m41732W3(this).f37174B1 + "&open=1", 0);
    }

    /* renamed from: Na */
    public final boolean m42576Na() {
        if (getLifecycle() != null && getLifecycle().getCurrentState() != null) {
            Lifecycle.State currentState = getLifecycle().getCurrentState();
            if (currentState.isAtLeast(Lifecycle.State.STARTED) || currentState.isAtLeast(Lifecycle.State.RESUMED)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: O3 */
    public void mo33187O3() throws Resources.NotFoundException {
        C6335d.m22919d().m23008u().mo22909i(this.f37630c, "onScrollToScreenShare");
        this.f37597P0 = 0;
        this.f37601R.setCurrentItem(0, true);
        m42533D9();
    }

    /* renamed from: Oc */
    public final void m42582Oc() {
        if (C11350s1.m43558b0(AccountManager.m97946E().m97969F().getPuid())) {
            m42613Wb(this.f37600Q1, 8);
            return;
        }
        LessonOnlineManager lessonOnlineManager = this.f37615X;
        if (lessonOnlineManager != null && lessonOnlineManager.f37209Q != null && lessonOnlineManager.f37287t0 != null) {
            int i11 = (int) (lessonOnlineManager.f37290u0 / 1000);
            if (i11 <= 0) {
                m42613Wb(this.f37600Q1, 8);
                return;
            } else {
                this.f37604S1.setText(String.format("%s秒后返回课堂", Integer.valueOf(i11)));
                m42613Wb(this.f37600Q1, 0);
                return;
            }
        }
        m42613Wb(this.f37600Q1, 8);
    }

    /* renamed from: Pa */
    public final void m42585Pa() {
        LessonOnlineManager.m41732W3(this).f37297w1 = false;
        m42635bc();
    }

    /* renamed from: Qa */
    public final void m42588Qa() {
        String strM42184r3 = LessonOnlineManager.m41729V3().m42184r3();
        String strM42229w3 = LessonOnlineManager.m41729V3().m42229w3();
        C6335d.m22919d().m23008u().mo22909i(this.f37630c, "loadClazzFromServer ");
        C11575f.m44451b().m44452a(strM42229w3, strM42184r3).observe(this, new C11155w());
    }

    /* renamed from: R9 */
    public void m42592R9() {
        C6335d.m22919d().m23008u().mo22909i(this.f37630c, "courseDiscussMission...");
        C11559b.m44301l(this).m44306j(LessonOnlineManager.m41729V3().m42184r3()).observe(this, new C11150u());
    }

    /* renamed from: Ra */
    public ContactPersonInfo m42593Ra(String uid) {
        try {
            return C35189c.m139842N(this).m139873P(uid);
        } catch (Throwable th2) {
            th2.printStackTrace();
            return null;
        }
    }

    /* renamed from: Rc */
    public final void m42595Rc(float distHeight) {
        float measuredHeight;
        float f11;
        int i11;
        C6335d.m22919d().mo22909i("updateNoteEditorHeight", "----distHeight----" + distHeight);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f37587K1.getLayoutParams();
        if (marginLayoutParams != null) {
            int iM23592a = (int) C6514d.m23592a(this, 211.0f);
            if (m42706wa()) {
                measuredHeight = this.f37593N1.getMeasuredHeight();
                f11 = 154.0f;
            } else {
                measuredHeight = this.f37593N1.getMeasuredHeight();
                f11 = 414.0f;
            }
            int iM23592a2 = (int) (measuredHeight - C6514d.m23592a(this, f11));
            int i12 = marginLayoutParams.topMargin;
            int i13 = (int) (i12 + distHeight);
            if (i12 != i13) {
                C6335d.m22919d().mo22909i("updateNoteEditorHeight", "-top===" + i12 + "----newTop===" + i13 + "---minTop==" + iM23592a + "---maxTop==" + iM23592a2);
                if (i13 > iM23592a) {
                    if (i13 >= iM23592a2) {
                        iM23592a = iM23592a2;
                    } else {
                        iM23592a = i13;
                    }
                }
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f37567C0.getLayoutParams();
                if (marginLayoutParams2 != null) {
                    int i14 = marginLayoutParams2.height;
                    int iM23592a3 = (int) (iM23592a + C6514d.m23592a(this, 10.0f));
                    marginLayoutParams2.height = iM23592a3;
                    this.f37567C0.setLayoutParams(marginLayoutParams2);
                    i11 = (iM23592a3 - i14) / 2;
                } else {
                    i11 = 0;
                }
                marginLayoutParams.topMargin = iM23592a;
                this.f37587K1.setLayoutParams(marginLayoutParams);
                this.f37605T.m43419v(i11);
            }
        }
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: S4 */
    public void mo33189S4() throws Resources.NotFoundException {
        C6335d.m22919d().m23008u().mo22909i(this.f37630c, "changeSetAllowShowMembers...");
        m42566Kc(C11350s1.m43545A().m43573L(), true);
    }

    /* renamed from: S9 */
    public void m42596S9() {
        ActiveLink activeLink;
        C6335d.m22919d().m23008u().mo22909i(this.f37630c, "courseQuestion");
        MeetingBean meetingBeanM42159o4 = LessonOnlineManager.m41729V3().m42159o4();
        if (meetingBeanM42159o4 != null && (activeLink = meetingBeanM42159o4.activeLink) != null && activeLink.getSurvey() != null) {
            m42697tb(meetingBeanM42159o4.activeLink.getSurvey().getUrl());
        }
    }

    /* renamed from: Sb */
    public final void m42598Sb(TextView textView, int res) {
        m42602Tb(textView, getString(res));
    }

    /* renamed from: T9 */
    public void m42600T9() {
        ActiveLink activeLink;
        C6335d.m22919d().m23008u().mo22909i(this.f37630c, "courseSelPerson");
        MeetingBean meetingBeanM42159o4 = LessonOnlineManager.m41729V3().m42159o4();
        if (meetingBeanM42159o4 != null && (activeLink = meetingBeanM42159o4.activeLink) != null && activeLink.getSelectPerson() != null) {
            m42697tb(meetingBeanM42159o4.activeLink.getSelectPerson().getUrl());
        }
    }

    /* renamed from: Ta */
    public final void m42601Ta(String puid) {
        C24197p.m98584k(this).m98590o(puid, new C11162z0());
    }

    /* renamed from: Tc */
    public final void m42603Tc() {
        if (m42572Ma()) {
            m42613Wb(this.f37683t1, 0);
        }
        boolean zM43558b0 = C11350s1.m43558b0(AccountManager.m97946E().m97969F().getPuid());
        if (this.f37615X.m41831B4() == 2) {
            if (zM43558b0) {
                m42598Sb(this.f37677r1, C8207R.string.text_record_pause);
                this.f37686u1.clearAnimation();
                this.f37686u1.setImageDrawable(getDrawable(C8207R.drawable.record_pause_hot));
                ViewOnClickListenerC18530k1 viewOnClickListenerC18530k1 = this.f37598P1;
                if (viewOnClickListenerC18530k1 != null) {
                    viewOnClickListenerC18530k1.m72783b(true);
                    return;
                }
                return;
            }
            m42613Wb(this.f37677r1, 8);
            m42613Wb(this.f37680s1, 8);
            m42613Wb(this.f37683t1, 8);
            return;
        }
        if (this.f37615X.m41831B4() == 3 || this.f37615X.m41831B4() == 1) {
            m42602Tb(this.f37677r1, getString(C8207R.string.course_online_recording));
            this.f37686u1.setAnimation("online_course_recording_animation.json");
            this.f37686u1.m9206C();
            ViewOnClickListenerC18530k1 viewOnClickListenerC18530k12 = this.f37598P1;
            if (viewOnClickListenerC18530k12 != null) {
                viewOnClickListenerC18530k12.m72783b(false);
            }
        }
    }

    /* renamed from: U9 */
    public void m42604U9() {
        ActiveLink activeLink;
        C6335d.m22919d().m23008u().mo22909i(this.f37630c, "courseSignIn");
        MeetingBean meetingBeanM42159o4 = LessonOnlineManager.m41729V3().m42159o4();
        if (meetingBeanM42159o4 != null && (activeLink = meetingBeanM42159o4.activeLink) != null && activeLink.getSignIn() != null) {
            m42697tb(meetingBeanM42159o4.activeLink.getSignIn().getUrl());
        }
    }

    /* renamed from: Ua */
    public final void m42605Ua(int exitClassChat) {
        C6335d.m22919d().m23008u().mo22909i(this.f37630c, "meetingHangup..." + exitClassChat);
        if (this.f37636d2 == null) {
            this.f37636d2 = new C11099d(exitClassChat);
        }
        m42719zb(this.f37636d2);
    }

    /* renamed from: W9 */
    public void m42611W9() {
        ActiveLink activeLink;
        C6335d.m22919d().m23008u().mo22909i(this.f37630c, "courseVote");
        MeetingBean meetingBeanM42159o4 = LessonOnlineManager.m41729V3().m42159o4();
        if (meetingBeanM42159o4 != null && (activeLink = meetingBeanM42159o4.activeLink) != null && activeLink.getVote() != null) {
            m42697tb(meetingBeanM42159o4.activeLink.getVote().getUrl());
        }
    }

    /* renamed from: Wb */
    public final void m42613Wb(View view, int visibility) {
        if (view.getVisibility() != visibility) {
            view.setVisibility(visibility);
        }
    }

    /* renamed from: Wc */
    public final void m42614Wc() {
        if (C11350s1.m43545A().m43569G() != null && C11350s1.m43559c0(C11350s1.m43545A().m43569G().mUid)) {
            this.f37673q.setActivated(true);
            this.f37673q.setTextColor(getResources().getColor(C8207R.color.white));
            m42602Tb(this.f37673q, getString(C8207R.string.course_online_screen_share_now));
            m42677nb();
            this.f37673q.setCompoundDrawablesWithIntrinsicBounds(0, C8207R.drawable.ic_conference_screen_share, 0, 0);
            return;
        }
        this.f37673q.setActivated(false);
        if (this.f37615X.f37263l0) {
            Log.e("fxa", "isApplyResult true direct show tv_screen_share");
            m42602Tb(this.f37673q, getString(C8207R.string.course_online_screen_share));
            this.f37673q.setTextColor(getResources().getColor(C8207R.color.white));
            this.f37673q.setCompoundDrawablesWithIntrinsicBounds(0, C8207R.drawable.ic_conference_screen_unshare, 0, 0);
            return;
        }
        if (C11330m.f38447s == 0 && C11350s1.m43554W(AccountManager.m97946E().m97969F().getPuid())) {
            if (C11330m.f38450v == 1) {
                LessonOnlineManager lessonOnlineManager = this.f37615X;
                if (lessonOnlineManager != null && lessonOnlineManager.f37251h0 && !lessonOnlineManager.f37260k0) {
                    m42602Tb(this.f37673q, getString(C8207R.string.course_online_cancel_apply_open_video));
                } else {
                    m42602Tb(this.f37673q, getString(C8207R.string.course_online_screen_share));
                }
                this.f37673q.setTextColor(getResources().getColor(C8207R.color.white));
                this.f37673q.setCompoundDrawablesWithIntrinsicBounds(0, C8207R.drawable.ic_conference_screen_unshare, 0, 0);
                return;
            }
            m42602Tb(this.f37673q, getString(C8207R.string.course_online_screen_share));
            this.f37673q.setTextColor(1291845631);
            this.f37673q.setCompoundDrawablesWithIntrinsicBounds(0, C8207R.drawable.ic_conference_screen_share_cant_open, 0, 0);
            return;
        }
        m42602Tb(this.f37673q, getString(C8207R.string.course_online_screen_share));
        this.f37673q.setTextColor(getResources().getColor(C8207R.color.white));
        this.f37673q.setCompoundDrawablesWithIntrinsicBounds(0, C8207R.drawable.ic_conference_screen_unshare, 0, 0);
    }

    @Override // p045b9.InterfaceC2930m
    /* renamed from: Z1 */
    public /* synthetic */ void mo4116Z1(View view) {
        C2929l.m4113b(this, view);
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: Z4 */
    public void mo33195Z4() {
        C6335d.m22919d().m23008u().mo22909i(this.f37630c, "onEnterGroup...");
        m42613Wb(this.f37671p1, 8);
        m42574Mc();
    }

    /* renamed from: Za */
    public final void m42625Za() {
        LessonOnlineManager.m41732W3(this).m42106i4().observe(this, new C11117j());
    }

    /* renamed from: Zc */
    public final void m42627Zc() {
        if (!C11350s1.m43558b0(AccountManager.m97946E().m97969F().getPuid()) && !LessonOnlineManager.m41729V3().m42195s5()) {
            this.f37655k.setOnClickListener(null);
            this.f37655k.setActivated(false);
            m42598Sb(this.f37655k, C8207R.string.course_online_chaoxing_class);
            this.f37655k.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            this.f37655k.setCompoundDrawablePadding(0);
            return;
        }
        this.f37655k.setOnClickListener(this.f37687u2);
        this.f37655k.setActivated(true);
        m42598Sb(this.f37655k, C8207R.string.course_online_chaoxing_class);
        this.f37655k.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.icon_meeting_qrcode, 0, 0, 0);
        this.f37655k.setCompoundDrawablePadding((int) C6514d.m23592a(this, 5.0f));
    }

    @Override // com.chaoxing.mobile.conferencesw.view.LessonGroupView.InterfaceC11361a
    /* renamed from: a0 */
    public void mo42628a0(LessonGroup lessonGroup) {
        HelpMessage next;
        List<HelpMessage> listM41959R3 = LessonOnlineManager.m41732W3(this).m41959R3();
        if (listM41959R3 != null && !listM41959R3.isEmpty()) {
            Iterator<HelpMessage> it = listM41959R3.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (TextUtils.equals(next.getGroupId(), lessonGroup.getGroupId() + "")) {
                        listM41959R3.remove(next);
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            LessonOnlineManager.m41732W3(this).m42039a8(1, next);
        }
        m42619Y9(lessonGroup);
    }

    /* renamed from: ab */
    public final void m42630ab() {
        LessonOnlineManager.m41732W3(this).m42115j4().observe(this, new C11123l());
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context base) {
        if (C33960f.m137137m(C37446k.m153820g(base).toString())) {
            base = C37446k.m153814a(base);
        }
        super.attachBaseContext(base);
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: b7 */
    public void mo33196b7() {
        if (C26119y.m106919e0(this)) {
            return;
        }
        m42613Wb(this.f37641f1, 0);
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: b8 */
    public void mo33197b8() {
        C6335d.m22919d().m23008u().mo22909i(this.f37630c, "onJoinSuccess ");
    }

    /* renamed from: bc */
    public final void m42635bc() {
        C6335d.m22919d().m23008u().mo22909i(this.f37630c, "showCallApplyPopup..");
        m42663ja().m43848e(this.f37697y);
    }

    /* renamed from: ca */
    public final void m42637ca() {
        C6335d.m22919d().m23008u().mo22909i(this.f37630c, "endMeeting...");
        if (this.f37639e2 == null) {
            this.f37639e2 = new C11106f0();
        }
        m42719zb(this.f37639e2);
    }

    /* renamed from: cb */
    public final void m42638cb() {
        C11350s1.m43545A().m43577P().observe(this, new C11126m());
    }

    /* renamed from: cc */
    public final void m42639cc(UserStatusData userStatusData) {
        if (userStatusData.getRole() == MeetRole.SPECTATOR) {
            m42613Wb(this.f37697y, 8);
        } else {
            userStatusData.getRole();
            MeetRole meetRole = MeetRole.STUDENT;
        }
    }

    /* renamed from: da */
    public final void m42641da() {
        LessonOnlineManager.m41732W3(this).m42044b4().observe(this, new C11149t1());
    }

    /* renamed from: db */
    public final void m42642db() {
        if (!LessonOnlineManager.m41729V3().m42125k5() && !LessonOnlineManager.m41729V3().m42116j5()) {
            if (this.f37607U.isActivated()) {
                m42584P9();
                return;
            } else {
                m42711xb(true);
                return;
            }
        }
        m42649fb();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: eb */
    public final void m42645eb() {
        if (LessonOnlineManager.m41729V3().m41872G4() == LessonOnlineManager.f37142Z1) {
            if (this.f37696x2 == null) {
                ViewOnClickListenerC18500d viewOnClickListenerC18500d = new ViewOnClickListenerC18500d(this);
                this.f37696x2 = viewOnClickListenerC18500d;
                viewOnClickListenerC18500d.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.chaoxing.mobile.conferencesw.r0
                    @Override // android.widget.PopupWindow.OnDismissListener
                    public final void onDismiss() {
                        this.f38488a.f37660l2.sendEmptyMessageDelayed(1009, 3000L);
                    }
                });
            }
            if (!this.f37696x2.isShowing()) {
                this.f37696x2.showAsDropDown(this.f37607U);
            }
        }
    }

    /* renamed from: ec */
    public final void m42646ec() {
        C6335d.m22919d().m23008u().mo22909i(this.f37630c, "showEndConfirm...");
        DialogC8106g dialogC8106g = new DialogC8106g(this);
        dialogC8106g.m31017B(getString(C8207R.string.course_online_end_confirm));
        dialogC8106g.setCancelable(false);
        dialogC8106g.m31021F(C8207R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.conferencesw.m0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                dialogInterface.dismiss();
            }
        });
        dialogC8106g.m31026K(C8207R.string.ys_end, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.conferencesw.n0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                LesssonOnlineActivitySw.m42470n5(this.f38455a, dialogInterface, i11);
            }
        }).show();
    }

    @Override // com.chaoxing.mobile.conferencesw.layout.MeetingPageAdapter.InterfaceC11323e
    /* renamed from: f3 */
    public void mo42647f3() {
        m42539Eb();
    }

    /* renamed from: fb */
    public final void m42649fb() {
        if (LessonOnlineManager.m41729V3().m42125k5()) {
            m42652gb();
        } else {
            m42645eb();
        }
    }

    /* renamed from: gb */
    public final void m42652gb() {
        LessonOnlineManager.m41729V3().m42261z8(AudioSpeakModel.HEADSET);
    }

    @Override // com.chaoxing.mobile.conferencesw.layout.MeetingPageAdapter.InterfaceC11323e
    /* renamed from: h4 */
    public void mo42656h4(List<PageViewData> pageDatas) {
        C6335d.m22919d().mo22905d(this.f37630c, "------onAdapterDataChanged---------");
        if (!this.f37595O1) {
            m42559Ic();
            if (!C11350s1.m43545A().m43589f0() && m42692sa() <= 1) {
                if (this.f37635d1) {
                    m42524B9(false);
                }
            } else if (!this.f37635d1) {
                this.f37660l2.sendEmptyMessageDelayed(1009, 3000L);
            }
        }
    }

    /* renamed from: hb */
    public final void m42658hb() {
        C6335d.m22919d().m23008u().mo22909i(this.f37630c, "onClickChat...");
        UserStatusData userStatusDataM43568B = C11350s1.m43545A().m43568B();
        if (userStatusDataM43568B != null && userStatusDataM43568B.getRole() == MeetRole.SPECTATOR) {
            C6335d.m22919d().m23008u().mo22909i(this.f37630c, "onClickChat spectator");
            C6518a.m23606k(this, getString(C8207R.string.course_online_other_class_tip)).m23623s();
        } else if (C8717g0.m33312u0(this).m33360c1()) {
            m42542F9();
        } else {
            C8717g0.m33312u0(this).m33364r1(new C11159y());
        }
    }

    /* renamed from: jb */
    public final void m42664jb() {
        ActiveLink activeLink;
        MeetingBean meetingBeanM42159o4 = LessonOnlineManager.m41729V3().m42159o4();
        if (meetingBeanM42159o4 != null && (activeLink = meetingBeanM42159o4.activeLink) != null && activeLink.getCurMeetActivity() != null) {
            ActiveLinkItem curMeetActivity = meetingBeanM42159o4.activeLink.getCurMeetActivity();
            C6335d.m22919d().m23008u().mo22909i(this.f37630c, " onClickLessonActivity == " + curMeetActivity);
            m42715yb(curMeetActivity.getUrl(), curMeetActivity.getName());
        }
    }

    /* renamed from: ka */
    public final ChatCourseInfo m42666ka(String chatGroupId) {
        ChatCourseInfo chatCourseInfoM32999h = C8698c2.m32992l(this).m32999h(chatGroupId);
        C0139f c0139fM33295m0 = C8717g0.m33295m0(chatGroupId);
        if (chatCourseInfoM32999h == null) {
            chatCourseInfoM32999h = C8768q1.m33733O0(this).m33913y0(c0139fM33295m0);
        }
        if (chatCourseInfoM32999h == null) {
            ChatCourseInfo chatCourseInfo = new ChatCourseInfo();
            chatCourseInfo.setChatid(chatGroupId);
            chatCourseInfo.setClassid(this.f37615X.m42184r3());
            chatCourseInfo.setClazzName(this.f37615X.m42193s3());
            chatCourseInfo.setCourseid(this.f37615X.m42229w3());
            return chatCourseInfo;
        }
        return chatCourseInfoM32999h;
    }

    /* renamed from: lb */
    public final void m42670lb(boolean isOpen) {
        C6335d.m22919d().mo22905d(this.f37630c, "onLiveStateChangeView " + isOpen);
        runOnUiThread(new RunnableC11116i1(isOpen));
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: n7 */
    public void mo33202n7() {
        if (C11350s1.m43545A().m43569G() != null && C11350s1.m43559c0(C11350s1.m43545A().m43569G().mUid)) {
            this.f37673q.setActivated(true);
            this.f37673q.setTextColor(getResources().getColor(C8207R.color.white));
            m42602Tb(this.f37673q, getString(C8207R.string.course_online_screen_share_now));
            m42677nb();
            this.f37673q.setCompoundDrawablesWithIntrinsicBounds(0, C8207R.drawable.ic_conference_screen_share, 0, 0);
            return;
        }
        this.f37673q.setActivated(false);
        if (C11330m.f38447s == 0 && C11350s1.m43554W(AccountManager.m97946E().m97969F().getPuid())) {
            if (C11330m.f38450v == 1) {
                LessonOnlineManager lessonOnlineManager = this.f37615X;
                if (lessonOnlineManager != null && lessonOnlineManager.f37251h0 && !lessonOnlineManager.f37260k0) {
                    m42602Tb(this.f37673q, getString(C8207R.string.course_online_cancel_apply_open_video));
                } else {
                    m42602Tb(this.f37673q, getString(C8207R.string.course_online_screen_share));
                }
                this.f37673q.setTextColor(getResources().getColor(C8207R.color.white));
                this.f37673q.setCompoundDrawablesWithIntrinsicBounds(0, C8207R.drawable.ic_conference_screen_unshare, 0, 0);
                return;
            }
            m42602Tb(this.f37673q, getString(C8207R.string.course_online_screen_share));
            this.f37673q.setTextColor(1291845631);
            this.f37673q.setCompoundDrawablesWithIntrinsicBounds(0, C8207R.drawable.ic_conference_screen_share_cant_open, 0, 0);
            return;
        }
        m42602Tb(this.f37673q, getString(C8207R.string.course_online_screen_share));
        this.f37673q.setTextColor(getResources().getColor(C8207R.color.white));
        this.f37673q.setCompoundDrawablesWithIntrinsicBounds(0, C8207R.drawable.ic_conference_screen_unshare, 0, 0);
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    public void onAudioVolumeIndication(IRtcEngineEventHandler.AudioVolumeInfo[] audioVolumeInfos, int i11) {
        m42577Nb(audioVolumeInfos, i11);
        m42573Mb(audioVolumeInfos, i11);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        CreateNote4VideoFragment createNote4VideoFragment;
        if (m42580Oa()) {
            C6335d.m22919d().m23008u().mo22909i(this.f37630c, "onBackPressed closeChat");
            m42571M9();
            return;
        }
        if (this.f37595O1 && (createNote4VideoFragment = this.f37591M1) != null) {
            createNote4VideoFragment.m68481fd();
            return;
        }
        if (m42368Ka()) {
            setRequestedOrientation(1);
        } else if (C11350s1.m43554W(AccountManager.m97946E().m97969F().getPuid()) && C11330m.f38430b == 0) {
            m42523Ac();
        } else {
            m42659hc(true);
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) throws Resources.NotFoundException {
        super.onConfigurationChanged(newConfig);
        C6335d.m22919d().m23008u().mo22909i(this.f37630c, "onConfigurationChanged =  " + newConfig.orientation);
        this.f37657k2 = 0;
        m42607Uc();
        C37446k.m153824k(this);
        if (m42368Ka()) {
            LessonOnlineManager.m41732W3(this).m41932N8(2);
            this.f37613W0.setImageResource(C8207R.drawable.icon_meet_oritation_change_land);
        } else {
            this.f37613W0.setImageResource(C8207R.drawable.icon_meet_oritation_change);
            LessonOnlineManager.m41732W3(this).m41932N8(1);
        }
        m42563Jc(C11350s1.m43545A().m43573L());
        m42562Jb();
        if (this.f37595O1) {
            m42528C9(true, false);
        } else {
            m42524B9(false);
        }
        m42571M9();
        View viewFindViewById = findViewById(C8207R.id.chat_container);
        if (viewFindViewById != null && viewFindViewById.getLayoutParams() != null) {
            if (m42368Ka()) {
                int iMax = Math.max(C6515e.m23596a(this).getWidth(), C6515e.m23596a(this).getHeight());
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewFindViewById.getLayoutParams();
                marginLayoutParams.leftMargin = iMax / 2;
                viewFindViewById.setLayoutParams(marginLayoutParams);
                viewFindViewById.setBackground(getResources().getDrawable(C8207R.drawable.radius_ffffff_bl_tl_10dp));
                getWindow().setSoftInputMode(32);
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) viewFindViewById.getLayoutParams();
            marginLayoutParams2.leftMargin = 0;
            viewFindViewById.setLayoutParams(marginLayoutParams2);
            viewFindViewById.setBackground(getResources().getDrawable(C8207R.drawable.radius_ffffff_tl_tr_10dp));
            getWindow().setSoftInputMode(16);
        }
    }

    @Override // com.chaoxing.mobile.app.BaseActivity2, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) throws Resources.NotFoundException {
        boolean z11;
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        C8121c.m31110c(this).m31129n(false);
        setContentView(C8207R.layout.activity_lesson_online_sw);
        setSystemUI();
        addMessageReceiver(this.f37672p2);
        getWindow().addFlags(4194432);
        this.f37688v = getIntent().getStringExtra("channel");
        this.f37618Y = getIntent().getStringExtra("classid");
        this.f37691w = getIntent().getStringExtra("uuid");
        boolean booleanExtra = getIntent().getBooleanExtra("fromPop", false);
        this.f37610V0 = booleanExtra;
        if (!booleanExtra && !LessonOnlineManager.m41792q5()) {
            z11 = false;
        } else {
            z11 = true;
        }
        this.f37610V0 = z11;
        this.f37622Z0 = getIntent().getIntExtra("audioStatus", 0);
        this.f37625a1 = getIntent().getIntExtra("videoStatus", 0);
        this.f37628b1 = getIntent().getIntExtra("setAudioAndVideo", 0);
        this.f37632c1 = getIntent().getIntExtra(C8560b.f28101f0, 0);
        this.f37662m1 = getIntent().getStringExtra("jobUrl");
        this.f37665n1 = getIntent().getStringExtra(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND);
        this.f37668o1 = getIntent().getStringExtra("from");
        this.f37581H1 = getIntent().getBooleanExtra("isWaitingAllowed", false);
        this.f37583I1 = getIntent().getBooleanExtra("isTeacherJoined", false);
        m42553Ha();
        init();
        m42548Ga();
        EventBus.getDefault().register(this);
        C11356u1 c11356u1 = new C11356u1(this.f37660l2, this);
        this.f37663m2 = c11356u1;
        c11356u1.m43631c();
        HandlerThread handlerThread = new HandlerThread("SensorThread");
        this.f37669o2 = handlerThread;
        handlerThread.start();
        this.f37666n2 = new Handler(this.f37669o2.getLooper());
        LessonOnlineManager.m41729V3().f37216T0 = new C11098c1();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        LessonOnlineManager.m41729V3().f37216T0 = null;
        m42526Bb();
        C2981f.m4422e().m4429h(toString());
        MeetingPageAdapter meetingPageAdapter = this.f37605T;
        if (meetingPageAdapter != null) {
            meetingPageAdapter.m43413p();
        }
        ViewOnClickListenerC18574x viewOnClickListenerC18574x = this.f37619Y0;
        if (viewOnClickListenerC18574x != null) {
            viewOnClickListenerC18574x.dismiss();
        }
        this.f37639e2 = null;
        this.f37636d2 = null;
        C18595m.m73170e().m73175i(null);
        this.f37615X.m42104i2();
        this.f37615X.m42242x7(this);
        this.f37615X.f37250h = null;
        EventBus.getDefault().unregister(this);
        C11356u1 c11356u1 = this.f37663m2;
        if (c11356u1 != null) {
            c11356u1.m43632d();
        }
        try {
            HandlerThread handlerThread = this.f37669o2;
            if (handlerThread != null) {
                handlerThread.quitSafely();
            }
            Handler handler = this.f37666n2;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
        } catch (Exception e11) {
            C6335d.m22919d().mo22955z(this.f37630c, e11);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.chaoxing.mobile.app.BaseActivity2
    public void onKeyboardHiden() {
        super.onKeyboardHiden();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMeetingLeaveGroup(C41388g event) {
        MeetRole role;
        m42632ad();
        UserStatusData userStatusDataM43568B = C11350s1.m43545A().m43568B();
        if (userStatusDataM43568B == null) {
            role = MeetRole.STUDENT;
        } else {
            role = userStatusDataM43568B.getRole();
        }
        m42678nc(role);
        LessonOnlineManager.m41732W3(this).m42206t7(true);
        m42582Oc();
        m42555Hc();
        m42570Lc();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMeetingMsgUnread(C32586y event) {
        m42555Hc();
        m42627Zc();
        this.f37660l2.postDelayed(new RunnableC11102e(event), 100L);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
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
        if (this.f37585J1) {
            this.f37615X.m42197s7();
            this.f37585J1 = false;
            this.f37605T.notifyDataSetChanged();
        }
        C2981f.m4422e().m4429h(toString());
        m42560J9();
        m42632ad();
        super.onResume();
        m42531Cc();
        m42670lb(this.f37615X.f37294v1);
        m42549Gb();
        LessonOnlineManager.m41729V3().m42206t7(true);
        m42610Vc();
        this.f37657k2 = 0;
        m42607Uc();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onSetLeaveButton(C41387f event) {
        m42558Ib();
    }

    @Override // com.chaoxing.mobile.app.BaseActivity2, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        this.f37615X.m42197s7();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    @Override // com.chaoxing.library.app.BaseActivity, com.chaoxing.library.app.swipeback.InterfaceC8124f
    public void onSwipeToCloseBefore() {
        onBackPressed();
    }

    @Override // com.chaoxing.libhtmleditor.manager.C7685b.e
    /* renamed from: p2 */
    public void mo29144p2(Bundle bundle) throws Resources.NotFoundException {
        m42522Ab();
        if (m42580Oa()) {
            m42571M9();
        }
        if (C11350s1.m43545A().m43619y() != null) {
            C11350s1.m43545A().m43609s0(null);
            C11350s1.m43545A().m43613u0(false);
            this.f37605T.notifyDataSetChanged();
        }
        this.f37595O1 = true;
        this.f37601R.setCurrentItem(0);
        m42528C9(true, false);
        this.f37660l2.postDelayed(new RunnableC11119j1(bundle), 100L);
    }

    /* renamed from: pb */
    public void m42683pb() {
        C6335d.m22919d().m23008u().mo22909i(this.f37630c, "onScreenSharingClicked...");
        if (this.f37671p1.getVisibility() == 0 && this.f37671p1.getMode() == 0) {
            return;
        }
        if (!this.f37673q.isActivated()) {
            this.f37615X.m41997V9(this);
        } else {
            LessonOnlineManager.m41729V3().m42052c3(this, new DialogInterfaceOnClickListenerC11115i0());
        }
    }

    /* renamed from: pc */
    public final void m42684pc() {
        if (m42672ma().f37294v1) {
            final C11415c c11415c = new C11415c(this);
            c11415c.m43838b(m42672ma().m42239x4(), new View.OnClickListener() { // from class: com.chaoxing.mobile.conferencesw.y0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LesssonOnlineActivitySw.m42482q5(this.f38947a, c11415c, view);
                }
            });
            c11415c.m43839c(new View.OnClickListener() { // from class: com.chaoxing.mobile.conferencesw.z0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LesssonOnlineActivitySw.m42455j5(this.f38950a, c11415c, view);
                }
            });
            c11415c.m43840d(m42672ma().f37177C1, new View.OnClickListener() { // from class: com.chaoxing.mobile.conferencesw.a1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LesssonOnlineActivitySw.m42463l5(this.f38036a, c11415c, view);
                }
            });
            c11415c.m43841e(new View.OnClickListener() { // from class: com.chaoxing.mobile.conferencesw.b1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LesssonOnlineActivitySw.m42450i5(this.f38042a, c11415c, view);
                }
            });
            c11415c.m43843g(this.f37655k);
            return;
        }
        m42687qc();
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: q7 */
    public void mo33204q7(String id2) {
        C6335d.m22919d().m23008u().mo22909i(this.f37630c, "onLiveApplyCall..");
        runOnUiThread(new RunnableC11107f1());
    }

    /* renamed from: qb */
    public final void m42686qb() {
        if (!TextUtils.isEmpty(LessonOnlineManager.m41732W3(this).m41976T4())) {
            m42715yb(String.format("https://k.chaoxing.com/app/meetSet/index?uuid=%s&activityId=%s&groupId=%s", this.f37615X.m41976T4(), Long.valueOf(this.f37615X.m42096h3()), Long.valueOf(this.f37615X.m41879H3())), null);
        }
    }

    /* renamed from: qc */
    public final void m42687qc() {
        AttWebPage attWebPageM42114j3 = m42672ma().m42114j3();
        if (attWebPageM42114j3 != null) {
            DialogC11329f dialogC11329f = new DialogC11329f(this);
            dialogC11329f.m43445j(m42672ma().m42239x4(), m42672ma().m42248y4());
            dialogC11329f.m43449n(attWebPageM42114j3);
            if (!dialogC11329f.isShowing()) {
                dialogC11329f.show();
            }
        }
    }

    /* renamed from: ra */
    public final void m42689ra() {
        ViewGroup viewGroup;
        CreateNote4VideoFragment createNote4VideoFragment;
        if (C11350s1.m43545A().m43569G() != null && (viewGroup = C11350s1.m43545A().m43569G().mView) != null && viewGroup.getChildCount() > 0) {
            View childAt = viewGroup.getChildAt(0);
            if (childAt != null && (childAt instanceof TextureView)) {
                Bitmap bitmap = ((TextureView) childAt).getBitmap();
                if (bitmap != null && (createNote4VideoFragment = this.f37591M1) != null) {
                    createNote4VideoFragment.m68482gd(bitmap);
                    return;
                }
                return;
            }
            if (childAt != null && (childAt instanceof SurfaceViewRenderer)) {
                ((SurfaceViewRenderer) childAt).addFrameListener(new C11141r(), 1.0f);
            }
        }
    }

    /* renamed from: rb */
    public void m42690rb() {
        UserStatusData userStatusDataM43570I;
        if (C11350s1.m43545A().m43573L().size() != 0 && (userStatusDataM43570I = C11350s1.m43545A().m43570I(C11350s1.m43545A().f38513i)) != null) {
            if (userStatusDataM43570I.containStatus(1)) {
                this.f37615X.m42020Y6(this);
            } else {
                this.f37615X.m42108i6(!userStatusDataM43570I.containStatus(1));
            }
        }
    }

    /* renamed from: rc */
    public final void m42691rc() {
        Attachment attachmentM42123k3 = m42672ma().m42123k3();
        if (attachmentM42123k3 != null) {
            DialogC11328e dialogC11328e = new DialogC11328e(this);
            dialogC11328e.m43429h(m42672ma().f37177C1, m42672ma().f37171A1);
            dialogC11328e.m43433l(attachmentM42123k3);
            dialogC11328e.m43434m(m42672ma().f37306z1);
            if (!dialogC11328e.isShowing()) {
                dialogC11328e.show();
            }
        }
    }

    /* renamed from: tb */
    public void m42697tb(String url) {
        C6335d.m22919d().m23008u().mo22909i(this.f37630c, "openChatUrl url = " + url);
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(url);
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: ub */
    public final void m42700ub(String url, String title) {
        if (!C26117w.m106865q(url) && !C26117w.m106871w(url)) {
            url = "http://" + url;
        }
        Intent intent = new Intent(this, (Class<?>) MeetingFeedBackWebViewActivity.class);
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setTitle(title);
        webViewerParams.setUrl(url);
        webViewerParams.setUseClientTool(1);
        intent.putExtra("webViewerParams", webViewerParams);
        intent.addFlags(131072);
        startActivityForResult(intent, 1013);
    }

    @Override // com.chaoxing.mobile.conferencesw.view.LessonGroupView.InterfaceC11361a
    /* renamed from: v1 */
    public void mo42702v1() {
        m42696ta();
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: v2 */
    public void mo33209v2() {
        C6335d.m22919d().m23008u().mo22909i(this.f37630c, "onStopScreenShareSuccess...");
        m42594Rb(false);
        m42681ob();
    }

    /* renamed from: vb */
    public final void m42704vb() {
        C6335d.m22919d().m23008u().mo22909i(this.f37630c, "openLive...");
        if (this.f37615X == null) {
            return;
        }
        C22799v0.m91521c(this, "", "https://k.chaoxing.com/app/live/addPage?uuid=" + this.f37615X.m41976T4(), 0);
    }

    /* renamed from: wa */
    public final boolean m42706wa() {
        int height = getWindow().getDecorView().getHeight();
        C6335d.m22919d().mo22909i("updateNoteEditorHeight", "hasKeyboard----height----" + height);
        return this.f37645g2;
    }

    /* renamed from: wc */
    public final void m42708wc() {
        if (!m42572Ma()) {
            return;
        }
        if (this.f37598P1 == null) {
            this.f37598P1 = new ViewOnClickListenerC18530k1(this);
            if (this.f37615X.m41831B4() == 2) {
                this.f37598P1.m72783b(true);
            } else if (this.f37615X.m41831B4() == 3 || this.f37615X.m41831B4() == 1) {
                this.f37598P1.m72783b(false);
            }
        }
        this.f37598P1.m72784c(new C11138q());
        this.f37598P1.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.chaoxing.mobile.conferencesw.p0
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                LesssonOnlineActivitySw lesssonOnlineActivitySw = this.f38479a;
                lesssonOnlineActivitySw.f37683t1.setImageDrawable(lesssonOnlineActivitySw.getDrawable(C8207R.drawable.record_arrow_down));
            }
        });
        this.f37683t1.setImageDrawable(getDrawable(C8207R.drawable.record_arrow_up));
        this.f37598P1.showAsDropDown(this.f37677r1, (int) ((this.f37677r1.getMeasuredWidth() / 2) - (C6514d.m23592a(this, 74.0f) / 2.0f)), (int) C6514d.m23592a(this, 8.0f));
    }

    /* renamed from: x9 */
    public final void m42709x9() {
        UserStatusData userStatusDataM43568B = C11350s1.m43545A().m43568B();
        if (userStatusDataM43568B != null && userStatusDataM43568B.getRole() == MeetRole.SPECTATOR) {
            if (this.f37569C2) {
                m42613Wb(this.f37608U1, 8);
                this.f37569C2 = false;
                return;
            }
            return;
        }
        if (this.f37569C2) {
            return;
        }
        m42660ia();
        m42613Wb(this.f37608U1, 0);
        this.f37569C2 = true;
    }

    /* renamed from: xc */
    public final void m42712xc() {
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        if (!C11350s1.m43558b0(AccountManager.m97946E().m97969F().getPuid())) {
            m42613Wb(this.f37574E1, 8);
            m42613Wb(this.f37568C1, 8);
            LessonOnlineManager.f37163u2 = true;
            return;
        }
        if (C11330m.m43457g() == 0 && C11330m.m43460j() == 1 && this.f37615X.m41919M3() != null && !this.f37615X.m41919M3().isEmpty()) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (C11330m.f38446r == 1 && C11350s1.m43545A().m43576O() != null && !C11350s1.m43545A().m43576O().isEmpty()) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (C11330m.m43458h() == 0 && C11330m.m43459i() == 1 && this.f37615X.m41935O3() != null && !this.f37615X.m41935O3().isEmpty()) {
            z13 = true;
        } else {
            z13 = false;
        }
        if (C11330m.f38447s == 0 && this.f37615X.m41927N3() != null && !this.f37615X.m41927N3().isEmpty()) {
            z14 = true;
        } else {
            z14 = false;
        }
        if (!z11 && !z12 && !z13 && !z14) {
            LessonOnlineManager.f37163u2 = true;
            m42613Wb(this.f37574E1, 8);
            m42613Wb(this.f37568C1, 8);
            m42613Wb(this.f37571D1, 8);
            return;
        }
        if (this.f37579G1) {
            m42613Wb(this.f37574E1, 0);
            m42613Wb(this.f37568C1, 8);
        } else {
            m42613Wb(this.f37574E1, 8);
            m42613Wb(this.f37568C1, 0);
        }
        if (LessonOnlineManager.f37163u2) {
            m42613Wb(this.f37571D1, 8);
        } else {
            m42613Wb(this.f37571D1, 0);
        }
    }

    /* renamed from: yb */
    public final void m42715yb(String url, String title) {
        if (!C26117w.m106865q(url) && !C26117w.m106871w(url)) {
            url = "http://" + url;
        }
        Intent intent = new Intent(this, (Class<?>) MeetingWebViewActivity.class);
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setTitle(title);
        webViewerParams.setUrl(url);
        webViewerParams.setUseClientTool(1);
        intent.putExtra("webViewerParams", webViewerParams);
        intent.addFlags(131072);
        startActivityForResult(intent, 1011);
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: z3 */
    public void mo33211z3(String id2) {
        C6335d.m22919d().m23008u().mo22909i(this.f37630c, "onLiveJoinMeet..");
        m42620Ya();
    }

    /* renamed from: zb */
    public final void m42719zb(C18595m.g listener) {
        C18595m.m73170e().m73175i(listener);
        C18595m.m73170e().m73171d(this, 4, LessonOnlineManager.m41729V3().m41976T4(), false, true);
    }

    /* renamed from: zc */
    public final void m42720zc() {
        WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView()).show(WindowInsetsCompat.Type.statusBars());
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: N4 */
    public void mo33186N4() {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: r5 */
    public void mo33206r5() {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
    }
}
