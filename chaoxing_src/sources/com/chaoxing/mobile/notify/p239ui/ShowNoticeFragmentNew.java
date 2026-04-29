package com.chaoxing.mobile.notify.p239ui;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.AbsListView;
import android.widget.AbsoluteLayout;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.net.MailTo;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.loader.app.LoaderManager;
import androidx.webkit.WebSettingsCompat;
import ax.C2815a;
import bi.C2979d;
import bi.C2982g;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.media.audioplayer.Audio;
import com.chaoxing.android.media.audioplayer.CxAudioPlayer;
import com.chaoxing.android.media.audioplayer.InterfaceC6376m;
import com.chaoxing.android.media.audioplayer.p210ui.C6414o;
import com.chaoxing.android.media.audioplayer.p210ui.InterfaceC6418t;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.libhtmleditor.bean.OpenImage;
import com.chaoxing.libhtmleditor.manager.C7694k;
import com.chaoxing.libhtmleditor.p215ui.C7988k0;
import com.chaoxing.libhtmleditor.p215ui.C7997n0;
import com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.app.C8115p;
import com.chaoxing.library.app.InterfaceC8103d;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.library.helper.C8163b;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseFragment2;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttChatCourse;
import com.chaoxing.mobile.attachment.model.AttChatGroup;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.manager.C8698c2;
import com.chaoxing.mobile.chat.manager.C8784t2;
import com.chaoxing.mobile.chat.manager.C8814z2;
import com.chaoxing.mobile.chat.util.C10025l;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.course.bean.CourseInfo;
import com.chaoxing.mobile.course.persistence.C11559b;
import com.chaoxing.mobile.course.persistence.C11575f;
import com.chaoxing.mobile.editor.bean.PlayVoiceAttachment;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.fanya.C12273g;
import com.chaoxing.mobile.fanya.C12274h;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.ForwardHeader;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.InterfaceC14165e;
import com.chaoxing.mobile.group.OperationAuth;
import com.chaoxing.mobile.group.PraiseResult;
import com.chaoxing.mobile.group.PraiseUser;
import com.chaoxing.mobile.group.ReplyPosition;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.TopicReply;
import com.chaoxing.mobile.group.TopicReplyOrder;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.group.dao.C14146h;
import com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment;
import com.chaoxing.mobile.group.p230ui.GroupReportActivity;
import com.chaoxing.mobile.group.p230ui.TopicImageViewerActivity;
import com.chaoxing.mobile.group.p230ui.ViewTopicReplyListFooter;
import com.chaoxing.mobile.group.widget.TopicListView;
import com.chaoxing.mobile.live.C16694s1;
import com.chaoxing.mobile.live.LiveStatus;
import com.chaoxing.mobile.mobileoa.schedule.C17267s;
import com.chaoxing.mobile.note.C17351f;
import com.chaoxing.mobile.note.NoteImage;
import com.chaoxing.mobile.note.manager.C17377s;
import com.chaoxing.mobile.note.p238ui.C18548p;
import com.chaoxing.mobile.note.widget.NoteDetailHeaderView;
import com.chaoxing.mobile.note.widget.NoteDetailWebView;
import com.chaoxing.mobile.notify.C19065e;
import com.chaoxing.mobile.notify.C19068h;
import com.chaoxing.mobile.notify.C19070j;
import com.chaoxing.mobile.notify.C19073m;
import com.chaoxing.mobile.notify.IssuingArray;
import com.chaoxing.mobile.notify.NoticeInfo;
import com.chaoxing.mobile.notify.NoticeReplyTopResult;
import com.chaoxing.mobile.notify.bean.ButtonInfo;
import com.chaoxing.mobile.notify.bean.NoticeDetailsPersonnel;
import com.chaoxing.mobile.notify.bean.NoticeOperInfo;
import com.chaoxing.mobile.notify.bean.NoticePersonnelInfo;
import com.chaoxing.mobile.notify.bean.NoticePraiseOperInfo;
import com.chaoxing.mobile.notify.bean.NoticeReadResult;
import com.chaoxing.mobile.notify.bean.NoticeSendAuthInfo;
import com.chaoxing.mobile.notify.p239ui.ShowNoticeFragmentNew;
import com.chaoxing.mobile.notify.viewmodel.NoticeViewModel;
import com.chaoxing.mobile.notify.widget.FloatScreenNoticeView;
import com.chaoxing.mobile.notify.widget.ViewNoticeBody;
import com.chaoxing.mobile.notify.widget.ViewOnClickListenerC19729e;
import com.chaoxing.mobile.player.attachment.C20402p;
import com.chaoxing.mobile.resource.C21593y;
import com.chaoxing.mobile.resource.ResNotice;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.flower.C21127j;
import com.chaoxing.mobile.settings.C22002o;
import com.chaoxing.mobile.study.bean.ServiceAppConfig;
import com.chaoxing.mobile.util.C22765e0;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.mobile.util.C22799v0;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.CommonReceiver;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.chaoxing.study.contacts.p267ui.ValidateFriendActivity;
import com.chaoxing.study.mine.C24702w;
import com.chaoxing.study.screencast.ClassCastScreenManager;
import com.chaoxing.study.screencast.view.ScreenCastController;
import com.chaoxing.webkit.WebLink;
import com.chaoxing.webkit.layer.AttDomHelper;
import com.chaoxing.webkit.layer.bean.AttDOMRect;
import com.chaoxing.webkit.layer.bean.AttDom;
import com.chaoxing.webkit.layer.data.VideoData;
import com.chaoxing.webkit.layer.video.C25087b;
import com.chaoxing.webkit.layer.view.AttDomView;
import com.chaoxing.webkit.layer.view.AttVideoDomView;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.common.PreviewConfig;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.p294to.TMsg;
import com.fanzhou.util.C26115u;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.PullToRefreshListView;
import com.google.gson.Gson;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import cu.C32300a;
import de.C32518b;
import eu.C32903a;
import fj.InterfaceC33090c;
import ga.C33328b;
import hk.C33659h;
import hk.C33660i;
import hk.C33661j;
import hk.C33665n;
import hk.C33666o;
import hk.C33668q;
import ie.C33960f;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kw.C37267a;
import md.AbstractC37734d;
import ne.C37911g;
import ne.C37923s;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p051bu.C3025h;
import p1063wv.C41243d;
import p509d9.InterfaceC32467c;
import p658ik.C33982d;
import p658ik.C33984f;
import p658ik.C33986h;
import p664iw.C34976l;
import p664iw.C34979o;
import p688jk.C35157c;
import p688jk.C35158d;
import p961t9.C40262a;
import p968ts.C40349c;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import p995up.C40551a;
import tg.C40302u;
import tg.C40303v;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ShowNoticeFragmentNew extends BaseFragment2 implements InterfaceC32467c, View.OnClickListener, InterfaceC8028x1, BaseReplyEditorFragment.InterfaceC14603t, C7694k.a, NoteDetailWebView.InterfaceC18856b {

    /* renamed from: i2 */
    public static final String f71619i2 = "ShowNoticeFragmentNew";

    /* renamed from: j2 */
    public static final int f71620j2 = 65281;

    /* renamed from: k2 */
    public static final int f71621k2 = 65446;

    /* renamed from: l2 */
    public static final int f71622l2 = 65285;

    /* renamed from: m2 */
    public static final int f71623m2 = 65286;

    /* renamed from: n2 */
    public static final int f71624n2 = 65287;

    /* renamed from: o2 */
    public static final int f71625o2 = 16;

    /* renamed from: p2 */
    public static final int f71626p2 = 17;

    /* renamed from: q2 */
    public static final int f71627q2 = 18;

    /* renamed from: r2 */
    public static final int f71628r2 = 886;

    /* renamed from: s2 */
    public static final int f71629s2 = 10;

    /* renamed from: A */
    public int f71630A;

    /* renamed from: A1 */
    public TextView f71631A1;

    /* renamed from: B */
    public TopicReplyOrder f71632B;

    /* renamed from: B1 */
    public int f71633B1;

    /* renamed from: C */
    public TextView f71634C;

    /* renamed from: C0 */
    public String f71635C0;

    /* renamed from: D */
    public boolean f71637D;

    /* renamed from: D1 */
    public C7694k f71638D1;

    /* renamed from: E */
    public TopicReply f71639E;

    /* renamed from: F */
    public View f71641F;

    /* renamed from: F1 */
    public C18548p f71642F1;

    /* renamed from: G1 */
    public C17377s f71644G1;

    /* renamed from: H */
    public View f71645H;

    /* renamed from: I */
    public TextView f71647I;

    /* renamed from: J */
    public Button f71649J;

    /* renamed from: K */
    public TextView f71651K;

    /* renamed from: K1 */
    public int f71652K1;

    /* renamed from: L */
    public Button f71653L;

    /* renamed from: L1 */
    public int f71654L1;

    /* renamed from: M */
    public ImageView f71655M;

    /* renamed from: M1 */
    public int f71656M1;

    /* renamed from: N */
    public C14146h f71657N;

    /* renamed from: N1 */
    public int f71658N1;

    /* renamed from: O */
    public String f71659O;

    /* renamed from: O1 */
    public NoticeSendAuthInfo f71660O1;

    /* renamed from: P */
    public long f71661P;

    /* renamed from: P0 */
    public ViewOnClickListenerC19729e f71662P0;

    /* renamed from: Q */
    public ViewGroup f71664Q;

    /* renamed from: Q1 */
    public int f71665Q1;

    /* renamed from: R */
    public ImageView f71666R;

    /* renamed from: R1 */
    public String f71667R1;

    /* renamed from: S */
    public boolean f71668S;

    /* renamed from: S1 */
    public TextView f71669S1;

    /* renamed from: T */
    public C8784t2 f71670T;

    /* renamed from: T1 */
    public View f71671T1;

    /* renamed from: U */
    public C16694s1 f71672U;

    /* renamed from: V0 */
    public LinearLayout f71675V0;

    /* renamed from: W */
    public Activity f71677W;

    /* renamed from: W0 */
    public LinearLayout f71678W0;

    /* renamed from: W1 */
    public AttDomHelper f71679W1;

    /* renamed from: X0 */
    public LinearLayout f71681X0;

    /* renamed from: Y0 */
    public String f71684Y0;

    /* renamed from: Z0 */
    public int f71687Z0;

    /* renamed from: Z1 */
    public C21127j f71688Z1;

    /* renamed from: a1 */
    public int f71690a1;

    /* renamed from: b0 */
    public Button f71692b0;

    /* renamed from: b1 */
    public TextView f71693b1;

    /* renamed from: c1 */
    public C8698c2 f71696c1;

    /* renamed from: d1 */
    public Course f71698d1;

    /* renamed from: e1 */
    public ChatCourseInfo f71700e1;

    /* renamed from: g1 */
    public boolean f71704g1;

    /* renamed from: h1 */
    public C33659h f71706h1;

    /* renamed from: i */
    public TextView f71708i;

    /* renamed from: i1 */
    public C33660i f71709i1;

    /* renamed from: j */
    public TextView f71710j;

    /* renamed from: j1 */
    public C33661j f71711j1;

    /* renamed from: k */
    public TextView f71712k;

    /* renamed from: k1 */
    public C19073m f71713k1;

    /* renamed from: l */
    public TextView f71714l;

    /* renamed from: l1 */
    public ScreenCastController f71715l1;

    /* renamed from: m */
    public TextView f71716m;

    /* renamed from: m1 */
    public LoaderManager f71717m1;

    /* renamed from: n */
    public NoticeInfo f71718n;

    /* renamed from: n1 */
    public NoticeViewModel f71719n1;

    /* renamed from: o */
    public int f71720o;

    /* renamed from: o1 */
    public NoteDetailWebView f71721o1;

    /* renamed from: p */
    public String f71722p;

    /* renamed from: p1 */
    public C7988k0 f71723p1;

    /* renamed from: q */
    public String f71724q;

    /* renamed from: q1 */
    public PopupWindow f71725q1;

    /* renamed from: r */
    public Bundle f71726r;

    /* renamed from: r1 */
    public long f71727r1;

    /* renamed from: s */
    public TopicListView f71728s;

    /* renamed from: s1 */
    public boolean f71729s1;

    /* renamed from: t */
    public ViewTopicReplyListFooter f71730t;

    /* renamed from: t1 */
    public boolean f71731t1;

    /* renamed from: u1 */
    public boolean f71733u1;

    /* renamed from: v */
    public ShowNoticeAdapter f71734v;

    /* renamed from: v1 */
    public ViewNoticeBody f71735v1;

    /* renamed from: w */
    public View f71736w;

    /* renamed from: w1 */
    public NoteDetailHeaderView f71737w1;

    /* renamed from: x */
    public View f71738x;

    /* renamed from: x1 */
    public NoticeReplyEditorFragment f71739x1;

    /* renamed from: y */
    public TopicReply f71740y;

    /* renamed from: y1 */
    public View f71741y1;

    /* renamed from: z */
    public int f71742z;

    /* renamed from: z1 */
    public View f71743z1;

    /* renamed from: u */
    public List<TopicReply> f71732u = new ArrayList();

    /* renamed from: G */
    public boolean f71643G = false;

    /* renamed from: V */
    public C19573z0 f71674V = new C19573z0();

    /* renamed from: X */
    public boolean f71680X = false;

    /* renamed from: Y */
    public boolean f71683Y = false;

    /* renamed from: Z */
    public boolean f71686Z = false;

    /* renamed from: a0 */
    public ExecutorService f71689a0 = Executors.newSingleThreadExecutor();

    /* renamed from: c0 */
    public Intent f71695c0 = new Intent();

    /* renamed from: f1 */
    public boolean f71702f1 = true;

    /* renamed from: C1 */
    public String f71636C1 = null;

    /* renamed from: E1 */
    public Handler f71640E1 = new Handler();

    /* renamed from: H1 */
    public String f71646H1 = "notice_reply";

    /* renamed from: I1 */
    public String f71648I1 = "";

    /* renamed from: J1 */
    public int f71650J1 = 1;

    /* renamed from: P1 */
    public boolean f71663P1 = false;

    /* renamed from: U1 */
    public final InterfaceC6376m f71673U1 = new C19565v0();

    /* renamed from: V1 */
    public final InterfaceC6418t f71676V1 = new C19567w0();

    /* renamed from: X1 */
    public AttDomView.InterfaceC25090c f71682X1 = new C19546m();

    /* renamed from: Y1 */
    public AttVideoDomView.InterfaceC25094c f71685Y1 = new C19548n();

    /* renamed from: a2 */
    public View.OnClickListener f71691a2 = new ViewOnClickListenerC19566w();

    /* renamed from: b2 */
    public ViewNoticeBody.InterfaceC19698n f71694b2 = new C19529d0();

    /* renamed from: c2 */
    public boolean f71697c2 = false;

    /* renamed from: d2 */
    public int f71699d2 = 0;

    /* renamed from: e2 */
    public C8162a.d f71701e2 = new C19541j0();

    /* renamed from: f2 */
    public FloatScreenNoticeView f71703f2 = null;

    /* renamed from: g2 */
    public final String f71705g2 = UUID.randomUUID().toString();

    /* renamed from: h2 */
    public InterfaceC8103d f71707h2 = new C19545l0();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$a */
    public class C19522a implements C21593y.m {
        public C19522a() {
        }

        @Override // com.chaoxing.mobile.resource.C21593y.m
        /* renamed from: a */
        public void mo44122a(Result result) {
            if (ShowNoticeFragmentNew.this.isAdded()) {
                C6518a.m23606k(ShowNoticeFragmentNew.this.getActivity(), result.getMessage()).m23623s();
                ShowNoticeFragmentNew.this.m77218yd();
            }
        }

        @Override // com.chaoxing.mobile.resource.C21593y.m
        public void onStart() {
            ShowNoticeFragmentNew.this.f71714l.setEnabled(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$a0 */
    public class C19523a0 implements Observer<C32518b<TData<PraiseResult>>> {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f71745a;

        /* renamed from: b */
        public final /* synthetic */ String f71746b;

        public C19523a0(final TopicReply val$reply, final String val$isPraise) {
            this.f71745a = val$reply;
            this.f71746b = val$isPraise;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<PraiseResult>> response) {
            if (response.m132376g()) {
                TData<PraiseResult> tData = response.f125855c;
                if (tData == null || tData.getResult() != 1) {
                    ShowNoticeFragmentNew showNoticeFragmentNew = ShowNoticeFragmentNew.this;
                    showNoticeFragmentNew.m77299vd(1, showNoticeFragmentNew.f71720o, this.f71745a.getId(), this.f71746b);
                    return;
                }
                return;
            }
            if (response.m132373d()) {
                ShowNoticeFragmentNew showNoticeFragmentNew2 = ShowNoticeFragmentNew.this;
                showNoticeFragmentNew2.m77299vd(1, showNoticeFragmentNew2.f71720o, this.f71745a.getId(), this.f71746b);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$b */
    public class C19524b implements ViewOnClickListenerC19729e.a {
        public C19524b() {
        }

        @Override // com.chaoxing.mobile.notify.widget.ViewOnClickListenerC19729e.a
        /* renamed from: b */
        public void mo77307b() {
            ShowNoticeFragmentNew.this.m77263Yd();
        }

        @Override // com.chaoxing.mobile.notify.widget.ViewOnClickListenerC19729e.a
        /* renamed from: c */
        public void mo77308c() {
            ShowNoticeFragmentNew.this.m77260Wd();
        }

        @Override // com.chaoxing.mobile.notify.widget.ViewOnClickListenerC19729e.a
        /* renamed from: d */
        public void mo77309d() {
            ShowNoticeFragmentNew.this.m77261Xd();
        }

        @Override // com.chaoxing.mobile.notify.widget.ViewOnClickListenerC19729e.a
        /* renamed from: a */
        public void mo77306a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$b0 */
    public class C19525b0 extends C2815a<ArrayList<AlbumItem>> {
        public C19525b0() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$c */
    public class C19526c implements Observer<C32518b<TData<NoticeDetailsPersonnel>>> {
        public C19526c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<NoticeDetailsPersonnel>> response) {
            NoticeDetailsPersonnel data;
            TData<NoticeDetailsPersonnel> tData;
            if (response.m132375f()) {
                return;
            }
            if (response.m132376g() && (tData = response.f125855c) != null && tData.getResult() == 1) {
                data = tData.getData();
            } else {
                data = null;
            }
            if (data == null) {
                ShowNoticeFragmentNew.this.m77225Bc();
                return;
            }
            SelPersonInfo selPersonInfo = new SelPersonInfo();
            SelPersonInfo selPersonInfo2 = new SelPersonInfo();
            ShowNoticeFragmentNew.this.m77235Ic(selPersonInfo, data);
            if (!C26117w.m106867s(ShowNoticeFragmentNew.this.f71718n.getIssuingDeptId())) {
                ShowNoticeFragmentNew.this.m77265ac(selPersonInfo);
            }
            ShowNoticeFragmentNew.this.m77234Hc(selPersonInfo2, data);
            ShowNoticeFragmentNew.this.m77227Cc(selPersonInfo, selPersonInfo2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$c0 */
    public class C19527c0 extends C2815a<List<String>> {
        public C19527c0() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$d */
    public class C19528d implements Observer<C32518b<TData<NoticeDetailsPersonnel>>> {
        public C19528d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<NoticeDetailsPersonnel>> response) {
            NoticeDetailsPersonnel data;
            TData<NoticeDetailsPersonnel> tData;
            if (response.m132375f()) {
                return;
            }
            if (response.m132376g() && (tData = response.f125855c) != null && tData.getResult() == 1) {
                data = tData.getData();
            } else {
                data = null;
            }
            if (data == null) {
                ShowNoticeFragmentNew.this.m77304zc();
                return;
            }
            SelPersonInfo selPersonInfo = new SelPersonInfo();
            SelPersonInfo selPersonInfo2 = new SelPersonInfo();
            ShowNoticeFragmentNew.this.m77235Ic(selPersonInfo, data);
            if (!C26117w.m106867s(ShowNoticeFragmentNew.this.f71718n.getIssuingDeptId())) {
                ShowNoticeFragmentNew.this.m77265ac(selPersonInfo);
            }
            ShowNoticeFragmentNew.this.m77234Hc(selPersonInfo2, data);
            ShowNoticeFragmentNew.this.m77223Ac(selPersonInfo, selPersonInfo2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$d0 */
    public class C19529d0 implements ViewNoticeBody.InterfaceC19698n {
        public C19529d0() {
        }

        @Override // com.chaoxing.mobile.notify.widget.ViewNoticeBody.InterfaceC19698n
        /* renamed from: a */
        public void mo77312a() {
            ShowNoticeFragmentNew.this.m77272ee();
        }

        @Override // com.chaoxing.mobile.notify.widget.ViewNoticeBody.InterfaceC19698n
        /* renamed from: b */
        public void mo77313b() throws NumberFormatException {
            ShowNoticeFragmentNew.this.m77194rd();
        }

        @Override // com.chaoxing.mobile.notify.widget.ViewNoticeBody.InterfaceC19698n
        /* renamed from: c */
        public void mo77314c() {
            ShowNoticeFragmentNew.this.m77146ce();
        }

        @Override // com.chaoxing.mobile.notify.widget.ViewNoticeBody.InterfaceC19698n
        /* renamed from: d */
        public void mo77315d() {
            ShowNoticeFragmentNew.this.m77124Wc();
        }

        @Override // com.chaoxing.mobile.notify.widget.ViewNoticeBody.InterfaceC19698n
        /* renamed from: e */
        public void mo77316e() {
            ShowNoticeFragmentNew.this.m77283kc(null);
        }

        @Override // com.chaoxing.mobile.notify.widget.ViewNoticeBody.InterfaceC19698n
        /* renamed from: f */
        public void mo77317f() {
            ShowNoticeFragmentNew.this.m77259Vd();
        }

        @Override // com.chaoxing.mobile.notify.widget.ViewNoticeBody.InterfaceC19698n
        /* renamed from: g */
        public void mo77318g() {
            ShowNoticeFragmentNew.this.m77297ud();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$e */
    public class C19530e implements Observer<NoticeInfo> {
        public C19530e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable NoticeInfo noticeInfo) throws NumberFormatException {
            if (noticeInfo != null) {
                ShowNoticeFragmentNew.this.m77236Id(noticeInfo, true);
            }
            ShowNoticeFragmentNew.this.m77264Zc(noticeInfo == null ? 0L : noticeInfo.getUpdateTime());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$e0 */
    public class DialogInterfaceOnClickListenerC19531e0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC19531e0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ShowNoticeFragmentNew.this.m77296td();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$f */
    public class C19532f implements Observer<C32518b<TMsg<NoticeInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ long f71756a;

        public C19532f(final long val$updateTime) {
            this.f71756a = val$updateTime;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TMsg<NoticeInfo>> response) throws InterruptedException, NumberFormatException {
            if (response.m132376g()) {
                ShowNoticeFragmentNew.this.f71736w.setVisibility(8);
                TMsg<NoticeInfo> tMsg = response.f125855c;
                if (tMsg != null) {
                    if (tMsg.getResult() == 1) {
                        NoticeInfo msg = tMsg.getMsg();
                        if (msg != null) {
                            C35157c.m139515a(ShowNoticeFragmentNew.this.f71677W.getApplicationContext(), "===loadNoticeBody===" + msg.getId() + "---" + msg.getIsread());
                            if (ShowNoticeFragmentNew.this.f71720o == 0) {
                                ShowNoticeFragmentNew.this.f71720o = msg.getId();
                                ShowNoticeFragmentNew.this.m77128Xc();
                                C19070j.m75056c().m75057a(ShowNoticeFragmentNew.this.f71720o + "");
                                C22775j0.m91371j(ShowNoticeFragmentNew.this.f71677W, "noticeId_s", ShowNoticeFragmentNew.this.f71720o + "");
                            }
                            C22775j0.m91371j(ShowNoticeFragmentNew.this.f71677W, "noticeUUID_s", msg.getUuid());
                            C22775j0.m91371j(ShowNoticeFragmentNew.this.f71677W, "idCode_s", ShowNoticeFragmentNew.this.f71722p);
                            ShowNoticeFragmentNew.this.m77279id(msg, 1);
                            ShowNoticeFragmentNew.this.m77242Ld(msg);
                            msg.setImgStr(C40262a.m163454g(msg.getImgs()));
                            msg.setToNameStr(C40262a.m163454g(msg.getToNames()));
                            msg.setReplyStr(C40262a.m163454g(msg.getReply()));
                            msg.setSendTag(ShowNoticeFragmentNew.this.f71690a1);
                            if (this.f71756a == msg.getUpdateTime() && ShowNoticeFragmentNew.this.f71718n != null) {
                                msg.setContent(ShowNoticeFragmentNew.this.f71718n.getContent());
                                msg.setRtf_content(ShowNoticeFragmentNew.this.f71718n.getRtf_content());
                            }
                            if (ShowNoticeFragmentNew.this.f71706h1.m136132m(msg)) {
                                NoticeInfo noticeInfoM136093E = ShowNoticeFragmentNew.this.f71706h1.m136093E(msg);
                                if (noticeInfoM136093E != null) {
                                    if (!C26117w.m106852d(noticeInfoM136093E.getCreaterName(), msg.getCreaterName())) {
                                        ShowNoticeFragmentNew.this.f71713k1.m75090I(msg);
                                    }
                                    msg.setReadStatus(noticeInfoM136093E.getReadStatus());
                                    msg.setLogo(noticeInfoM136093E.getLogo());
                                    msg.setFolderId(noticeInfoM136093E.getFolderId());
                                    msg.setFoldTag(noticeInfoM136093E.getFoldTag());
                                }
                                ShowNoticeFragmentNew.this.f71706h1.m136144s0(msg, AccountManager.m97946E().m97969F().getPuid());
                            }
                            ShowNoticeFragmentNew.this.m77236Id(msg, false);
                        }
                    } else if (tMsg.getResult() == -1) {
                        NoticeInfo noticeInfoM136092D = ShowNoticeFragmentNew.this.f71706h1.m136092D(ShowNoticeFragmentNew.this.f71720o, ShowNoticeFragmentNew.this.f71690a1);
                        if (noticeInfoM136092D != null) {
                            ShowNoticeFragmentNew.this.m77274fe(noticeInfoM136092D);
                            EventBus.getDefault().post(new C33982d(noticeInfoM136092D, 1));
                            ShowNoticeFragmentNew.this.f71706h1.delete(ShowNoticeFragmentNew.this.f71720o + "");
                        }
                        ShowNoticeFragmentNew.this.m77286ld(tMsg.getErrorMsg());
                    } else {
                        String errorMsg = tMsg.getErrorMsg();
                        if (C26117w.m106865q(errorMsg)) {
                            errorMsg = ShowNoticeFragmentNew.this.f71659O + "内容加载失败了";
                        }
                        ShowNoticeFragmentNew.this.m77286ld(errorMsg);
                    }
                } else {
                    return;
                }
            } else if (response.m132373d()) {
                ShowNoticeFragmentNew.this.f71736w.setVisibility(8);
            }
            if (response.m132376g() || response.m132373d()) {
                if (ShowNoticeFragmentNew.this.f71680X) {
                    ShowNoticeFragmentNew.this.f71683Y = true;
                    if (ShowNoticeFragmentNew.this.f71718n == null) {
                        return;
                    }
                    if (ShowNoticeFragmentNew.this.f71718n.getSourceType() == 4000 || ShowNoticeFragmentNew.this.f71686Z || ShowNoticeFragmentNew.this.f71718n.getSourceType() == 4001 || ShowNoticeFragmentNew.this.f71718n.getSourceType() == 4002) {
                        ShowNoticeFragmentNew.this.f71680X = false;
                        ShowNoticeFragmentNew.this.f71683Y = false;
                        ShowNoticeFragmentNew.this.f71686Z = false;
                    }
                }
                ShowNoticeFragmentNew.this.f71728s.m107125i();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$f0 */
    public class C19533f0 implements Observer<C32518b<TData<NoticeInfo>>> {
        public C19533f0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<NoticeInfo>> response) {
            if (response.m132376g()) {
                ShowNoticeFragmentNew.this.f71736w.setVisibility(8);
                TData<NoticeInfo> tData = response.f125855c;
                if (tData != null) {
                    if (tData.getResult() == 1) {
                        NoticeInfo data = tData.getData();
                        ShowNoticeFragmentNew.this.f71718n.setStatus(1);
                        if (data != null && !TextUtils.isEmpty(data.getLogo())) {
                            ShowNoticeFragmentNew.this.f71718n.setLogo(data.getLogo());
                        }
                        ShowNoticeFragmentNew.this.f71706h1.m136144s0(ShowNoticeFragmentNew.this.f71718n, AccountManager.m97946E().m97969F().getPuid());
                        Intent intent = new Intent();
                        C12265d.m47318b().m47322e("notice", C22765e0.m91329a(ShowNoticeFragmentNew.this.f71718n));
                        ShowNoticeFragmentNew.this.f71677W.setResult(-1, intent);
                        ShowNoticeFragmentNew.this.f71677W.finish();
                        C6518a.m23606k(ShowNoticeFragmentNew.this.f71677W, tData.getMsg()).m23623s();
                        return;
                    }
                    C6518a.m23606k(ShowNoticeFragmentNew.this.f71677W, tData.getErrorMsg()).m23623s();
                    return;
                }
                return;
            }
            if (response.m132373d()) {
                ShowNoticeFragmentNew.this.f71736w.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$g */
    public class C19534g implements ScreenCastController.InterfaceC24791e {

        /* renamed from: a */
        public final /* synthetic */ ClassCastScreenManager f71759a;

        /* renamed from: b */
        public final /* synthetic */ NoticeInfo f71760b;

        @Override // com.chaoxing.study.screencast.view.ScreenCastController.InterfaceC24791e
        /* renamed from: a */
        public void mo25892a(int clickMode) {
            if (clickMode == 2) {
                C40349c.m163836b().m163841g(1);
            } else {
                C40349c.m163836b().m163841g(0);
            }
        }

        @Override // com.chaoxing.study.screencast.view.ScreenCastController.InterfaceC24791e
        /* renamed from: c */
        public void mo25893c(int clickMode) {
            if (clickMode == 2) {
                C40349c.m163836b().m163841g(2);
            } else {
                C40349c.m163836b().m163841g(0);
            }
        }

        public C19534g(final ClassCastScreenManager val$manager, final NoticeInfo val$noticeInfo) {
            this.f71759a = val$manager;
            this.f71760b = val$noticeInfo;
        }

        @Override // com.chaoxing.study.screencast.view.ScreenCastController.InterfaceC24791e
        /* renamed from: d */
        public void mo25894d(int clickMode) {
            C40349c.m163836b().m163841g(0);
            this.f71759a.m101101F(this.f71760b.getIdCode(), 0, clickMode);
        }

        @Override // com.chaoxing.study.screencast.view.ScreenCastController.InterfaceC24791e
        /* renamed from: e */
        public void mo25895e(int clickMode) {
            C40349c.m163836b().m163841g(0);
            this.f71759a.m101101F(this.f71760b.getIdCode(), 1, clickMode);
        }

        @Override // com.chaoxing.study.screencast.view.ScreenCastController.InterfaceC24791e
        /* renamed from: t */
        public void mo25896t() {
            C40349c.m163836b().m163841g(0);
            this.f71759a.m101101F(this.f71760b.getIdCode(), -1, 2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$g0 */
    public class C19535g0 implements AbsListView.OnScrollListener {
        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
            if (scrollState == 1) {
                C6414o.m23258P();
            }
            if (scrollState != 0) {
                if (ShowNoticeFragmentNew.this.f71725q1 == null || !ShowNoticeFragmentNew.this.f71725q1.isShowing()) {
                    return;
                }
                ShowNoticeFragmentNew.this.f71725q1.dismiss();
                return;
            }
            if (ShowNoticeFragmentNew.this.f71728s.getFirstVisiblePosition() >= 50) {
                ShowNoticeFragmentNew.this.f71666R.setVisibility(0);
            } else {
                ShowNoticeFragmentNew.this.f71666R.setVisibility(8);
            }
            if (view.getLastVisiblePosition() == view.getCount() - 1 && ShowNoticeFragmentNew.this.f71730t.getState() == 0 && ShowNoticeFragmentNew.this.f71730t.m61079f()) {
                ShowNoticeFragmentNew.this.f71730t.m61081h();
            }
        }

        public C19535g0() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
            View childAt;
            ShowNoticeFragmentNew.this.f71727r1 = System.currentTimeMillis();
            ShowNoticeFragmentNew.this.f71729s1 = false;
            if (firstVisibleItem + visibleItemCount == totalItemCount && (childAt = ShowNoticeFragmentNew.this.f71728s.getChildAt(ShowNoticeFragmentNew.this.f71728s.getChildCount() - 1)) != null && childAt.getBottom() == ShowNoticeFragmentNew.this.f71728s.getHeight()) {
                ShowNoticeFragmentNew.this.f71729s1 = true;
            }
            ShowNoticeFragmentNew.this.m77057Cd();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$h */
    public class C19536h implements Observer<C32518b<DataModel<CourseInfo>>> {
        public C19536h() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<DataModel<CourseInfo>> apiResponse) {
            DataModel<CourseInfo> dataModel;
            if (apiResponse.m132376g() && (dataModel = apiResponse.f125855c) != null) {
                ShowNoticeFragmentNew.this.m77071Gc(dataModel.getData());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$h0 */
    public class C19537h0 implements InterfaceC14165e {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$h0$a */
        public class a implements Observer<C32518b<TData<NoticeReplyTopResult>>> {

            /* renamed from: a */
            public final /* synthetic */ TopicReply f71765a;

            public a(final TopicReply val$reply) {
                this.f71765a = val$reply;
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(@Nullable C32518b<TData<NoticeReplyTopResult>> response) {
                ShowNoticeFragmentNew.this.m77237Jc(response, this.f71765a);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$h0$b */
        public class b implements Observer<C32518b<TData<NoticeReplyTopResult>>> {

            /* renamed from: a */
            public final /* synthetic */ TopicReply f71767a;

            public b(final TopicReply val$reply) {
                this.f71767a = val$reply;
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(@Nullable C32518b<TData<NoticeReplyTopResult>> response) {
                ShowNoticeFragmentNew.this.m77237Jc(response, this.f71767a);
            }
        }

        public C19537h0() {
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: S */
        public View mo54566S() {
            if (!ShowNoticeFragmentNew.this.isAdded() || ShowNoticeFragmentNew.this.getView() == null) {
                return null;
            }
            return ShowNoticeFragmentNew.this.getView().getRootView();
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: a */
        public void mo54567a(TopicReply reply, int position) {
            ShowNoticeFragmentNew.this.m77178nd(reply, position);
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: b */
        public void mo54568b(TopicReply reply) {
            ShowNoticeFragmentNew.this.m77226Bd("noticeReply", reply.getId(), "", ShowNoticeFragmentNew.this.m77301xc(reply));
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: d */
        public void mo54570d(TopicReply reply) {
            ShowNoticeFragmentNew.this.m77280jc(reply);
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: e */
        public void mo54571e(TopicReply reply) {
            ShowNoticeFragmentNew.this.m77141bc(reply.getCreater_id() + "", false);
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: f */
        public void mo54572f(TopicReply reply) {
            ShowNoticeFragmentNew.this.m77190qd(reply);
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: h */
        public void mo54574h(TopicReply reply) {
            ShowNoticeFragmentNew.this.m77174md(reply);
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: j */
        public void mo54576j(TopicReply reply) {
            if (reply != null) {
                reply.setExpend(true);
            }
            ShowNoticeFragmentNew.this.f71734v.notifyDataSetChanged();
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: l */
        public void mo54578l(String userId, String puid) {
            ShowNoticeFragmentNew.this.m77239Kc();
            ShowNoticeFragmentNew.this.m77291pd(userId, puid);
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: o */
        public void mo54581o(TopicReply editReply, long parentReplyId) {
            ShowNoticeFragmentNew.this.m77285lc(editReply, parentReplyId);
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: q */
        public void mo54583q(TopicReply editReply, long parentId, int position) {
            ShowNoticeFragmentNew.this.m77287mc(editReply, parentId, position);
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: p */
        public void mo54582p(TopicReply reply) {
            if (CommonUtils.isFastClick()) {
                return;
            }
            ShowNoticeFragmentNew.this.f71736w.setVisibility(0);
            ShowNoticeFragmentNew.this.f71639E = reply;
            if (reply.getTop() == 1) {
                ShowNoticeFragmentNew.this.f71719n1.m77456I(reply.getId() + "").observe(ShowNoticeFragmentNew.this.getViewLifecycleOwner(), new a(reply));
                return;
            }
            ShowNoticeFragmentNew.this.f71719n1.m77458K(reply.getId() + "").observe(ShowNoticeFragmentNew.this.getViewLifecycleOwner(), new b(reply));
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: F */
        public void mo54565F(PopupWindow popupWindow) {
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: k */
        public void mo54577k(TopicReply reply) {
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: m */
        public void mo54579m(TopicReply reply) {
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: n */
        public void mo54580n(TopicReply reply) {
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: r */
        public void mo54584r() {
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: c */
        public void mo54569c(TopicReply editReply, TopicReply parentReply) {
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: g */
        public void mo54573g(TopicReply reply, int postion) {
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: i */
        public void mo54575i(TopicReply editReply, TopicReply parentReply, int position) {
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: s */
        public void mo54585s(int position, TopicReply item, boolean isSelect) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$i */
    public class ViewTreeObserverOnPreDrawListenerC19538i implements ViewTreeObserver.OnPreDrawListener {
        public ViewTreeObserverOnPreDrawListenerC19538i() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            int lineCount = ShowNoticeFragmentNew.this.f71693b1.getLineCount();
            C6335d.m22919d().m23008u().mo22909i(ShowNoticeFragmentNew.f71619i2, " lineCount== " + lineCount);
            ShowNoticeFragmentNew.this.f71693b1.setTextSize(2, lineCount >= 2 ? 14.0f : 18.0f);
            ShowNoticeFragmentNew.this.f71693b1.getViewTreeObserver().removeOnPreDrawListener(this);
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$i0 */
    public class C19539i0 implements Observer<C32518b<TData<NoticeDetailsPersonnel>>> {

        /* renamed from: a */
        public final /* synthetic */ String f71770a;

        public C19539i0(final String val$focusPosition) {
            this.f71770a = val$focusPosition;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<NoticeDetailsPersonnel>> response) {
            NoticeDetailsPersonnel data;
            TData<NoticeDetailsPersonnel> tData;
            if (response.m132375f()) {
                return;
            }
            if (response.m132376g() && (tData = response.f125855c) != null && tData.getResult() == 1) {
                data = tData.getData();
            } else {
                data = null;
            }
            if (data == null) {
                ShowNoticeFragmentNew.this.m77276gd(this.f71770a);
                return;
            }
            SelPersonInfo selPersonInfo = new SelPersonInfo();
            SelPersonInfo selPersonInfo2 = new SelPersonInfo();
            ShowNoticeFragmentNew.this.m77235Ic(selPersonInfo, data);
            ShowNoticeFragmentNew.this.m77234Hc(selPersonInfo2, data);
            ShowNoticeFragmentNew.this.m77228Dc(selPersonInfo, selPersonInfo2, this.f71770a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$j */
    public class RunnableC19540j implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC19540j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ShowNoticeFragmentNew.this.m77138ae();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$j0 */
    public class C19541j0 implements C8162a.d {
        @Override // com.chaoxing.library.helper.C8162a.d
        /* renamed from: Y0 */
        public boolean mo31060Y0(Activity activity, boolean visible, int i11) {
            if (visible) {
                ShowNoticeFragmentNew.this.f71715l1.setVisibility(8);
            } else {
                ShowNoticeFragmentNew.this.f71715l1.setVisibility(0);
            }
            return false;
        }

        public C19541j0() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$k */
    public class C19542k implements ViewTopicReplyListFooter.InterfaceC15840c {
        public C19542k() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.ViewTopicReplyListFooter.InterfaceC15840c
        /* renamed from: i */
        public void mo59571i() {
            ShowNoticeFragmentNew.this.m77150dd();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$k0 */
    public class ViewOnClickListenerC19543k0 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f71774a;

        public ViewOnClickListenerC19543k0(final NoticeInfo val$noticeInfo) {
            this.f71774a = val$noticeInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ShowNoticeFragmentNew.this.f71699d2 == 0) {
                ShowNoticeFragmentNew.this.f71699d2 = 1;
                ClassCastScreenManager.m101093h().m101102G(this.f71774a.getIdCode(), ShowNoticeFragmentNew.this.f71699d2);
            } else {
                ShowNoticeFragmentNew.this.f71699d2 = 0;
                ClassCastScreenManager.m101093h().m101102G(this.f71774a.getIdCode(), ShowNoticeFragmentNew.this.f71699d2);
            }
            EventBus.getDefault().post(new C33984f(ShowNoticeFragmentNew.this.f71699d2));
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$l */
    public class C19544l implements Observer<C32518b<TData<NoticeSendAuthInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ ButtonInfo f71776a;

        public C19544l(final ButtonInfo val$buttonInfo) {
            this.f71776a = val$buttonInfo;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<NoticeSendAuthInfo>> c32518b) {
            TData<NoticeSendAuthInfo> tData;
            if (c32518b.m132376g() && (tData = c32518b.f125855c) != null) {
                if (tData.getResult() == 1) {
                    ShowNoticeFragmentNew.this.f71660O1 = tData.getData();
                    if (ShowNoticeFragmentNew.this.f71660O1.getShowEmailRemindSet() == 1 || ShowNoticeFragmentNew.this.f71660O1.getShowSmsRemindSet() == 1 || ShowNoticeFragmentNew.this.f71660O1.getShowVoiceRemindSet() == 1 || ShowNoticeFragmentNew.this.f71660O1.getShowAppRemindSet() == 1 || ShowNoticeFragmentNew.this.f71660O1.getShowWxRemindSet() == 1) {
                        ShowNoticeFragmentNew.this.f71733u1 = true;
                        this.f71776a.setHasUnrad(ShowNoticeFragmentNew.this.m77273fc() ? 1 : 0);
                    }
                    ShowNoticeFragmentNew.this.m77238Jd(this.f71776a);
                    ShowNoticeFragmentNew.this.f71731t1 = true;
                    return;
                }
                C6518a.m23606k(ShowNoticeFragmentNew.this.f71677W, tData.getErrorMsg()).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$l0 */
    public class C19545l0 extends C8115p {
        public C19545l0() {
        }

        @Override // com.chaoxing.library.app.C8115p, com.chaoxing.library.app.InterfaceC8103d
        /* renamed from: a */
        public void mo4564a(Activity activity) {
            if (activity == null || ShowNoticeFragmentNew.this.f71703f2 == null) {
                return;
            }
            ShowNoticeFragmentNew.this.f71703f2.m77506b();
        }

        @Override // com.chaoxing.library.app.C8115p, com.chaoxing.library.app.InterfaceC8103d
        /* renamed from: b */
        public void mo4565b(Activity activity) {
            if (activity == null || ShowNoticeFragmentNew.this.f71703f2 == null) {
                return;
            }
            ShowNoticeFragmentNew.this.f71703f2.m77505a();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$m */
    public class C19546m implements AttDomView.InterfaceC25090c {
        public C19546m() {
        }

        @Override // com.chaoxing.webkit.layer.view.AttDomView.InterfaceC25090c
        /* renamed from: a */
        public void mo59943a(AttDomView attDomView, AttDom attDom) {
            if (ShowNoticeFragmentNew.this.f71723p1 == null || attDom == null) {
                return;
            }
            ShowNoticeFragmentNew.this.f71723p1.m30353y2(attDom.getAttStr(), (int) (C6514d.m23593b(ShowNoticeFragmentNew.this.getContext(), (int) attDom.getDomBounds().getY()) - 2.0f));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$m0 */
    public class C19547m0 extends AbstractC37734d {
        public C19547m0() {
        }

        @Override // md.AbstractC37734d
        /* renamed from: c */
        public void mo29676c(String result) {
            C6335d.m22919d().mo22905d("addRemain", result);
            if (C26117w.m106867s(result)) {
                return;
            }
            C17267s.m66915i(ShowNoticeFragmentNew.this.f71677W, 1, result, new Gson().m107913D(C13449m.m51856q((NoticeInfo) C22765e0.m91329a(ShowNoticeFragmentNew.this.f71718n))));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$n */
    public class C19548n implements AttVideoDomView.InterfaceC25094c {
        public C19548n() {
        }

        /* renamed from: c */
        public static /* synthetic */ void m77327c(C19548n c19548n, Attachment attachment, AttVideoDomView.InterfaceC25094c.a aVar, VideoData videoData) {
            String str;
            c19548n.getClass();
            if (ClassCastScreenManager.m101093h().m101129m() == 1) {
                String hd2 = videoData.getHd();
                String sd2 = videoData.getSd();
                String md2 = videoData.getMd();
                String fileTitle = "";
                if (C33960f.m137127c(hd2)) {
                    if (C33960f.m137127c(sd2)) {
                        if (C33960f.m137127c(md2)) {
                            str = "";
                        } else {
                            str = md2;
                        }
                    } else {
                        str = sd2;
                    }
                } else {
                    str = hd2;
                }
                if (!C33960f.m137127c(str)) {
                    ClassCastScreenManager classCastScreenManagerM101093h = ClassCastScreenManager.m101093h();
                    Context context = ShowNoticeFragmentNew.this.getContext();
                    if (attachment.getAtt_video() != null) {
                        fileTitle = attachment.getAtt_video().getFileTitle();
                    }
                    classCastScreenManagerM101093h.m101115T(context, str, hd2, sd2, md2, fileTitle);
                    return;
                }
                return;
            }
            if (aVar != null) {
                aVar.mo102841a(videoData);
            }
        }

        @Override // com.chaoxing.webkit.layer.view.AttVideoDomView.InterfaceC25094c
        /* renamed from: b */
        public void mo59947b(final Attachment video, final AttVideoDomView.InterfaceC25094c.a callback) {
            C32903a.m133756g().m133761j(video, true).observe(ShowNoticeFragmentNew.this, new Observer() { // from class: com.chaoxing.mobile.notify.ui.i1
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    ShowNoticeFragmentNew.C19548n.m77327c(this.f71924a, video, callback, (VideoData) obj);
                }
            });
        }

        @Override // com.chaoxing.webkit.layer.view.AttVideoDomView.InterfaceC25094c
        /* renamed from: a */
        public void mo59946a(Attachment video) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$n0 */
    public class C19549n0 implements InterfaceC40499d<List<TopicImage>> {

        /* renamed from: a */
        public final /* synthetic */ int f71782a;

        public C19549n0(final int val$pos) {
            this.f71782a = val$pos;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<TopicImage> topicImages) {
            if (topicImages == null || topicImages.isEmpty()) {
                return;
            }
            TopicImageViewerActivity.m60136H5(ShowNoticeFragmentNew.this.getContext(), topicImages, this.f71782a, true);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$o */
    public class C19550o extends C34979o {

        /* renamed from: d */
        public final /* synthetic */ boolean f71784d;

        public C19550o(final boolean val$isPreload) {
            this.f71784d = val$isPreload;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            if (url.startsWith("www.")) {
                url = "http://" + url;
            }
            String scheme = Uri.parse(url).getScheme();
            if (url.startsWith("tel:")) {
                ShowNoticeFragmentNew.this.m77267be(url);
                return true;
            }
            if (url.startsWith(MailTo.MAILTO_SCHEME) || (!"http".equalsIgnoreCase(scheme) && !"https".equalsIgnoreCase(scheme) && !"ftp".equalsIgnoreCase(scheme))) {
                return super.shouldOverrideUrlLoading(view, url);
            }
            C22799v0.m91519a(ShowNoticeFragmentNew.this.f71677W, url);
            return true;
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            super.onPageFinished(view, url);
            if (ShowNoticeFragmentNew.this.f71737w1 != null) {
                ShowNoticeFragmentNew.this.f71737w1.getPreloadWebView().m4664J(true);
            }
            ShowNoticeFragmentNew.this.m77252Rc(true, this.f71784d);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$o0 */
    public class C19551o0 implements InterfaceC40498c<List<TopicImage>> {

        /* renamed from: a */
        public final /* synthetic */ List f71786a;

        public C19551o0(final List val$list_image) {
            this.f71786a = val$list_image;
        }

        /* renamed from: a */
        public List<TopicImage> m77329a() {
            NoteImage noteImageM163669p;
            File file;
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < this.f71786a.size(); i11++) {
                String strReplaceFirst = (String) this.f71786a.get(i11);
                if (strReplaceFirst.startsWith("http")) {
                    String strM98171b = ImageUrlBuilder.m98169l(strReplaceFirst).m98176g().m98171b();
                    if (!C26117w.m106867s(strM98171b)) {
                        noteImageM163669p = C40302u.m163653k(ShowNoticeFragmentNew.this.getActivity()).m163671r(strM98171b);
                    } else {
                        noteImageM163669p = null;
                    }
                    if (noteImageM163669p == null) {
                        noteImageM163669p = new NoteImage();
                        noteImageM163669p.setImgUrl(strReplaceFirst);
                    }
                } else {
                    if (strReplaceFirst.startsWith("file://")) {
                        strReplaceFirst = strReplaceFirst.replaceFirst("file://", "");
                    }
                    noteImageM163669p = C40302u.m163653k(ShowNoticeFragmentNew.this.getActivity()).m163669p(strReplaceFirst);
                    if (noteImageM163669p == null) {
                        noteImageM163669p = new NoteImage();
                        if (strReplaceFirst.startsWith("/")) {
                            noteImageM163669p.setLocalPath(strReplaceFirst);
                        } else {
                            noteImageM163669p.setImgUrl(strReplaceFirst);
                        }
                    }
                }
                TopicImage topicImage = new TopicImage();
                topicImage.setImgUrl(noteImageM163669p.getImgUrl());
                String localPath = noteImageM163669p.getLocalPath();
                if (!TextUtils.isEmpty(localPath)) {
                    file = new File(localPath);
                } else {
                    file = null;
                }
                if (file != null && file.exists()) {
                    topicImage.setLocalPath(localPath);
                } else {
                    topicImage.setLocalPath(null);
                }
                topicImage.setUploadOriginal(noteImageM163669p.isUploadOriginal());
                topicImage.setCode(noteImageM163669p.getCode());
                topicImage.setPosition(i11);
                arrayList.add(topicImage);
            }
            ShowNoticeFragmentNew.this.m77075Hd(arrayList);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayList;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<TopicImage> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<TopicImage> listM77329a = m77329a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM77329a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$p */
    public class C19552p implements ValueCallback<String> {

        /* renamed from: a */
        public final /* synthetic */ boolean f71788a;

        /* renamed from: b */
        public final /* synthetic */ boolean f71789b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$p$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C19552p c19552p = C19552p.this;
                if (c19552p.f71788a) {
                    ShowNoticeFragmentNew.this.m77189qc();
                }
                C19552p c19552p2 = C19552p.this;
                ShowNoticeFragmentNew.this.m77244Md(c19552p2.f71789b);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C19552p(final boolean val$isUpdateContent, final boolean val$isPreload) {
            this.f71788a = val$isUpdateContent;
            this.f71789b = val$isPreload;
        }

        @Override // android.webkit.ValueCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onReceiveValue(String value) {
            ShowNoticeFragmentNew.this.m22178i9().post(new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$p0 */
    public class RunnableC19553p0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC19553p0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ShowNoticeFragmentNew.this.m77297ud();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$q */
    public class C19554q implements C21127j.b {
        public C19554q() {
        }

        @Override // com.chaoxing.mobile.resource.flower.C21127j.b
        /* renamed from: a */
        public void mo26400a() {
            ShowNoticeFragmentNew.this.f71734v.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$q0 */
    public class RunnableC19555q0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Attachment val$attachment;
        final /* synthetic */ int val$y;

        public RunnableC19555q0(final int val$y, final Attachment val$attachment) {
            this.val$y = val$y;
            this.val$attachment = val$attachment;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i11;
            AttChatCourse att_chat_course;
            NBSRunnableInstrumentation.preRunMethod(this);
            int scale = (int) (ShowNoticeFragmentNew.this.f71721o1.getScale() * this.val$y);
            ShowNoticeFragmentNew.this.f71721o1.getLocationOnScreen(new int[2]);
            int iM23592a = (int) ((scale + r1[1]) - C6514d.m23592a(ShowNoticeFragmentNew.this.f71677W, 40.0f));
            if (iM23592a < 0) {
                i11 = 0;
            } else {
                i11 = iM23592a;
            }
            LiveStatus liveStatusMo29564b9 = ShowNoticeFragmentNew.this.mo29564b9(this.val$attachment);
            if (liveStatusMo29564b9 != null && (att_chat_course = this.val$attachment.getAtt_chat_course()) != null) {
                att_chat_course.setLiveStatus(liveStatusMo29564b9);
            }
            if (ShowNoticeFragmentNew.this.f71718n != null) {
                if (C26117w.m106852d(ShowNoticeFragmentNew.this.f71718n.getCreaterPuid() + "", AccountManager.m97946E().m97969F().getPuid())) {
                    C17351f.m67364B(this.val$attachment);
                }
            }
            ShowNoticeFragmentNew showNoticeFragmentNew = ShowNoticeFragmentNew.this;
            showNoticeFragmentNew.f71725q1 = C35158d.m139522g(showNoticeFragmentNew.f71718n, ShowNoticeFragmentNew.this.f71721o1, this.val$attachment, i11, ShowNoticeFragmentNew.this.f71677W, ShowNoticeFragmentNew.this.mo59873W0());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$r */
    public class C19556r implements Observer<C32518b<TData<PraiseResult>>> {

        /* renamed from: a */
        public final /* synthetic */ String f71792a;

        public C19556r(final String val$isPraise) {
            this.f71792a = val$isPraise;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<PraiseResult>> response) {
            if (response.m132376g()) {
                TData<PraiseResult> tData = response.f125855c;
                if (tData == null || tData.getResult() != 1) {
                    ShowNoticeFragmentNew showNoticeFragmentNew = ShowNoticeFragmentNew.this;
                    showNoticeFragmentNew.m77299vd(0, showNoticeFragmentNew.f71720o, 0L, this.f71792a);
                    return;
                }
                return;
            }
            if (response.m132373d()) {
                ShowNoticeFragmentNew showNoticeFragmentNew2 = ShowNoticeFragmentNew.this;
                showNoticeFragmentNew2.m77299vd(0, showNoticeFragmentNew2.f71720o, 0L, this.f71792a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$r0 */
    public class RunnableC19557r0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$html;
        final /* synthetic */ String val$src;
        final /* synthetic */ int val$y;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$r0$a */
        public class a implements InterfaceC33090c {
            public a() {
            }

            @Override // fj.InterfaceC33090c
            /* renamed from: a */
            public void mo29720a() {
                if (ShowNoticeFragmentNew.this.f71723p1 != null) {
                    ShowNoticeFragmentNew.this.f71723p1.m30275Y1();
                }
            }

            @Override // fj.InterfaceC33090c
            /* renamed from: b */
            public void mo29721b() {
            }

            @Override // fj.InterfaceC33090c
            /* renamed from: c */
            public void mo29722c() {
            }

            @Override // fj.InterfaceC33090c
            /* renamed from: d */
            public void mo29723d() {
            }
        }

        public RunnableC19557r0(final int val$y, final String val$html, final String val$src) {
            this.val$y = val$y;
            this.val$html = val$html;
            this.val$src = val$src;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i11;
            NBSRunnableInstrumentation.preRunMethod(this);
            int scale = (int) (ShowNoticeFragmentNew.this.f71721o1.getScale() * this.val$y);
            ShowNoticeFragmentNew.this.f71721o1.getLocationOnScreen(new int[2]);
            int iM23592a = (int) ((scale + r1[1]) - C6514d.m23592a(ShowNoticeFragmentNew.this.f71677W, 40.0f));
            if (iM23592a < 0) {
                i11 = 0;
            } else {
                i11 = iM23592a;
            }
            ShowNoticeFragmentNew showNoticeFragmentNew = ShowNoticeFragmentNew.this;
            showNoticeFragmentNew.f71725q1 = C17351f.m67379o(showNoticeFragmentNew.f71721o1, this.val$html, this.val$src, i11, false, ShowNoticeFragmentNew.this.f71677W, new a());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$s */
    public class C19558s implements Observer<C32518b<TDataList<TopicReply>>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$s$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ int val$index;
            final /* synthetic */ int val$position;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @NBSInstrumented
            /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$s$a$a, reason: collision with other inner class name */
            public class RunnableC42123a implements Runnable {
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                public RunnableC42123a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    a aVar = a.this;
                    ShowNoticeFragmentNew.this.m77271ed(aVar.val$position + 1, aVar.val$index);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }

            public a(final int val$position, final int val$index) {
                this.val$position = val$position;
                this.val$index = val$index;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ShowNoticeFragmentNew.this.f71728s.setSelection(this.val$position + 1);
                ShowNoticeFragmentNew.this.m22178i9().postDelayed(new RunnableC42123a(), 200L);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDataList<TopicReply>> response) {
            if (response.m132376g()) {
                ShowNoticeFragmentNew.this.f71730t.m61080g();
                TDataList<TopicReply> tDataList = response.f125855c;
                if (tDataList == null) {
                    return;
                }
                if (tDataList.getData() == null || tDataList.getResult() != 1) {
                    String errorMsg = tDataList.getErrorMsg();
                    if (C26117w.m106865q(errorMsg)) {
                        errorMsg = "评论加载失败";
                    }
                    C6518a.m23606k(ShowNoticeFragmentNew.this.f71677W, errorMsg).m23623s();
                } else {
                    ShowNoticeFragmentNew.this.f71648I1 = tDataList.getData().getLastValue();
                    ShowNoticeFragmentNew.m77192ra(ShowNoticeFragmentNew.this);
                    ShowNoticeFragmentNew.this.f71652K1 = tDataList.getData().getLastPage();
                    ShowNoticeFragmentNew.this.f71656M1 = tDataList.getData().getAllCount();
                    if (ShowNoticeFragmentNew.this.f71742z == C10883e.f36823G && ShowNoticeFragmentNew.this.f71704g1) {
                        if (ShowNoticeFragmentNew.this.f71658N1 == 0) {
                            ShowNoticeFragmentNew.this.f71734v.m77038l0(8);
                        } else {
                            ShowNoticeFragmentNew.this.f71734v.m77038l0(0);
                        }
                    }
                    ShowNoticeFragmentNew.this.f71704g1 = false;
                    List<TopicReply> list = tDataList.getData().getList();
                    if (list == null || list.isEmpty()) {
                        ShowNoticeFragmentNew.this.f71702f1 = false;
                    } else {
                        if (ShowNoticeFragmentNew.this.f71643G) {
                            ShowNoticeFragmentNew.this.f71643G = false;
                            ShowNoticeFragmentNew.this.f71732u.clear();
                        }
                        if (ShowNoticeFragmentNew.this.f71652K1 == 1) {
                            ShowNoticeFragmentNew.this.f71702f1 = false;
                        } else {
                            ShowNoticeFragmentNew.this.f71702f1 = true;
                        }
                        for (int i11 = 0; i11 < ShowNoticeFragmentNew.this.f71732u.size(); i11++) {
                            TopicReply topicReply = (TopicReply) ShowNoticeFragmentNew.this.f71732u.get(i11);
                            int i12 = 0;
                            while (true) {
                                if (i12 >= list.size()) {
                                    break;
                                }
                                if (topicReply.getId() == list.get(i12).getId()) {
                                    list.remove(i12);
                                    break;
                                }
                                i12++;
                            }
                        }
                        String puid = AccountManager.m97946E().m97969F().getPuid();
                        if (ShowNoticeFragmentNew.this.f71665Q1 == 1 && ShowNoticeFragmentNew.this.f71718n != null) {
                            if (!C26117w.m106852d(puid, ShowNoticeFragmentNew.this.f71718n.getCreaterPuid() + "")) {
                                for (TopicReply topicReply2 : list) {
                                    if (!C26117w.m106852d(puid, topicReply2.getCreaterPuid() + "")) {
                                        list.remove(topicReply2);
                                    }
                                }
                            }
                        }
                        for (TopicReply topicReply3 : list) {
                            String strM74968c = C19065e.m74966a().m74968c(topicReply3.getCreaterPuid() + "");
                            if (!C26117w.m106867s(strM74968c)) {
                                topicReply3.setCreater_name(strM74968c);
                            }
                            if (!C33960f.m137131g(topicReply3.getSecond_data())) {
                                for (TopicReply topicReply4 : topicReply3.getSecond_data()) {
                                    String strM74968c2 = C19065e.m74966a().m74968c(topicReply4.getCreaterPuid() + "");
                                    if (!C26117w.m106867s(strM74968c2)) {
                                        topicReply4.setCreater_name(strM74968c2);
                                    }
                                }
                            }
                        }
                        for (int i13 = 0; i13 < ShowNoticeFragmentNew.this.f71732u.size(); i13++) {
                            TopicReply topicReply5 = (TopicReply) ShowNoticeFragmentNew.this.f71732u.get(i13);
                            String content = topicReply5.getContent();
                            if (!C26117w.m106867s(content)) {
                                topicReply5.setContent(content.trim());
                            }
                        }
                        ShowNoticeFragmentNew.this.m77149dc(list);
                        ShowNoticeFragmentNew.this.f71732u.addAll(list);
                        ShowNoticeFragmentNew.this.m77135Zd();
                        ShowNoticeFragmentNew.this.m77142bd();
                        if (ShowNoticeFragmentNew.this.f71742z == C10883e.f36823G && ShowNoticeFragmentNew.this.f71661P != 0 && ShowNoticeFragmentNew.this.f71732u.size() > 0 && !ShowNoticeFragmentNew.this.f71668S) {
                            ShowNoticeFragmentNew.this.f71668S = true;
                            ShowNoticeFragmentNew showNoticeFragmentNew = ShowNoticeFragmentNew.this;
                            int iM77182oc = showNoticeFragmentNew.m77182oc(showNoticeFragmentNew.f71732u) + 1;
                            int size = (ShowNoticeFragmentNew.this.f71718n.getReply() == null ? 0 : ShowNoticeFragmentNew.this.f71718n.getReply().size()) + iM77182oc + 1;
                            if (size >= 0 && size < ShowNoticeFragmentNew.this.f71728s.getAdapter().getCount()) {
                                ShowNoticeFragmentNew.this.m77165ie(iM77182oc);
                                ShowNoticeFragmentNew.this.m22178i9().postDelayed(new a(size, iM77182oc), 300L);
                            }
                        }
                        ShowNoticeFragmentNew.this.f71734v.notifyDataSetChanged();
                    }
                    if (ShowNoticeFragmentNew.this.f71702f1) {
                        ShowNoticeFragmentNew.this.f71730t.setLoadMoreEnable(true);
                    } else {
                        ShowNoticeFragmentNew.this.f71664Q.setVisibility(8);
                        if (ShowNoticeFragmentNew.this.f71732u.size() >= ShowNoticeFragmentNew.this.f71656M1) {
                            ShowNoticeFragmentNew.this.f71734v.m77038l0(8);
                        }
                        ShowNoticeFragmentNew.this.f71730t.setLoadMoreEnable(false);
                        if (ShowNoticeFragmentNew.this.f71732u.size() == 0) {
                            ShowNoticeFragmentNew.this.f71734v.m77043q0(8);
                            ShowNoticeFragmentNew.this.f71730t.m61082i("");
                            if (ShowNoticeFragmentNew.this.f71718n.getPraise_users() == null || ShowNoticeFragmentNew.this.f71718n.getPraise_users().isEmpty()) {
                                ShowNoticeFragmentNew.this.f71734v.m77040n0(8);
                            }
                        } else {
                            ShowNoticeFragmentNew.this.f71734v.m77040n0(0);
                            if (ShowNoticeFragmentNew.this.f71732u.size() > 1) {
                                ShowNoticeFragmentNew.this.f71734v.m77043q0(0);
                            } else {
                                ShowNoticeFragmentNew.this.f71734v.m77043q0(8);
                            }
                            ShowNoticeFragmentNew.this.m77302xd();
                        }
                    }
                    if (ShowNoticeFragmentNew.this.f71718n.getSourceType() == 1000 && "1".equals(ShowNoticeFragmentNew.this.f71718n.getLetterMode()) && ShowNoticeFragmentNew.this.f71732u.size() == 0) {
                        ShowNoticeFragmentNew.this.f71728s.removeFooterView(ShowNoticeFragmentNew.this.f71730t);
                    }
                }
            } else if (response.m132373d()) {
                ShowNoticeFragmentNew.this.f71730t.m61080g();
            }
            if ((response.m132376g() || response.m132373d()) && ShowNoticeFragmentNew.this.f71680X) {
                ShowNoticeFragmentNew.this.f71686Z = true;
                if (ShowNoticeFragmentNew.this.f71683Y) {
                    ShowNoticeFragmentNew.this.f71680X = false;
                    ShowNoticeFragmentNew.this.f71683Y = false;
                    ShowNoticeFragmentNew.this.f71686Z = false;
                    ShowNoticeFragmentNew.this.f71728s.m107125i();
                }
            }
        }

        public C19558s() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$s0 */
    public class C19559s0 implements Observer<C32518b<TData<ReplyPosition>>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$s0$a */
        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                ShowNoticeFragmentNew.this.m77145cd();
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$s0$b */
        public class b implements View.OnClickListener {
            public b() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                ShowNoticeFragmentNew.this.m77145cd();
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C19559s0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<ReplyPosition>> response) {
            if (response.m132376g()) {
                ShowNoticeFragmentNew.this.f71736w.setVisibility(8);
                TData<ReplyPosition> tData = response.f125855c;
                if (tData != null) {
                    if (tData.getResult() == 1) {
                        ShowNoticeFragmentNew.this.f71704g1 = true;
                        ReplyPosition data = tData.getData();
                        ShowNoticeFragmentNew.this.f71654L1 = data.getRecord();
                        ShowNoticeFragmentNew.this.f71656M1 = data.getAllCount();
                        ShowNoticeFragmentNew.this.f71648I1 = data.getLastValue();
                        ShowNoticeFragmentNew.this.f71658N1 = data.getHasPreviousReply();
                        ShowNoticeFragmentNew.this.m77266ad();
                        ShowNoticeFragmentNew.this.f71732u.clear();
                        ShowNoticeFragmentNew.this.f71738x.setOnClickListener(ShowNoticeFragmentNew.this.f71691a2);
                        return;
                    }
                    String str = "加载失败";
                    if (tData.getResult() == -1) {
                        Bundle bundle = new Bundle();
                        bundle.putBoolean("isDelete", true);
                        bundle.putLong(C33668q.f128739i, ShowNoticeFragmentNew.this.f71661P);
                        bundle.putString(RemoteMessageConst.MSGID, ShowNoticeFragmentNew.this.f71635C0);
                        ShowNoticeFragmentNew.this.f71695c0.putExtras(bundle);
                        String errorMsg = tData.getErrorMsg();
                        if (!C26117w.m106865q(errorMsg)) {
                            str = errorMsg;
                        }
                        C6518a.m23606k(ShowNoticeFragmentNew.this.f71677W, str).m23623s();
                        ShowNoticeFragmentNew.this.f71677W.onBackPressed();
                        return;
                    }
                    ShowNoticeFragmentNew.this.f71738x.setVisibility(0);
                    ShowNoticeFragmentNew.this.f71738x.setOnClickListener(new a());
                    String errorMsg2 = tData.getErrorMsg();
                    if (!C26117w.m106865q(errorMsg2)) {
                        str = errorMsg2;
                    }
                    C6518a.m23606k(ShowNoticeFragmentNew.this.f71677W, str).m23623s();
                    return;
                }
                return;
            }
            if (response.m132373d()) {
                ShowNoticeFragmentNew.this.f71736w.setVisibility(8);
                ShowNoticeFragmentNew.this.f71738x.setVisibility(0);
                ShowNoticeFragmentNew.this.f71738x.setOnClickListener(new b());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$t */
    public class RunnableC19560t implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC19560t() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C26119y.m106919e0(ShowNoticeFragmentNew.this.f71677W)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            if (ShowNoticeFragmentNew.this.f71728s.getChildCount() >= ShowNoticeFragmentNew.this.f71728s.getCount()) {
                ShowNoticeFragmentNew.this.f71730t.setVisibility(8);
            } else {
                ShowNoticeFragmentNew.this.f71730t.setVisibility(0);
                ShowNoticeFragmentNew.this.f71730t.m61082i(ShowNoticeFragmentNew.this.getString(C8207R.string.topiclist_code_thatall));
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$t0 */
    public class RunnableC19561t0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$centerX;
        final /* synthetic */ String val$html;
        final /* synthetic */ int val$y;

        public RunnableC19561t0(final int val$y, final String val$html, final int val$centerX) {
            this.val$y = val$y;
            this.val$html = val$html;
            this.val$centerX = val$centerX;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            int scale = (int) (ShowNoticeFragmentNew.this.f71721o1.getScale() * this.val$y);
            ShowNoticeFragmentNew.this.f71721o1.getLocationOnScreen(new int[2]);
            int iM23592a = (int) ((scale + r1[1]) - C6514d.m23592a(ShowNoticeFragmentNew.this.f71677W, 40.0f));
            if (iM23592a < 0) {
                iM23592a = 0;
            }
            ShowNoticeFragmentNew showNoticeFragmentNew = ShowNoticeFragmentNew.this;
            showNoticeFragmentNew.f71725q1 = C17351f.m67363A(showNoticeFragmentNew.f71721o1, this.val$html, this.val$centerX, iM23592a, ShowNoticeFragmentNew.this.f71677W);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$u */
    public class C19562u implements Observer<C32518b<TData<NoticeReadResult>>> {
        public C19562u() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<NoticeReadResult>> response) {
            if (response.m132373d()) {
                ShowNoticeFragmentNew.this.m77300wd();
                return;
            }
            if (response.m132376g()) {
                TData<NoticeReadResult> tData = response.f125855c;
                if (tData == null || tData.getResult() != 1) {
                    ShowNoticeFragmentNew.this.m77300wd();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$u0 */
    public class RunnableC19563u0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC19563u0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (ShowNoticeFragmentNew.this.f71739x1 != null && ShowNoticeFragmentNew.this.f71739x1.m56366ya() && !ShowNoticeFragmentNew.this.m31661k9()) {
                ShowNoticeFragmentNew.this.f71739x1.onBackPressed();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$v */
    public class C19564v implements PullToRefreshListView.InterfaceC26152c {
        public C19564v() {
        }

        @Override // com.fanzhou.widget.PullToRefreshListView.InterfaceC26152c
        public void onRefresh() {
            ShowNoticeFragmentNew.this.f71702f1 = true;
            ShowNoticeFragmentNew.this.f71648I1 = "";
            ShowNoticeFragmentNew.this.f71650J1 = 1;
            ShowNoticeFragmentNew.this.f71652K1 = 0;
            ShowNoticeFragmentNew.this.f71680X = true;
            ShowNoticeFragmentNew.this.m77262Yc();
            ShowNoticeFragmentNew.this.f71643G = true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$v0 */
    public class C19565v0 implements InterfaceC6376m {
        public C19565v0() {
        }

        @Override // com.chaoxing.android.media.audioplayer.InterfaceC6376m
        /* renamed from: a */
        public void mo23174a(@NonNull CxAudioPlayer player, int index, @NonNull Audio audio, int position, int duration) {
            if (ShowNoticeFragmentNew.this.f71723p1 == null) {
                return;
            }
            Attachment attachment = (Attachment) audio.getObject();
            if (position == duration) {
                ShowNoticeFragmentNew.this.f71723p1.m30222H1(attachment.getCid(), 0L, duration / 1000);
            } else if (position / 1000 != ShowNoticeFragmentNew.this.f71633B1 / 1000) {
                ShowNoticeFragmentNew.this.f71723p1.m30222H1(attachment.getCid(), ShowNoticeFragmentNew.this.f71633B1 / 1000, duration / 1000);
            }
            ShowNoticeFragmentNew.this.f71633B1 = position;
            List<PlayVoiceAttachment> listM156062b = C37923s.m156062b();
            if (listM156062b == null || listM156062b.isEmpty()) {
                return;
            }
            for (PlayVoiceAttachment playVoiceAttachment : listM156062b) {
                Attachment attachment2 = playVoiceAttachment.getAttachment();
                if (C26117w.m106852d(attachment2.getCid(), attachment.getCid())) {
                    ArrayList<Integer> times = playVoiceAttachment.getTimes();
                    if (times == null || times.isEmpty()) {
                        return;
                    }
                    for (int i11 = 0; i11 < times.size(); i11++) {
                        if (times.get(i11).intValue() == position / 1000) {
                            ShowNoticeFragmentNew.this.f71723p1.m30328q1(attachment2.getCid(), i11);
                            return;
                        }
                    }
                    return;
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$w */
    public class ViewOnClickListenerC19566w implements View.OnClickListener {
        public ViewOnClickListenerC19566w() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) throws NumberFormatException {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.btnLeft) {
                ShowNoticeFragmentNew.this.f71677W.onBackPressed();
            } else if (id2 == C8207R.id.viewReload) {
                ShowNoticeFragmentNew.this.f71738x.setVisibility(8);
                ShowNoticeFragmentNew.this.m77262Yc();
            } else if (v11 == ShowNoticeFragmentNew.this.f71649J) {
                ShowNoticeFragmentNew.this.m77194rd();
            } else {
                ShowNoticeFragmentNew showNoticeFragmentNew = ShowNoticeFragmentNew.this;
                if (v11 == showNoticeFragmentNew.f71653L) {
                    showNoticeFragmentNew.m77256Td();
                } else if (v11 == showNoticeFragmentNew.f71647I) {
                    showNoticeFragmentNew.f71641F.setVisibility(8);
                    ShowNoticeFragmentNew.this.m77230Ec(-1);
                } else if (v11 == showNoticeFragmentNew.f71655M) {
                    ShowNoticeFragmentNew.this.m77232Fc(1, -1);
                } else if (v11 == ShowNoticeFragmentNew.this.f71692b0) {
                    ShowNoticeFragmentNew.this.m77232Fc(3, -1);
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$w0 */
    public class C19567w0 implements InterfaceC6418t {
        public C19567w0() {
        }

        @Override // com.chaoxing.android.media.audioplayer.p210ui.InterfaceC6418t
        /* renamed from: a */
        public void mo23312a(C6414o client, int state) {
            ShowNoticeFragmentNew.this.m77158ge();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$x */
    public class RunnableC19568x implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$position;

        public RunnableC19568x(final int val$position) {
            this.val$position = val$position;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ShowNoticeFragmentNew.this.f71728s.smoothScrollToPosition(ShowNoticeFragmentNew.this.f71728s.getHeaderViewsCount() + this.val$position);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$x0 */
    public class C19569x0 implements Observer<C32518b<TData>> {

        /* renamed from: a */
        public final /* synthetic */ String f71804a;

        /* renamed from: b */
        public final /* synthetic */ boolean f71805b;

        public C19569x0(final String val$doCollect, final boolean val$collection) {
            this.f71804a = val$doCollect;
            this.f71805b = val$collection;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TData> tDataApiResponse) {
            if (tDataApiResponse.m132376g()) {
                C6335d.m22919d().m23008u().mo22909i(ShowNoticeFragmentNew.f71619i2, "addOrCancelCollect isSuccessful");
                C6784m.m24779o(ShowNoticeFragmentNew.this.f71736w, false);
                ShowNoticeFragmentNew.this.f71718n.setCollect(this.f71804a);
                ShowNoticeFragmentNew.this.f71718n.setCollectTime(System.currentTimeMillis());
                ShowNoticeFragmentNew.this.m77231Ed(!this.f71805b);
                C33659h.m136085t(ShowNoticeFragmentNew.this.getContext()).m136144s0(ShowNoticeFragmentNew.this.f71718n, AccountManager.m97946E().m97969F().getPuid());
                EventBus.getDefault().post(new C33986h());
            } else if (tDataApiResponse.m132375f()) {
                C6784m.m24779o(ShowNoticeFragmentNew.this.f71736w, true);
            } else if (tDataApiResponse.m132373d()) {
                C6784m.m24779o(ShowNoticeFragmentNew.this.f71736w, false);
                C6335d.m22919d().m23008u().mo22909i(ShowNoticeFragmentNew.f71619i2, "addOrCancelCollect error= " + tDataApiResponse.f125856d);
            }
            ShowNoticeFragmentNew.this.f71716m.setClickable(true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$y */
    public class C19570y implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f71807a;

        public C19570y(final TopicReply val$reply) {
            this.f71807a = val$reply;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> response) {
            if (response.m132376g()) {
                ShowNoticeFragmentNew.this.f71736w.setVisibility(8);
                TData<String> tData = response.f125855c;
                if (tData != null) {
                    if (tData.getResult() == 1) {
                        C6518a.m23606k(ShowNoticeFragmentNew.this.f71677W, tData.getMsg()).m23623s();
                        for (int i11 = 0; i11 < ShowNoticeFragmentNew.this.f71732u.size(); i11++) {
                            TopicReply topicReply = (TopicReply) ShowNoticeFragmentNew.this.f71732u.get(i11);
                            if (topicReply.getId() == this.f71807a.getId()) {
                                ShowNoticeFragmentNew.this.f71732u.remove(i11);
                                if (!ShowNoticeFragmentNew.this.f71702f1) {
                                    ShowNoticeFragmentNew.this.f71730t.setLoadMoreEnable(false);
                                    if (ShowNoticeFragmentNew.this.f71732u.size() == 0) {
                                        ShowNoticeFragmentNew.this.f71734v.m77043q0(8);
                                        ShowNoticeFragmentNew.this.f71730t.m61082i("");
                                        if (ShowNoticeFragmentNew.this.f71718n.getPraise_users() == null || ShowNoticeFragmentNew.this.f71718n.getPraise_users().isEmpty()) {
                                            ShowNoticeFragmentNew.this.f71734v.m77040n0(8);
                                        }
                                    } else {
                                        if (ShowNoticeFragmentNew.this.f71732u.size() > 1) {
                                            ShowNoticeFragmentNew.this.f71734v.m77043q0(0);
                                        } else {
                                            ShowNoticeFragmentNew.this.f71734v.m77043q0(8);
                                        }
                                        ShowNoticeFragmentNew.this.m77302xd();
                                    }
                                } else {
                                    ShowNoticeFragmentNew.this.f71730t.setLoadMoreEnable(true);
                                }
                                ShowNoticeFragmentNew.this.f71734v.notifyDataSetChanged();
                                return;
                            }
                            for (int i12 = 0; topicReply.getSecond_data() != null && i12 < topicReply.getSecond_data().size(); i12++) {
                                if (topicReply.getSecond_data().get(i12).getId() == this.f71807a.getId()) {
                                    topicReply.getSecond_data().remove(i12);
                                    ShowNoticeFragmentNew.this.f71734v.notifyDataSetChanged();
                                    return;
                                }
                            }
                        }
                        return;
                    }
                    String errorMsg = tData.getErrorMsg();
                    if (C26117w.m106865q(errorMsg)) {
                        errorMsg = "抱歉，回复删除失败~~(>_<)~~，请稍后再试";
                    }
                    C6518a.m23606k(ShowNoticeFragmentNew.this.f71677W, errorMsg).m23623s();
                    return;
                }
                return;
            }
            if (response.m132373d()) {
                ShowNoticeFragmentNew.this.f71736w.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$y0 */
    public class ViewOnClickListenerC19571y0 implements View.OnClickListener {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$y0$a */
        public class a implements C21593y.m {
            public a() {
            }

            @Override // com.chaoxing.mobile.resource.C21593y.m
            /* renamed from: a */
            public void mo44122a(Result result) {
                if (ShowNoticeFragmentNew.this.isAdded()) {
                    C6518a.m23606k(ShowNoticeFragmentNew.this.getActivity(), result.getMessage()).m23623s();
                    ShowNoticeFragmentNew.this.m77218yd();
                }
            }

            @Override // com.chaoxing.mobile.resource.C21593y.m
            public void onStart() {
                ShowNoticeFragmentNew.this.f71714l.setEnabled(false);
            }
        }

        public ViewOnClickListenerC19571y0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CommonUtils.isFastClick()) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            ShowNoticeFragmentNew showNoticeFragmentNew = ShowNoticeFragmentNew.this;
            C21593y.m85389o(ShowNoticeFragmentNew.this.getContext(), showNoticeFragmentNew.m77269de(showNoticeFragmentNew.f71718n), new a());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$z */
    public class C19572z implements Comparator<TopicReply> {
        public C19572z() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(TopicReply lhs, TopicReply rhs) {
            if (lhs.getTop() == rhs.getTop()) {
                if (ShowNoticeFragmentNew.this.f71632B.getOrders() == 0) {
                    return Long.compare(lhs.getCreate_time(), rhs.getCreate_time());
                }
                return Long.compare(rhs.getCreate_time(), lhs.getCreate_time());
            }
            return Integer.compare(rhs.getTop(), lhs.getTop());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeFragmentNew$z0 */
    public class C19573z0 implements C16694s1.c {
        public C19573z0() {
        }

        @Override // com.chaoxing.mobile.live.C16694s1.c
        public void onUpdate() {
            ShowNoticeFragmentNew.this.f71734v.notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Wc */
    public void m77124Wc() {
        this.f71702f1 = true;
        this.f71661P = 0L;
        this.f71648I1 = "";
        this.f71650J1 = 1;
        this.f71652K1 = 0;
        this.f71658N1 = 0;
        this.f71732u.clear();
        this.f71734v.notifyDataSetChanged();
        this.f71730t.setLoadMoreEnable(true);
        this.f71730t.m61081h();
        this.f71664Q.setVisibility(8);
        this.f71734v.m77038l0(8);
        this.f71734v.m77042p0(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ce */
    public synchronized void m77146ce() {
        TopicReplyOrder topicReplyOrder = this.f71632B;
        topicReplyOrder.setOrders(topicReplyOrder.getOrders() == 0 ? 1 : 0);
        this.f71734v.m77042p0(false);
        this.f71734v.m77041o0(this.f71632B.getOrders());
        List<TopicReply> list = this.f71732u;
        if (list != null && !list.isEmpty() && !this.f71702f1) {
            m77135Zd();
            this.f71734v.notifyDataSetChanged();
            this.f71734v.m77042p0(true);
            return;
        }
        this.f71732u.clear();
        this.f71702f1 = true;
        this.f71648I1 = "";
        this.f71650J1 = 1;
        this.f71652K1 = 0;
        this.f71734v.notifyDataSetChanged();
        this.f71730t.setLoadMoreEnable(true);
        this.f71730t.m61081h();
        m77241Lc();
        this.f71734v.m77042p0(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ie */
    public void m77165ie(int index) {
        if (index < 1 || index > this.f71732u.size()) {
            return;
        }
        TopicReply topicReply = this.f71732u.get(index - 1);
        List<TopicReply> second_data = topicReply.getSecond_data();
        if (topicReply.getId() == this.f71661P || second_data == null || second_data.size() <= 5) {
            return;
        }
        int i11 = 0;
        while (true) {
            if (i11 >= second_data.size()) {
                i11 = -1;
                break;
            } else if (second_data.get(i11).getId() == this.f71661P) {
                break;
            } else {
                i11++;
            }
        }
        if (i11 >= 5) {
            topicReply.setExpend(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: oc */
    public int m77182oc(List<TopicReply> replyList) {
        for (int i11 = 0; i11 < replyList.size(); i11++) {
            TopicReply topicReply = replyList.get(i11);
            List<TopicReply> second_data = topicReply.getSecond_data();
            if (topicReply.getId() != this.f71661P) {
                if (second_data != null && second_data.size() > 0) {
                    for (int i12 = 0; i12 < second_data.size(); i12++) {
                        if (second_data.get(i12).getId() == this.f71661P) {
                            if (second_data.get(i12) != null && i11 >= 0) {
                                m77178nd(second_data.get(i12), i11 + 1);
                            }
                        }
                    }
                }
            } else if (i11 >= 0) {
                m77178nd(topicReply, i11);
                return i11;
            }
            return i11;
        }
        return -1;
    }

    /* renamed from: Dd */
    public final void m77229Dd(int allowComments) {
        if (allowComments == 1) {
            this.f71655M.setEnabled(false);
            this.f71647I.setEnabled(false);
            this.f71647I.setHint(getString(C8207R.string.message_notice_hint_forbid_comment));
        } else if (allowComments == 0) {
            this.f71655M.setEnabled(true);
            this.f71647I.setEnabled(true);
            this.f71647I.setHint(getString(C8207R.string.topic_review));
        }
    }

    /* renamed from: Ec */
    public final void m77230Ec(int position) {
        m77232Fc(0, position);
    }

    @Override // com.chaoxing.mobile.note.widget.NoteDetailWebView.InterfaceC18856b
    /* renamed from: M0 */
    public boolean mo59851M0() {
        return true;
    }

    /* renamed from: Od */
    public final void m77248Od(ArrayList<NoticePersonnelInfo> infos, SelPersonInfo selPersonInfo) {
        m77250Pd(infos, selPersonInfo, false);
    }

    /* renamed from: ed */
    public final void m77271ed(int position, int index) {
        if (index < 1 || index > this.f71732u.size()) {
            return;
        }
        TopicReply topicReply = this.f71732u.get(index - 1);
        List<TopicReply> second_data = topicReply.getSecond_data();
        if (topicReply.getId() == this.f71661P || second_data == null || this.f71729s1) {
            return;
        }
        if (!topicReply.isExpend() && second_data.size() > 5) {
            second_data = second_data.subList(0, 5);
        }
        int height = (int) ((C6515e.m23596a(this.f71677W).getHeight() - C6515e.m23599d(this.f71677W)) - C6514d.m23592a(this.f71677W, 92.0f));
        int iM23592a = (int) C6514d.m23592a(this.f71677W, 55.0f);
        View view = this.f71728s.getAdapter().getView(position, null, this.f71728s);
        ViewGroup viewGroup = (ViewGroup) view.findViewById(C8207R.id.rlReply);
        viewGroup.measure(0, 0);
        int measuredHeight = iM23592a + viewGroup.getMeasuredHeight();
        ViewGroup viewGroup2 = (ViewGroup) view.findViewById(C8207R.id.llSubReplies);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec((int) (C6515e.m23596a(this.f71677W).getWidth() - C6514d.m23592a(this.f71677W, 80.0f)), Integer.MIN_VALUE);
        for (int i11 = 0; i11 < second_data.size(); i11++) {
            if (second_data.get(i11).getId() == this.f71661P) {
                int i12 = measuredHeight - (height / 2);
                if (i12 <= height) {
                    this.f71728s.scrollListBy(i12);
                    return;
                }
                int i13 = i12 / height;
                int i14 = i13 + 1;
                for (int i15 = 0; i15 < i14; i15++) {
                    if (i15 == i13) {
                        this.f71728s.scrollListBy(i12);
                    } else {
                        this.f71728s.scrollListBy(height);
                        i12 -= height;
                    }
                }
                return;
            }
            View childAt = viewGroup2.getChildAt(i11);
            childAt.measure(iMakeMeasureSpec, 0);
            measuredHeight += childAt.getMeasuredHeight();
        }
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        return true;
    }

    /* renamed from: id */
    public final void m77279id(NoticeInfo noticeInfo, int opt) {
        if (opt != 1) {
            ClassCastScreenManager.m101093h().m101102G(noticeInfo.getIdCode(), opt);
            return;
        }
        if (this.f71697c2) {
            return;
        }
        if (ClassCastScreenManager.m101093h().m101129m() != 1) {
            this.f71715l1.setVisibility(8);
            return;
        }
        ClassCastScreenManager.m101093h().m101102G(noticeInfo.getIdCode(), this.f71699d2);
        m77278ic(noticeInfo, opt);
        this.f71697c2 = true;
        this.f71715l1.setVisibility(0);
        C8162a.m31304d(getActivity(), this.f71701e2);
    }

    /* renamed from: lc */
    public final void m77285lc(TopicReply reply, long parentReplyId) {
        m77287mc(reply, parentReplyId, -1);
    }

    /* renamed from: ld */
    public final void m77286ld(String errorMsg) {
        this.f71718n = null;
        this.f71728s.setVisibility(8);
        this.f71645H.setVisibility(8);
        this.f71681X0.setVisibility(8);
        this.f71712k.setVisibility(8);
        this.f71714l.setVisibility(8);
        if (C26117w.m106865q(errorMsg)) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f71669S1.getLayoutParams();
        float height = this.f71671T1.getHeight();
        if (height <= 0.0f) {
            height = C6514d.m23592a(getContext(), 48.0f);
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = (int) height;
        }
        this.f71669S1.setPadding(0, 0, 0, (int) height);
        this.f71669S1.setText(errorMsg);
        this.f71669S1.setVisibility(0);
    }

    /* renamed from: mc */
    public final void m77287mc(TopicReply reply, long parentReplyId, int position) {
        m77067Fd(true);
        this.f71639E = reply;
        List<TopicImage> img_data = reply.getImg_data();
        if (img_data == null || img_data.size() <= 0) {
            m77232Fc(0, position);
        } else {
            m77232Fc(1, position);
        }
    }

    /* renamed from: vc */
    public final ArrayList<NoticePersonnelInfo> m77298vc(ArrayList<NoticePersonnelInfo> list) {
        if (!C33960f.m137131g(list)) {
            Iterator<NoticePersonnelInfo> it = list.iterator();
            while (it.hasNext()) {
                NoticePersonnelInfo next = it.next();
                String strM74968c = C19065e.m74966a().m74968c(next.getPuid());
                if (!C26117w.m106867s(strM74968c)) {
                    next.setName(strM74968c);
                }
            }
        }
        return list;
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: y8 */
    public int mo29659y8() {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Cd */
    public void m77057Cd() {
        NoteDetailHeaderView noteDetailHeaderView = this.f71737w1;
        if (noteDetailHeaderView == null || this.f71679W1 == null) {
            return;
        }
        this.f71679W1.m102705q().m102763i(noteDetailHeaderView.getTop());
    }

    /* renamed from: Fd */
    private void m77067Fd(boolean isEdit) {
        this.f71637D = isEdit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Gc */
    public void m77071Gc(CourseInfo data) {
        if (data == null) {
            return;
        }
        if (C33960f.m137127c(data.getClassId())) {
            if (C33960f.m137137m(data.getCourseId())) {
                ChatCourseInfo chatCourseInfo = new ChatCourseInfo();
                this.f71700e1 = chatCourseInfo;
                chatCourseInfo.setIsTeacher(true);
                this.f71700e1.setChatid("");
                this.f71700e1.setClassid("");
                this.f71700e1.setCourseid(data.getCourseId());
                this.f71700e1.setTeacherfactor(data.getTeacherfactor());
                this.f71700e1.setCoursename(data.getCourseName());
                this.f71700e1.setBbsid(data.getBbsid());
                this.f71700e1.setImageUrl(data.getImgUrl());
                return;
            }
            return;
        }
        Clazz clazz = new Clazz();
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
        m77275gc(clazz);
        this.f71693b1.setText(course.name);
        this.f71693b1.setTextSize(2, 18.0f);
        m77270ec();
        Course course2 = clazz.course;
        if (course2 == null || C26117w.m106867s(course2.f23564id) || course.isCourseSquare == 1) {
            return;
        }
        C11559b.m44301l(getContext()).m44308m(clazz);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Hd */
    public void m77075Hd(List<TopicImage> selectedBmp) {
        if (selectedBmp == null || selectedBmp.isEmpty()) {
            return;
        }
        for (TopicImage topicImage : selectedBmp) {
            if (topicImage != null) {
                PreviewConfig config = topicImage.getConfig();
                if (config == null) {
                    config = new PreviewConfig();
                }
                config.setEdit(1);
                config.setReplace(0);
                config.setShowOpt(1);
                topicImage.setConfig(config);
            }
        }
    }

    /* renamed from: Qd */
    private void m77103Qd(boolean isPreload) {
        this.f71721o1.setWebViewClient(new C19550o(isPreload));
    }

    /* renamed from: Rd */
    private void m77107Rd(WebView webView) {
        C7988k0 c7988k0 = new C7988k0(webView, m22178i9());
        this.f71723p1 = c7988k0;
        c7988k0.m30341u2();
        this.f71723p1.m30305i2(this);
        ((C7997n0) this.f71737w1.getPreloadWebView().m4668o()).m30390c(this.f71723p1);
        C37267a c37267a = new C37267a();
        c37267a.mo153228a(webView, -1);
        WebSettings webSettingsMo153229b = c37267a.mo153229b();
        webSettingsMo153229b.setJavaScriptEnabled(true);
        webSettingsMo153229b.setSavePassword(false);
        webSettingsMo153229b.setAllowFileAccessFromFileURLs(false);
        webSettingsMo153229b.setAllowFileAccess(true);
        webSettingsMo153229b.setBlockNetworkImage(false);
        webSettingsMo153229b.setDomStorageEnabled(true);
        webSettingsMo153229b.setUseWideViewPort(false);
        webSettingsMo153229b.setMixedContentMode(0);
        C34976l c34976l = new C34976l(getActivity());
        C17377s c17377s = new C17377s();
        this.f71644G1 = c17377s;
        c17377s.m67643f(c34976l);
        this.f71644G1.m67642e(this.f71728s, webView);
        webView.setWebChromeClient(c34976l);
        webView.setHorizontalScrollBarEnabled(false);
        webView.setVerticalScrollBarEnabled(false);
        m77131Yb(webView);
    }

    /* renamed from: Ud */
    private void m77117Ud(int pos, List<String> list_image) {
        if (list_image == null || C26119y.m106919e0(this.f71677W)) {
            return;
        }
        C40496a.m164886b().mo31222a(new C19551o0(list_image)).mo31204a(this, new C19549n0(pos));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f6  */
    /* renamed from: Xc */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m77128Xc() {
        int i11;
        NoticeInfo noticeInfo = this.f71718n;
        if (noticeInfo == null || noticeInfo.getAllowComments() != 1) {
            Map<String, String> mapM54417h = this.f71657N.m54417h("notice_" + this.f71720o);
            if (mapM54417h == null) {
                C6784m.m24772h(this.f71647I, getString(C8207R.string.topic_review));
                C6784m.m24779o(this.f71634C, false);
                C6784m.m24777m(this.f71634C, "");
                return;
            }
            String str = mapM54417h.get("replyContent");
            if (C26117w.m106867s(str)) {
                C6784m.m24772h(this.f71647I, getString(C8207R.string.topic_review));
            } else {
                C6784m.m24772h(this.f71647I, SmileUtils.getSmiledTextByIconSize(getContext(), str, 20));
            }
            String str2 = mapM54417h.get("images");
            if (!C26117w.m106865q(str2)) {
                try {
                    ArrayList arrayList = (ArrayList) C41243d.m166798a().m107936s(str2, new C19525b0().m2969g());
                    if (arrayList == null || arrayList.isEmpty()) {
                        i11 = 0;
                    } else {
                        Iterator it = arrayList.iterator();
                        i11 = 0;
                        while (it.hasNext()) {
                            try {
                                if (((AlbumItem) it.next()) != null) {
                                    i11++;
                                }
                            } catch (Exception e11) {
                                e = e11;
                                e.printStackTrace();
                                try {
                                    List list = (List) C41243d.m166798a().m107936s(str2, new C19527c0().m2969g());
                                    if (list != null && !list.isEmpty()) {
                                        Iterator it2 = list.iterator();
                                        while (it2.hasNext()) {
                                            if (!C26117w.m106865q((String) it2.next())) {
                                                i11++;
                                            }
                                        }
                                    }
                                } catch (Exception e12) {
                                    e12.printStackTrace();
                                }
                                if (i11 > 0) {
                                }
                            }
                        }
                    }
                } catch (Exception e13) {
                    e = e13;
                    i11 = 0;
                }
            }
            if (i11 > 0) {
                C6784m.m24779o(this.f71634C, false);
                C6784m.m24777m(this.f71634C, "");
                return;
            }
            C6784m.m24777m(this.f71634C, i11 + "");
            C6784m.m24779o(this.f71634C, true);
        }
    }

    /* renamed from: Yb */
    private void m77131Yb(WebView webView) {
        if (C2982g.m4431a("FORCE_DARK")) {
            try {
                webView.setBackgroundColor(0);
                if (C22002o.m87784a().m87790f(getContext())) {
                    if (Build.VERSION.SDK_INT >= 33) {
                        WebSettingsCompat.setAlgorithmicDarkeningAllowed(webView.getSettings(), true);
                        return;
                    } else {
                        WebSettingsCompat.setForceDark(webView.getSettings(), 2);
                        return;
                    }
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    WebSettingsCompat.setAlgorithmicDarkeningAllowed(webView.getSettings(), false);
                } else {
                    WebSettingsCompat.setForceDark(webView.getSettings(), 0);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: Zb */
    private void m77134Zb(List<AttDomView> attDomViewList) {
        NoteDetailWebView noteDetailWebView = this.f71721o1;
        if (noteDetailWebView != null) {
            noteDetailWebView.removeAllViews();
            this.f71679W1.m102705q().m102755a();
            for (AttDomView attDomView : attDomViewList) {
                if (attDomView.getAttachmentView() instanceof AttVideoDomView) {
                    ((AttVideoDomView) attDomView.getAttachmentView()).setVideoListener(this.f71685Y1);
                    this.f71679W1.m102705q().m102762h(attDomView);
                }
                AttDOMRect domBounds = attDomView.getAttachmentDom().getDomBounds();
                attDomView.setOnAttLongClickListener(this.f71682X1);
                this.f71721o1.addView(attDomView, new AbsoluteLayout.LayoutParams(domBounds.getWidth(), domBounds.getHeight(), (int) domBounds.getX(), (int) domBounds.getY()));
            }
            m77057Cd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Zd */
    public void m77135Zd() {
        if (this.f71732u == null) {
            return;
        }
        Collections.sort(this.f71732u, new C19572z());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ae */
    public void m77138ae() {
        this.f71730t.setLoadMoreEnable(true);
        this.f71730t.m61081h();
        m77241Lc();
        this.f71734v.m77042p0(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: bc */
    public void m77141bc(String uid, boolean remove) {
        ValidateFriendActivity.m100022q5(this.f71677W, 65446, uid, remove);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: bd */
    public void m77142bd() {
        if (this.f71688Z1 == null) {
            C21127j c21127j = new C21127j(this.f71677W, this.f71717m1);
            this.f71688Z1 = c21127j;
            c21127j.m83501h(new C19554q());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cd */
    public void m77145cd() {
        this.f71738x.setVisibility(8);
        this.f71736w.setVisibility(0);
        this.f71719n1.m77448A(this.f71720o + "", this.f71722p, this.f71667R1, this.f71661P + "").observe(getViewLifecycleOwner(), new C19559s0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: dc */
    public void m77149dc(final List<TopicReply> topicReplyList) {
        if (topicReplyList != null) {
            Iterator<TopicReply> it = topicReplyList.iterator();
            while (it.hasNext()) {
                this.f71672U.m64782h(it.next().getAttachment());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: dd */
    public void m77150dd() {
        if (this.f71718n.getSourceType() == 4000 || this.f71718n.getSourceType() == 4001 || this.f71718n.getSourceType() == 4002) {
            return;
        }
        if (this.f71718n.getSourceType() == 1000 && "1".equals(this.f71718n.getLetterMode())) {
            return;
        }
        if (this.f71643G) {
            this.f71648I1 = "";
            this.f71652K1 = 0;
            this.f71650J1 = 1;
        }
        String str = (this.f71742z == C10883e.f36823G && this.f71704g1) ? "replyTo" : null;
        this.f71719n1.m77449B(this.f71720o + "", this.f71718n.getIdCode(), this.f71718n.getUuid(), this.f71648I1 + "", this.f71632B.getOrders() + "", "720", str, this.f71650J1 + "").observe(this, new C19558s());
    }

    /* renamed from: fd */
    public static ShowNoticeFragmentNew m77155fd(Bundle args) {
        ShowNoticeFragmentNew showNoticeFragmentNew = new ShowNoticeFragmentNew();
        showNoticeFragmentNew.setArguments(args);
        return showNoticeFragmentNew;
    }

    /* renamed from: hc */
    private void m77161hc(String content, ValueCallback<String> callback) {
        if (this.f71679W1 == null) {
            this.f71679W1 = new AttDomHelper(getContext(), this.f71721o1);
        }
        this.f71679W1.m102699k(content, callback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: md */
    public void m77174md(TopicReply parent) {
        this.f71740y = parent;
        this.f71647I.setHint(getString(C8207R.string.topic_review) + parent.getCreater_name());
        if (this.f71637D) {
            m77067Fd(false);
            this.f71639E = null;
        } else {
            this.f71641F.setVisibility(8);
        }
        m77230Ec(-1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: nd */
    public void m77178nd(TopicReply parent, int posion) {
        this.f71740y = parent;
        this.f71647I.setHint(getString(C8207R.string.topic_review) + parent.getCreater_name());
        if (this.f71637D) {
            m77067Fd(false);
            this.f71639E = null;
        } else {
            this.f71641F.setVisibility(8);
        }
        m77230Ec(posion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: qc */
    public void m77189qc() {
        AttDomHelper attDomHelper = this.f71679W1;
        if (attDomHelper != null) {
            attDomHelper.m102710v();
            if (this.f71679W1.m102706r()) {
                this.f71679W1.m102703o().observe(this, new Observer() { // from class: com.chaoxing.mobile.notify.ui.g1
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        ShowNoticeFragmentNew.m77179o9(this.f71911a, (List) obj);
                    }
                });
            }
        }
    }

    /* renamed from: ra */
    public static /* synthetic */ int m77192ra(ShowNoticeFragmentNew showNoticeFragmentNew) {
        int i11 = showNoticeFragmentNew.f71650J1;
        showNoticeFragmentNew.f71650J1 = i11 + 1;
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: rd */
    public void m77194rd() throws NumberFormatException {
        ShowNoticeFragmentNew showNoticeFragmentNew;
        List<TopicReply> list;
        NoticeInfo noticeInfo = this.f71718n;
        if (noticeInfo == null) {
            return;
        }
        String str = noticeInfo.getIsPraise() == 1 ? "-1" : "1";
        if (C33960f.m137136l(this.f71677W)) {
            showNoticeFragmentNew = this;
            showNoticeFragmentNew.f71719n1.m77470e("0", showNoticeFragmentNew.f71720o + "", str).observe(this, new C19556r(str));
        } else {
            showNoticeFragmentNew = this;
            showNoticeFragmentNew.m77299vd(0, this.f71720o, 0L, str);
        }
        if (showNoticeFragmentNew.f71718n.getIsPraise() == 0) {
            showNoticeFragmentNew.f71718n.setIsPraise(1);
            try {
                int i11 = Integer.parseInt(showNoticeFragmentNew.f71718n.getS_praisecount());
                showNoticeFragmentNew.f71718n.setS_praisecount((i11 + 1) + "");
            } catch (NumberFormatException e11) {
                C6335d.m22919d().m23008u().mo22908e(f71619i2, "praiseNotice add is 500+", e11);
            }
            PraiseUser praiseUser = new PraiseUser();
            praiseUser.setPuid(Integer.parseInt(AccountManager.m97946E().m97969F().getPuid()));
            praiseUser.setUname(AccountManager.m97946E().m97969F().getName());
            List<PraiseUser> praise_users = showNoticeFragmentNew.f71718n.getPraise_users();
            if (praise_users == null) {
                praise_users = new ArrayList<>();
                showNoticeFragmentNew.f71718n.setPraise_users(praise_users);
            }
            praise_users.add(0, praiseUser);
        } else {
            showNoticeFragmentNew.f71718n.setIsPraise(0);
            String s_praisecount = showNoticeFragmentNew.f71718n.getS_praisecount();
            if (!C26117w.m106867s(s_praisecount)) {
                if (!s_praisecount.endsWith("+")) {
                    try {
                        int i12 = Integer.parseInt(s_praisecount) - 1;
                        if (i12 <= 0) {
                            showNoticeFragmentNew.f71718n.setS_praisecount("");
                        } else {
                            showNoticeFragmentNew.f71718n.setS_praisecount(i12 + "");
                        }
                    } catch (NumberFormatException e12) {
                        C6335d.m22919d().m23008u().mo22908e(f71619i2, "praiseNotice cancel is 500+", e12);
                    }
                }
                List<PraiseUser> praise_users2 = showNoticeFragmentNew.f71718n.getPraise_users();
                if (praise_users2 != null) {
                    int i13 = 0;
                    while (true) {
                        if (i13 >= praise_users2.size()) {
                            break;
                        }
                        if ((praise_users2.get(i13).getPuid() + "").equals(AccountManager.m97946E().m97969F().getPuid())) {
                            praise_users2.remove(i13);
                            break;
                        }
                        i13++;
                    }
                }
            }
        }
        if (showNoticeFragmentNew.f71718n.getIsPraise() == 0) {
            showNoticeFragmentNew.f71649J.setCompoundDrawablesWithIntrinsicBounds(showNoticeFragmentNew.f71677W.getResources().getDrawable(C8207R.drawable.bar_unpraised), (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            showNoticeFragmentNew.f71649J.setCompoundDrawablesWithIntrinsicBounds(showNoticeFragmentNew.f71677W.getResources().getDrawable(C8207R.drawable.bar_praised), (Drawable) null, (Drawable) null, (Drawable) null);
        }
        if ((showNoticeFragmentNew.f71718n.getPraise_users() == null || showNoticeFragmentNew.f71718n.getPraise_users().isEmpty()) && ((list = showNoticeFragmentNew.f71732u) == null || list.isEmpty())) {
            showNoticeFragmentNew.f71734v.m77040n0(8);
        } else {
            showNoticeFragmentNew.f71734v.m77040n0(0);
        }
        showNoticeFragmentNew.f71734v.mo77032f0(showNoticeFragmentNew.f71718n);
        showNoticeFragmentNew.f71734v.notifyDataSetChanged();
        m77162he(showNoticeFragmentNew.f71718n.getS_praisecount());
    }

    /* renamed from: uc */
    private List<String> m77204uc() {
        ArrayList arrayList = new ArrayList();
        List<TopicReply> list = this.f71732u;
        if (list != null) {
            Iterator<TopicReply> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getCreaterPuid() + "");
            }
        }
        return arrayList;
    }

    /* renamed from: wc */
    private String m77211wc(ArrayList<NoticeInfo> replyNotice) {
        ArrayList arrayList = new ArrayList();
        Iterator<NoticeInfo> it = replyNotice.iterator();
        while (it.hasNext()) {
            NoticeInfo next = it.next();
            HashMap map = new HashMap();
            map.put("title", next.getTitle());
            map.put("createrName", next.getCreaterName());
            map.put("createrPuid", Integer.valueOf(next.getCreaterPuid()));
            map.put("insertTime", C10025l.m38273f(next.getInsertTime()));
            map.put("insertTimestamp", Long.valueOf(next.getInsertTime()));
            map.put("receiverArray", next.getReceiverArray());
            map.put("tocc", next.getTocc());
            map.put("count_read", Integer.valueOf(next.getCount_read()));
            map.put("count_all", Integer.valueOf(next.getCount_all()));
            map.put("rtf_content", next.getRtf_content());
            map.put("status", Integer.valueOf(next.getStatus()));
            int i11 = 1;
            if (next.getExtendParam() != null && next.getExtendParam().getShowRead() == 1) {
                i11 = 0;
            }
            map.put("hasSendsign", Integer.valueOf(i11));
            this.f71638D1.m29275j(next.getList_attachment());
            arrayList.add(map);
        }
        return C41243d.m166798a().m107913D(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: yd */
    public void m77218yd() {
        NoticeInfo noticeInfo = this.f71718n;
        if (noticeInfo == null || noticeInfo.getSourceType() == 1000 || this.f71718n.getSourceType() == 4000 || this.f71718n.getSourceType() == 4001 || this.f71718n.getSourceType() == 4002) {
            return;
        }
        this.f71714l.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        this.f71714l.setText(getString(C8207R.string.bookCollections_add_favor));
        this.f71714l.setTextColor(-16738050);
        this.f71714l.setBackgroundResource(C8207R.drawable.blue_btn_border_width_100);
        this.f71714l.setOnClickListener(new ViewOnClickListenerC19571y0());
        this.f71714l.setVisibility(0);
        this.f71714l.setEnabled(true);
    }

    /* renamed from: Ac */
    public final void m77223Ac(SelPersonInfo selPersonInfo, SelPersonInfo selPersonInfo2) {
        Intent intent = this.f71718n.getIsRtf() == 1 ? new Intent(this.f71677W, (Class<?>) CreateNoticeEditorActivity.class) : new Intent(this.f71677W, (Class<?>) CreateNoticeActivity2.class);
        Bundle bundle = new Bundle();
        bundle.putInt(C10883e.f36843a, C10883e.f36840X);
        bundle.putInt("sourceType", this.f71718n.getSourceType());
        bundle.putBoolean("canChangeReceiver", true);
        bundle.putString("title", this.f71718n.getTitle());
        if (selPersonInfo != null) {
            bundle.putParcelable(C33665n.f128666z, selPersonInfo);
        }
        if (selPersonInfo2 != null) {
            bundle.putParcelable("selPersonInfo2", selPersonInfo2);
        }
        C12265d.m47318b().m47322e("replyNotice", C22765e0.m91329a(this.f71718n));
        intent.putExtras(bundle);
        startActivityForResult(intent, 17);
    }

    /* renamed from: Bc */
    public final void m77225Bc() {
        SelPersonInfo selPersonInfo = new SelPersonInfo();
        SelPersonInfo selPersonInfo2 = new SelPersonInfo();
        if (C26117w.m106867s(this.f71718n.getIssuingDeptId())) {
            m77248Od(this.f71718n.getReceiverArray(), selPersonInfo);
        } else {
            ArrayList<NoticePersonnelInfo> receiverArray = this.f71718n.getReceiverArray();
            ArrayList<NoticePersonnelInfo> arrayList = new ArrayList<>();
            if (receiverArray != null) {
                Iterator<NoticePersonnelInfo> it = receiverArray.iterator();
                while (it.hasNext()) {
                    NoticePersonnelInfo next = it.next();
                    if (!C26117w.m106852d(this.f71718n.getIssuingDeptId(), next.getDeptId())) {
                        arrayList.add(next);
                    }
                }
            }
            m77248Od(arrayList, selPersonInfo);
            m77265ac(selPersonInfo);
        }
        m77248Od(this.f71718n.getTocc(), selPersonInfo2);
        m77227Cc(selPersonInfo, selPersonInfo2);
    }

    /* renamed from: Bd */
    public final void m77226Bd(String type, long sourceId, String sourceIdstr, String sourceContent) {
        Intent intent = new Intent(this.f71677W, (Class<?>) GroupReportActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("uid", AccountManager.m97946E().m97969F().getUid());
        bundle.putString("puid", AccountManager.m97946E().m97969F().getPuid());
        bundle.putString("type", type);
        bundle.putLong("sourceId", sourceId);
        bundle.putString("sourceIdstr", sourceIdstr);
        bundle.putString("sourceContent", sourceContent);
        intent.putExtra("args", bundle);
        startActivity(intent);
    }

    /* renamed from: Cc */
    public final void m77227Cc(SelPersonInfo selPersonInfo, SelPersonInfo selPersonInfo2) {
        Intent intent = this.f71718n.getIsRtf() == 1 ? new Intent(this.f71677W, (Class<?>) CreateNoticeEditorActivity.class) : new Intent(this.f71677W, (Class<?>) CreateNoticeActivity2.class);
        Bundle bundle = new Bundle();
        bundle.putInt(C10883e.f36843a, C10883e.f36839W);
        bundle.putInt("sourceType", this.f71718n.getSourceType());
        bundle.putBoolean("canChangeReceiver", true);
        bundle.putString("title", this.f71718n.getTitle());
        if (selPersonInfo != null) {
            bundle.putParcelable(C33665n.f128666z, selPersonInfo);
        }
        if (selPersonInfo2 != null) {
            bundle.putParcelable("selPersonInfo2", selPersonInfo2);
        }
        C12265d.m47318b().m47322e("replyNotice", C22765e0.m91329a(this.f71718n));
        intent.putExtras(bundle);
        startActivityForResult(intent, 16);
    }

    /* renamed from: Dc */
    public final void m77228Dc(SelPersonInfo selPersonInfo, SelPersonInfo selPersonInfoCs, String focusPosition) {
        Intent intent;
        boolean z11;
        int i11 = this.f71742z;
        if (i11 == C10883e.f36816B) {
            return;
        }
        if (i11 == C10883e.f36818C) {
            intent = new Intent(this.f71677W, (Class<?>) TopicDiscussionActivity.class);
        } else {
            NoticeInfo noticeInfo = this.f71718n;
            intent = (noticeInfo == null || noticeInfo.getIsRtf() != 1) ? new Intent(this.f71677W, (Class<?>) CreateNoticeActivity2.class) : new Intent(this.f71677W, (Class<?>) CreateNoticeEditorActivity.class);
        }
        NoticeInfo noticeInfo2 = this.f71718n;
        if (noticeInfo2 != null) {
            z11 = noticeInfo2.getSend_sign() == 1 && this.f71718n.getStatus() == 1;
            if (this.f71718n.getSourceType() == 14) {
                Bundle bundle = new Bundle();
                if (this.f71698d1 != null) {
                    ArrayList<Clazz> arrayList = new ArrayList<>(selPersonInfo.list_clazz);
                    bundle.putParcelableArrayList("clazzList", arrayList);
                    this.f71698d1.clazzList = arrayList;
                    C12265d.m47318b().m47322e("course", this.f71698d1);
                }
                bundle.putInt("mFrom", 1);
                intent.putExtra("args", bundle);
            }
            if (this.f71718n.getIsRtf() == 1 && !C26117w.m106867s(focusPosition)) {
                intent.putExtra("focusPosition", focusPosition);
            }
        } else {
            z11 = false;
        }
        intent.putExtra(C33665n.f128666z, selPersonInfo);
        intent.putExtra(C33665n.f128625A, selPersonInfoCs);
        C12265d.m47318b().m47322e("notice", C22765e0.m91329a(this.f71718n));
        intent.putExtra("canChangeReceiver", false);
        intent.putExtra(C10883e.f36843a, C10883e.f36850d0);
        intent.putExtra("isShowCs", 1);
        intent.putExtra("isRetracement", z11);
        startActivityForResult(intent, 65286);
    }

    @Override // com.chaoxing.mobile.note.widget.NoteDetailWebView.InterfaceC18856b
    /* renamed from: E0 */
    public void mo59833E0() {
        C7988k0 c7988k0;
        if (this.f71718n == null || (c7988k0 = this.f71723p1) == null) {
            return;
        }
        c7988k0.m30345w0(new C19547m0());
    }

    /* renamed from: Fc */
    public final void m77232Fc(int inputType, int position) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("parentReply", this.f71740y);
        bundle.putParcelable("editReply", this.f71639E);
        C12265d.m47318b().m47322e("noticeInfo", C22765e0.m91329a(this.f71718n));
        bundle.putInt("resultImageWidth", 720);
        bundle.putInt(RemoteMessageConst.INPUT_TYPE, inputType);
        bundle.putString("typeStr", this.f71659O);
        bundle.putInt("canChooseOriginalImg", 1);
        if (this.f71739x1 == null) {
            this.f71739x1 = NoticeReplyEditorFragment.m76337hb(bundle);
        }
        this.f71741y1.setVisibility(0);
        if (C8104e.m30969l().m30986t()) {
            C8163b.m31316i(this.f71677W.getWindow(), C8104e.m30969l().m30982p(), -1, true);
        } else {
            C8163b.m31317j(this.f71677W.getWindow(), Integer.MIN_VALUE, true);
        }
        this.f71739x1.mo56344Ra(this);
        getChildFragmentManager().beginTransaction().replace(C8207R.id.fl_reply, this.f71739x1, this.f71646H1).commitAllowingStateLoss();
        this.f71645H.setVisibility(8);
        ((ViewGroup.MarginLayoutParams) this.f71728s.getLayoutParams()).bottomMargin = 0;
        if (position >= 0) {
            m22178i9().postDelayed(new RunnableC19568x(position), 300L);
        }
    }

    /* renamed from: Hc */
    public final void m77234Hc(SelPersonInfo selPersonInfo2, NoticeDetailsPersonnel noticeDetailsPersonnel) {
        ArrayList<NoticePersonnelInfo> tocc;
        ArrayList arrayList;
        if (noticeDetailsPersonnel == null || (tocc = noticeDetailsPersonnel.getTocc()) == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        int i11 = 0;
        while (i11 < tocc.size()) {
            NoticePersonnelInfo noticePersonnelInfo = tocc.get(i11);
            int type = noticePersonnelInfo.getType();
            String name = noticePersonnelInfo.getName();
            String puid = noticePersonnelInfo.getPuid();
            String circleId = noticePersonnelInfo.getCircleId();
            String deptId = noticePersonnelInfo.getDeptId();
            String clazzId = noticePersonnelInfo.getClazzId();
            ArrayList<NoticePersonnelInfo> arrayList8 = tocc;
            String chatId = noticePersonnelInfo.getChatId();
            int i12 = i11;
            int opt = noticePersonnelInfo.getOpt();
            String id2 = noticePersonnelInfo.getId();
            String ext = noticePersonnelInfo.getExt();
            ArrayList arrayList9 = arrayList7;
            if (type == 1) {
                ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
                contactPersonInfo.setName(name);
                contactPersonInfo.setPuid(puid);
                if (!C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), puid)) {
                    arrayList2.add(contactPersonInfo);
                }
            } else if (type == 2) {
                Group group = new Group();
                group.setName(name);
                group.setId(circleId);
                arrayList3.add(group);
            } else if (type == 3) {
                ContactsDepartmentInfo contactsDepartmentInfo = new ContactsDepartmentInfo();
                contactsDepartmentInfo.setName(name);
                contactsDepartmentInfo.setId(deptId);
                arrayList4.add(contactsDepartmentInfo);
            } else if (type == 4) {
                Clazz clazz = new Clazz();
                clazz.name = name;
                clazz.f23564id = clazzId;
                arrayList5.add(clazz);
            } else if (type == 6) {
                AttChatGroup attChatGroup = new AttChatGroup();
                attChatGroup.setGroupName(name);
                attChatGroup.setGroupId(chatId);
                arrayList6.add(attChatGroup);
            } else {
                CommonReceiver commonReceiver = new CommonReceiver();
                commonReceiver.setType(type);
                commonReceiver.setId(id2);
                commonReceiver.setName(name);
                commonReceiver.setExt(ext);
                commonReceiver.setOpt(opt);
                arrayList = arrayList9;
                arrayList.add(commonReceiver);
                i11 = i12 + 1;
                tocc = arrayList8;
                arrayList7 = arrayList;
            }
            arrayList = arrayList9;
            i11 = i12 + 1;
            tocc = arrayList8;
            arrayList7 = arrayList;
        }
        selPersonInfo2.list_person.addAll(arrayList2);
        selPersonInfo2.list_group.addAll(arrayList3);
        selPersonInfo2.list_dept.addAll(arrayList4);
        selPersonInfo2.list_clazz.addAll(arrayList5);
        selPersonInfo2.list_chat_group.addAll(arrayList6);
        selPersonInfo2.list_common.addAll(arrayList7);
    }

    /* renamed from: Ic */
    public final void m77235Ic(SelPersonInfo selPersonInfo, NoticeDetailsPersonnel noticeDetailsPersonnel) {
        ArrayList arrayList;
        if (noticeDetailsPersonnel != null) {
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = new ArrayList();
            ArrayList arrayList6 = new ArrayList();
            ArrayList arrayList7 = new ArrayList();
            ArrayList<NoticePersonnelInfo> datas = noticeDetailsPersonnel.getDatas();
            if (datas != null) {
                int i11 = 0;
                while (i11 < datas.size()) {
                    NoticePersonnelInfo noticePersonnelInfo = datas.get(i11);
                    int type = noticePersonnelInfo.getType();
                    String name = noticePersonnelInfo.getName();
                    String circleId = noticePersonnelInfo.getCircleId();
                    String deptId = noticePersonnelInfo.getDeptId();
                    String clazzId = noticePersonnelInfo.getClazzId();
                    ArrayList<NoticePersonnelInfo> arrayList8 = datas;
                    String chatId = noticePersonnelInfo.getChatId();
                    int i12 = i11;
                    int opt = noticePersonnelInfo.getOpt();
                    String id2 = noticePersonnelInfo.getId();
                    String ext = noticePersonnelInfo.getExt();
                    ArrayList arrayList9 = arrayList2;
                    if (type == 2) {
                        Group group = new Group();
                        group.setName(name);
                        group.setId(circleId);
                        arrayList3.add(group);
                    } else if (type == 3) {
                        ContactsDepartmentInfo contactsDepartmentInfo = new ContactsDepartmentInfo();
                        contactsDepartmentInfo.setName(name);
                        contactsDepartmentInfo.setId(deptId);
                        if (this.f71718n.getIssuingDeptId() == null || !C26117w.m106852d(deptId, this.f71718n.getIssuingDeptId())) {
                            arrayList4.add(contactsDepartmentInfo);
                        }
                    } else if (type == 4) {
                        Clazz clazz = new Clazz();
                        clazz.name = name;
                        clazz.f23564id = clazzId;
                        arrayList5.add(clazz);
                    } else if (type == 6) {
                        AttChatGroup attChatGroup = new AttChatGroup();
                        attChatGroup.setGroupName(name);
                        attChatGroup.setGroupId(chatId);
                        arrayList6.add(attChatGroup);
                    } else {
                        CommonReceiver commonReceiver = new CommonReceiver();
                        commonReceiver.setId(id2);
                        commonReceiver.setName(name);
                        commonReceiver.setType(type);
                        commonReceiver.setExt(ext);
                        commonReceiver.setOpt(opt);
                        arrayList7.add(commonReceiver);
                    }
                    i11 = i12 + 1;
                    datas = arrayList8;
                    arrayList2 = arrayList9;
                }
            }
            ArrayList arrayList10 = arrayList2;
            ArrayList<ContactPersonInfo> users = noticeDetailsPersonnel.getUsers();
            if (users != null) {
                int i13 = 0;
                while (i13 < users.size()) {
                    ContactPersonInfo contactPersonInfo = users.get(i13);
                    String name2 = contactPersonInfo.getName();
                    String puid = contactPersonInfo.getPuid();
                    String email = contactPersonInfo.getEmail();
                    String fid = contactPersonInfo.getFid();
                    String phone = contactPersonInfo.getPhone();
                    ContactPersonInfo contactPersonInfo2 = new ContactPersonInfo();
                    contactPersonInfo2.setName(name2);
                    contactPersonInfo2.setPuid(puid);
                    contactPersonInfo2.setEmail(email);
                    contactPersonInfo2.setFid(fid);
                    contactPersonInfo2.setPhone(phone);
                    if (C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), puid)) {
                        arrayList = arrayList10;
                    } else {
                        arrayList = arrayList10;
                        arrayList.add(contactPersonInfo2);
                    }
                    i13++;
                    arrayList10 = arrayList;
                }
            }
            selPersonInfo.list_person.addAll(arrayList10);
            selPersonInfo.list_group.addAll(arrayList3);
            selPersonInfo.list_dept.addAll(arrayList4);
            selPersonInfo.list_clazz.addAll(arrayList5);
            selPersonInfo.list_chat_group.addAll(arrayList6);
            selPersonInfo.list_common.addAll(arrayList7);
        }
    }

    /* renamed from: Id */
    public final void m77236Id(NoticeInfo notice, boolean isPreload) throws NumberFormatException {
        String courseId;
        if (notice == null) {
            return;
        }
        NoticeInfo noticeInfo = this.f71718n;
        boolean z11 = noticeInfo == null || noticeInfo.getUpdateTime() < notice.getUpdateTime();
        this.f71718n = notice;
        if (notice.getExtendParam() != null) {
            courseId = this.f71718n.getExtendParam().getCourseId();
            this.f71665Q1 = this.f71718n.getExtendParam().getShowComments();
        } else {
            courseId = "";
        }
        if (C33960f.m137127c(courseId) && !C26115u.m106829l(this.f71718n.getTag())) {
            String tag = this.f71718n.getTag();
            if (tag.contains("courseId")) {
                String[] strArrSplit = this.f71718n.getTag().split("courseId");
                if (strArrSplit.length != 0) {
                    courseId = strArrSplit[1];
                }
            } else {
                courseId = tag;
            }
        }
        Course courseM33002k = this.f71696c1.m33002k(courseId);
        this.f71698d1 = courseM33002k;
        if (courseM33002k != null) {
            ArrayList<Clazz> arrayList = courseM33002k.clazzList;
            if (arrayList != null && arrayList.size() > 0) {
                m77275gc(arrayList.get(0));
            }
        } else if (this.f71700e1 == null && C33960f.m137137m(courseId)) {
            C11575f.m44451b().m44452a(courseId, "").observe(this, new C19536h());
        }
        if (this.f71718n.getSourceType() == 14 && this.f71718n.getSend_sign() == 0) {
            new C12273g(this.f71677W).m47378b(AccountManager.m97946E().m97969F().getPuid(), this.f71718n.getId());
        }
        if (this.f71718n.getSourceType() == 4000 || this.f71718n.getSourceType() == 4001 || this.f71718n.getSourceType() == 4002) {
            this.f71728s.removeFooterView(this.f71730t);
        }
        if (this.f71718n.getIsread() == 0 && !this.f71663P1) {
            this.f71663P1 = true;
            m77294sd();
            EventBus.getDefault().post(new C33982d(this.f71718n, 2));
        }
        m77245Nc();
        if (this.f71718n.getSourceType() == 1000) {
            this.f71708i.setText(C8207R.string.pcenter_letter);
        } else if (this.f71718n.getSourceType() == 4000 || this.f71718n.getSourceType() == 4001 || this.f71718n.getSourceType() == 4002) {
            this.f71708i.setText(C8207R.string.pcenter_notice_shenpi);
        } else if (this.f71718n.getSourceType() == 14) {
            this.f71708i.setText("[课程通知]");
            this.f71708i.setTextSize(14.0f);
            Course course = this.f71698d1;
            if (course != null) {
                this.f71693b1.setText(course.name);
                this.f71693b1.setTextSize(2, 18.0f);
                m77270ec();
            }
        } else {
            this.f71708i.setText(C8207R.string.message_notice);
        }
        if (this.f71718n.getIsPraise() == 0) {
            this.f71649J.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.bar_unpraised), (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            this.f71649J.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.bar_praised), (Drawable) null, (Drawable) null, (Drawable) null);
        }
        if ((this.f71718n.getSourceType() == 1000 && "1".equals(this.f71718n.getLetterMode())) || this.f71718n.getSourceType() == 4000 || this.f71718n.getSourceType() == 4001 || this.f71718n.getSourceType() == 4002) {
            this.f71645H.setVisibility(8);
        } else {
            this.f71645H.setVisibility(0);
        }
        OperationAuth operationAuth = new OperationAuth();
        if (this.f71718n.getSend_sign() == 1) {
            operationAuth.setDelete(1);
        }
        this.f71734v.m61347z(operationAuth);
        this.f71728s.setVisibility(0);
        if (this.f71718n.getIsRtf() == 1) {
            m77247Oc();
            m77233Gd(z11, isPreload);
        } else {
            m77249Pc();
            this.f71735v1.setData(this.f71718n);
            this.f71735v1.setReplyOrder(this.f71632B.getOrders());
            m77244Md(isPreload);
        }
        this.f71734v.m61311C(this.f71661P);
        m77243Mc();
        m77162he(this.f71718n.getS_praisecount());
        m77274fe(this.f71718n);
        this.f71642F1.m72821k(this.f71723p1);
        this.f71642F1.m72823m(this.f71721o1);
        this.f71642F1.m72822l(this.f71728s);
    }

    /* renamed from: Jd */
    public final void m77238Jd(ButtonInfo buttonInfo) {
        this.f71723p1.m30320n2(C41243d.m166798a().m107913D(buttonInfo));
    }

    /* renamed from: Kc */
    public void m77239Kc() {
        if (C8162a.m31302b(this.f71677W)) {
            C8162a.m31301a(this.f71677W.getCurrentFocus());
        }
    }

    /* renamed from: Kd */
    public final void m77240Kd() {
        ButtonInfo buttonInfo = new ButtonInfo();
        NoticeInfo noticeInfo = this.f71718n;
        if (noticeInfo != null) {
            if (noticeInfo.getSourceType() > 4000) {
                if (this.f71718n.getSourceType() == 4001 || this.f71718n.getSourceType() == 4002) {
                    if (this.f71718n.getSend_sign() != 1 || this.f71718n.getStatus() == 1) {
                        m77238Jd(buttonInfo);
                        return;
                    } else if (!this.f71731t1) {
                        m77277hd(buttonInfo);
                        return;
                    } else {
                        buttonInfo.setHasUnrad(m77273fc() ? 1 : 0);
                        m77238Jd(buttonInfo);
                        return;
                    }
                }
                return;
            }
            if (this.f71718n.getSend_sign() != 1) {
                m77238Jd(buttonInfo);
                return;
            }
            if (ServiceAppConfig.getCurConfig().getNoSendXxtMail() == 0) {
                buttonInfo.setHasEdit(1);
            }
            if (this.f71718n.getStatus() == 1) {
                m77238Jd(buttonInfo);
                return;
            }
            buttonInfo.setHasRetract(1);
            if (!this.f71731t1) {
                m77277hd(buttonInfo);
            } else {
                buttonInfo.setHasUnrad(m77273fc() ? 1 : 0);
                m77238Jd(buttonInfo);
            }
        }
    }

    /* renamed from: Lc */
    public final void m77241Lc() {
        if (this.f71718n.getSourceType() == 1000) {
            this.f71730t.findViewById(C8207R.id.rlLoading).setVisibility(8);
        }
    }

    /* renamed from: Mc */
    public final void m77243Mc() {
        if (this.f71718n.getSourceType() == 1000) {
            if ("1".equals(this.f71718n.getLetterMode())) {
                this.f71681X0.setVisibility(0);
                this.f71712k.setVisibility(0);
            } else {
                this.f71681X0.setVisibility(8);
                this.f71712k.setVisibility(0);
            }
            m77229Dd(this.f71718n.getAllowComments());
            this.f71734v.m77045s0(C26117w.m106852d("0", this.f71718n.getLetterMode()));
            this.f71714l.setVisibility(8);
        } else if (this.f71718n.getSourceType() == 4000) {
            this.f71681X0.setVisibility(0);
            this.f71712k.setVisibility(0);
            this.f71714l.setVisibility(8);
        } else {
            this.f71681X0.setVisibility(8);
            this.f71712k.setVisibility(0);
            this.f71714l.setVisibility(8);
            m77229Dd(this.f71718n.getAllowComments());
            this.f71734v.m77045s0(this.f71718n.getAllowComments() == 0);
        }
        if (m77257Uc()) {
            C6784m.m24779o(this.f71681X0, false);
        }
        if (this.f71718n.getExtendParam() == null || this.f71718n.getExtendParam().getVisible() != 1) {
            return;
        }
        this.f71712k.setVisibility(8);
    }

    /* renamed from: Md */
    public final void m77244Md(boolean isPreload) {
        this.f71736w.setVisibility(8);
        this.f71734v.mo77032f0(this.f71718n);
        this.f71734v.notifyDataSetChanged();
        if (isPreload) {
            return;
        }
        m22178i9().postDelayed(new RunnableC19540j(), 300L);
    }

    /* renamed from: Nc */
    public final void m77245Nc() {
        NoticeInfo noticeInfo = this.f71718n;
        if (noticeInfo == null || noticeInfo.getRecycle() != 0) {
            return;
        }
        C6784m.m24779o(this.f71716m, true);
        boolean zM106852d = C26117w.m106852d(this.f71718n.getCollect(), "1");
        C6335d.m22919d().m23008u().mo22909i(f71619i2, "initCollectionBtn = " + zM106852d);
        m77231Ed(zM106852d);
    }

    /* renamed from: Nd */
    public final void m77246Nd() {
        this.f71718n.setIsread(1);
        this.f71718n.setRedDot(1);
        this.f71718n.setCount_read(m77255Tc() ? this.f71718n.getCount_read() + 1 : this.f71718n.getCount_read());
        this.f71706h1.m136144s0(this.f71718n, AccountManager.m97946E().m97969F().getPuid());
        if (!C33960f.m137136l(this.f71677W)) {
            m77300wd();
            return;
        }
        this.f71719n1.m77454G(this.f71720o + "", this.f71718n.getIdCode(), this.f71718n.getUuid()).observe(this, new C19562u());
        C35157c.m139515a(this.f71677W.getApplicationContext(), "===readNotice===" + this.f71720o + "---" + this.f71718n.getIsread());
    }

    /* renamed from: Oc */
    public final void m77247Oc() {
        if (this.f71737w1 == null) {
            NoteDetailHeaderView noteDetailHeaderView = new NoteDetailHeaderView(this.f71677W);
            this.f71737w1 = noteDetailHeaderView;
            noteDetailHeaderView.m74331b(C3025h.m4679c(getContext()), true);
            NoteDetailWebView noteDetailWebView = (NoteDetailWebView) this.f71737w1.getPreloadWebView().m4671t();
            this.f71721o1 = noteDetailWebView;
            noteDetailWebView.setFocusableInTouchMode(false);
            m77107Rd(this.f71721o1);
            this.f71721o1.setOnOperationCallback(this);
            this.f71728s.addHeaderView(this.f71737w1);
        }
    }

    /* renamed from: Pc */
    public final void m77249Pc() {
        if (this.f71735v1 == null) {
            ViewNoticeBody viewNoticeBody = new ViewNoticeBody(this.f71677W);
            this.f71735v1 = viewNoticeBody;
            viewNoticeBody.setFrom2(this.f71630A);
            this.f71735v1.setNoticeBodyListener(this.f71694b2);
            this.f71728s.addHeaderView(this.f71735v1);
        }
    }

    /* renamed from: Pd */
    public final void m77250Pd(ArrayList<NoticePersonnelInfo> infos, SelPersonInfo selPersonInfo, boolean isEdit) {
        ArrayList arrayList;
        ArrayList<NoticePersonnelInfo> arrayList2 = infos;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        int i11 = 0;
        if (C33960f.m137131g(arrayList2)) {
            return;
        }
        while (i11 < arrayList2.size()) {
            NoticePersonnelInfo noticePersonnelInfo = arrayList2.get(i11);
            int type = noticePersonnelInfo.getType();
            String name = noticePersonnelInfo.getName();
            String puid = noticePersonnelInfo.getPuid();
            String circleId = noticePersonnelInfo.getCircleId();
            String deptId = noticePersonnelInfo.getDeptId();
            String clazzId = noticePersonnelInfo.getClazzId();
            String chatId = noticePersonnelInfo.getChatId();
            int opt = noticePersonnelInfo.getOpt();
            int i12 = i11;
            String id2 = noticePersonnelInfo.getId();
            String ext = noticePersonnelInfo.getExt();
            ArrayList arrayList9 = arrayList8;
            if (type == 1) {
                if (name != null && puid != null) {
                    ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
                    contactPersonInfo.setName(name);
                    contactPersonInfo.setPuid(puid);
                    if (isEdit || !C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), puid)) {
                        arrayList3.add(contactPersonInfo);
                    }
                }
            } else if (type == 2) {
                Group group = new Group();
                group.setName(name);
                group.setId(circleId);
                arrayList4.add(group);
            } else if (type == 3) {
                ContactsDepartmentInfo contactsDepartmentInfo = new ContactsDepartmentInfo();
                contactsDepartmentInfo.setName(name);
                contactsDepartmentInfo.setId(deptId);
                arrayList5.add(contactsDepartmentInfo);
            } else if (type == 4) {
                Clazz clazz = new Clazz();
                clazz.name = name;
                clazz.f23564id = clazzId;
                arrayList6.add(clazz);
            } else if (type == 6) {
                AttChatGroup attChatGroup = new AttChatGroup();
                attChatGroup.setGroupName(name);
                attChatGroup.setGroupId(chatId);
                arrayList7.add(attChatGroup);
            } else {
                CommonReceiver commonReceiver = new CommonReceiver();
                commonReceiver.setType(type);
                commonReceiver.setId(id2);
                commonReceiver.setName(name);
                commonReceiver.setExt(ext);
                commonReceiver.setOpt(opt);
                arrayList = arrayList9;
                arrayList.add(commonReceiver);
                i11 = i12 + 1;
                arrayList2 = infos;
                arrayList8 = arrayList;
            }
            arrayList = arrayList9;
            i11 = i12 + 1;
            arrayList2 = infos;
            arrayList8 = arrayList;
        }
        selPersonInfo.list_person.addAll(arrayList3);
        selPersonInfo.list_group.addAll(arrayList4);
        selPersonInfo.list_dept.addAll(arrayList5);
        selPersonInfo.list_clazz.addAll(arrayList6);
        selPersonInfo.list_chat_group.addAll(arrayList7);
        selPersonInfo.list_common.addAll(arrayList8);
    }

    /* renamed from: Qc */
    public final void m77251Qc(ValueCallback<String> callback, String data) {
        this.f71723p1.m30253R0(data, callback);
        NoticeInfo noticeInfo = this.f71718n;
        if (noticeInfo != null && noticeInfo.getReply() != null) {
            this.f71723p1.m30254R1(m77211wc(this.f71718n.getReply()));
        }
        m77240Kd();
    }

    /* renamed from: Rc */
    public final void m77252Rc(boolean isUpdateContent, boolean isPreload) {
        NoticeInfo noticeInfo;
        if (this.f71721o1 == null || (noticeInfo = this.f71718n) == null) {
            return;
        }
        C7988k0 c7988k0 = this.f71723p1;
        if (c7988k0 != null && noticeInfo != null) {
            c7988k0.m30299g2(this.f71718n.getCreaterPuid() + "");
        }
        m77288nc(isUpdateContent, new C19552p(isUpdateContent, isPreload));
    }

    /* renamed from: Sc */
    public boolean m77253Sc() {
        return this.f71742z == C10883e.f36823G;
    }

    /* renamed from: Sd */
    public final void m77254Sd() {
        ViewTopicReplyListFooter viewTopicReplyListFooter = new ViewTopicReplyListFooter(this.f71677W);
        this.f71730t = viewTopicReplyListFooter;
        viewTopicReplyListFooter.m61082i("");
        this.f71730t.m61083j("");
        this.f71730t.setTopicReplyListFooterListener(new C19542k());
        this.f71728s.addFooterView(this.f71730t);
        this.f71728s.mo107119c();
        this.f71728s.setOnRefreshListener(new C19564v());
        this.f71728s.setOnScrollListener(new C19535g0());
        ShowNoticeAdapter showNoticeAdapter = new ShowNoticeAdapter(this.f71677W, this.f71732u, null);
        this.f71734v = showNoticeAdapter;
        this.f71728s.setAdapter((BaseAdapter) showNoticeAdapter);
        this.f71734v.m77039m0(this.f71694b2);
        TopicReplyOrder topicReplyOrder = new TopicReplyOrder();
        this.f71632B = topicReplyOrder;
        topicReplyOrder.setId(this.f71720o);
        this.f71632B.setType(0);
        this.f71632B.setOrders(1);
        this.f71734v.m77046t0(this.f71632B);
        this.f71734v.m61326R(new C19537h0());
    }

    /* renamed from: Tc */
    public final boolean m77255Tc() {
        if (this.f71718n == null) {
            return true;
        }
        String puid = AccountManager.m97946E().m97969F().getPuid();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f71718n.getCreaterPuid());
        sb2.append("");
        return (C26117w.m106852d(puid, sb2.toString()) || this.f71718n.getCount_read() == this.f71718n.getCount_all()) ? false : true;
    }

    /* renamed from: Td */
    public final void m77256Td() {
        if (this.f71718n == null) {
            return;
        }
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(9);
        sourceData.setChatAttachment(C13449m.m51856q((NoticeInfo) C22765e0.m91329a(this.f71718n)));
        C13449m.m51823M(this.f71677W, sourceData);
    }

    /* renamed from: Uc */
    public final boolean m77257Uc() {
        NoticeInfo noticeInfo = this.f71718n;
        return noticeInfo != null && noticeInfo.getRecycle() == 1;
    }

    /* renamed from: Vc */
    public final boolean m77258Vc() {
        NoticeInfo noticeInfo = this.f71718n;
        if (noticeInfo != null && noticeInfo.getReceiverArray() != null) {
            int type = 0;
            for (int i11 = 0; i11 < this.f71718n.getReceiverArray().size(); i11++) {
                type = this.f71718n.getReceiverArray().get(i11).getType();
            }
            if (this.f71718n.getReceiverArray().size() != 1 || type != 1 || this.f71718n.getTocc() != null) {
                C22775j0.m91371j(getContext(), "isShowReply", "0");
            } else if ((this.f71718n.getSourceType() == 1000 && "1".equals(this.f71718n.getLetterMode())) || this.f71718n.getSourceType() == 4000) {
                if (this.f71718n.getSend_sign() == 0) {
                    C22775j0.m91371j(getContext(), "isShowReply", "1");
                } else {
                    C22775j0.m91371j(getContext(), "isShowReply", "2");
                }
                return false;
            }
            if (this.f71718n.getReceiverArray().size() == 1 && this.f71718n.getTocc() == null) {
                Iterator<NoticePersonnelInfo> it = this.f71718n.getReceiverArray().iterator();
                while (it.hasNext()) {
                    if (C26117w.m106852d(m77295tc(), it.next().getUserId())) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    /* renamed from: Vd */
    public final void m77259Vd() {
        NoticeInfo noticeInfo = this.f71718n;
        if (noticeInfo == null || noticeInfo.getStatus() == -1) {
            return;
        }
        Intent intent = new Intent(getActivity(), (Class<?>) NoticeReadersActivity.class);
        C12265d.m47318b().m47322e("notice", (NoticeInfo) C22765e0.m91329a(this.f71718n));
        C12265d.m47318b().m47322e("noticeSendAuthInfo", (NoticeSendAuthInfo) C22765e0.m91329a(this.f71660O1));
        startActivityForResult(intent, 65287);
    }

    @Override // com.chaoxing.mobile.note.widget.NoteDetailWebView.InterfaceC18856b
    /* renamed from: W0 */
    public boolean mo59873W0() {
        if (this.f71718n == null) {
            return false;
        }
        String puid = AccountManager.m97946E().m97969F().getPuid();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f71718n.getCreaterPuid());
        sb2.append("");
        return !C26117w.m106852d(puid, sb2.toString());
    }

    /* renamed from: Wd */
    public final void m77260Wd() {
        Intent intent = this.f71718n.getIsRtf() == 1 ? new Intent(this.f71677W, (Class<?>) CreateNoticeEditorActivity.class) : new Intent(this.f71677W, (Class<?>) CreateNoticeActivity2.class);
        Bundle bundle = new Bundle();
        bundle.putInt(C10883e.f36843a, C10883e.f36842Z);
        C12265d.m47318b().m47322e("replyNotice", C22765e0.m91329a(this.f71718n));
        bundle.putBoolean("canChangeReceiver", true);
        bundle.putString("title", this.f71718n.getTitle());
        intent.putExtras(bundle);
        startActivityForResult(intent, 18);
    }

    /* renamed from: Yc */
    public final void m77262Yc() {
        m77264Zc(0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x00d8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[LOOP:0: B:20:0x008a->B:70:?, LOOP_END, SYNTHETIC] */
    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment.InterfaceC14603t
    /* renamed from: Z8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo56371Z8(Bundle bundle) {
        TopicReply next;
        if (this.f71739x1 != null) {
            getChildFragmentManager().beginTransaction().remove(this.f71739x1).commitAllowingStateLoss();
        }
        this.f71739x1 = null;
        this.f71741y1.setVisibility(8);
        if (C8104e.m30969l().m30986t()) {
            C8163b.m31316i(this.f71677W.getWindow(), C8104e.m30969l().m30982p(), -1, true);
        } else {
            C8163b.m31317j(this.f71677W.getWindow(), -1, true);
        }
        ((ViewGroup.MarginLayoutParams) this.f71728s.getLayoutParams()).bottomMargin = (int) C6514d.m23592a(this.f71677W, 45.0f);
        this.f71641F.setVisibility(0);
        this.f71645H.setVisibility(0);
        if (bundle != null) {
            TopicReply topicReply = (TopicReply) bundle.getParcelable("reply");
            if (topicReply == null) {
                return;
            }
            TopicReply topicReply2 = this.f71639E;
            if (topicReply2 == null) {
                if (this.f71740y != null) {
                    Iterator<TopicReply> it = this.f71732u.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        TopicReply next2 = it.next();
                        List<TopicReply> second_data = next2.getSecond_data();
                        if (next2.getId() == this.f71740y.getId() || second_data == null) {
                            next = next2;
                            if (next.getId() != this.f71740y.getId()) {
                                if (!next.equals(next2)) {
                                    TopicReply topicReply3 = new TopicReply();
                                    topicReply3.setReplyToUid(this.f71740y.getCreater_id());
                                    topicReply3.setReplyToPuid(this.f71740y.getCreaterPuid());
                                    topicReply3.setReplyToName(this.f71740y.getCreater_name());
                                    topicReply.setReplyTo(topicReply3);
                                }
                                if (next2.getSecond_data() == null) {
                                    next2.setSecond_data(new ArrayList());
                                }
                                next2.getSecond_data().add(topicReply);
                                next2.setExpend(true);
                            }
                        } else {
                            Iterator<TopicReply> it2 = second_data.iterator();
                            while (it2.hasNext()) {
                                next = it2.next();
                                if (next.getId() == this.f71740y.getId()) {
                                    break;
                                }
                            }
                            next = next2;
                            if (next.getId() != this.f71740y.getId()) {
                            }
                        }
                    }
                } else {
                    this.f71732u.add(topicReply);
                    m77135Zd();
                }
                if (this.f71740y == null) {
                    NoticeInfo noticeInfo = this.f71718n;
                    noticeInfo.setReply_count(noticeInfo.getReply_count() + 1);
                }
                this.f71734v.notifyDataSetChanged();
                this.f71740y = null;
                this.f71647I.setHint(getString(C8207R.string.topic_review));
                if (this.f71702f1) {
                    this.f71730t.setLoadMoreEnable(true);
                } else {
                    this.f71730t.setLoadMoreEnable(false);
                    if (this.f71732u.size() == 0) {
                        this.f71730t.m61082i(getString(C8207R.string.something_xuexitong_NoCommentsFound));
                        this.f71734v.m77043q0(8);
                        if (this.f71718n.getPraise_users() == null || this.f71718n.getPraise_users().isEmpty()) {
                            this.f71734v.m77040n0(8);
                        }
                    } else {
                        m77302xd();
                        this.f71734v.m77040n0(0);
                        if (this.f71732u.size() > 1) {
                            this.f71734v.m77043q0(0);
                        } else {
                            this.f71734v.m77043q0(8);
                        }
                    }
                }
            } else {
                topicReply2.setContent(topicReply.getContent());
                this.f71639E.setImg_data(topicReply.getImg_data());
                this.f71639E.setUpdateText(topicReply.getUpdateText());
                this.f71639E.setAtTo(topicReply.getAtTo());
                if (topicReply.getAttachment() != null && topicReply.getAttachment().size() > 0) {
                    this.f71639E.setAttachment(topicReply.getAttachment());
                }
                this.f71734v.notifyDataSetChanged();
                this.f71647I.setHint(getString(C8207R.string.topic_review));
                this.f71639E = null;
                this.f71740y = null;
            }
            m77142bd();
        } else {
            this.f71647I.setHint(getString(C8207R.string.topic_review));
            this.f71639E = null;
            this.f71740y = null;
        }
        m77128Xc();
    }

    /* renamed from: Zc */
    public final void m77264Zc(long updateTime) {
        String str;
        String str2;
        String idCode;
        String str3 = null;
        if (C26117w.m106865q(this.f71724q)) {
            if (C26117w.m106865q(this.f71722p)) {
                NoticeInfo noticeInfo = this.f71718n;
                if (noticeInfo != null) {
                    idCode = noticeInfo.getIdCode();
                } else {
                    str = null;
                    str2 = null;
                }
            } else {
                idCode = this.f71722p;
            }
            str = idCode;
            str2 = null;
        } else {
            str2 = this.f71724q;
            str = null;
        }
        this.f71738x.setVisibility(8);
        if (!this.f71680X) {
            this.f71736w.setVisibility(0);
        }
        NoticeViewModel noticeViewModel = this.f71719n1;
        NoticeInfo noticeInfo2 = this.f71718n;
        int sendTag = noticeInfo2 == null ? 0 : noticeInfo2.getSendTag();
        if (this.f71720o != 0) {
            str3 = this.f71720o + "";
        }
        noticeViewModel.m77480o(sendTag, str3, str, C26117w.m106867s(this.f71667R1) ? "" : this.f71667R1, str2, "1080", updateTime).observe(this, new C19532f(updateTime));
    }

    /* renamed from: ac */
    public final void m77265ac(SelPersonInfo selPersonInfo) {
        ContactsDepartmentInfo contactsDepartmentInfo = new ContactsDepartmentInfo();
        contactsDepartmentInfo.setName(this.f71718n.getCreaterName());
        contactsDepartmentInfo.setId(this.f71718n.getIssuingDeptId());
        contactsDepartmentInfo.setOpen(2);
        selPersonInfo.list_dept.add((SelPersonInfo.ArrayListObj<ContactsDepartmentInfo>) contactsDepartmentInfo);
    }

    /* renamed from: ad */
    public final void m77266ad() {
        this.f71719n1.m77477l(this.f71720o, this.f71690a1).observe(getViewLifecycleOwner(), new C19530e());
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: b9 */
    public LiveStatus mo29564b9(Attachment attachment) {
        return this.f71638D1.m29273h(attachment.getCid());
    }

    /* renamed from: be */
    public void m77267be(String url) {
        Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + url));
        intent.addFlags(268435456);
        this.f71677W.startActivity(intent);
    }

    /* renamed from: cc */
    public final void m77268cc(SelPersonInfo selPersonInfo, boolean isOpen) {
        ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
        contactPersonInfo.setName(C24207u.m98746M(this.f71677W).m98813Z(this.f71718n.getCreaterPuid() + "", this.f71718n.getCreaterName()));
        contactPersonInfo.setPuid(this.f71718n.getCreaterPuid() + "");
        contactPersonInfo.setOpen(isOpen ? 2 : 0);
        selPersonInfo.list_person.add((SelPersonInfo.ArrayListObj<ContactPersonInfo>) contactPersonInfo);
    }

    /* renamed from: de */
    public final Resource m77269de(NoticeInfo noticeInfo) {
        ResNotice resNotice = new ResNotice();
        resNotice.setCreaterId(noticeInfo.getCreaterId() + "");
        resNotice.setCreaterName(noticeInfo.getCreaterName());
        resNotice.setCreaterPuid(noticeInfo.getCreaterPuid() + "");
        resNotice.setId(noticeInfo.getId());
        String title = noticeInfo.getTitle();
        if (C26117w.m106865q(title)) {
            title = ForwardHeader.m51625Q(noticeInfo.getContent());
        }
        if (C26117w.m106865q(title) && C26117w.m106865q(noticeInfo.getContent())) {
            title = "未命名通知";
        }
        resNotice.setTitle(title);
        resNotice.setIdCode(noticeInfo.getIdCode());
        resNotice.setLogo(noticeInfo.getLogo());
        resNotice.setInsertTime(noticeInfo.getInsertTime());
        resNotice.setSourceType(noticeInfo.getSourceType());
        resNotice.setShareUrl(noticeInfo.getShareUrl());
        Resource resource = new Resource();
        resource.setKey(noticeInfo.getId() + "");
        resource.setCataid("100000028");
        resource.setContent(C41243d.m166798a().m107913D(resNotice));
        return resource;
    }

    @Override // com.chaoxing.libhtmleditor.manager.C7694k.a
    /* renamed from: e8 */
    public void mo29277e8(String id2, LiveStatus lStatus) {
        String strM107913D;
        if (this.f71723p1 != null) {
            try {
                strM107913D = C41243d.m166798a().m107913D(lStatus);
            } catch (Exception unused) {
                strM107913D = "";
            }
            if (C26117w.m106867s(strM107913D)) {
                return;
            }
            this.f71723p1.m30229J2(id2, strM107913D);
        }
    }

    /* renamed from: ec */
    public void m77270ec() {
        this.f71693b1.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserverOnPreDrawListenerC19538i());
    }

    /* renamed from: ee */
    public final void m77272ee() {
        Intent intent = new Intent(this.f71677W, (Class<?>) NoticeUnreadActivity.class);
        Bundle bundle = new Bundle();
        C12265d.m47318b().m47322e("notice", (NoticeInfo) C22765e0.m91329a(this.f71718n));
        bundle.putBoolean("read", false);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    /* renamed from: fc */
    public final boolean m77273fc() {
        NoticeInfo noticeInfo;
        return (!this.f71733u1 || (noticeInfo = this.f71718n) == null || noticeInfo.getSourceType() > 4002 || this.f71718n.getSend_sign() != 1 || this.f71718n.getStatus() == 1 || this.f71718n.isGrayReadTag() || this.f71718n.getCount_read() == this.f71718n.getCount_all()) ? false : true;
    }

    /* renamed from: gc */
    public void m77275gc(Clazz clazz) {
        if (clazz == null) {
            return;
        }
        ChatCourseInfo chatCourseInfo = new ChatCourseInfo();
        this.f71700e1 = chatCourseInfo;
        chatCourseInfo.setChatid(clazz.chatid);
        this.f71700e1.setClassid(clazz.f23564id);
        this.f71700e1.setBbsid(clazz.bbsid);
        this.f71700e1.setClassscore(clazz.classscore);
        Course course = clazz.course;
        if (course == null) {
            return;
        }
        int i11 = course.role;
        if (i11 == 1 || i11 == 2 || i11 == 3) {
            this.f71700e1.setIsTeacher(true);
        }
        this.f71700e1.setCourseid(clazz.course.f23564id);
        this.f71700e1.setTeacherfactor(clazz.course.teacherfactor);
        this.f71700e1.setCoursename(clazz.course.name);
        this.f71700e1.setImageUrl(clazz.course.imageurl);
        this.f71700e1.setIsCourseSquare(clazz.course.isCourseSquare);
        this.f71700e1.setCourseSquareUrl(clazz.course.courseSquareUrl);
    }

    /* renamed from: gd */
    public final void m77276gd(String focusPosition) {
        SelPersonInfo selPersonInfo = new SelPersonInfo();
        SelPersonInfo selPersonInfo2 = new SelPersonInfo();
        NoticeInfo noticeInfo = this.f71718n;
        if (noticeInfo != null) {
            if (noticeInfo.getReceiverArray() != null) {
                m77250Pd(this.f71718n.getReceiverArray(), selPersonInfo, true);
            }
            if (this.f71718n.getTocc() != null) {
                m77250Pd(this.f71718n.getTocc(), selPersonInfo2, true);
            }
        }
        m77228Dc(selPersonInfo, selPersonInfo2, focusPosition);
    }

    /* renamed from: ic */
    public void m77278ic(NoticeInfo noticeInfo, int opt) {
        if (C33328b.m135101a(this.f71677W)) {
            C19068h c19068hM75045a = C19068h.m75045a();
            Activity activity = this.f71677W;
            this.f71703f2 = c19068hM75045a.m75046b(activity, activity, this.f71705g2);
            EventBus.getDefault().post(new C33984f(this.f71699d2));
            this.f71703f2.setOnClickListener(new ViewOnClickListenerC19543k0(noticeInfo));
            C8104e.m30969l().m30971d(this.f71707h2);
        }
    }

    public void initView(View view) {
        View viewFindViewById = view.findViewById(C8207R.id.reply_bg);
        this.f71741y1 = viewFindViewById;
        viewFindViewById.setVisibility(8);
        View viewFindViewById2 = view.findViewById(C8207R.id.reply_viewLoading);
        this.f71743z1 = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        TextView textView = (TextView) this.f71743z1.findViewById(C8207R.id.tvLoading);
        this.f71631A1 = textView;
        textView.setText(C8207R.string.note_repley_isending);
        this.f71741y1.setOnClickListener(this);
        ImageView imageView = (ImageView) view.findViewById(C8207R.id.to_top);
        this.f71666R = imageView;
        imageView.setOnClickListener(this);
        this.f71708i = (TextView) view.findViewById(C8207R.id.tvTitle);
        if (C26117w.m106867s(this.f71684Y0)) {
            this.f71708i.setText(this.f71659O);
        } else {
            this.f71708i.setText(this.f71684Y0);
        }
        TextView textView2 = (TextView) view.findViewById(C8207R.id.tvTitle2);
        this.f71693b1 = textView2;
        textView2.setTextColor(Color.parseColor(WheelView.f45509w));
        this.f71693b1.setOnClickListener(this);
        this.f71710j = (TextView) view.findViewById(C8207R.id.btnLeft);
        this.f71712k = (TextView) view.findViewById(C8207R.id.btnRight);
        this.f71714l = (TextView) view.findViewById(C8207R.id.btnRight2);
        this.f71716m = (TextView) view.findViewById(C8207R.id.btnCollection);
        this.f71675V0 = (LinearLayout) view.findViewById(C8207R.id.iv_dealt);
        this.f71678W0 = (LinearLayout) view.findViewById(C8207R.id.iv_reply);
        this.f71675V0.setOnClickListener(this);
        this.f71678W0.setOnClickListener(this);
        this.f71681X0 = (LinearLayout) view.findViewById(C8207R.id.ll_btn);
        if (ServiceAppConfig.getCurConfig().getNoSendXxtMail() == 1) {
            this.f71678W0.setVisibility(8);
        }
        this.f71645H = view.findViewById(C8207R.id.bottomBar);
        TextView textView3 = (TextView) view.findViewById(C8207R.id.etReplyText);
        this.f71647I = textView3;
        textView3.setHint(getString(C8207R.string.topic_review));
        this.f71641F = view.findViewById(C8207R.id.line);
        this.f71634C = (TextView) view.findViewById(C8207R.id.tvImageCount);
        this.f71653L = (Button) view.findViewById(C8207R.id.btnShare);
        Button button = (Button) view.findViewById(C8207R.id.btnPraise);
        this.f71649J = button;
        button.setContentDescription("点赞");
        this.f71647I.setOnClickListener(this.f71691a2);
        this.f71649J.setOnClickListener(this.f71691a2);
        this.f71653L.setOnClickListener(this.f71691a2);
        this.f71653L.setVisibility(8);
        if (this.f71742z == C10883e.f36816B) {
            this.f71653L.setVisibility(8);
        }
        this.f71728s = (TopicListView) view.findViewById(C8207R.id.lvTopic);
        m77254Sd();
        View viewFindViewById3 = view.findViewById(C8207R.id.viewLoading);
        this.f71736w = viewFindViewById3;
        viewFindViewById3.setVisibility(8);
        View viewFindViewById4 = view.findViewById(C8207R.id.viewReload);
        this.f71738x = viewFindViewById4;
        viewFindViewById4.setVisibility(8);
        ViewGroup viewGroup = (ViewGroup) view.findViewById(C8207R.id.rlLoadAll);
        this.f71664Q = viewGroup;
        viewGroup.setOnClickListener(this.f71691a2);
        this.f71738x.setOnClickListener(this.f71691a2);
        ImageView imageView2 = (ImageView) view.findViewById(C8207R.id.btnSelectImage);
        this.f71655M = imageView2;
        imageView2.setOnClickListener(this.f71691a2);
        this.f71651K = (TextView) view.findViewById(C8207R.id.tv_praise_count);
        Button button2 = (Button) this.f71645H.findViewById(C8207R.id.btn_smilies);
        this.f71692b0 = button2;
        button2.setVisibility(8);
        this.f71692b0.setOnClickListener(this.f71691a2);
        this.f71710j.setVisibility(0);
        this.f71710j.setContentDescription(getString(C8207R.string.back));
        this.f71710j.setOnClickListener(this);
        this.f71712k.setCompoundDrawablesWithIntrinsicBounds(C8207R.mipmap.public_ic_share_blue_24dp, 0, 0, 0);
        this.f71712k.setContentDescription("分享");
        this.f71712k.setOnClickListener(this);
        this.f71716m.setOnClickListener(this);
        this.f71715l1 = (ScreenCastController) view.findViewById(C8207R.id.screen_control);
        TextView textView4 = (TextView) view.findViewById(C8207R.id.errorMsgTips);
        this.f71669S1 = textView4;
        textView4.setVisibility(8);
        this.f71671T1 = view.findViewById(C8207R.id.viewToolbar);
    }

    /* renamed from: jc */
    public void m77280jc(TopicReply reply) {
        this.f71736w.setVisibility(0);
        this.f71719n1.m77457J(this.f71718n.getIdCode() + "", reply.getId() + "", this.f71718n.getUuid()).observe(this, new C19570y(reply));
    }

    @Override // com.chaoxing.mobile.note.widget.NoteDetailWebView.InterfaceC18856b
    /* renamed from: k1 */
    public void mo59892k1() {
        m77226Bd("notice", this.f71718n.getId(), this.f71718n.getIdCode(), m77303yc(this.f71718n));
    }

    /* renamed from: kc */
    public final void m77283kc(String focusPosition) {
        NoticeInfo noticeInfo;
        if (this.f71742z != C10883e.f36816B && (noticeInfo = this.f71718n) != null && noticeInfo.getSend_sign() == 1 && this.f71718n.getSourceType() <= 4002) {
            m77292rc(focusPosition);
        }
    }

    /* renamed from: kd */
    public final void m77284kd() {
        C17267s.m66914h(this.f71677W, 1, new Gson().m107913D(C13449m.m51856q((NoticeInfo) C22765e0.m91329a(this.f71718n))));
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment.InterfaceC14603t
    /* renamed from: l7 */
    public void mo56373l7(int visible) {
        this.f71743z1.setVisibility(visible);
    }

    @Override // com.chaoxing.mobile.app.BaseFragment2
    /* renamed from: l9 */
    public void mo29604l9() {
        if (C26119y.m106919e0(this.f71677W)) {
            return;
        }
        this.f71640E1.postDelayed(new RunnableC19563u0(), 150L);
    }

    /* renamed from: nc */
    public final void m77288nc(boolean isUpdateContent, final ValueCallback<String> callback) {
        NoticeInfo noticeInfo = this.f71718n;
        if (noticeInfo == null) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
                return;
            }
            return;
        }
        String strM77293sc = m77293sc(noticeInfo, isUpdateContent);
        if (isUpdateContent) {
            m77161hc(strM77293sc, new ValueCallback() { // from class: com.chaoxing.mobile.notify.ui.h1
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    this.f71915a.m77251Qc(callback, (String) obj);
                }
            });
        } else {
            m77251Qc(callback, strM77293sc);
        }
    }

    /* renamed from: od */
    public final void m77289od() {
        C14125v.m54296k(this.f71677W, this.f71718n.getReceiverArray().get(0).getCircleId(), null, null);
    }

    /* renamed from: pc */
    public Intent m77290pc() {
        return this.f71695c0;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00f5  */
    /* renamed from: sc */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m77293sc(NoticeInfo noticeInfo, boolean z11) {
        int i11;
        int i12;
        HashMap map = new HashMap();
        map.put("webtype", 3);
        map.put("title", noticeInfo.getTitle());
        String strM74968c = C19065e.m74966a().m74968c(String.valueOf(noticeInfo.getCreaterPuid()));
        if (C26117w.m106867s(strM74968c)) {
            strM74968c = noticeInfo.getCreaterName();
        }
        map.put("createrName", strM74968c);
        map.put("insertTime", C10025l.m38273f(noticeInfo.getInsertTime()));
        map.put("insertTimestamp", Long.valueOf(noticeInfo.getInsertTime()));
        map.put("receiverArray", m77298vc(noticeInfo.getReceiverArray()));
        map.put("tocc", m77298vc(noticeInfo.getTocc()));
        map.put("count_read", Integer.valueOf(noticeInfo.getCount_read()));
        map.put("count_all", Integer.valueOf(noticeInfo.getCount_all()));
        map.put("rtf_content", noticeInfo.getRtf_content());
        map.put("sourceType", Integer.valueOf(noticeInfo.getSourceType()));
        map.put(C33666o.f128692Z, Boolean.valueOf(noticeInfo.isGrayReadTag()));
        map.put("status", Integer.valueOf(noticeInfo.getStatus()));
        if (this.f71630A == C10883e.f36891y) {
            if ((this.f71718n.getCreaterPuid() + "").equals(AccountManager.m97946E().m97969F().getPuid())) {
                i11 = 1;
                i12 = 1;
            } else {
                i11 = 0;
                i12 = 0;
            }
        }
        int i13 = (noticeInfo.getExtendParam() == null || noticeInfo.getExtendParam().getShowRead() != 1) ? i12 : 0;
        map.put("hasReceiver", Integer.valueOf(i11));
        map.put("hasSendsign", Integer.valueOf(i13));
        map.put("send_sign", Integer.valueOf(noticeInfo.getSend_sign()));
        map.put("isRefreshContent", Integer.valueOf(!z11 ? 1 : 0));
        map.put("extendParam", noticeInfo.getExtendParam());
        this.f71638D1.m29275j(noticeInfo.getList_attachment());
        return C41243d.m166798a().m107913D(map);
    }

    /* renamed from: sd */
    public final void m77294sd() {
        NoticeOperInfo noticeOperInfoM136164k = this.f71709i1.m136164k(this.f71718n.getId() + "");
        if (noticeOperInfoM136164k == null || noticeOperInfoM136164k.getIsread() != 1) {
            m77246Nd();
            return;
        }
        this.f71718n.setIsread(1);
        this.f71718n.setRedDot(1);
        this.f71718n.setCount_read(m77255Tc() ? this.f71718n.getCount_read() + 1 : this.f71718n.getCount_read());
        this.f71706h1.m136144s0(this.f71718n, AccountManager.m97946E().m97969F().getPuid());
    }

    /* renamed from: tc */
    public final String m77295tc() {
        NoticeInfo noticeInfo = this.f71718n;
        if (noticeInfo == null) {
            return "";
        }
        List<IssuingArray> issuingArray = noticeInfo.getIssuingArray();
        if (!C33960f.m137131g(issuingArray)) {
            for (IssuingArray issuingArray2 : issuingArray) {
                if (issuingArray2.getCheck() == 1) {
                    return issuingArray2.getId();
                }
            }
        }
        return "";
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: u3 */
    public void mo29645u3(String url) {
        C22799v0.m91519a(this.f71677W, url);
    }

    /* renamed from: ud */
    public final void m77297ud() {
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.m24858C(getString(C8207R.string.message_notice_recall_message)).m24869N(getString(C8207R.string.message_notice_recall), new DialogInterfaceOnClickListenerC19531e0()).m24864I(getString(C8207R.string.comment_cancle), null);
        customerDialog.show();
        C6778g.m24682d().m24683a(customerDialog);
    }

    /* renamed from: vd */
    public final void m77299vd(int type, int noticeId, long replyId, String isPraise) {
        NoticePraiseOperInfo noticePraiseOperInfoM136174k = this.f71711j1.m136174k(type, noticeId, replyId);
        if (noticePraiseOperInfoM136174k != null) {
            if (C26117w.m106852d(noticePraiseOperInfoM136174k.getIsPraise(), isPraise)) {
                return;
            }
            this.f71711j1.m136171h(type, noticeId, replyId);
            return;
        }
        NoticePraiseOperInfo noticePraiseOperInfo = new NoticePraiseOperInfo();
        noticePraiseOperInfo.setInsert_time(System.currentTimeMillis());
        noticePraiseOperInfo.setType(type);
        noticePraiseOperInfo.setReplyId(replyId);
        noticePraiseOperInfo.setNoticeId(noticeId);
        noticePraiseOperInfo.setIsPraise(isPraise);
        this.f71711j1.m136175m(noticePraiseOperInfo);
    }

    /* renamed from: wd */
    public final void m77300wd() {
        NoticeOperInfo noticeOperInfoM75105w = this.f71713k1.m75105w(this.f71718n, 1);
        if (noticeOperInfoM75105w != null) {
            this.f71709i1.m136166n(noticeOperInfoM75105w);
            C35157c.m139515a(this.f71677W.getApplicationContext(), "===insertRecord===" + noticeOperInfoM75105w.getId() + "---" + noticeOperInfoM75105w.getIsread());
        }
    }

    /* renamed from: xc */
    public final String m77301xc(TopicReply reply) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("creater_name", reply.getCreater_name());
            jSONObject.put("creater_id", reply.getCreater_id());
            jSONObject.put("createrPuid", reply.getCreaterPuid());
            jSONObject.put("photo", reply.getPhoto());
            jSONObject.put("createrFacility", reply.getCreaterFacility());
            jSONObject.put("create_time", reply.getCreate_time());
            jSONObject.put("content", reply.getContent());
            jSONObject.put("id", reply.getId());
            jSONObject.put("uuid", reply.getUuid());
            jSONObject.put("topic_id", reply.getTopic_id());
            jSONObject.put("parent_id", reply.getParent_id());
            jSONObject.put("floor", reply.getFloor());
            jSONObject.put("updateText", reply.getUpdateText());
            jSONObject.put("top", reply.getTop());
            List<TopicImage> img_data = reply.getImg_data();
            if (img_data != null) {
                JSONArray jSONArray = new JSONArray();
                for (TopicImage topicImage : img_data) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("imgUrl", topicImage.getImgUrl());
                    jSONObject2.put(C40303v.f146804g, topicImage.getLitimg());
                    jSONObject2.put("litWidth", topicImage.getLitWidth());
                    jSONObject2.put("litHeight", topicImage.getLitHeight());
                    jSONObject2.put("width", topicImage.getWidth());
                    jSONObject2.put("height", topicImage.getHeight());
                    jSONArray.put(jSONObject2);
                }
                jSONObject.put("img_data", jSONArray);
            }
            jSONObject.put("atTo", reply.getAtTo());
            jSONObject.put("attachment", reply.getAttachment());
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: yc */
    public final String m77303yc(NoticeInfo noticeInfo) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("createrPuid", noticeInfo.getCreaterPuid());
            jSONObject.put(C33665n.f128659s, noticeInfo.getShareUrl());
            jSONObject.put("idCode", noticeInfo.getIdCode());
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: zc */
    public final void m77304zc() {
        SelPersonInfo selPersonInfo = new SelPersonInfo();
        SelPersonInfo selPersonInfo2 = new SelPersonInfo();
        if (this.f71718n.getSend_sign() == 0) {
            ArrayList<NoticePersonnelInfo> receiverArray = this.f71718n.getReceiverArray();
            ArrayList<NoticePersonnelInfo> arrayList = new ArrayList<>();
            ArrayList<NoticePersonnelInfo> tocc = this.f71718n.getTocc();
            ArrayList<NoticePersonnelInfo> arrayList2 = new ArrayList<>();
            if (receiverArray != null) {
                Iterator<NoticePersonnelInfo> it = receiverArray.iterator();
                while (it.hasNext()) {
                    NoticePersonnelInfo next = it.next();
                    if (C26117w.m106867s(this.f71718n.getIssuingDeptId()) || !C26117w.m106852d(this.f71718n.getIssuingDeptId(), next.getDeptId())) {
                        if (!C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), next.getPuid()) && !C26117w.m106852d(m77295tc(), next.getUserId())) {
                            arrayList.add(next);
                        }
                    }
                }
            }
            m77248Od(arrayList, selPersonInfo);
            if (C26117w.m106867s(this.f71718n.getIssuingDeptId())) {
                m77268cc(selPersonInfo, !C26117w.m106867s(this.f71718n.getIssuingPuid()));
            } else {
                m77265ac(selPersonInfo);
            }
            if (tocc != null) {
                Iterator<NoticePersonnelInfo> it2 = tocc.iterator();
                while (it2.hasNext()) {
                    NoticePersonnelInfo next2 = it2.next();
                    if (!C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), next2.getPuid()) && !C26117w.m106852d(m77295tc(), next2.getUserId())) {
                        arrayList2.add(next2);
                    }
                }
            }
            m77248Od(arrayList2, selPersonInfo2);
        } else {
            if (C26117w.m106867s(this.f71718n.getIssuingDeptId())) {
                m77248Od(this.f71718n.getReceiverArray(), selPersonInfo);
            } else {
                ArrayList<NoticePersonnelInfo> receiverArray2 = this.f71718n.getReceiverArray();
                ArrayList<NoticePersonnelInfo> arrayList3 = new ArrayList<>();
                if (receiverArray2 != null) {
                    Iterator<NoticePersonnelInfo> it3 = receiverArray2.iterator();
                    while (it3.hasNext()) {
                        NoticePersonnelInfo next3 = it3.next();
                        if (!C26117w.m106852d(this.f71718n.getIssuingDeptId(), next3.getDeptId())) {
                            arrayList3.add(next3);
                        }
                    }
                }
                m77248Od(arrayList3, selPersonInfo);
                m77265ac(selPersonInfo);
            }
            m77248Od(this.f71718n.getTocc(), selPersonInfo2);
        }
        m77223Ac(selPersonInfo, selPersonInfo2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ge */
    public void m77158ge() {
        Audio audioM23057F;
        C7988k0 c7988k0;
        if (isResumed()) {
            if (C37911g.m155910D(requireContext()).m155932q().m23289G()) {
                String str = this.f71636C1;
                if (str != null) {
                    C7988k0 c7988k02 = this.f71723p1;
                    if (c7988k02 != null) {
                        c7988k02.m30264V(str);
                        this.f71723p1.m30246P(this.f71636C1);
                    }
                    this.f71636C1 = null;
                    return;
                }
                return;
            }
            if (C37911g.m155910D(requireContext()).m155932q().m23289G() && (audioM23057F = C37911g.m155910D(requireContext()).m155932q().m23292J().m23057F()) != null) {
                String cid = ((Attachment) audioM23057F.getObject()).getCid();
                if (C37911g.m155910D(requireContext()).m155932q().m23292J().m23064M()) {
                    if (!C26117w.m106867s(this.f71636C1) && !C26117w.m106852d(this.f71636C1, cid) && (c7988k0 = this.f71723p1) != null) {
                        c7988k0.m30264V(this.f71636C1);
                        this.f71723p1.m30246P(this.f71636C1);
                    }
                    C7988k0 c7988k03 = this.f71723p1;
                    if (c7988k03 != null) {
                        c7988k03.m30216F1(cid);
                    }
                    this.f71636C1 = cid;
                    return;
                }
                C7988k0 c7988k04 = this.f71723p1;
                if (c7988k04 != null) {
                    c7988k04.m30264V(cid);
                    this.f71723p1.m30246P(cid);
                }
                this.f71636C1 = null;
            }
        }
    }

    /* renamed from: he */
    private void m77162he(String s_praisecount) throws NumberFormatException {
        int i11;
        boolean z11;
        if (!C26117w.m106865q(s_praisecount) && this.f71718n.isShowPraise()) {
            String strM4413d = C2979d.m4413d(0, s_praisecount);
            if (!s_praisecount.endsWith("+")) {
                i11 = Integer.parseInt(s_praisecount);
                z11 = true;
                if (!z11) {
                }
                this.f71651K.setText(strM4413d);
                this.f71651K.setVisibility(0);
                return;
            }
            i11 = 0;
            z11 = false;
            if (!z11 && i11 <= 0) {
                this.f71651K.setVisibility(8);
                return;
            } else {
                this.f71651K.setText(strM4413d);
                this.f71651K.setVisibility(0);
                return;
            }
        }
        if (this.f71718n.getIsPraise() == 0) {
            this.f71651K.setVisibility(8);
        } else {
            this.f71651K.setText("1");
            this.f71651K.setVisibility(0);
        }
    }

    /* renamed from: o9 */
    public static /* synthetic */ void m77179o9(ShowNoticeFragmentNew showNoticeFragmentNew, List list) {
        showNoticeFragmentNew.m77134Zb(list);
        showNoticeFragmentNew.f71679W1.m102709u();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: qd */
    public void m77190qd(TopicReply reply) {
        String str;
        ShowNoticeFragmentNew showNoticeFragmentNew;
        if (CommonUtils.isFastClick()) {
            return;
        }
        if (reply.getIsPraise() == 0) {
            str = "1";
        } else {
            str = "-1";
        }
        if (!C33960f.m137136l(this.f71677W)) {
            showNoticeFragmentNew = this;
            showNoticeFragmentNew.m77299vd(1, this.f71720o, reply.getId(), str);
        } else {
            showNoticeFragmentNew = this;
            showNoticeFragmentNew.f71719n1.m77470e("1", reply.getId() + "", str).observe(this, new C19523a0(reply, str));
        }
        if (reply.getIsPraise() == 0) {
            reply.setIsPraise(1);
            reply.addS_praisecount(1);
            showNoticeFragmentNew.f71734v.notifyDataSetChanged();
        } else {
            reply.setIsPraise(0);
            reply.delS_praisecount(1);
            showNoticeFragmentNew.f71734v.notifyDataSetChanged();
        }
    }

    /* renamed from: zd */
    private void m77222zd(Resource resource) {
        C21593y.m85393s(getActivity(), resource, new C19522a());
    }

    /* renamed from: Ad */
    public final void m77224Ad() {
        C6335d.m22919d().mo22909i(f71619i2, "replyNotice...");
        if (this.f71662P0 == null) {
            ViewOnClickListenerC19729e viewOnClickListenerC19729e = new ViewOnClickListenerC19729e(this.f71677W);
            this.f71662P0 = viewOnClickListenerC19729e;
            viewOnClickListenerC19729e.m77713a(new C19524b());
        }
        this.f71662P0.showAtLocation(getView(), 80, 0, 0);
    }

    /* renamed from: Ed */
    public final void m77231Ed(boolean collectioned) {
        C6335d.m22919d().m23008u().mo22909i(f71619i2, "setCollectionButStatue = " + collectioned);
        if (collectioned) {
            C6784m.m24776l(this.f71716m, getText(C8207R.string.common_collectioned));
            this.f71716m.setTextColor(getResources().getColor(C8207R.color.color_8a8b99));
            this.f71716m.setBackgroundResource(C8207R.drawable.radius_8a8b99_corners5_stroke1);
        } else {
            this.f71716m.setBackgroundResource(C8207R.drawable.radius_0099ff_corners5_stroke1);
            C6784m.m24776l(this.f71716m, getText(C8207R.string.common_collection));
            this.f71716m.setTextColor(getResources().getColor(C8207R.color.blue_0099ff));
        }
    }

    /* renamed from: Gd */
    public final void m77233Gd(boolean isUpdateContent, boolean isPreload) {
        m77103Qd(isPreload);
        if (this.f71737w1.getPreloadWebView().m4674x()) {
            m77252Rc(isUpdateContent, isPreload);
        } else {
            this.f71737w1.getPreloadWebView().m4675y();
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: J8 */
    public void mo29491J8(List<String> imageUrl, int position) {
        m77117Ud(position, imageUrl);
    }

    /* renamed from: Jc */
    public final void m77237Jc(C32518b<TData<NoticeReplyTopResult>> response, TopicReply reply) {
        if (response.m132376g()) {
            TData<NoticeReplyTopResult> tData = response.f125855c;
            if (tData != null) {
                if (tData.getResult() == 1) {
                    TopicReply topicReply = this.f71639E;
                    if (topicReply == null) {
                        this.f71643G = true;
                    } else {
                        topicReply.setTop(1 - topicReply.getTop());
                        m77135Zd();
                        this.f71734v.notifyDataSetChanged();
                    }
                } else {
                    C6518a.m23606k(this.f71677W, tData.getErrorMsg()).m23623s();
                }
                this.f71736w.setVisibility(8);
                this.f71639E = null;
                return;
            }
            return;
        }
        if (response.m132373d()) {
            this.f71736w.setVisibility(8);
            this.f71639E = null;
        }
    }

    /* renamed from: Ld */
    public final void m77242Ld(NoticeInfo noticeInfo) {
        try {
            this.f71715l1.setOnOptionListener(new C19534g(ClassCastScreenManager.m101093h(), noticeInfo));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: S7 */
    public void mo29527S7(List<String> imageUrl, int position, int[] downloadArr) {
        m77117Ud(position, imageUrl);
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: U3 */
    public void mo29537U3(String html, int centerX, int y11) {
        if (System.currentTimeMillis() - this.f71727r1 < 500 || this.f71728s.getRefreshState() != 3) {
            return;
        }
        m22178i9().post(new RunnableC19561t0(y11, html, centerX));
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: V5 */
    public void mo29544V5(Attachment attachment, int y11, String id2) {
        if (System.currentTimeMillis() - this.f71727r1 < 500 || this.f71680X) {
            return;
        }
        m22178i9().post(new RunnableC19555q0(y11, attachment));
    }

    /* renamed from: Xd */
    public final void m77261Xd() {
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
            return;
        }
        if (this.f71718n.getReqSendParams() == 1) {
            this.f71719n1.m77450C(this.f71718n.getId() + "", this.f71718n.getIdCode(), this.f71718n.getUuid()).observe(this, new C19528d());
            return;
        }
        m77304zc();
    }

    /* renamed from: Yd */
    public final void m77263Yd() {
        C6335d.m22919d().mo22909i(f71619i2, "showReplyNotice...");
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
            return;
        }
        if (this.f71718n.getSend_sign() == 0) {
            SelPersonInfo selPersonInfo = new SelPersonInfo();
            if (!C26117w.m106867s(this.f71718n.getIssuingDeptId())) {
                m77265ac(selPersonInfo);
            } else {
                m77268cc(selPersonInfo, true ^ C26117w.m106867s(this.f71718n.getIssuingPuid()));
            }
            m77227Cc(selPersonInfo, null);
            return;
        }
        if (this.f71718n.getReqSendParams() == 1) {
            this.f71719n1.m77450C(this.f71718n.getId() + "", this.f71718n.getIdCode(), this.f71718n.getUuid()).observe(this, new C19526c());
            return;
        }
        m77225Bc();
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: c6 */
    public void mo29566c6(String btnName, String value) throws NumberFormatException {
        btnName.getClass();
        switch (btnName) {
            case "BUTTON_COUNT":
                m77259Vd();
                break;
            case "BUTTON_UNRAD":
                m77272ee();
                break;
            case "OPEN_INFORCC":
                ArrayList<NoticePersonnelInfo> tocc = this.f71718n.getTocc();
                int i11 = Integer.parseInt(value);
                if (i11 >= 0 && i11 < tocc.size()) {
                    NoticePersonnelInfo noticePersonnelInfo = tocc.get(i11);
                    if (noticePersonnelInfo.getType() == 1) {
                        m77282je(noticePersonnelInfo.getPuid());
                        break;
                    }
                }
                break;
            case "BUTTON_EDIT":
                m77283kc(null);
                break;
            case "BUTTON_USER":
                m77282je(this.f71718n.getCreaterPuid() + "");
                break;
            case "BUTTON_RETRACT":
                m22178i9().post(new RunnableC19553p0());
                break;
            case "OPEN_GROUP":
                m77289od();
                break;
            case "OPEN_INFOR":
                ArrayList<NoticePersonnelInfo> receiverArray = this.f71718n.getReceiverArray();
                int i12 = Integer.parseInt(value);
                if (i12 >= 0 && i12 < receiverArray.size()) {
                    NoticePersonnelInfo noticePersonnelInfo2 = receiverArray.get(i12);
                    if (noticePersonnelInfo2.getType() == 1) {
                        m77282je(noticePersonnelInfo2.getPuid());
                        break;
                    }
                }
                break;
        }
    }

    /* renamed from: fe */
    public final void m77274fe(NoticeInfo noticeInfo) {
        if (noticeInfo.getReadStatus() == 1) {
            noticeInfo.setReadStatus(0);
            this.f71706h1.m136144s0(noticeInfo, AccountManager.m97946E().m97969F().getPuid());
            C8814z2.m34267t(this.f71677W).m34278L(1, false);
        }
    }

    /* renamed from: hd */
    public final void m77277hd(ButtonInfo buttonInfo) {
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
            return;
        }
        String str = null;
        String strM91367f = C22775j0.m91367f(this.f71677W, "ds", null);
        String strM91367f2 = C22775j0.m91367f(this.f71677W, "noticeId_s", null);
        String strM91367f3 = C22775j0.m91367f(this.f71677W, "noticeUUID_s", "");
        String strM91367f4 = C22775j0.m91367f(this.f71677W, "idCode_s", "");
        if (!C26117w.m106867s(strM91367f)) {
            str = "14";
        }
        this.f71719n1.m77485t(str, strM91367f2, strM91367f4, strM91367f3).observe(this, new C19544l(buttonInfo));
    }

    /* renamed from: jd */
    public final void m77281jd() {
        C6335d.m22919d().m23008u().mo22909i(f71619i2, "onClickCollection...");
        if (this.f71718n != null) {
            this.f71716m.setClickable(false);
            String str = "1";
            boolean zM106852d = C26117w.m106852d(this.f71718n.getCollect(), "1");
            if (zM106852d) {
                str = "0";
            }
            this.f71719n1.m77469d(this.f71718n.getIdCode(), str).observe(getViewLifecycleOwner(), new C19569x0(str, zM106852d));
        }
    }

    /* renamed from: je */
    public final void m77282je(String puid) {
        startActivity(C24702w.m101054a(getContext(), puid));
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: k6 */
    public void mo29600k6(String html, int y11, String src, int position) {
        if (System.currentTimeMillis() - this.f71727r1 < 500 || this.f71728s.getRefreshState() != 3) {
            return;
        }
        m22178i9().post(new RunnableC19557r0(y11, html, src));
    }

    @Override // com.chaoxing.mobile.app.BaseFragment2
    /* renamed from: m9 */
    public void mo29607m9() {
        super.mo29607m9();
        NoticeReplyEditorFragment noticeReplyEditorFragment = this.f71739x1;
        if (noticeReplyEditorFragment != null) {
            noticeReplyEditorFragment.m56329Aa();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0092 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:113:? A[LOOP:0: B:21:0x0044->B:113:?, LOOP_END, SYNTHETIC] */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        C7988k0 c7988k0;
        TopicReply next;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 65281) {
            ShowNoticeAdapter showNoticeAdapter = this.f71734v;
            if (showNoticeAdapter != null) {
                showNoticeAdapter.m61328T(false);
                this.f71734v.notifyDataSetChanged();
                return;
            }
            return;
        }
        if (requestCode == 65285) {
            if (resultCode == -1) {
                TopicReply topicReply = (TopicReply) data.getParcelableExtra("reply");
                if (topicReply != null) {
                    TopicReply topicReply2 = this.f71639E;
                    if (topicReply2 == null) {
                        if (this.f71740y == null) {
                            this.f71732u.add(topicReply);
                            m77135Zd();
                        } else {
                            Iterator<TopicReply> it = this.f71732u.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                TopicReply next2 = it.next();
                                List<TopicReply> second_data = next2.getSecond_data();
                                if (next2.getId() != this.f71740y.getId() && second_data != null) {
                                    Iterator<TopicReply> it2 = second_data.iterator();
                                    while (it2.hasNext()) {
                                        next = it2.next();
                                        if (next.getId() == this.f71740y.getId()) {
                                            break;
                                        }
                                    }
                                    next = next2;
                                    if (next.getId() != this.f71740y.getId()) {
                                    }
                                } else {
                                    next = next2;
                                    if (next.getId() != this.f71740y.getId()) {
                                        if (!next.equals(next2)) {
                                            TopicReply topicReply3 = new TopicReply();
                                            topicReply3.setReplyToUid(this.f71740y.getCreater_id());
                                            topicReply3.setReplyToPuid(this.f71740y.getCreaterPuid());
                                            topicReply3.setReplyToName(this.f71740y.getCreater_name());
                                            topicReply.setReplyTo(topicReply3);
                                        }
                                        if (next2.getSecond_data() == null) {
                                            next2.setSecond_data(new ArrayList());
                                        }
                                        next2.getSecond_data().add(topicReply);
                                    }
                                }
                            }
                        }
                        if (this.f71740y == null) {
                            NoticeInfo noticeInfo = this.f71718n;
                            noticeInfo.setReply_count(noticeInfo.getReply_count() + 1);
                        }
                        this.f71734v.notifyDataSetChanged();
                        this.f71740y = null;
                        this.f71647I.setHint(getString(C8207R.string.topic_review));
                        if (!this.f71702f1) {
                            this.f71730t.setLoadMoreEnable(false);
                            if (this.f71732u.size() == 0) {
                                this.f71730t.m61082i(getString(C8207R.string.something_xuexitong_NoCommentsFound));
                                this.f71734v.m77043q0(8);
                                if (this.f71718n.getPraise_users() == null || this.f71718n.getPraise_users().isEmpty()) {
                                    this.f71734v.m77040n0(8);
                                }
                            } else {
                                m77302xd();
                                this.f71734v.m77040n0(0);
                                if (this.f71732u.size() > 1) {
                                    this.f71734v.m77043q0(0);
                                } else {
                                    this.f71734v.m77043q0(8);
                                }
                            }
                        } else {
                            this.f71730t.setLoadMoreEnable(true);
                        }
                    } else {
                        topicReply2.setContent(topicReply.getContent());
                        this.f71639E.setImg_data(topicReply.getImg_data());
                        this.f71639E.setUpdateText(topicReply.getUpdateText());
                        this.f71639E.setAtTo(topicReply.getAtTo());
                        if (topicReply.getAttachment() != null && topicReply.getAttachment().size() > 0) {
                            this.f71639E.setAttachment(topicReply.getAttachment());
                        }
                        this.f71734v.notifyDataSetChanged();
                        this.f71647I.setHint(getString(C8207R.string.topic_review));
                        this.f71639E = null;
                        this.f71740y = null;
                    }
                    m77142bd();
                    return;
                }
                return;
            }
            this.f71647I.setHint(getString(C8207R.string.topic_review));
            this.f71639E = null;
            this.f71740y = null;
            return;
        }
        if (requestCode == 65446 && resultCode == -1) {
            this.f71734v.notifyDataSetChanged();
            return;
        }
        if (requestCode == 65286 && resultCode == -1) {
            m77262Yc();
            return;
        }
        if (requestCode == 65287 && resultCode == -1) {
            m77262Yc();
            return;
        }
        if (requestCode == 16 && resultCode == -1) {
            m77262Yc();
            return;
        }
        if (requestCode == 17 && resultCode == -1) {
            m77262Yc();
            return;
        }
        if (requestCode == 18 && resultCode == -1) {
            m77262Yc();
            return;
        }
        if (requestCode == 886 && resultCode == -1 && data != null) {
            long longExtra = data.getLongExtra("playTime", 0L);
            String stringExtra = data.getStringExtra("cid");
            long j11 = longExtra / 1000;
            if (j11 > 0 && !C26117w.m106867s(stringExtra) && (c7988k0 = this.f71723p1) != null) {
                c7988k0.m30300h0(stringExtra, (int) j11);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f71677W = activity;
        C7694k c7694k = new C7694k(activity);
        this.f71638D1 = c7694k;
        c7694k.m29276k(this);
        this.f71670T = C8784t2.m34122d(activity);
        this.f71717m1 = getLoaderManager();
        this.f71706h1 = C33659h.m136085t(this.f71677W);
        this.f71709i1 = C33660i.m136161l(this.f71677W);
        this.f71711j1 = C33661j.m136169l(this.f71677W);
        this.f71713k1 = C19073m.m75081t(this.f71677W);
        this.f71696c1 = C8698c2.m32992l(this.f71677W);
        this.f71657N = C14146h.m54415i(this.f71677W, AccountManager.m97946E().m97969F().getUid());
        this.f71672U = new C16694s1(this.f71677W, this.f71674V);
        this.f71719n1 = (NoticeViewModel) new ViewModelProvider(this).get(NoticeViewModel.class);
        this.f71642F1 = new C18548p();
    }

    @Override // p509d9.InterfaceC32467c
    public boolean onBackPressed() {
        if (C25087b.m102808a()) {
            return false;
        }
        C17377s c17377s = this.f71644G1;
        if (c17377s != null && !c17377s.m67640c()) {
            return false;
        }
        NoticeReplyEditorFragment noticeReplyEditorFragment = this.f71739x1;
        if (noticeReplyEditorFragment != null && noticeReplyEditorFragment.isAdded()) {
            return this.f71739x1.onBackPressed();
        }
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NoticeReplyEditorFragment noticeReplyEditorFragment;
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f71710j) {
            m77239Kc();
            this.f71677W.onBackPressed();
        } else if (v11 == this.f71712k) {
            m77256Td();
        } else if (v11 == this.f71716m) {
            m77281jd();
        } else if (v11 == this.f71664Q) {
            m77124Wc();
            m77241Lc();
        } else if (v11 == this.f71666R) {
            TopicListView topicListView = this.f71728s;
            if (topicListView != null) {
                topicListView.setSelection(0);
                this.f71666R.setVisibility(8);
            }
        } else if (v11 == this.f71675V0) {
            m77284kd();
        } else if (v11 == this.f71678W0) {
            if (!m77258Vc()) {
                m77263Yd();
            } else {
                m77224Ad();
            }
        } else if (v11 == this.f71693b1) {
            ChatCourseInfo chatCourseInfo = this.f71700e1;
            if (chatCourseInfo != null) {
                if (chatCourseInfo.getIsCourseSquare() == 1) {
                    C32300a.m131644a().m131646b().mo4595a(getContext(), new WebLink().setToolbarType(2).setTitle(this.f71700e1.getCoursename()).setUrl(this.f71700e1.getCourseSquareUrl()));
                } else if (this.f71700e1.isTeacher()) {
                    C12274h.m47382b(this.f71677W, C41243d.m166798a().m107913D(this.f71700e1));
                } else {
                    C12274h.m47381a(this.f71677W, C41243d.m166798a().m107913D(this.f71700e1));
                }
            }
        } else if (v11 == this.f71741y1 && (noticeReplyEditorFragment = this.f71739x1) != null) {
            noticeReplyEditorFragment.onBackPressed();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        Bundle arguments = getArguments();
        this.f71726r = arguments;
        if (arguments == null) {
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        this.f71742z = arguments.getInt(C10883e.f36843a);
        this.f71630A = this.f71726r.getInt(C10883e.f36845b);
        if (this.f71742z == C10883e.f36823G) {
            this.f71661P = this.f71726r.getLong(C33668q.f128739i, 0L);
            this.f71635C0 = this.f71726r.getString(RemoteMessageConst.MSGID);
        }
        int i11 = this.f71726r.getInt("sourceType");
        int i12 = this.f71742z;
        if (i12 == C10883e.f36816B) {
            this.f71659O = "作业通知";
        } else if (i12 == C10883e.f36818C) {
            this.f71659O = TopicDiscussionActivity.f71881n2;
        } else if (i11 == 1000) {
            this.f71659O = this.f71677W.getString(C8207R.string.pcenter_letter);
        } else {
            this.f71659O = this.f71677W.getString(C8207R.string.pcenter_contents_Notice);
        }
        this.f71684Y0 = this.f71726r.getString("noticetitle");
        this.f71720o = this.f71726r.getInt(C33668q.f128738h);
        this.f71667R1 = this.f71726r.getString("noticeUUID", "");
        this.f71722p = this.f71726r.getString("idCode");
        this.f71687Z0 = this.f71726r.getInt("folderId");
        this.f71724q = this.f71726r.getString("s_noticeId");
        this.f71690a1 = this.f71726r.getInt("sendTag");
        C19070j.m75056c().m75057a(this.f71720o + "");
        C22775j0.m91371j(this.f71677W, "noticeId_s", this.f71720o + "");
        C22775j0.m91371j(this.f71677W, "noticeUUID_s", this.f71667R1);
        C22775j0.m91371j(this.f71677W, "idCode_s", this.f71722p);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_notice_body, container, false);
        initView(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f71670T.m34134n();
        this.f71672U.m64790p();
        this.f71689a0.shutdownNow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        NoteDetailHeaderView noteDetailHeaderView;
        C25087b.m102814i(getContext());
        AttDomHelper attDomHelper = this.f71679W1;
        if (attDomHelper != null) {
            attDomHelper.m102702n();
        }
        NoteDetailHeaderView noteDetailHeaderView2 = this.f71737w1;
        if (noteDetailHeaderView2 != null && noteDetailHeaderView2.getPreloadWebView().m4667n() == getActivity() && (noteDetailHeaderView = this.f71737w1) != null) {
            noteDetailHeaderView.getPreloadWebView().m4666m(getActivity());
        }
        super.onDestroyView();
        C20402p.m80783c().m80784a();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.f71638D1.mo29272c();
        this.f71638D1.m29276k(null);
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        NoticeInfo noticeInfo = this.f71718n;
        if (noticeInfo != null) {
            m77279id(noticeInfo, 0);
        }
        if (this.f71703f2 != null) {
            C19068h.m75045a().m75047c(this.f71705g2);
            this.f71703f2 = null;
        }
        C25087b.m102812g();
        this.f71670T.m34132l();
        this.f71672U.m64791q();
        C8162a.m31301a(this.f71677W.getCurrentFocus());
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        m77128Xc();
        this.f71670T.m34133m();
        this.f71672U.m64792r();
        if (C8162a.m31302b(this.f71677W)) {
            this.f71641F.setVisibility(0);
        }
        NoticeInfo noticeInfo = this.f71718n;
        if (noticeInfo != null) {
            this.f71697c2 = false;
            m77279id(noticeInfo, 1);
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
        if (!C40551a.m164958a(getContext())) {
            C37911g.m155910D(requireContext()).m155927l(getViewLifecycleOwner(), this.f71676V1);
            C37911g.m155910D(requireContext()).m155929n(getViewLifecycleOwner(), this.f71673U1);
        }
        if (this.f71742z == C10883e.f36823G) {
            m77145cd();
        } else {
            m77266ad();
        }
    }

    /* renamed from: pd */
    public void m77291pd(String uId, String puid) {
        startActivityForResult(C24702w.m101055b(getContext(), puid, uId), 65281);
    }

    /* renamed from: rc */
    public final void m77292rc(String focusPosition) {
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
            return;
        }
        if (this.f71718n.getReqSendParams() == 1) {
            this.f71719n1.m77450C(this.f71718n.getId() + "", this.f71718n.getIdCode(), this.f71718n.getUuid()).observe(this, new C19539i0(focusPosition));
            return;
        }
        m77276gd(focusPosition);
    }

    /* renamed from: td */
    public final void m77296td() {
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
            return;
        }
        this.f71738x.setVisibility(8);
        this.f71736w.setVisibility(0);
        this.f71719n1.m77455H(this.f71720o + "", this.f71718n.getUuid(), this.f71718n.getIdCode()).observe(this, new C19533f0());
    }

    /* renamed from: xd */
    public final void m77302xd() {
        m22178i9().postDelayed(new RunnableC19560t(), 200L);
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: y2 */
    public void mo29658y2(String btnName, String value, String value2) {
        if (!C26117w.m106867s(value2)) {
            m77282je(value2);
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: z5 */
    public void mo29666z5(String infor) {
        if (CommonUtils.isFastClick()) {
            return;
        }
        m77283kc(infor);
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: A6 */
    public void mo29457A6(String id2) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: F2 */
    public void mo29473F2(AlbumItem albumItem) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: F6 */
    public void mo29475F6(String classtime) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: Q6 */
    public void mo29518Q6(String json) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: R5 */
    public void mo29523R5(boolean status) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: S6 */
    public void mo29526S6(String json) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: T */
    public void mo29531T(String type) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: V3 */
    public void mo29543V3(int height) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: X */
    public void mo29549X(boolean hasContent) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: b5 */
    public void mo29563b5(String text) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: e6 */
    public void mo29574e6(String json) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: f8 */
    public void mo29580f8(String title) {
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment.InterfaceC14603t
    /* renamed from: g */
    public void mo56372g(boolean state) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: j3 */
    public void mo29594j3(String data) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: l4 */
    public void mo29603l4(String data) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: n2 */
    public void mo29612n2(int y11) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: t8 */
    public void mo29640t8(int windowHeight) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: z4 */
    public void mo29665z4(Attachment attachment) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: B8 */
    public void mo29461B8() {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: D3 */
    public void mo29467D3() {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: N2 */
    public void mo29506N2() {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: V */
    public void mo29542V() {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: a6 */
    public void mo29560a6() {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: b3 */
    public void mo29562b3() {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: s4 */
    public void mo29634s4() {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: u6 */
    public void mo29646u6() {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: w4 */
    public void mo29654w4() {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: F5 */
    public void mo29474F5(int firstY, int lastY) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: H3 */
    public void mo29484H3(ArrayList<OpenImage> images, int position) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: M2 */
    public void mo29502M2(Attachment attachment, String name) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: U5 */
    public void mo29538U5(int cursorPos, int windowHeight) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: g2 */
    public void mo29584g2(List<String> imageUrl, int position) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: j2 */
    public void mo29593j2(String ids, ArrayList<String> idList) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: o7 */
    public void mo29618o7(Attachment attachment, long mills) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: z2 */
    public void mo29664z2(String url, String value) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: O */
    public void mo29510O(int time, String cid, String attachmentStr) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: L4 */
    public void mo29498L4(String html, int y11, String src, int position, String id2) {
    }
}
