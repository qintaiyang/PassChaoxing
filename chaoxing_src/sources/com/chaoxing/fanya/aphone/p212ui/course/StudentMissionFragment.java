package com.chaoxing.fanya.aphone.p212ui.course;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.aphone.p212ui.CourseMissionFooter;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.ChapterDetailActivity;
import com.chaoxing.fanya.aphone.p212ui.course.CourseExamWorkLabel;
import com.chaoxing.fanya.aphone.p212ui.course.CourseMissionAdapter;
import com.chaoxing.fanya.aphone.p212ui.course.CourseTopicLabel;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.CourseMissionItem;
import com.chaoxing.fanya.common.model.LiveStatus;
import com.chaoxing.fanya.common.model.StudentMission;
import com.chaoxing.fanya.common.model.StudentMissionData;
import com.chaoxing.fanya.common.model.StudentMissionGroup;
import com.chaoxing.lib_calculator.C7649b;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.p217ui.CourseChatActivity;
import com.chaoxing.mobile.chat.p217ui.LargeCourseMessageActivity;
import com.chaoxing.mobile.clouddisk.C10350d;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.CloudObject;
import com.chaoxing.mobile.clouddisk.CloudVideoObject;
import com.chaoxing.mobile.clouddisk.bean.CloudMediaResponse;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.course.persistence.C11563d;
import com.chaoxing.mobile.course.persistence.C11588l0;
import com.chaoxing.mobile.course.persistence.p224db.TaskRedCount;
import com.chaoxing.mobile.course.persistence.p224db.TaskRedCountDatabase;
import com.chaoxing.mobile.course.viewmodel.StudentCourseViewModel;
import com.chaoxing.mobile.fanya.CourseAuthority;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.group.p230ui.TopicBodyActivity;
import com.chaoxing.mobile.group.p230ui.TopicImageViewerActivity;
import com.chaoxing.mobile.live.C16622e;
import com.chaoxing.mobile.live.C16651j3;
import com.chaoxing.mobile.live.C16669n1;
import com.chaoxing.mobile.live.C16689r1;
import com.chaoxing.mobile.live.LiveException;
import com.chaoxing.mobile.live.LiveParams;
import com.chaoxing.mobile.note.p238ui.ShowNoteActivity;
import com.chaoxing.mobile.notify.NoticeInfo;
import com.chaoxing.mobile.notify.p239ui.NoticeBodyActivity;
import com.chaoxing.mobile.resource.C21234p;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.YunPan;
import com.chaoxing.mobile.rklive.C21727k1;
import com.chaoxing.mobile.study.util.C22674c;
import com.chaoxing.mobile.webapp.C23296s;
import com.chaoxing.mobile.webapp.WebViewerParams;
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
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import cu.C32300a;
import cu.InterfaceC32301b;
import de.C32518b;
import hk.C33668q;
import ie.C33960f;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import jm.C35161a;
import jm.C35163c;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p047bk.C2987b;
import p1063wv.C41243d;
import p684jg.C35143b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class StudentMissionFragment extends BaseFragment {

    /* renamed from: A */
    public static final int f22959A = 3;

    /* renamed from: B */
    public static final int f22960B = 34448;

    /* renamed from: z */
    public static final int f22961z = 2;

    /* renamed from: e */
    public SwipeRecyclerView f22962e;

    /* renamed from: f */
    public View f22963f;

    /* renamed from: g */
    public CourseMissionFooter f22964g;

    /* renamed from: h */
    public TextView f22965h;

    /* renamed from: i */
    public CourseTopicLabel f22966i;

    /* renamed from: j */
    public CourseMissionAdapter f22967j;

    /* renamed from: k */
    public Course f22968k;

    /* renamed from: l */
    public Clazz f22969l;

    /* renamed from: o */
    public CourseMissionItem f22972o;

    /* renamed from: p */
    public CourseAuthority f22973p;

    /* renamed from: q */
    public String f22974q;

    /* renamed from: s */
    public CourseExamWorkLabel f22976s;

    /* renamed from: t */
    public CourseExamWorkLabel f22977t;

    /* renamed from: u */
    public String f22978u;

    /* renamed from: v */
    public StudentCourseViewModel f22979v;

    /* renamed from: y */
    public YunPan f22982y;

    /* renamed from: m */
    public List<StudentMissionData> f22970m = new ArrayList();

    /* renamed from: n */
    public List<CourseMissionItem> f22971n = new ArrayList();

    /* renamed from: r */
    public boolean f22975r = true;

    /* renamed from: w */
    public boolean f22980w = false;

    /* renamed from: x */
    public CourseMissionAdapter.InterfaceC7073f f22981x = new C7248o();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentMissionFragment$a */
    public class C7234a implements Observer<C32518b<Result>> {
        public C7234a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                return;
            }
            if (apiResponse.m132376g()) {
                StudentMissionFragment.this.m26871R9(apiResponse.f125855c);
            } else {
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentMissionFragment$b */
    public class C7235b implements Observer<C32518b<CloudMediaResponse>> {

        /* renamed from: a */
        public final /* synthetic */ YunPan f22984a;

        public C7235b(final YunPan val$yunPan) {
            this.f22984a = val$yunPan;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudMediaResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                return;
            }
            if (apiResponse.m132376g()) {
                StudentMissionFragment.this.m26873T9(apiResponse.f125855c, this.f22984a);
            } else {
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentMissionFragment$c */
    public class C7236c implements Observer<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ StudentMission f22986a;

        public C7236c(final StudentMission val$mission) {
            this.f22986a = val$mission;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean insert) {
            if (insert == null || !insert.booleanValue()) {
                return;
            }
            StudentMissionFragment.this.m26875V9(1, this.f22986a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentMissionFragment$d */
    public class C7237d implements Observer<C32518b<Result>> {

        /* renamed from: a */
        public final /* synthetic */ StudentMission f22988a;

        public C7237d(final StudentMission val$mission) {
            this.f22988a = val$mission;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> response) {
            if (response.m132375f()) {
                StudentMissionFragment.this.f22963f.setVisibility(0);
                return;
            }
            StudentMissionFragment.this.f22963f.setVisibility(8);
            if (response.m132376g()) {
                StudentMissionFragment.this.m26870Q9(response.f125855c, this.f22988a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentMissionFragment$e */
    public class C7238e implements Observer<C32518b<Result>> {

        /* renamed from: a */
        public final /* synthetic */ StudentMission f22990a;

        public C7238e(final StudentMission val$mission) {
            this.f22990a = val$mission;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> response) {
            if (response.m132375f()) {
                StudentMissionFragment.this.f22963f.setVisibility(0);
                return;
            }
            StudentMissionFragment.this.f22963f.setVisibility(8);
            if (response.m132376g()) {
                StudentMissionFragment.this.m26872S9(response.f125855c, this.f22990a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentMissionFragment$f */
    public class DialogInterfaceOnClickListenerC7239f implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC7239f() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentMissionFragment$g */
    public class DialogInterfaceOnClickListenerC7240g implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC7240g() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentMissionFragment$h */
    public class C7241h implements Observer<C32518b<Result>> {
        public C7241h() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> response) {
            Result result;
            if (!response.m132375f() && response.m132376g()) {
                StudentMissionFragment.this.f22963f.setVisibility(8);
                if (response.m132376g() && (result = response.f125855c) != null && result.getStatus() == 1) {
                    if (((Integer) response.f125855c.getData()).intValue() == 1) {
                        StudentMissionFragment.this.f22976s.m26031e();
                    } else {
                        StudentMissionFragment.this.f22976s.m26029c();
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentMissionFragment$i */
    public class C7242i implements Observer<C32518b<Result>> {
        public C7242i() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> response) {
            if (response.m132375f()) {
                StudentMissionFragment.this.f22963f.setVisibility(0);
                return;
            }
            StudentMissionFragment.this.f22963f.setVisibility(8);
            if (response.m132376g()) {
                StudentMissionFragment.this.m26869P9(response.f125855c);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentMissionFragment$j */
    public class C7243j implements Observer<C32518b<Result>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f22996a;

        public C7243j(final boolean val$refresh) {
            this.f22996a = val$refresh;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> response) throws Resources.NotFoundException {
            if (response.m132375f()) {
                StudentMissionFragment.this.f22963f.setVisibility(0);
                return;
            }
            StudentMissionFragment.this.f22963f.setVisibility(8);
            if (response.m132376g()) {
                StudentMissionFragment.this.f22980w = true;
                if (this.f22996a) {
                    if (StudentMissionFragment.this.getContext() instanceof StudentCourseActivity) {
                        ((StudentCourseActivity) StudentMissionFragment.this.getContext()).m26459E6();
                    } else if (StudentMissionFragment.this.getContext() instanceof StudentCurriculumCourseActivity) {
                        ((StudentCurriculumCourseActivity) StudentMissionFragment.this.getContext()).m26777Y6();
                    }
                    StudentMissionFragment.this.f22972o = null;
                }
                StudentMissionFragment.this.m26874U9(response.f125855c, this.f22996a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentMissionFragment$k */
    public class C7244k implements CourseExamWorkLabel.InterfaceC7021b {
        public C7244k() {
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.CourseExamWorkLabel.InterfaceC7021b
        /* renamed from: a */
        public void mo26032a() {
            C35163c.m139572B0();
            StudentMissionFragment.this.m26886ja();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentMissionFragment$l */
    public class C7245l implements CourseExamWorkLabel.InterfaceC7021b {
        public C7245l() {
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.CourseExamWorkLabel.InterfaceC7021b
        /* renamed from: a */
        public void mo26032a() {
            StudentMissionFragment.this.m26887ka();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentMissionFragment$m */
    public class C7246m implements CourseTopicLabel.InterfaceC7099b {
        public C7246m() {
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.CourseTopicLabel.InterfaceC7099b
        /* renamed from: a */
        public void mo26262a() {
            C35163c.m139648y0();
            StudentMissionFragment.this.m26837ia();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentMissionFragment$n */
    public class C7247n extends RecyclerView.OnScrollListener {
        public C7247n() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            super.onScrollStateChanged(recyclerView, newState);
            StudentMissionFragment.this.m26836ca();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentMissionFragment$o */
    public class C7248o implements CourseMissionAdapter.InterfaceC7073f {
        public C7248o() {
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.CourseMissionAdapter.InterfaceC7073f
        /* renamed from: a */
        public void mo26167a(CourseMissionItem item) {
            if (!C33960f.m137134j(500L) && item.getType() == 24721) {
                StudentMissionFragment.this.m26890na(item.getMission());
            }
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.CourseMissionAdapter.InterfaceC7073f
        /* renamed from: b */
        public void mo26168b(CourseMissionItem item) {
            StudentMissionFragment.this.f22972o = item;
            StudentMissionFragment.this.m26857C9(item);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentMissionFragment$p */
    public class C7249p implements CourseMissionFooter.InterfaceC6936b {
        public C7249p() {
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.CourseMissionFooter.InterfaceC6936b
        public void onClick() {
            StudentMissionFragment.this.m26897va();
        }
    }

    /* renamed from: C9 */
    public final void m26857C9(CourseMissionItem item) {
        item.setFold(true);
        StudentMissionGroup group = item.getGroup();
        Iterator<CourseMissionItem> it = this.f22971n.iterator();
        while (it.hasNext()) {
            CourseMissionItem next = it.next();
            if (next.getType() != 24721) {
                if (group.getId() == next.getGroup().getId()) {
                    it.remove();
                }
            } else if (next.getMission().getGroupId() == group.getId()) {
                it.remove();
            }
        }
        m26880ba(true);
    }

    /* renamed from: D9 */
    private String m26834D9() {
        try {
            return C33960f.m137137m(this.f22978u) ? URLEncoder.encode(this.f22978u, "UTF-8") : "";
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: aa */
    public static StudentMissionFragment m26835aa(Bundle args) {
        StudentMissionFragment studentMissionFragment = new StudentMissionFragment();
        studentMissionFragment.setArguments(args);
        return studentMissionFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ca */
    public void m26836ca() {
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f22962e.getLayoutManager();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        int itemCount = (this.f22962e.getOriginAdapter().getItemCount() - this.f22962e.getHeaderCount()) - this.f22962e.getFooterCount();
        int i11 = iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition;
        if (i11 <= 1 || itemCount <= i11 || iFindLastVisibleItemPosition == -1) {
            this.f22964g.m25695g();
        } else {
            this.f22964g.m25694f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ia */
    public void m26837ia() {
        ChatCourseInfo chatCourseInfoM33903s0;
        Course course = this.f22968k;
        if (course.clazzList == null) {
            course.clazzList = new ArrayList<>();
        }
        if (this.f22968k.clazzList.isEmpty()) {
            Clazz clazz = new Clazz();
            Clazz clazz2 = this.f22969l;
            clazz.name = clazz2.name;
            clazz.f23564id = clazz2.f23564id;
            clazz.chatid = clazz2.chatid;
            clazz.bbsid = clazz2.bbsid;
            this.f22968k.clazzList.add(clazz);
        }
        Context context = getContext();
        String str = this.f22969l.bbsid;
        Course course2 = this.f22968k;
        Intent intentM54290e = C14125v.m54290e(context, null, str, null, course2, 0, 0, course2.clazzList);
        if (this.f22969l != null && this.f22968k != null && (chatCourseInfoM33903s0 = C8768q1.m33733O0(getContext()).m33903s0(this.f22969l, false)) != null) {
            intentM54290e.putExtra(C10883e.f36845b, C10883e.f36854f0);
            intentM54290e.putExtra("clazzData", chatCourseInfoM33903s0);
        }
        startActivity(intentM54290e);
    }

    private void initView(View view) {
        this.f22962e = (SwipeRecyclerView) view.findViewById(C8207R.id.rv_mission);
        View viewFindViewById = view.findViewById(C8207R.id.loading);
        this.f22963f = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f22964g = new CourseMissionFooter(getContext());
        CourseTopicLabel courseTopicLabel = new CourseTopicLabel(getContext());
        this.f22966i = courseTopicLabel;
        courseTopicLabel.setLogo(C8207R.drawable.ic_course_topic);
        CourseExamWorkLabel courseExamWorkLabel = new CourseExamWorkLabel(getContext());
        this.f22976s = courseExamWorkLabel;
        courseExamWorkLabel.setLogo(C8207R.drawable.ic_course_work_exam);
        this.f22976s.setShowDivider(this.f22975r);
        this.f22976s.setTvLabel(getResources().getString(C8207R.string.course_exam_test));
        this.f22976s.setStudentCourseAuthority(this.f22973p);
        this.f22976s.setOnClickListener(new C7244k());
        CourseExamWorkLabel courseExamWorkLabel2 = new CourseExamWorkLabel(getContext());
        this.f22977t = courseExamWorkLabel2;
        courseExamWorkLabel2.setLogo(C8207R.drawable.ic_course_experiment_report);
        this.f22977t.setShowDivider(this.f22975r);
        this.f22977t.setTvLabel(getResources().getString(C8207R.string.course_experiment_report));
        this.f22977t.setOnClickListener(new C7245l());
        this.f22962e.setLayoutManager(new LinearLayoutManager(getActivity()));
        CourseAuthority courseAuthority = this.f22973p;
        if (courseAuthority == null || courseAuthority.getPhoneDiscuss() == 1) {
            this.f22962e.m131410c(this.f22966i);
        }
        CourseAuthority courseAuthority2 = this.f22973p;
        if (courseAuthority2 != null && (courseAuthority2.getPhoneExam() == 1 || this.f22973p.getPhoneWork() == 1)) {
            this.f22962e.m131410c(this.f22976s);
        }
        if (this.f22968k.containsAppInfo(17)) {
            this.f22962e.m131410c(this.f22977t);
        }
        this.f22966i.setOnClickListener(new C7246m());
        this.f22962e.m131409b(this.f22964g);
        this.f22964g.m25690b();
        this.f22962e.addOnScrollListener(new C7247n());
        CourseMissionAdapter courseMissionAdapter = new CourseMissionAdapter(getContext(), this.f22971n);
        this.f22967j = courseMissionAdapter;
        courseMissionAdapter.m26165s(this.f22975r);
        this.f22962e.setAdapter(this.f22967j);
        this.f22967j.m26166t(this.f22981x);
        this.f22965h = (TextView) view.findViewById(C8207R.id.tv_empty);
    }

    /* renamed from: ta */
    private void m26849ta() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(C10355f0.m39449H0(this.f22982y));
        C10350d.m39415l(requireContext()).m39422i(requireActivity(), arrayList, 0);
    }

    /* renamed from: B9 */
    public final VideoItem m26856B9(CloudVideoObject videoObject, String objectId) {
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

    /* renamed from: I9 */
    public final HashMap<String, String> m26862I9() {
        HashMap<String, String> map = new HashMap<>();
        if (C33960f.m137137m(this.f22978u)) {
            map.put(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND, this.f22978u);
        }
        return map;
    }

    /* renamed from: K9 */
    public final int m26864K9() {
        int i11 = 0;
        for (CourseMissionItem courseMissionItem : this.f22971n) {
            if (courseMissionItem.getType() == 24721 && courseMissionItem.getMission().getIsLook() == 0) {
                i11++;
            }
        }
        return i11;
    }

    /* renamed from: L9 */
    public WebViewerParams m26865L9(String title, String url) {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setTitle(title);
        webViewerParams.setUseClientTool(1);
        webViewerParams.setUrl(url);
        return webViewerParams;
    }

    /* renamed from: M9 */
    public final void m26866M9() {
        Clazz clazz = this.f22969l;
        if (clazz == null || clazz.course == null) {
            return;
        }
        C11588l0 c11588l0M44571d = C11588l0.m44571d(getContext());
        Clazz clazz2 = this.f22969l;
        c11588l0M44571d.m44577j(this, clazz2.course.f23564id, clazz2.f23564id, clazz2.cpi).observe(this, new C7241h());
    }

    /* renamed from: N9 */
    public void m26867N9(Clazz clazz, boolean openMission) {
        Intent intent = C26117w.m106865q(clazz.chatid) ? new Intent(getContext(), (Class<?>) LargeCourseMessageActivity.class) : new Intent(getContext(), (Class<?>) CourseChatActivity.class);
        ChatCourseInfo chatCourseInfoM33903s0 = C8768q1.m33733O0(getContext()).m33903s0(this.f22969l, true);
        intent.putExtra("chatCourseInfo", chatCourseInfoM33903s0);
        intent.putExtra("imGroupName", chatCourseInfoM33903s0.getChatid());
        intent.putExtra("openMission", openMission);
        intent.putExtra(C10883e.f36843a, C10883e.f36873p);
        startActivity(intent);
    }

    /* renamed from: T9 */
    public final void m26873T9(CloudMediaResponse data, YunPan yunPan) {
        this.f22982y = yunPan;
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
                    classCastScreenManagerM101093h.m101115T(getContext(), str, data2.getHd(), data2.getSd(), data2.getMd(), "");
                    return;
                } else {
                    classCastScreenManagerM101093h.m101133q(getContext(), str, "");
                    return;
                }
            }
            if (!C10355f0.m39515x0(yunPan)) {
                m26882ea();
                return;
            }
            Intent intent = new Intent(getContext(), (Class<?>) ExtendPlayerActivity.class);
            VideoItem videoItemM26856B9 = m26856B9(data2, yunPan.getObjectId());
            Bundle bundle = new Bundle();
            bundle.putParcelable("videoItem", videoItemM26856B9);
            bundle.putBoolean("videoCompleteExist", true);
            intent.putExtras(bundle);
            startActivity(intent);
        }
    }

    /* renamed from: W9 */
    public boolean m26876W9() {
        return this.f22980w;
    }

    /* renamed from: X9 */
    public void m26877X9(boolean refresh) {
        Clazz clazz = this.f22969l;
        if (clazz == null) {
            return;
        }
        C11588l0.m44571d(getContext()).m44576i(this.f22969l.course.f23564id, clazz.f23564id, this.f22974q).observe(getViewLifecycleOwner(), new C7243j(refresh));
    }

    /* renamed from: Y9 */
    public final void m26878Y9(StudentMission mission) {
        TaskRedCount taskRedCount = new TaskRedCount();
        taskRedCount.setAid(mission.getId());
        Clazz clazz = this.f22969l;
        taskRedCount.setClassId(clazz == null ? "" : clazz.f23564id);
        taskRedCount.setCourseId(this.f22968k.f23564id);
        taskRedCount.setPuid(AccountManager.m97946E().m97969F().getPuid());
        taskRedCount.setRead(1);
        taskRedCount.setStartTime(mission.getStartTime().longValue());
        C11588l0.m44571d(getContext()).m44580m(taskRedCount).observe(this, new C7236c(mission));
    }

    /* renamed from: Z9 */
    public final void m26879Z9() {
        Clazz clazz = this.f22969l;
        if (clazz == null || C26117w.m106865q(clazz.bbsid)) {
            return;
        }
        C11588l0 c11588l0M44571d = C11588l0.m44571d(getContext());
        Clazz clazz2 = this.f22969l;
        c11588l0M44571d.m44574g("", clazz2.f23564id, clazz2.bbsid).observe(this, new C7242i());
    }

    /* renamed from: ba */
    public final void m26880ba(boolean fold) {
        this.f22972o.setFold(fold);
        this.f22967j.notifyDataSetChanged();
        if (!fold) {
            this.f22964g.m25692d();
        } else {
            this.f22964g.m25696h();
            this.f22964g.setFooterClickListener(new C7249p());
        }
    }

    /* renamed from: da */
    public final void m26881da(boolean refresh) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        for (StudentMissionData studentMissionData : this.f22970m) {
            StudentMissionGroup group = studentMissionData.getGroup();
            List<StudentMission> childList = studentMissionData.getChildList();
            if (childList != null && !childList.isEmpty()) {
                CourseMissionItem courseMissionItem = new CourseMissionItem();
                courseMissionItem.setType(CourseMissionAdapter.f22380e);
                courseMissionItem.setGroup(group);
                courseMissionItem.setFold(false);
                arrayList.add(courseMissionItem);
            }
            for (StudentMission studentMission : childList) {
                TaskRedCount taskRedCountMo44428c = TaskRedCountDatabase.m44408h(getContext()).mo44409i().mo44428c(AccountManager.m97946E().m97969F().getPuid(), studentMission.getId());
                if (studentMission.getStartTime().longValue() < m26859F9() || studentMission.getStatus() != 1) {
                    studentMission.setIsLook(1);
                } else if (taskRedCountMo44428c == null) {
                    try {
                        studentMission.setIsLook(0);
                    } catch (Exception e11) {
                        e11.printStackTrace();
                        studentMission.setIsLook(1);
                    }
                } else if (Long.parseLong(studentMission.getId()) <= 0) {
                    studentMission.setIsLook(1);
                } else if (Objects.equals(taskRedCountMo44428c.getAid(), studentMission.getId())) {
                    studentMission.setIsLook(taskRedCountMo44428c.getRead());
                } else {
                    studentMission.setIsLook(0);
                }
                CourseMissionItem courseMissionItem2 = new CourseMissionItem();
                courseMissionItem2.setType(CourseMissionAdapter.f22381f);
                if (studentMission.getIsLook() == 0) {
                    i11++;
                }
                courseMissionItem2.setMission(studentMission);
                arrayList.add(courseMissionItem2);
            }
        }
        this.f22971n.clear();
        this.f22971n.addAll(arrayList);
        if (this.f22971n.isEmpty()) {
            this.f22965h.setVisibility(8);
            this.f22964g.m25690b();
            if (getActivity() instanceof StudentCourseActivity) {
                ((StudentCourseActivity) getActivity()).m26478e6();
            }
        } else {
            this.f22965h.setVisibility(8);
            this.f22964g.m25695g();
        }
        if (getContext() instanceof StudentCourseActivity) {
            ((StudentCourseActivity) getContext()).m26470T6(i11);
        } else if (getContext() instanceof StudentCurriculumCourseActivity) {
            ((StudentCurriculumCourseActivity) getContext()).m26786r7(i11);
        }
        this.f22967j.notifyDataSetChanged();
    }

    /* renamed from: fa */
    public final void m26883fa(StudentMission studentMission, String info) {
        JSONObject jSONObject;
        try {
            String strOptString = new JSONObject(info).optString("chapterData");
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
            intent.putExtra("clazzId", this.f22969l.f23564id);
            intent.putExtra("courseId", strOptString2);
            intent.putExtra("comefrom", ChapterDetailActivity.f21979P);
            intent.putExtra("isMirror", this.f22968k.isMirror);
            startActivity(intent);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: ga */
    public final void m26884ga(Resource resource) {
        if (resource != null) {
            Object contents = resource.getContents();
            if (contents instanceof YunPan) {
                YunPan yunPan = (YunPan) contents;
                if (C10355f0.m39515x0(yunPan) || C10355f0.m39456O(yunPan)) {
                    m26861H9(yunPan);
                    return;
                }
                if (C10355f0.m39467Z(yunPan)) {
                    m26858E9(yunPan);
                    return;
                }
                if (C10355f0.m39481g0(yunPan)) {
                    m26892pa(yunPan);
                    return;
                }
                if (C10355f0.m39485i0(yunPan)) {
                    m26892pa(yunPan);
                    return;
                }
                if (C10355f0.m39460S(yunPan)) {
                    m26892pa(yunPan);
                    return;
                }
                if (C10355f0.m39435A0(yunPan)) {
                    m26892pa(yunPan);
                    return;
                }
                HashMap map = new HashMap();
                try {
                    map.put(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND, C35161a.m139543a(new JSONObject(this.f22978u).optString("_from_")));
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                resource.setAnalysisMap(map);
                resource.setSourceFrom(1);
                new C21234p().m83857i(getContext(), this, resource);
            }
        }
    }

    /* renamed from: ja */
    public final void m26886ja() {
        if (this.f22968k.isMirror == 1) {
            C22674c.m90871b(getActivity(), "", C21883s.m86661E5(this.f22969l.f23564id, this.f22968k.f23564id));
            return;
        }
        FragmentActivity activity = getActivity();
        Clazz clazz = this.f22969l;
        C22674c.m90871b(activity, "", C21883s.m86721I5(clazz.f23564id, this.f22968k.f23564id, clazz.cpi));
    }

    /* renamed from: ma */
    public final void m26889ma(String data, int status, String title) {
        try {
            LiveParams liveParams = (LiveParams) C41243d.m166798a().m107935r(new JSONObject(data).toString(), LiveParams.class);
            if (liveParams == null) {
                return;
            }
            if (liveParams.getIsYunShi() == 1) {
                C21727k1.m86033i(getActivity(), liveParams, liveParams.getLiveTitle());
            } else if (status == 4) {
                C16651j3.m64717k(getContext(), data, title);
            } else {
                C16651j3.m64722p(getContext(), data, title);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: pa */
    public final void m26892pa(YunPan yunPan) {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(m26863J9(C21883s.m86738J7(yunPan.getObjectId())));
        webViewerParams.setUseClientTool(2);
        Intent intent = new Intent(getContext(), (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: qa */
    public final void m26893qa(StudentMission studentMission) {
        try {
            if (C26117w.m106867s(studentMission.getExtraInfo())) {
                return;
            }
            String strOptString = new JSONObject(studentMission.getExtraInfo()).optString("resourceData");
            if (C26117w.m106867s(strOptString)) {
                return;
            }
            Resource resource = (Resource) C41243d.m166798a().m107935r(strOptString, Resource.class);
            if (C26117w.m106852d(resource.getCataid(), "100000019")) {
                m26884ga(resource);
                return;
            }
            if (C33960f.m137137m(this.f22978u)) {
                HashMap map = new HashMap();
                String strOptString2 = "";
                try {
                    strOptString2 = new JSONObject(this.f22978u).optString("_from_");
                } catch (Exception unused) {
                }
                try {
                    map.put("_from_", URLEncoder.encode(strOptString2, "UTF-8"));
                    map.put("uid", AccountManager.m97946E().m97969F().getPuid());
                    map.put("busi", "1");
                    map.put(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND, m26834D9());
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                resource.setAnalysisMap(map);
            }
            new C21234p().m83857i(getContext(), this, resource);
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    /* renamed from: ra */
    public final void m26894ra(String info) {
        try {
            String strOptString = new JSONObject(info).optString("aid");
            Intent intent = new Intent(getContext(), (Class<?>) ShowNoteActivity.class);
            intent.putExtra("courseId", this.f22968k.f23564id);
            Clazz clazz = this.f22969l;
            if (clazz != null) {
                intent.putExtra("classId", clazz.f23564id);
            }
            if (C33960f.m137137m(this.f22978u)) {
                intent.putExtra("analysisExt", this.f22978u);
            }
            intent.putExtra("editorName", this.f22968k.name);
            intent.putExtra("teachPlanId", strOptString + "");
            intent.putExtra("role", this.f22968k.role);
            intent.putExtra(C10883e.f36843a, C10883e.f36860i0);
            startActivityForResult(intent, f22960B);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: sa */
    public final void m26895sa(String bbsId, String groupId, long topicId, String uuid) {
        Intent intent = new Intent(getContext(), (Class<?>) TopicBodyActivity.class);
        Bundle bundle = new Bundle();
        bundle.putInt("from", 2);
        bundle.putString("groupId", groupId);
        bundle.putString("groupBBSId", bbsId);
        bundle.putLong("topicId", topicId);
        bundle.putString("uuid", uuid);
        intent.putExtra("args", bundle);
        startActivity(intent);
    }

    /* renamed from: ua */
    public final boolean m26896ua() {
        CourseAuthority courseAuthority = this.f22973p;
        return courseAuthority == null || courseAuthority.getDiscuss() == 1;
    }

    /* renamed from: va */
    public final void m26897va() {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < this.f22970m.size(); i11++) {
            StudentMissionData studentMissionData = this.f22970m.get(i11);
            StudentMissionGroup group = studentMissionData.getGroup();
            CourseMissionItem courseMissionItem = this.f22972o;
            if (courseMissionItem != null && courseMissionItem.getGroup().getId() == group.getId()) {
                List<StudentMission> childList = studentMissionData.getChildList();
                if (!childList.isEmpty()) {
                    CourseMissionItem courseMissionItem2 = new CourseMissionItem();
                    courseMissionItem2.setType(CourseMissionAdapter.f22380e);
                    courseMissionItem2.setGroup(group);
                    courseMissionItem2.setFold(false);
                    arrayList.add(courseMissionItem2);
                    for (StudentMission studentMission : childList) {
                        CourseMissionItem courseMissionItem3 = new CourseMissionItem();
                        courseMissionItem3.setType(CourseMissionAdapter.f22381f);
                        courseMissionItem3.setMission(studentMission);
                        arrayList.add(courseMissionItem3);
                    }
                }
            }
        }
        this.f22971n.addAll(arrayList);
        m26880ba(false);
    }

    /* renamed from: E9 */
    public final void m26858E9(YunPan yunPan) {
        C11563d.m44343l().m44353k(yunPan.getObjectId()).observe(this, new C7234a());
    }

    /* renamed from: F9 */
    public long m26859F9() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(6, calendar.get(6) - 7);
        return calendar.getTimeInMillis();
    }

    /* renamed from: G9 */
    public final void m26860G9(StudentMission mission) {
        LiveParams liveParams = (LiveParams) C41243d.m166798a().m107935r(C41243d.m166798a().m107913D(mission.getDescription()), LiveParams.class);
        C11588l0.m44571d(getContext()).m44575h(liveParams.getStreamName(), liveParams.getVdoid()).observe(this, new C7238e(mission));
    }

    /* renamed from: H9 */
    public final void m26861H9(YunPan yunPan) {
        C11563d.m44343l().m44351i(C2987b.m4497r(yunPan.getFid(), yunPan.getIsMirror(), yunPan.getMirrorConfig()), yunPan.getResid(), yunPan.getObjectId()).observe(this, new C7235b(yunPan));
    }

    /* renamed from: J9 */
    public final String m26863J9(String url) {
        String strM26834D9 = m26834D9();
        StringBuilder sb2 = new StringBuilder();
        if (url.contains("?")) {
            int iIndexOf = url.indexOf("?");
            String strSubstring = url.substring(0, iIndexOf);
            String strSubstring2 = url.substring(iIndexOf + 1);
            sb2.append(strSubstring);
            sb2.append("&ext=" + strM26834D9);
            sb2.append("&" + strSubstring2);
        } else if (url.contains(C23296s.f85914c)) {
            int iIndexOf2 = url.indexOf("#");
            String strSubstring3 = url.substring(0, iIndexOf2);
            String strSubstring4 = url.substring(iIndexOf2);
            sb2.append(strSubstring3);
            sb2.append("&ext=" + strM26834D9);
            sb2.append(strSubstring4);
        } else {
            sb2.append(url);
            sb2.append("?ext=" + strM26834D9);
        }
        return sb2.toString();
    }

    /* renamed from: O9 */
    public void m26868O9(String title, String url) {
        WebViewerParams webViewerParamsM26865L9 = m26865L9(title, url);
        Intent intent = new Intent(getContext(), (Class<?>) WebAppCommonViewer.class);
        webViewerParamsM26865L9.setPostFields(m26862I9());
        intent.putExtra("webViewerParams", webViewerParamsM26865L9);
        startActivity(intent);
    }

    /* renamed from: P9 */
    public final void m26869P9(Result data) {
        CourseTopicLabel.GroupRecentData groupRecentData;
        if (data.getStatus() == 1 && (groupRecentData = (CourseTopicLabel.GroupRecentData) data.getData()) != null) {
            this.f22966i.m26256e(groupRecentData);
        }
    }

    /* renamed from: Q9 */
    public final void m26870Q9(Result data, StudentMission mission) {
        if (data.getStatus() == 1) {
            if (((Integer) data.getData()).intValue() != 1) {
                m26868O9("", mission.getUrl());
            } else {
                m26867N9(this.f22969l, true);
            }
        }
    }

    /* renamed from: R9 */
    public final void m26871R9(Result data) {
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

    /* renamed from: S9 */
    public final void m26872S9(Result data, final StudentMission mission) {
        if (data.getStatus() == 1) {
            LiveStatus liveStatus = (LiveStatus) data.getData();
            String strM107913D = C41243d.m166798a().m107913D(mission.getDescription());
            if (liveStatus.getLivestatus() == 4) {
                if (liveStatus.getIfreview() == 1) {
                    CustomerDialog customerDialog = new CustomerDialog(getContext());
                    customerDialog.m24879v("此直播不支持回看").m24869N(C7649b.f24733I, new DialogInterfaceOnClickListenerC7239f());
                    customerDialog.show();
                    return;
                } else if (C16689r1.m64771c()) {
                    C16689r1.m64774f(getContext());
                    return;
                } else {
                    m26889ma(strM107913D, 4, mission.getNameTwo());
                    return;
                }
            }
            if (C16689r1.m64771c()) {
                if (C16689r1.m64770b() == 1) {
                    if (strM107913D != null) {
                        LiveParams liveParams = (LiveParams) C41243d.m166798a().m107935r(strM107913D, LiveParams.class);
                        if (liveParams.equals(C16622e.m64612a().m64616c().getLiveParams())) {
                            CustomerDialog customerDialog2 = new CustomerDialog(getContext());
                            customerDialog2.m24879v("此直播正在观看").m24869N(C7649b.f24733I, new DialogInterfaceOnClickListenerC7240g());
                            customerDialog2.show();
                            return;
                        } else {
                            try {
                                C16622e.m64612a().m64616c().m63987C(liveParams, mission.getNameTwo());
                                return;
                            } catch (LiveException e11) {
                                C6335d.m22919d().mo22908e(C16669n1.f59435a, (String) null, e11);
                                return;
                            }
                        }
                    }
                    return;
                }
                C16689r1.m64774f(getContext());
                return;
            }
            m26889ma(strM107913D, liveStatus.getLivestatus(), mission.getNameTwo());
        }
    }

    /* renamed from: U9 */
    public final void m26874U9(Result data, boolean refresh) throws Resources.NotFoundException {
        if (data.getStatus() == 1) {
            if (C33960f.m137137m(data.getRawData())) {
                try {
                    this.f22978u = new JSONObject(data.getRawData()).optString(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND);
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
            }
            if (this.f22969l.course != null) {
                List list = (List) data.getData();
                if (list != null) {
                    this.f22970m.clear();
                    this.f22970m.addAll(list);
                }
                m26881da(refresh);
                m26836ca();
                return;
            }
            return;
        }
        C6518a.m23606k(getContext(), data.getMessage()).m23623s();
    }

    /* renamed from: V9 */
    public final void m26875V9(int isLook, StudentMission mission) {
        mission.setIsLook(isLook);
        this.f22967j.notifyDataSetChanged();
        if (getContext() instanceof StudentCourseActivity) {
            ((StudentCourseActivity) getContext()).m26470T6(m26864K9());
        } else if (getContext() instanceof StudentCurriculumCourseActivity) {
            ((StudentCurriculumCourseActivity) getContext()).m26786r7(m26864K9());
        }
    }

    /* renamed from: ea */
    public final void m26882ea() {
        m26849ta();
    }

    /* renamed from: ha */
    public final void m26885ha(String chatId, StudentMission mission) {
        C11588l0.m44571d(getContext()).m44572e("", chatId).observe(this, new C7237d(mission));
    }

    /* renamed from: ka */
    public final void m26887ka() {
        InterfaceC32301b interfaceC32301bM131646b = C32300a.m131644a().m131646b();
        Context context = getContext();
        WebLink webLink = new WebLink();
        Clazz clazz = this.f22969l;
        interfaceC32301bM131646b.mo4595a(context, webLink.setUrl(C35143b.m139385j(clazz.f23564id, clazz.cpi, this.f22968k.f23564id)));
    }

    /* renamed from: la */
    public final void m26888la(StudentMission studentMission, String info) {
        try {
            ChatCourseInfo chatCourseInfo = null;
            if (studentMission.getStatus() == 2) {
                CustomerDialog customerDialog = new CustomerDialog(getContext());
                customerDialog.m24879v(getResources().getString(C8207R.string.class_task_student_feed_back_tips));
                customerDialog.m24869N("知道了", null);
                customerDialog.show();
                return;
            }
            JSONObject jSONObjectOptJSONObject = new JSONObject(info).optJSONObject("courseChatInfo");
            if (jSONObjectOptJSONObject != null) {
                chatCourseInfo = (ChatCourseInfo) C41243d.m166798a().m107935r(jSONObjectOptJSONObject.toString(), ChatCourseInfo.class);
            }
            if (chatCourseInfo != null && !C26117w.m106867s(chatCourseInfo.getChatid())) {
                Intent intent = new Intent(getActivity(), (Class<?>) CourseChatActivity.class);
                intent.putExtra("chatCourseInfo", chatCourseInfo);
                intent.putExtra("imGroupName", chatCourseInfo.getChatid());
                intent.putExtra(C10883e.f36843a, C10883e.f36826J);
                startActivity(intent);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: na */
    public final void m26890na(StudentMission studentMission) {
        if (!C26117w.m106865q(studentMission.getId())) {
            if (studentMission.getIsLook() == 0) {
                m26878Y9(studentMission);
            }
        } else {
            studentMission.setIsLook(1);
            this.f22967j.notifyDataSetChanged();
            if (getContext() instanceof StudentCourseActivity) {
                ((StudentCourseActivity) getContext()).m26470T6(m26864K9());
            } else if (getContext() instanceof StudentCurriculumCourseActivity) {
                ((StudentCurriculumCourseActivity) getContext()).m26786r7(m26864K9());
            }
        }
        if (studentMission.getActiveType() == 17) {
            m26860G9(studentMission);
            return;
        }
        if (studentMission.getActiveType() == 44) {
            m26893qa(studentMission);
            return;
        }
        if (studentMission.getActiveType() == 5) {
            try {
                C35163c.m139570A0();
                String extraInfo = studentMission.getExtraInfo();
                if (!C26117w.m106865q(extraInfo)) {
                    JSONObject jSONObject = new JSONObject(extraInfo);
                    try {
                        m26895sa("", jSONObject.optString("groupId"), Long.valueOf(jSONObject.optString("topicId")).longValue(), jSONObject.optString("uuid"));
                    } catch (Exception e11) {
                        e = e11;
                        e.printStackTrace();
                    }
                }
            } catch (Exception e12) {
                e = e12;
            }
        } else {
            if (studentMission.getActiveType() == 27) {
                try {
                    String strOptString = new JSONObject(studentMission.getExtraInfo()).optString("chatId");
                    if (studentMission.getStatus() == 1) {
                        m26885ha(strOptString, studentMission);
                        return;
                    } else {
                        m26868O9("", studentMission.getUrl());
                        return;
                    }
                } catch (Exception e13) {
                    e13.printStackTrace();
                    return;
                }
            }
            if (studentMission.getActiveType() != 34 && studentMission.getActiveType() != 45) {
                if (studentMission.getActiveType() == 46) {
                    String extraInfo2 = studentMission.getExtraInfo();
                    if (!C26117w.m106865q(extraInfo2)) {
                        m26888la(studentMission, extraInfo2);
                        return;
                    }
                    return;
                }
                if (studentMission.getActiveType() == 48) {
                    m26883fa(studentMission, studentMission.getExtraInfo());
                    return;
                }
                if (studentMission.getActiveType() == 58) {
                    m26894ra(studentMission.getExtraInfo());
                    return;
                }
                if (studentMission.getActiveType() == 30) {
                    m26868O9("", studentMission.getUrl() + "&from=1");
                    return;
                }
                m26868O9("", studentMission.getUrl());
                return;
            }
            String extraInfo3 = studentMission.getExtraInfo();
            if (!C26117w.m106865q(extraInfo3)) {
                m26891oa(extraInfo3, studentMission.getActiveType());
            }
        }
    }

    /* renamed from: oa */
    public void m26891oa(String json, int activeType) {
        int iOptInt;
        try {
            C35163c.m139650z0();
            Intent intent = new Intent(getContext(), (Class<?>) NoticeBodyActivity.class);
            if (activeType == 34) {
                NoticeInfo noticeInfo = (NoticeInfo) C41243d.m166798a().m107935r(new JSONObject(json).toString(), NoticeInfo.class);
                Bundle bundle = new Bundle();
                bundle.putInt("isMirror", this.f22968k.isMirror);
                bundle.putInt(C33668q.f128738h, noticeInfo.getId());
                bundle.putString("noticeUUID", noticeInfo.getUuid());
                bundle.putString("idCode", noticeInfo.getIdCode());
                intent.putExtras(bundle);
                startActivity(intent);
                return;
            }
            if (activeType == 45 && (iOptInt = new JSONObject(json).optInt(C33668q.f128738h)) != 0) {
                Bundle bundle2 = new Bundle();
                bundle2.putInt("isMirror", this.f22968k.isMirror);
                bundle2.putInt(C33668q.f128738h, iOptInt);
                intent.putExtras(bundle2);
                startActivity(intent);
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_student_mission, container, false);
        if (getArguments() != null) {
            this.f22973p = (CourseAuthority) getArguments().getParcelable("authority");
            this.f22974q = getArguments().getString("joinClazzTime");
            this.f22975r = getArguments().getBoolean("showDivider", true);
        }
        StudentCourseViewModel studentCourseViewModel = (StudentCourseViewModel) new ViewModelProvider(getActivity()).get(StudentCourseViewModel.class);
        this.f22979v = studentCourseViewModel;
        this.f22969l = studentCourseViewModel.m46109k();
        Course courseM46110l = this.f22979v.m46110l();
        this.f22968k = courseM46110l;
        if (courseM46110l != null && this.f22969l != null) {
            initView(viewInflate);
            if (this.f22968k != null) {
                m26877X9(false);
            }
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return viewInflate;
        }
        C6518a.m23606k(getContext(), "参数错误").m23623s();
        getActivity().finish();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        if (m26896ua()) {
            m26879Z9();
        }
        m26866M9();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }
}
