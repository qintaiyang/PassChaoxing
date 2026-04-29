package com.chaoxing.mobile.course.p225ui;

import am.C0164d;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.launcher.C3731a;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.aphone.C6932e;
import com.chaoxing.fanya.aphone.C6934g;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.ChapterDetailActivity;
import com.chaoxing.fanya.aphone.p212ui.course.AddChapterFooter;
import com.chaoxing.fanya.aphone.p212ui.course.AddCourseUnitActivity;
import com.chaoxing.fanya.aphone.p212ui.course.CourseChapterSettingActivity;
import com.chaoxing.fanya.aphone.p212ui.course.JobCountHeader;
import com.chaoxing.fanya.aphone.p212ui.course.KnowLedgeSearchActivity;
import com.chaoxing.fanya.aphone.p212ui.course.TeacherCourseKnowledgeEditorActivity;
import com.chaoxing.fanya.common.model.Card;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.Knowledge;
import com.chaoxing.gallery.AlbumSelector;
import com.chaoxing.libhtmleditor.C7662R;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.app.InterfaceC8100a;
import com.chaoxing.library.app.InterfaceC8101b;
import com.chaoxing.library.async2.CallData;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.manager.VoiceCallManager;
import com.chaoxing.mobile.clouddisk.bean.CloudSelectRules;
import com.chaoxing.mobile.clouddisk.upload.C10816k;
import com.chaoxing.mobile.clouddisk.upload.InterfaceC10812g;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.common.view.BottomItem;
import com.chaoxing.mobile.course.p225ui.adapter.CourseChapterListAdapter;
import com.chaoxing.mobile.course.viewmodel.CourseChapterListViewModel;
import com.chaoxing.mobile.editor.EditorForHtmlFragment;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.fanya.CourseAuthority;
import com.chaoxing.mobile.fanya.p229ui.C13188j0;
import com.chaoxing.mobile.group.bean.JCameraConfig;
import com.chaoxing.mobile.group.bean.JCameraResult;
import com.chaoxing.mobile.group.p230ui.JCameraActivity;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.bean.SelectNoteData;
import com.chaoxing.mobile.note.p238ui.NoteListResultFragment;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.search.widget.SearchBar;
import com.chaoxing.mobile.webapp.C23366y;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.bean.ChapterDetails;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.record.manager.C23913a;
import com.chaoxing.router.clouddisk.services.ICloudDiskService;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.chaoxing.study.screencast.ClassCastScreenManager;
import com.chaoxing.study.screencast.view.ScreenCastController;
import com.fanzhou.C25727R;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.ListFooter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import ie.C33960f;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import jm.C35163c;
import m30.C37624f;
import m30.C37625g;
import m30.C37627i;
import m30.InterfaceC37621c;
import m30.InterfaceC37622d;
import m30.InterfaceC37623e;
import m30.InterfaceC37626h;
import ml.C37768e;
import okhttp3.MultipartBody;
import org.json.JSONArray;
import org.json.JSONObject;
import p065ce.C3185a;
import p1015vd.C40729a;
import p1015vd.InterfaceC40731c;
import p1063wv.C41243d;
import p1063wv.C41244e;
import p684jg.C35143b;
import p899qv.C39327a;
import p963tb.C40267b;
import p968ts.C40349c;
import p983ub.C40492a;
import tf.C40279a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CourseChapterListFragment extends BaseFragment {

    /* renamed from: S */
    public static final int f39980S = 32896;

    /* renamed from: T */
    public static final int f39981T = 32898;

    /* renamed from: U */
    public static final int f39982U = 32899;

    /* renamed from: V */
    public static final int f39983V = 32900;

    /* renamed from: W */
    public static final int f39984W = 32901;

    /* renamed from: X */
    public static final int f39985X = 32902;

    /* renamed from: Y */
    public static final int f39986Y = 34817;

    /* renamed from: Z */
    public static final int f39987Z = 34818;

    /* renamed from: a0 */
    public static String f39988a0 = null;

    /* renamed from: b0 */
    public static final int f39989b0 = 35200;

    /* renamed from: c0 */
    public static final int f39990c0 = 35201;

    /* renamed from: A */
    public CourseChapterListViewModel f39991A;

    /* renamed from: e */
    public Course f40009e;

    /* renamed from: f */
    public Clazz f40010f;

    /* renamed from: g */
    public View f40011g;

    /* renamed from: h */
    public SwipeRecyclerView f40012h;

    /* renamed from: i */
    public CourseChapterListAdapter f40013i;

    /* renamed from: j */
    public CToolbar f40014j;

    /* renamed from: k */
    public SearchBar f40015k;

    /* renamed from: l */
    public JobCountHeader f40016l;

    /* renamed from: m */
    public View f40017m;

    /* renamed from: q */
    public View f40021q;

    /* renamed from: r */
    public ImageView f40022r;

    /* renamed from: s */
    public AddChapterFooter f40023s;

    /* renamed from: t */
    public ListFooter f40024t;

    /* renamed from: u */
    public TextView f40025u;

    /* renamed from: v */
    public CourseAuthority f40026v;

    /* renamed from: x */
    public ScreenCastController f40028x;

    /* renamed from: y */
    public String f40029y;

    /* renamed from: z */
    public String f40030z;

    /* renamed from: n */
    public boolean f40018n = true;

    /* renamed from: o */
    public boolean f40019o = true;

    /* renamed from: p */
    public ArrayList<Knowledge> f40020p = new ArrayList<>();

    /* renamed from: w */
    public int f40027w = -1;

    /* renamed from: B */
    public Observer<Knowledge> f39992B = new C11671v();

    /* renamed from: C */
    public Observer<Course> f39993C = new C11673x();

    /* renamed from: D */
    public Observer<Result> f39994D = new C11674y();

    /* renamed from: E */
    public Observer<Result> f39995E = new C11675z();

    /* renamed from: F */
    public Observer<Result> f39996F = new C11646a0();

    /* renamed from: G */
    public Observer<CourseAuthority> f39997G = new C11648b0();

    /* renamed from: H */
    public CourseChapterListAdapter.InterfaceC11868i f39998H = new C11652d0();

    /* renamed from: I */
    public Map<String, List<Knowledge>> f39999I = new HashMap();

    /* renamed from: J */
    public InterfaceC37621c f40000J = new C11645a();

    /* renamed from: K */
    public View.OnClickListener f40001K = new ViewOnClickListenerC11647b();

    /* renamed from: L */
    public InterfaceC37623e f40002L = new C11649c();

    /* renamed from: M */
    public InterfaceC37626h f40003M = new C11651d();

    /* renamed from: N */
    public Paint f40004N = new Paint();

    /* renamed from: O */
    public InterfaceC37622d f40005O = new C11653e();

    /* renamed from: P */
    public CToolbar.InterfaceC8173c f40006P = new C11655f();

    /* renamed from: Q */
    public Handler f40007Q = new Handler();

    /* renamed from: R */
    public InterfaceC8101b f40008R = new C11672w();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.CourseChapterListFragment$a */
    public class C11645a implements InterfaceC37621c {
        public C11645a() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View view, int position) {
            if (CommonUtils.isFastClick()) {
                return;
            }
            CourseChapterListFragment.this.m45036La(CourseChapterListFragment.this.f40013i.m45740r(position - CourseChapterListFragment.this.f40012h.getHeaderCount()));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.CourseChapterListFragment$a0 */
    public class C11646a0 implements Observer<Result> {
        public C11646a0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Result result) {
            CourseChapterListFragment.this.f40014j.getRightAction().setEnabled(true);
            CourseChapterListFragment.this.f40017m.setVisibility(8);
            if (result != null) {
                if (result.getStatus() != 1) {
                    C6518a.m23606k(CourseChapterListFragment.this.getActivity(), "导入失败").m23623s();
                } else {
                    C6518a.m23606k(CourseChapterListFragment.this.getActivity(), "导入成功").m23623s();
                    CourseChapterListFragment.this.m45029Aa();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.CourseChapterListFragment$b */
    public class ViewOnClickListenerC11647b implements View.OnClickListener {
        public ViewOnClickListenerC11647b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws UnsupportedEncodingException {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (view == CourseChapterListFragment.this.f40015k) {
                CourseChapterListFragment.this.m45002ha();
            } else if (view == CourseChapterListFragment.this.f40023s) {
                if (CourseChapterListFragment.this.f40009e != null && CourseChapterListFragment.this.f40009e.chapterList != null && !CourseChapterListFragment.this.f40009e.chapterList.isEmpty()) {
                    CourseChapterListFragment.this.m45042ba(CourseChapterListFragment.this.f40009e.chapterList.get(CourseChapterListFragment.this.f40009e.chapterList.size() - 1));
                }
            } else if (view == CourseChapterListFragment.this.f40022r) {
                CourseChapterListFragment.this.m44979Na();
            } else if (view == CourseChapterListFragment.this.f40021q) {
                CourseChapterListFragment.this.m44983Pa();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.CourseChapterListFragment$b0 */
    public class C11648b0 implements Observer<CourseAuthority> {
        public C11648b0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CourseAuthority courseAuthority) {
            CourseChapterListFragment.this.f40026v = courseAuthority;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.CourseChapterListFragment$c */
    public class C11649c implements InterfaceC37623e {
        public C11649c() {
        }

        @Override // m30.InterfaceC37623e
        /* renamed from: a7 */
        public void mo23861a7(C37625g menuBridge, int position) throws UnsupportedEncodingException {
            Knowledge knowledgeM45740r = CourseChapterListFragment.this.f40013i.m45740r(position);
            menuBridge.m154649a();
            if (!CourseChapterListFragment.this.m45054ya()) {
                if ((CourseChapterListFragment.this.f40009e.isMirror != 1 || (C6932e.m25635q(CourseChapterListFragment.this.f40009e.fid) && CourseChapterListFragment.this.m45045fa())) && menuBridge.m154651c() == 0) {
                    CourseChapterListFragment.this.m45035Ja(knowledgeM45740r);
                    return;
                }
                return;
            }
            int itemViewType = CourseChapterListFragment.this.f40013i.getItemViewType(position);
            CourseChapterListAdapter unused = CourseChapterListFragment.this.f40013i;
            if (itemViewType != 0) {
                if (menuBridge.m154651c() == 0) {
                    CourseChapterListFragment.this.m45035Ja(knowledgeM45740r);
                    return;
                } else if (menuBridge.m154651c() == 1) {
                    CourseChapterListFragment.this.m45042ba(knowledgeM45740r);
                    return;
                } else {
                    if (menuBridge.m154651c() == 2) {
                        CourseChapterListFragment.this.m45033Ea(knowledgeM45740r);
                        return;
                    }
                    return;
                }
            }
            if (menuBridge.m154651c() == 0) {
                CourseChapterListFragment.this.m45035Ja(knowledgeM45740r);
                return;
            }
            if (menuBridge.m154651c() == 1) {
                CourseChapterListFragment.this.m45043ca(knowledgeM45740r);
            } else if (menuBridge.m154651c() == 2) {
                CourseChapterListFragment.this.m45034Ia(knowledgeM45740r);
            } else if (menuBridge.m154651c() == 3) {
                CourseChapterListFragment.this.m45033Ea(knowledgeM45740r);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.CourseChapterListFragment$c0 */
    public class C11650c0 implements ScreenCastController.InterfaceC24791e {

        /* renamed from: a */
        public final /* synthetic */ ClassCastScreenManager f40036a;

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

        public C11650c0(final ClassCastScreenManager val$manager) {
            this.f40036a = val$manager;
        }

        @Override // com.chaoxing.study.screencast.view.ScreenCastController.InterfaceC24791e
        /* renamed from: d */
        public void mo25894d(int clickMode) {
            C40349c.m163836b().m163841g(0);
            this.f40036a.m101096A(CourseChapterListFragment.this.f40009e.f23564id, 0, clickMode);
        }

        @Override // com.chaoxing.study.screencast.view.ScreenCastController.InterfaceC24791e
        /* renamed from: e */
        public void mo25895e(int clickMode) {
            C40349c.m163836b().m163841g(0);
            this.f40036a.m101096A(CourseChapterListFragment.this.f40009e.f23564id, 1, clickMode);
        }

        @Override // com.chaoxing.study.screencast.view.ScreenCastController.InterfaceC24791e
        /* renamed from: t */
        public void mo25896t() {
            C40349c.m163836b().m163841g(0);
            this.f40036a.m101096A(CourseChapterListFragment.this.f40009e.f23564id, -1, 2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.CourseChapterListFragment$d */
    public class C11651d implements InterfaceC37626h {
        public C11651d() {
        }

        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public void mo23860a(C37624f leftMenu, C37624f swipeRightMenu, int position) {
            if (!CourseChapterListFragment.this.m45054ya()) {
                if ((CourseChapterListFragment.this.f40009e.isMirror != 1 || (C6932e.m25635q(CourseChapterListFragment.this.f40009e.fid) && CourseChapterListFragment.this.m45045fa())) && CourseChapterListFragment.this.m45045fa()) {
                    CourseChapterListFragment courseChapterListFragment = CourseChapterListFragment.this;
                    swipeRightMenu.m154641a(courseChapterListFragment.m45017ra(courseChapterListFragment.getString(C8207R.string.course_teacher_student_setting), ContextCompat.getColor(CourseChapterListFragment.this.getContext(), C8207R.color.public_swipe_menu_blue)));
                    return;
                }
                return;
            }
            int itemViewType = CourseChapterListFragment.this.f40013i.getItemViewType(position);
            CourseChapterListAdapter unused = CourseChapterListFragment.this.f40013i;
            if (itemViewType != 0) {
                if (CourseChapterListFragment.this.m45045fa()) {
                    CourseChapterListFragment courseChapterListFragment2 = CourseChapterListFragment.this;
                    swipeRightMenu.m154641a(courseChapterListFragment2.m45017ra(courseChapterListFragment2.getString(C8207R.string.course_teacher_student_setting), ContextCompat.getColor(CourseChapterListFragment.this.getContext(), C8207R.color.public_swipe_menu_blue)));
                }
                CourseChapterListFragment courseChapterListFragment3 = CourseChapterListFragment.this;
                swipeRightMenu.m154641a(courseChapterListFragment3.m45017ra(courseChapterListFragment3.getString(C8207R.string.comment_insert), ContextCompat.getColor(CourseChapterListFragment.this.getContext(), C8207R.color.public_swipe_menu_orange)));
                CourseChapterListFragment courseChapterListFragment4 = CourseChapterListFragment.this;
                swipeRightMenu.m154641a(courseChapterListFragment4.m45017ra(courseChapterListFragment4.getString(C8207R.string.course_teacher_student_delete), ContextCompat.getColor(CourseChapterListFragment.this.getContext(), C8207R.color.public_swipe_menu_red)));
                return;
            }
            if (CourseChapterListFragment.this.m45045fa()) {
                CourseChapterListFragment courseChapterListFragment5 = CourseChapterListFragment.this;
                swipeRightMenu.m154641a(courseChapterListFragment5.m45017ra(courseChapterListFragment5.getString(C8207R.string.course_teacher_student_setting), ContextCompat.getColor(CourseChapterListFragment.this.getContext(), C8207R.color.public_swipe_menu_blue)));
            }
            CourseChapterListFragment courseChapterListFragment6 = CourseChapterListFragment.this;
            swipeRightMenu.m154641a(courseChapterListFragment6.m45017ra(courseChapterListFragment6.getString(C8207R.string.comment_insert), ContextCompat.getColor(CourseChapterListFragment.this.getContext(), C8207R.color.public_swipe_menu_orange)));
            CourseChapterListFragment courseChapterListFragment7 = CourseChapterListFragment.this;
            swipeRightMenu.m154641a(courseChapterListFragment7.m45017ra(courseChapterListFragment7.getString(C8207R.string.course_teacher_student_rename), ContextCompat.getColor(CourseChapterListFragment.this.getContext(), C8207R.color.public_swipe_menu_gray)));
            CourseChapterListFragment courseChapterListFragment8 = CourseChapterListFragment.this;
            swipeRightMenu.m154641a(courseChapterListFragment8.m45017ra(courseChapterListFragment8.getString(C8207R.string.course_teacher_student_delete), ContextCompat.getColor(CourseChapterListFragment.this.getContext(), C8207R.color.public_swipe_menu_red)));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.CourseChapterListFragment$d0 */
    public class C11652d0 implements CourseChapterListAdapter.InterfaceC11868i {
        public C11652d0() {
        }

        @Override // com.chaoxing.mobile.course.p225ui.adapter.CourseChapterListAdapter.InterfaceC11868i
        /* renamed from: a */
        public void mo27097a(int position, Knowledge item) {
            CourseChapterListFragment.this.m45010na(position, item);
        }

        @Override // com.chaoxing.mobile.course.p225ui.adapter.CourseChapterListAdapter.InterfaceC11868i
        /* renamed from: c */
        public void mo27099c(Knowledge chapter) {
            CourseChapterListFragment.this.m45043ca(chapter);
        }

        @Override // com.chaoxing.mobile.course.p225ui.adapter.CourseChapterListAdapter.InterfaceC11868i
        /* renamed from: b */
        public void mo27098b(RecyclerView.ViewHolder holder) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.CourseChapterListFragment$e */
    public class C11653e implements InterfaceC37622d {
        public C11653e() {
        }

        @Override // m30.InterfaceC37622d
        /* renamed from: m */
        public void mo23858m(View view, int position) {
            if (CourseChapterListFragment.this.m45054ya()) {
                CourseChapterListFragment.this.m45040Ua(CourseChapterListFragment.this.f40013i.m45740r(position - CourseChapterListFragment.this.f40012h.getHeaderCount()));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.CourseChapterListFragment$e0 */
    public class C11654e0 implements C40279a.h {

        /* renamed from: a */
        public Knowledge f40041a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.course.ui.CourseChapterListFragment$e0$a */
        public class a implements C13188j0.a {
            public a() {
            }

            @Override // com.chaoxing.mobile.fanya.p229ui.C13188j0.a
            /* renamed from: a */
            public void mo26205a(Course course, ArrayList<Knowledge> chapterList) {
                CourseChapterListFragment.this.m45052va(course == null ? "" : course.f23564id, chapterList);
            }
        }

        public C11654e0(Knowledge chapter) {
            this.f40041a = chapter;
        }

        @Override // tf.C40279a.h
        /* renamed from: a */
        public void mo26404a(String item) throws UnsupportedEncodingException {
            CourseChapterListFragment.this.f40027w = r0.f40020p.size() - 4;
            if (C26117w.m106852d(item, CourseChapterListFragment.this.getString(C8207R.string.import_subject_chapter))) {
                CourseChapterListFragment.this.m44971Ha();
                return;
            }
            if (C26117w.m106852d(item, CourseChapterListFragment.this.getString(C8207R.string.import_course_chapter))) {
                C13188j0.m50812b().m50816e(new a());
                C6934g.m25647g().m25653F(CourseChapterListFragment.this.getActivity());
                return;
            }
            if (C26117w.m106852d(item, CourseChapterListFragment.this.getString(C8207R.string.import_course_resource_lib))) {
                C23366y.m93669c(CourseChapterListFragment.this.getContext(), CourseChapterListFragment.this.getString(C8207R.string.import_course_resource_lib), C35143b.m139377b(0));
                return;
            }
            if (C26117w.m106852d(item, CourseChapterListFragment.this.getString(C8207R.string.import_notes))) {
                CourseChapterListFragment.this.m44967Fa();
                return;
            }
            if (C26117w.m106852d(item, CourseChapterListFragment.this.getResources().getString(C7662R.string.course_teach_res_lib))) {
                CourseChapterListFragment.this.m45037Ma();
            } else if (C26117w.m106852d(item, CourseChapterListFragment.this.getString(C8207R.string.course_chapter_add_unit))) {
                CourseChapterListFragment.this.m45031Ca(this.f40041a);
            } else if (C26117w.m106852d(item, CourseChapterListFragment.this.getString(C8207R.string.course_chapter_add_sub_unit))) {
                CourseChapterListFragment.this.m45042ba(this.f40041a);
            }
        }

        public C11654e0() {
        }

        @Override // tf.C40279a.h
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.CourseChapterListFragment$f */
    public class C11655f implements CToolbar.InterfaceC8173c {
        public C11655f() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == CourseChapterListFragment.this.f40014j.getLeftAction()) {
                CourseChapterListFragment.this.getActivity().onBackPressed();
            } else if (view == CourseChapterListFragment.this.f40014j.getRightAction()) {
                CourseChapterListFragment.this.m44981Oa();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.CourseChapterListFragment$g */
    public class DialogInterfaceOnClickListenerC11656g implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Knowledge f40045a;

        public DialogInterfaceOnClickListenerC11656g(final Knowledge val$chapter) {
            this.f40045a = val$chapter;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            CourseChapterListFragment.this.m45046ga(this.f40045a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.CourseChapterListFragment$h */
    public class DialogInterfaceOnClickListenerC11657h implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC11657h() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.CourseChapterListFragment$i */
    public class C11658i implements C3185a.c {

        /* renamed from: a */
        public final /* synthetic */ String f40048a;

        /* renamed from: b */
        public final /* synthetic */ String f40049b;

        /* renamed from: c */
        public final /* synthetic */ String f40050c;

        /* renamed from: d */
        public final /* synthetic */ String f40051d;

        /* renamed from: e */
        public final /* synthetic */ String f40052e;

        public C11658i(final String val$menu, final String val$menu2, final String val$menu3, final String val$menu4, final String val$menu5) {
            this.f40048a = val$menu;
            this.f40049b = val$menu2;
            this.f40050c = val$menu3;
            this.f40051d = val$menu4;
            this.f40052e = val$menu5;
        }

        @Override // p065ce.C3185a.c
        /* renamed from: a */
        public void mo5480a(String item) {
            if (!CommonUtils.isFastClick()) {
                if (C26117w.m106852d(item, this.f40048a)) {
                    CourseChapterListFragment.this.m45031Ca(null);
                    return;
                }
                if (C26117w.m106852d(item, this.f40049b)) {
                    CourseChapterListFragment.this.m44969Ga();
                    C35163c.m139615i();
                    return;
                }
                if (C26117w.m106852d(item, this.f40050c)) {
                    C35163c.m139613h();
                    CourseChapterListFragment.this.m45048ka();
                } else if (C26117w.m106852d(item, this.f40051d)) {
                    C35163c.m139619k();
                    CourseChapterListFragment.this.m45040Ua(null);
                } else if (C26117w.m106852d(item, this.f40052e)) {
                    C35163c.m139617j();
                    CourseChapterListFragment.this.m45039Sa();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.CourseChapterListFragment$j */
    public class C11659j implements Observer<List<Object>> {
        public C11659j() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Object> selectedCloudList) {
            if (selectedCloudList != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : selectedCloudList) {
                    if (obj instanceof Resource) {
                        arrayList.add((Resource) obj);
                    }
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                CourseChapterListFragment.this.f40014j.getRightAction().setEnabled(false);
                CourseChapterListFragment.this.f40017m.setVisibility(0);
                String strM164778h3 = C40492a.m164778h3();
                HashMap map = new HashMap();
                map.put("id", CourseChapterListFragment.this.f40009e.f23564id);
                if (!C26117w.m106867s(CourseChapterListFragment.this.f40029y)) {
                    map.put("unitid", CourseChapterListFragment.this.f40029y);
                }
                if (!C26117w.m106867s(CourseChapterListFragment.this.f40030z)) {
                    map.put("cpi", CourseChapterListFragment.this.f40030z);
                }
                map.put("data", C41243d.m166798a().m107913D(arrayList));
                CourseChapterListFragment.this.f39991A.m45955r(map, strM164778h3, CourseChapterListFragment.this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.CourseChapterListFragment$k */
    public class ViewOnClickListenerC11660k implements View.OnClickListener {
        public ViewOnClickListenerC11660k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            CourseChapterListFragment.this.m45031Ca(null);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.CourseChapterListFragment$l */
    public class RunnableC11661l implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC11661l() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            CourseChapterListFragment.this.m45029Aa();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.CourseChapterListFragment$m */
    public class ViewOnClickListenerC11662m implements View.OnClickListener {
        public ViewOnClickListenerC11662m() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            CourseChapterListFragment.this.m45029Aa();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.CourseChapterListFragment$n */
    public class ViewOnClickListenerC11663n implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f40057a;

        public ViewOnClickListenerC11663n(final PopupWindow val$pw) {
            this.f40057a = val$pw;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f40057a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.CourseChapterListFragment$o */
    public class ViewOnClickListenerC11664o implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f40059a;

        public ViewOnClickListenerC11664o(final PopupWindow val$pw) {
            this.f40059a = val$pw;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            this.f40059a.dismiss();
            CourseChapterListFragment.this.m44994Wa();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.CourseChapterListFragment$p */
    public class ViewOnClickListenerC11665p implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f40061a;

        public ViewOnClickListenerC11665p(final PopupWindow val$pw) {
            this.f40061a = val$pw;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f40061a.dismiss();
            CourseChapterListFragment.this.m44985Qa();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.CourseChapterListFragment$q */
    public class ViewOnClickListenerC11666q implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f40063a;

        public ViewOnClickListenerC11666q(final PopupWindow val$pw) {
            this.f40063a = val$pw;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            this.f40063a.dismiss();
            CourseChapterListFragment.this.m44999Za();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.CourseChapterListFragment$r */
    public class ViewOnClickListenerC11667r implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f40065a;

        public ViewOnClickListenerC11667r(final PopupWindow val$pw) {
            this.f40065a = val$pw;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            this.f40065a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.CourseChapterListFragment$s */
    public class C11668s implements Observer<CallData<String>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f40067a;

        public C11668s(final MediatorLiveData val$liveData) {
            this.f40067a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CallData<String> callData) {
            this.f40067a.postValue(callData != null ? callData.getData() : null);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.CourseChapterListFragment$t */
    public class C11669t implements InterfaceC40731c<String> {

        /* renamed from: a */
        public final /* synthetic */ Context f40069a;

        /* renamed from: b */
        public final /* synthetic */ Uri f40070b;

        public C11669t(final Context val$appContext, final Uri val$imageUri) {
            this.f40069a = val$appContext;
            this.f40070b = val$imageUri;
        }

        /* renamed from: a */
        public String m45060a() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            String strM166804f = C41244e.m166804f(this.f40069a, this.f40070b);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return strM166804f;
        }

        @Override // p1015vd.InterfaceC40731c
        public /* bridge */ /* synthetic */ String doInBackground() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            String strM45060a = m45060a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return strM45060a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.CourseChapterListFragment$u */
    public class C11670u implements InterfaceC10812g {
        public C11670u() {
        }

        @Override // com.chaoxing.mobile.clouddisk.upload.InterfaceC10812g
        /* renamed from: a */
        public void mo39433a(long bytesWritten, long contentLength, boolean done) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.CourseChapterListFragment$v */
    public class C11671v implements Observer<Knowledge> {
        public C11671v() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Knowledge newChapter) throws UnsupportedEncodingException {
            CourseChapterListFragment.this.f40017m.setVisibility(8);
            if (newChapter != null) {
                List<Card> list = newChapter.cardList;
                String str = null;
                if (list != null && !list.isEmpty()) {
                    Iterator<Card> it = newChapter.cardList.iterator();
                    while (it.hasNext()) {
                        str = it.next().description;
                        if (!C26117w.m106867s(str)) {
                            break;
                        }
                    }
                }
                if (C26117w.m106867s(str)) {
                    CourseChapterListFragment.this.m45047ia(newChapter);
                } else {
                    CourseChapterListFragment.this.m44975Ka(newChapter);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.CourseChapterListFragment$w */
    public class C11672w implements InterfaceC8101b {
        public C11672w() {
        }

        @Override // com.chaoxing.library.app.InterfaceC8101b
        /* renamed from: J3 */
        public void mo27068J3(Activity activity, int i11, Bundle bundle) {
            if (i11 != 14720 || bundle == null) {
                return;
            }
            try {
                ChapterDetails chapterDetails = (ChapterDetails) C41243d.m166798a().m107935r(new JSONObject(bundle.getString("value")).optString("selectInfo"), ChapterDetails.class);
                if (chapterDetails == null || chapterDetails.getChapterList() == null || chapterDetails.getChapterList().isEmpty()) {
                    return;
                }
                CourseChapterListFragment.this.m45053xa(chapterDetails);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.CourseChapterListFragment$x */
    public class C11673x implements Observer<Course> {
        public C11673x() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Course course) {
            if (course != null) {
                CourseChapterListFragment.this.m45049la(course);
            } else {
                CourseChapterListFragment.this.m44983Pa();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.CourseChapterListFragment$y */
    public class C11674y implements Observer<Result> {
        public C11674y() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Result result) {
            CourseChapterListFragment.this.f40014j.getRightAction().setEnabled(true);
            CourseChapterListFragment.this.f40017m.setVisibility(8);
            if (result == null || !C33960f.m137137m((String) result.getData())) {
                return;
            }
            CourseChapterListFragment.this.f40009e.imageurl = (String) result.getData();
            C26119y.m106940p(CourseChapterListFragment.this.getActivity(), CourseChapterListFragment.this.f40009e.imageurl, CourseChapterListFragment.this.f40022r);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.CourseChapterListFragment$z */
    public class C11675z implements Observer<Result> {
        public C11675z() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Result result) {
            if (result != null) {
                if (result.getStatus() == 1) {
                    CourseChapterListFragment.this.m45029Aa();
                } else {
                    C6518a.m23606k(CourseChapterListFragment.this.getActivity(), result.getMessage()).m23623s();
                }
            }
        }
    }

    /* renamed from: ja */
    private void m45004ja(int position, Knowledge chapter) {
        chapter.setExpanded(true);
        this.f40020p.addAll(position + 1, this.f39999I.get(chapter.f23564id));
        this.f40013i.notifyDataSetChanged();
    }

    /* renamed from: Aa */
    public void m45029Aa() {
        m45030Ba(true);
    }

    /* renamed from: Ca */
    public final void m45031Ca(Knowledge chapter) {
        int i11 = 0;
        if (chapter != null) {
            int i12 = 0;
            while (true) {
                if (i11 >= this.f40020p.size()) {
                    break;
                }
                Knowledge knowledge = this.f40020p.get(i11);
                if (i12 != 0 && knowledge.layer <= 1) {
                    this.f40027w = i11 + this.f40012h.getHeaderCount();
                    break;
                }
                if (i12 == 0 && C26117w.m106852d(knowledge.f23564id, chapter.f23564id)) {
                    i12 = 1;
                }
                i11++;
            }
            i11 = i12;
        }
        if (i11 == 0) {
            this.f40027w = this.f40020p.size();
        }
        Intent intent = new Intent(getActivity(), (Class<?>) AddCourseUnitActivity.class);
        intent.putExtra("courseId", this.f40009e.f23564id);
        if (chapter == null) {
            intent.putExtra("chapterId", "");
        } else {
            intent.putExtra("chapterId", chapter.f23564id);
        }
        intent.putExtra("personId", this.f40030z);
        startActivityForResult(intent, f39982U);
        C35163c.m139611g();
    }

    /* renamed from: Ja */
    public void m45035Ja(Knowledge chapter) {
        String str;
        int i11 = 1;
        this.f40019o = true;
        if (chapter.layer == 1) {
            str = "单元设置";
        } else {
            i11 = 0;
            str = "章节设置";
        }
        C6934g.m25647g().m25674q(getActivity(), str, 2, C40492a.m164769g(this.f40009e.f23564id, chapter.f23564id, i11));
    }

    /* renamed from: oa */
    public final int m45050oa(Knowledge chapter) {
        List<Card> list;
        if (chapter == null || (list = chapter.cardList) == null || list.isEmpty()) {
            return 0;
        }
        return C26117w.m106873y(chapter.cardList.get(0).f23564id);
    }

    /* renamed from: ta */
    public final int m45051ta(Knowledge chapter) {
        if (chapter == null) {
            return -1;
        }
        int iIndexOf = this.f40020p.indexOf(chapter);
        if (chapter.layer > 1) {
            return iIndexOf + 1;
        }
        if (iIndexOf != -1) {
            for (int i11 = iIndexOf + 1; i11 < this.f40020p.size(); i11++) {
                if (this.f40020p.get(i11).layer == 1) {
                    return i11;
                }
                if (i11 == this.f40020p.size() - 1) {
                    iIndexOf = this.f40020p.size() - 1;
                }
            }
        }
        return iIndexOf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Fa */
    public void m44967Fa() {
        Intent intent = new Intent(getContext(), (Class<?>) NoteListResultFragment.class);
        Bundle bundle = new Bundle();
        bundle.putBoolean("choiceModel", true);
        intent.putExtra(C10883e.f36843a, C10883e.f36826J);
        C8107h.m31050e(this, NoteListResultFragment.class, bundle, f39985X);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ga */
    public void m44969Ga() {
        C40279a c40279a = new C40279a();
        c40279a.m163557B(getContext(), m45019sa(), "", true);
        c40279a.m163574x(new C11654e0());
        c40279a.m163576z(getActivity().getWindow().getDecorView());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ha */
    public void m44971Ha() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("noSuffix");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add("100000001");
        arrayList2.add("100000017");
        CloudSelectRules cloudSelectRules = new CloudSelectRules();
        cloudSelectRules.setMaxCount(100);
        cloudSelectRules.setTitleClickAble(1);
        cloudSelectRules.setFolderEnable(1);
        cloudSelectRules.setChooseResource(1);
        cloudSelectRules.setSupportExp(arrayList);
        cloudSelectRules.setSubscribeSupportExp(arrayList2);
        ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39758a(this, cloudSelectRules).observe(this, new C11659j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ka */
    public void m44975Ka(Knowledge chapter) {
        Intent intent = new Intent(getContext(), (Class<?>) ChapterDetailActivity.class);
        intent.putExtra("knowledgeId", chapter.f23564id);
        intent.putExtra("courseId", this.f40009e.f23564id);
        intent.putExtra("fid", this.f40009e.fid);
        intent.putExtra("comefrom", "teacher");
        intent.putExtra("fid", this.f40009e.fid);
        intent.putExtra("isMirror", this.f40009e.isMirror);
        startActivityForResult(intent, f39981T);
        this.f40019o = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Pa */
    public void m44983Pa() {
        this.f40021q.setVisibility(0);
        this.f40021q.setOnClickListener(new ViewOnClickListenerC11662m());
    }

    /* renamed from: Ta */
    private void m44989Ta() {
        this.f40024t.setLoadEnable(true);
        this.f40024t.m107020f(getString(C8207R.string.chapter_slide_left_delete));
        this.f40025u.setVisibility(8);
    }

    /* renamed from: Va */
    private void m44992Va() {
        this.f39991A.m45946i().observe(getViewLifecycleOwner(), this.f39997G);
        this.f39991A.m45953p().observe(getViewLifecycleOwner(), this.f39996F);
        this.f39991A.m45952o().observe(getViewLifecycleOwner(), this.f39995E);
        this.f39991A.m45950m().observe(getViewLifecycleOwner(), this.f39993C);
        this.f39991A.m45954q().observe(getViewLifecycleOwner(), this.f39994D);
        this.f39991A.m45948k().observe(getViewLifecycleOwner(), this.f39992B);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Wa */
    public void m44994Wa() {
        JCameraConfig.C13697b c13697b = new JCameraConfig.C13697b();
        c13697b.m52641p(257);
        C23913a c23913aM97492h0 = C23913a.m97492h0();
        if (VoiceCallManager.m32820i0()) {
            c13697b.m52640o("正在语音通话，请稍后再试");
        } else if (c23913aM97492h0 != null && c23913aM97492h0.m97565n0() == 1) {
            c13697b.m52640o("正在录音，请稍后再试");
        }
        JCameraActivity.m58701k6(this, c13697b.m52626a(), 35200);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Za */
    public void m44999Za() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f40009e.imageurl);
        C6934g.m25647g().m25658K(getActivity(), arrayList, 0);
    }

    /* renamed from: da */
    private LiveData<String> m45001da(Context context, Uri imageUri) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        if (imageUri == null) {
            mediatorLiveData.postValue(null);
            return mediatorLiveData;
        }
        mediatorLiveData.addSource(C40729a.m165576b(new C11669t(context.getApplicationContext(), imageUri)).execute(), new C11668s(mediatorLiveData));
        return mediatorLiveData;
    }

    private void initView(View view) {
        CToolbar cToolbar = (CToolbar) view.findViewById(C8207R.id.top_bar);
        this.f40014j = cToolbar;
        cToolbar.setOnActionClickListener(this.f40006P);
        this.f40014j.setVisibility(0);
        this.f40014j.getRightAction().setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.home_menu_left, 0, 0, 0);
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) view.findViewById(C8207R.id.rv_list);
        this.f40012h = swipeRecyclerView;
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.f40012h.setSwipeMenuCreator(this.f40003M);
        this.f40012h.setOnItemMenuClickListener(this.f40002L);
        View viewInflate = LayoutInflater.from(getActivity()).inflate(C8207R.layout.header_corse_cover, (ViewGroup) null);
        ImageView imageView = (ImageView) viewInflate.findViewById(C8207R.id.iv_cover);
        this.f40022r = imageView;
        imageView.setOnClickListener(this.f40001K);
        this.f40022r.setVisibility(8);
        SearchBar searchBar = new SearchBar(getActivity());
        this.f40015k = searchBar;
        searchBar.setOnClickListener(this.f40001K);
        this.f40012h.m131410c(this.f40015k);
        this.f40012h.m131410c(viewInflate);
        AddChapterFooter addChapterFooter = new AddChapterFooter(getActivity());
        this.f40023s = addChapterFooter;
        addChapterFooter.m26003a();
        this.f40023s.setOnClickListener(this.f40001K);
        JobCountHeader jobCountHeader = new JobCountHeader(getActivity());
        this.f40016l = jobCountHeader;
        jobCountHeader.m26280a();
        this.f40012h.m131410c(this.f40016l);
        this.f40012h.m131409b(this.f40023s);
        ListFooter listFooter = new ListFooter(getActivity());
        this.f40024t = listFooter;
        this.f40012h.m131409b(listFooter);
        CourseChapterListAdapter courseChapterListAdapter = new CourseChapterListAdapter(getActivity(), this.f40020p);
        this.f40013i = courseChapterListAdapter;
        courseChapterListAdapter.m45744v(this.f40000J);
        this.f40013i.m45745w(this.f40005O);
        this.f40013i.m45742t(m45054ya());
        this.f40013i.m45746x(this.f39998H);
        this.f40012h.setAdapter(this.f40013i);
        C26119y.m106942q(getActivity(), ImageUrlBuilder.m98169l(this.f40009e.imageurl).m98180k(C6515e.m23596a(requireActivity()).getWidth()).m98174e((int) C6514d.m23592a(getActivity(), 202.0f)).m98177h(ImageUrlBuilder.ResizeMode.C).m98171b(), this.f40022r, C8207R.drawable.ic_course_cover);
        this.f40014j.getTitleView().setText(this.f40009e.name);
        View viewFindViewById = view.findViewById(C8207R.id.loading_transparent);
        this.f40017m = viewFindViewById;
        viewFindViewById.setVisibility(8);
        View viewFindViewById2 = view.findViewById(C8207R.id.reload);
        this.f40021q = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        this.f40021q.setOnClickListener(this.f40001K);
        this.f40025u = (TextView) view.findViewById(C8207R.id.tv_prompt_message);
        String string = getString(C8207R.string.course_create_unit_tag1);
        String string2 = getString(C8207R.string.course_create_unit_tag2);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string + string2 + getString(C8207R.string.course_create_unit_tag3));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0066CC")), string.length(), string.length() + string2.length(), 33);
        this.f40025u.setText(spannableStringBuilder);
        this.f40025u.setOnClickListener(new ViewOnClickListenerC11660k());
        this.f40025u.setVisibility(8);
        this.f40024t.setLoadEnable(false);
        this.f40028x = (ScreenCastController) view.findViewById(C8207R.id.screen_control);
        m45038Ra();
    }

    /* renamed from: ma */
    private void m45008ma(int position, Knowledge chapter) {
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        chapter.setExpanded(false);
        Iterator<Knowledge> it = this.f40020p.iterator();
        while (it.hasNext()) {
            Knowledge next = it.next();
            if (position + 1 <= i11) {
                if (next.layer <= 1) {
                    break;
                }
                arrayList.add(next);
                it.remove();
            }
            i11++;
        }
        this.f39999I.remove(chapter.f23564id);
        this.f39999I.put(chapter.f23564id, arrayList);
        this.f40013i.notifyDataSetChanged();
    }

    /* renamed from: pa */
    private void m45013pa() {
        ArrayList<Clazz> arrayList;
        if (!this.f40018n && (arrayList = this.f40009e.clazzList) != null) {
            Iterator<Clazz> it = arrayList.iterator();
            while (it.hasNext()) {
                Clazz next = it.next();
                if (next.f23564id.equals(f39988a0)) {
                    this.f40010f = next;
                }
            }
        }
        if (this.f40019o) {
            m45030Ba(false);
        } else {
            m45041Xa();
        }
    }

    /* renamed from: qa */
    public static CourseChapterListFragment m45015qa() {
        CourseChapterListFragment courseChapterListFragment = new CourseChapterListFragment();
        courseChapterListFragment.setArguments(new Bundle());
        return courseChapterListFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ra */
    public C37627i m45017ra(String menu, int backgroundColor) {
        this.f40004N.setTextSize(C6514d.m23595d(getContext(), 16.0f));
        return new C37627i(getContext()).m154664m(backgroundColor).m154670s(menu).m154672u(-1).m154674w(16).m154677z((int) (((int) this.f40004N.measureText(menu)) + C6514d.m23592a(getContext(), 24.0f))).m154666o(-1);
    }

    /* renamed from: sa */
    private List<BottomItem> m45019sa() {
        ArrayList arrayList = new ArrayList();
        BottomItem bottomItem = new BottomItem();
        bottomItem.setTitle(getResources().getString(C8207R.string.import_subject_chapter));
        arrayList.add(bottomItem);
        BottomItem bottomItem2 = new BottomItem();
        bottomItem2.setTitle(getResources().getString(C8207R.string.import_course_chapter));
        arrayList.add(bottomItem2);
        BottomItem bottomItem3 = new BottomItem();
        bottomItem3.setTitle(getResources().getString(C7662R.string.course_teach_res_lib));
        arrayList.add(bottomItem3);
        if (C39327a.f143003I) {
            BottomItem bottomItem4 = new BottomItem();
            bottomItem4.setTitle(getResources().getString(C8207R.string.import_notes));
            arrayList.add(bottomItem4);
        }
        return arrayList;
    }

    /* renamed from: ua */
    private void m45022ua() {
        this.f40024t.setLoadEnable(false);
        this.f40025u.setVisibility(0);
    }

    /* renamed from: wa */
    private void m45025wa(List<Note> selectedList) {
        try {
            JSONArray jSONArray = new JSONArray();
            for (Note note : selectedList) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", C26117w.m106865q(note.getTitle()) ? getContext().getString(C8207R.string.un_set_title) : note.getTitle());
                jSONObject.put("link", "https://groupyd.chaoxing.com/share/note/" + note.getCid() + "/note_detail?from=special");
                jSONObject.put("cid", note.getCid());
                jSONArray.put(jSONObject);
            }
            HashMap map = new HashMap();
            map.put("courseId", this.f40009e.f23564id);
            map.put("data", jSONArray.toString());
            this.f39991A.m45955r(map, C21883s.m86812O9(), this);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: Ba */
    public final void m45030Ba(boolean refresh) {
        boolean z11 = this.f40018n && !refresh;
        this.f40018n = false;
        this.f39991A.m45949l(this.f40009e.f23564id, this.f40030z, this, z11);
        this.f40019o = false;
    }

    /* renamed from: Da */
    public void m45032Da(Knowledge chapter) throws UnsupportedEncodingException {
        if (chapter.layer == 1) {
            m45031Ca(chapter);
        } else {
            m45042ba(chapter);
        }
    }

    /* renamed from: Ea */
    public void m45033Ea(final Knowledge chapter) {
        String string;
        if (chapter.layer == 1) {
            string = getString(C8207R.string.course_delete_chapter);
        } else {
            string = getString(C8207R.string.course_delete_chapter_sure);
            if (chapter.childList.size() > 0) {
                string = getString(C8207R.string.course_delete_chapter_has_child);
            }
        }
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.m24858C(string);
        customerDialog.m24869N(getString(C25727R.string.common_delete), new DialogInterfaceOnClickListenerC11656g(chapter));
        customerDialog.m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC11657h());
        customerDialog.show();
    }

    /* renamed from: Ia */
    public void m45034Ia(Knowledge chapter) throws UnsupportedEncodingException {
        this.f40019o = true;
        if (chapter.layer != 1) {
            m45047ia(chapter);
            return;
        }
        String strEncode = chapter.name;
        if (strEncode == null) {
            strEncode = "";
        }
        String strEncode2 = this.f40009e.name;
        if (strEncode2 == null) {
            strEncode2 = "";
        }
        try {
            strEncode = URLEncoder.encode(strEncode, "UTF-8");
            strEncode2 = URLEncoder.encode(strEncode2, "UTF-8");
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        C6934g.m25647g().m25674q(getActivity(), "", 2, C40492a.m164783i3(this.f40009e.f23564id, chapter.f23564id, strEncode, strEncode2));
    }

    /* renamed from: La */
    public final void m45036La(Knowledge chapter) {
        if (chapter == null || chapter.layer == 1) {
            return;
        }
        if (!m45044ea()) {
            m44975Ka(chapter);
        } else if (chapter.optype == 0) {
            m45055za(chapter);
        } else {
            C6518a.m23606k(getContext(), "该章节创建者设置不允许编辑").m23623s();
        }
    }

    /* renamed from: Ma */
    public final void m45037Ma() {
        try {
            WebViewerParams webViewerParams = new WebViewerParams();
            Course course = this.f40009e;
            webViewerParams.setUrl(C21883s.m87233r7(course.f23564id, URLEncoder.encode(course.name, "utf-8")));
            webViewerParams.setUseClientTool(0);
            webViewerParams.setToolbarType(0);
            Intent intent = new Intent(getContext(), (Class<?>) WebAppViewerActivity.class);
            intent.putExtra("webViewerParams", webViewerParams);
            startActivity(intent);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: Sa */
    public final void m45039Sa() {
        Intent intent = new Intent(getContext(), (Class<?>) CourseChapterSettingActivity.class);
        intent.putExtra("course", (Parcelable) C6932e.m25626h(this.f40009e));
        startActivityForResult(intent, f39984W);
    }

    /* renamed from: Xa */
    public final void m45041Xa() {
        this.f40020p.clear();
        this.f40020p.addAll(this.f40009e.chapterList);
        Iterator<Knowledge> it = this.f40020p.iterator();
        while (it.hasNext()) {
            Knowledge next = it.next();
            if (next.layer == 1) {
                next.setExpanded(true);
            }
        }
        this.f40013i.notifyDataSetChanged();
        if (this.f40009e.jobcount == 0) {
            this.f40016l.m26280a();
        } else {
            this.f40016l.m26281b();
            this.f40016l.setJobCount(this.f40009e.jobcount);
        }
        if (m45054ya()) {
            this.f40014j.getRightAction().setVisibility(0);
            if (this.f40020p.isEmpty()) {
                m45022ua();
            } else {
                m44989Ta();
            }
            if (this.f40020p.isEmpty()) {
                this.f40023s.m26003a();
                return;
            } else {
                this.f40023s.m26004b();
                return;
            }
        }
        this.f40014j.getRightAction().setVisibility(8);
        this.f40024t.setLoadEnable(false);
        this.f40023s.m26003a();
        if (!this.f40020p.isEmpty()) {
            this.f40025u.setVisibility(8);
            return;
        }
        this.f40015k.m87452b();
        if (this.f40026v.getEditCoursedata() == 1) {
            this.f40025u.setVisibility(0);
        } else {
            this.f40025u.setVisibility(0);
            this.f40025u.setText("没有编辑权限");
        }
    }

    /* renamed from: ba */
    public final void m45042ba(Knowledge chapter) throws UnsupportedEncodingException {
        this.f40027w = m45051ta(chapter);
        this.f40019o = true;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("courseid", this.f40009e.f23564id);
            jSONObject.put("layer", chapter.layer);
            jSONObject.put("pid", chapter.f23564id);
            jSONObject.put("cardid", 0);
            jSONObject.put("knowledgeid", 0);
            String string = jSONObject.toString();
            String strEncode = URLEncoder.encode("{}", "UTF-8");
            String strEncode2 = URLEncoder.encode(string, "UTF-8");
            String str = String.format(C40267b.f146632v + "ananas/editor-inner.html?conf=%s&params=%s&t=%s", strEncode, strEncode2, System.currentTimeMillis() + "");
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUrl(str);
            webViewerParams.setTitle(getString(C8207R.string.course_chapter_edit_title));
            webViewerParams.setUseClientTool(1);
            Bundle bundle = new Bundle();
            bundle.putParcelable("webViewerParams", webViewerParams);
            bundle.putString("params", string);
            bundle.putString("conf", strEncode);
            bundle.putString("personId", this.f40030z);
            bundle.putString("fid", this.f40009e.fid);
            bundle.putInt("isMirror", this.f40009e.isMirror);
            C8107h.m31051f(this, EditorForHtmlFragment.class, bundle, 34817, false);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: ca */
    public final void m45043ca(Knowledge chapter) {
        ArrayList arrayList = new ArrayList();
        String string = getString(C8207R.string.course_chapter_add_unit);
        String string2 = getString(C8207R.string.course_chapter_add_sub_unit);
        arrayList.add(string);
        arrayList.add(string2);
        C40279a c40279a = new C40279a();
        c40279a.m163561k(getContext(), arrayList, "", true);
        c40279a.m163574x(new C11654e0(chapter));
        c40279a.m163576z(getActivity().getWindow().getDecorView());
    }

    /* renamed from: ea */
    public final boolean m45044ea() {
        CourseAuthority courseAuthority;
        return (C39327a.f143039q || (courseAuthority = this.f40026v) == null || courseAuthority.getEditchapter() != 1) ? false : true;
    }

    /* renamed from: fa */
    public final boolean m45045fa() {
        CourseAuthority courseAuthority = this.f40026v;
        return courseAuthority == null || courseAuthority.getCourseset() == 1;
    }

    /* renamed from: ga */
    public final void m45046ga(Knowledge chapter) {
        this.f39991A.m45945h(this.f40009e.f23564id, chapter.f23564id, this);
    }

    /* renamed from: ia */
    public final void m45047ia(Knowledge chapter) throws UnsupportedEncodingException {
        this.f40019o = true;
        try {
            int iM45050oa = m45050oa(chapter);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("courseid", this.f40009e.f23564id);
            jSONObject.put("knowledgeid", chapter.f23564id);
            jSONObject.put("cardid", iM45050oa);
            String string = jSONObject.toString();
            String strEncode = URLEncoder.encode("{}", "UTF-8");
            String strEncode2 = URLEncoder.encode(string, "UTF-8");
            String str = String.format(C40267b.f146632v + "ananas/editor-inner.html?conf=%s&params=%s&t=%s", strEncode, strEncode2, System.currentTimeMillis() + "");
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUrl(str);
            webViewerParams.setTitle(getString(C8207R.string.course_chapter_edit_title));
            webViewerParams.setUseClientTool(1);
            Bundle bundle = new Bundle();
            bundle.putParcelable("webViewerParams", webViewerParams);
            bundle.putString("params", string);
            bundle.putString("conf", strEncode);
            bundle.putString("personId", this.f40030z);
            bundle.putString("fid", this.f40009e.fid);
            bundle.putInt("isMirror", this.f40009e.isMirror);
            C8107h.m31051f(this, EditorForHtmlFragment.class, bundle, 34817, false);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: ka */
    public final void m45048ka() {
        C6934g.m25647g().m25674q(getActivity(), "", 2, C40492a.m164839u(this.f40009e.f23564id));
    }

    /* renamed from: la */
    public final void m45049la(Course course) {
        this.f40021q.setVisibility(8);
        this.f40014j.getRightAction().setVisibility(0);
        Course course2 = this.f40009e;
        int i11 = course2.isMirror;
        ArrayList<Clazz> arrayList = course2.clazzList;
        this.f40009e = course;
        course.clazzList = arrayList;
        course.isMirror = i11;
        this.f40013i.m45741s(course.bulletformat);
        m45041Xa();
        int i12 = this.f40027w;
        if (i12 >= 0) {
            this.f40012h.scrollToPosition(i12);
            this.f40027w = -1;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        DataHolder dataHolderM31229e;
        SelectNoteData selectNoteData;
        JCameraResult jCameraResult;
        List<Uri> imageUris;
        if (requestCode == 26744) {
            if (resultCode == -1) {
                m45029Aa();
                return;
            }
            return;
        }
        if (requestCode == 35200) {
            if (resultCode != -1 || data == null || (jCameraResult = (JCameraResult) data.getParcelableExtra("data")) == null || jCameraResult.getOptMode() != 1 || (imageUris = jCameraResult.getImageUris()) == null || imageUris.isEmpty()) {
                return;
            }
            m44997Ya(imageUris.get(0));
            return;
        }
        if (requestCode == 35201) {
            if (resultCode != -1 || data == null) {
                return;
            }
            List<Uri> selectedList = AlbumSelector.m27595e(data).getSelectedList();
            if (selectedList.isEmpty()) {
                return;
            }
            m44997Ya(selectedList.get(0));
            return;
        }
        if (requestCode == 34818) {
            if (resultCode == -1) {
                this.f40007Q.postDelayed(new RunnableC11661l(), 500L);
                return;
            }
            return;
        }
        if (requestCode == 32896) {
            if (resultCode != -1 || data == null) {
                return;
            }
            try {
                ChapterDetails chapterDetails = (ChapterDetails) C41243d.m166798a().m107935r(new JSONObject(data.getStringExtra("value")).optString("selectInfo"), ChapterDetails.class);
                if (chapterDetails == null || chapterDetails.getChapterList() == null || chapterDetails.getChapterList().isEmpty()) {
                    return;
                }
                m45053xa(chapterDetails);
                return;
            } catch (Exception e11) {
                e11.printStackTrace();
                return;
            }
        }
        if (requestCode == 32898) {
            if (resultCode == -1) {
                m45029Aa();
                return;
            }
            return;
        }
        if (requestCode == 32899) {
            if (resultCode == -1) {
                m45029Aa();
                return;
            } else {
                this.f40027w = -1;
                return;
            }
        }
        if (requestCode == 32900) {
            if (resultCode != -1 || data == null) {
                return;
            }
            m45036La((Knowledge) data.getSerializableExtra("knowledge"));
            return;
        }
        if (requestCode != 32902) {
            if (requestCode == 32901 && resultCode == 0 && data != null) {
                if (data.getBooleanExtra("show", false)) {
                    this.f40009e.bulletformat = "Number";
                } else {
                    this.f40009e.bulletformat = "Dot";
                }
                this.f40013i.m45741s(this.f40009e.bulletformat);
                this.f40013i.notifyDataSetChanged();
                return;
            }
            return;
        }
        if (resultCode != -1 || data == null) {
            return;
        }
        String stringExtra = data.getStringExtra("_note_data_holder_id");
        ArrayList arrayList = new ArrayList();
        if (!C26117w.m106867s(stringExtra) && (dataHolderM31229e = DataHolder.m31229e(stringExtra, SelectNoteData.class)) != null && (selectNoteData = (SelectNoteData) dataHolderM31229e.m31236f()) != null) {
            arrayList.addAll(selectNoteData);
        }
        ArrayList arrayList2 = new ArrayList();
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Parcelable parcelable = (Parcelable) it.next();
                if ((parcelable instanceof Note) || (parcelable instanceof NoteInfo)) {
                    arrayList2.add((Note) parcelable);
                }
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        m45025wa(arrayList2);
    }

    /* renamed from: va */
    public final void m45052va(String courseId, List<Knowledge> chapterList) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ztid", courseId);
            JSONArray jSONArray = new JSONArray();
            Iterator<Knowledge> it = chapterList.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().f23564id);
            }
            jSONObject.put("knowledgeids", jSONArray);
            HashMap map = new HashMap();
            map.put("courseid", this.f40009e.f23564id);
            map.put("data", jSONObject.toString());
            if (!C26117w.m106867s(this.f40029y)) {
                map.put("unitid", this.f40029y);
            }
            if (!C26117w.m106867s(this.f40030z)) {
                map.put("cpi", this.f40030z);
            }
            this.f39991A.m45955r(map, C40492a.m164768f3(), this);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: xa */
    public final void m45053xa(ChapterDetails chapterDetails) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ztid", chapterDetails.getId());
            JSONArray jSONArray = new JSONArray();
            Iterator<ChapterDetails.ChapterList> it = chapterDetails.getChapterList().iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().getId());
            }
            jSONObject.put("knowledgeids", jSONArray);
            HashMap map = new HashMap();
            map.put("courseid", this.f40009e.f23564id);
            map.put("data", jSONObject.toString());
            if (!C26117w.m106867s(this.f40029y)) {
                map.put("unitid", this.f40029y);
            }
            if (!C26117w.m106867s(this.f40030z)) {
                map.put("cpi", this.f40030z);
            }
            this.f39991A.m45955r(map, C40492a.m164768f3(), this);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: ya */
    public final boolean m45054ya() {
        Course course = this.f40009e;
        return course.isMirror == 1 ? C6932e.m25635q(course.fid) && m45044ea() : m45044ea();
    }

    /* renamed from: za */
    public final void m45055za(final Knowledge chapter) {
        this.f40017m.setVisibility(0);
        this.f39991A.m45947j(this.f40009e.f23564id, chapter.f23564id, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Na */
    public void m44979Na() {
        if (!m45054ya()) {
            return;
        }
        View viewInflate = LayoutInflater.from(getActivity()).inflate(C8207R.layout.pw_course_choose_image, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1, true);
        popupWindow.setBackgroundDrawable(new ColorDrawable(getResources().getColor(C8207R.color.transparent)));
        popupWindow.setOutsideTouchable(false);
        popupWindow.setAnimationStyle(C25727R.style.popup_window);
        viewInflate.findViewById(C8207R.id.viewContainer).setOnClickListener(new ViewOnClickListenerC11663n(popupWindow));
        popupWindow.showAtLocation(this.f40011g, 17, 0, 0);
        C6778g.m24682d().m24684b(popupWindow);
        ((TextView) viewInflate.findViewById(C8207R.id.btnTakePhoto)).setOnClickListener(new ViewOnClickListenerC11664o(popupWindow));
        ((TextView) viewInflate.findViewById(C8207R.id.btnSelectImage)).setOnClickListener(new ViewOnClickListenerC11665p(popupWindow));
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(C8207R.id.llPreview);
        if (C26117w.m106865q(this.f40009e.imageurl)) {
            linearLayout.setVisibility(8);
        } else {
            linearLayout.setVisibility(0);
            ((TextView) linearLayout.findViewById(C8207R.id.btnPreview)).setOnClickListener(new ViewOnClickListenerC11666q(popupWindow));
        }
        linearLayout.setVisibility(8);
        ((TextView) viewInflate.findViewById(C8207R.id.btnCancel)).setOnClickListener(new ViewOnClickListenerC11667r(popupWindow));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Oa */
    public void m44981Oa() {
        if (!m45054ya()) {
            return;
        }
        String string = getString(C8207R.string.course_chapter_add_unit_title);
        String string2 = getString(C8207R.string.course_chapter_inport);
        String string3 = getString(C8207R.string.course_chapter_export);
        String string4 = getString(C8207R.string.course_chapter_sort);
        String string5 = getString(C8207R.string.course_chapter_setting);
        ArrayList arrayList = new ArrayList();
        if (this.f40009e.isMirror != 1) {
            arrayList.add(string2);
            arrayList.add(string3);
        }
        arrayList.add(string4);
        arrayList.add(string5);
        CToolbar cToolbar = this.f40014j;
        cToolbar.m31338d(cToolbar.getRightAction(), arrayList, new C11658i(string, string2, string3, string4, string5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Qa */
    public void m44985Qa() {
        AlbumSelector.m27593c().m27601d(2).m27604g(1).m27605h(true).m27603f(new ArrayList()).m27606i(AlbumSelector.UriMode.MEDIA).m27610m(this, 35201);
    }

    /* renamed from: Ya */
    private void m44997Ya(Uri imagePath) {
        m45001da(getContext(), imagePath).observe(this, new Observer() { // from class: com.chaoxing.mobile.course.ui.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CourseChapterListFragment.m45003j9(this.f40650a, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ha */
    public void m45002ha() {
        C12265d.m47318b().m47322e("course", this.f40009e);
        Intent intent = new Intent(getContext(), (Class<?>) KnowLedgeSearchActivity.class);
        intent.putExtra("from", 0);
        intent.putExtra(C0164d.f693a, 29);
        startActivityForResult(intent, f39983V);
    }

    /* renamed from: j9 */
    public static /* synthetic */ void m45003j9(CourseChapterListFragment courseChapterListFragment, String str) {
        courseChapterListFragment.getClass();
        try {
            MultipartBody.Builder type = new MultipartBody.Builder().setType(MultipartBody.FORM);
            type.addFormDataPart("courseId", courseChapterListFragment.f40009e.f23564id);
            type.addFormDataPart("knowledgeId", courseChapterListFragment.f40009e.f23564id);
            File file = new File(str);
            type.addFormDataPart("file", file.getName(), new C10816k(file, courseChapterListFragment.new C11670u()));
            courseChapterListFragment.f39991A.m45956s(type.build(), courseChapterListFragment);
            courseChapterListFragment.f40014j.getRightAction().setEnabled(false);
            courseChapterListFragment.f40017m.setVisibility(0);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: na */
    public void m45010na(int position, Knowledge chapter) {
        if (chapter.isExpanded()) {
            m45008ma(position, chapter);
        } else {
            m45004ja(position, chapter);
        }
    }

    /* renamed from: Ra */
    public final void m45038Ra() {
        try {
            this.f40028x.setOnOptionListener(new C11650c0(ClassCastScreenManager.m101093h()));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: Ua */
    public final void m45040Ua(Knowledge knowledge) {
        C12265d.m47318b().m47322e("course", this.f40009e);
        C12265d.m47318b().m47322e("clazz", this.f40010f);
        Intent intent = new Intent(getActivity(), (Class<?>) TeacherCourseKnowledgeEditorActivity.class);
        if (knowledge != null && knowledge.layer == 1) {
            intent.putExtra("sortMode", 1);
        } else {
            intent.putExtra("sortMode", 0);
        }
        getActivity().startActivityForResult(intent, f39987Z);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        if (getActivity() instanceof InterfaceC8100a) {
            ((InterfaceC8100a) getActivity()).addMessageReceiver(this.f40008R);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        this.f40011g = inflater.inflate(C8207R.layout.course_chapter_list_fragment, (ViewGroup) null);
        this.f39991A = (CourseChapterListViewModel) new ViewModelProvider(this).get(CourseChapterListViewModel.class);
        this.f40029y = getArguments().getString("unitId");
        this.f40026v = (CourseAuthority) getArguments().getParcelable("authority");
        this.f40009e = (Course) C12265d.m47318b().m47320c("course");
        this.f40010f = (Clazz) C12265d.m47318b().m47320c("clazz");
        Course course = this.f40009e;
        if (course == null) {
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        if (this.f40026v == null) {
            this.f39991A.m45951n(this, course);
        }
        m44992Va();
        ClassCastScreenManager.m101093h().m101097B(this.f40009e.f23564id, 1);
        this.f40030z = C37768e.m155323q(getActivity()).m155333p(AccountManager.m97946E().m97969F().getUid(), this.f40009e.f23564id);
        initView(this.f40011g);
        View view = this.f40011g;
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        ClassCastScreenManager.m101093h().m101097B(this.f40009e.f23564id, 0);
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        if ((getActivity() instanceof InterfaceC8100a) && this.f40008R != null) {
            ((InterfaceC8100a) getActivity()).removeMessageReceiver(this.f40008R);
        }
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        m45013pa();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }
}
