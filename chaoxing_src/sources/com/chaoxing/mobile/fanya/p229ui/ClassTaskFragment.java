package com.chaoxing.mobile.fanya.p229ui;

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
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.utils.C3734b;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.aphone.C6929b;
import com.chaoxing.fanya.aphone.C6932e;
import com.chaoxing.fanya.aphone.C6934g;
import com.chaoxing.fanya.aphone.p212ui.PPTTaskHeader;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.ChapterDetailActivity;
import com.chaoxing.fanya.aphone.p212ui.course.ClassesSpaceLabel;
import com.chaoxing.fanya.aphone.p212ui.course.CourseExamWorkLabel;
import com.chaoxing.fanya.aphone.p212ui.course.CourseTopicLabel;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.MissionGroup;
import com.chaoxing.lib_calculator.C7649b;
import com.chaoxing.libhtmleditor.manager.C7688e;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.async2.CallData;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.LoadMoreFooter;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttChatCourse;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.p217ui.CourseChatActivity;
import com.chaoxing.mobile.clouddisk.C10350d;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.CloudObject;
import com.chaoxing.mobile.clouddisk.CloudVideoObject;
import com.chaoxing.mobile.clouddisk.bean.CloudMediaResponse;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.course.p225ui.OnKeyChatActivity;
import com.chaoxing.mobile.course.persistence.C11563d;
import com.chaoxing.mobile.editor.EditorForTaskFragment;
import com.chaoxing.mobile.fanya.C12264c;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.fanya.C12278l;
import com.chaoxing.mobile.fanya.C12279m;
import com.chaoxing.mobile.fanya.ClassPPT;
import com.chaoxing.mobile.fanya.ClassTask;
import com.chaoxing.mobile.fanya.ClassTaskData;
import com.chaoxing.mobile.fanya.ClassTaskItem;
import com.chaoxing.mobile.fanya.MissionListData;
import com.chaoxing.mobile.fanya.TaskGroup;
import com.chaoxing.mobile.fanya.model.HasPermissionTeacherAndType;
import com.chaoxing.mobile.fanya.p229ui.ClassTaskAdapter;
import com.chaoxing.mobile.fanya.p229ui.task.ClassTaskSearchActivity;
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
import com.chaoxing.mobile.notify.p239ui.NoticeBodyActivity;
import com.chaoxing.mobile.resource.C21234p;
import com.chaoxing.mobile.resource.ResWeb;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.chaoxing.mobile.resource.YunPan;
import com.chaoxing.mobile.rklive.C21727k1;
import com.chaoxing.mobile.study.util.C22674c;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.mobile.widget.StiffSearchBar;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.screencast.ClassCastScreenManager;
import com.chaoxing.videoplayer.C24946R;
import com.chaoxing.videoplayer.model.ClarityItem;
import com.chaoxing.videoplayer.model.VideoAddress;
import com.chaoxing.videoplayer.model.VideoItem;
import com.chaoxing.videoplayer.simple.ExtendPlayerActivity;
import com.fanzhou.C25727R;
import com.fanzhou.common.ImageObject;
import com.fanzhou.common.PreviewConfig;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.google.android.material.appbar.AppBarLayout;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import de.C32518b;
import e20.InterfaceC32703g;
import hk.C33668q;
import i20.InterfaceC33815h;
import ie.C33960f;
import java.util.ArrayList;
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
import p1015vd.C40729a;
import p1015vd.InterfaceC40731c;
import p1063wv.C41243d;
import p514df.C32548f;
import p899qv.C39327a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ClassTaskFragment extends BaseFragment {

    /* renamed from: C0 */
    public static Set<Integer> f43393C0 = new HashSet();

    /* renamed from: X */
    public static final int f43394X = 37137;

    /* renamed from: Y */
    public static final int f43395Y = 37138;

    /* renamed from: Z */
    public static final int f43396Z = 37139;

    /* renamed from: a0 */
    public static final int f43397a0 = 37140;

    /* renamed from: b0 */
    public static final int f43398b0 = 37141;

    /* renamed from: c0 */
    public static final int f43399c0 = 37654;

    /* renamed from: B */
    public LoadMoreFooter f43401B;

    /* renamed from: D */
    public String f43403D;

    /* renamed from: E */
    public PPTTaskHeader f43404E;

    /* renamed from: G */
    public int f43406G;

    /* renamed from: H */
    public ClassesSpaceLabel f43407H;

    /* renamed from: I */
    public CourseTopicLabel f43408I;

    /* renamed from: J */
    public CourseExamWorkLabel f43409J;

    /* renamed from: K */
    public ClassTaskViewModel f43410K;

    /* renamed from: L */
    public C12279m f43411L;

    /* renamed from: M */
    public C12278l f43412M;

    /* renamed from: W */
    public YunPan f43422W;

    /* renamed from: e */
    public Context f43423e;

    /* renamed from: f */
    public Course f43424f;

    /* renamed from: g */
    public Clazz f43425g;

    /* renamed from: h */
    public int f43426h;

    /* renamed from: i */
    public SwipeRecyclerView f43427i;

    /* renamed from: j */
    public SmartRefreshLayout f43428j;

    /* renamed from: k */
    public View f43429k;

    /* renamed from: l */
    public View f43430l;

    /* renamed from: m */
    public TextView f43431m;

    /* renamed from: n */
    public TextView f43432n;

    /* renamed from: o */
    public TextView f43433o;

    /* renamed from: p */
    public LinearLayout f43434p;

    /* renamed from: q */
    public View f43435q;

    /* renamed from: u */
    public ClassTaskAdapter f43439u;

    /* renamed from: v */
    public Attachment f43440v;

    /* renamed from: w */
    public TextView f43441w;

    /* renamed from: x */
    public TextView f43442x;

    /* renamed from: y */
    public StiffSearchBar f43443y;

    /* renamed from: z */
    public AppBarLayout f43444z;

    /* renamed from: r */
    public List<ClassTaskItem> f43436r = new ArrayList();

    /* renamed from: s */
    public List<ClassTaskItem> f43437s = new ArrayList();

    /* renamed from: t */
    public List<ClassTaskItem> f43438t = new ArrayList();

    /* renamed from: A */
    public List<ClassTask> f43400A = new ArrayList();

    /* renamed from: C */
    public ArrayList<ClassTaskItem> f43402C = new ArrayList<>();

    /* renamed from: F */
    public boolean f43405F = false;

    /* renamed from: N */
    public HasPermissionTeacherAndType.ActiveType f43413N = new HasPermissionTeacherAndType.ActiveType();

    /* renamed from: O */
    public HasPermissionTeacherAndType.Teacher f43414O = new HasPermissionTeacherAndType.Teacher();

    /* renamed from: P */
    public ClassTaskAdapter.InterfaceC12610h f43415P = new C12663h();

    /* renamed from: Q */
    public InterfaceC37622d f43416Q = new C12664i();

    /* renamed from: R */
    public InterfaceC37621c f43417R = new C12665j();

    /* renamed from: S */
    public InterfaceC37623e f43418S = new C12667l();

    /* renamed from: T */
    public InterfaceC37626h f43419T = new C12668m();

    /* renamed from: U */
    public Paint f43420U = new Paint();

    /* renamed from: V */
    public InterfaceC33815h f43421V = new C12672q();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskFragment$a */
    public class C12649a extends RecyclerView.OnScrollListener {
        public C12649a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            ClassTaskFragment.this.m49033Wa();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskFragment$a0 */
    public class C12650a0 implements Observer<C32518b<Result>> {
        public C12650a0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                ClassTaskFragment.this.f43430l.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                ClassTaskFragment.this.f43430l.setVisibility(8);
                ClassTaskFragment.this.m49018La(apiResponse.f125855c, false);
            } else if (apiResponse.m132373d()) {
                ClassTaskFragment.this.f43430l.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskFragment$b */
    public class C12651b implements C12279m.c {
        public C12651b() {
        }

        @Override // com.chaoxing.mobile.fanya.C12279m.c
        /* renamed from: a */
        public void mo47435a(HasPermissionTeacherAndType.ActiveType activeType) {
            ClassTaskFragment.this.m49100Ab(activeType);
            ClassTaskFragment classTaskFragment = ClassTaskFragment.this;
            classTaskFragment.m49114Ra(classTaskFragment.f43413N.getActiveType(), ClassTaskFragment.this.f43414O.getUserid(), true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskFragment$b0 */
    public class C12652b0 implements Observer<C32518b<Result>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f43448a;

        public C12652b0(final boolean val$refresh) {
            this.f43448a = val$refresh;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                if (this.f43448a) {
                    ClassTaskFragment.this.f43430l.setVisibility(8);
                    return;
                } else {
                    ClassTaskFragment.this.f43430l.setVisibility(0);
                    return;
                }
            }
            if (apiResponse.m132376g()) {
                ClassTaskFragment.this.f43430l.setVisibility(8);
                ClassTaskFragment.this.m49018La(apiResponse.f125855c, this.f43448a);
            } else if (apiResponse.m132373d()) {
                ClassTaskFragment.this.f43430l.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskFragment$c */
    public class C12653c implements C12278l.c {
        public C12653c() {
        }

        @Override // com.chaoxing.mobile.fanya.C12278l.c
        /* renamed from: a */
        public void mo47421a(HasPermissionTeacherAndType.Teacher teacher) {
            ClassTaskFragment.this.m49102Bb(teacher);
            ClassTaskFragment classTaskFragment = ClassTaskFragment.this;
            classTaskFragment.m49114Ra(classTaskFragment.f43413N.getActiveType(), ClassTaskFragment.this.f43414O.getUserid(), true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskFragment$c0 */
    public class ViewOnClickListenerC12654c0 implements View.OnClickListener {
        public ViewOnClickListenerC12654c0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ClassTaskFragment.this.m49117Ua(false);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskFragment$d */
    public class C12655d implements PopupWindow.OnDismissListener {
        public C12655d() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            ClassTaskFragment.this.f43432n.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.gray_ic_down, 0);
            ClassTaskFragment.this.f43432n.setTextColor(ClassTaskFragment.this.getContext().getResources().getColor(C8207R.color.normal_gray));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskFragment$d0 */
    public class ViewOnClickListenerC12656d0 implements View.OnClickListener {
        public ViewOnClickListenerC12656d0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C35163c.m139629p();
            ClassTaskFragment.this.m49119cb();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskFragment$e */
    public class C12657e implements PopupWindow.OnDismissListener {
        public C12657e() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            ClassTaskFragment.this.f43433o.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.gray_ic_down, 0);
            ClassTaskFragment.this.f43433o.setTextColor(ClassTaskFragment.this.getContext().getResources().getColor(C8207R.color.normal_gray));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskFragment$e0 */
    public class C12658e0 implements CourseTopicLabel.InterfaceC7099b {
        public C12658e0() {
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.CourseTopicLabel.InterfaceC7099b
        /* renamed from: a */
        public void mo26262a() {
            C35163c.m139623m();
            ClassTaskFragment.this.m49047eb();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskFragment$f */
    public class C12659f implements Observer<C32518b<DataModel<HasPermissionTeacherAndType>>> {
        public C12659f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<DataModel<HasPermissionTeacherAndType>> apiResponse) {
            if (apiResponse.m132375f()) {
                return;
            }
            if (apiResponse.m132376g()) {
                ClassTaskFragment.this.m49105Ea(apiResponse.f125855c);
            } else {
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskFragment$f0 */
    public class C12660f0 implements CourseExamWorkLabel.InterfaceC7021b {
        public C12660f0() {
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.CourseExamWorkLabel.InterfaceC7021b
        /* renamed from: a */
        public void mo26032a() {
            C35163c.m139641v();
            ClassTaskFragment.this.m49051gb();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskFragment$g */
    public class C12661g implements Observer<Course> {
        public C12661g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Course course) {
            if (course != null) {
                course.isMirror = ClassTaskFragment.this.f43424f.isMirror;
                course.fid = ClassTaskFragment.this.f43424f.fid;
                ClassTaskFragment.this.f43424f = course;
                ClassTaskFragment classTaskFragment = ClassTaskFragment.this;
                classTaskFragment.f43425g = classTaskFragment.m49080ra();
            }
            ClassTaskFragment.this.m49049fb();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskFragment$g0 */
    public class ViewOnClickListenerC12662g0 implements View.OnClickListener {
        public ViewOnClickListenerC12662g0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ClassTaskFragment.this.m49066mb();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskFragment$h */
    public class C12663h implements ClassTaskAdapter.InterfaceC12610h {
        public C12663h() {
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.ClassTaskAdapter.InterfaceC12610h
        /* renamed from: b */
        public void mo48818b(ClassTaskItem fold, int position) {
            ClassTaskFragment.this.m49074pa(fold, position);
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.ClassTaskAdapter.InterfaceC12610h
        /* renamed from: c */
        public void mo48819c(ClassTask task) {
            ClassTaskFragment.this.m49072ob(task);
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.ClassTaskAdapter.InterfaceC12610h
        /* renamed from: d */
        public void mo48820d(boolean fold) {
            ClassTaskFragment.this.f43405F = true;
            ClassTaskFragment.this.m49071oa(fold);
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.ClassTaskAdapter.InterfaceC12610h
        /* renamed from: a */
        public void mo48817a(ClassTask task) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskFragment$i */
    public class C12664i implements InterfaceC37622d {
        public C12664i() {
        }

        @Override // m30.InterfaceC37622d
        /* renamed from: m */
        public void mo23858m(View itemView, int position) {
            ClassTaskItem classTaskItemM48806o = ClassTaskFragment.this.f43439u.m48806o(position);
            if (classTaskItemM48806o == null || classTaskItemM48806o.getItemType() != ClassTaskItem.ITEM_TYPE_TASK_GROUP) {
                return;
            }
            ClassTaskFragment.this.m49068na();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskFragment$j */
    public class C12665j implements InterfaceC37621c {
        public C12665j() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View itemView, int position) {
            if (C33960f.m137134j(1000L)) {
                return;
            }
            ClassTaskFragment.this.m49120ib(ClassTaskFragment.this.f43439u.m48806o(position));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskFragment$k */
    public class C12666k implements Observer<C32518b<Result>> {
        public C12666k() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                ClassTaskFragment.this.f43430l.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                ClassTaskFragment.this.f43430l.setVisibility(8);
                ClassTaskFragment.this.m49020Ma(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                ClassTaskFragment.this.f43430l.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskFragment$l */
    public class C12667l implements InterfaceC37623e {
        public C12667l() {
        }

        @Override // m30.InterfaceC37623e
        /* renamed from: a7 */
        public void mo23861a7(C37625g menuBridge, int position) throws Resources.NotFoundException {
            ClassTaskItem classTaskItemM48806o;
            if (!CommonUtils.isFastClick() && (classTaskItemM48806o = ClassTaskFragment.this.f43439u.m48806o(position)) != null) {
                int iM154651c = menuBridge.m154651c();
                if (classTaskItemM48806o.getClassTask() != null && classTaskItemM48806o.getClassTask().getStatus() == 0) {
                    if (iM154651c == 0) {
                        ClassTaskFragment.this.m49031Va(classTaskItemM48806o);
                        menuBridge.m154649a();
                        return;
                    } else if (iM154651c == 1) {
                        ClassTaskFragment.this.m49124xb(classTaskItemM48806o);
                        menuBridge.m154649a();
                        return;
                    } else {
                        if (iM154651c == 2) {
                            ClassTaskFragment.this.m49103Cb(classTaskItemM48806o);
                            menuBridge.m154649a();
                            return;
                        }
                        return;
                    }
                }
                if (iM154651c == 0) {
                    ClassTaskFragment.this.m49031Va(classTaskItemM48806o);
                    menuBridge.m154649a();
                } else if (iM154651c == 1) {
                    ClassTaskFragment.this.m49124xb(classTaskItemM48806o);
                } else if (iM154651c == 2) {
                    ClassTaskFragment.this.m49103Cb(classTaskItemM48806o);
                    menuBridge.m154649a();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskFragment$m */
    public class C12668m implements InterfaceC37626h {
        public C12668m() {
        }

        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public void mo23860a(C37624f swipeLeftMenu, C37624f swipeRightMenu, int position) {
            int itemViewType = ClassTaskFragment.this.f43439u.getItemViewType(position);
            if (itemViewType == ClassTaskAdapter.ItemType.ITEM_TYPE_TASK.ordinal()) {
                ClassTaskFragment classTaskFragment = ClassTaskFragment.this;
                swipeRightMenu.m154641a(classTaskFragment.m49097ya(classTaskFragment.getString(C8207R.string.common_move), ClassTaskFragment.this.getResources().getColor(C8207R.color.common_move)));
                ClassTaskFragment classTaskFragment2 = ClassTaskFragment.this;
                swipeRightMenu.m154641a(classTaskFragment2.m49097ya(classTaskFragment2.getString(C8207R.string.common_rename), ClassTaskFragment.this.getResources().getColor(C8207R.color.common_stick)));
                ClassTaskFragment classTaskFragment3 = ClassTaskFragment.this;
                swipeRightMenu.m154641a(classTaskFragment3.m49097ya(classTaskFragment3.getString(C25727R.string.common_delete), ClassTaskFragment.this.getResources().getColor(C8207R.color.common_delete)));
                return;
            }
            if (itemViewType == ClassTaskAdapter.ItemType.ITEM_TYPE_TASK_UN_START.ordinal()) {
                ClassTaskFragment classTaskFragment4 = ClassTaskFragment.this;
                swipeRightMenu.m154641a(classTaskFragment4.m49097ya(classTaskFragment4.getString(C8207R.string.common_move), ClassTaskFragment.this.getResources().getColor(C8207R.color.common_move)));
                ClassTaskFragment classTaskFragment5 = ClassTaskFragment.this;
                swipeRightMenu.m154641a(classTaskFragment5.m49097ya(classTaskFragment5.getString(C8207R.string.common_rename), ClassTaskFragment.this.getResources().getColor(C8207R.color.common_stick)));
                ClassTaskFragment classTaskFragment6 = ClassTaskFragment.this;
                swipeRightMenu.m154641a(classTaskFragment6.m49097ya(classTaskFragment6.getString(C25727R.string.common_delete), ClassTaskFragment.this.getResources().getColor(C8207R.color.common_delete)));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskFragment$n */
    public class C12669n implements Observer<C32518b<CloudMediaResponse>> {

        /* renamed from: a */
        public final /* synthetic */ YunPan f43466a;

        public C12669n(final YunPan val$yunPan) {
            this.f43466a = val$yunPan;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudMediaResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                return;
            }
            if (apiResponse.m132376g()) {
                ClassTaskFragment.this.m49007Ga(apiResponse.f125855c, this.f43466a);
            } else {
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskFragment$o */
    public class DialogInterfaceOnClickListenerC12670o implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC12670o() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskFragment$p */
    public class DialogInterfaceOnClickListenerC12671p implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC12671p() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskFragment$q */
    public class C12672q implements InterfaceC33815h {
        public C12672q() {
        }

        @Override // i20.InterfaceC33815h
        /* renamed from: Q7 */
        public void mo26508Q7(@NonNull InterfaceC32703g refreshLayout) {
            if (ClassTaskFragment.this.f43426h != 37654) {
                ClassTaskFragment.this.f43402C.clear();
                ClassTaskFragment.this.f43405F = false;
                ClassTaskFragment.this.m49117Ua(true);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskFragment$r */
    public class DialogInterfaceOnClickListenerC12673r implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ClassTaskItem f43471a;

        public DialogInterfaceOnClickListenerC12673r(final ClassTaskItem val$task) {
            this.f43471a = val$task;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ClassTaskFragment.this.m49065ma(this.f43471a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskFragment$s */
    public class C12674s implements Observer<C32518b<Result>> {

        /* renamed from: a */
        public final /* synthetic */ ClassTaskItem f43473a;

        public C12674s(final ClassTaskItem val$task) {
            this.f43473a = val$task;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                ClassTaskFragment.this.f43430l.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                ClassTaskFragment.this.f43430l.setVisibility(8);
                ClassTaskFragment.this.m49001Da(apiResponse.f125855c, this.f43473a);
            } else if (apiResponse.m132373d()) {
                ClassTaskFragment.this.f43430l.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskFragment$t */
    public class ViewOnClickListenerC12675t implements View.OnClickListener {
        public ViewOnClickListenerC12675t() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ClassTaskFragment.this.m49058k9();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskFragment$u */
    public class DialogInterfaceOnClickListenerC12676u implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC12676u() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ClassTaskFragment.this.m49010Hb();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskFragment$v */
    public class C12677v implements Observer<C32518b<Result>> {

        /* renamed from: a */
        public final /* synthetic */ ClassTask f43477a;

        public C12677v(final ClassTask val$task) {
            this.f43477a = val$task;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                return;
            }
            if (apiResponse.m132376g()) {
                ClassTaskFragment.this.m49012Ia(apiResponse.f125855c, this.f43477a);
            } else {
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskFragment$w */
    public class C12678w implements Observer<C32518b<Result>> {
        public C12678w() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                ClassTaskFragment.this.f43429k.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                ClassTaskFragment.this.f43429k.setVisibility(8);
                ClassTaskFragment.this.m49016Ka(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                ClassTaskFragment.this.f43429k.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskFragment$x */
    public class RunnableC12679x implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC12679x() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ClassTaskFragment.this.m49117Ua(true);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskFragment$y */
    public class C12680y implements Observer<CallData<List<ClassTaskItem>>> {

        /* renamed from: a */
        public final /* synthetic */ String f43480a;

        public C12680y(final String val$searchKey) {
            this.f43480a = val$searchKey;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(CallData<List<ClassTaskItem>> callData) {
            List<ClassTaskItem> data;
            if (callData == null || !callData.isSuccess() || (data = callData.getData()) == null) {
                return;
            }
            ClassTaskFragment.this.f43427i.m131417o(false, false);
            ClassTaskFragment.this.f43401B.mo31685g(false, false);
            if (data.isEmpty()) {
                ClassTaskFragment.this.f43437s.clear();
                ClassTaskFragment.this.m49050ga();
                ClassTaskFragment.this.f43441w.setText(ClassTaskFragment.this.getResources().getString(C8207R.string.search_none));
                ClassTaskFragment.this.f43441w.setVisibility(0);
                return;
            }
            ClassTaskFragment.this.f43441w.setText("");
            ClassTaskFragment.this.f43441w.setVisibility(8);
            ClassTaskFragment.this.f43428j.mo121849V();
            ClassTaskFragment.this.f43437s.clear();
            ClassTaskFragment.this.f43437s.addAll(data);
            if (ClassTaskFragment.this.f43439u != null) {
                ClassTaskFragment.this.f43439u.m48813v(this.f43480a);
            }
            ClassTaskFragment.this.m49050ga();
            if (ClassTaskFragment.this.f43405F) {
                ClassTaskFragment.this.m49071oa(true);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskFragment$z */
    public class C12681z implements InterfaceC40731c<List<ClassTaskItem>> {

        /* renamed from: a */
        public final /* synthetic */ String f43482a;

        /* renamed from: b */
        public final /* synthetic */ Map f43483b;

        public C12681z(final String val$searchKey, final Map val$map) {
            this.f43482a = val$searchKey;
            this.f43483b = val$map;
        }

        /* renamed from: a */
        public List<ClassTaskItem> m49137a() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (Objects.equals(ClassTaskFragment.this.f43403D, this.f43482a)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            ClassTaskFragment.this.f43403D = this.f43482a;
            List<ClassTaskItem> listM51060v = ClassTaskFragment.this.f43410K.m51060v(this.f43483b, this.f43482a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM51060v;
        }

        @Override // p1015vd.InterfaceC40731c
        public /* bridge */ /* synthetic */ List<ClassTaskItem> doInBackground() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<ClassTaskItem> listM49137a = m49137a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM49137a;
        }
    }

    /* renamed from: Aa */
    private List<ClassTaskItem> m48996Aa(Map<Integer, List<ClassTaskItem>> map) {
        ArrayList arrayList = new ArrayList();
        this.f43402C = new ArrayList<>();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        arrayList2.addAll(map.get(C12264c.f42138o));
        arrayList.addAll(map.get(C12264c.f42139p));
        this.f43402C.addAll(map.get(C12264c.f42140q));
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
        if (!this.f43402C.isEmpty()) {
            this.f43402C.add(0, classTaskItem3);
        }
        arrayList3.addAll(arrayList);
        arrayList3.addAll(arrayList2);
        arrayList3.addAll(this.f43402C);
        return arrayList3;
    }

    /* renamed from: Ca */
    private void m48999Ca(Clazz clazz) {
        Intent intent = new Intent(getContext(), (Class<?>) OnKeyChatActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("course", C6932e.m25626h(this.f43424f));
        bundle.putParcelable("clazz", clazz);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ga */
    public void m49007Ga(CloudMediaResponse data, YunPan yunPan) {
        this.f43422W = yunPan;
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
                m49038Za();
                return;
            }
            Intent intent = new Intent(getContext(), (Class<?>) ExtendPlayerActivity.class);
            VideoItem videoItemM49059ka = m49059ka(data2, yunPan.getObjectId());
            Bundle bundle = new Bundle();
            bundle.putParcelable("videoItem", videoItemM49059ka);
            bundle.putBoolean("videoCompleteExist", true);
            intent.putExtras(bundle);
            startActivity(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ia */
    public void m49012Ia(Result result, ClassTask task) {
        this.f43400A.clear();
        if (result.getStatus() == 1) {
            ClassTask classTask = (ClassTask) result.getData();
            if (classTask.getStatus() == task.getStatus()) {
                Iterator<ClassTaskItem> it = this.f43436r.iterator();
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
            }
            this.f43439u.notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Wa */
    public void m49033Wa() {
        if (this.f43401B.m31680b()) {
            return;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f43427i.getLayoutManager();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        if (((this.f43427i.getAdapter().getItemCount() - this.f43427i.getHeaderCount()) - this.f43427i.getFooterCount()) - 1 <= iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition || iFindLastVisibleItemPosition <= 1) {
            this.f43401B.m31681c();
        } else {
            this.f43401B.m31683e();
        }
    }

    /* renamed from: ab */
    private void m49040ab(ClassTask task, JSONObject jsonObject) {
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
            intent.putExtra("isMirror", this.f43424f.isMirror);
            intent.putExtra("singleBrowse", true);
            if (!Activity.class.isInstance(this.f43423e)) {
                intent.addFlags(268435456);
            }
            this.f43423e.startActivity(intent);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: bb */
    private void m49042bb(ClassTask classTask) {
        Intent intent = new Intent(getActivity(), (Class<?>) ClassTopicDiscussionActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("course", this.f43424f);
        bundle.putParcelable("curClazz", this.f43425g);
        bundle.putParcelable("editClassTask", classTask);
        intent.putExtras(bundle);
        getActivity().startActivity(intent);
    }

    /* renamed from: db */
    private void m49045db(Resource resource) {
        if (resource != null) {
            Object contents = resource.getContents();
            if (contents instanceof YunPan) {
                YunPan yunPan = (YunPan) contents;
                if (C10355f0.m39515x0(yunPan) || C10355f0.m39456O(yunPan)) {
                    m49095xa(yunPan);
                    return;
                }
                if (C10355f0.m39467Z(yunPan)) {
                    m49088ua(yunPan);
                    return;
                }
                if (C10355f0.m39485i0(yunPan)) {
                    m49069nb(yunPan);
                    return;
                }
                if (C10355f0.m39460S(yunPan)) {
                    m49069nb(yunPan);
                } else if (C10355f0.m39435A0(yunPan)) {
                    m49069nb(yunPan);
                } else {
                    new C21234p().m83857i(getContext(), this, resource);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: eb */
    public void m49047eb() {
        ArrayList<Clazz> arrayList = this.f43424f.clazzList;
        if (arrayList == null || arrayList.isEmpty()) {
            C6932e.m25629k(getContext(), this.f43424f.f23564id, this, new C12661g());
        } else {
            m49049fb();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ga */
    public void m49050ga() {
        this.f43436r.clear();
        this.f43436r.addAll(0, this.f43438t);
        this.f43436r.addAll(this.f43437s);
        this.f43439u.notifyDataSetChanged();
    }

    /* renamed from: ha */
    private void m49052ha() {
        LoadMoreFooter loadMoreFooter = new LoadMoreFooter(getContext());
        this.f43401B = loadMoreFooter;
        this.f43427i.m131409b(loadMoreFooter);
        this.f43427i.setLoadMoreView(this.f43401B);
        this.f43427i.setAutoLoadMore(true);
        this.f43401B.mo31679a(null);
        this.f43427i.setLoadMoreListener(null);
        this.f43401B.m31681c();
    }

    private void initView(View view) {
        this.f43433o = (TextView) view.findViewById(C8207R.id.tv_select_create_teacher);
        this.f43434p = (LinearLayout) view.findViewById(C8207R.id.ll_selectbox);
        this.f43432n = (TextView) view.findViewById(C8207R.id.tv_select_task_type);
        m49111Oa();
        this.f43433o.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.fanya.ui.g0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f45193a.m49118Ya(view2);
            }
        });
        this.f43432n.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.fanya.ui.g0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f45193a.m49118Ya(view2);
            }
        });
        StiffSearchBar stiffSearchBar = (StiffSearchBar) view.findViewById(C8207R.id.search_bar);
        this.f43443y = stiffSearchBar;
        stiffSearchBar.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.fanya.ui.g0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f45193a.m49118Ya(view2);
            }
        });
        this.f43444z = (AppBarLayout) view.findViewById(C8207R.id.appbar);
        View viewFindViewById = view.findViewById(C8207R.id.view_loading);
        this.f43429k = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f43431m = (TextView) this.f43429k.findViewById(C8207R.id.tvLoading);
        View viewFindViewById2 = view.findViewById(C8207R.id.loading_view);
        this.f43430l = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        View viewFindViewById3 = view.findViewById(C8207R.id.view_reload);
        this.f43435q = viewFindViewById3;
        viewFindViewById3.setOnClickListener(new ViewOnClickListenerC12654c0());
        this.f43441w = (TextView) view.findViewById(C8207R.id.show_empty);
        this.f43442x = (TextView) view.findViewById(C8207R.id.show_empty1);
        this.f43428j = (SmartRefreshLayout) view.findViewById(C8207R.id.refresh_layout);
        this.f43404E = new PPTTaskHeader(getContext());
        this.f43427i = (SwipeRecyclerView) view.findViewById(C8207R.id.rv_task);
        m49052ha();
        ClassesSpaceLabel classesSpaceLabel = new ClassesSpaceLabel(getContext());
        this.f43407H = classesSpaceLabel;
        classesSpaceLabel.setOnClickListener(new ViewOnClickListenerC12656d0());
        CourseTopicLabel courseTopicLabel = new CourseTopicLabel(getContext());
        this.f43408I = courseTopicLabel;
        courseTopicLabel.setLogo(C8207R.drawable.ic_course_topic);
        this.f43408I.setOnClickListener(new C12658e0());
        m49110Kb();
        CourseExamWorkLabel courseExamWorkLabel = new CourseExamWorkLabel(getContext());
        this.f43409J = courseExamWorkLabel;
        courseExamWorkLabel.setLogo(C8207R.drawable.ic_course_work_exam);
        this.f43409J.setOnClickListener(new C12660f0());
        m49108Ib();
        this.f43427i.m131410c(this.f43407H);
        this.f43427i.m131410c(this.f43408I);
        this.f43427i.m131410c(this.f43409J);
        this.f43404E.setOnClickListener(new ViewOnClickListenerC12662g0());
        this.f43427i.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f43427i.addOnScrollListener(new C12649a());
        ClassTaskAdapter classTaskAdapter = new ClassTaskAdapter(this.f43423e, this.f43436r, this.f43426h);
        this.f43439u = classTaskAdapter;
        classTaskAdapter.m48810s(this.f43415P);
        this.f43427i.setOnItemClickListener(this.f43417R);
        this.f43427i.setOnItemMenuClickListener(this.f43418S);
        this.f43427i.setOnItemLongClickListener(this.f43416Q);
        this.f43427i.setSwipeMenuCreator(this.f43419T);
        this.f43427i.setAdapter(this.f43439u);
        m49109Jb();
    }

    /* renamed from: ja */
    private List<MissionListData> m49056ja(List<Attachment> list, List<MissionGroup> taskList) {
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

    /* renamed from: jb */
    private void m49057jb(ClassTask task, JSONObject extraInfoObject) {
        int iOptInt = extraInfoObject.optInt("status");
        String strOptString = extraInfoObject.optString("description");
        if (iOptInt != 0 && iOptInt != 1 && iOptInt != 3) {
            if (task.getIfReview() == 1) {
                CustomerDialog customerDialog = new CustomerDialog(this.f43423e);
                customerDialog.m24879v("此直播不支持回看").m24869N(getString(C8207R.string.comment_done), new DialogInterfaceOnClickListenerC12671p());
                customerDialog.show();
                return;
            } else {
                if (C16689r1.m64771c()) {
                    C16689r1.m64774f(this.f43423e);
                    return;
                }
                try {
                    LiveParams liveParams = (LiveParams) C41243d.m166798a().m107935r(new JSONObject(strOptString).toString(), LiveParams.class);
                    if (liveParams == null) {
                        return;
                    }
                    if (liveParams.getIsYunShi() == 1) {
                        C21727k1.m86033i(this.f43423e, liveParams, task.getTypeTitle());
                        return;
                    } else {
                        C16651j3.m64717k(this.f43423e, strOptString, task.getTypeTitle());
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
                    C21727k1.m86033i(this.f43423e, liveParams2, task.getTypeTitle());
                    return;
                } else {
                    C16651j3.m64722p(this.f43423e, strOptString, task.getTypeTitle());
                    return;
                }
            } catch (Exception e12) {
                e12.printStackTrace();
                return;
            }
        }
        if (C16689r1.m64770b() != 1) {
            C16689r1.m64774f(this.f43423e);
            return;
        }
        LiveParams liveParamsM49123wa = m49123wa(strOptString, iOptInt);
        if (liveParamsM49123wa == null) {
            return;
        }
        if (liveParamsM49123wa.equals(C16622e.m64612a().m64616c().getLiveParams())) {
            CustomerDialog customerDialog2 = new CustomerDialog(getContext());
            customerDialog2.m24879v("此直播正在观看").m24869N(C7649b.f24733I, new DialogInterfaceOnClickListenerC12670o());
            customerDialog2.show();
        } else {
            try {
                C16622e.m64612a().m64616c().m63987C(liveParamsM49123wa, task.getTypeTitle());
            } catch (LiveException e13) {
                C6335d.m22919d().mo22908e(C16669n1.f59435a, (String) null, e13);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k9 */
    public void m49058k9() {
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.m24858C("确认从其他班级同步活动?");
        customerDialog.m24869N(getResources().getString(C8207R.string.f26861ok), new DialogInterfaceOnClickListenerC12676u());
        customerDialog.m24864I(getResources().getString(C8207R.string.cancel), null);
        customerDialog.show();
    }

    /* renamed from: ka */
    private VideoItem m49059ka(CloudVideoObject videoObject, String objectId) {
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

    /* renamed from: kb */
    private void m49060kb(ClassTask task, int from) {
        Bundle bundle = new Bundle();
        bundle.putInt("mode", 1);
        bundle.putInt("from", from);
        bundle.putString("aid", task.getAid() + "");
        C8107h.m31046a(getContext(), EditorForTaskFragment.class, bundle);
    }

    /* renamed from: lb */
    private void m49063lb(JSONObject jsonObject) {
        Intent intent = new Intent(getContext(), (Class<?>) NoticeBodyActivity.class);
        int iOptInt = jsonObject.optInt(C33668q.f128738h);
        if (iOptInt == 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("isMirror", this.f43424f.isMirror);
        bundle.putInt(C33668q.f128738h, iOptInt);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: mb */
    public void m49066mb() {
        Intent intent = new Intent(getContext(), (Class<?>) ClassPPTActivity.class);
        C12265d.m47318b().m47322e("course", this.f43424f);
        C12265d.m47318b().m47322e("clazz", this.f43425g);
        startActivity(intent);
    }

    /* renamed from: nb */
    private void m49069nb(YunPan yunPan) {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m86738J7(yunPan.getObjectId()));
        webViewerParams.setUseClientTool(2);
        webViewerParams.setTitle(yunPan.getName());
        Intent intent = new Intent(this.f43423e, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: oa */
    public void m49071oa(boolean fold) {
        if (fold) {
            int size = this.f43436r.size() - this.f43402C.size();
            Iterator<ClassTaskItem> it = this.f43436r.iterator();
            int iIndexOf = 0;
            while (it.hasNext()) {
                ClassTaskItem next = it.next();
                if (next.getItemType() == ClassTaskItem.ITEM_TYPE_GROUP) {
                    if (next.getTaskGroup().getId() == 30579) {
                        iIndexOf = this.f43436r.indexOf(next);
                        it.remove();
                    }
                } else if (iIndexOf >= size) {
                    it.remove();
                }
            }
        } else {
            this.f43436r.addAll(this.f43402C);
        }
        m49089ub();
        this.f43439u.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ob */
    public void m49072ob(ClassTask task) {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(task.getQrCodeTransfer());
        webViewerParams.setUseClientTool(2);
        Intent intent = new Intent(this.f43423e, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: qa */
    private int m49077qa() {
        if (!this.f43424f.clazzList.isEmpty()) {
            for (int i11 = 0; i11 < this.f43424f.clazzList.size(); i11++) {
                if (C26117w.m106852d(this.f43424f.clazzList.get(i11).f23564id, this.f43425g.f23564id)) {
                    return i11;
                }
            }
        }
        return 0;
    }

    /* renamed from: qb */
    private void m49078qb(JSONObject extraInfo) throws JSONException {
        String strOptString = extraInfo.optString("resourceData");
        String strOptString2 = extraInfo.optString("onClassJson");
        if (C26117w.m106867s(strOptString)) {
            return;
        }
        Resource resource = (Resource) C41243d.m166798a().m107935r(strOptString, Resource.class);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("onClassJson", strOptString2);
        resource.setExtInfo(jSONObject.toString());
        if (C26117w.m106852d(resource.getCataid(), "100000019")) {
            m49045db(resource);
        } else if (C26117w.m106852d(resource.getCataid(), "100000015")) {
            m49075pb(resource);
        } else {
            new C21234p().m83857i(getContext(), this, resource);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ra */
    public Clazz m49080ra() {
        if (!this.f43424f.clazzList.isEmpty()) {
            for (int i11 = 0; i11 < this.f43424f.clazzList.size(); i11++) {
                Clazz clazz = this.f43424f.clazzList.get(i11);
                if (C26117w.m106852d(clazz.f23564id, this.f43425g.f23564id)) {
                    clazz.course.isMirror = this.f43424f.isMirror;
                    return clazz;
                }
            }
        }
        Clazz clazz2 = this.f43425g;
        clazz2.course.isMirror = this.f43424f.isMirror;
        return clazz2;
    }

    /* renamed from: rb */
    private void m49081rb(ClassTask task, JSONObject jsonObject) {
        String strOptString = jsonObject.optString("aid");
        Intent intent = new Intent(this.f43423e, (Class<?>) ShowNoteActivity.class);
        intent.putExtra("courseId", this.f43424f.f23564id);
        Clazz clazz = this.f43425g;
        if (clazz != null) {
            intent.putExtra("classId", clazz.f23564id);
        }
        intent.putExtra("editorName", this.f43424f.name);
        intent.putExtra("teachPlanId", strOptString + "");
        intent.putExtra("role", this.f43424f.role);
        intent.putExtra(C10883e.f36843a, C10883e.f36860i0);
        if (C39327a.f143039q) {
            intent.putExtra("list_tools", new int[]{C7688e.f24982k, C7688e.f24978g, C7688e.f24984m, C7688e.f24983l, C7688e.f24977f, C7688e.f24997z, C7688e.f24971b, C7688e.f24979h, C7688e.f24987p, C7688e.f24951I, C7688e.f24961S, C7688e.f24981j, C7688e.f24948F, C7688e.f24964V, C7688e.f24946D, C7688e.f24970a0, C7688e.f24990s, C7688e.f24950H, C7688e.f24975d, C7688e.f24954L});
        } else {
            intent.putExtra("list_tools", new int[]{C7688e.f24982k, C7688e.f24978g, C7688e.f24984m, C7688e.f24983l, C7688e.f24977f, C7688e.f24997z, C7688e.f24971b, C7688e.f24979h, C7688e.f24987p, C7688e.f24951I, C7688e.f24961S, C7688e.f24981j, C7688e.f24952J, C7688e.f24948F, C7688e.f24964V, C7688e.f24946D, C7688e.f24970a0, C7688e.f24990s, C7688e.f24950H, C7688e.f24975d, C7688e.f24954L});
        }
        startActivityForResult(intent, 37141);
    }

    /* renamed from: sa */
    private int m49083sa(TaskGroup group, int position) {
        int size = this.f43436r.subList(0, position).size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            ClassTaskItem classTaskItem = this.f43436r.get(size);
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

    /* renamed from: tb */
    private void m49086tb() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(C10355f0.m39449H0(this.f43422W));
        C10350d.m39415l(requireContext()).m39422i(requireActivity(), arrayList, 0);
    }

    /* renamed from: ua */
    private void m49088ua(YunPan yunPan) {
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

    /* renamed from: ub */
    private void m49089ub() {
        if (this.f43405F) {
            this.f43441w.setVisibility(8);
            this.f43442x.setVisibility(8);
            return;
        }
        if (!this.f43436r.isEmpty() || !this.f43402C.isEmpty()) {
            this.f43441w.setVisibility(8);
            this.f43442x.setVisibility(8);
            return;
        }
        if (this.f43406G > 0) {
            String string = getString(C8207R.string.course_no_task_tag1);
            String string2 = getString(C8207R.string.course_no_task_tag1_1);
            int iIndexOf = string.indexOf(string2);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), iIndexOf, string2.length() + iIndexOf, 33);
            this.f43441w.setText(spannableStringBuilder);
            this.f43441w.setVisibility(0);
            String string3 = getString(C8207R.string.course_no_task_tag2);
            String string4 = getString(C8207R.string.course_no_task_tag2_1);
            int iIndexOf2 = string3.indexOf(string4);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(string3);
            spannableStringBuilder2.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), iIndexOf2, string4.length() + iIndexOf2, 33);
            this.f43442x.setText(spannableStringBuilder2);
            if (this.f43426h != 37654) {
                this.f43442x.setVisibility(8);
            } else {
                this.f43442x.setVisibility(0);
            }
        } else {
            this.f43441w.setVisibility(8);
            this.f43442x.setText(getString(C8207R.string.course_no_task_tag3));
            this.f43442x.setVisibility(8);
        }
        this.f43441w.setOnClickListener(new ViewOnClickListenerC12675t());
    }

    /* renamed from: va */
    public static ClassTaskFragment m49091va(Bundle bundle) {
        ClassTaskFragment classTaskFragment = new ClassTaskFragment();
        classTaskFragment.setArguments(bundle);
        return classTaskFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ya */
    public C37627i m49097ya(String menu, int backgroundColor) {
        this.f43420U.setTextSize(C6514d.m23595d(getContext(), 16.0f));
        return new C37627i(getContext()).m154664m(backgroundColor).m154670s(menu).m154672u(-1).m154674w(16).m154677z((int) (((int) this.f43420U.measureText(menu)) + C6514d.m23592a(getContext(), 24.0f))).m154666o(-1);
    }

    /* renamed from: za */
    private String m49099za(YunPan cloudDiskFile) {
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

    /* renamed from: Ab */
    public void m49100Ab(HasPermissionTeacherAndType.ActiveType selActiveType) {
        if (selActiveType == null) {
            return;
        }
        this.f43413N = selActiveType;
        this.f43432n.setText(selActiveType.getTexts());
        this.f43432n.setTextColor(getContext().getResources().getColor(C8207R.color.normal_gray));
    }

    /* renamed from: Ba */
    public String m49101Ba(String spKey) {
        return spKey + "_" + AccountManager.m97946E().m97969F().getPuid();
    }

    /* renamed from: Bb */
    public void m49102Bb(HasPermissionTeacherAndType.Teacher teacher) {
        if (teacher == null) {
            return;
        }
        this.f43414O = teacher;
        this.f43433o.setText(teacher.getUsername());
        this.f43433o.setTextColor(getContext().getResources().getColor(C8207R.color.normal_gray));
    }

    /* renamed from: Db */
    public final void m49104Db() {
        int i11;
        if (this.f43412M.isShowing()) {
            i11 = C8207R.drawable.gray_ic_down;
            this.f43412M.dismiss();
            this.f43433o.setTextColor(getContext().getResources().getColor(C8207R.color.normal_gray));
        } else {
            HasPermissionTeacherAndType.Teacher teacher = this.f43414O;
            if (teacher != null) {
                this.f43412M.m47419l(teacher.getUserid());
            }
            this.f43433o.setTextColor(getContext().getResources().getColor(C8207R.color.blue_0099ff));
            i11 = C8207R.drawable.blue_ic_up;
            this.f43412M.showAsDropDown(this.f43434p);
        }
        this.f43433o.setCompoundDrawablesWithIntrinsicBounds(0, 0, i11, 0);
    }

    /* renamed from: Ea */
    public final void m49105Ea(DataModel<HasPermissionTeacherAndType> data) {
        if (data == null || data.getData() == null) {
            return;
        }
        this.f43411L.m47431j(data.getData().getActiveType());
        if (data.getData().getActiveType() != null) {
            List<HasPermissionTeacherAndType.ActiveType> activeType = data.getData().getActiveType();
            if (activeType.size() > 0) {
                m49100Ab(activeType.get(0));
            }
        }
        ArrayList arrayList = new ArrayList();
        HasPermissionTeacherAndType.Teacher teacher = new HasPermissionTeacherAndType.Teacher();
        teacher.setUsername("全部创建教师");
        arrayList.add(teacher);
        if (data.getData().getTeacherList() != null) {
            arrayList.addAll(data.getData().getTeacherList());
            m49102Bb((HasPermissionTeacherAndType.Teacher) arrayList.get(0));
        }
        this.f43412M.m47417j(arrayList);
    }

    /* renamed from: Eb */
    public final void m49106Eb() {
        int i11;
        if (this.f43411L.isShowing()) {
            i11 = C8207R.drawable.gray_ic_down;
            this.f43411L.dismiss();
            this.f43432n.setTextColor(getContext().getResources().getColor(C8207R.color.normal_gray));
        } else {
            HasPermissionTeacherAndType.ActiveType activeType = this.f43413N;
            if (activeType != null) {
                this.f43411L.m47433l(activeType.getActiveType());
            }
            this.f43432n.setTextColor(getContext().getResources().getColor(C8207R.color.blue_0099ff));
            i11 = C8207R.drawable.blue_ic_up;
            this.f43411L.showAsDropDown(this.f43434p);
        }
        this.f43432n.setCompoundDrawablesWithIntrinsicBounds(0, 0, i11, 0);
    }

    /* renamed from: Ib */
    public void m49108Ib() {
        if (this.f43410K.m51048j() != null) {
            this.f43409J.setCourseAuthority(this.f43410K.m51048j());
        } else {
            this.f43409J.setTvLabel(getResources().getString(C8207R.string.course_exam_test));
        }
    }

    /* renamed from: Jb */
    public final void m49109Jb() {
        if (this.f43426h != 37654) {
            this.f43428j.mo121848U(this.f43421V);
            return;
        }
        this.f43442x.setVisibility(8);
        this.f43444z.setVisibility(8);
        this.f43408I.m26253b();
        this.f43409J.m26028b();
        this.f43407H.m26013a();
        this.f43404E.m25699a();
    }

    /* renamed from: Kb */
    public void m49110Kb() {
        if (this.f43410K.m51048j() == null || this.f43410K.m51048j().getDiscuss() != 1) {
            this.f43408I.m26253b();
        } else {
            this.f43408I.m26255d();
        }
    }

    /* renamed from: Oa */
    public final void m49111Oa() {
        this.f43411L = new C12279m(getContext());
        this.f43412M = new C12278l(getContext());
        this.f43411L.m47432k(new C12651b());
        this.f43412M.m47418k(new C12653c());
        this.f43411L.setOnDismissListener(new C12655d());
        this.f43412M.setOnDismissListener(new C12657e());
    }

    /* renamed from: Pa */
    public final void m49112Pa() {
        Intent intent = new Intent(requireContext(), (Class<?>) ClassTaskSearchActivity.class);
        C12265d.m47318b().m47322e("course", this.f43424f);
        C12265d.m47318b().m47322e("clazz", this.f43425g);
        startActivityForResult(intent, 37139);
    }

    /* renamed from: Qa */
    public void m49113Qa() {
        if (C26117w.m106865q(this.f43425g.bbsid)) {
            return;
        }
        C11563d c11563dM44343l = C11563d.m44343l();
        Clazz clazz = this.f43425g;
        c11563dM44343l.m44352j("", clazz.bbsid, clazz.f23564id).observe(this, new C12666k());
    }

    /* renamed from: Ta */
    public void m49116Ta() {
        if (this.f43436r.isEmpty()) {
            this.f43405F = false;
            C11563d.m44343l().m44358q(this.f43424f.f23564id, this.f43425g.f23564id, "", "0,1").observe(this, new C12650a0());
        }
    }

    /* renamed from: Ua */
    public void m49117Ua(boolean refresh) {
        if (this.f43426h != 37654) {
            m49114Ra(this.f43413N.getActiveType(), this.f43414O.getUserid(), refresh);
        }
    }

    /* renamed from: ib */
    public void m49120ib(ClassTaskItem taskItem) {
        JSONObject jSONObject;
        if (taskItem == null) {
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
                        Intent intent = new Intent(this.f43423e, (Class<?>) WebAppViewerActivity.class);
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
                this.f43400A.add(classTask);
            }
            m49035Xa(classTask);
            if (classTask.getActiveType() == 17 && status != 0) {
                if (jSONObject != null) {
                    m49057jb(classTask, jSONObject);
                    return;
                }
                return;
            }
            if (classTask.getActiveType() == 5) {
                if (status == 0) {
                    m49042bb(classTask);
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
                        TopicBodyFragment.m59307Ad(this.f43423e, strOptString2, "", "", Integer.valueOf(strOptString).intValue(), aid, strOptString3);
                        return;
                    }
                }
                return;
            }
            if (classTask.getActiveType() == 27 && status == 1) {
                C6934g c6934gM25647g = C6934g.m25647g();
                Clazz clazz = this.f43425g;
                clazz.course = this.f43424f;
                c6934gM25647g.m25668k(this.f43423e, clazz, true);
                return;
            }
            if (classTask.getActiveType() == 44) {
                m49078qb(jSONObject);
                return;
            }
            if (classTask.getActiveType() == 45) {
                m49063lb(jSONObject);
                return;
            }
            if (classTask.getActiveType() == 46) {
                m49053hb(classTask, jSONObject);
                return;
            }
            if (classTask.getActiveType() == 48) {
                m49040ab(classTask, jSONObject);
                return;
            }
            if (classTask.getActiveType() == 58) {
                m49081rb(classTask, jSONObject);
                return;
            }
            if (jSONObject != null) {
                WebViewerParams webViewerParams2 = new WebViewerParams();
                webViewerParams2.setUrl(jSONObject.optString("url"));
                webViewerParams2.setUseClientTool(2);
                Intent intent2 = new Intent(this.f43423e, (Class<?>) WebAppViewerActivity.class);
                intent2.putExtra("webViewerParams", webViewerParams2);
                startActivity(intent2);
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: ta */
    public final void m49121ta() {
        this.f43410K.m51057s(AccountManager.m97946E().m97969F().getFid(), this.f43424f.f23564id).observe(getViewLifecycleOwner(), new C12659f());
    }

    /* renamed from: vb */
    public final void m49122vb() {
        Map<Integer, List<ClassTaskItem>> mapM47304k = C12264c.m47294i(getContext()).m47304k();
        if (mapM47304k == null) {
            return;
        }
        List<ClassTaskItem> list = mapM47304k.get(C12264c.f42137n);
        for (ClassTaskItem classTaskItem : this.f43436r) {
            if (classTaskItem.getItemType() == ClassTaskItem.ITEM_TYPE_TASK_GROUP) {
                for (ClassTaskItem classTaskItem2 : list) {
                    if (classTaskItem2.getTaskGroup().getId() == classTaskItem.getTaskGroup().getId()) {
                        classTaskItem.getTaskGroup().setName(classTaskItem2.getTaskGroup().getName());
                    }
                }
            }
        }
        this.f43439u.notifyDataSetChanged();
    }

    /* renamed from: wa */
    public LiveParams m49123wa(String description, int type) {
        if (description == null || type != 4) {
            return null;
        }
        return (LiveParams) C41243d.m166798a().m107935r(C41243d.m166798a().m107913D(description), LiveParams.class);
    }

    /* renamed from: xb */
    public final void m49124xb(ClassTaskItem task) {
        Intent intent = new Intent(getContext(), (Class<?>) RenameTaskActivity.class);
        intent.putExtra(C6929b.f21816b, task.getClassTask());
        startActivity(intent);
    }

    /* renamed from: yb */
    public void m49125yb(Clazz clazz) {
        this.f43425g = clazz;
    }

    /* renamed from: zb */
    public void m49126zb(Course course) {
        this.f43424f = course;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Da */
    public void m49001Da(Result data, ClassTaskItem task) {
        if (data.getStatus() == 1) {
            this.f43405F = false;
            if (this.f43426h == 37654) {
                this.f43437s.remove(task);
                this.f43436r.remove(task);
                this.f43439u.notifyDataSetChanged();
            } else {
                m49117Ua(true);
            }
        }
        C12264c.m47294i(getContext()).m47314u(true);
    }

    /* renamed from: Fa */
    private void m49004Fa(Result data) {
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

    /* renamed from: Fb */
    private void m49005Fb() {
        C12264c c12264cM47294i = C12264c.m47294i(getContext());
        c12264cM47294i.m47310q(this.f43436r);
        c12264cM47294i.m47316w(1);
        c12264cM47294i.m47313t(C12264c.f42136m);
        c12264cM47294i.m47312s(this.f43424f);
        c12264cM47294i.m47311r(this.f43425g);
        Intent intent = new Intent(getContext(), (Class<?>) EditTaskActivity.class);
        intent.putExtra("editMode", C12264c.f42136m);
        startActivityForResult(intent, 37139);
    }

    /* renamed from: Ha */
    private void m49009Ha(Result data) {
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
                    this.f43438t.clear();
                    this.f43438t.addAll(arrayList);
                    m49050ga();
                }
            }
            m49089ub();
            return;
        }
        C6518a.m23606k(getContext(), data.getMessage()).m23623s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Hb */
    public void m49010Hb() {
        C11563d.m44343l().m44357p(this.f43424f.f23564id, AccountManager.m97946E().m97969F().getPuid(), this.f43425g.f23564id).observe(this, new C12678w());
    }

    /* renamed from: Ja */
    private void m49014Ja(Result result) {
        if (result.getStatus() == 1) {
            this.f43406G = ((Integer) result.getData()).intValue();
            m49089ub();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ka */
    public void m49016Ka(Result data) {
        if (!C26117w.m106867s(data.getRawData())) {
            this.f43405F = false;
            m49117Ua(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: La */
    public void m49018La(Result data, boolean refresh) {
        if (data.getStatus() == 1) {
            try {
                if (!C26117w.m106867s(data.getRawData())) {
                    new JSONObject(data.getRawData());
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
            this.f43427i.m131417o(false, false);
            this.f43401B.mo31685g(false, false);
            Map<Integer, List<ClassTaskItem>> map = (Map) data.getData();
            m49022Na(map);
            List<ClassTaskItem> listM48996Aa = m48996Aa(map);
            if (listM48996Aa != null) {
                this.f43428j.mo121849V();
                this.f43437s.clear();
                this.f43437s.addAll(listM48996Aa);
                m49050ga();
                if (this.f43405F) {
                    m49071oa(true);
                }
            }
            m49089ub();
            return;
        }
        C6518a.m23606k(getContext(), data.getMessage()).m23623s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ma */
    public void m49020Ma(Result data) {
        CourseTopicLabel.GroupRecentData groupRecentData;
        if (data.getStatus() == 1 && (groupRecentData = (CourseTopicLabel.GroupRecentData) data.getData()) != null) {
            this.f43408I.m26256e(groupRecentData);
        }
    }

    /* renamed from: Na */
    private void m49022Na(Map<Integer, List<ClassTaskItem>> map) {
        C12264c.m47294i(getContext()).m47315v(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Va */
    public void m49031Va(ClassTaskItem task) {
        C12264c c12264cM47294i = C12264c.m47294i(getContext());
        c12264cM47294i.m47310q(this.f43436r);
        ArrayList arrayList = new ArrayList();
        arrayList.add(task);
        c12264cM47294i.m47317x(arrayList);
        c12264cM47294i.m47316w(1);
        c12264cM47294i.m47313t(39169);
        c12264cM47294i.m47312s(this.f43424f);
        c12264cM47294i.m47311r(this.f43425g);
        Intent intent = new Intent(getContext(), (Class<?>) EditTaskActivity.class);
        intent.putExtra("editMode", 39169);
        startActivityForResult(intent, 37137);
    }

    /* renamed from: Xa */
    private void m49035Xa(ClassTask task) {
        if (task.getActiveType() == 5) {
            return;
        }
        ClassCastScreenManager.m101093h().m101104I(task.getExtraInfo());
    }

    /* renamed from: Za */
    private void m49038Za() {
        m49086tb();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: fb */
    public void m49049fb() {
        ChatCourseInfo chatCourseInfoM33903s0;
        Context context = getContext();
        Course course = this.f43424f;
        Intent intentM54290e = C14125v.m54290e(context, null, course.bbsid, null, course, 1, m49077qa(), this.f43424f.clazzList);
        if (this.f43425g != null && this.f43424f != null && (chatCourseInfoM33903s0 = C8768q1.m33733O0(getContext()).m33903s0(this.f43425g, false)) != null) {
            intentM54290e.putExtra(C10883e.f36845b, C10883e.f36854f0);
            intentM54290e.putExtra("clazzData", chatCourseInfoM33903s0);
        }
        startActivity(intentM54290e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: gb */
    public void m49051gb() {
        C22674c.m90871b(getActivity(), "", C21883s.m87264t8(this.f43425g.f23564id, this.f43424f.f23564id));
    }

    /* renamed from: hb */
    private void m49053hb(ClassTask task, JSONObject jo2) {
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
                Intent intent = new Intent(this.f43423e, (Class<?>) WebAppViewerActivity.class);
                intent.putExtra("webViewerParams", webViewerParams);
                startActivity(intent);
                return;
            }
            JSONObject jSONObjectOptJSONObject = jo2.optJSONObject("courseChatInfo");
            if (jSONObjectOptJSONObject != null) {
                chatCourseInfo = (ChatCourseInfo) C41243d.m166798a().m107935r(jSONObjectOptJSONObject.toString(), ChatCourseInfo.class);
                chatCourseInfo.setIsMirror(this.f43424f.isMirror);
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

    /* renamed from: ia */
    private void m49054ia() {
        if (getActivity() instanceof ClassTaskActivity) {
            ((ClassTaskActivity) getActivity()).m48778Y8();
        }
    }

    /* renamed from: la */
    private void m49062la() {
        Clazz clazzM49080ra = m49080ra();
        if (clazzM49080ra != null) {
            if (C26117w.m106867s(clazzM49080ra.chatid)) {
                m48999Ca(clazzM49080ra);
                return;
            }
            Intent intent = new Intent(getContext(), (Class<?>) CourseChatActivity.class);
            ChatCourseInfo chatCourseInfoM33903s0 = C8768q1.m33733O0(getContext()).m33903s0(clazzM49080ra, true);
            intent.putExtra("chatCourseInfo", chatCourseInfoM33903s0);
            intent.putExtra("imGroupName", chatCourseInfoM33903s0.getChatid());
            intent.putExtra(C10883e.f36843a, C10883e.f36873p);
            CourseChatActivity.m36568Zb(getContext(), intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ma */
    public void m49065ma(ClassTaskItem task) {
        C11563d.m44343l().m44354m(task.getClassTask().getAid(), 1).observe(this, new C12674s(task));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: na */
    public void m49068na() {
        C12264c c12264cM47294i = C12264c.m47294i(getContext());
        c12264cM47294i.m47310q(this.f43436r);
        c12264cM47294i.m47316w(1);
        c12264cM47294i.m47313t(C12264c.f42135l);
        c12264cM47294i.m47312s(this.f43424f);
        c12264cM47294i.m47311r(this.f43425g);
        Intent intent = new Intent(getContext(), (Class<?>) EditTaskActivity.class);
        intent.putExtra("editMode", C12264c.f42135l);
        startActivityForResult(intent, 37138);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: pa */
    public void m49074pa(ClassTaskItem fold, int position) {
        TaskGroup taskGroup = fold.getTaskGroup();
        if (fold.isFold()) {
            fold.setFold(!fold.isFold());
            if (m49083sa(taskGroup, position) == 0) {
                this.f43436r.addAll(position + 1, taskGroup.getUnStartList());
                this.f43439u.notifyDataSetChanged();
                return;
            } else if (m49083sa(taskGroup, position) == 1) {
                this.f43436r.addAll(position + 1, taskGroup.getStartList());
                this.f43439u.notifyDataSetChanged();
                return;
            } else {
                if (m49083sa(taskGroup, position) == 2) {
                    this.f43436r.addAll(position + 1, taskGroup.getEndList());
                    this.f43439u.notifyDataSetChanged();
                    return;
                }
                return;
            }
        }
        fold.setFold(!fold.isFold());
        ArrayList<ClassTaskItem> arrayList = new ArrayList();
        if (m49083sa(taskGroup, position) == 0) {
            arrayList.addAll(taskGroup.getUnStartList());
        } else if (m49083sa(taskGroup, position) == 1) {
            arrayList.addAll(taskGroup.getStartList());
        } else if (m49083sa(taskGroup, position) == 2) {
            arrayList.addAll(taskGroup.getEndList());
        }
        for (ClassTaskItem classTaskItem : arrayList) {
            Iterator<ClassTaskItem> it = this.f43436r.iterator();
            while (it.hasNext()) {
                ClassTaskItem next = it.next();
                if (next.getItemType() == ClassTaskItem.ITEM_TYPE_TASK && Objects.equals(next.getClassTask().getAid(), classTaskItem.getClassTask().getAid())) {
                    it.remove();
                }
            }
        }
        this.f43439u.notifyDataSetChanged();
    }

    /* renamed from: pb */
    private void m49075pb(Resource resource) {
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

    /* renamed from: sb */
    private void m49084sb(Result result) {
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

    /* renamed from: wb */
    private void m49093wb() {
        if (!isAdded() || this.f43400A.isEmpty()) {
            return;
        }
        ClassTask classTask = this.f43400A.get(0);
        C11563d.m44343l().m44356o(classTask.getAid()).observe(this, new C12677v(classTask));
    }

    /* renamed from: xa */
    private void m49095xa(YunPan yunPan) {
        C11563d.m44343l().m44351i(C2987b.m4497r(yunPan.getFid(), yunPan.getIsMirror(), yunPan.getMirrorConfig()), yunPan.getResid(), yunPan.getObjectId()).observe(this, new C12669n(yunPan));
    }

    /* renamed from: Cb */
    public void m49103Cb(final ClassTaskItem task) throws Resources.NotFoundException {
        String string = getResources().getString(C8207R.string.activity_delete_message);
        ClassTask classTask = task.getClassTask();
        if (classTask != null && classTask.getStatus() == 0) {
            string = getResources().getString(C8207R.string.something_delete_resource);
        }
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.m24858C(string).m24867L(C25727R.string.common_delete, new DialogInterfaceOnClickListenerC12673r(task)).m24862G(C25727R.string.dialog_cancel_button, null);
        customerDialog.show();
    }

    /* renamed from: Gb */
    public void m49107Gb(@Nullable String searchKey) {
        C40729a.m165576b(new C12681z(searchKey, C12264c.m47294i(getContext()).m47304k())).execute().observe(getViewLifecycleOwner(), new C12680y(searchKey));
    }

    /* renamed from: Ra */
    public void m49114Ra(String selType, String SelTeacher, boolean refresh) {
        if (!isAdded()) {
            return;
        }
        C11563d.m44343l().m44359r(this.f43424f.f23564id, this.f43425g.f23564id, "", "0,1,2", selType, SelTeacher).observe(getViewLifecycleOwner(), new C12652b0(refresh));
    }

    /* renamed from: Ya */
    public final void m49118Ya(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f43443y) {
            m49112Pa();
        } else if (view == this.f43433o) {
            m49104Db();
        } else if (view == this.f43432n) {
            m49106Eb();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: cb */
    public final void m49119cb() {
        m49062la();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode != 37137 && requestCode != 37138 && requestCode != 37139) {
            if (requestCode != 37139 && requestCode == 37140) {
                m49086tb();
            }
        } else if (C12264c.m47294i(getContext()).m47309p()) {
            m49117Ua(true);
        } else {
            m49122vb();
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f43423e = activity;
        this.f43410K = (ClassTaskViewModel) new ViewModelProvider(getActivity()).get(ClassTaskViewModel.class);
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
        if (this.f43424f != null && this.f43425g != null) {
            if (getArguments() != null) {
                this.f43426h = getArguments().getInt("from");
            }
            View viewInflate = inflater.inflate(C8207R.layout.class_task_list, (ViewGroup) null);
            initView(viewInflate);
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
        if (this.f43426h != 37654) {
            if (!this.f43400A.isEmpty()) {
                m49093wb();
            }
            if (this.f43410K.m51048j() != null && this.f43410K.m51048j().getDiscuss() == 1) {
                m49113Qa();
            }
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
        if (this.f43426h != 37654) {
            m49121ta();
            m49117Ua(false);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void updateMission(C32548f event) {
        event.m132450a();
        this.f43402C.clear();
        this.f43405F = false;
        if (event.m132450a() == -4) {
            new Handler().postDelayed(new RunnableC12679x(), 3000L);
        } else {
            m49117Ua(true);
        }
    }

    /* renamed from: Sa */
    public void m49115Sa() {
    }
}
