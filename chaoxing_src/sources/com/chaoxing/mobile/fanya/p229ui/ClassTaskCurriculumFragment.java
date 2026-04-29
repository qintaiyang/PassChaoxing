package com.chaoxing.mobile.fanya.p229ui;

import ae.C0133a;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.os.Handler;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import ax.C2815a;
import com.alibaba.android.arouter.utils.C3734b;
import com.android.common.utils.CommonUtils;
import com.android.common.utils.StringUtils;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.aphone.C6932e;
import com.chaoxing.fanya.aphone.C6934g;
import com.chaoxing.fanya.aphone.p212ui.PPTTaskHeader;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.ChapterDetailActivity;
import com.chaoxing.fanya.aphone.p212ui.course.CourseExamWorkLabel;
import com.chaoxing.fanya.aphone.p212ui.course.CourseTopicLabel;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.MissionGroup;
import com.chaoxing.lib_calculator.C7649b;
import com.chaoxing.libhtmleditor.manager.C7688e;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.LoadMoreFooter;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttChatCourse;
import com.chaoxing.mobile.chat.C8560b;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.p217ui.CourseChatActivity;
import com.chaoxing.mobile.clouddisk.C10350d;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.CloudObject;
import com.chaoxing.mobile.clouddisk.CloudVideoObject;
import com.chaoxing.mobile.clouddisk.bean.CloudMediaResponse;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.common.view.BottomItem;
import com.chaoxing.mobile.conferenceys.C11442b;
import com.chaoxing.mobile.course.bean.Curriculum;
import com.chaoxing.mobile.course.bean.OnlineWay;
import com.chaoxing.mobile.course.bean.ZhiBoStatus;
import com.chaoxing.mobile.course.curriculum.bean.ChaoXingClass;
import com.chaoxing.mobile.course.curriculum.bean.TecentMeeting;
import com.chaoxing.mobile.course.p225ui.OnKeyChatActivity;
import com.chaoxing.mobile.course.p225ui.view.CourseCurriculumHeader;
import com.chaoxing.mobile.course.persistence.C11563d;
import com.chaoxing.mobile.courseschedule.C12010a;
import com.chaoxing.mobile.editor.EditorForTaskFragment;
import com.chaoxing.mobile.fanya.C12264c;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.fanya.ClassPPT;
import com.chaoxing.mobile.fanya.ClassTask;
import com.chaoxing.mobile.fanya.ClassTaskData;
import com.chaoxing.mobile.fanya.ClassTaskItem;
import com.chaoxing.mobile.fanya.MissionListData;
import com.chaoxing.mobile.fanya.TaskGroup;
import com.chaoxing.mobile.fanya.model.TeachPlan;
import com.chaoxing.mobile.fanya.p229ui.ClassTaskAdapter;
import com.chaoxing.mobile.fanya.viewmodel.ClassTaskViewModel;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.group.p230ui.TopicBodyFragment;
import com.chaoxing.mobile.group.p230ui.TopicImageViewerActivity;
import com.chaoxing.mobile.live.C16622e;
import com.chaoxing.mobile.live.C16651j3;
import com.chaoxing.mobile.live.C16669n1;
import com.chaoxing.mobile.live.C16689r1;
import com.chaoxing.mobile.live.LiveException;
import com.chaoxing.mobile.live.LiveParams;
import com.chaoxing.mobile.note.p238ui.ShowNoteActivity;
import com.chaoxing.mobile.note.util.C18599q;
import com.chaoxing.mobile.notify.p239ui.NoticeBodyActivity;
import com.chaoxing.mobile.resource.C21234p;
import com.chaoxing.mobile.resource.ResWeb;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.chaoxing.mobile.resource.YunPan;
import com.chaoxing.mobile.rklive.C21727k1;
import com.chaoxing.mobile.study.util.C22674c;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.jsprotocal.web.C23252g;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.screencast.ClassCastScreenManager;
import com.chaoxing.videoplayer.C24946R;
import com.chaoxing.videoplayer.model.ClarityItem;
import com.chaoxing.videoplayer.model.VideoAddress;
import com.chaoxing.videoplayer.model.VideoItem;
import com.chaoxing.videoplayer.simple.ExtendPlayerActivity;
import com.chaoxing.webkit.WebLink;
import com.fanzhou.C25727R;
import com.fanzhou.common.ImageObject;
import com.fanzhou.common.PreviewConfig;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import cu.C32300a;
import de.C32518b;
import e20.InterfaceC32703g;
import hk.C33668q;
import i20.InterfaceC33815h;
import ie.C33960f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import jm.C35163c;
import m30.C37624f;
import m30.C37625g;
import m30.C37627i;
import m30.InterfaceC37621c;
import m30.InterfaceC37622d;
import m30.InterfaceC37623e;
import m30.InterfaceC37626h;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p047bk.C2987b;
import p1063wv.C41243d;
import p1119yd.C41628a;
import p514df.C32548f;
import p742lg.C37458b;
import p742lg.DialogC37457a;
import p742lg.DialogC37459c;
import p921rh.C39569b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ClassTaskCurriculumFragment extends BaseFragment {

    /* renamed from: C0 */
    public static final int f43291C0 = 37144;

    /* renamed from: P0 */
    public static final int f43292P0 = 37145;

    /* renamed from: V0 */
    public static final int f43293V0 = 37152;

    /* renamed from: W */
    public static final int f43294W = 37137;

    /* renamed from: W0 */
    public static final int f43295W0 = 37153;

    /* renamed from: X */
    public static final int f43296X = 37138;

    /* renamed from: X0 */
    public static final int f43297X0 = 37154;

    /* renamed from: Y */
    public static final int f43298Y = 37139;

    /* renamed from: Y0 */
    public static Set<Integer> f43299Y0 = new HashSet();

    /* renamed from: Z */
    public static final int f43300Z = 37140;

    /* renamed from: a0 */
    public static final int f43301a0 = 37141;

    /* renamed from: b0 */
    public static final int f43302b0 = 37142;

    /* renamed from: c0 */
    public static final int f43303c0 = 37143;

    /* renamed from: A */
    public int f43304A;

    /* renamed from: B */
    public CourseTopicLabel f43305B;

    /* renamed from: C */
    public CourseExamWorkLabel f43306C;

    /* renamed from: D */
    public ClassTaskViewModel f43307D;

    /* renamed from: E */
    public Curriculum f43308E;

    /* renamed from: F */
    public boolean f43309F;

    /* renamed from: G */
    public boolean f43310G;

    /* renamed from: I */
    public DialogC37457a f43312I;

    /* renamed from: J */
    public C37458b f43313J;

    /* renamed from: K */
    public String f43314K;

    /* renamed from: L */
    public TecentMeeting f43315L;

    /* renamed from: M */
    public ChaoXingClass f43316M;

    /* renamed from: N */
    public String f43317N;

    /* renamed from: V */
    public YunPan f43325V;

    /* renamed from: e */
    public Context f43326e;

    /* renamed from: f */
    public Course f43327f;

    /* renamed from: g */
    public Clazz f43328g;

    /* renamed from: h */
    public SwipeRecyclerView f43329h;

    /* renamed from: i */
    public SmartRefreshLayout f43330i;

    /* renamed from: j */
    public View f43331j;

    /* renamed from: k */
    public View f43332k;

    /* renamed from: l */
    public TextView f43333l;

    /* renamed from: m */
    public View f43334m;

    /* renamed from: q */
    public ClassTaskAdapter f43338q;

    /* renamed from: r */
    public Attachment f43339r;

    /* renamed from: s */
    public TextView f43340s;

    /* renamed from: t */
    public TextView f43341t;

    /* renamed from: u */
    public CourseCurriculumHeader f43342u;

    /* renamed from: w */
    public LoadMoreFooter f43344w;

    /* renamed from: y */
    public PPTTaskHeader f43346y;

    /* renamed from: n */
    public List<ClassTaskItem> f43335n = new ArrayList();

    /* renamed from: o */
    public List<ClassTaskItem> f43336o = new ArrayList();

    /* renamed from: p */
    public List<ClassTaskItem> f43337p = new ArrayList();

    /* renamed from: v */
    public List<ClassTask> f43343v = new ArrayList();

    /* renamed from: x */
    public ArrayList<ClassTaskItem> f43345x = new ArrayList<>();

    /* renamed from: z */
    public boolean f43347z = false;

    /* renamed from: H */
    public CourseCurriculumHeader.InterfaceC11941d f43311H = new C12615c();

    /* renamed from: O */
    public ClassTaskAdapter.InterfaceC12610h f43318O = new C12633l();

    /* renamed from: P */
    public InterfaceC37622d f43319P = new C12635m();

    /* renamed from: Q */
    public InterfaceC37621c f43320Q = new C12636n();

    /* renamed from: R */
    public InterfaceC37623e f43321R = new C12637o();

    /* renamed from: S */
    public InterfaceC37626h f43322S = new C12638p();

    /* renamed from: T */
    public Paint f43323T = new Paint();

    /* renamed from: U */
    public InterfaceC33815h f43324U = new C12642t();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskCurriculumFragment$a */
    public class C12611a extends RecyclerView.OnScrollListener {
        public C12611a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            ClassTaskCurriculumFragment.this.m48890ob();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskCurriculumFragment$a0 */
    public class RunnableC12612a0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC12612a0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ClassTaskCurriculumFragment.this.m48965mb(true);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskCurriculumFragment$b */
    public class C12613b implements Observer<Course> {
        public C12613b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Course course) {
            if (course != null) {
                course.isMirror = ClassTaskCurriculumFragment.this.f43327f.isMirror;
                course.fid = ClassTaskCurriculumFragment.this.f43327f.fid;
                ClassTaskCurriculumFragment.this.f43327f = course;
                ClassTaskCurriculumFragment classTaskCurriculumFragment = ClassTaskCurriculumFragment.this;
                classTaskCurriculumFragment.f43328g = classTaskCurriculumFragment.m48836Ja();
            }
            ClassTaskCurriculumFragment.this.m48915Ab();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskCurriculumFragment$b0 */
    public class C12614b0 implements Observer<Curriculum> {
        public C12614b0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Curriculum curriculum) {
            ClassTaskCurriculumFragment.this.m48859Wb();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskCurriculumFragment$c */
    public class C12615c implements CourseCurriculumHeader.InterfaceC11941d {
        public C12615c() {
        }

        @Override // com.chaoxing.mobile.course.p225ui.view.CourseCurriculumHeader.InterfaceC11941d
        /* renamed from: a */
        public void mo26802a() {
            ((ClassCurriculumTaskActivity) ClassTaskCurriculumFragment.this.getActivity()).m47854Q7();
        }

        @Override // com.chaoxing.mobile.course.p225ui.view.CourseCurriculumHeader.InterfaceC11941d
        /* renamed from: b */
        public void mo26803b() {
            if (ClassTaskCurriculumFragment.this.f43308E == null || !C33960f.m137137m(ClassTaskCurriculumFragment.this.f43308E.getAttendanceUrl())) {
                return;
            }
            C32300a.m131644a().m131646b().mo4595a(ClassTaskCurriculumFragment.this.getContext(), new WebLink().setUrl(ClassTaskCurriculumFragment.this.f43308E.getAttendanceUrl()).setToolbarType(2));
        }

        @Override // com.chaoxing.mobile.course.p225ui.view.CourseCurriculumHeader.InterfaceC11941d
        /* renamed from: c */
        public void mo26804c() {
            ClassTaskCurriculumFragment.this.m48918Da();
        }

        @Override // com.chaoxing.mobile.course.p225ui.view.CourseCurriculumHeader.InterfaceC11941d
        /* renamed from: e */
        public void mo26806e() {
            ((ClassCurriculumTaskActivity) ClassTaskCurriculumFragment.this.getActivity()).m47863X7();
        }

        @Override // com.chaoxing.mobile.course.p225ui.view.CourseCurriculumHeader.InterfaceC11941d
        /* renamed from: f */
        public void mo26807f() {
            if (C33960f.m137137m(ClassTaskCurriculumFragment.this.f43308E.getClassRoomLive().getLivePlatform().getWebUrl())) {
                C32300a.m131644a().m131646b().mo4595a(ClassTaskCurriculumFragment.this.getContext(), new WebLink().setUrl(ClassTaskCurriculumFragment.this.f43308E.getClassRoomLive().getLivePlatform().getWebUrl()).setToolbarType(2));
            }
        }

        @Override // com.chaoxing.mobile.course.p225ui.view.CourseCurriculumHeader.InterfaceC11941d
        /* renamed from: g */
        public void mo26808g() throws Resources.NotFoundException {
            if (ClassTaskCurriculumFragment.this.f43308E != null) {
                if (C33960f.m137137m(ClassTaskCurriculumFragment.this.f43308E.getMeetCode())) {
                    C11442b.m43902i(ClassTaskCurriculumFragment.this.getActivity(), ClassTaskCurriculumFragment.this.f43308E.getMeetCode());
                    return;
                }
                if (!C33960f.m137127c(ClassTaskCurriculumFragment.this.f43308E.getOnlineLocationUrl())) {
                    C22674c.m90871b(ClassTaskCurriculumFragment.this.getActivity(), null, ClassTaskCurriculumFragment.this.f43308E.getOnlineLocationUrl());
                    return;
                }
                Intent intent = new Intent(ClassTaskCurriculumFragment.this.getContext(), (Class<?>) ShowNoteActivity.class);
                intent.putExtra("uId", AccountManager.m97946E().m97969F().getPuid());
                intent.putExtra("noteId", ClassTaskCurriculumFragment.this.f43308E.getNoteCid());
                ClassTaskCurriculumFragment.this.startActivity(intent);
            }
        }

        @Override // com.chaoxing.mobile.course.p225ui.view.CourseCurriculumHeader.InterfaceC11941d
        /* renamed from: h */
        public void mo26809h() {
            Clazz clazzM48836Ja = ClassTaskCurriculumFragment.this.m48836Ja();
            if (clazzM48836Ja != null) {
                C35163c.m139629p();
                ClassTaskCurriculumFragment.this.m48974xa(clazzM48836Ja);
            }
        }

        @Override // com.chaoxing.mobile.course.p225ui.view.CourseCurriculumHeader.InterfaceC11941d
        /* renamed from: i */
        public void mo26810i() {
            if (ClassTaskCurriculumFragment.this.f43308E == null || ClassTaskCurriculumFragment.this.f43308E.getZhiBoButton() == null) {
                return;
            }
            if (ClassTaskCurriculumFragment.this.f43308E.getZhiBoButton().getCode() == 1 || ClassTaskCurriculumFragment.this.f43308E.getZhiBoButton().getCode() == 3) {
                C32300a.m131644a().m131646b().mo4595a(ClassTaskCurriculumFragment.this.getContext(), new WebLink().setUrl(ClassTaskCurriculumFragment.this.f43308E.getZhiBoButton().getAppurl()).setToolbarType(2));
            }
        }

        @Override // com.chaoxing.mobile.course.p225ui.view.CourseCurriculumHeader.InterfaceC11941d
        /* renamed from: j */
        public void mo26811j() {
            ClassTaskCurriculumFragment.this.m48866Zb(ClassTaskCurriculumFragment.this.f43342u.getCurriculum());
        }

        @Override // com.chaoxing.mobile.course.p225ui.view.CourseCurriculumHeader.InterfaceC11941d
        /* renamed from: k */
        public void mo26812k() {
            Curriculum curriculum = ClassTaskCurriculumFragment.this.f43342u.getCurriculum();
            if (curriculum != null) {
                if (!StringUtils.isEmpty(curriculum.getUnitNoteUrl())) {
                    C32300a.m131644a().m131646b().mo4595a(ClassTaskCurriculumFragment.this.getContext(), new WebLink().setUrl(ClassTaskCurriculumFragment.this.f43308E.getUnitNoteUrl()).setToolbarType(2));
                    return;
                }
                Intent intent = new Intent(ClassTaskCurriculumFragment.this.getContext(), (Class<?>) ShowNoteActivity.class);
                intent.putExtra("noteId", curriculum.getCourseNoteCid());
                ClassTaskCurriculumFragment.this.startActivity(intent);
            }
        }

        @Override // com.chaoxing.mobile.course.p225ui.view.CourseCurriculumHeader.InterfaceC11941d
        /* renamed from: l */
        public void mo26813l() {
            if (ClassTaskCurriculumFragment.this.f43308E == null || !C33960f.m137137m(ClassTaskCurriculumFragment.this.f43308E.getPunchButton().getUrl())) {
                return;
            }
            C32300a.m131644a().m131646b().mo4595a(ClassTaskCurriculumFragment.this.getContext(), new WebLink().setUrl(ClassTaskCurriculumFragment.this.f43308E.getPunchButton().getUrl()).setToolbarType(2));
        }

        @Override // com.chaoxing.mobile.course.p225ui.view.CourseCurriculumHeader.InterfaceC11941d
        /* renamed from: m */
        public void mo26814m() {
            if (C33960f.m137137m(ClassTaskCurriculumFragment.this.f43308E.getClassRoomLive().getLiveButton().getWebUrl())) {
                C32300a.m131644a().m131646b().mo4595a(ClassTaskCurriculumFragment.this.getContext(), new WebLink().setUrl(ClassTaskCurriculumFragment.this.f43308E.getClassRoomLive().getLiveButton().getWebUrl()).setToolbarType(2));
            }
        }

        @Override // com.chaoxing.mobile.course.p225ui.view.CourseCurriculumHeader.InterfaceC11941d
        /* renamed from: n */
        public void mo26815n() {
            if (ClassTaskCurriculumFragment.this.f43308E != null) {
                if (C33960f.m137137m(ClassTaskCurriculumFragment.this.f43308E.getTeachPlanPPT())) {
                    C32300a.m131644a().m131646b().mo4595a(ClassTaskCurriculumFragment.this.getContext(), new WebLink().setUrl(ClassTaskCurriculumFragment.this.f43308E.getTeachPlanPPT()));
                } else if (C33960f.m137137m(ClassTaskCurriculumFragment.this.f43308E.getTeachPlanId())) {
                    ClassTaskCurriculumFragment.this.m48901tb();
                }
            }
        }

        @Override // com.chaoxing.mobile.course.p225ui.view.CourseCurriculumHeader.InterfaceC11941d
        /* renamed from: o */
        public void mo26816o() {
            Clazz clazzM48836Ja = ClassTaskCurriculumFragment.this.f43327f != null ? ClassTaskCurriculumFragment.this.m48836Ja() : null;
            if (ClassTaskCurriculumFragment.this.f43327f == null || clazzM48836Ja == null) {
                return;
            }
            String str = String.format("https://mobilelearn.chaoxing.com/widget/teachingPlan/teachingPlanListView?courseId=%s&classId=%s", ClassTaskCurriculumFragment.this.f43327f.getId(), ClassTaskCurriculumFragment.this.f43328g.getId());
            Intent intent = new Intent(ClassTaskCurriculumFragment.this.getContext(), (Class<?>) WebAppCommonViewer.class);
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUseClientTool(1);
            webViewerParams.setToolbarType(2);
            webViewerParams.setUrl(str);
            intent.putExtra("webViewerParams", webViewerParams);
            ClassTaskCurriculumFragment.this.startActivity(intent);
            ClassTaskCurriculumFragment.this.m48939Tb(true);
        }

        @Override // com.chaoxing.mobile.course.p225ui.view.CourseCurriculumHeader.InterfaceC11941d
        /* renamed from: p */
        public void mo26817p() {
            ClassTaskCurriculumFragment.this.m48976za(12);
        }

        @Override // com.chaoxing.mobile.course.p225ui.view.CourseCurriculumHeader.InterfaceC11941d
        /* renamed from: d */
        public void mo26805d() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskCurriculumFragment$c0 */
    public class C12616c0 implements Observer<C32518b<String>> {

        /* renamed from: a */
        public final /* synthetic */ Curriculum f43352a;

        public C12616c0(final Curriculum val$finalCurriculum) {
            this.f43352a = val$finalCurriculum;
        }

        /* renamed from: b */
        public final void m48980b(String message) {
            ClassTaskCurriculumFragment.this.f43342u.setTeachPlanClickable(true);
            C6518a.m23606k(ClassTaskCurriculumFragment.this.getContext(), message).m23623s();
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> apiResponse) {
            int iOptInt = 0;
            if (apiResponse.m132375f()) {
                ClassTaskCurriculumFragment.this.f43342u.setTeachPlanClickable(false);
                return;
            }
            if (apiResponse.m132376g()) {
                ClassTaskCurriculumFragment.this.f43342u.setTeachPlanClickable(true);
                String str = apiResponse.f125855c;
                String strOptString = null;
                if (str != null) {
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        iOptInt = jSONObject.optInt("result");
                        strOptString = jSONObject.optString("errorMsg");
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                }
                if (iOptInt == 1) {
                    ClassTaskCurriculumFragment.this.f43309F = true;
                    ClassTaskCurriculumFragment.this.f43307D.m51062x(this.f43352a.getLessonConfigUuid(), this.f43352a.getLessonId(), this.f43352a.getCurriculumId());
                    return;
                } else {
                    m48980b(strOptString);
                    return;
                }
            }
            if (apiResponse.m132373d()) {
                m48980b(C41628a.m168537a(apiResponse.f125856d));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskCurriculumFragment$d */
    public class C12617d implements DialogC37457a.d {
        public C12617d() {
        }

        @Override // p742lg.DialogC37457a.d
        /* renamed from: a */
        public void mo26818a() {
            ClassTaskCurriculumFragment.this.m48869bc();
        }

        @Override // p742lg.DialogC37457a.d
        /* renamed from: b */
        public void mo26819b(String position, String onlinePosition) {
            ClassTaskCurriculumFragment.this.m48873ec(position, onlinePosition);
        }

        @Override // p742lg.DialogC37457a.d
        /* renamed from: c */
        public void mo26820c() {
            C32300a.m131644a().m131646b().mo4595a(ClassTaskCurriculumFragment.this.getContext(), new WebLink().setToolbarType(2).setUrl("https://kb.chaoxing.com/res/app/curriculum/locationHistory.html"));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskCurriculumFragment$d0 */
    public class C12618d0 extends C2815a<ArrayList<Attachment>> {
        public C12618d0() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskCurriculumFragment$e */
    public class C12619e implements Observer<C32518b<DataModel>> {
        public C12619e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<DataModel> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    DataModel dataModel = apiResponse.f125855c;
                    if (dataModel != null && dataModel.getResult() == 1) {
                        ClassTaskCurriculumFragment.this.f43309F = true;
                        ClassTaskCurriculumFragment.this.f43307D.m51062x(ClassTaskCurriculumFragment.this.f43308E.getLessonConfigUuid(), ClassTaskCurriculumFragment.this.f43308E.getLessonId(), ClassTaskCurriculumFragment.this.f43308E.getCurriculumId());
                        return;
                    }
                    return;
                }
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskCurriculumFragment$e0 */
    public class C12620e0 implements Observer<C32518b<String>> {

        /* renamed from: a */
        public final /* synthetic */ Curriculum f43357a;

        public C12620e0(final Curriculum val$finalCurriculum) {
            this.f43357a = val$finalCurriculum;
        }

        /* renamed from: b */
        private void m48982b(String errorMsg) {
            ClassTaskCurriculumFragment.this.f43342u.setNoteTitleClickable(true);
            C6518a.m23606k(ClassTaskCurriculumFragment.this.getContext(), errorMsg).m23623s();
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> apiResponse) {
            String strOptString;
            int iOptInt = 0;
            if (apiResponse.m132375f()) {
                ClassTaskCurriculumFragment.this.f43342u.setNoteTitleClickable(false);
                return;
            }
            if (apiResponse.m132376g()) {
                ClassTaskCurriculumFragment.this.f43342u.setNoteTitleClickable(true);
                try {
                    JSONObject jSONObject = new JSONObject(apiResponse.f125855c);
                    iOptInt = jSONObject.optInt("result");
                    strOptString = jSONObject.optString("errorMsg");
                } catch (Exception e11) {
                    e11.printStackTrace();
                    strOptString = null;
                }
                if (iOptInt == 1) {
                    ClassTaskCurriculumFragment.this.f43309F = true;
                    ClassTaskCurriculumFragment.this.f43307D.m51062x(this.f43357a.getLessonConfigUuid(), this.f43357a.getLessonId(), this.f43357a.getCurriculumId());
                    return;
                } else {
                    m48982b(strOptString);
                    return;
                }
            }
            if (apiResponse.m132373d()) {
                m48982b(C41628a.m168537a(apiResponse.f125856d));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskCurriculumFragment$f */
    public class C12621f implements C37458b.e {
        public C12621f() {
        }

        @Override // p742lg.C37458b.e
        /* renamed from: a */
        public void mo26822a(BottomItem item) {
            ClassTaskCurriculumFragment.this.f43316M = null;
            ClassTaskCurriculumFragment.this.f43317N = null;
            ClassTaskCurriculumFragment.this.f43314K = "";
            int id2 = item.getId();
            if (id2 == 1) {
                ClassTaskCurriculumFragment.this.m48906va();
                return;
            }
            if (id2 == 2) {
                ClassTaskCurriculumFragment.this.m48900ta();
                return;
            }
            if (id2 == 3) {
                ClassTaskCurriculumFragment.this.m48911ya();
            } else if (id2 == 4 || id2 == 5) {
                ClassTaskCurriculumFragment.this.m48864Yb(item);
            } else {
                ClassTaskCurriculumFragment.this.m48822Aa();
            }
        }

        @Override // p742lg.C37458b.e
        public void onCancel() {
            if (ClassTaskCurriculumFragment.this.f43312I == null || !ClassTaskCurriculumFragment.this.f43312I.isShowing()) {
                return;
            }
            ClassTaskCurriculumFragment.this.f43312I.show();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskCurriculumFragment$f0 */
    public class C12622f0 implements Observer<C32518b<Result>> {

        /* renamed from: a */
        public final /* synthetic */ ClassTask f43360a;

        public C12622f0(final ClassTask val$task) {
            this.f43360a = val$task;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                return;
            }
            if (apiResponse.m132376g()) {
                ClassTaskCurriculumFragment.this.m48947ab(apiResponse.f125855c, this.f43360a);
            } else {
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskCurriculumFragment$g */
    public class C12623g implements DialogC37459c.c {

        /* renamed from: a */
        public final /* synthetic */ BottomItem f43362a;

        public C12623g(final BottomItem val$item) {
            this.f43362a = val$item;
        }

        @Override // p742lg.DialogC37459c.c
        /* renamed from: a */
        public void mo26823a(String onlinePositionUrl) {
            ClassTaskCurriculumFragment.this.f43312I.m153901w(this.f43362a.getTitle());
            ClassTaskCurriculumFragment.this.f43314K = onlinePositionUrl;
            if (ClassTaskCurriculumFragment.this.f43312I.isShowing()) {
                return;
            }
            ClassTaskCurriculumFragment.this.f43312I.show();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskCurriculumFragment$g0 */
    public class C12624g0 implements Observer<C32518b<Result>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f43364a;

        public C12624g0(final boolean val$refresh) {
            this.f43364a = val$refresh;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                if (this.f43364a) {
                    ClassTaskCurriculumFragment.this.f43332k.setVisibility(8);
                    return;
                } else {
                    ClassTaskCurriculumFragment.this.f43332k.setVisibility(0);
                    return;
                }
            }
            if (apiResponse.m132376g()) {
                ClassTaskCurriculumFragment.this.f43332k.setVisibility(8);
                ClassTaskCurriculumFragment.this.m48952db(apiResponse.f125855c, this.f43364a);
            } else if (apiResponse.m132373d()) {
                ClassTaskCurriculumFragment.this.f43332k.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskCurriculumFragment$h */
    public class C12625h implements Observer<C32518b<DataModel<String>>> {
        public C12625h() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<DataModel<String>> apiResponse) {
            DataModel<String> dataModel;
            if (apiResponse.m132376g() && (dataModel = apiResponse.f125855c) != null) {
                if (dataModel.getResult() == 2) {
                    ClassTaskCurriculumFragment.this.m48907vb(apiResponse.f125855c.getData());
                } else if (apiResponse.f125855c.getResult() == 1) {
                    ClassTaskCurriculumFragment.this.m48824Ba();
                } else if (apiResponse.f125855c.getResult() == 0) {
                    C6518a.m23606k(ClassTaskCurriculumFragment.this.getContext(), apiResponse.f125855c.getErrorMsg()).m23623s();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskCurriculumFragment$h0 */
    public class C12626h0 implements Observer<C32518b<Result>> {
        public C12626h0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                ClassTaskCurriculumFragment.this.f43332k.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                ClassTaskCurriculumFragment.this.f43332k.setVisibility(8);
                ClassTaskCurriculumFragment.this.m48952db(apiResponse.f125855c, false);
            } else if (apiResponse.m132373d()) {
                ClassTaskCurriculumFragment.this.f43332k.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskCurriculumFragment$i */
    public class C12627i implements Observer<C32518b<DataModel<TecentMeeting>>> {
        public C12627i() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<DataModel<TecentMeeting>> apiResponse) {
            if (apiResponse.m132375f()) {
                ClassTaskCurriculumFragment.this.f43332k.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                ClassTaskCurriculumFragment.this.f43332k.setVisibility(8);
                DataModel<TecentMeeting> dataModel = apiResponse.f125855c;
                if (dataModel != null && dataModel.getResult() == 1) {
                    if (apiResponse.f125855c.getData() != null) {
                        ClassTaskCurriculumFragment.this.f43315L = apiResponse.f125855c.getData();
                        String str = "{\n    \"insertMethod\": \"zss_editor.insertMethod({\n    \"methodType\": \"method_meeting\",\n    \"meetingTitle\": \"\",\n    \"meetCode\": " + ClassTaskCurriculumFragment.this.f43315L.getMeeting_code() + ",\n    \"meetingLink\": " + ClassTaskCurriculumFragment.this.f43315L.getJoin_url() + "\n})\"\n}";
                        if (ClassTaskCurriculumFragment.this.f43308E != null && ClassTaskCurriculumFragment.this.f43308E.getSupportTXMeet() == 1) {
                            ClassTaskCurriculumFragment.this.f43312I.m153899u("腾讯会议(" + ClassTaskCurriculumFragment.this.f43315L.getMeeting_code() + ")");
                            if (!ClassTaskCurriculumFragment.this.f43312I.isShowing()) {
                                ClassTaskCurriculumFragment.this.f43312I.show();
                                return;
                            }
                            return;
                        }
                        C18599q.m73202F(ClassTaskCurriculumFragment.this.getContext(), ClassTaskCurriculumFragment.this, 14, null, false, false, true, true, ClassTaskCurriculumFragment.f43291C0, "", "", str);
                        return;
                    }
                    C18599q.m73202F(ClassTaskCurriculumFragment.this.getContext(), ClassTaskCurriculumFragment.this, 14, null, false, false, true, true, ClassTaskCurriculumFragment.f43291C0, "", "", "{\n    \"insertMethod\": \"zss_editor.insertMethod({\\\"methodType\\\":\\\"method_meeting\\\", \\\"meetingTitle\\\":\\\"\\\", \\\"meetingLink\\\":\\\"\\\"})\"\n}");
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                ClassTaskCurriculumFragment.this.f43332k.setVisibility(8);
                C18599q.m73202F(ClassTaskCurriculumFragment.this.getContext(), ClassTaskCurriculumFragment.this, 14, null, false, false, true, true, ClassTaskCurriculumFragment.f43291C0, "", "", "{\n    \"insertMethod\": \"zss_editor.insertMethod({\\\"methodType\\\":\\\"method_meeting\\\", \\\"meetingTitle\\\":\\\"\\\", \\\"meetingLink\\\":\\\"\\\"})\"\n}");
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskCurriculumFragment$i0 */
    public class ViewOnClickListenerC12628i0 implements View.OnClickListener {
        public ViewOnClickListenerC12628i0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ClassTaskCurriculumFragment.this.m48965mb(false);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskCurriculumFragment$j */
    public class C12629j implements Observer<C32518b<DataModel<ChaoXingClass>>> {
        public C12629j() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<DataModel<ChaoXingClass>> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    DataModel<ChaoXingClass> dataModel = apiResponse.f125855c;
                    if (dataModel != null && dataModel.getResult() == 1) {
                        ClassTaskCurriculumFragment.this.f43316M = apiResponse.f125855c.getData();
                        ClassTaskCurriculumFragment.this.f43312I.m153894p(ClassTaskCurriculumFragment.this.f43316M);
                        ClassTaskCurriculumFragment classTaskCurriculumFragment = ClassTaskCurriculumFragment.this;
                        classTaskCurriculumFragment.f43317N = classTaskCurriculumFragment.f43316M.getUuid();
                        if (ClassTaskCurriculumFragment.this.f43316M != null) {
                            WebViewerParams webViewerParams = new WebViewerParams();
                            webViewerParams.setUrl(C12010a.m46276a(ClassTaskCurriculumFragment.this.f43316M.getUuid(), ClassTaskCurriculumFragment.this.f43316M.getQrcode()));
                            webViewerParams.setUseClientTool(2);
                            Intent intent = new Intent(ClassTaskCurriculumFragment.this.f43326e, (Class<?>) WebAppViewerActivity.class);
                            intent.putExtra("webViewerParams", webViewerParams);
                            ClassTaskCurriculumFragment.this.startActivityForResult(intent, ClassTaskCurriculumFragment.f43295W0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskCurriculumFragment$j0 */
    public class C12630j0 implements CourseTopicLabel.InterfaceC7099b {
        public C12630j0() {
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.CourseTopicLabel.InterfaceC7099b
        /* renamed from: a */
        public void mo26262a() {
            ClassTaskCurriculumFragment.this.m48914zb();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskCurriculumFragment$k */
    public class C12631k implements Observer<ZhiBoStatus> {
        public C12631k() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ZhiBoStatus zhiBoStatus) {
            if (ClassTaskCurriculumFragment.this.f43308E.getZhiBoButton() == null || ClassTaskCurriculumFragment.this.f43308E.getZhiBoButton().getCode() == zhiBoStatus.getCode()) {
                return;
            }
            ClassTaskCurriculumFragment.this.f43308E.getZhiBoButton().setCode(zhiBoStatus.getCode());
            ClassTaskCurriculumFragment.this.f43308E.getZhiBoButton().setAppurl(zhiBoStatus.getAppurl());
            ClassTaskCurriculumFragment.this.f43342u.m45881f(ClassTaskCurriculumFragment.this.f43308E, true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskCurriculumFragment$k0 */
    public class C12632k0 implements CourseExamWorkLabel.InterfaceC7021b {
        public C12632k0() {
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.CourseExamWorkLabel.InterfaceC7021b
        /* renamed from: a */
        public void mo26032a() {
            ClassTaskCurriculumFragment.this.m48825Bb();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskCurriculumFragment$l */
    public class C12633l implements ClassTaskAdapter.InterfaceC12610h {
        public C12633l() {
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.ClassTaskAdapter.InterfaceC12610h
        /* renamed from: b */
        public void mo48818b(ClassTaskItem fold, int position) {
            ClassTaskCurriculumFragment.this.m48924Ga(fold, position);
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.ClassTaskAdapter.InterfaceC12610h
        /* renamed from: c */
        public void mo48819c(ClassTask task) {
            ClassTaskCurriculumFragment.this.m48928Jb(task);
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.ClassTaskAdapter.InterfaceC12610h
        /* renamed from: d */
        public void mo48820d(boolean fold) {
            ClassTaskCurriculumFragment.this.f43347z = true;
            ClassTaskCurriculumFragment.this.m48922Fa(fold);
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.ClassTaskAdapter.InterfaceC12610h
        /* renamed from: a */
        public void mo48817a(ClassTask task) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskCurriculumFragment$l0 */
    public class ViewOnClickListenerC12634l0 implements View.OnClickListener {
        public ViewOnClickListenerC12634l0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ClassTaskCurriculumFragment.this.m48927Hb();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskCurriculumFragment$m */
    public class C12635m implements InterfaceC37622d {
        public C12635m() {
        }

        @Override // m30.InterfaceC37622d
        /* renamed from: m */
        public void mo23858m(View itemView, int position) {
            ClassTaskItem classTaskItemM48806o = ClassTaskCurriculumFragment.this.f43338q.m48806o(position);
            if (classTaskItemM48806o == null || classTaskItemM48806o.getItemType() != ClassTaskItem.ITEM_TYPE_TASK_GROUP) {
                return;
            }
            ClassTaskCurriculumFragment.this.m48920Ea();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskCurriculumFragment$n */
    public class C12636n implements InterfaceC37621c {
        public C12636n() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View itemView, int position) {
            ClassTaskCurriculumFragment.this.m48919Db(ClassTaskCurriculumFragment.this.f43338q.m48806o(position));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskCurriculumFragment$o */
    public class C12637o implements InterfaceC37623e {
        public C12637o() {
        }

        @Override // m30.InterfaceC37623e
        /* renamed from: a7 */
        public void mo23861a7(C37625g menuBridge, int position) throws Resources.NotFoundException {
            ClassTaskItem classTaskItemM48806o;
            if (!CommonUtils.isFastClick() && (classTaskItemM48806o = ClassTaskCurriculumFragment.this.f43338q.m48806o(position)) != null) {
                int iM154651c = menuBridge.m154651c();
                if (classTaskItemM48806o.getClassTask() != null && classTaskItemM48806o.getClassTask().getStatus() == 0) {
                    if (iM154651c == 0) {
                        ClassTaskCurriculumFragment.this.m48951cc();
                        menuBridge.m154649a();
                        return;
                    } else if (iM154651c == 1) {
                        ClassTaskCurriculumFragment.this.m48966nb(classTaskItemM48806o);
                        menuBridge.m154649a();
                        return;
                    } else {
                        if (iM154651c == 2) {
                            ClassTaskCurriculumFragment.this.m48948ac(classTaskItemM48806o);
                            menuBridge.m154649a();
                            return;
                        }
                        return;
                    }
                }
                if (iM154651c == 0) {
                    ClassTaskCurriculumFragment.this.m48966nb(classTaskItemM48806o);
                    menuBridge.m154649a();
                } else if (iM154651c == 1) {
                    ClassTaskCurriculumFragment.this.m48948ac(classTaskItemM48806o);
                    menuBridge.m154649a();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskCurriculumFragment$p */
    public class C12638p implements InterfaceC37626h {
        public C12638p() {
        }

        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public void mo23860a(C37624f swipeLeftMenu, C37624f swipeRightMenu, int position) {
            int itemViewType = ClassTaskCurriculumFragment.this.f43338q.getItemViewType(position);
            if (itemViewType == ClassTaskAdapter.ItemType.ITEM_TYPE_TASK.ordinal()) {
                ClassTaskCurriculumFragment classTaskCurriculumFragment = ClassTaskCurriculumFragment.this;
                swipeRightMenu.m154641a(classTaskCurriculumFragment.m48849Qa(classTaskCurriculumFragment.getString(C8207R.string.common_move), ClassTaskCurriculumFragment.this.getResources().getColor(C8207R.color.common_move)));
                ClassTaskCurriculumFragment classTaskCurriculumFragment2 = ClassTaskCurriculumFragment.this;
                swipeRightMenu.m154641a(classTaskCurriculumFragment2.m48849Qa(classTaskCurriculumFragment2.getString(C25727R.string.common_delete), ClassTaskCurriculumFragment.this.getResources().getColor(C8207R.color.common_delete)));
                return;
            }
            if (itemViewType == ClassTaskAdapter.ItemType.ITEM_TYPE_TASK_UN_START.ordinal()) {
                ClassTaskCurriculumFragment classTaskCurriculumFragment3 = ClassTaskCurriculumFragment.this;
                swipeRightMenu.m154641a(classTaskCurriculumFragment3.m48849Qa(classTaskCurriculumFragment3.getString(C25727R.string.sort), ClassTaskCurriculumFragment.this.getResources().getColor(C8207R.color.common_stick)));
                ClassTaskCurriculumFragment classTaskCurriculumFragment4 = ClassTaskCurriculumFragment.this;
                swipeRightMenu.m154641a(classTaskCurriculumFragment4.m48849Qa(classTaskCurriculumFragment4.getString(C8207R.string.common_move), ClassTaskCurriculumFragment.this.getResources().getColor(C8207R.color.common_move)));
                ClassTaskCurriculumFragment classTaskCurriculumFragment5 = ClassTaskCurriculumFragment.this;
                swipeRightMenu.m154641a(classTaskCurriculumFragment5.m48849Qa(classTaskCurriculumFragment5.getString(C25727R.string.common_delete), ClassTaskCurriculumFragment.this.getResources().getColor(C8207R.color.common_delete)));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskCurriculumFragment$q */
    public class C12639q implements Observer<C32518b<CloudMediaResponse>> {

        /* renamed from: a */
        public final /* synthetic */ YunPan f43380a;

        public C12639q(final YunPan val$yunPan) {
            this.f43380a = val$yunPan;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudMediaResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                return;
            }
            if (apiResponse.m132376g()) {
                ClassTaskCurriculumFragment.this.m48863Ya(apiResponse.f125855c, this.f43380a);
            } else {
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskCurriculumFragment$r */
    public class DialogInterfaceOnClickListenerC12640r implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC12640r() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskCurriculumFragment$s */
    public class DialogInterfaceOnClickListenerC12641s implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC12641s() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskCurriculumFragment$t */
    public class C12642t implements InterfaceC33815h {
        public C12642t() {
        }

        @Override // i20.InterfaceC33815h
        /* renamed from: Q7 */
        public void mo26508Q7(@NonNull InterfaceC32703g refreshLayout) {
            ClassTaskCurriculumFragment.this.f43345x.clear();
            ClassTaskCurriculumFragment.this.f43347z = false;
            ClassTaskCurriculumFragment.this.m48965mb(true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskCurriculumFragment$u */
    public class DialogInterfaceOnClickListenerC12643u implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ClassTaskItem f43385a;

        public DialogInterfaceOnClickListenerC12643u(final ClassTaskItem val$task) {
            this.f43385a = val$task;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ClassTaskCurriculumFragment.this.m48916Ca(this.f43385a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskCurriculumFragment$v */
    public class C12644v implements Observer<C32518b<Result>> {
        public C12644v() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                ClassTaskCurriculumFragment.this.f43332k.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                ClassTaskCurriculumFragment.this.f43332k.setVisibility(8);
                ClassTaskCurriculumFragment.this.m48954eb(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                ClassTaskCurriculumFragment.this.f43332k.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskCurriculumFragment$w */
    public class C12645w implements Observer<C32518b<Result>> {

        /* renamed from: a */
        public final /* synthetic */ ClassTaskItem f43388a;

        public C12645w(final ClassTaskItem val$task) {
            this.f43388a = val$task;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                ClassTaskCurriculumFragment.this.f43332k.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                ClassTaskCurriculumFragment.this.f43332k.setVisibility(8);
                ClassTaskCurriculumFragment.this.m48944Wa(apiResponse.f125855c, this.f43388a);
            } else if (apiResponse.m132373d()) {
                ClassTaskCurriculumFragment.this.f43332k.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskCurriculumFragment$x */
    public class ViewOnClickListenerC12646x implements View.OnClickListener {
        public ViewOnClickListenerC12646x() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ClassTaskCurriculumFragment.this.m48962j9();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskCurriculumFragment$y */
    public class DialogInterfaceOnClickListenerC12647y implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC12647y() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ClassTaskCurriculumFragment.this.m48953dc();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskCurriculumFragment$z */
    public class C12648z implements Observer<C32518b<Result>> {
        public C12648z() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                ClassTaskCurriculumFragment.this.f43331j.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                ClassTaskCurriculumFragment.this.f43331j.setVisibility(8);
                ClassTaskCurriculumFragment.this.m48950cb(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                ClassTaskCurriculumFragment.this.f43331j.setVisibility(8);
            }
        }
    }

    /* renamed from: La */
    public final int m48931La(int onlineType) {
        return onlineType != 1 ? onlineType != 2 ? onlineType != 3 ? onlineType != 4 ? onlineType != 5 ? C8207R.drawable.icon_curriculum_other : C8207R.drawable.icon_curriculum_class_in : C8207R.drawable.icon_curriculum_zoom : C8207R.drawable.icon_curriculum_dingding : C8207R.drawable.icon_curriculum_tecent_metting : C8207R.drawable.icon_curriculum_chaoxing_class;
    }

    /* renamed from: sb */
    public void m48971sb(String address) {
        this.f43309F = true;
        CourseCurriculumHeader courseCurriculumHeader = this.f43342u;
        Curriculum curriculum = courseCurriculumHeader != null ? courseCurriculumHeader.getCurriculum() : null;
        if (curriculum == null) {
            return;
        }
        curriculum.setLocation(address);
        m48876gc(curriculum);
        this.f43307D.m51062x(curriculum.getLessonConfigUuid(), curriculum.getLessonId(), curriculum.getCurriculumId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ba */
    public void m48824Ba() {
        this.f43307D.m51046h("《" + this.f43327f.name + "》" + this.f43328g.name, AccountManager.m97946E().m97969F().getPuid()).observe(this, new C12627i());
    }

    /* renamed from: Ia */
    private int m48833Ia() {
        if (!this.f43327f.clazzList.isEmpty()) {
            for (int i11 = 0; i11 < this.f43327f.clazzList.size(); i11++) {
                if (C26117w.m106852d(this.f43327f.clazzList.get(i11).f23564id, this.f43328g.f23564id)) {
                    return i11;
                }
            }
        }
        return 0;
    }

    /* renamed from: Ib */
    private void m48834Ib(YunPan yunPan) {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m86738J7(yunPan.getObjectId()));
        webViewerParams.setUseClientTool(2);
        webViewerParams.setTitle(yunPan.getName());
        Intent intent = new Intent(this.f43326e, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ja */
    public Clazz m48836Ja() {
        ArrayList<Clazz> arrayList;
        Course course = this.f43327f;
        if (course != null && (arrayList = course.clazzList) != null && !arrayList.isEmpty()) {
            for (int i11 = 0; i11 < this.f43327f.clazzList.size(); i11++) {
                Clazz clazz = this.f43327f.clazzList.get(i11);
                if (C26117w.m106852d(clazz.f23564id, this.f43328g.f23564id)) {
                    return clazz;
                }
            }
        }
        return this.f43328g;
    }

    /* renamed from: Ma */
    private void m48840Ma(YunPan yunPan) {
        ArrayList arrayList = new ArrayList();
        TopicImage topicImage = new TopicImage();
        PreviewConfig previewConfig = new PreviewConfig();
        ImageObject imageObject = new ImageObject();
        previewConfig.setEdit(1);
        imageObject.setNeedLoadUrl(1);
        imageObject.setPreviewName(yunPan.getName());
        imageObject.setObjectId(yunPan.getObjectId());
        imageObject.setResId(yunPan.getResid());
        topicImage.setImageObject(imageObject);
        previewConfig.setShowOpt(1);
        previewConfig.setJustShowOriginImg(1);
        topicImage.setConfig(previewConfig);
        arrayList.add(topicImage);
        TopicImageViewerActivity.m60135G5(getContext(), arrayList, 0, true);
    }

    /* renamed from: Na */
    public static ClassTaskCurriculumFragment m48842Na(Bundle bundle) {
        ClassTaskCurriculumFragment classTaskCurriculumFragment = new ClassTaskCurriculumFragment();
        classTaskCurriculumFragment.setArguments(bundle);
        return classTaskCurriculumFragment;
    }

    /* renamed from: Ob */
    private void m48844Ob() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(C10355f0.m39449H0(this.f43325V));
        C10350d.m39415l(requireContext()).m39422i(requireActivity(), arrayList, 0);
    }

    /* renamed from: Pb */
    private void m48847Pb() {
        if (this.f43347z) {
            this.f43340s.setVisibility(8);
            this.f43341t.setVisibility(8);
            return;
        }
        if (!this.f43335n.isEmpty() || !this.f43345x.isEmpty()) {
            this.f43340s.setVisibility(8);
            this.f43341t.setVisibility(8);
            return;
        }
        if (this.f43304A > 0) {
            String string = getString(C8207R.string.course_no_task_tag1);
            String string2 = getString(C8207R.string.course_no_task_tag1_1);
            int iIndexOf = string.indexOf(string2);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), iIndexOf, string2.length() + iIndexOf, 33);
            this.f43340s.setText(spannableStringBuilder);
            this.f43340s.setVisibility(0);
            String string3 = getString(C8207R.string.course_no_task_tag2);
            String string4 = getString(C8207R.string.course_no_task_tag2_1);
            int iIndexOf2 = string3.indexOf(string4);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(string3);
            spannableStringBuilder2.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), iIndexOf2, string4.length() + iIndexOf2, 33);
            this.f43341t.setText(spannableStringBuilder2);
            this.f43341t.setVisibility(0);
        } else {
            this.f43340s.setVisibility(8);
            this.f43341t.setText(getString(C8207R.string.course_no_task_tag3));
            this.f43341t.setVisibility(8);
        }
        this.f43340s.setOnClickListener(new ViewOnClickListenerC12646x());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Qa */
    public C37627i m48849Qa(String menu, int backgroundColor) {
        this.f43323T.setTextSize(C6514d.m23595d(getContext(), 16.0f));
        return new C37627i(getContext()).m154664m(backgroundColor).m154670s(menu).m154672u(-1).m154674w(16).m154677z((int) (((int) this.f43323T.measureText(menu)) + C6514d.m23592a(getContext(), 24.0f))).m154666o(-1);
    }

    /* renamed from: Ra */
    private List<BottomItem> m48851Ra() {
        ArrayList arrayList = new ArrayList();
        Curriculum curriculum = this.f43308E;
        if (curriculum == null || C33960f.m137131g(curriculum.getOnlineWayList())) {
            arrayList.add(m48926Ha(1, getResources().getString(C8207R.string.curriculum_chaoxing_class), C8207R.drawable.icon_curriculum_chaoxing_class));
            arrayList.add(m48926Ha(2, getResources().getString(C8207R.string.curriculum_tecent_metting), C8207R.drawable.icon_curriculum_tecent_metting));
            arrayList.add(m48926Ha(3, getResources().getString(C8207R.string.curriculum_dingding), C8207R.drawable.icon_curriculum_dingding));
            arrayList.add(m48926Ha(4, "Zoom", C8207R.drawable.icon_curriculum_zoom));
            arrayList.add(m48926Ha(5, "Class In", C8207R.drawable.icon_curriculum_class_in));
        } else {
            for (OnlineWay onlineWay : this.f43308E.getOnlineWayList()) {
                arrayList.add(m48926Ha(onlineWay.getOnlineType(), onlineWay.getTitle(), m48931La(onlineWay.getOnlineType())));
            }
        }
        arrayList.add(m48926Ha(-1, getResources().getString(C8207R.string.curriculum_other), C8207R.drawable.icon_curriculum_other));
        return arrayList;
    }

    /* renamed from: Sa */
    private String m48853Sa(YunPan cloudDiskFile) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("objectId", cloudDiskFile.getObjectId());
            jSONObject.put("size", cloudDiskFile.getSize());
            String name = cloudDiskFile.getName();
            jSONObject.put("name", name);
            String suffix = cloudDiskFile.getSuffix();
            if (C26117w.m106867s(suffix)) {
                suffix = name.substring(name.lastIndexOf(C3734b.f7400h) + 1, name.length());
            }
            jSONObject.put("suffix", suffix);
            if (!C26117w.m106867s(cloudDiskFile.getResid())) {
                jSONObject.put("resid", cloudDiskFile.getResid());
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return "pptData=" + jSONObject.toString();
    }

    /* renamed from: Sb */
    private void m48854Sb() {
        Curriculum curriculum = this.f43308E;
        if (curriculum == null || curriculum.getShowZhiBoButton() != 1 || this.f43308E.getZhiBoButton() == null || this.f43308E.getZhiBoButton().getCode() == 3) {
            return;
        }
        this.f43307D.m51063y(this.f43308E.getLessonConfigUuid(), this.f43308E.getLessonId(), this.f43308E.getCurriculumId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Wb */
    public void m48859Wb() {
        Curriculum value = this.f43307D.m51049k().getValue();
        if (value != null) {
            Curriculum curriculum = this.f43308E;
            if (curriculum != null) {
                value.setEditUrl(curriculum.getEditUrl());
                value.setAttendanceUrl(this.f43308E.getAttendanceUrl());
                value.setHasLocationHistory(this.f43308E.getHasLocationHistory());
                value.setSupportCXMeet(this.f43308E.getSupportCXMeet());
                value.setSupportTXMeet(this.f43308E.getSupportTXMeet());
                value.setShowPunchButton(this.f43308E.getShowPunchButton());
                value.setPunchButton(this.f43308E.getPunchButton());
                value.setShowZhiBoButton(this.f43308E.getShowZhiBoButton());
                value.setZhiBoButton(this.f43308E.getZhiBoButton());
                value.setOnlineWayList(this.f43308E.getOnlineWayList());
                value.setClassRoomLive(this.f43308E.getClassRoomLive());
                value.setCustomList(this.f43308E.getCustomList());
                value.setUnitNoteUrl(this.f43308E.getUnitNoteUrl());
            }
            this.f43308E = value;
            CourseCurriculumHeader courseCurriculumHeader = this.f43342u;
            courseCurriculumHeader.m45881f(value, courseCurriculumHeader.m45882g());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ya */
    public void m48863Ya(CloudMediaResponse data, YunPan yunPan) {
        this.f43325V = yunPan;
        if (!data.getResult()) {
            if (C26117w.m106867s(data.getMsg())) {
                C6518a.m23606k(getContext(), "暂时无法播放，请稍后再试!").m23623s();
                return;
            } else {
                C6518a.m23606k(getContext(), data.getMsg()).m23623s();
                return;
            }
        }
        CloudVideoObject data2 = data.getData();
        if (data2 != null) {
            String hd2 = data2.getHd();
            if (C26117w.m106867s(hd2)) {
                hd2 = data2.getSd();
            }
            String str = hd2;
            ClassCastScreenManager classCastScreenManagerM101093h = ClassCastScreenManager.m101093h();
            if (classCastScreenManagerM101093h.m101129m() == 1) {
                if (C10355f0.m39515x0(yunPan)) {
                    classCastScreenManagerM101093h.m101115T(getContext(), str, data2.getHd(), data2.getSd(), data2.getMd(), yunPan.getName());
                    return;
                } else {
                    classCastScreenManagerM101093h.m101133q(getContext(), str, yunPan.getName());
                    return;
                }
            }
            if (!C10355f0.m39515x0(yunPan)) {
                m48904ub();
                return;
            }
            Intent intent = new Intent(getContext(), (Class<?>) ExtendPlayerActivity.class);
            VideoItem videoItemM48903ua = m48903ua(data2, yunPan.getObjectId());
            Bundle bundle = new Bundle();
            bundle.putParcelable("videoItem", videoItemM48903ua);
            bundle.putBoolean("videoCompleteExist", true);
            intent.putExtras(bundle);
            startActivity(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Yb */
    public void m48864Yb(BottomItem item) {
        DialogC37459c dialogC37459c = new DialogC37459c(getContext());
        dialogC37459c.m153925i(item.getTitle(), "输入" + item.getTitle() + "地址");
        dialogC37459c.show();
        dialogC37459c.m153923g(new C12623g(item));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Zb */
    public void m48866Zb(Curriculum curriculum) {
        if (this.f43312I == null) {
            this.f43312I = new DialogC37457a(getActivity());
        }
        this.f43312I.m153895q(curriculum);
        this.f43312I.m153897s(true);
        this.f43312I.m153900v(new C12617d());
        this.f43312I.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: bc */
    public void m48869bc() {
        if (this.f43313J == null) {
            C37458b c37458b = new C37458b();
            this.f43313J = c37458b;
            c37458b.m153916m(getActivity(), m48851Ra(), "选择线上教学方式");
            this.f43313J.m153913j(new C12621f());
        }
        this.f43313J.m153914k(this.f43329h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ec */
    public void m48873ec(String position, String onlinePosition) {
        if (this.f43308E == null) {
            return;
        }
        ChaoXingClass chaoXingClass = this.f43316M;
        String qrcode = chaoXingClass != null ? chaoXingClass.getQrcode() : null;
        HashMap<String, String> map = new HashMap<>();
        if (C33960f.m137137m(position)) {
            map.put("location", position);
        }
        TecentMeeting tecentMeeting = this.f43315L;
        if (tecentMeeting != null && C33960f.m137137m(tecentMeeting.getJoin_url())) {
            map.put("onlineLocation", this.f43315L.getJoin_url());
        } else if (C33960f.m137137m(onlinePosition)) {
            map.put("onlineLocation", onlinePosition);
        }
        if (C33960f.m137137m(this.f43314K)) {
            map.put("onlineLocationUrl", this.f43314K);
        }
        TecentMeeting tecentMeeting2 = this.f43315L;
        if (tecentMeeting2 != null && C33960f.m137137m(tecentMeeting2.getMeeting_code())) {
            map.put("tencentCode", this.f43315L.getMeeting_code());
        }
        if (C33960f.m137137m(this.f43317N)) {
            map.put("onlineLocationNoteCid", this.f43317N);
        }
        if (C33960f.m137137m(qrcode)) {
            map.put(C8560b.f28103g0, qrcode);
        }
        map.put("puid", AccountManager.m97946E().m97969F().getPuid());
        map.put("lessonConfigUuid", this.f43308E.getLessonConfigUuid());
        map.put("lessonId", this.f43308E.getLessonId());
        map.put("updateLocationType", "0");
        this.f43307D.m51040A(map).observe(this, new C12619e());
    }

    /* renamed from: gc */
    private void m48876gc(Curriculum curriculum) {
        this.f43312I.m153895q(curriculum);
        this.f43312I.m153903y();
        if (this.f43312I.isShowing()) {
            return;
        }
        this.f43312I.show();
    }

    private void initView(View view) {
        View viewFindViewById = view.findViewById(C8207R.id.view_loading);
        this.f43331j = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f43333l = (TextView) this.f43331j.findViewById(C8207R.id.tvLoading);
        View viewFindViewById2 = view.findViewById(C8207R.id.loading_view);
        this.f43332k = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        CourseCurriculumHeader courseCurriculumHeader = (CourseCurriculumHeader) view.findViewById(C8207R.id.course_curriculum_header);
        this.f43342u = courseCurriculumHeader;
        courseCurriculumHeader.m45881f(this.f43308E, true);
        this.f43342u.setOnOptionListener(this.f43311H);
        View viewFindViewById3 = view.findViewById(C8207R.id.view_reload);
        this.f43334m = viewFindViewById3;
        viewFindViewById3.setOnClickListener(new ViewOnClickListenerC12628i0());
        this.f43340s = (TextView) view.findViewById(C8207R.id.show_empty);
        this.f43341t = (TextView) view.findViewById(C8207R.id.show_empty1);
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) view.findViewById(C8207R.id.refresh_layout);
        this.f43330i = smartRefreshLayout;
        smartRefreshLayout.mo121848U(this.f43324U);
        this.f43346y = new PPTTaskHeader(getContext());
        this.f43329h = (SwipeRecyclerView) view.findViewById(C8207R.id.rv_task);
        m48968pa();
        CourseTopicLabel courseTopicLabel = new CourseTopicLabel(getContext());
        this.f43305B = courseTopicLabel;
        courseTopicLabel.setLogo(C8207R.drawable.ic_course_topic);
        this.f43305B.setOnClickListener(new C12630j0());
        m48961ic();
        CourseExamWorkLabel courseExamWorkLabel = new CourseExamWorkLabel(getContext());
        this.f43306C = courseExamWorkLabel;
        courseExamWorkLabel.setLogo(C8207R.drawable.ic_course_work_exam);
        this.f43306C.setOnClickListener(new C12632k0());
        m48956fc();
        this.f43329h.m131410c(this.f43305B);
        this.f43329h.m131410c(this.f43306C);
        this.f43346y.setOnClickListener(new ViewOnClickListenerC12634l0());
        this.f43329h.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f43329h.addOnScrollListener(new C12611a());
        ClassTaskAdapter classTaskAdapter = new ClassTaskAdapter(this.f43326e, this.f43335n);
        this.f43338q = classTaskAdapter;
        classTaskAdapter.m48810s(this.f43318O);
        this.f43329h.setOnItemClickListener(this.f43320Q);
        this.f43329h.setOnItemMenuClickListener(this.f43321R);
        this.f43329h.setOnItemLongClickListener(this.f43319P);
        this.f43329h.setSwipeMenuCreator(this.f43322S);
        this.f43329h.setAdapter(this.f43338q);
    }

    /* renamed from: jb */
    private void m48880jb() {
        Curriculum curriculum = this.f43308E;
        if (curriculum != null) {
            this.f43307D.m51062x(curriculum.getLessonConfigUuid(), this.f43308E.getLessonId(), this.f43308E.getCurriculumId());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ob */
    public void m48890ob() {
        if (this.f43344w.m31680b()) {
            return;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f43329h.getLayoutManager();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        if ((this.f43329h.getAdapter().getItemCount() - this.f43329h.getHeaderCount()) - this.f43329h.getFooterCount() <= iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition || iFindLastVisibleItemPosition <= 1) {
            this.f43344w.m31681c();
        } else {
            this.f43344w.m31683e();
        }
    }

    /* renamed from: qb */
    private void m48893qb() {
        this.f43307D.m51049k().observe(getViewLifecycleOwner(), new C12614b0());
    }

    /* renamed from: ra */
    private List<MissionListData> m48895ra(List<Attachment> list, List<MissionGroup> taskList) {
        ArrayList arrayList = new ArrayList();
        for (MissionGroup missionGroup : taskList) {
            MissionListData missionListData = new MissionListData();
            missionListData.setMissionGroup(missionGroup);
            ArrayList arrayList2 = new ArrayList();
            for (Attachment attachment : list) {
                AttChatCourse att_chat_course = attachment.getAtt_chat_course();
                if (att_chat_course != null && C26117w.m106852d(missionGroup.getId(), att_chat_course.getPlanId())) {
                    arrayList2.add(attachment);
                }
            }
            missionListData.setMissionList(arrayList2);
            arrayList.add(missionListData);
        }
        return arrayList;
    }

    /* renamed from: rb */
    private void m48896rb() {
        this.f43307D.m51061w().observe(getViewLifecycleOwner(), new C12631k());
    }

    /* renamed from: sa */
    private void m48898sa(String noteId) {
        CourseCurriculumHeader courseCurriculumHeader = this.f43342u;
        Curriculum curriculum = courseCurriculumHeader != null ? courseCurriculumHeader.getCurriculum() : null;
        if (curriculum == null) {
            return;
        }
        this.f43307D.m51043d(curriculum.getLessonId(), curriculum.getLessonConfigUuid(), noteId, curriculum.getCurriculumId()).observe(this, new C12620e0(curriculum));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ta */
    public void m48900ta() {
        this.f43307D.m51044e(AccountManager.m97946E().m97969F().getPuid(), AccountManager.m97946E().m97969F().getFid()).observe(this, new C12625h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: tb */
    public void m48901tb() {
        Intent intent = new Intent(getContext(), (Class<?>) ShowNoteActivity.class);
        intent.putExtra("courseId", this.f43327f.f23564id);
        Clazz clazz = this.f43328g;
        if (clazz != null) {
            intent.putExtra("classId", clazz.f23564id);
        }
        intent.putExtra("editorName", this.f43327f.name);
        intent.putExtra("teachPlanId", this.f43308E.getTeachPlanId());
        intent.putExtra("role", this.f43327f.role);
        intent.putExtra(C10883e.f36843a, C10883e.f36860i0);
        startActivity(intent);
    }

    /* renamed from: ua */
    private VideoItem m48903ua(CloudVideoObject videoObject, String objectId) {
        VideoItem videoItem = new VideoItem(objectId);
        VideoAddress videoAddress = new VideoAddress();
        ArrayList arrayList = new ArrayList();
        if (!C26117w.m106865q(videoObject.getHd())) {
            ClarityItem clarityItem = new ClarityItem();
            clarityItem.setType(ClarityItem.f95263HD);
            clarityItem.setUrl(videoObject.getHd());
            clarityItem.setClarityString(getString(C24946R.string.clarity_HD));
            arrayList.add(clarityItem);
        }
        if (!C26117w.m106865q(videoObject.getSd())) {
            ClarityItem clarityItem2 = new ClarityItem();
            clarityItem2.setType(ClarityItem.f95265SD);
            clarityItem2.setUrl(videoObject.getSd());
            clarityItem2.setClarityString(getString(C24946R.string.clarity_SD));
            arrayList.add(clarityItem2);
        }
        if (!C26117w.m106865q(videoObject.getMd())) {
            ClarityItem clarityItem3 = new ClarityItem();
            clarityItem3.setType(ClarityItem.f95264MD);
            clarityItem3.setUrl(videoObject.getMd());
            clarityItem3.setClarityString(getString(C24946R.string.clarity_MD));
            arrayList.add(clarityItem3);
        }
        videoAddress.setCarityList(arrayList);
        videoItem.setAddress(videoAddress);
        videoItem.setName("");
        return videoItem;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: va */
    public void m48906va() {
        this.f43307D.m51045g(this.f43327f.f23564id, this.f43328g.f23564id, "《" + this.f43327f.name + "》" + this.f43328g.name, AccountManager.m97946E().m97969F().getPuid()).observe(this, new C12629j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: vb */
    public void m48907vb(String url) {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(url);
        webViewerParams.setUseClientTool(2);
        Intent intent = new Intent(this.f43326e, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, f43297X0);
    }

    /* renamed from: yb */
    private void m48912yb(Resource resource) {
        if (resource != null) {
            Object contents = resource.getContents();
            if (contents instanceof YunPan) {
                YunPan yunPan = (YunPan) contents;
                if (C10355f0.m39515x0(yunPan) || C10355f0.m39456O(yunPan)) {
                    m48846Pa(yunPan);
                    return;
                }
                if (C10355f0.m39467Z(yunPan)) {
                    m48840Ma(yunPan);
                    return;
                }
                if (C10355f0.m39481g0(yunPan)) {
                    m48834Ib(yunPan);
                    return;
                }
                if (C10355f0.m39485i0(yunPan)) {
                    m48834Ib(yunPan);
                    return;
                }
                if (C10355f0.m39460S(yunPan)) {
                    m48834Ib(yunPan);
                } else if (C10355f0.m39435A0(yunPan)) {
                    m48834Ib(yunPan);
                } else {
                    new C21234p().m83857i(getContext(), this, resource);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zb */
    public void m48914zb() {
        ArrayList<Clazz> arrayList = this.f43327f.clazzList;
        if (arrayList == null || arrayList.isEmpty()) {
            C6932e.m25629k(getContext(), this.f43327f.f23564id, this, new C12613b());
        } else {
            m48915Ab();
        }
    }

    /* renamed from: Da */
    public void m48918Da() {
        Curriculum curriculum = this.f43308E;
        if (curriculum == null || !C33960f.m137137m(curriculum.getEditUrl())) {
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUseClientTool(2);
        webViewerParams.setUrl(this.f43308E.getEditUrl());
        Intent intent = new Intent(getContext(), (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, 37142);
    }

    /* renamed from: Db */
    public void m48919Db(ClassTaskItem taskItem) {
        JSONObject jSONObject;
        if (C33960f.m137134j(1000L) || taskItem == null) {
            return;
        }
        try {
            if (taskItem.getItemType() != ClassTaskItem.ITEM_TYPE_TASK) {
                if (taskItem.getItemType() == ClassTaskItem.ITEM_TYPE_PPT) {
                    ClassPPT classPPT = taskItem.getClassPPT();
                    jSONObject = C26117w.m106865q(classPPT.getExtraInfo()) ? null : new JSONObject(classPPT.getExtraInfo());
                    if (jSONObject != null) {
                        WebViewerParams webViewerParams = new WebViewerParams();
                        webViewerParams.setUrl(jSONObject.optString("url"));
                        webViewerParams.setUseClientTool(2);
                        Intent intent = new Intent(this.f43326e, (Class<?>) WebAppViewerActivity.class);
                        intent.putExtra("webViewerParams", webViewerParams);
                        startActivity(intent);
                        return;
                    }
                    return;
                }
                return;
            }
            ClassTask classTask = taskItem.getClassTask();
            int status = classTask.getStatus();
            String aid = classTask.getAid();
            jSONObject = C26117w.m106865q(classTask.getExtraInfo()) ? null : new JSONObject(classTask.getExtraInfo());
            if (!"0".equals(classTask.getAid()) && classTask.getStatus() == 1) {
                this.f43343v.add(classTask);
            }
            m48969pb(classTask);
            if (classTask.getActiveType() == 17 && status != 0) {
                if (jSONObject != null) {
                    m48921Eb(classTask, jSONObject);
                    return;
                }
                return;
            }
            if (classTask.getActiveType() == 5) {
                if (status == 0) {
                    m48975xb(classTask);
                    return;
                }
                if (jSONObject != null) {
                    String strOptString = jSONObject.optString("topicId");
                    String strOptString2 = jSONObject.optString("groupId");
                    String strOptString3 = jSONObject.optString("uuid");
                    if (C26117w.m106867s(strOptString) && C26117w.m106867s(strOptString2)) {
                        C6518a.m23606k(getActivity(), "小组id不能为空").m23623s();
                        return;
                    } else {
                        TopicBodyFragment.m59307Ad(this.f43326e, strOptString2, "", "", Integer.valueOf(strOptString).intValue(), aid, strOptString3);
                        return;
                    }
                }
                return;
            }
            if (classTask.getActiveType() == 27 && status == 1) {
                C6934g c6934gM25647g = C6934g.m25647g();
                Clazz clazz = this.f43328g;
                clazz.course = this.f43327f;
                c6934gM25647g.m25668k(this.f43326e, clazz, true);
                return;
            }
            if (classTask.getActiveType() == 44) {
                m48932Lb(jSONObject);
                return;
            }
            if (classTask.getActiveType() == 45) {
                m48925Gb(jSONObject);
                return;
            }
            if (classTask.getActiveType() == 46) {
                m48917Cb(classTask, jSONObject);
                return;
            }
            if (classTask.getActiveType() == 48) {
                m48973wb(classTask, jSONObject);
                return;
            }
            if (classTask.getActiveType() == 58) {
                m48933Mb(classTask, jSONObject);
                return;
            }
            if (jSONObject != null) {
                WebViewerParams webViewerParams2 = new WebViewerParams();
                webViewerParams2.setUrl(jSONObject.optString("url"));
                webViewerParams2.setUseClientTool(2);
                Intent intent2 = new Intent(this.f43326e, (Class<?>) WebAppViewerActivity.class);
                intent2.putExtra("webViewerParams", webViewerParams2);
                startActivity(intent2);
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: Eb */
    public final void m48921Eb(ClassTask task, JSONObject extraInfoObject) {
        int iOptInt = extraInfoObject.optInt("status");
        String strOptString = extraInfoObject.optString("description");
        if (iOptInt != 0 && iOptInt != 1 && iOptInt != 3) {
            if (task.getIfReview() == 1) {
                CustomerDialog customerDialog = new CustomerDialog(this.f43326e);
                customerDialog.m24879v("此直播不支持回看").m24869N(getString(C8207R.string.comment_done), new DialogInterfaceOnClickListenerC12641s());
                customerDialog.show();
                return;
            } else {
                if (C16689r1.m64771c()) {
                    C16689r1.m64774f(this.f43326e);
                    return;
                }
                try {
                    LiveParams liveParams = (LiveParams) C41243d.m166798a().m107935r(new JSONObject(strOptString).toString(), LiveParams.class);
                    if (liveParams == null) {
                        return;
                    }
                    if (liveParams.getIsYunShi() == 1) {
                        C21727k1.m86033i(this.f43326e, liveParams, task.getTypeTitle());
                        return;
                    } else {
                        C16651j3.m64717k(this.f43326e, strOptString, task.getTypeTitle());
                        return;
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                    return;
                }
            }
        }
        if (!C16689r1.m64771c()) {
            try {
                LiveParams liveParams2 = (LiveParams) C41243d.m166798a().m107935r(new JSONObject(strOptString).toString(), LiveParams.class);
                if (liveParams2 == null) {
                    return;
                }
                if (liveParams2.getIsYunShi() == 1) {
                    C21727k1.m86033i(this.f43326e, liveParams2, task.getTypeTitle());
                    return;
                } else {
                    C16651j3.m64722p(this.f43326e, strOptString, task.getTypeTitle());
                    return;
                }
            } catch (Exception e12) {
                e12.printStackTrace();
                return;
            }
        }
        if (C16689r1.m64770b() != 1) {
            C16689r1.m64774f(this.f43326e);
            return;
        }
        LiveParams liveParamsM48935Oa = m48935Oa(strOptString, iOptInt);
        if (liveParamsM48935Oa == null) {
            return;
        }
        if (liveParamsM48935Oa.equals(C16622e.m64612a().m64616c().getLiveParams())) {
            CustomerDialog customerDialog2 = new CustomerDialog(getContext());
            customerDialog2.m24879v("此直播正在观看").m24869N(C7649b.f24733I, new DialogInterfaceOnClickListenerC12640r());
            customerDialog2.show();
        } else {
            try {
                C16622e.m64612a().m64616c().m63987C(liveParamsM48935Oa, task.getTypeTitle());
            } catch (LiveException e13) {
                C6335d.m22919d().mo22908e(C16669n1.f59435a, (String) null, e13);
            }
        }
    }

    /* renamed from: Fa */
    public final void m48922Fa(boolean fold) {
        if (fold) {
            List<ClassTaskItem> list = this.f43335n;
            if (list == null) {
                return;
            }
            int size = list.size() - this.f43345x.size();
            Iterator<ClassTaskItem> it = this.f43335n.iterator();
            int iIndexOf = 0;
            while (it.hasNext()) {
                ClassTaskItem next = it.next();
                if (next.getItemType() == ClassTaskItem.ITEM_TYPE_GROUP) {
                    if (next.getTaskGroup().getId() == 30579) {
                        iIndexOf = this.f43335n.indexOf(next);
                        it.remove();
                    }
                } else if (iIndexOf >= size) {
                    it.remove();
                }
            }
        } else {
            this.f43335n.addAll(this.f43345x);
        }
        m48847Pb();
        this.f43338q.notifyDataSetChanged();
    }

    /* renamed from: Fb */
    public final void m48923Fb(ClassTask task, int from) {
        Bundle bundle = new Bundle();
        bundle.putInt("mode", 1);
        bundle.putInt("from", from);
        bundle.putString("aid", task.getAid() + "");
        C8107h.m31046a(getContext(), EditorForTaskFragment.class, bundle);
    }

    /* renamed from: Gb */
    public final void m48925Gb(JSONObject jsonObject) {
        Intent intent = new Intent(getContext(), (Class<?>) NoticeBodyActivity.class);
        int iOptInt = jsonObject.optInt(C33668q.f128738h);
        if (iOptInt == 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("isMirror", this.f43327f.isMirror);
        bundle.putInt(C33668q.f128738h, iOptInt);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    /* renamed from: Ha */
    public final BottomItem m48926Ha(int id2, String title, int icon) {
        BottomItem bottomItem = new BottomItem();
        bottomItem.setId(id2);
        bottomItem.setTitle(title);
        bottomItem.setLeft(icon);
        return bottomItem;
    }

    /* renamed from: Hb */
    public final void m48927Hb() {
        Intent intent = new Intent(getContext(), (Class<?>) ClassPPTActivity.class);
        C12265d.m47318b().m47322e("course", this.f43327f);
        C12265d.m47318b().m47322e("clazz", this.f43328g);
        startActivity(intent);
    }

    /* renamed from: Jb */
    public final void m48928Jb(ClassTask task) {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(task.getQrCodeTransfer());
        webViewerParams.setUseClientTool(2);
        Intent intent = new Intent(this.f43326e, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: Ka */
    public final int m48929Ka(TaskGroup group, int position) {
        int size = this.f43335n.subList(0, position).size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            ClassTaskItem classTaskItem = this.f43335n.get(size);
            if (classTaskItem.getItemType() != ClassTaskItem.ITEM_TYPE_GROUP) {
                size--;
            } else {
                if (classTaskItem.getTaskGroup().getId() == 30577) {
                    return 0;
                }
                if (classTaskItem.getTaskGroup().getId() == 30578) {
                    return 1;
                }
                if (classTaskItem.getTaskGroup().getId() == 30579) {
                    return 2;
                }
            }
        }
        return 0;
    }

    /* renamed from: Lb */
    public final void m48932Lb(JSONObject extraInfo) {
        String strOptString = extraInfo.optString("resourceData");
        if (C26117w.m106867s(strOptString)) {
            return;
        }
        Resource resource = (Resource) C41243d.m166798a().m107935r(strOptString, Resource.class);
        if (C26117w.m106852d(resource.getCataid(), "100000019")) {
            m48912yb(resource);
        } else if (C26117w.m106852d(resource.getCataid(), "100000015")) {
            m48930Kb(resource);
        } else {
            new C21234p().m83857i(getContext(), this, resource);
        }
    }

    /* renamed from: Mb */
    public final void m48933Mb(ClassTask task, JSONObject jsonObject) {
        String strOptString = jsonObject.optString("aid");
        Intent intent = new Intent(this.f43326e, (Class<?>) ShowNoteActivity.class);
        intent.putExtra("courseId", this.f43327f.f23564id);
        Clazz clazz = this.f43328g;
        if (clazz != null) {
            intent.putExtra("classId", clazz.f23564id);
        }
        intent.putExtra("editorName", this.f43327f.name);
        intent.putExtra("teachPlanId", strOptString + "");
        intent.putExtra("role", this.f43327f.role);
        intent.putExtra(C10883e.f36843a, C10883e.f36860i0);
        intent.putExtra("list_tools", new int[]{C7688e.f24982k, C7688e.f24978g, C7688e.f24984m, C7688e.f24983l, C7688e.f24977f, C7688e.f24997z, C7688e.f24971b, C7688e.f24979h, C7688e.f24987p, C7688e.f24951I, C7688e.f24961S, C7688e.f24981j, C7688e.f24952J, C7688e.f24948F, C7688e.f24964V, C7688e.f24946D, C7688e.f24970a0, C7688e.f24990s, C7688e.f24950H, C7688e.f24975d, C7688e.f24954L});
        startActivityForResult(intent, 37141);
    }

    /* renamed from: Oa */
    public LiveParams m48935Oa(String description, int type) {
        if (description == null || type != 4) {
            return null;
        }
        return (LiveParams) C41243d.m166798a().m107935r(C41243d.m166798a().m107913D(description), LiveParams.class);
    }

    /* renamed from: Qb */
    public final void m48936Qb(C12264c manager) {
        List<ClassTaskItem> list = this.f43335n;
        if (list == null) {
            return;
        }
        List<ClassTaskItem> list2 = manager.m47304k().get(C12264c.f42137n);
        for (ClassTaskItem classTaskItem : list) {
            if (classTaskItem.getItemType() == ClassTaskItem.ITEM_TYPE_TASK_GROUP) {
                for (ClassTaskItem classTaskItem2 : list2) {
                    if (classTaskItem2.getTaskGroup().getId() == classTaskItem.getTaskGroup().getId()) {
                        classTaskItem.getTaskGroup().setName(classTaskItem2.getTaskGroup().getName());
                    }
                }
            }
        }
        this.f43338q.notifyDataSetChanged();
    }

    /* renamed from: Ta */
    public final List<ClassTaskItem> m48938Ta(Map<Integer, List<ClassTaskItem>> map) {
        ArrayList arrayList = new ArrayList();
        this.f43345x = new ArrayList<>();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        arrayList2.addAll(map.get(C12264c.f42138o));
        arrayList.addAll(map.get(C12264c.f42139p));
        this.f43345x.addAll(map.get(C12264c.f42140q));
        ClassTaskItem classTaskItem = new ClassTaskItem();
        TaskGroup taskGroup = new TaskGroup();
        taskGroup.setId(30577L);
        taskGroup.setName("未开始");
        taskGroup.setType(-1);
        classTaskItem.setItemType(ClassTaskItem.ITEM_TYPE_GROUP);
        classTaskItem.setTaskGroup(taskGroup);
        if (!arrayList2.isEmpty()) {
            arrayList2.add(0, classTaskItem);
        }
        ClassTaskItem classTaskItem2 = new ClassTaskItem();
        TaskGroup taskGroup2 = new TaskGroup();
        taskGroup2.setId(30578L);
        classTaskItem2.setItemType(ClassTaskItem.ITEM_TYPE_GROUP);
        taskGroup2.setName("进行中");
        taskGroup2.setType(-1);
        classTaskItem2.setTaskGroup(taskGroup2);
        if (!arrayList.isEmpty()) {
            arrayList.add(0, classTaskItem2);
        }
        ClassTaskItem classTaskItem3 = new ClassTaskItem();
        classTaskItem3.setItemType(ClassTaskItem.ITEM_TYPE_GROUP);
        TaskGroup taskGroup3 = new TaskGroup();
        taskGroup3.setId(30579L);
        taskGroup3.setName("已结束");
        taskGroup3.setType(-1);
        classTaskItem3.setTaskGroup(taskGroup3);
        if (!this.f43345x.isEmpty()) {
            this.f43345x.add(0, classTaskItem3);
        }
        arrayList3.addAll(arrayList);
        arrayList3.addAll(arrayList2);
        arrayList3.addAll(this.f43345x);
        return arrayList3;
    }

    /* renamed from: Tb */
    public void m48939Tb(boolean chooseTeachPlan) {
        this.f43310G = chooseTeachPlan;
    }

    /* renamed from: Ua */
    public String m48940Ua(String spKey) {
        return spKey + "_" + AccountManager.m97946E().m97969F().getPuid();
    }

    /* renamed from: Ub */
    public void m48941Ub(Clazz clazz) {
        this.f43328g = clazz;
    }

    /* renamed from: Va */
    public final void m48942Va(Clazz clazz) {
        Intent intent = new Intent(getContext(), (Class<?>) OnKeyChatActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("course", C6932e.m25626h(this.f43327f));
        bundle.putParcelable("clazz", clazz);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    /* renamed from: Vb */
    public void m48943Vb(Course course) {
        this.f43327f = course;
    }

    /* renamed from: Xb */
    public void m48945Xb(Curriculum curriculum) {
        this.f43308E = curriculum;
    }

    /* renamed from: ab */
    public final void m48947ab(Result result, ClassTask task) {
        this.f43343v.clear();
        if (result.getStatus() == 1) {
            ClassTask classTask = (ClassTask) result.getData();
            if (classTask.getStatus() == task.getStatus()) {
                List<ClassTaskItem> list = this.f43335n;
                if (list != null) {
                    Iterator<ClassTaskItem> it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        ClassTaskItem next = it.next();
                        if (next.getItemType() == ClassTaskItem.ITEM_TYPE_TASK && Objects.equals(next.getClassTask().getAid(), classTask.getAid())) {
                            next.setClassTask(classTask);
                            break;
                        }
                    }
                } else {
                    return;
                }
            }
            this.f43338q.notifyDataSetChanged();
        }
    }

    /* renamed from: fc */
    public void m48956fc() {
        if (this.f43307D.m51048j() != null) {
            this.f43306C.setCourseAuthority(this.f43307D.m51048j());
        } else {
            this.f43306C.setTvLabel(getResources().getString(C8207R.string.course_exam_test));
        }
    }

    /* renamed from: gb */
    public boolean m48957gb() {
        return this.f43310G;
    }

    /* renamed from: hb */
    public boolean m48958hb() {
        return this.f43309F;
    }

    /* renamed from: hc */
    public void m48959hc(String value) {
        JSONArray jSONArrayOptJSONArray;
        CourseCurriculumHeader courseCurriculumHeader = this.f43342u;
        TeachPlan teachPlan = null;
        Curriculum curriculum = courseCurriculumHeader != null ? courseCurriculumHeader.getCurriculum() : null;
        if (curriculum != null && C33960f.m137127c(curriculum.getTeachPlanPPT()) && C33960f.m137127c(curriculum.getTeachPlanId())) {
            if (value != null) {
                try {
                    JSONObject jSONObject = new JSONObject(value);
                    if (Objects.equals(jSONObject.optString("typeflag"), C23252g.f85770w) && (jSONArrayOptJSONArray = jSONObject.optJSONArray(C39569b.a.f143600m)) != null && jSONArrayOptJSONArray.length() > 0) {
                        teachPlan = (TeachPlan) C0133a.m637b(jSONArrayOptJSONArray.getJSONObject(0).toString(), TeachPlan.class);
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
            if (teachPlan == null) {
                return;
            }
            this.f43307D.m51041B(curriculum.getLessonId(), curriculum.getLessonConfigUuid(), teachPlan.getPptObjectId(), teachPlan.getAid(), teachPlan.getTitle(), curriculum.getCurriculumId()).observe(this, new C12616c0(curriculum));
        }
    }

    /* renamed from: ib */
    public void m48960ib() {
        if (C26117w.m106865q(this.f43328g.bbsid)) {
            return;
        }
        C11563d c11563dM44343l = C11563d.m44343l();
        Clazz clazz = this.f43328g;
        c11563dM44343l.m44352j("", clazz.bbsid, clazz.f23564id).observe(getViewLifecycleOwner(), new C12644v());
    }

    /* renamed from: ic */
    public void m48961ic() {
        if (this.f43307D.m51048j() == null || this.f43307D.m51048j().getDiscuss() != 1) {
            this.f43305B.m26253b();
        } else {
            this.f43305B.m26255d();
        }
    }

    /* renamed from: j9 */
    public final void m48962j9() {
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.m24858C("确认从其他班级同步活动?");
        customerDialog.m24869N(getResources().getString(C8207R.string.f26861ok), new DialogInterfaceOnClickListenerC12647y());
        customerDialog.m24864I(getResources().getString(C8207R.string.cancel), null);
        customerDialog.show();
    }

    /* renamed from: lb */
    public void m48964lb() {
        if (this.f43335n.isEmpty()) {
            this.f43347z = false;
            C11563d.m44343l().m44358q(this.f43327f.f23564id, this.f43328g.f23564id, "", "0,1").observe(this, new C12626h0());
        }
    }

    /* renamed from: oa */
    public final void m48967oa() {
        this.f43335n.clear();
        this.f43335n.addAll(0, this.f43337p);
        this.f43335n.addAll(this.f43336o);
        this.f43338q.notifyDataSetChanged();
    }

    /* renamed from: pa */
    public final void m48968pa() {
        LoadMoreFooter loadMoreFooter = new LoadMoreFooter(getContext());
        this.f43344w = loadMoreFooter;
        this.f43329h.m131409b(loadMoreFooter);
        this.f43329h.setLoadMoreView(this.f43344w);
        this.f43329h.setAutoLoadMore(true);
        this.f43344w.mo31679a(null);
        this.f43329h.setLoadMoreListener(null);
        this.f43344w.m31681c();
    }

    /* renamed from: wa */
    public void m48972wa(String uuid, String title, String qrcode) {
        ChaoXingClass chaoXingClass = new ChaoXingClass();
        this.f43316M = chaoXingClass;
        chaoXingClass.setUuid(uuid);
        this.f43316M.setTitle(title);
        this.f43316M.setQrcode(qrcode);
        this.f43312I.m153894p(this.f43316M);
        if (this.f43312I.isShowing()) {
            return;
        }
        this.f43312I.show();
    }

    /* renamed from: wb */
    public final void m48973wb(ClassTask task, JSONObject jsonObject) {
        JSONObject jSONObject;
        try {
            String strOptString = jsonObject.optString("chapterData");
            if (C26117w.m106867s(strOptString)) {
                return;
            }
            JSONObject jSONObject2 = new JSONObject(strOptString);
            JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("chapterList");
            String strOptString2 = jSONObject2.optString("id");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0 || (jSONObject = jSONArrayOptJSONArray.getJSONObject(0)) == null) {
                return;
            }
            String strOptString3 = jSONObject.optString("id");
            Intent intent = new Intent(getActivity(), (Class<?>) ChapterDetailActivity.class);
            intent.putExtra("knowledgeId", strOptString3);
            intent.putExtra("courseId", strOptString2);
            intent.putExtra("comefrom", "teacher");
            intent.putExtra("isMirror", this.f43327f.isMirror);
            intent.putExtra("singleBrowse", true);
            startActivity(intent);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: xa */
    public final void m48974xa(Clazz clazz) {
        if (C26117w.m106867s(clazz.chatid)) {
            m48942Va(clazz);
            return;
        }
        Intent intent = new Intent(getContext(), (Class<?>) CourseChatActivity.class);
        ChatCourseInfo chatCourseInfoM33903s0 = C8768q1.m33733O0(getContext()).m33903s0(clazz, true);
        intent.putExtra("chatCourseInfo", chatCourseInfoM33903s0);
        intent.putExtra("imGroupName", chatCourseInfoM33903s0.getChatid());
        intent.putExtra(C10883e.f36843a, C10883e.f36873p);
        CourseChatActivity.m36568Zb(getContext(), intent);
    }

    /* renamed from: xb */
    public final void m48975xb(ClassTask classTask) {
        Intent intent = new Intent(getActivity(), (Class<?>) ClassTopicDiscussionActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("course", this.f43327f);
        bundle.putParcelable("curClazz", this.f43328g);
        bundle.putParcelable("editClassTask", classTask);
        intent.putExtras(bundle);
        getActivity().startActivity(intent);
    }

    /* renamed from: za */
    public void m48976za(int type) {
        CourseCurriculumHeader courseCurriculumHeader = this.f43342u;
        Curriculum curriculum = courseCurriculumHeader != null ? courseCurriculumHeader.getCurriculum() : null;
        if (curriculum == null) {
            return;
        }
        String attachmentArr = curriculum.getAttachmentArr();
        ArrayList arrayList = C33960f.m137127c(attachmentArr) ? null : (ArrayList) C0133a.m638c(attachmentArr, new C12618d0().m2969g());
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        C18599q.m73202F(getContext(), this, type, arrayList, false, false, true, true, 37143, curriculum.getCourseNoteContent(), curriculum.getCourseNoteTitle(), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Aa */
    public void m48822Aa() {
        C18599q.m73202F(getContext(), this, 14, null, false, false, true, true, f43293V0, "", "", "{\n    \"insertMethod\": \"zss_editor.insertMethod({\\\"methodType\\\":\\\"method_other\\\"})\"\n}");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Bb */
    public void m48825Bb() {
        C22674c.m90871b(getActivity(), "", C21883s.m87264t8(this.f43328g.f23564id, this.f43327f.f23564id));
    }

    /* renamed from: Pa */
    private void m48846Pa(YunPan yunPan) {
        C11563d.m44343l().m44351i(C2987b.m4497r(yunPan.getFid(), yunPan.getIsMirror(), yunPan.getMirrorConfig()), yunPan.getResid(), yunPan.getObjectId()).observe(this, new C12639q(yunPan));
    }

    /* renamed from: Xa */
    private void m48861Xa(Result data) {
        if (data.getStatus() == 1) {
            CloudObject cloudObject = (CloudObject) data.getData();
            if (cloudObject != null && !C26117w.m106865q(cloudObject.getHttp())) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(cloudObject.getHttp());
                TopicImageViewerActivity.m60132C5(getContext(), arrayList, 0);
                return;
            }
            C6518a.m23606k(getContext(), "获取图片地址出错！").m23623s();
            return;
        }
        C6518a.m23606k(getContext(), "获取图片地址出错！").m23623s();
    }

    /* renamed from: ub */
    private void m48904ub() {
        m48844Ob();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ya */
    public void m48911ya() {
        C18599q.m73202F(getContext(), this, 14, null, false, false, true, true, f43292P0, "", "", "{\n    \"insertMethod\": \"zss_editor.insertMethod({\\\"methodType\\\":\\\"method_dingding\\\"})\"\n}");
    }

    /* renamed from: Ab */
    public final void m48915Ab() {
        ChatCourseInfo chatCourseInfoM33903s0;
        Context context = getContext();
        Course course = this.f43327f;
        Intent intentM54290e = C14125v.m54290e(context, null, course.bbsid, null, course, 1, m48833Ia(), this.f43327f.clazzList);
        if (this.f43328g != null && this.f43327f != null && (chatCourseInfoM33903s0 = C8768q1.m33733O0(getContext()).m33903s0(this.f43328g, false)) != null) {
            intentM54290e.putExtra(C10883e.f36845b, C10883e.f36854f0);
            intentM54290e.putExtra("clazzData", chatCourseInfoM33903s0);
        }
        startActivity(intentM54290e);
    }

    /* renamed from: Ca */
    public final void m48916Ca(ClassTaskItem task) {
        C11563d.m44343l().m44354m(task.getClassTask().getAid(), 1).observe(this, new C12645w(task));
    }

    /* renamed from: Cb */
    public final void m48917Cb(ClassTask task, JSONObject jo2) {
        try {
            ChatCourseInfo chatCourseInfo = null;
            if (task.getStatus() == 2) {
                CustomerDialog customerDialog = new CustomerDialog(getContext());
                customerDialog.m24879v(getResources().getString(C8207R.string.class_task_student_feed_back_tips));
                customerDialog.m24869N("知道了", null);
                customerDialog.show();
                return;
            }
            if (task.getStatus() == 0) {
                WebViewerParams webViewerParams = new WebViewerParams();
                webViewerParams.setUrl(jo2.optString("url"));
                webViewerParams.setUseClientTool(2);
                Intent intent = new Intent(this.f43326e, (Class<?>) WebAppViewerActivity.class);
                intent.putExtra("webViewerParams", webViewerParams);
                startActivity(intent);
                return;
            }
            JSONObject jSONObjectOptJSONObject = jo2.optJSONObject("courseChatInfo");
            if (jSONObjectOptJSONObject != null) {
                chatCourseInfo = (ChatCourseInfo) C41243d.m166798a().m107935r(jSONObjectOptJSONObject.toString(), ChatCourseInfo.class);
            }
            if (chatCourseInfo != null && !C26117w.m106867s(chatCourseInfo.getChatid())) {
                Intent intent2 = new Intent(getActivity(), (Class<?>) CourseChatActivity.class);
                intent2.putExtra("chatCourseInfo", chatCourseInfo);
                intent2.putExtra("imGroupName", chatCourseInfo.getChatid());
                long jOptLong = jo2.optLong("loadTimestamp", 0L);
                if (jOptLong > 0) {
                    intent2.putExtra("firstMsgTime", jOptLong);
                }
                intent2.putExtra(C10883e.f36843a, C10883e.f36826J);
                startActivity(intent2);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: Ea */
    public final void m48920Ea() {
        C12264c c12264cM47294i = C12264c.m47294i(getContext());
        c12264cM47294i.m47310q(this.f43335n);
        c12264cM47294i.m47316w(1);
        c12264cM47294i.m47313t(C12264c.f42135l);
        c12264cM47294i.m47312s(this.f43327f);
        c12264cM47294i.m47311r(this.f43328g);
        Intent intent = new Intent(getContext(), (Class<?>) EditTaskActivity.class);
        intent.putExtra("editMode", C12264c.f42135l);
        startActivityForResult(intent, 37138);
    }

    /* renamed from: Ga */
    public final void m48924Ga(ClassTaskItem fold, int position) {
        TaskGroup taskGroup = fold.getTaskGroup();
        if (fold.isFold()) {
            fold.setFold(!fold.isFold());
            if (m48929Ka(taskGroup, position) == 0) {
                this.f43335n.addAll(position + 1, taskGroup.getUnStartList());
                this.f43338q.notifyDataSetChanged();
                return;
            } else if (m48929Ka(taskGroup, position) == 1) {
                this.f43335n.addAll(position + 1, taskGroup.getStartList());
                this.f43338q.notifyDataSetChanged();
                return;
            } else {
                if (m48929Ka(taskGroup, position) == 2) {
                    this.f43335n.addAll(position + 1, taskGroup.getEndList());
                    this.f43338q.notifyDataSetChanged();
                    return;
                }
                return;
            }
        }
        fold.setFold(!fold.isFold());
        ArrayList<ClassTaskItem> arrayList = new ArrayList();
        if (m48929Ka(taskGroup, position) == 0) {
            arrayList.addAll(taskGroup.getUnStartList());
        } else if (m48929Ka(taskGroup, position) == 1) {
            arrayList.addAll(taskGroup.getStartList());
        } else if (m48929Ka(taskGroup, position) == 2) {
            arrayList.addAll(taskGroup.getEndList());
        }
        for (ClassTaskItem classTaskItem : arrayList) {
            List<ClassTaskItem> list = this.f43335n;
            if (list == null) {
                break;
            }
            Iterator<ClassTaskItem> it = list.iterator();
            while (it.hasNext()) {
                ClassTaskItem next = it.next();
                if (next.getItemType() == ClassTaskItem.ITEM_TYPE_TASK && Objects.equals(next.getClassTask().getAid(), classTaskItem.getClassTask().getAid())) {
                    it.remove();
                }
            }
        }
        this.f43338q.notifyDataSetChanged();
    }

    /* renamed from: Kb */
    public final void m48930Kb(Resource resource) {
        Intent intent;
        Object objM82696o = ResourceClassBridge.m82696o(resource);
        if (objM82696o instanceof ResWeb) {
            ResWeb resWeb = (ResWeb) objM82696o;
            int toolbarType = resWeb.getToolbarType();
            if (toolbarType == 2) {
                intent = new Intent(getContext(), (Class<?>) WebAppCommonViewer.class);
            } else {
                intent = new Intent(getContext(), (Class<?>) WebAppViewerActivity.class);
            }
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setReferer(resource.getReferer());
            webViewerParams.setUseClientTool(toolbarType);
            webViewerParams.setToolbarType(toolbarType);
            webViewerParams.setUrl(resWeb.getResUrl());
            webViewerParams.setTitle(resWeb.getResTitle());
            if (resWeb.getSourceConfig() != null) {
                if (!C26117w.m106852d("100000001", resWeb.getSourceConfig().getCataid()) && !C26117w.m106852d("100000006", resWeb.getSourceConfig().getCataid()) && !C26117w.m106852d("100000005", resWeb.getSourceConfig().getCataid())) {
                    webViewerParams.setScreenCastControl(1);
                } else {
                    webViewerParams.setScreenCastControl(0);
                }
            }
            webViewerParams.setShowCloseBtnOnForwardPage(1);
            intent.putExtra("webViewerParams", webViewerParams);
            startActivity(intent);
        }
    }

    /* renamed from: Nb */
    public final void m48934Nb(Result result) {
        String rawData = result.getRawData();
        if (C26117w.m106867s(rawData)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(rawData);
            if (jSONObject.optInt("status") == 1) {
                int iOptInt = jSONObject.optInt("count");
                result.setStatus(1);
                result.setData(Integer.valueOf(iOptInt));
                return;
            }
            result.setStatus(0);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: Rb */
    public final void m48937Rb() {
        if (!isAdded() || this.f43343v.isEmpty()) {
            return;
        }
        ClassTask classTask = this.f43343v.get(0);
        C11563d.m44343l().m44356o(classTask.getAid()).observe(getViewLifecycleOwner(), new C12622f0(classTask));
    }

    /* renamed from: Wa */
    public final void m48944Wa(Result data, ClassTaskItem task) {
        if (data.getStatus() == 1) {
            this.f43347z = false;
            m48965mb(true);
        }
    }

    /* renamed from: Za */
    public final void m48946Za(Result data) {
        if (data.getStatus() == 1) {
            ClassTaskData classTaskData = (ClassTaskData) data.getData();
            if (classTaskData != null && classTaskData.getData() != null) {
                ArrayList arrayList = new ArrayList();
                List<ClassPPT> list = classTaskData.getData().getList();
                if (list != null && !list.isEmpty()) {
                    for (ClassPPT classPPT : list) {
                        ClassTaskItem classTaskItem = new ClassTaskItem();
                        classTaskItem.setItemType(ClassTaskItem.ITEM_TYPE_PPT);
                        classTaskItem.setClassPPT(classPPT);
                        arrayList.add(classTaskItem);
                    }
                    this.f43337p.clear();
                    this.f43337p.addAll(arrayList);
                    m48967oa();
                }
            }
            m48847Pb();
            return;
        }
        C6518a.m23606k(getContext(), data.getMessage()).m23623s();
    }

    /* renamed from: ac */
    public void m48948ac(final ClassTaskItem task) throws Resources.NotFoundException {
        String string = getResources().getString(C8207R.string.activity_delete_message);
        ClassTask classTask = task.getClassTask();
        if (classTask != null && classTask.getStatus() == 0) {
            string = getResources().getString(C8207R.string.something_delete_resource);
        }
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.m24858C(string).m24867L(C25727R.string.common_delete, new DialogInterfaceOnClickListenerC12643u(task)).m24862G(C25727R.string.dialog_cancel_button, null);
        customerDialog.show();
    }

    /* renamed from: bb */
    public final void m48949bb(Result result) {
        if (result.getStatus() == 1) {
            this.f43304A = ((Integer) result.getData()).intValue();
            m48847Pb();
        }
    }

    /* renamed from: cb */
    public final void m48950cb(Result data) {
        if (!C26117w.m106867s(data.getRawData())) {
            this.f43347z = false;
            m48965mb(true);
        }
    }

    /* renamed from: cc */
    public final void m48951cc() {
        C12264c c12264cM47294i = C12264c.m47294i(getContext());
        c12264cM47294i.m47310q(this.f43335n);
        c12264cM47294i.m47316w(1);
        c12264cM47294i.m47313t(C12264c.f42136m);
        c12264cM47294i.m47312s(this.f43327f);
        c12264cM47294i.m47311r(this.f43328g);
        Intent intent = new Intent(getContext(), (Class<?>) EditTaskActivity.class);
        intent.putExtra("editMode", C12264c.f42136m);
        startActivityForResult(intent, 37139);
    }

    /* renamed from: db */
    public final void m48952db(Result data, boolean refresh) {
        if (data.getStatus() == 1) {
            try {
                if (!C26117w.m106867s(data.getRawData())) {
                    new JSONObject(data.getRawData());
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
            this.f43329h.m131417o(false, false);
            this.f43344w.mo31685g(false, false);
            Map<Integer, List<ClassTaskItem>> map = (Map) data.getData();
            m48955fb(map);
            List<ClassTaskItem> listM48938Ta = m48938Ta(map);
            if (listM48938Ta != null) {
                this.f43330i.mo121849V();
                this.f43336o.clear();
                this.f43336o.addAll(listM48938Ta);
                m48967oa();
                if (this.f43347z) {
                    m48922Fa(true);
                }
            }
            m48847Pb();
            return;
        }
        C6518a.m23606k(getContext(), data.getMessage()).m23623s();
    }

    /* renamed from: dc */
    public final void m48953dc() {
        C11563d.m44343l().m44357p(this.f43327f.f23564id, AccountManager.m97946E().m97969F().getPuid(), this.f43328g.f23564id).observe(this, new C12648z());
    }

    /* renamed from: eb */
    public final void m48954eb(Result data) {
        CourseTopicLabel.GroupRecentData groupRecentData;
        if (data.getStatus() == 1 && (groupRecentData = (CourseTopicLabel.GroupRecentData) data.getData()) != null) {
            this.f43305B.m26256e(groupRecentData);
        }
    }

    /* renamed from: fb */
    public final void m48955fb(Map<Integer, List<ClassTaskItem>> map) {
        C12264c.m47294i(getContext()).m47315v(map);
    }

    /* renamed from: mb */
    public void m48965mb(boolean refresh) {
        if (!isAdded()) {
            return;
        }
        C11563d.m44343l().m44358q(this.f43327f.f23564id, this.f43328g.f23564id, "", "0,1,2").observe(getViewLifecycleOwner(), new C12624g0(refresh));
    }

    /* renamed from: nb */
    public final void m48966nb(ClassTaskItem task) {
        C12264c c12264cM47294i = C12264c.m47294i(getContext());
        c12264cM47294i.m47310q(this.f43335n);
        ArrayList arrayList = new ArrayList();
        arrayList.add(task);
        c12264cM47294i.m47317x(arrayList);
        c12264cM47294i.m47316w(1);
        c12264cM47294i.m47313t(39169);
        c12264cM47294i.m47312s(this.f43327f);
        c12264cM47294i.m47311r(this.f43328g);
        Intent intent = new Intent(getContext(), (Class<?>) EditTaskActivity.class);
        intent.putExtra("editMode", 39169);
        startActivityForResult(intent, 37137);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Attachment attachment;
        Attachment attachment2;
        String cid;
        int intExtra;
        if (requestCode != 37137 && requestCode != 37138 && requestCode != 37139) {
            if (requestCode != 37139) {
                if (requestCode == 37140) {
                    m48844Ob();
                } else if (requestCode == 37142) {
                    if (data != null && (intExtra = data.getIntExtra("level", -1)) != -1 && intExtra > 0) {
                        data.putExtra("level", intExtra - 1);
                        getActivity().setResult(-1, data);
                        getActivity().finish();
                    }
                } else if (requestCode == 37143) {
                    if (resultCode == -1 && data != null && (attachment2 = (Attachment) data.getParcelableExtra("noteAttachment")) != null && attachment2.getAtt_note() != null && (cid = attachment2.getAtt_note().getCid()) != null) {
                        m48898sa(cid);
                    }
                } else if (requestCode != 37152 && requestCode != 37144 && requestCode != 37145) {
                    if (requestCode == 37153) {
                        if (!this.f43312I.isShowing()) {
                            this.f43312I.show();
                        }
                    } else if (requestCode == 37154 && resultCode == -1) {
                        m48900ta();
                    }
                } else {
                    if (resultCode == -1 && data != null && (attachment = (Attachment) data.getParcelableExtra("noteAttachment")) != null && attachment.getAtt_note() != null) {
                        this.f43317N = attachment.getAtt_note().getCid();
                        if (requestCode == 37152) {
                            this.f43312I.m153899u("线上教学");
                        } else {
                            this.f43312I.m153899u(attachment.getAtt_note().getTitle());
                        }
                    }
                    if (!this.f43312I.isShowing()) {
                        this.f43312I.show();
                    }
                }
            }
        } else {
            C12264c c12264cM47294i = C12264c.m47294i(getContext());
            if (c12264cM47294i.m47309p()) {
                m48965mb(true);
            } else {
                m48936Qb(c12264cM47294i);
            }
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f43326e = activity;
        this.f43307D = (ClassTaskViewModel) new ViewModelProvider(getActivity()).get(ClassTaskViewModel.class);
        EventBus.getDefault().register(this);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        if (container == null) {
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        if (this.f43327f != null && this.f43328g != null && this.f43308E != null) {
            View viewInflate = inflater.inflate(C8207R.layout.class_task_curriculum_list, (ViewGroup) null);
            initView(viewInflate);
            m48880jb();
            m48893qb();
            m48896rb();
            m48965mb(false);
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return viewInflate;
        }
        getActivity().finish();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        EventBus.getDefault().unregister(this);
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        if (!this.f43343v.isEmpty()) {
            m48937Rb();
        }
        if (this.f43307D.m51048j() != null && this.f43307D.m51048j().getDiscuss() == 1) {
            m48960ib();
        }
        m48854Sb();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    /* renamed from: pb */
    public final void m48969pb(ClassTask task) {
        if (task.getActiveType() == 5) {
            return;
        }
        ClassCastScreenManager.m101093h().m101104I(task.getExtraInfo());
    }

    /* renamed from: qa */
    public final void m48970qa() {
        if (getActivity() instanceof ClassTaskActivity) {
            ((ClassTaskActivity) getActivity()).m48778Y8();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void updateMission(C32548f event) {
        event.m132450a();
        this.f43345x.clear();
        this.f43347z = false;
        if (event.m132450a() == -4) {
            new Handler().postDelayed(new RunnableC12612a0(), 3000L);
        } else {
            m48965mb(true);
        }
    }

    /* renamed from: kb */
    public void m48963kb() {
    }
}
