package com.chaoxing.mobile.player.course;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.format.DateFormat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.ChapterDetailActivity;
import com.chaoxing.fanya.aphone.p212ui.video.VideoLineBean;
import com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment;
import com.chaoxing.library.app.InterfaceC8100a;
import com.chaoxing.library.app.InterfaceC8101b;
import com.chaoxing.mobile.C19747o;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.chat.C8560b;
import com.chaoxing.mobile.exam.collect.C12177a;
import com.chaoxing.mobile.exam.collect.FaceCollectManager;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.group.p230ui.GroupReportActivity;
import com.chaoxing.mobile.live.voicelive.DanmakuTagModel;
import com.chaoxing.mobile.player.C20334a;
import com.chaoxing.mobile.player.course.CourseVideoPlayer;
import com.chaoxing.mobile.player.course.LineAndClarityView;
import com.chaoxing.mobile.player.course.danmu.C20550a;
import com.chaoxing.mobile.player.course.danmu.DanmuData;
import com.chaoxing.mobile.player.course.danmu.DanmuHelper;
import com.chaoxing.mobile.player.course.model.CommiteProgressType;
import com.chaoxing.mobile.player.course.model.CourseDotRes;
import com.chaoxing.mobile.player.course.model.CoursePlayerData;
import com.chaoxing.mobile.player.course.model.CourseVideo;
import com.chaoxing.mobile.player.course.model.NextPlayerVideo;
import com.chaoxing.mobile.player.course.model.TestItem;
import com.chaoxing.mobile.player.course.p243db.CoursePlayRecordNew;
import com.chaoxing.mobile.player.course.view.AudioView;
import com.chaoxing.mobile.player.course.view.CXMoreView;
import com.chaoxing.mobile.player.course.view.VideoTestView;
import com.chaoxing.mobile.player.course.viewmodel.CourseViewModel;
import com.chaoxing.mobile.player.danmu.view.VideoReportView;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.jsprotocal.web.C23252g;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.screencast.ClassCastScreenManager;
import com.chaoxing.videoplayer.cache2.CacheConfig;
import com.chaoxing.videoplayer.danmu.C24974a;
import com.chaoxing.videoplayer.danmu.DanmuSetting;
import com.chaoxing.videoplayer.model.ClarityItem;
import com.chaoxing.videoplayer.model.LanguageData;
import com.chaoxing.videoplayer.model.LanguageItem;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.google.android.material.imageview.ShapeableImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.tencent.connect.share.QzonePublish;
import com.xiaomi.mipush.sdk.Constants;
import ie.C33960f;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import l30.C37317b;
import l70.AbstractC37394d;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;
import p011aa.C0117a;
import p048bl.C2992a;
import p1082xd.C41380a;
import p20.C38875b;
import p20.C38876c;
import p540e9.SharedPreferencesC32779b;
import p620ha.C33617e;
import p694jt.AbstractC35199a;
import p791nt.C38014g;
import p791nt.C38016i;
import p791nt.InterfaceC38008a;
import p791nt.InterfaceC38017j;
import p878q9.C39258a;
import p879qb.C39271f;
import p961t9.C40262a;
import p963tb.C40266a;
import p998ut.InterfaceC40564b;
import r40.InterfaceC39432g;
import st.InterfaceC40091a;
import tt.C40351b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CoursePlayerFragment extends BaseFragment {

    /* renamed from: V */
    public static final int f75306V = 35191;

    /* renamed from: W */
    public static final int f75307W = 0;

    /* renamed from: X */
    public static final int f75308X = 1;

    /* renamed from: Y */
    public static final int f75309Y = 2000;

    /* renamed from: C */
    public InterfaceC20450a1 f75312C;

    /* renamed from: D */
    public PlayerNoteMarkData f75313D;

    /* renamed from: E */
    public View f75314E;

    /* renamed from: F */
    public TextView f75315F;

    /* renamed from: G */
    public TextView f75316G;

    /* renamed from: H */
    public ShapeableImageView f75317H;

    /* renamed from: J */
    public CXMoreView f75319J;

    /* renamed from: M */
    public TestItem f75322M;

    /* renamed from: N */
    public CourseLanguageDataSource f75323N;

    /* renamed from: e */
    public CourseVideoPlayer f75331e;

    /* renamed from: f */
    public LineAndClarityView f75332f;

    /* renamed from: g */
    public AudioView f75333g;

    /* renamed from: h */
    public VideoTestView f75334h;

    /* renamed from: i */
    public CourseViewModel f75335i;

    /* renamed from: j */
    public BroadcastReceiver f75336j;

    /* renamed from: k */
    public BroadcastReceiver f75337k;

    /* renamed from: l */
    public CustomerDialog f75338l;

    /* renamed from: m */
    public String f75339m;

    /* renamed from: p */
    public String f75342p;

    /* renamed from: s */
    public String f75345s;

    /* renamed from: t */
    public int f75346t;

    /* renamed from: v */
    public CourseVideo f75348v;

    /* renamed from: x */
    public int f75350x;

    /* renamed from: y */
    public int f75351y;

    /* renamed from: z */
    public String f75352z;

    /* renamed from: n */
    public boolean f75340n = false;

    /* renamed from: o */
    public int f75341o = 0;

    /* renamed from: q */
    public int f75343q = 0;

    /* renamed from: r */
    public int f75344r = 0;

    /* renamed from: u */
    public int f75347u = 0;

    /* renamed from: w */
    public boolean f75349w = false;

    /* renamed from: A */
    public int f75310A = -1;

    /* renamed from: B */
    public Handler f75311B = new Handler(Looper.getMainLooper());

    /* renamed from: I */
    public boolean f75318I = false;

    /* renamed from: K */
    public long f75320K = 60000;

    /* renamed from: L */
    public InterfaceC38008a f75321L = new C20457d();

    /* renamed from: O */
    public int f75324O = -1;

    /* renamed from: P */
    public int f75325P = 3;

    /* renamed from: Q */
    public C39271f.f f75326Q = new C20462f0();

    /* renamed from: R */
    public InterfaceC20561j f75327R = new C20472k0();

    /* renamed from: S */
    public InterfaceC40564b f75328S = new C20474l0();

    /* renamed from: T */
    public boolean f75329T = false;

    /* renamed from: U */
    public InterfaceC8101b f75330U = new C20478n0();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$a */
    public class C20448a implements InterfaceC40091a {
        public C20448a() {
        }

        @Override // st.InterfaceC40091a
        /* renamed from: a */
        public void mo80646a(boolean isOpen) {
            if (DanmuHelper.m81337l(CoursePlayerFragment.this.getContext()) != null) {
                DanmuHelper.m81337l(CoursePlayerFragment.this.getContext()).m81351v(isOpen);
            }
        }

        @Override // st.InterfaceC40091a
        /* renamed from: b */
        public void mo80647b() {
            if (DanmuHelper.m81337l(CoursePlayerFragment.this.getContext()) != null) {
                DanmuHelper.m81337l(CoursePlayerFragment.this.getContext()).m81354y(CoursePlayerFragment.this.getContext(), CoursePlayerFragment.this.f75348v != null ? CoursePlayerFragment.this.f75348v.getCpi() : "");
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$a0 */
    public class DialogInterfaceOnClickListenerC20449a0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC20449a0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CoursePlayerFragment.this.getActivity().onBackPressed();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$a1 */
    public interface InterfaceC20450a1 {
        /* renamed from: a */
        void mo81116a();

        void onComplete();

        void onPause();

        void onProgress(long curTime, long duration);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$b */
    public class C20451b implements C20550a.c {
        public C20451b() {
        }

        @Override // com.chaoxing.mobile.player.course.danmu.C20550a.c
        /* renamed from: a */
        public void mo81117a() {
            CoursePlayerFragment.this.f75335i.m81503N((int) CoursePlayerFragment.this.f75331e.getCurrentPosition());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$b0 */
    public class DialogInterfaceOnClickListenerC20452b0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC20452b0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CoursePlayerFragment.this.f75332f.setSelectLinePosition(CoursePlayerFragment.this.f75332f.getSelectLinePosition() + 1);
            VideoLineBean currentClarity = CoursePlayerFragment.this.f75332f.getCurrentClarity();
            if (currentClarity != null) {
                CoursePlayerFragment.this.m80974Jb(currentClarity);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$b1 */
    public class C20453b1 extends C38016i {
        public C20453b1() {
        }

        public /* synthetic */ C20453b1(CoursePlayerFragment coursePlayerFragment, ViewOnClickListenerC20471k viewOnClickListenerC20471k) {
            this();
        }

        @Override // p791nt.C38016i, p791nt.InterfaceC38015h
        /* renamed from: b */
        public void mo80710b(int progress, int currentPosition, int duration) {
            CoursePlayerFragment.this.m80973Ja(currentPosition, duration);
            List<TestItem> listM81500K = CoursePlayerFragment.this.f75335i.m81500K(currentPosition, CoursePlayerFragment.this.f75350x, CoursePlayerFragment.this.f75322M);
            if (C33960f.m137141q(listM81500K)) {
                Iterator<TestItem> it = listM81500K.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    TestItem next = it.next();
                    if (next != null) {
                        if ((next.isFinished() && CoursePlayerFragment.this.m81071Bb(next)) || CoursePlayerFragment.this.m81113wb(next)) {
                            CoursePlayerFragment.this.f75335i.m81506Q(next);
                            CoursePlayerFragment.this.m81106ob();
                        } else {
                            CoursePlayerFragment.this.f75335i.m81512W(next);
                            if (CoursePlayerFragment.this.m81071Bb(next)) {
                                CoursePlayerFragment.this.m81107oc();
                                CoursePlayerFragment.this.f75318I = false;
                            }
                            if ("QUIZ".equals(next.getStyle())) {
                                if (C33960f.m137137m(next.getUrl())) {
                                    CoursePlayerFragment.this.m80967Gb(next);
                                } else {
                                    CoursePlayerFragment.this.m81056tb();
                                    CoursePlayerFragment.this.f75334h.setTestData(next);
                                    CoursePlayerFragment.this.f75331e.getUpperView().removeAllViews();
                                    CoursePlayerFragment.this.f75331e.setUpperView(CoursePlayerFragment.this.f75334h);
                                }
                            } else if (C33960f.m137137m(next.getUrl())) {
                                CoursePlayerFragment.this.m80967Gb(next);
                            }
                        }
                    }
                }
            }
            if (Math.abs(currentPosition - CoursePlayerFragment.this.f75341o) >= 2000) {
                CoursePlayerFragment.this.f75335i.m81514Y(CoursePlayerFragment.this.getContext().getApplicationContext(), currentPosition, CoursePlayerFragment.this.f75331e.getLastPlayedProgressMax());
                CoursePlayerFragment.this.f75341o = currentPosition;
            }
            if (CoursePlayerFragment.this.f75312C != null) {
                CoursePlayerFragment.this.f75312C.onProgress(currentPosition, duration);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$c */
    public class C20454c implements CXMoreView.InterfaceC20579e {
        public C20454c() {
        }

        @Override // com.chaoxing.mobile.player.course.view.CXMoreView.InterfaceC20579e
        /* renamed from: a */
        public void mo81118a() {
            CoursePlayerFragment.this.m81038mb();
        }

        @Override // com.chaoxing.mobile.player.course.view.CXMoreView.InterfaceC20579e
        /* renamed from: b */
        public void mo81119b(boolean isChecked) {
            if (isChecked) {
                CoursePlayerFragment.this.f75331e.m81220C3();
            } else {
                CoursePlayerFragment.this.f75331e.m81241o3();
            }
        }

        @Override // com.chaoxing.mobile.player.course.view.CXMoreView.InterfaceC20579e
        /* renamed from: d */
        public void mo81121d(VideoLineBean bean) {
            CoursePlayerFragment.this.m81076Ha(bean);
        }

        @Override // com.chaoxing.mobile.player.course.view.CXMoreView.InterfaceC20579e
        /* renamed from: c */
        public void mo81120c(boolean isChecked) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$c0 */
    public class DialogInterfaceOnClickListenerC20455c0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC20455c0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CoursePlayerFragment.this.getActivity().onBackPressed();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$c1 */
    public class C20456c1 extends C38014g {
        public C20456c1() {
        }

        public /* synthetic */ C20456c1(CoursePlayerFragment coursePlayerFragment, ViewOnClickListenerC20471k viewOnClickListenerC20471k) {
            this();
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: C */
        public void mo80943C(String url, Object... objects) {
            if (CoursePlayerFragment.this.f75331e.m102307L()) {
                CoursePlayerFragment.this.m81005Wa();
            }
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: D */
        public void mo80944D(String url, Object... objects) {
            CoursePlayerFragment.this.m81005Wa();
            CoursePlayerFragment.this.f75318I = false;
            FaceCollectManager.m46881Z().m46908A0(System.currentTimeMillis());
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: b */
        public void mo80637b(String url, Object... objects) {
            boolean z11;
            CoursePlayerFragment.this.f75318I = false;
            C20334a.m80572d().m80573c();
            if (CoursePlayerFragment.this.f75312C != null) {
                CoursePlayerFragment.this.f75312C.onComplete();
            }
            C6335d.m22919d().m23008u().mo22905d(CoursePlayerFragment.this.m81099fb(), "remove_complete_" + CoursePlayerFragment.this.m81030kb());
            int duration = CoursePlayerFragment.this.f75331e.getDuration();
            List<TestItem> listM81500K = CoursePlayerFragment.this.f75335i.m81500K(duration, CoursePlayerFragment.this.f75350x, CoursePlayerFragment.this.f75322M);
            if (C33960f.m137141q(listM81500K)) {
                for (TestItem testItem : listM81500K) {
                    if (testItem != null && !testItem.isFinished()) {
                        CoursePlayerFragment.this.f75335i.m81512W(testItem);
                        if (C33960f.m137137m(testItem.getUrl())) {
                            CoursePlayerFragment.this.m81107oc();
                            CoursePlayerFragment.this.m80967Gb(testItem);
                            z11 = false;
                            break;
                        }
                    }
                }
                z11 = true;
            } else {
                z11 = true;
            }
            CoursePlayerFragment.this.m80992Ra(CommiteProgressType.TYPE_COMPLETE.ordinal(), duration, 0);
            CoursePlayerFragment.this.m80996Sb();
            CoursePlayerFragment.this.m81106ob();
            if (CoursePlayerFragment.this.f75348v.getVideoAutoPlay() == 1) {
                if (z11) {
                    CoursePlayerFragment.this.m80976Ka();
                } else {
                    CoursePlayerFragment.this.f75335i.m81510U(true);
                }
            }
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: e */
        public void mo80709e(String url, Object... objects) {
            CoursePlayerFragment.this.m81092bb();
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: h */
        public void mo80640h(String url, Object... objects) {
            if (CoursePlayerFragment.this.f75312C != null) {
                CoursePlayerFragment.this.f75312C.mo81116a();
                CoursePlayerFragment.this.m81008Yb();
            }
            CoursePlayerFragment.this.m81003Va();
            CoursePlayerFragment.this.m81115yb();
            if (DanmuHelper.m81337l(CoursePlayerFragment.this.getContext()) != null && DanmuHelper.m81337l(CoursePlayerFragment.this.getContext()).m81343n()) {
                DanmuHelper.m81337l(CoursePlayerFragment.this.getContext()).m81353x(CoursePlayerFragment.this.f75331e.getCurrentPosition());
            }
            CoursePlayerFragment coursePlayerFragment = CoursePlayerFragment.this;
            coursePlayerFragment.f75343q = coursePlayerFragment.f75332f.getSelectLinePosition();
            CoursePlayerFragment coursePlayerFragment2 = CoursePlayerFragment.this;
            coursePlayerFragment2.f75344r = coursePlayerFragment2.f75332f.getSelectClarityPosition();
            if (((CoursePlayerWithNoteActivity) CoursePlayerFragment.this.getActivity()).m81175V5()) {
                CoursePlayerFragment.this.m81081Pb();
            } else {
                CoursePlayerFragment.this.m81082Qb();
            }
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: i */
        public void mo80945i(String url, Object... objects) {
            CoursePlayerFragment.this.f75318I = false;
            CoursePlayerFragment.this.m81005Wa();
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: k */
        public void mo80946k(String url, Object... objects) {
            CoursePlayerFragment.this.m81085Wb();
            CoursePlayerFragment.this.m80990Qa(CommiteProgressType.TYPE_START.ordinal(), 0);
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: l */
        public void mo80947l(String url, Object... objects) {
            if (objects == null || objects.length <= 0) {
                return;
            }
            CoursePlayerFragment.this.f75347u = ((Integer) objects[0]).intValue();
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: m */
        public void mo80641m(String url, Object... objects) {
            if (DanmuHelper.m81337l(CoursePlayerFragment.this.getContext()) != null) {
                DanmuHelper.m81337l(CoursePlayerFragment.this.getContext()).m81340j();
            }
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: n */
        public void mo80948n(String url, Object... objects) {
            if (objects == null || objects.length <= 0) {
                return;
            }
            int iIntValue = ((Integer) objects[0]).intValue();
            if (((Boolean) objects[1]).booleanValue()) {
                CoursePlayerFragment.this.m80988Pa(iIntValue);
            }
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: r */
        public void mo80949r(String url, Object... objects) {
            CoursePlayerFragment.this.m81085Wb();
            CoursePlayerFragment.this.m81001Ua();
            CoursePlayerFragment.this.m80979La();
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: s */
        public void mo80642s(String url, Object... objects) {
            if (DanmuHelper.m81337l(CoursePlayerFragment.this.getContext()) != null) {
                DanmuHelper.m81337l(CoursePlayerFragment.this.getContext()).m81340j();
            }
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: v */
        public void mo80950v(String url, Object... objects) {
            if (objects == null || objects.length <= 0) {
                return;
            }
            int iIntValue = ((Integer) objects[0]).intValue();
            if (((Boolean) objects[1]).booleanValue()) {
                CoursePlayerFragment.this.m80988Pa(iIntValue);
            }
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: x */
        public void mo80951x(String url, Object... objects) {
            CoursePlayerFragment.this.m81085Wb();
            CoursePlayerFragment.this.m81001Ua();
            CoursePlayerFragment.this.m80979La();
            CoursePlayerFragment.this.m81089Za();
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: d */
        public void mo80639d(String url, Object... objects) {
            C20334a.m80572d().m80573c();
            C6335d.m22919d().m23008u().mo22905d(CoursePlayerFragment.this.m81099fb(), "remove_error_" + CoursePlayerFragment.this.m81030kb());
            if (!C26117w.m106865q(url)) {
                Uri uri = Uri.parse(url);
                if (uri.getScheme() != null) {
                    if (uri.getScheme().equals("http") || uri.getScheme().equals("https")) {
                        CoursePlayerFragment.this.m81018fc();
                    }
                }
            }
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: z */
        public void mo81122z(String url, Object... objects) {
            super.mo81122z(url, objects);
            if (CoursePlayerFragment.this.f75312C != null) {
                CoursePlayerFragment.this.f75312C.onPause();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$d */
    public class C20457d implements InterfaceC38008a {
        public C20457d() {
        }

        @Override // p791nt.InterfaceC38008a
        /* renamed from: a */
        public void mo80937a(ClarityItem clarityItem) {
            CoursePlayerFragment coursePlayerFragment = CoursePlayerFragment.this;
            coursePlayerFragment.f75343q = coursePlayerFragment.f75332f.getSelectLinePosition();
            CoursePlayerFragment coursePlayerFragment2 = CoursePlayerFragment.this;
            coursePlayerFragment2.f75344r = coursePlayerFragment2.f75332f.getSelectClarityPosition();
            int currentState = CoursePlayerFragment.this.f75331e.getCurrentState();
            if (CoursePlayerFragment.this.f75346t != currentState && CoursePlayerFragment.this.f75331e.m102308M()) {
                CoursePlayerFragment.this.m81001Ua();
            }
            CoursePlayerFragment.this.f75346t = currentState;
        }

        @Override // p791nt.InterfaceC38008a
        /* renamed from: b */
        public void mo80938b(ClarityItem clarityItem) {
            CoursePlayerFragment.this.f75332f.setSelectLinePosition(CoursePlayerFragment.this.f75343q);
            CoursePlayerFragment.this.f75332f.setSelectClarityPosition(CoursePlayerFragment.this.f75344r);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$d0 */
    public class DialogInterfaceOnClickListenerC20458d0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC20458d0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CoursePlayerFragment.this.getActivity().onBackPressed();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$e */
    public class ViewOnClickListenerC20459e implements View.OnClickListener {
        public ViewOnClickListenerC20459e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            CoursePlayerFragment.this.f75331e.m81219B3(CoursePlayerFragment.this.f75348v);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$e0 */
    public class C20460e0 implements C20334a.c {
        public C20460e0() {
        }

        @Override // com.chaoxing.mobile.player.C20334a.c
        /* renamed from: a */
        public void mo80577a() {
            CoursePlayerFragment.this.m81079Oa();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$f */
    public class ViewOnClickListenerC20461f implements View.OnClickListener {
        public ViewOnClickListenerC20461f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            CoursePlayerFragment.this.m81074Ea();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$f0 */
    public class C20462f0 implements C39271f.f {
        public C20462f0() {
        }

        @Override // p879qb.C39271f.f
        /* renamed from: a */
        public void mo25901a(String msg) throws Resources.NotFoundException {
            CoursePlayerFragment.this.m81073Db(msg);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$g */
    public class ViewOnClickListenerC20463g implements View.OnClickListener {
        public ViewOnClickListenerC20463g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            CoursePlayerFragment.this.f75331e.m81255y3();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$g0 */
    public class DialogInterfaceOnClickListenerC20464g0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC20464g0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CoursePlayerFragment.this.getActivity().onBackPressed();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$h */
    public class C20465h implements LineAndClarityView.InterfaceC20523c {
        public C20465h() {
        }

        @Override // com.chaoxing.mobile.player.course.LineAndClarityView.InterfaceC20523c
        /* renamed from: a */
        public void mo80939a(VideoLineBean bean) {
            CoursePlayerFragment.this.m81076Ha(bean);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$h0 */
    public class DialogInterfaceOnClickListenerC20466h0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC20466h0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CoursePlayerFragment.this.getActivity().onBackPressed();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$i */
    public class C20467i implements AudioView.InterfaceC20574b {
        public C20467i() {
        }

        @Override // com.chaoxing.mobile.player.course.view.AudioView.InterfaceC20574b
        /* renamed from: a */
        public void mo80941a() {
            CoursePlayerFragment.this.m80966Ga();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$i0 */
    public class C20468i0 extends BroadcastReceiver {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$i0$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Intent val$intent;

            public a(final Intent val$intent) {
                this.val$intent = val$intent;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if ("android.intent.action.CLOSE_SYSTEM_DIALOGS".equals(this.val$intent.getAction()) && C26117w.m106852d(this.val$intent.getStringExtra(C8560b.f28065B), "homekey")) {
                    C39271f.m159822n().m159830u();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C20468i0() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, final Intent intent) {
            CoursePlayerFragment.this.f75311B.post(new a(intent));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$j */
    public class C20469j implements Observer<CourseVideo> {

        /* renamed from: a */
        public final /* synthetic */ String f75373a;

        public C20469j(final String val$videoJson) {
            this.f75373a = val$videoJson;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CourseVideo video) {
            C6335d.m22919d().m23008u().mo22905d(CoursePlayerFragment.this.m81099fb(), "dot_data_" + this.f75373a + CoursePlayerFragment.this.m81030kb());
            CoursePlayerFragment.this.m80971Ib(video);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$j0 */
    public class C20470j0 extends BroadcastReceiver {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$j0$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                CoursePlayerFragment.this.getActivity().onBackPressed();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C20470j0() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            CoursePlayerFragment.this.f75311B.post(new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$k */
    public class ViewOnClickListenerC20471k implements View.OnClickListener {
        public ViewOnClickListenerC20471k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CoursePlayerFragment.this.getActivity() instanceof CoursePlayerWithNoteActivity) {
                if (!((CoursePlayerWithNoteActivity) CoursePlayerFragment.this.getActivity()).m81175V5()) {
                    CoursePlayerFragment.this.m81074Ea();
                } else {
                    CoursePlayerFragment.this.getActivity().onBackPressed();
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$k0 */
    public class C20472k0 implements InterfaceC20561j {
        public C20472k0() {
        }

        @Override // com.chaoxing.mobile.player.course.InterfaceC20561j
        /* renamed from: a */
        public void mo80923a() {
            CoursePlayerFragment coursePlayerFragment = CoursePlayerFragment.this;
            coursePlayerFragment.f75347u = coursePlayerFragment.f75331e.getCurrentPositionWhenPlaying();
        }

        @Override // com.chaoxing.mobile.player.course.InterfaceC20561j
        /* renamed from: c */
        public void mo80925c(boolean canTrace, int playTime) {
            if (canTrace) {
                if (playTime < 0) {
                    playTime = 0;
                }
                CoursePlayerFragment.this.m80988Pa(playTime);
            }
        }

        @Override // com.chaoxing.mobile.player.course.InterfaceC20561j
        /* renamed from: d */
        public void mo80926d() {
            CoursePlayerFragment.this.m81097dc();
        }

        @Override // com.chaoxing.mobile.player.course.InterfaceC20561j
        /* renamed from: e */
        public void mo80927e() {
            CoursePlayerFragment.this.m81093bc();
        }

        @Override // com.chaoxing.mobile.player.course.InterfaceC20561j
        /* renamed from: f */
        public void mo80928f() {
            if (CoursePlayerFragment.this.getActivity() instanceof CoursePlayerWithNoteActivity) {
                ((CoursePlayerWithNoteActivity) CoursePlayerFragment.this.getActivity()).m81169L5();
            }
        }

        @Override // com.chaoxing.mobile.player.course.InterfaceC20561j
        /* renamed from: b */
        public void mo80924b(long time) {
            C20550a.m81363d().m81364c();
            CoursePlayerFragment.this.m81115yb();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$l */
    public class C20473l implements C12177a.b {
        public C20473l() {
        }

        @Override // com.chaoxing.mobile.exam.collect.C12177a.b
        /* renamed from: a */
        public void mo46968a() {
            if (FaceCollectManager.m46881Z().m46940l0(System.currentTimeMillis())) {
                FaceCollectManager.m46881Z().m46953y0(false);
                CoursePlayerFragment coursePlayerFragment = CoursePlayerFragment.this;
                coursePlayerFragment.m80964Fb(coursePlayerFragment.f75352z);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$l0 */
    public class C20474l0 implements InterfaceC40564b {
        public C20474l0() {
        }

        @Override // p998ut.InterfaceC40564b
        /* renamed from: a */
        public void mo80644a() {
            CoursePlayerFragment.this.m81001Ua();
        }

        @Override // p998ut.InterfaceC40564b
        /* renamed from: b */
        public void mo80645b() {
            CoursePlayerFragment.this.getActivity().onBackPressed();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$m */
    public class RunnableC20475m implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC20475m() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            FaceCollectManager.m46881Z().m46925V(2, CoursePlayerFragment.this.f75345s, 1, (AppCompatActivity) CoursePlayerFragment.this.getActivity(), CoursePlayerFragment.this.f75348v.getCaptureConfig());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$m0 */
    public class C20476m0 implements InterfaceC38017j {
        public C20476m0() {
        }

        @Override // p791nt.InterfaceC38017j
        @SuppressLint({"CheckResult"})
        /* renamed from: a */
        public void mo69072a(Bitmap bitmap) throws Throwable {
            FileOutputStream fileOutputStream;
            new C38876c(CoursePlayerFragment.this);
            if (CoursePlayerFragment.this.getContext() != null) {
                File file = new File(CoursePlayerFragment.this.getContext().getCacheDir(), "course/image");
                if (file.exists() || file.mkdirs()) {
                    File file2 = new File(file, new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss", Locale.getDefault()).format(new Date()) + C19747o.f72588d);
                    FileOutputStream fileOutputStream2 = null;
                    try {
                        try {
                            try {
                                fileOutputStream = new FileOutputStream(file2);
                            } catch (IOException e11) {
                                e = e11;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                        try {
                            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                            CoursePlayerFragment coursePlayerFragment = CoursePlayerFragment.this;
                            coursePlayerFragment.m81075Eb(coursePlayerFragment.f75348v, CoursePlayerFragment.this.f75339m, file2);
                            fileOutputStream.close();
                        } catch (IOException e12) {
                            e = e12;
                            fileOutputStream2 = fileOutputStream;
                            e.printStackTrace();
                            if (fileOutputStream2 != null) {
                                fileOutputStream2.close();
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            fileOutputStream2 = fileOutputStream;
                            if (fileOutputStream2 != null) {
                                try {
                                    fileOutputStream2.close();
                                } catch (IOException e13) {
                                    e13.printStackTrace();
                                }
                            }
                            throw th;
                        }
                    } catch (IOException e14) {
                        e14.printStackTrace();
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$n */
    public class C20477n implements Observer<Result> {
        public C20477n() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Result result) {
            if (result == null || result.getStatus() != 1) {
                CoursePlayerFragment.this.m81020gc();
            } else {
                CoursePlayerFragment.this.m81039mc();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$n0 */
    public class C20478n0 implements InterfaceC8101b {
        public C20478n0() {
        }

        @Override // com.chaoxing.library.app.InterfaceC8101b
        /* renamed from: J3 */
        public void mo27068J3(Activity activity2, int what, Bundle message) {
            if (message != null) {
                CoursePlayerFragment.this.m81104nb(message, message.getString("value"));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$o */
    public class C20479o implements InterfaceC22118e {
        public C20479o() {
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            CoursePlayerFragment.this.m80954Ab();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$o0 */
    public class C20480o0 implements VideoTestView.InterfaceC20583c {
        public C20480o0() {
        }

        @Override // com.chaoxing.mobile.player.course.view.VideoTestView.InterfaceC20583c
        /* renamed from: a */
        public void mo80930a() {
            CoursePlayerFragment.this.f75331e.getUpperView().removeAllViews();
            CoursePlayerFragment.this.m81108pc();
        }

        @Override // com.chaoxing.mobile.player.course.view.VideoTestView.InterfaceC20583c
        /* renamed from: b */
        public void mo80931b(TestItem test, List<String> answerList) {
            CoursePlayerFragment.this.m81011ac(test);
            if (C26117w.m106852d(ChapterDetailActivity.f21979P, CoursePlayerFragment.this.f75339m)) {
                CoursePlayerFragment.this.m80985Nb(test, answerList);
            }
        }

        @Override // com.chaoxing.mobile.player.course.view.VideoTestView.InterfaceC20583c
        /* renamed from: j */
        public void mo80932j() {
            CoursePlayerFragment.this.getActivity().onBackPressed();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$p */
    public class C20481p implements Observer<Map<String, Object>> {
        public C20481p() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Map<String, Object> map) {
            String str = (String) map.get(QzonePublish.PUBLISH_TO_QZONE_VIDEO_PATH);
            CoursePlayerFragment.this.f75340n = ((Boolean) map.get("isEncrypt")).booleanValue();
            CoursePlayerFragment.this.f75331e.mo102275h0("file://" + str, CacheConfig.noCache(), CoursePlayerFragment.this.f75335i.m81527u().getTitle());
            CoursePlayerFragment.this.f75331e.mo102327n0();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$p0 */
    public class DialogInterfaceOnClickListenerC20482p0 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TestItem f75386a;

        public DialogInterfaceOnClickListenerC20482p0(final TestItem val$test) {
            this.f75386a = val$test;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CoursePlayerFragment.this.m81091ab(this.f75386a.getErrorBackTime(), "");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$q */
    public class C20483q implements CommonHtmlEditorFragment.InterfaceC7753n2 {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$q$a */
        public class a implements DialogInterface.OnClickListener {
            public a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
                ((CoursePlayerWithNoteActivity) CoursePlayerFragment.this.getActivity()).mo68697i0();
                C6518a.m23606k(CoursePlayerFragment.this.getContext(), CoursePlayerFragment.this.getString(C8207R.string.course_player_auto_play_next)).m23623s();
                CoursePlayerFragment.this.f75335i.m81518l();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$q$b */
        public class b implements DialogInterface.OnClickListener {
            public b() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                ((CoursePlayerWithNoteActivity) CoursePlayerFragment.this.getActivity()).m81179a6();
                C6518a.m23606k(CoursePlayerFragment.this.getContext(), CoursePlayerFragment.this.getString(C8207R.string.course_player_auto_play_next)).m23623s();
                CoursePlayerFragment.this.f75335i.m81518l();
            }
        }

        public C20483q() {
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7753n2
        /* renamed from: a */
        public void mo29708a(boolean changed) {
            if (!changed) {
                C6518a.m23606k(CoursePlayerFragment.this.getContext(), CoursePlayerFragment.this.getString(C8207R.string.course_player_auto_play_next)).m23623s();
                CoursePlayerFragment.this.f75335i.m81518l();
                return;
            }
            CustomerDialog customerDialog = new CustomerDialog(CoursePlayerFragment.this.getActivity());
            customerDialog.m24879v(CoursePlayerFragment.this.getString(C8207R.string.hint));
            customerDialog.setCancelable(false);
            customerDialog.m24858C(CoursePlayerFragment.this.getString(C8207R.string.course_chapter_note_tips));
            customerDialog.m24869N(CoursePlayerFragment.this.getString(C8207R.string.save), new a());
            customerDialog.m24864I(CoursePlayerFragment.this.getString(C8207R.string.note_abandon_save), new b());
            customerDialog.show();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$q0 */
    public class C20484q0 implements InterfaceC22118e {

        /* renamed from: a */
        public final /* synthetic */ TestItem f75391a;

        /* renamed from: b */
        public final /* synthetic */ List f75392b;

        public C20484q0(final TestItem val$test, final List val$answerList) {
            this.f75391a = val$test;
            this.f75392b = val$answerList;
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            CoursePlayerFragment.this.m80985Nb(this.f75391a, this.f75392b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$r */
    public class C20485r implements InterfaceC22118e {

        /* renamed from: a */
        public final /* synthetic */ int f75394a;

        /* renamed from: b */
        public final /* synthetic */ int f75395b;

        /* renamed from: c */
        public final /* synthetic */ int f75396c;

        public C20485r(final int val$type, final int val$progress, final int val$startDragTime) {
            this.f75394a = val$type;
            this.f75395b = val$progress;
            this.f75396c = val$startDragTime;
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            CoursePlayerFragment.this.m80992Ra(this.f75394a, this.f75395b, this.f75396c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$r0 */
    public class C20486r0 implements CourseVideoPlayer.InterfaceC20514f {
        public C20486r0() {
        }

        @Override // com.chaoxing.mobile.player.course.CourseVideoPlayer.InterfaceC20514f
        /* renamed from: a */
        public void mo81126a(VideoLineBean videoLine) {
            if (CoursePlayerFragment.this.f75332f != null) {
                VideoLineClarityAdapter lineAdapter = CoursePlayerFragment.this.f75332f.getLineAdapter();
                int i11 = 0;
                if (lineAdapter != null) {
                    int i12 = 0;
                    while (true) {
                        if (i12 >= lineAdapter.m81310q().size()) {
                            break;
                        }
                        if (Objects.equals(videoLine.getLine(), lineAdapter.m81310q().get(i12))) {
                            CoursePlayerFragment.this.f75332f.setCurrentLine(i12);
                            break;
                        }
                        i12++;
                    }
                    lineAdapter.notifyDataSetChanged();
                }
                VideoLineClarityAdapter clarityAdapter = CoursePlayerFragment.this.f75332f.getClarityAdapter();
                if (clarityAdapter != null) {
                    while (true) {
                        if (i11 >= clarityAdapter.m81310q().size()) {
                            break;
                        }
                        if (Objects.equals(videoLine.getPx(), clarityAdapter.m81310q().get(i11))) {
                            CoursePlayerFragment.this.f75332f.setCurrentClarity(i11);
                            break;
                        }
                        i11++;
                    }
                    clarityAdapter.notifyDataSetChanged();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$s */
    public class C20487s implements Observer<CourseDotRes> {
        public C20487s() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CourseDotRes result) throws Resources.NotFoundException {
            CoursePlayerFragment.this.m80998Ta(result);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$s0 */
    public class C20488s0 implements Observer<NextPlayerVideo> {
        public C20488s0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable NextPlayerVideo courseVideo) {
            if (courseVideo != null) {
                if (courseVideo.getNextvideo() != 1) {
                    C6518a.m23606k(CoursePlayerFragment.this.getContext(), courseVideo.getMsg()).m23623s();
                } else if (courseVideo.getCourseVideo() != null) {
                    CoursePlayerFragment.this.m80971Ib(courseVideo.getCourseVideo());
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$t */
    public class C20489t implements InterfaceC22118e {

        /* renamed from: a */
        public final /* synthetic */ String f75401a;

        public C20489t(final String val$url) {
            this.f75401a = val$url;
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            CoursePlayerFragment.this.m80995Sa(this.f75401a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$t0 */
    public class C20490t0 implements Observer<List<DanmuData>> {
        public C20490t0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<DanmuData> danmuData) {
            if (danmuData != null) {
                DanmuHelper.m81337l(CoursePlayerFragment.this.getContext()).m81344o(danmuData);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$u */
    public class C20491u implements Observer<CourseDotRes> {
        public C20491u() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CourseDotRes result) throws Resources.NotFoundException {
            CoursePlayerFragment.this.m80998Ta(result);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$u0 */
    public class C20492u0 implements Observer<NextPlayerVideo> {
        public C20492u0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable NextPlayerVideo courseVideo) {
            if (courseVideo == null) {
                C6518a.m23606k(CoursePlayerFragment.this.getContext(), courseVideo.getMsg()).m23623s();
            } else {
                CoursePlayerFragment.this.m80971Ib(courseVideo.getCourseVideo());
                ((CoursePlayerWithNoteActivity) CoursePlayerFragment.this.getActivity()).m81187m6();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$v */
    public class ViewOnClickListenerC20493v implements View.OnClickListener {
        public ViewOnClickListenerC20493v() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (!C33960f.m137134j(1000L)) {
                CoursePlayerFragment.this.m81049qc();
                NBSActionInstrumentation.onClickEventExit();
            } else {
                NBSActionInstrumentation.onClickEventExit();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$v0 */
    public class ViewOnClickListenerC20494v0 implements View.OnClickListener {
        public ViewOnClickListenerC20494v0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            CoursePlayerFragment.this.f75314E.setVisibility(8);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$w */
    public class ViewOnClickListenerC20495w implements View.OnClickListener {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$w$a */
        public class a implements InterfaceC38017j {
            public a() {
            }

            @Override // p791nt.InterfaceC38017j
            /* renamed from: a */
            public void mo69072a(Bitmap bitmap) {
                if (bitmap != null) {
                    CoursePlayerFragment.this.m80993Rb(bitmap);
                }
            }
        }

        public ViewOnClickListenerC20495w() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            CoursePlayerFragment.this.f75331e.m102527N2(new a());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$w0 */
    public class RunnableC20496w0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC20496w0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            CoursePlayerFragment.this.f75314E.setVisibility(8);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$x */
    public class ViewOnClickListenerC20497x implements View.OnClickListener {
        public ViewOnClickListenerC20497x() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            CoursePlayerFragment.this.f75331e.setTopbarVisibility(true);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$x0 */
    public class ViewOnClickListenerC20498x0 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Uri f75411a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$x0$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ((CoursePlayerWithNoteActivity) CoursePlayerFragment.this.getActivity()).m81173T5(ViewOnClickListenerC20498x0.this.f75411a);
                CoursePlayerFragment.this.f75314E.setVisibility(8);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public ViewOnClickListenerC20498x0(final Uri val$uri) {
            this.f75411a = val$uri;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (this.f75411a != null) {
                CoursePlayerFragment.this.m81049qc();
                CoursePlayerFragment.this.f75311B.postDelayed(new a(), 300L);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$y */
    public class DialogInterfaceOnClickListenerC20499y implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC20499y() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CoursePlayerFragment.this.getActivity().onBackPressed();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$y0 */
    public class C20500y0 implements C24974a.a {
        public C20500y0() {
        }

        @Override // com.chaoxing.videoplayer.danmu.C24974a.a
        /* renamed from: a */
        public boolean mo80648a(AbstractC37394d baseDanmaku) {
            AccountManager.m97946E().m97969F().getPuid();
            String cpi = CoursePlayerFragment.this.f75348v.getCpi();
            Object objM153638j = baseDanmaku.m153638j(1);
            if (objM153638j != null && (objM153638j instanceof DanmakuTagModel) && C26117w.m106852d(cpi, ((DanmakuTagModel) objM153638j).getSendUid())) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$z */
    public class DialogInterfaceOnClickListenerC20501z implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f75415a;

        public DialogInterfaceOnClickListenerC20501z(final String val$url) {
            this.f75415a = val$url;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CoursePlayerFragment.m81048qa(CoursePlayerFragment.this);
            CoursePlayerFragment.this.m80995Sa(this.f75415a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerFragment$z0 */
    public class C20502z0 implements DanmuHelper.InterfaceC20549h {
        public C20502z0() {
        }

        @Override // com.chaoxing.mobile.player.course.danmu.DanmuHelper.InterfaceC20549h
        /* renamed from: a */
        public void mo81132a(boolean switchState) {
            CoursePlayerFragment.this.f75331e.m81247t3();
        }

        @Override // com.chaoxing.mobile.player.course.danmu.DanmuHelper.InterfaceC20549h
        /* renamed from: b */
        public long mo81133b() {
            return CoursePlayerFragment.this.f75331e.getCurrentPosition();
        }

        @Override // com.chaoxing.mobile.player.course.danmu.DanmuHelper.InterfaceC20549h
        /* renamed from: c */
        public void mo81134c() {
            if (CoursePlayerFragment.this.f75331e == null || !CoursePlayerFragment.this.f75331e.m102305J()) {
                return;
            }
            CoursePlayerFragment.this.f75331e.mo81239n();
        }

        @Override // com.chaoxing.mobile.player.course.danmu.DanmuHelper.InterfaceC20549h
        /* renamed from: d */
        public void mo81135d() {
            if (CoursePlayerFragment.this.f75331e == null || !CoursePlayerFragment.this.f75331e.m102305J()) {
                return;
            }
            CoursePlayerFragment.this.f75331e.mo81229a();
        }

        @Override // com.chaoxing.mobile.player.course.danmu.DanmuHelper.InterfaceC20549h
        /* renamed from: e */
        public void mo81136e(VideoReportView reportView) {
            if (reportView == null && CoursePlayerFragment.this.f75331e.getUpperView() == null) {
                return;
            }
            CoursePlayerFragment.this.f75331e.getUpperView().removeAllViews();
            CoursePlayerFragment.this.f75331e.getUpperView().addView(reportView);
            CoursePlayerFragment.this.f75331e.getUpperView().setVisibility(0);
        }

        @Override // com.chaoxing.mobile.player.course.danmu.DanmuHelper.InterfaceC20549h
        /* renamed from: g */
        public void mo81138g(AbstractC37394d danmakus) {
            CoursePlayerFragment.this.m81078Mb(danmakus);
        }

        @Override // com.chaoxing.mobile.player.course.danmu.DanmuHelper.InterfaceC20549h
        /* renamed from: f */
        public boolean mo81137f() {
            C6335d.m22919d().mo22905d("xxxxxx", "player_stat:" + CoursePlayerFragment.this.f75331e.getCurrentState());
            if (!CoursePlayerFragment.this.f75331e.m102307L() && CoursePlayerFragment.this.f75331e.m102305J()) {
                return true;
            }
            return false;
        }
    }

    /* renamed from: Mb */
    public final void m81078Mb(AbstractC37394d danmakus) {
        Object objM153638j = danmakus.m153638j(1);
        if (objM153638j instanceof DanmakuTagModel) {
            DanmakuTagModel danmakuTagModel = (DanmakuTagModel) objM153638j;
            Intent intent = new Intent(getContext(), (Class<?>) GroupReportActivity.class);
            Bundle bundle = new Bundle();
            bundle.putString("uid", AccountManager.m97946E().m97969F().getUid());
            bundle.putString("puid", AccountManager.m97946E().m97969F().getPuid());
            bundle.putString("type", "danmaku");
            bundle.putString("sourceIdstr", danmakuTagModel.getMessageId());
            String strM81102jb = m81102jb(danmakuTagModel, danmakuTagModel.getSendUid());
            if (!C0117a.m582d(strM81102jb)) {
                bundle.putString("sourceContent", strM81102jb);
            }
            intent.putExtra("args", bundle);
            startActivity(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ab */
    public void m80954Ab() {
        this.f75335i.m81504O(getContext().getApplicationContext(), this, new C20479o());
    }

    /* renamed from: Fa */
    private ClarityItem m80963Fa(VideoLineBean bean) {
        ClarityItem clarityItem = new ClarityItem();
        clarityItem.setClarityString(bean.getPx());
        clarityItem.setUrl(bean.getLineUrl());
        clarityItem.setType(bean.getResolution() + "");
        return clarityItem;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Fb */
    public void m80964Fb(String faceCollectUrl) {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(faceCollectUrl);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(getContext(), (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, 35191);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ga */
    public void m80966Ga() {
        CourseVideo courseVideoM81527u = this.f75335i.m81527u();
        if (courseVideoM81527u != null) {
            if (C33960f.m137141q(courseVideoM81527u.getVideoLines())) {
                VideoLineBean videoLineBean = this.f75335i.m81527u().getVideoLines().get(0);
                this.f75332f.setSelectClarityPosition(0);
                this.f75332f.setSelectLinePosition(0);
                this.f75344r = 0;
                this.f75343q = 0;
                if (this.f75331e.m102307L() || this.f75331e.m102308M()) {
                    this.f75331e.m102532v2(m80963Fa(videoLineBean));
                } else {
                    m80974Jb(videoLineBean);
                }
            }
            this.f75331e.getSelfLayout().removeAllViews();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Gb */
    public void m80967Gb(TestItem testItem) {
        this.f75322M = testItem;
        this.f75335i.m81512W(testItem);
        if (Objects.equals(TestItem.STYLE.FACE.name(), testItem.getStyle())) {
            m80964Fb(testItem.getUrl());
            return;
        }
        if (Objects.equals(TestItem.STYLE.ANNOTATION.name(), testItem.getStyle())) {
            testItem.setFinished(true);
            this.f75335i.m81515Z();
        }
        if (getActivity() instanceof CoursePlayerWithNoteActivity) {
            ((CoursePlayerWithNoteActivity) getActivity()).m81188o6(testItem);
        }
    }

    /* renamed from: Ia */
    private void m80970Ia() {
        if (!C33960f.m137127c(this.f75348v.getCaptureConfig())) {
            this.f75311B.postDelayed(new RunnableC20475m(), 1000L);
        }
        m81059ub();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ib */
    public void m80971Ib(CourseVideo video) {
        this.f75335i.m81510U(false);
        this.f75348v = video;
        this.f75331e.setShowAiUnderstand(m81103jc());
        this.f75331e.setShowAIInterpret(m81098ec());
        CXMoreView cXMoreView = this.f75319J;
        if (cXMoreView != null) {
            cXMoreView.setVideoData(this.f75348v);
        }
        m81070zb();
        m80999Tb();
        m81080Ob();
        m80982Ma();
        m81084Vb();
        m81109qb();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ja */
    public void m80973Ja(int currentPosition, int duration) {
        if (this.f75329T || currentPosition < duration - 30000) {
            return;
        }
        this.f75329T = true;
        FaceCollectManager.m46881Z().m46920Q();
    }

    /* renamed from: Kb */
    private void m80977Kb() {
        IntentFilter intentFilter = new IntentFilter(C40266a.f146607f);
        this.f75337k = new C20470j0();
        LocalBroadcastManager.getInstance(getActivity()).registerReceiver(this.f75337k, intentFilter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: La */
    public void m80979La() {
        if (this.f75310A == 1 && C33960f.m137137m(this.f75352z) && this.f75351y == 1) {
            m80964Fb(this.f75352z);
        } else {
            FaceCollectManager.m46881Z().m46921R();
        }
    }

    /* renamed from: Lb */
    private void m80980Lb() {
        IntentFilter intentFilter = new IntentFilter("android.intent.action.CLOSE_SYSTEM_DIALOGS");
        this.f75336j = new C20468i0();
        getActivity().registerReceiver(this.f75336j, intentFilter, C41380a.m167629a(getActivity()), null);
    }

    /* renamed from: Ma */
    private void m80982Ma() {
        CourseVideo courseVideo = this.f75348v;
        if (courseVideo == null) {
            return;
        }
        if (C33960f.m137127c(courseVideo.getFaceRecConfig())) {
            if (C33960f.m137127c(this.f75348v.getCaptureConfig())) {
                m81059ub();
                return;
            } else {
                m80970Ia();
                return;
            }
        }
        try {
            JSONObject jSONObject = new JSONObject(this.f75348v.getFaceRecConfig());
            this.f75310A = jSONObject.optInt("enable", -1);
            this.f75350x = jSONObject.optInt("ignoreFlag", -1);
            this.f75352z = jSONObject.optString("faceCollectUrl");
            this.f75351y = jSONObject.optInt("playAgainCapture", 0);
            long jOptLong = jSONObject.optLong("internalTime");
            if (this.f75310A != 1 || !C33960f.m137137m(this.f75352z) || jOptLong <= 0) {
                m80970Ia();
                return;
            }
            this.f75348v.setCaptureConfig("");
            this.f75349w = true;
            C12177a.m46962e().m46965f(jOptLong);
            C12177a.m46962e().m46967h(new C20473l());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Nb */
    public void m80985Nb(TestItem test, List<String> answerList) {
        this.f75335i.m81507R(getContext().getApplicationContext(), test, answerList, this.f75335i.m81527u().getClazzId(), this, new C20484q0(test, answerList));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Qa */
    public void m80990Qa(int type, int startDragTime) {
        m80992Ra(type, this.f75331e.getCurrentPositionWhenPlaying(), startDragTime);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Rb */
    public void m80993Rb(final Bitmap bitmap) {
        new C38876c(this).m158744r("android.permission.WRITE_EXTERNAL_STORAGE").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.player.course.e
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                CoursePlayerFragment.m81028k9(this.f75613a, bitmap, (C38875b) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Sa */
    public void m80995Sa(String url) {
        this.f75335i.m81509T(getContext().getApplicationContext(), url, this, new C20489t(url)).observe(getViewLifecycleOwner(), new C20491u());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Sb */
    public void m80996Sb() {
        int currentPositionWhenPlaying = this.f75331e.getCurrentPositionWhenPlaying();
        if (this.f75331e.getCurrentState() == 6) {
            currentPositionWhenPlaying = this.f75331e.getDuration();
        }
        int lastPlayedProgressMax = this.f75331e.getLastPlayedProgressMax();
        if (lastPlayedProgressMax < currentPositionWhenPlaying) {
            lastPlayedProgressMax = currentPositionWhenPlaying;
        }
        this.f75335i.m81514Y(getContext().getApplicationContext(), currentPositionWhenPlaying, lastPlayedProgressMax);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Yb */
    public void m81008Yb() {
        CoursePlayRecordNew coursePlayRecordNewM81493D = this.f75335i.m81493D(getContext().getApplicationContext());
        this.f75331e.setLastPlayedProgressMax(this.f75335i.m81531y(getContext().getApplicationContext(), coursePlayRecordNewM81493D));
        long duration = this.f75331e.getDuration();
        long jM81495F = this.f75335i.m81495F(getContext().getApplicationContext(), coursePlayRecordNewM81493D, duration);
        PlayerNoteMarkData playerNoteMarkData = this.f75313D;
        if (playerNoteMarkData != null && playerNoteMarkData.getTime() * 1000 < duration) {
            jM81495F = this.f75313D.getTime() * 1000;
        }
        this.f75331e.setSeekOnStart(jM81495F);
    }

    /* renamed from: eb */
    private LineAndClarityView m81016eb() {
        LineAndClarityView lineAndClarityView = new LineAndClarityView(getContext().getApplicationContext());
        lineAndClarityView.setOnChangeVideoLineListener(new C20465h());
        return lineAndClarityView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: fc */
    public void m81018fc() {
        if (this.f75338l == null) {
            CustomerDialog customerDialog = new CustomerDialog(getActivity());
            this.f75338l = customerDialog;
            customerDialog.setTitle(C8207R.string.video_play_tips);
            this.f75338l.m24883z(C8207R.string.please_check_network_or_change_line);
            this.f75338l.m24867L(C8207R.string.video_retry, new DialogInterfaceOnClickListenerC20452b0());
            this.f75338l.m24862G(C8207R.string.cancel, new DialogInterfaceOnClickListenerC20455c0());
            this.f75338l.setCancelable(false);
        }
        if (this.f75338l.isShowing()) {
            return;
        }
        this.f75338l.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: gc */
    public void m81020gc() {
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.setTitle(C8207R.string.tip_title);
        customerDialog.m24883z(C8207R.string.load_test_fail_tip);
        customerDialog.m24867L(C8207R.string.f26861ok, new DialogInterfaceOnClickListenerC20458d0());
        customerDialog.setCancelable(false);
        customerDialog.show();
    }

    /* renamed from: hb */
    private String m81022hb(CourseVideo video) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("objectId", video.getObjectid());
            jSONObject.put("name", video.getTitle());
            return jSONObject.toString();
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: ib */
    private View m81024ib() {
        CXMoreView cXMoreView = new CXMoreView(getContext());
        this.f75319J = cXMoreView;
        cXMoreView.setClickListener(new C20454c());
        return this.f75319J;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: kb */
    public String m81030kb() {
        CourseVideoPlayer courseVideoPlayer = this.f75331e;
        return (courseVideoPlayer != null ? courseVideoPlayer.getCurrentState() : -1) + "_" + DateFormat.format("yyyy-MM-dd HH:mm:ss", System.currentTimeMillis()).toString();
    }

    /* renamed from: lc */
    private void m81035lc() {
        this.f75335i.m81502M().observe(getViewLifecycleOwner(), new C20488s0());
        this.f75335i.m81528v().observe(getViewLifecycleOwner(), new C20490t0());
        this.f75335i.m81491B().observe(getViewLifecycleOwner(), new C20492u0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: mb */
    public void m81038mb() {
        CourseVideo courseVideoM81527u = this.f75335i.m81527u();
        if (courseVideoM81527u == null) {
            return;
        }
        Intent intent = new Intent(getContext(), (Class<?>) GroupReportActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("uid", AccountManager.m97946E().m97969F().getUid());
        bundle.putString("puid", AccountManager.m97946E().m97969F().getPuid());
        bundle.putString("type", GroupReportActivity.f52555E);
        bundle.putString("sourceIdstr", courseVideoM81527u.getObjectid());
        bundle.putString("sourceContent", m81022hb(courseVideoM81527u));
        intent.putExtra("args", bundle);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: mc */
    public void m81039mc() {
        String objectid = this.f75335i.m81527u().getObjectid();
        File file = new File(C39258a.m159707i(getActivity(), "video", new String[0]).getDirectory(), objectid + ".mp4");
        if (file.exists()) {
            this.f75335i.m81520n(file.getAbsolutePath()).observe(getViewLifecycleOwner(), new C20481p());
            return;
        }
        this.f75331e.setClarityView(this.f75332f);
        this.f75332f.setVideoData(this.f75335i.m81527u());
        VideoLineBean currentClarity = this.f75332f.getCurrentClarity();
        if (currentClarity != null) {
            m80974Jb(currentClarity);
        }
    }

    /* renamed from: n9 */
    private TestItem m81040n9() {
        TestItem testItem = new TestItem();
        testItem.setItemType(1);
        return testItem;
    }

    /* renamed from: pb */
    private void m81046pb() {
        if (this.f75333g == null) {
            AudioView audioView = new AudioView(getContext());
            this.f75333g = audioView;
            audioView.setClickListener(new C20467i());
        }
        this.f75331e.getSelfLayout().removeAllViews();
        this.f75331e.getSelfLayout().addView(this.f75333g);
        this.f75331e.getSelfLayout().setVisibility(0);
    }

    /* renamed from: qa */
    public static /* synthetic */ int m81048qa(CoursePlayerFragment coursePlayerFragment) {
        int i11 = coursePlayerFragment.f75324O;
        coursePlayerFragment.f75324O = i11 + 1;
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: tb */
    public void m81056tb() {
        if (this.f75334h == null) {
            VideoTestView videoTestView = new VideoTestView(getContext().getApplicationContext());
            this.f75334h = videoTestView;
            videoTestView.setCallBackListener(new C20480o0());
        }
    }

    /* renamed from: ub */
    private void m81059ub() {
        CourseVideo courseVideo = this.f75348v;
        if (courseVideo == null) {
            return;
        }
        this.f75331e.setCanTraceAfter(courseVideo.isFastforward());
        this.f75331e.setCanSpeed(this.f75335i.m81517k());
        m80984Na();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zb */
    public void m81070zb() {
        this.f75335i.m81496G(requireContext().getApplicationContext(), this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.player.course.f
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f75615a.m81070zb();
            }
        }).observe(getViewLifecycleOwner(), new Observer() { // from class: com.chaoxing.mobile.player.course.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CoursePlayerFragment.m81026j9(this.f75616a, (Result) obj);
            }
        });
    }

    /* renamed from: Bb */
    public final boolean m81071Bb(TestItem item) {
        return Objects.equals(TestItem.STYLE.WEB.name(), item.getStyle()) || Objects.equals(TestItem.STYLE.FACE.name(), item.getStyle()) || Objects.equals(TestItem.STYLE.ANNOTATION.name(), item.getStyle()) || Objects.equals(TestItem.STYLE.IMG.name(), item.getStyle()) || Objects.equals(TestItem.STYLE.QUIZ.name(), item.getStyle());
    }

    /* renamed from: Cb */
    public void m81072Cb() {
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.setCancelable(false);
        customerDialog.setTitle(R.string.dialog_alert_title);
        customerDialog.m24883z(C8207R.string.course_play_network_tip);
        customerDialog.m24867L(C8207R.string.f26861ok, new DialogInterfaceOnClickListenerC20466h0());
        customerDialog.show();
    }

    /* renamed from: Ha */
    public final void m81076Ha(VideoLineBean bean) {
        if (bean == null) {
            return;
        }
        this.f75331e.getVideoSource().m163943n(bean);
        SharedPreferencesC32779b.m133260k(getContext(), LineAndClarityView.f75511g + AccountManager.m97946E().m97969F().getPuid()).edit().putInt(LineAndClarityView.f75512h, bean.getNetworkType()).apply();
        if (this.f75331e.m102307L() || this.f75331e.m102308M()) {
            this.f75331e.m102532v2(m80963Fa(bean));
        } else {
            m80974Jb(bean);
        }
        this.f75346t = this.f75331e.getCurrentState();
        if (bean.getSourcetype() == 1) {
            m81046pb();
            this.f75331e.setShowCenterPlayButton(false);
        } else {
            this.f75331e.setShowCenterPlayButton(true);
            this.f75331e.getSelfLayout().removeAllViews();
            this.f75331e.getSelfLayout().setVisibility(8);
        }
    }

    /* renamed from: Pb */
    public void m81081Pb() {
        CourseVideoPlayer courseVideoPlayer = this.f75331e;
        if (courseVideoPlayer != null) {
            courseVideoPlayer.setTopPadding(30);
            this.f75331e.getWriteNoteButton().setVisibility(0);
            this.f75331e.getIvMore().setOnClickListener(new ViewOnClickListenerC20463g());
            if (this.f75331e.m81217A3()) {
                this.f75331e.getRewindNextButton().setVisibility(0);
                this.f75331e.getRewindPreButton().setVisibility(0);
            } else {
                this.f75331e.getRewindNextButton().setVisibility(8);
                this.f75331e.getRewindPreButton().setVisibility(8);
            }
            this.f75331e.setFullscreenButtonVisibility(8);
            if (m81103jc()) {
                this.f75331e.getTvDontUnderstand().setVisibility(0);
            } else {
                this.f75331e.getTvDontUnderstand().setVisibility(8);
            }
            if (m81098ec()) {
                this.f75331e.getTvInterpret().setVisibility(0);
            } else {
                this.f75331e.getTvInterpret().setVisibility(8);
            }
        }
    }

    /* renamed from: Qb */
    public void m81082Qb() {
        CourseVideoPlayer courseVideoPlayer = this.f75331e;
        if (courseVideoPlayer != null) {
            courseVideoPlayer.setTopPadding(0);
            this.f75331e.getWriteNoteButton().setVisibility(8);
            this.f75331e.getShotScreenButton().setVisibility(0);
            this.f75331e.getIvMore().setOnClickListener(new ViewOnClickListenerC20459e());
            if (this.f75331e.m81217A3()) {
                this.f75331e.getRewindNextButton().setVisibility(0);
                this.f75331e.getRewindPreButton().setVisibility(0);
            } else {
                this.f75331e.getRewindNextButton().setVisibility(8);
                this.f75331e.getRewindPreButton().setVisibility(8);
            }
            this.f75331e.setFullscreenButtonImage(C8207R.drawable.ic_course_player_small_full_switch);
            this.f75331e.setFullscreenButtonVisibility(0);
            this.f75331e.setFullscreenButtonListener(new ViewOnClickListenerC20461f());
            this.f75331e.getTvDontUnderstand().setVisibility(8);
            this.f75331e.getTvInterpret().setVisibility(8);
        }
    }

    /* renamed from: Ub */
    public void m81083Ub(String action, Bundle bundle) {
        Intent intent = new Intent();
        intent.setAction(action);
        if (bundle != null) {
            intent.putExtra("args", bundle);
        }
        LocalBroadcastManager.getInstance(getActivity()).sendBroadcast(intent);
    }

    /* renamed from: Vb */
    public void m81084Vb() {
        CourseVideo courseVideo = this.f75348v;
        if (courseVideo == null || courseVideo.getShowVideoWaterMark() != 1 || this.f75348v.getMarkData() == null || C0117a.m582d(this.f75348v.getMarkData().getUname()) || this.f75331e.getMarkView() == null) {
            return;
        }
        String uname = C0117a.m582d(this.f75348v.getMarkData().getUname()) ? "" : this.f75348v.getMarkData().getUname();
        String loginName = C0117a.m582d(this.f75348v.getMarkData().getLoginName()) ? "" : this.f75348v.getMarkData().getLoginName();
        String string = DateFormat.format(C37317b.f137893b, Calendar.getInstance()).toString();
        C2992a.m4509a().m4515g(this.f75331e.getMarkView(), uname + " " + loginName + " " + string);
        this.f75331e.getMarkView().setVisibility(0);
    }

    /* renamed from: Xa */
    public final void m81086Xa() {
        LanguageData languageData = new LanguageData();
        languageData.setResult(1);
        ArrayList arrayList = new ArrayList();
        LanguageItem languageItem = new LanguageItem();
        languageItem.setLang("zh");
        languageItem.setLangName("字幕1");
        languageItem.setStatus("success");
        languageItem.setSrtObjectId("");
        arrayList.add(languageItem);
        languageData.setData(arrayList);
        if (this.f75323N == null) {
            this.f75323N = new CourseLanguageDataSource(getViewLifecycleOwner(), this.f75331e, "");
        }
        this.f75323N.m80803l(languageData);
    }

    /* renamed from: Xb */
    public void m81087Xb(boolean resumePlayer) {
        this.f75318I = resumePlayer;
    }

    /* renamed from: Ya */
    public final void m81088Ya() {
        if (this.f75323N == null) {
            this.f75323N = new CourseLanguageDataSource(this, this.f75331e, this.f75348v.getObjectid());
        }
        CourseVideoPlayer courseVideoPlayer = this.f75331e;
        if (courseVideoPlayer != null) {
            courseVideoPlayer.setLanguageDataSource(this.f75323N);
        }
    }

    /* renamed from: Za */
    public final void m81089Za() {
        TestItem testItem = this.f75322M;
        if (testItem == null || !m81071Bb(testItem)) {
            return;
        }
        this.f75335i.m81515Z();
    }

    /* renamed from: Zb */
    public void m81090Zb(InterfaceC20450a1 videoStateChangeListener) {
        this.f75312C = videoStateChangeListener;
    }

    /* renamed from: ab */
    public final void m81091ab(int errorBackTime, String errorBackPoint) {
        this.f75335i.m81515Z();
        for (TestItem testItem : this.f75335i.m81499J()) {
            if (testItem != null && !testItem.isFinished()) {
                this.f75335i.m81512W(testItem);
                if (C33960f.m137137m(testItem.getUrl())) {
                    m80967Gb(testItem);
                    return;
                }
            }
        }
        this.f75335i.m81519m();
        long currentPosition = this.f75331e.getCurrentPosition();
        if (errorBackTime > 0) {
            currentPosition = this.f75331e.getCurrentPositionWhenPlaying() - (errorBackTime * 60000) < 0 ? 1L : this.f75331e.getCurrentPositionWhenPlaying() - r7;
        } else if (!C0117a.m582d(errorBackPoint)) {
            int length = errorBackPoint.split(Constants.COLON_SEPARATOR).length;
            currentPosition = 0;
            for (int i11 = 0; i11 < length; i11++) {
                try {
                    currentPosition = 1000 * ((60 * currentPosition) + Integer.parseInt(r7[i11]));
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }
        this.f75331e.setVideoPlayTime(currentPosition);
        this.f75331e.setLastPlayedProgressMax((int) currentPosition);
        this.f75331e.mo81235j(true);
        this.f75331e.getUpperView().removeAllViews();
        m81001Ua();
    }

    /* renamed from: bb */
    public void m81092bb() {
        this.f75331e.m81246s3();
    }

    /* renamed from: cb */
    public Attachment m81094cb() {
        CourseVideo courseVideo = this.f75348v;
        if (courseVideo != null) {
            return courseVideo.getVideoNoteAttachment();
        }
        return null;
    }

    /* renamed from: ec */
    public final boolean m81098ec() {
        CourseVideo courseVideo = this.f75348v;
        return courseVideo != null && courseVideo.getAiVideoInterpretation() == 1;
    }

    /* renamed from: fb */
    public final String m81099fb() {
        CourseVideo courseVideo = this.f75348v;
        return "dot" + (courseVideo == null ? "" : courseVideo.getObjectid()) + ".log";
    }

    /* renamed from: gb */
    public final String m81100gb() {
        CourseVideo courseVideo = this.f75348v;
        return "course_payer_" + (courseVideo == null ? "" : courseVideo.getObjectid());
    }

    /* renamed from: hc */
    public final void m81101hc(Object data) {
        if (this.f75319J != null) {
            if (data != null) {
                m81086Xa();
            } else {
                m81088Ya();
            }
            if (m81114xb() || data != null) {
                this.f75319J.setUpLanguageList(this.f75323N);
                this.f75319J.setSubtitleViewVisible(true);
                this.f75323N.mo80795b().observe(getViewLifecycleOwner(), new Observer() { // from class: com.chaoxing.mobile.player.course.h
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        CoursePlayerFragment.m81036m9(this.f75617a, (LanguageData) obj);
                    }
                });
                this.f75323N.m80799h();
            }
        }
    }

    /* renamed from: jb */
    public final String m81102jb(DanmakuTagModel t11, String puid) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("courseid", this.f75348v.getCourseId());
            jSONObject.put("classid", this.f75348v.getClazzId());
            jSONObject.put("video-mid", this.f75348v.getMid());
            jSONObject.put("content", t11.getMessage());
            return jSONObject.toString();
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: jc */
    public final boolean m81103jc() {
        CourseVideo courseVideo = this.f75348v;
        return courseVideo != null && courseVideo.getShowAiAssistant() == 1 && this.f75339m == ChapterDetailActivity.f21979P;
    }

    /* renamed from: nb */
    public final void m81104nb(Bundle message, String value) {
        try {
            JSONObject jSONObject = new JSONObject(value);
            String strOptString = jSONObject.optString("typeflag");
            if (C23252g.f85773z.equals(strOptString)) {
                if (jSONObject.optInt("continue", 0) != 1) {
                    getActivity().onBackPressed();
                    return;
                }
                if (this.f75349w) {
                    m81059ub();
                    this.f75349w = false;
                } else {
                    m81108pc();
                    m81085Wb();
                }
                m81106ob();
                return;
            }
            if (C23252g.f85744A.equals(strOptString)) {
                int iOptInt = jSONObject.optInt("continue", 0);
                int iOptInt2 = jSONObject.optInt("errorBack", 0);
                int iOptInt3 = jSONObject.optInt("errorBackTime", 0);
                String strOptString2 = jSONObject.optString("errorBackPoint");
                m81106ob();
                if (iOptInt2 == 1) {
                    m81091ab(iOptInt3, strOptString2);
                    m81085Wb();
                    return;
                } else if (iOptInt != 1) {
                    getActivity().onBackPressed();
                    return;
                } else {
                    m81108pc();
                    m81085Wb();
                    return;
                }
            }
            if (C23252g.f85745B.equals(strOptString)) {
                int iOptInt4 = jSONObject.optInt("status", 0);
                if (getActivity() instanceof CoursePlayerWithNoteActivity) {
                    if (iOptInt4 == 0) {
                        ((CoursePlayerWithNoteActivity) getActivity()).m81189t5();
                        return;
                    } else {
                        ((CoursePlayerWithNoteActivity) getActivity()).m81190u5();
                        return;
                    }
                }
                return;
            }
            if (!(getContext() instanceof InterfaceC8100a) || message == null) {
                return;
            }
            ComponentCallbacks2 componentCallbacks2PreviousActivity = ((InterfaceC8100a) getContext()).previousActivity();
            if (componentCallbacks2PreviousActivity instanceof InterfaceC8100a) {
                ((InterfaceC8100a) componentCallbacks2PreviousActivity).sendMessage(14720, message);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: nc */
    public void m81105nc(TestItem testItem) {
        this.f75322M = testItem;
        testItem.setFinished(true);
        this.f75335i.m81512W(this.f75322M);
        this.f75335i.m81515Z();
    }

    /* renamed from: oc */
    public void m81107oc() {
        this.f75331e.mo81229a();
        m81005Wa();
    }

    /* renamed from: pc */
    public void m81108pc() {
        this.f75335i.m81515Z();
        Iterator<TestItem> it = this.f75335i.m81499J().iterator();
        while (true) {
            if (!it.hasNext()) {
                this.f75335i.m81519m();
                this.f75331e.mo81235j(false);
                m81001Ua();
                break;
            } else {
                TestItem next = it.next();
                if (next != null && !next.isFinished()) {
                    this.f75335i.m81512W(next);
                    if (C33960f.m137137m(next.getUrl())) {
                        m80967Gb(next);
                        break;
                    }
                }
            }
        }
        if (this.f75348v.getVideoAutoPlay() == 1 && this.f75335i.m81525s()) {
            m80976Ka();
        }
    }

    /* renamed from: qb */
    public final void m81109qb() {
        if (this.f75331e == null) {
            return;
        }
        DanmuHelper.m81337l(getContext()).m81350u(false);
        this.f75331e.m81242p3(false, true);
        this.f75331e.setShowDanmu(this.f75348v.getDanmu() == 1);
        this.f75331e.m81237l3(false);
        DanmuHelper.m81337l(getContext()).m81349t(this.f75348v);
        DanmuHelper.m81337l(getContext()).m81342m(getContext(), this.f75331e.getDanmuManager(), new C20500y0());
        DanmuHelper.m81337l(getContext()).m81352w(new C20502z0());
        this.f75331e.setDanmuListener(new C20448a());
    }

    /* renamed from: rb */
    public final void m81110rb() {
        m81083Ub(AbstractC35199a.f133013a, null);
        m80980Lb();
        m80977Kb();
    }

    /* renamed from: sb */
    public final void m81111sb(View view) {
        View viewFindViewById = view.findViewById(C8207R.id.shot_view);
        this.f75314E = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f75315F = (TextView) this.f75314E.findViewById(C8207R.id.close);
        this.f75316G = (TextView) this.f75314E.findViewById(C8207R.id.tv_insert);
        this.f75317H = (ShapeableImageView) this.f75314E.findViewById(C8207R.id.image);
    }

    /* renamed from: vb */
    public final void m81112vb(Uri uri) {
        this.f75316G.setOnClickListener(new ViewOnClickListenerC20498x0(uri));
    }

    /* renamed from: wb */
    public final boolean m81113wb(TestItem item) {
        return Objects.equals(TestItem.STYLE.ANNOTATION.name(), item.getStyle()) && item.getFp() == 0;
    }

    /* renamed from: xb */
    public final boolean m81114xb() {
        CourseVideo courseVideo = this.f75348v;
        return courseVideo != null && "1".equals(courseVideo.getChapterVideoTranslate());
    }

    /* renamed from: yb */
    public final void m81115yb() {
        if (this.f75348v.getDanmu() != 1) {
            return;
        }
        C20550a.m81363d().m81366f(0L, this.f75320K);
        C20550a.m81363d().m81367g(new C20451b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Jb */
    public void m80974Jb(VideoLineBean lineBean) {
        this.f75331e.m81250v3(m80963Fa(lineBean), CacheConfig.oneTimeCache(), this.f75335i.m81527u().getTitle());
        this.f75331e.mo102327n0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ka */
    public void m80976Ka() {
        if (getActivity() instanceof CoursePlayerWithNoteActivity) {
            if (((CoursePlayerWithNoteActivity) getActivity()).m81175V5()) {
                C6518a.m23606k(getContext(), getString(C8207R.string.course_player_auto_play_next)).m23623s();
                this.f75335i.m81518l();
            } else {
                ((CoursePlayerWithNoteActivity) getActivity()).m81194y5(new C20483q());
            }
        }
    }

    /* renamed from: Na */
    private void m80984Na() {
        if (C33960f.m137136l(getContext().getApplicationContext())) {
            this.f75335i.m81501L().observe(getViewLifecycleOwner(), new C20477n());
            m80954Ab();
        } else {
            m81072Cb();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Pa */
    public void m80988Pa(int progress) {
        C6335d.m22919d().m23008u().mo22905d(m81099fb(), "dot_drag_" + m81030kb());
        m80992Ra(CommiteProgressType.TYPE_DRAG.ordinal(), progress, this.f75347u);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ra */
    public void m80992Ra(int type, int progress, int startDragTime) {
        C6335d.m22919d().m23008u().mo22905d(m81099fb(), "dot_commitProgresscourse player   type:" + type + "      progress:" + progress + m81030kb());
        this.f75335i.m81508S(getContext().getApplicationContext(), progress, type, startDragTime, this.f75339m, this, new C20485r(type, progress, startDragTime)).observe(getViewLifecycleOwner(), new C20487s());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ta */
    public void m80998Ta(CourseDotRes result) throws Resources.NotFoundException {
        long rollbackPoint;
        C6335d.m22919d().m23008u().mo22905d(m81099fb(), "dot_commit_finish_" + C40262a.m163454g(result) + m81030kb());
        if (result.getResult() == 0) {
            if (!this.f75331e.m102307L()) {
                m81107oc();
            }
            String reportUrl = result.getReportUrl();
            this.f75331e.getLoadingContainer().setVisibility(0);
            this.f75331e.getStartButton().setVisibility(8);
            this.f75331e.getLoadingView().setVisibility(0);
            this.f75331e.getLoadingContainer().setOnClickListener(new ViewOnClickListenerC20497x());
            if (C33960f.m137137m(reportUrl)) {
                m81025ic(reportUrl);
                C6335d.m22919d().m23008u().mo22905d(m81100gb(), "dot_finish_error_" + m81030kb());
                return;
            }
            return;
        }
        if (result.getResult() == 203) {
            if (result.isRollbackStatus() && result.getRollbackPoint() >= 0) {
                CourseVideoPlayer courseVideoPlayer = this.f75331e;
                if (result.getRollbackPoint() == 0) {
                    rollbackPoint = 1;
                } else {
                    rollbackPoint = result.getRollbackPoint() * 1000;
                }
                courseVideoPlayer.m102320c0(rollbackPoint);
            }
            this.f75331e.getLoadingContainer().setVisibility(8);
            this.f75331e.getLoadingView().setVisibility(8);
            C20537a c20537a = new C20537a();
            c20537a.m81327d(this.f75342p);
            c20537a.m81326c(C40262a.m163454g(result));
            EventBus.getDefault().post(c20537a);
            C6335d.m22919d().m23008u().mo22905d(m81099fb(), "dot_finish_success_" + m81030kb());
            return;
        }
        if (result.getResult() == 1) {
            this.f75331e.getLoadingContainer().setVisibility(8);
            this.f75331e.getLoadingView().setVisibility(8);
            C20537a c20537a2 = new C20537a();
            c20537a2.m81327d(this.f75342p);
            c20537a2.m81326c(C40262a.m163454g(result));
            EventBus.getDefault().post(c20537a2);
            C6335d.m22919d().m23008u().mo22905d(m81099fb(), "dot_finish_success_" + m81030kb());
        }
    }

    /* renamed from: Tb */
    private void m80999Tb() {
        String str;
        String str2;
        ClassCastScreenManager classCastScreenManagerM101093h = ClassCastScreenManager.m101093h();
        if (classCastScreenManagerM101093h.m101129m() == 1) {
            List<VideoLineBean> videoLines = this.f75335i.m81527u().getVideoLines();
            String lineUrl = "";
            if (videoLines == null) {
                str = "";
                str2 = str;
            } else {
                String lineUrl2 = "";
                String lineUrl3 = lineUrl2;
                for (VideoLineBean videoLineBean : videoLines) {
                    if (videoLineBean.getResolution() == 1) {
                        lineUrl3 = videoLineBean.getLineUrl();
                    } else if (videoLineBean.getResolution() == 2) {
                        lineUrl2 = videoLineBean.getLineUrl();
                    } else if (videoLineBean.getResolution() == 3) {
                        lineUrl = videoLineBean.getLineUrl();
                    }
                }
                str = lineUrl2;
                str2 = lineUrl3;
            }
            if (videoLines != null && !videoLines.isEmpty()) {
                classCastScreenManagerM101093h.m101115T(getActivity(), videoLines.get(0).getLineUrl(), lineUrl, str, str2, this.f75335i.m81527u().getTitle());
            }
            getActivity().onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ua */
    public void m81001Ua() {
        C6335d.m22919d().m23008u().mo22905d(m81099fb(), "dot_resume_" + m81030kb());
        m80990Qa(CommiteProgressType.TYPE_START.ordinal(), 0);
        if (this.f75335i.m81516j(this.f75335i.m81527u(), this.f75339m)) {
            m81031kc();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Va */
    public void m81003Va() {
        C6335d.m22919d().m23008u().mo22905d(m81099fb(), "dot_start_" + m81030kb());
        m80992Ra(CommiteProgressType.TYPE_START.ordinal(), (int) this.f75331e.getSeekOnStart(), 0);
        CourseVideo courseVideoM81527u = this.f75335i.m81527u();
        C6335d.m22919d().m23008u().mo22905d(m81099fb(), "dot_url_" + courseVideoM81527u.getReportUrl() + "_from_" + this.f75339m + m81030kb());
        if (this.f75335i.m81516j(courseVideoM81527u, this.f75339m)) {
            C6335d.m22919d().m23008u().mo22905d(m81099fb(), "dot_delay_msg_" + m81030kb());
            m81031kc();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Wa */
    public void m81005Wa() {
        C6335d.m22919d().m23008u().mo22905d(m81099fb(), "dot_pause_" + m81030kb());
        m80990Qa(CommiteProgressType.TYPE_PAUSE.ordinal(), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ac */
    public void m81011ac(TestItem test) {
        if (test.getErrorBack() == 1) {
            CustomerDialog customerDialog = new CustomerDialog(getActivity());
            customerDialog.setCanceledOnTouchOutside(false);
            customerDialog.m24858C(getResources().getString(C8207R.string.answer_error_tip));
            customerDialog.m24866K(getResources().getString(C8207R.string.ok_button), new DialogInterfaceOnClickListenerC20482p0(test));
            customerDialog.show();
        }
    }

    /* renamed from: ic */
    private void m81025ic(String url) throws Resources.NotFoundException {
        String string = getResources().getString(C8207R.string.please_check_network);
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        if (this.f75324O >= this.f75325P) {
            customerDialog.m24865J(C8207R.string.positive, new DialogInterfaceOnClickListenerC20499y());
            string = "网络错误，请检查网络设置";
        } else {
            customerDialog.m24867L(C8207R.string.retry, new DialogInterfaceOnClickListenerC20501z(url));
            customerDialog.m24862G(C8207R.string.back, new DialogInterfaceOnClickListenerC20449a0());
        }
        customerDialog.m24858C(string);
        customerDialog.setCancelable(false);
        customerDialog.show();
    }

    private void initView(View view) {
        m81111sb(view);
        this.f75331e = (CourseVideoPlayer) view.findViewById(C8207R.id.cvPlayer);
        this.f75332f = m81016eb();
        C40351b c40351b = new C40351b();
        c40351b.m163891e(false, true, true, new DanmuSetting());
        ViewOnClickListenerC20471k viewOnClickListenerC20471k = null;
        c40351b.m163901j(4000).m163866J(true).m163909p(true).m163877U(true).m163872P(false).m163868L(false).m163864H(true).m163892e0(new C20456c1(this, viewOnClickListenerC20471k)).m163898h0(new C20453b1(this, viewOnClickListenerC20471k)).m163897h(this.f75321L).m163889d(this.f75331e, CacheConfig.oneTimeCache());
        this.f75331e.setOnTouchSurfaceListener(this.f75327R);
        this.f75331e.setWifiDialogClickListener(this.f75328S);
        if (this.f75331e.getBackButton() != null) {
            this.f75331e.getBackButton().setFocusable(true);
            this.f75331e.getBackButton().setContentDescription(getResources().getString(C8207R.string.accessibility_back_content_description));
            this.f75331e.getBackButton().setOnClickListener(new ViewOnClickListenerC20471k());
        }
        this.f75331e.m102276i1(650, 500);
        if (this.f75331e.getWriteNoteButton() != null) {
            this.f75331e.getWriteNoteButton().setContentDescription(getResources().getString(C8207R.string.accessibility_write_note_content_description));
            this.f75331e.getWriteNoteButton().setOnClickListener(new ViewOnClickListenerC20493v());
        }
        this.f75331e.getShotScreenButton().setContentDescription(getResources().getString(C8207R.string.accessibility_shot_image_content_description));
        this.f75331e.getShotScreenButton().setOnClickListener(new ViewOnClickListenerC20495w());
        this.f75331e.setMoreView(m81024ib());
        this.f75331e.setOnLineSync(new C20486r0());
    }

    /* renamed from: j9 */
    public static /* synthetic */ void m81026j9(CoursePlayerFragment coursePlayerFragment, Result result) {
        coursePlayerFragment.getClass();
        if (result == null) {
            return;
        }
        coursePlayerFragment.m81101hc(result.getData());
        coursePlayerFragment.f75331e.setDefaultSubTitles((String) result.getData());
        coursePlayerFragment.f75331e.m102262V0((String) result.getData());
    }

    /* renamed from: k9 */
    public static /* synthetic */ void m81028k9(CoursePlayerFragment coursePlayerFragment, Bitmap bitmap, C38875b c38875b) {
        coursePlayerFragment.getClass();
        if (c38875b.f141759b) {
            coursePlayerFragment.m81095cc(bitmap, C33617e.m135919n(coursePlayerFragment.getContext(), bitmap));
            C6518a.m23606k(coursePlayerFragment.getContext(), coursePlayerFragment.getString(C8207R.string.shot_image_save)).m23623s();
        } else if (c38875b.f141760c) {
            C6518a.m23605j(coursePlayerFragment.getContext(), C8207R.string.public_permission_external_storage_failed).m23623s();
            coursePlayerFragment.getActivity().onBackPressed();
        } else {
            C6518a.m23605j(coursePlayerFragment.getContext(), C8207R.string.public_permission_external_storage_failed).m23623s();
            coursePlayerFragment.getActivity().onBackPressed();
        }
    }

    /* renamed from: kc */
    private void m81031kc() {
        C20334a.m80572d().m80574e(this.f75335i.m81494E());
        C20334a.m80572d().m80576g(new C20460e0());
    }

    /* renamed from: lb */
    private void m81034lb() {
        Object objM47321d = C12265d.m47318b().m47321d("CoursePlayer");
        C12265d.m47318b().m47320c("CoursePlayer");
        if (objM47321d == null) {
            getActivity().onBackPressed();
            return;
        }
        CoursePlayerData coursePlayerData = (CoursePlayerData) objM47321d;
        String videoJson = coursePlayerData.getVideoJson();
        String videoTitle = coursePlayerData.getVideoTitle();
        this.f75339m = coursePlayerData.getComeFrom();
        this.f75335i.m81505P(videoJson, videoTitle).observe(getViewLifecycleOwner(), new C20469j(videoJson));
        this.f75342p = videoJson;
    }

    /* renamed from: m9 */
    public static /* synthetic */ void m81036m9(CoursePlayerFragment coursePlayerFragment, LanguageData languageData) {
        coursePlayerFragment.getClass();
        if (languageData != null && languageData.getData() != null && !languageData.getData().isEmpty()) {
            Iterator<LanguageItem> it = languageData.getData().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                LanguageItem next = it.next();
                if ("zh".equals(next.getLang())) {
                    coursePlayerFragment.f75323N.mo80796c(coursePlayerFragment.f75319J.getRvSubtitle(), next);
                    break;
                }
            }
            if (coursePlayerFragment.f75323N.m102656a() == null) {
                coursePlayerFragment.f75323N.mo80796c(coursePlayerFragment.f75319J.getRvSubtitle(), languageData.getData().get(0));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: qc */
    public void m81049qc() {
        m81092bb();
        if (getActivity() != null) {
            ((CoursePlayerWithNoteActivity) getActivity()).m81187m6();
        }
    }

    /* renamed from: Db */
    public void m81073Db(String msg) throws Resources.NotFoundException {
        m81107oc();
        this.f75318I = false;
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.setCancelable(false);
        customerDialog.setTitle(R.string.dialog_alert_title);
        if (C33960f.m137127c(msg)) {
            msg = getResources().getString(C8207R.string.page_only_one_client);
        }
        customerDialog.m24858C(msg);
        customerDialog.m24867L(C8207R.string.f26861ok, new DialogInterfaceOnClickListenerC20464g0());
        customerDialog.show();
    }

    /* renamed from: Ea */
    public final void m81074Ea() {
        if (getActivity() != null) {
            ((CoursePlayerWithNoteActivity) getActivity()).m81167J5();
            ((CoursePlayerWithNoteActivity) getActivity()).m81166I5();
        }
        this.f75318I = false;
        m81092bb();
    }

    /* renamed from: Eb */
    public final void m81075Eb(CourseVideo mCourseVideo, String mComeFrom, File file) {
        if (getActivity() == null) {
            return;
        }
        ((CoursePlayerWithNoteActivity) getActivity()).m81185j6(mCourseVideo, mComeFrom, Uri.fromFile(file));
    }

    /* renamed from: Hb */
    public void m81077Hb() {
        m81107oc();
        m80996Sb();
    }

    /* renamed from: Oa */
    public void m81079Oa() {
        C6335d.m22919d().m23008u().mo22905d(m81099fb(), "dot_playing_" + m81030kb());
        CourseVideoPlayer courseVideoPlayer = this.f75331e;
        if (courseVideoPlayer != null && courseVideoPlayer.m102308M()) {
            C6335d.m22919d().m23008u().mo22905d(m81099fb(), "dot_delay_msg_" + m81030kb());
            m80990Qa(CommiteProgressType.TYPE_PLAYING.ordinal(), 0);
        }
    }

    /* renamed from: Ob */
    public final void m81080Ob() {
        if (getActivity() instanceof CoursePlayerWithNoteActivity) {
            ((CoursePlayerWithNoteActivity) getActivity()).m81168K5();
        }
    }

    /* renamed from: Wb */
    public void m81085Wb() {
        if (!((CoursePlayerWithNoteActivity) getActivity()).m81175V5()) {
            this.f75318I = true;
        }
    }

    /* renamed from: bc */
    public final void m81093bc() {
        m81092bb();
        if (getActivity() != null) {
            this.f75331e.m102527N2(new C20476m0());
        }
    }

    /* renamed from: cc */
    public final void m81095cc(Bitmap bitmap, Uri uri) {
        if (getActivity() instanceof CoursePlayerWithNoteActivity) {
            if (((CoursePlayerWithNoteActivity) getActivity()).m81175V5()) {
                this.f75314E.setVisibility(0);
                this.f75317H.setImageBitmap(bitmap);
                this.f75315F.setOnClickListener(new ViewOnClickListenerC20494v0());
                m81112vb(uri);
                this.f75311B.postDelayed(new RunnableC20496w0(), 3000L);
                return;
            }
            ((CoursePlayerWithNoteActivity) getActivity()).m81173T5(uri);
        }
    }

    @Subscribe
    public void closeTestView(String value) {
        if (C33960f.m137137m(value)) {
            m81104nb(null, value);
        }
    }

    /* renamed from: db */
    public long m81096db() {
        CourseVideoPlayer courseVideoPlayer;
        if (isAdded() && (courseVideoPlayer = this.f75331e) != null) {
            return courseVideoPlayer.getCurrentPosition();
        }
        return 0L;
    }

    /* renamed from: dc */
    public final void m81097dc() {
        m81092bb();
        if (getActivity() != null) {
            ((CoursePlayerWithNoteActivity) getActivity()).m81186k6(this.f75348v, this.f75339m);
        }
    }

    /* renamed from: ob */
    public final void m81106ob() {
        if (getActivity() instanceof CoursePlayerWithNoteActivity) {
            ((CoursePlayerWithNoteActivity) getActivity()).m81168K5();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        EventBus.getDefault().register(this);
        this.f75335i = (CourseViewModel) new ViewModelProvider(getActivity()).get(CourseViewModel.class);
        this.f75345s = getArguments().getString("webPageId");
        this.f75313D = (PlayerNoteMarkData) getArguments().getParcelable("markData");
        if (getActivity() instanceof InterfaceC8100a) {
            ((InterfaceC8100a) getActivity()).addMessageReceiver(this.f75330U);
        }
        PlayerNoteMarkData playerNoteMarkData = this.f75313D;
        if (playerNoteMarkData == null) {
            m81034lb();
        } else {
            this.f75339m = playerNoteMarkData.getComeFrom();
            this.f75335i.m81490A(this.f75313D);
        }
        m81110rb();
        m81035lc();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        FaceCollectManager.m46881Z().m46941m0(requestCode, resultCode, data);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.layout_course_video_player_fragment, container, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        if (DanmuHelper.m81337l(getContext()) != null) {
            DanmuHelper.m81337l(getContext()).m81345p();
        }
        FaceCollectManager.m46881Z().m46942n0();
        FaceCollectManager.m46881Z().m46918O();
        C12177a.m46962e().m46963c();
        C20334a.m80572d().m80573c();
        this.f75335i.m81524r(this.f75340n);
        CourseVideoPlayer courseVideoPlayer = this.f75331e;
        if (courseVideoPlayer != null) {
            courseVideoPlayer.mo81228Z();
            this.f75331e.setVideoAllCallBack(null);
        }
        super.onDestroy();
        C39271f.m159822n().m159830u();
        if (this.f75336j != null) {
            getActivity().unregisterReceiver(this.f75336j);
        }
        if (this.f75337k != null) {
            LocalBroadcastManager.getInstance(getActivity()).unregisterReceiver(this.f75337k);
        }
        this.f75311B = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        if ((getActivity() instanceof InterfaceC8100a) && this.f75330U != null) {
            ((InterfaceC8100a) getActivity()).removeMessageReceiver(this.f75330U);
        }
        EventBus.getDefault().unregister(this);
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        C20334a.m80572d().m80573c();
        C6335d.m22919d().m23008u().mo22905d(m81099fb(), "activity_on_pause_" + m81030kb());
        if (this.f75331e != null) {
            m81077Hb();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        if (this.f75348v != null) {
            C6335d.m22919d().m23008u().mo22905d(m81099fb(), "activity_on_resume_" + m81030kb());
        }
        if (C26117w.m106852d(ChapterDetailActivity.f21979P, this.f75339m)) {
            C39271f.m159822n().m159828s(this.f75326Q);
            if (this.f75331e != null) {
                m81031kc();
            }
        }
        if (this.f75318I) {
            m81108pc();
        }
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        initView(view);
    }
}
