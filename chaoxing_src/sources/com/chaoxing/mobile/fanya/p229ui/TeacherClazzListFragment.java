package com.chaoxing.mobile.fanya.p229ui;

import am.C0164d;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Paint;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.common.utils.CommonUtils;
import com.android.common.utils.StringUtils;
import com.chaoxing.aicore.coze.CozeCourse;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.C5993c;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.PPTActiveController;
import com.chaoxing.fanya.aphone.C6934g;
import com.chaoxing.fanya.aphone.p212ui.course.ClazzSearchActivity;
import com.chaoxing.fanya.aphone.p212ui.course.CourseArgs;
import com.chaoxing.fanya.aphone.p212ui.course.TeacherCourseDataActivity;
import com.chaoxing.fanya.aphone.p212ui.course.TeacherCourseKnowledgeActivity;
import com.chaoxing.fanya.aphone.view.DialogC7400c;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.CourseSetting;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.clouddisk.CloudVideoObject;
import com.chaoxing.mobile.clouddisk.bean.CloudMediaResponse;
import com.chaoxing.mobile.course.C11516a;
import com.chaoxing.mobile.course.bean.CozeAuth;
import com.chaoxing.mobile.course.p225ui.ClazzSortActivity;
import com.chaoxing.mobile.course.p225ui.CourseManageActivity;
import com.chaoxing.mobile.course.persistence.C11559b;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.fanya.CourseAuthority;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
import com.chaoxing.mobile.fanya.model.HeaderItem;
import com.chaoxing.mobile.fanya.p229ui.C13195l1;
import com.chaoxing.mobile.fanya.p229ui.CurriculumTipsFooter;
import com.chaoxing.mobile.fanya.persistence.C12315i;
import com.chaoxing.mobile.fanya.view.TeacherClazzListHeader;
import com.chaoxing.mobile.fanya.viewmodel.TeacherCourseModel;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.notify.p239ui.NoticeListFragment;
import com.chaoxing.mobile.recent.C20742j;
import com.chaoxing.mobile.resource.C21097f;
import com.chaoxing.mobile.resource.CourseQrCode;
import com.chaoxing.mobile.resource.p246ui.ResourceSelectorFragment;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.mobile.study.util.C22674c;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.mobile.widget.StiffSearchBar;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.chaoxing.study.screencast.ClassCastScreenManager;
import com.chaoxing.study.screencast.InterfaceC24744a;
import com.chaoxing.study.screencast.InterfaceC24745b;
import com.chaoxing.videoplayer.C24946R;
import com.chaoxing.videoplayer.model.ClarityItem;
import com.chaoxing.videoplayer.model.VideoAddress;
import com.chaoxing.videoplayer.model.VideoItem;
import com.chaoxing.videoplayer.simple.ExtendPlayerActivity;
import com.chaoxing.webkit.WebLink;
import com.fanzhou.C25727R;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.analytics.MobclickAgent;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import cu.C32300a;
import cu.InterfaceC32301b;
import de.C32518b;
import ie.C33960f;
import ie.C33964j;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import jm.C35163c;
import kg.C35310a;
import m30.C37624f;
import m30.C37625g;
import m30.C37627i;
import m30.InterfaceC37621c;
import m30.InterfaceC37622d;
import m30.InterfaceC37623e;
import m30.InterfaceC37626h;
import mh.C37747a;
import mh.C37748b;
import ml.C37771h;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;
import p678j9.C35109t;
import p684jg.C35143b;
import p684jg.InterfaceC35144c;
import p983ub.C40492a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TeacherClazzListFragment extends BaseFragment implements View.OnClickListener {

    /* renamed from: N */
    public static final int f44896N = 1;

    /* renamed from: O */
    public static final int f44897O = 33027;

    /* renamed from: P */
    public static final int f44898P = 33028;

    /* renamed from: Q */
    public static final int f44899Q = 33031;

    /* renamed from: B */
    public DialogC7400c f44901B;

    /* renamed from: L */
    public String f44911L;

    /* renamed from: e */
    public CToolbar f44913e;

    /* renamed from: f */
    public SwipeRecyclerView f44914f;

    /* renamed from: g */
    public View f44915g;

    /* renamed from: h */
    public TextView f44916h;

    /* renamed from: i */
    public View f44917i;

    /* renamed from: j */
    public TextView f44918j;

    /* renamed from: k */
    public TextView f44919k;

    /* renamed from: l */
    public TeacherClazzListHeader f44920l;

    /* renamed from: m */
    public StiffSearchBar f44921m;

    /* renamed from: n */
    public C11516a f44922n;

    /* renamed from: o */
    public TextView f44923o;

    /* renamed from: p */
    public Course f44924p;

    /* renamed from: q */
    public int f44925q;

    /* renamed from: r */
    public C13195l1 f44926r;

    /* renamed from: t */
    public TeacherCourseModel f44928t;

    /* renamed from: u */
    public CourseAuthority f44929u;

    /* renamed from: y */
    public ChatCourseInfo f44933y;

    /* renamed from: z */
    public CurriculumTipsFooter f44934z;

    /* renamed from: s */
    public List<Clazz> f44927s = new ArrayList();

    /* renamed from: v */
    public boolean f44930v = false;

    /* renamed from: w */
    public int f44931w = -1;

    /* renamed from: x */
    public List<C35310a> f44932x = new ArrayList();

    /* renamed from: A */
    public C13195l1.e f44900A = new C13070a0();

    /* renamed from: C */
    public TeacherClazzListHeader.InterfaceC13254d f44902C = new C13072b0();

    /* renamed from: D */
    public InterfaceC37621c f44903D = new C13071b();

    /* renamed from: E */
    public InterfaceC37622d f44904E = new C13073c();

    /* renamed from: F */
    public InterfaceC37623e f44905F = new C13075d();

    /* renamed from: G */
    public InterfaceC37626h f44906G = new C13081h();

    /* renamed from: H */
    public Paint f44907H = new Paint();

    /* renamed from: I */
    public Observer<Result> f44908I = new C13089p();

    /* renamed from: J */
    public View.OnClickListener f44909J = new ViewOnClickListenerC13090q();

    /* renamed from: K */
    public CToolbar.InterfaceC8173c f44910K = new C13092s();

    /* renamed from: M */
    public InterfaceC24745b f44912M = new C13096w();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClazzListFragment$a */
    public class C13069a implements InterfaceC22118e {

        /* renamed from: a */
        public final /* synthetic */ int f44935a;

        public C13069a(final int val$position) {
            this.f44935a = val$position;
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            TeacherClazzListFragment.this.m50464ia(this.f44935a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClazzListFragment$a0 */
    public class C13070a0 implements C13195l1.e {
        public C13070a0() {
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.C13195l1.e
        /* renamed from: a */
        public void mo50518a(Clazz clazz) {
            TeacherClazzListFragment.this.m50420Fa(clazz);
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.C13195l1.e
        /* renamed from: b */
        public boolean mo50519b() {
            if (TeacherClazzListFragment.this.f44924p != null) {
                return TeacherClazzListFragment.this.m50493ya();
            }
            return false;
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.C13195l1.e
        /* renamed from: c */
        public void mo50520c(Clazz clazz) {
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.C13195l1.e
        /* renamed from: d */
        public void mo50521d(Clazz clazz) {
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.C13195l1.e
        /* renamed from: e */
        public void mo50522e(Clazz clazz) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClazzListFragment$b */
    public class C13071b implements InterfaceC37621c {
        public C13071b() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View itemView, int position) {
            Clazz clazz = (Clazz) TeacherClazzListFragment.this.f44927s.get(position);
            C35163c.m139580H();
            TeacherClazzListFragment.this.m50497Ea(clazz, TeacherClazzListFragment.f44897O);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClazzListFragment$b0 */
    public class C13072b0 implements TeacherClazzListHeader.InterfaceC13254d {
        public C13072b0() {
        }

        @Override // com.chaoxing.mobile.fanya.view.TeacherClazzListHeader.InterfaceC13254d
        /* renamed from: a */
        public void mo50523a() {
            TeacherClazzListFragment.this.m50509fa();
        }

        @Override // com.chaoxing.mobile.fanya.view.TeacherClazzListHeader.InterfaceC13254d
        /* renamed from: b */
        public void mo50524b() {
            TeacherClazzListFragment.this.m50470ka();
        }

        @Override // com.chaoxing.mobile.fanya.view.TeacherClazzListHeader.InterfaceC13254d
        /* renamed from: c */
        public void mo50525c() {
            TeacherClazzListFragment.this.m50451Ya();
        }

        @Override // com.chaoxing.mobile.fanya.view.TeacherClazzListHeader.InterfaceC13254d
        /* renamed from: d */
        public void mo50526d(HeaderItem item) throws Resources.NotFoundException {
            TeacherClazzListFragment.this.m50436Pa(item);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClazzListFragment$c */
    public class C13073c implements InterfaceC37622d {
        public C13073c() {
        }

        @Override // m30.InterfaceC37622d
        /* renamed from: m */
        public void mo23858m(View view, int adapterPosition) {
            if (TeacherClazzListFragment.this.f44924p == null || TeacherClazzListFragment.this.f44924p.role != 1) {
                return;
            }
            TeacherClazzListFragment.this.m50422Ga();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClazzListFragment$c0 */
    public class C13074c0 implements Observer<CloudMediaResponse> {
        public C13074c0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CloudMediaResponse cloudMediaResponse) {
            String hd2;
            if (cloudMediaResponse != null) {
                CloudVideoObject data = cloudMediaResponse.getData();
                Intent intent = new Intent(TeacherClazzListFragment.this.getContext(), (Class<?>) ExtendPlayerActivity.class);
                if (data != null) {
                    hd2 = data.getHd();
                    if (C26117w.m106867s(hd2)) {
                        hd2 = data.getSd();
                    }
                } else {
                    hd2 = "";
                }
                if (C26117w.m106867s(hd2)) {
                    C6518a.m23606k(TeacherClazzListFragment.this.getContext(), "获取视频播放地址出错！").m23623s();
                    return;
                }
                TeacherClazzListFragment teacherClazzListFragment = TeacherClazzListFragment.this;
                VideoItem videoItemM50462ha = teacherClazzListFragment.m50462ha(hd2, teacherClazzListFragment.f44924p.objectid);
                Bundle bundle = new Bundle();
                bundle.putParcelable("videoItem", videoItemM50462ha);
                bundle.putBoolean("videoCompleteExist", true);
                intent.putExtras(bundle);
                TeacherClazzListFragment.this.startActivity(intent);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClazzListFragment$d */
    public class C13075d implements InterfaceC37623e {
        public C13075d() {
        }

        @Override // m30.InterfaceC37623e
        /* renamed from: a7 */
        public void mo23861a7(C37625g menuBridge, int position) {
            if (!CommonUtils.isFastClick()) {
                Clazz clazz = (Clazz) TeacherClazzListFragment.this.f44927s.get(position);
                int iM154651c = menuBridge.m154651c();
                menuBridge.m154649a();
                String str = ((C35310a) TeacherClazzListFragment.this.f44932x.get(iM154651c)).f133330a;
                if (C26117w.m106852d(TeacherClazzListFragment.this.getResources().getString(C8207R.string.clazz_option_sort), str)) {
                    TeacherClazzListFragment.this.m50422Ga();
                } else if (C26117w.m106852d(TeacherClazzListFragment.this.getString(C8207R.string.common_rename), str)) {
                    TeacherClazzListFragment.this.m50506bb(clazz);
                } else if (C26117w.m106852d(TeacherClazzListFragment.this.getString(C25727R.string.common_delete), str)) {
                    TeacherClazzListFragment.this.m50463hb(clazz);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClazzListFragment$d0 */
    public class C13076d0 implements Observer<C32518b<Result>> {

        /* renamed from: a */
        public final /* synthetic */ int f44943a;

        public C13076d0(final int val$position) {
            this.f44943a = val$position;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                return;
            }
            if (apiResponse.m132376g()) {
                if (apiResponse.f125855c.getStatus() == 1) {
                    TeacherClazzListFragment.this.m50502Na(this.f44943a);
                    return;
                } else {
                    C6518a.m23606k(TeacherClazzListFragment.this.getActivity(), apiResponse.f125855c.getMessage()).m23623s();
                    return;
                }
            }
            apiResponse.m132373d();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClazzListFragment$e */
    public class DialogInterfaceOnClickListenerC13077e implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Clazz f44945a;

        public DialogInterfaceOnClickListenerC13077e(final Clazz val$clazz) {
            this.f44945a = val$clazz;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            TeacherClazzListFragment.this.m50467ja(this.f44945a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClazzListFragment$e0 */
    public class C13078e0 implements SensorEventListener {
        public C13078e0() {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent event) {
            if (event.sensor.getType() == 1) {
                float[] fArr = event.values;
                float f11 = fArr[0];
                float f12 = fArr[1];
                float f13 = fArr[2];
                if ((Math.abs(f11) > 17.0f || Math.abs(f12) > 17.0f || Math.abs(f13) > 17.0f) && !TeacherClazzListFragment.this.f44922n.m44207j()) {
                    TeacherClazzListFragment.this.f44922n.m44209l(TeacherClazzListFragment.this.requireActivity());
                }
            }
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int accuracy) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClazzListFragment$f */
    public class C13079f implements Observer<C32518b<CourseBaseResponse>> {
        public C13079f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseBaseResponse> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    CourseBaseResponse courseBaseResponse = apiResponse.f125855c;
                    if (courseBaseResponse != null) {
                        CourseBaseResponse courseBaseResponse2 = courseBaseResponse;
                        if (courseBaseResponse2.isStatus()) {
                            C6518a.m23606k(TeacherClazzListFragment.this.getActivity(), TeacherClazzListFragment.this.getResources().getString(C8207R.string.teacher_course_delete_clazz)).m23623s();
                            C21097f.m83252H().m83271K(TeacherClazzListFragment.this.getContext(), TeacherClazzListFragment.this);
                            TeacherClazzListFragment.this.m50514na();
                            return;
                        }
                        C6518a.m23606k(TeacherClazzListFragment.this.getContext(), courseBaseResponse2.getMsg()).m23623s();
                        return;
                    }
                    return;
                }
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClazzListFragment$g */
    public class C13080g implements InterfaceC22118e {

        /* renamed from: a */
        public final /* synthetic */ Clazz f44949a;

        public C13080g(final Clazz val$clazz) {
            this.f44949a = val$clazz;
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            TeacherClazzListFragment.this.m50467ja(this.f44949a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClazzListFragment$h */
    public class C13081h implements InterfaceC37626h {
        public C13081h() {
        }

        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public void mo23860a(C37624f swipeLeftMenu, C37624f swipeRightMenu, int position) {
            for (C35310a c35310a : TeacherClazzListFragment.this.f44932x) {
                TeacherClazzListFragment teacherClazzListFragment = TeacherClazzListFragment.this;
                swipeRightMenu.m154641a(teacherClazzListFragment.m50480ra(c35310a.f133330a, teacherClazzListFragment.getResources().getColor(c35310a.f133331b)));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClazzListFragment$i */
    public class C13082i implements Observer<CourseAuthority> {
        public C13082i() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CourseAuthority courseAuthority) {
            TeacherClazzListFragment.this.f44929u = courseAuthority;
            TeacherClazzListFragment.this.m50489wa();
            TeacherClazzListFragment.this.m50491xa();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClazzListFragment$j */
    public class C13083j implements InterfaceC22118e {
        public C13083j() {
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            TeacherClazzListFragment.this.m50473ma();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClazzListFragment$k */
    public class C13084k implements Observer<C35109t<CourseBaseResponse<CozeAuth>>> {
        public C13084k() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C35109t<CourseBaseResponse<CozeAuth>> response) {
            if (response.isSuccessful() && response.m139286g().isStatus() && response.m139286g().getData() != null) {
                if (response.m139286g().getData().isShowAiAssistant()) {
                    TeacherClazzListFragment.this.f44913e.getRightAction().setVisibility(0);
                } else {
                    TeacherClazzListFragment.this.f44913e.getRightAction().setVisibility(8);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClazzListFragment$l */
    public class C13085l implements Observer<Result<Course>> {

        /* renamed from: a */
        public final /* synthetic */ String f44955a;

        public C13085l(final String val$personId) {
            this.f44955a = val$personId;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Result<Course> courseApiResponse) {
            try {
                TeacherClazzListFragment.this.f44917i.setVisibility(8);
                if (courseApiResponse == null || courseApiResponse.getStatus() != 1) {
                    TeacherClazzListFragment.this.f44917i.setVisibility(8);
                    C6518a.m23606k(TeacherClazzListFragment.this.getContext(), courseApiResponse == null ? "获取课程信息出错！" : courseApiResponse.getMessage()).m23623s();
                    return;
                }
                if (new JSONObject(courseApiResponse.getRawData()).has("error")) {
                    return;
                }
                Course data = courseApiResponse.getData();
                if (data == null) {
                    C6518a.m23606k(TeacherClazzListFragment.this.getContext(), TeacherClazzListFragment.this.getResources().getString(C8207R.string.course_already_delete)).m23623s();
                    C37771h.m155367z(TeacherClazzListFragment.this.getContext()).m155382l(AccountManager.m97946E().m97969F().getUid(), "100000002", "tea_" + TeacherClazzListFragment.this.f44924p.f23564id);
                    C20742j.m82062g().m82063e("100000002", "tea_" + TeacherClazzListFragment.this.f44924p.f23564id);
                    TeacherClazzListFragment.this.getActivity().finish();
                    return;
                }
                data.isMirror = TeacherClazzListFragment.this.f44924p.isMirror;
                data.fid = TeacherClazzListFragment.this.f44924p.fid;
                TeacherClazzListFragment.this.f44924p = data;
                C11559b.m44301l(TeacherClazzListFragment.this.getContext()).m44310o(data);
                TeacherClazzListFragment.this.m50512kb(this.f44955a);
                if (data.role != 4) {
                    TeacherClazzListFragment.this.m50455ab();
                    return;
                }
                TeacherClazzListFragment.this.f44918j.setVisibility(0);
                TeacherClazzListFragment.this.f44918j.setText(TeacherClazzListFragment.this.getResources().getString(C8207R.string.course_delete_no_authority));
                TeacherClazzListFragment.this.f44913e.getRightAction2().setVisibility(8);
                C37771h.m155367z(TeacherClazzListFragment.this.getContext()).m155382l(AccountManager.m97946E().m97969F().getUid(), "100000002", "tea_" + data.f23564id);
                C20742j.m82062g().m82063e("100000002", "tea_" + data.f23564id);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClazzListFragment$m */
    public class C13086m implements Observer<Result<Course>> {
        public C13086m() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Result<Course> courseResult) {
            TeacherClazzListFragment.this.f44917i.setVisibility(8);
            if (courseResult == null || courseResult.getStatus() != 1) {
                return;
            }
            Course data = courseResult.getData();
            if (data != null) {
                TeacherClazzListFragment.this.m50507cb(data);
            } else {
                TeacherClazzListFragment.this.f44930v = false;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClazzListFragment$n */
    public class C13087n implements InterfaceC22118e {
        public C13087n() {
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            TeacherClazzListFragment.this.m50514na();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClazzListFragment$o */
    public class DialogInterfaceOnClickListenerC13088o implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC13088o() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            try {
                String coursename = C26117w.m106865q(TeacherClazzListFragment.this.f44933y.getCoursename()) ? "" : TeacherClazzListFragment.this.f44933y.getCoursename();
                TeacherCourseModel teacherCourseModel = TeacherClazzListFragment.this.f44928t;
                TeacherClazzListFragment teacherClazzListFragment = TeacherClazzListFragment.this;
                teacherCourseModel.m51107c(teacherClazzListFragment, teacherClazzListFragment.f44924p, TeacherClazzListFragment.this.f44933y.getChatid(), coursename);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClazzListFragment$p */
    public class C13089p implements Observer<Result> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClazzListFragment$p$a */
        public class a implements Observer<C32518b<String>> {
            public a() {
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(@Nullable C32518b<String> response) {
                if (response == null || !response.m132376g()) {
                    return;
                }
                TeacherClazzListFragment.this.m50514na();
            }
        }

        public C13089p() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Result result) {
            if (result == null || result.getStatus() != 1) {
                return;
            }
            C21097f.m83252H().m83271K(TeacherClazzListFragment.this.getContext(), TeacherClazzListFragment.this);
            Clazz clazz = (Clazz) result.getData();
            clazz.chatid = TeacherClazzListFragment.this.f44933y.getChatid();
            clazz.name = TeacherClazzListFragment.this.f44933y.getClazzName();
            C6518a.m23606k(TeacherClazzListFragment.this.getContext(), C33960f.m137127c(result.getMessage()) ? TeacherClazzListFragment.this.getContext().getString(C8207R.string.clazz_chat_associate_course_success) : result.getMessage()).m23623s();
            C12315i.m47565A().m47591P(TeacherClazzListFragment.this.f44924p.f23564id, clazz.chatid, clazz.f23564id).observe(TeacherClazzListFragment.this, new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClazzListFragment$q */
    public class ViewOnClickListenerC13090q implements View.OnClickListener {
        public ViewOnClickListenerC13090q() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.tv_no_clazz_message) {
                TeacherClazzListFragment.this.m50509fa();
            } else if (id2 == C8207R.id.ll_screen_cast) {
                if (TeacherClazzListFragment.this.f44931w == 1) {
                    TeacherClazzListFragment.this.m50461fb();
                } else if (!CommonUtils.isFastClick(300L)) {
                    TeacherClazzListFragment.this.m50482sa(false);
                } else {
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClazzListFragment$r */
    public class DialogInterfaceOnClickListenerC13091r implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC13091r() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            TeacherClazzListFragment.this.m50482sa(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClazzListFragment$s */
    public class C13092s implements CToolbar.InterfaceC8173c {
        public C13092s() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == TeacherClazzListFragment.this.f44913e.getLeftAction()) {
                TeacherClazzListFragment.this.getActivity().onBackPressed();
                return;
            }
            if (view == TeacherClazzListFragment.this.f44913e.getRightAction2()) {
                C35163c.m139649z();
                TeacherClazzListFragment.this.m50498Ia();
            } else if (view == TeacherClazzListFragment.this.f44913e.getRightAction()) {
                TeacherClazzListFragment.this.m50431Ma();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClazzListFragment$t */
    public class C13093t implements Observer<List<Clazz>> {
        public C13093t() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Clazz> clazzes) {
            TeacherClazzListFragment.this.f44927s.clear();
            TeacherClazzListFragment.this.f44927s.addAll(clazzes);
            if (TeacherClazzListFragment.this.f44927s.isEmpty()) {
                TeacherClazzListFragment.this.f44918j.setText(TeacherClazzListFragment.this.getResources().getString(C25727R.string.common_no_search_result));
                TeacherClazzListFragment.this.f44918j.setVisibility(0);
                TeacherClazzListFragment.this.f44918j.setTextSize(17.0f);
                TeacherClazzListFragment.this.f44918j.setTextColor(TeacherClazzListFragment.this.getResources().getColor(C8207R.color.gray_999999));
            } else {
                TeacherClazzListFragment.this.f44918j.setVisibility(8);
            }
            TeacherClazzListFragment.this.f44926r.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClazzListFragment$u */
    public class C13094u implements InterfaceC24744a {

        /* renamed from: a */
        public final /* synthetic */ boolean f44966a;

        @Override // com.chaoxing.study.screencast.InterfaceC24744a
        /* renamed from: a */
        public void mo33693a(int controlStatus) {
            if (controlStatus != 2) {
                TeacherClazzListFragment.this.f44931w = controlStatus;
            } else if (!this.f44966a) {
                TeacherClazzListFragment.this.m50441Sa();
            }
            TeacherClazzListFragment.this.m50453Za();
        }

        public C13094u(final boolean val$checkStatus) {
            this.f44966a = val$checkStatus;
        }

        @Override // com.chaoxing.study.screencast.InterfaceC24744a
        /* renamed from: f */
        public void mo33694f() {
            TeacherClazzListFragment.this.f44916h.setEnabled(false);
            TeacherClazzListFragment.this.f44916h.setClickable(false);
        }

        @Override // com.chaoxing.study.screencast.InterfaceC24744a
        public void onError(String s11) {
            TeacherClazzListFragment.this.f44916h.setEnabled(true);
            TeacherClazzListFragment.this.f44916h.setClickable(true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClazzListFragment$v */
    public class C13095v implements InterfaceC22118e {
        public C13095v() {
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            TeacherClazzListFragment.this.m50515pa();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClazzListFragment$w */
    public class C13096w implements InterfaceC24745b {
        public C13096w() {
        }

        @Override // com.chaoxing.study.screencast.InterfaceC24745b
        /* renamed from: a */
        public void mo25595a(int state) {
            TeacherClazzListFragment.this.f44931w = state;
            TeacherClazzListFragment.this.m50453Za();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClazzListFragment$x */
    public class C13097x extends ClickableSpan {
        public C13097x() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            TeacherClazzListFragment.this.m50505Wa();
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            ds2.setColor(-16737793);
            ds2.setUnderlineText(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClazzListFragment$y */
    public class C13098y implements CurriculumTipsFooter.InterfaceC12817b {
        public C13098y() {
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.CurriculumTipsFooter.InterfaceC12817b
        /* renamed from: a */
        public void mo49580a() {
            TeacherClazzListFragment.this.m50505Wa();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClazzListFragment$z */
    public class C13099z extends RecyclerView.OnScrollListener {
        public C13099z() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            super.onScrollStateChanged(recyclerView, newState);
            TeacherClazzListFragment.this.m50414Ba();
        }
    }

    /* renamed from: ta */
    private String m50484ta(String courseid, String clazzid, String cpi, String ut2, String t11) {
        return C33964j.m137169c(String.format("courseid=%s&clazzid=%s&cpi=%s&ut=%s&t=%s%s", courseid, clazzid, cpi, ut2, t11, InterfaceC35144c.f132714f));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void refreshCreateClazz(C37748b event) {
        if (event.m155280a() == null) {
            return;
        }
        m50514na();
    }

    /* renamed from: Aa */
    private void m50412Aa() {
        TeacherCourseModel teacherCourseModel = this.f44928t;
        Course course = this.f44924p;
        teacherCourseModel.m51117m(course.f23564id, course.isMirror, course.fid, m50513la());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ba */
    public void m50414Ba() {
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f44914f.getLayoutManager();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        int itemCount = this.f44914f.getOriginAdapter().getItemCount();
        int i11 = iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition;
        if (itemCount <= 4 || itemCount <= i11 || iFindLastVisibleItemPosition < -1) {
            this.f44934z.m49577b();
            this.f44923o.setVisibility(0);
        } else {
            this.f44934z.m49578c();
            this.f44923o.setVisibility(8);
        }
    }

    /* renamed from: Da */
    private void m50417Da() {
        Intent intent = new Intent(getActivity(), (Class<?>) TeacherCourseKnowledgeActivity.class);
        C12265d.m47318b().m47322e("course", this.f44924p);
        intent.putExtra("authority", this.f44929u);
        intent.putExtra("role", this.f44924p.role);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Fa */
    public void m50420Fa(final Clazz clazz) {
        this.f44928t.m51118n(clazz, this.f44924p.f23564id).observe(this, new Observer() { // from class: com.chaoxing.mobile.fanya.ui.m1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TeacherClazzListFragment.m50466j9(this.f45252a, clazz, (C32518b) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ga */
    public void m50422Ga() {
        Intent intent = new Intent(getActivity(), (Class<?>) ClazzSortActivity.class);
        intent.putExtra("courseid", this.f44924p.f23564id);
        startActivityForResult(intent, f44899Q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ma */
    public void m50431Ma() {
        CozeCourse cozeCourse = new CozeCourse();
        cozeCourse.setCourseId(this.f44924p.f23564id);
        cozeCourse.setCourseName(this.f44924p.name);
        cozeCourse.setTeacher(true);
        cozeCourse.setPersonId(this.f44924p.personid);
        cozeCourse.setUnitId(this.f44924p.belongschoolid);
        ArrayList<Clazz> arrayList = this.f44924p.clazzList;
        if (arrayList != null && !arrayList.isEmpty()) {
            cozeCourse.setClazzId(this.f44924p.clazzList.get(0).f23564id);
        }
        C5993c.m20589c().m20594g(getActivity(), cozeCourse);
    }

    /* renamed from: Ta */
    private void m50443Ta() {
        ArrayList<Clazz> arrayList = this.f44924p.clazzList;
        if (arrayList == null || arrayList.isEmpty()) {
            C6518a.m23606k(getActivity(), "请先新建班级").m23623s();
        } else {
            m50510ga();
        }
    }

    /* renamed from: Xa */
    private void m50449Xa() {
        Intent intent = new Intent(getActivity(), (Class<?>) TeacherCourseDataActivity.class);
        CourseArgs courseArgs = new CourseArgs();
        courseArgs.setCourseId(this.f44924p.f23564id);
        courseArgs.setMappingCourse(this.f44924p.mappingcourseid);
        courseArgs.setCourseName(this.f44924p.name);
        courseArgs.setPersonId(this.f44924p.personid);
        courseArgs.setIsMirror(this.f44924p.isMirror);
        courseArgs.setBusiness(this.f44924p.isMirror == 1);
        courseArgs.setFid(this.f44924p.fid);
        courseArgs.setBelongschoolid(this.f44924p.belongschoolid);
        courseArgs.setCourseAuthority(this.f44929u);
        intent.putExtra("courseArgs", courseArgs);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ya */
    public void m50451Ya() {
        this.f44928t.m51116l(this.f44924p.objectid).observe(this, new C13074c0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ab */
    public void m50455ab() {
        CourseSetting.Setting setting;
        this.f44913e.getTitleView().setText(this.f44924p.name);
        Course course = this.f44924p;
        CourseSetting courseSetting = course.coursesetting;
        if (courseSetting == null || course.isMirror == 1) {
            this.f44920l.m50957f();
        } else if (courseSetting.getData() != null && !this.f44924p.coursesetting.getData().isEmpty() && (setting = this.f44924p.coursesetting.getData().get(0)) != null) {
            if (setting.getHiddencoursecover() == 1) {
                this.f44920l.m50957f();
            } else {
                this.f44920l.m50963l();
            }
        }
        if (this.f44924p.coursestate == 1) {
            this.f44920l.m50956e();
        } else {
            CourseAuthority courseAuthority = this.f44929u;
            if (courseAuthority == null || courseAuthority.getCourseset() != 0) {
                this.f44920l.m50962k();
            } else {
                this.f44920l.m50956e();
            }
        }
        Course course2 = this.f44924p;
        if (course2 == null || course2.role != 1) {
            this.f44920l.m50959h();
        } else {
            this.f44920l.m50965n();
        }
        this.f44920l.m50960i(ImageUrlBuilder.m98169l(this.f44924p.imageurl).m98180k(C6515e.m23596a(requireActivity()).getWidth()).m98174e((int) C6514d.m23592a(requireActivity(), 202.0f)).m98177h(ImageUrlBuilder.ResizeMode.C).m98171b(), true ^ C26117w.m106865q(this.f44924p.objectid));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: fb */
    public void m50461fb() {
        CustomerDialog customerDialog = new CustomerDialog(getContext());
        customerDialog.m24858C(getResources().getString(C8207R.string.close_ppt)).m24869N(getResources().getString(C8207R.string.screen_cast_status), new DialogInterfaceOnClickListenerC13091r()).m24862G(C25727R.string.dialog_cancel_button, null);
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ha */
    public VideoItem m50462ha(String hdUrl, String objectId) {
        VideoItem videoItem = new VideoItem(objectId);
        VideoAddress videoAddress = new VideoAddress();
        ArrayList arrayList = new ArrayList();
        ClarityItem clarityItem = new ClarityItem();
        clarityItem.setType(ClarityItem.f95263HD);
        clarityItem.setUrl(hdUrl);
        clarityItem.setClarityString(getString(C24946R.string.clarity_HD));
        arrayList.add(clarityItem);
        videoAddress.setCarityList(arrayList);
        videoItem.setAddress(videoAddress);
        videoItem.setName("");
        return videoItem;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: hb */
    public void m50463hb(Clazz clazz) {
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.m24858C(getString(C8207R.string.course_delete_message)).m24867L(C25727R.string.common_delete, new DialogInterfaceOnClickListenerC13077e(clazz)).m24862G(C8207R.string.comment_cancle, null);
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ia */
    public void m50464ia(int position) {
        this.f44928t.m51108d(this.f44924p.f23564id, new C13069a(position), this).observe(this, new C13076d0(position));
    }

    /* renamed from: ib */
    private void m50465ib(CourseQrCode qrCode, Clazz clazz) {
        if (qrCode == null) {
            return;
        }
        if (this.f44901B == null) {
            this.f44901B = new DialogC7400c(getContext());
        }
        this.f44901B.m27486p(qrCode);
        this.f44901B.m27495y(clazz.f23564id);
        this.f44901B.m27494x(clazz.name);
        this.f44901B.m27479A(this.f44924p.name);
        this.f44901B.m27496z(this.f44924p);
        this.f44901B.m27482D(false);
        this.f44901B.show();
    }

    private void initView(View view) {
        CToolbar cToolbar = (CToolbar) view.findViewById(C8207R.id.toolBar);
        this.f44913e = cToolbar;
        AppCompatTextView titleView = cToolbar.getTitleView();
        Course course = this.f44924p;
        titleView.setText(course == null ? "" : course.name);
        this.f44913e.setOnActionClickListener(this.f44910K);
        this.f44913e.getRightAction2().setText(getResources().getString(C8207R.string.course_manage));
        this.f44913e.getRightAction2().setTextColor(getResources().getColor(C8207R.color.chaoxing_blue));
        this.f44913e.getRightAction2().setVisibility(8);
        this.f44913e.getRightAction().setActionIcon(C5947R.drawable.cxai_ic_star_home);
        this.f44913e.getRightAction().setVisibility(8);
        this.f44915g = view.findViewById(C8207R.id.ll_screen_cast);
        this.f44916h = (TextView) view.findViewById(C8207R.id.tv_screen_control);
        this.f44915g.setOnClickListener(this.f44909J);
        View viewFindViewById = view.findViewById(C8207R.id.loading_view);
        this.f44917i = viewFindViewById;
        viewFindViewById.setVisibility(8);
        TextView textView = (TextView) view.findViewById(C8207R.id.tv_delete_tip);
        this.f44918j = textView;
        textView.setVisibility(8);
        this.f44923o = (TextView) view.findViewById(C8207R.id.tv_curriculum_tips);
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) view.findViewById(C8207R.id.rv_clazz);
        this.f44914f = swipeRecyclerView;
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        StiffSearchBar stiffSearchBar = (StiffSearchBar) view.findViewById(C8207R.id.serach_bar_clazz);
        this.f44921m = stiffSearchBar;
        stiffSearchBar.setHint(getContext().getString(C8207R.string.search_clazz));
        this.f44921m.setOnClickListener(this);
        TeacherClazzListHeader teacherClazzListHeader = new TeacherClazzListHeader(getContext());
        this.f44920l = teacherClazzListHeader;
        TextView textView2 = (TextView) teacherClazzListHeader.findViewById(C8207R.id.tv_no_clazz_message);
        this.f44919k = textView2;
        textView2.setVisibility(0);
        CurriculumTipsFooter curriculumTipsFooter = new CurriculumTipsFooter(getContext());
        this.f44934z = curriculumTipsFooter;
        curriculumTipsFooter.setClickListener(new C13098y());
        if (this.f44925q != 1) {
            this.f44921m.setVisibility(0);
            this.f44914f.m131410c(this.f44920l);
            this.f44914f.m131409b(this.f44934z);
            this.f44920l.m50955d();
            this.f44934z.m49577b();
            this.f44913e.setVisibility(0);
            this.f44915g.setVisibility(0);
        } else {
            this.f44921m.setVisibility(8);
            this.f44913e.setVisibility(8);
            this.f44915g.setVisibility(8);
        }
        this.f44914f.addOnScrollListener(new C13099z());
        this.f44920l.setOnItemOperationListener(this.f44902C);
        this.f44926r = new C13195l1(getContext(), this.f44927s);
        this.f44914f.setSwipeMenuCreator(this.f44906G);
        this.f44914f.setOnItemClickListener(this.f44903D);
        this.f44914f.setOnItemLongClickListener(this.f44904E);
        this.f44914f.setOnItemMenuClickListener(this.f44905F);
        this.f44926r.m50822s(this.f44900A);
        this.f44914f.setAdapter(this.f44926r);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ja */
    public void m50467ja(Clazz clazz) {
        this.f44928t.m51109e(this.f44924p, clazz.f23564id, 1, this, new C13080g(clazz)).observe(this, new C13079f());
    }

    /* renamed from: jb */
    private void m50468jb() {
        this.f44928t.m51115k().observe(getViewLifecycleOwner(), this.f44908I);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ka */
    public void m50470ka() {
        Intent intent = new Intent(getContext(), (Class<?>) ClazzSearchActivity.class);
        C12265d.m47318b().m47322e("course", this.f44924p);
        intent.putExtra(C0164d.f693a, 31);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ma */
    public void m50473ma() {
        this.f44928t.m51111g(this.f44924p.f23564id, this, new C13083j()).observe(getViewLifecycleOwner(), new C13082i());
    }

    /* renamed from: oa */
    private void m50476oa() {
        this.f44917i.setVisibility(0);
        Course course = this.f44924p;
        this.f44928t.m51113i(course, this).observe(getViewLifecycleOwner(), new C13085l(course.personid));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ra */
    public C37627i m50480ra(String menu, int backgroundColor) {
        this.f44907H.setTextSize(C6514d.m23595d(getContext(), 16.0f));
        return new C37627i(getContext()).m154664m(backgroundColor).m154670s(menu).m154672u(-1).m154674w(16).m154677z((int) (((int) this.f44907H.measureText(menu)) + C6514d.m23592a(getContext(), 24.0f))).m154666o(-1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: wa */
    public void m50489wa() {
        ArrayList arrayList = new ArrayList();
        HeaderItem headerItem = new HeaderItem(getResources().getString(C8207R.string.course_ppt), C8207R.drawable.course_teacher_ppt);
        HeaderItem headerItem2 = new HeaderItem(getResources().getString(C8207R.string.course_chapter), C8207R.drawable.course_chapter_teacher);
        HeaderItem headerItem3 = new HeaderItem(getResources().getString(C8207R.string.course_teacher_resource), C8207R.drawable.course_resources_teacher);
        HeaderItem headerItem4 = new HeaderItem(getResources().getString(C8207R.string.course_teacher_notice), C8207R.drawable.course_teacher_notice);
        HeaderItem headerItem5 = new HeaderItem(getResources().getString(C8207R.string.course_homework), C8207R.drawable.course_homework_teacher);
        HeaderItem headerItem6 = new HeaderItem(getResources().getString(C8207R.string.course_exam), C8207R.drawable.course_exam_teacher);
        HeaderItem headerItem7 = new HeaderItem(getResources().getString(C8207R.string.course_discuss), C8207R.drawable.course_discuss_teacher);
        HeaderItem headerItem8 = new HeaderItem(getResources().getString(C8207R.string.course_teacher_statistic), C8207R.drawable.course_statistic_teacher);
        HeaderItem headerItem9 = new HeaderItem(getResources().getString(C8207R.string.teacher_course_knowledge_graph), C8207R.drawable.course_statistic_knowledge_graph);
        HeaderItem headerItem10 = new HeaderItem(getResources().getString(C8207R.string.teacher_course_task_engine), C8207R.drawable.teacher_course_task_engine);
        HeaderItem headerItem11 = new HeaderItem(getResources().getString(C8207R.string.teacher_course_task_train), C8207R.drawable.teacher_course_task_trian);
        if (this.f44929u.getAllowedUsePpt() == 1) {
            arrayList.add(headerItem);
        }
        arrayList.add(headerItem2);
        if (this.f44929u.getInformation() == 1) {
            arrayList.add(headerItem3);
        }
        if (this.f44929u.getNotice() == 1) {
            arrayList.add(headerItem4);
        }
        if (this.f44929u.getHomework() == 1) {
            arrayList.add(headerItem5);
        }
        if (this.f44929u.getExamine() == 1) {
            arrayList.add(headerItem6);
        }
        if (this.f44929u.getDiscuss() == 1) {
            arrayList.add(headerItem7);
        }
        if (this.f44929u.getStatistics() == 1) {
            arrayList.add(headerItem8);
        }
        if (this.f44929u.getKnowledgeMap() == 1) {
            arrayList.add(headerItem9);
        }
        if (this.f44929u.getShowTaskEngine() == 1) {
            arrayList.add(headerItem10);
        }
        if (this.f44924p.containsAppInfo(15)) {
            arrayList.add(headerItem11);
        }
        if (this.f44924p.coursestate == 1) {
            this.f44920l.m50956e();
        } else {
            CourseAuthority courseAuthority = this.f44929u;
            if (courseAuthority == null || courseAuthority.getCourseset() != 0) {
                this.f44920l.m50962k();
            } else {
                this.f44920l.m50956e();
            }
        }
        if (this.f44929u.getCourseset() != 1 || this.f44924p.role == 4) {
            this.f44913e.getRightAction2().setVisibility(8);
        } else {
            this.f44913e.getRightAction2().setVisibility(0);
        }
        C13195l1 c13195l1 = this.f44926r;
        if (c13195l1 != null) {
            c13195l1.m50820q(this.f44929u);
        }
        this.f44920l.m50961j();
        this.f44920l.setUp(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: xa */
    public void m50491xa() {
        this.f44932x.clear();
        Course course = this.f44924p;
        if (course != null && course.role == 1) {
            this.f44932x.add(C35310a.m140630a(getResources().getString(C8207R.string.clazz_option_sort), C8207R.color.color_commen_move));
        }
        CourseAuthority courseAuthority = this.f44929u;
        if (courseAuthority != null && courseAuthority.getCourseset() == 1) {
            this.f44932x.add(C35310a.m140630a(getString(C8207R.string.common_rename), C8207R.color.color_commen_stick));
            this.f44932x.add(C35310a.m140630a(getString(C25727R.string.common_delete), C8207R.color.common_delete));
        }
        this.f44926r.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ya */
    public boolean m50493ya() {
        return this.f44924p.charge == 1;
    }

    /* renamed from: za */
    public static TeacherClazzListFragment m50495za() {
        return new TeacherClazzListFragment();
    }

    /* renamed from: Ea */
    public final void m50497Ea(Clazz clazz, int requestCode) {
        Intent intent = new Intent(getActivity(), (Class<?>) ClassTaskActivity.class);
        C12265d.m47318b().m47322e("course", this.f44924p);
        C12265d.m47318b().m47322e("clazz", clazz);
        intent.putExtra("courseAuthority", this.f44929u);
        if (requestCode == -1) {
            startActivity(intent);
        } else {
            startActivityForResult(intent, requestCode);
        }
    }

    /* renamed from: Ia */
    public final void m50498Ia() {
        if (this.f44924p.isMirror == 1) {
            C6934g.m25647g().m25674q(getActivity(), "", 2, String.format(C40492a.m164765f0(), this.f44924p.f23564id));
            return;
        }
        Intent intent = new Intent(getContext(), (Class<?>) CourseManageActivity.class);
        intent.putExtra("authority", this.f44929u);
        C12265d.m47318b().m47322e("course", this.f44924p);
        startActivityForResult(intent, f44898P);
    }

    /* renamed from: Ka */
    public final void m50499Ka() {
        long time = new Date().getTime();
        String strM50484ta = m50484ta(this.f44924p.f23564id, m50516qa(), this.f44924p.personid, "t", time + "");
        C32300a.m131644a().m131646b().mo4595a(getContext(), new WebLink().setUrl(C35143b.m139398w(this.f44924p.f23564id, m50516qa(), this.f44924p.personid, "t", time + "", strM50484ta)).setToolbarType(0));
    }

    /* renamed from: La */
    public final void m50500La() {
        Intent intent = new Intent(getContext(), (Class<?>) ClassPPTActivity.class);
        intent.putExtra(ResourceSelectorFragment.f79081U, ClassPPTFragment.f42943U);
        C12265d.m47318b().m47322e("course", this.f44924p);
        startActivity(intent);
    }

    /* renamed from: N8 */
    public void m50501N8(String keyword) {
        if (this.f44924p == null || C26117w.m106865q(keyword) || C26117w.m106852d(this.f44911L, keyword)) {
            return;
        }
        this.f44911L = keyword;
        this.f44926r.m50823t(keyword);
        this.f44928t.m51119o(this.f44927s, this.f44911L).observe(this, new C13093t());
    }

    /* renamed from: Ra */
    public final void m50503Ra() {
        String str;
        String str2;
        ArrayList<Clazz> arrayList = this.f44924p.clazzList;
        if (arrayList == null || arrayList.isEmpty()) {
            str = "";
            str2 = "";
        } else {
            str = this.f44924p.clazzList.get(0).f23564id;
            str2 = this.f44924p.clazzList.get(0).bbsid;
        }
        Course course = this.f44924p;
        C32300a.m131644a().m131646b().mo4595a(getContext(), new WebLink().setUrl(C35143b.m139388m(course.f23564id, str, course.personid, str2)));
    }

    /* renamed from: bb */
    public final void m50506bb(Clazz clazz) {
        Intent intent = new Intent(getActivity(), (Class<?>) CreateClassActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("courseid", this.f44924p.f23564id);
        bundle.putString("clazzid", clazz.f23564id);
        bundle.putString("clazzname", clazz.name);
        bundle.putString("title", getString(C8207R.string.teacher_class_name));
        intent.putExtras(bundle);
        startActivityForResult(intent, f44899Q);
    }

    /* renamed from: eb */
    public final void m50508eb() {
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.m24858C(String.format(getResources().getString(C8207R.string.chat_associate_clazz), this.f44933y.getCoursename()));
        customerDialog.m24869N(getResources().getString(C8207R.string.associate), new DialogInterfaceOnClickListenerC13088o());
        customerDialog.m24864I(getResources().getString(C8207R.string.cancel), null);
        customerDialog.show();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void editClassName(C13224v0 event) {
        DialogC7400c dialogC7400c = this.f44901B;
        if (dialogC7400c != null && dialogC7400c.isShowing()) {
            String strM50858a = event.m50858a();
            String strM50859b = event.m50859b();
            if (!C26117w.m106867s(strM50859b) && C26117w.m106852d(strM50858a, this.f44901B.m27489s())) {
                this.f44901B.m27494x(strM50859b);
            }
        }
        m50514na();
    }

    /* renamed from: ga */
    public final void m50510ga() {
        Bundle bundle = new Bundle();
        bundle.putString("kw", "");
        C12265d.m47318b().m47322e("course", this.f44924p);
        C8107h.m31046a(getContext(), NoticeListFragment.class, bundle);
    }

    /* renamed from: gb */
    public final void m50511gb() throws Resources.NotFoundException {
        this.f44923o.setVisibility(8);
        String string = getResources().getString(C8207R.string.curriculum_tips);
        String string2 = getResources().getString(C8207R.string.curriculum_tips1);
        SpannableString spannableString = new SpannableString(string + string2);
        spannableString.setSpan(new C13097x(), string.length(), string.length() + string2.length(), 18);
        this.f44923o.setMovementMethod(LinkMovementMethod.getInstance());
        this.f44923o.setHighlightColor(getResources().getColor(R.color.transparent));
        this.f44923o.setText(spannableString);
    }

    /* renamed from: la */
    public final String m50513la() {
        ArrayList<Clazz> arrayList = this.f44924p.clazzList;
        String str = "";
        if (arrayList != null && !arrayList.isEmpty()) {
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                Clazz clazz = arrayList.get(i11);
                str = i11 == arrayList.size() - 1 ? str + clazz.f23564id : str + clazz.f23564id + ",";
            }
        }
        return str;
    }

    /* renamed from: na */
    public final void m50514na() {
        if (this.f44930v) {
            this.f44917i.setVisibility(8);
        } else {
            this.f44917i.setVisibility(0);
        }
        this.f44928t.m51112h(this.f44924p, this, new C13087n()).observe(getViewLifecycleOwner(), new C13086m());
    }

    /* renamed from: pa */
    public final void m50515pa() {
        this.f44928t.m51110f(this.f44924p.f23564id, false, this, new C13095v()).observe(getViewLifecycleOwner(), new C13084k());
    }

    /* renamed from: qa */
    public final String m50516qa() {
        ArrayList<Clazz> arrayList = this.f44924p.clazzList;
        return (arrayList == null || arrayList.isEmpty()) ? "" : this.f44924p.clazzList.get(0).f23564id;
    }

    /* renamed from: ua */
    public final void m50517ua(Course course) {
        if (course.clazzList != null) {
            m50412Aa();
            this.f44927s.clear();
            this.f44927s.addAll(course.clazzList);
            this.f44926r.m50821r(this.f44924p.isMirror);
            this.f44930v = true;
            m50491xa();
            this.f44926r.notifyDataSetChanged();
            m50414Ba();
            if (!this.f44927s.isEmpty()) {
                this.f44919k.setVisibility(8);
                return;
            }
            if (this.f44924p.coursestate == 0) {
                String string = getString(C8207R.string.course_create_class_tag1);
                String string2 = getString(C8207R.string.course_create_class_tag2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string + string2 + getString(C8207R.string.course_create_class_tag3));
                spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099ff")), string.length(), string.length() + string2.length(), 33);
                this.f44919k.setText(spannableStringBuilder);
                this.f44919k.setOnClickListener(this.f44909J);
                this.f44919k.setVisibility(0);
            }
        }
    }

    /* renamed from: Ha */
    private void m50424Ha() {
        C6934g.m25647g().m25674q(getContext(), "已发放", 1, String.format(C40492a.m164674J2(), this.f44924p.f23564id));
    }

    /* renamed from: Ja */
    private void m50427Ja() throws Resources.NotFoundException {
        String str;
        String str2;
        C6934g c6934gM25647g = C6934g.m25647g();
        String string = getResources().getString(C8207R.string.course_statistics);
        ArrayList<Clazz> arrayList = this.f44924p.clazzList;
        String str3 = "";
        if (arrayList == null || arrayList.isEmpty()) {
            str = "";
        } else {
            str = this.f44924p.clazzList.get(0).f23564id;
        }
        if (C33960f.m137137m(this.f44924p.personid)) {
            str3 = this.f44924p.personid;
        }
        if (this.f44924p.isMirror == 1) {
            str2 = String.format(C40492a.m164791k1(), this.f44924p.f23564id, str, str3);
        } else {
            str2 = String.format(C40492a.m164721V1(), this.f44924p.f23564id, str, str3);
        }
        c6934gM25647g.m25672o(getContext(), string, 2, str2, this.f44924p);
    }

    /* renamed from: Oa */
    private void m50434Oa(String bbsid, String classId, int position) {
        if (!C26117w.m106865q(bbsid)) {
            ArrayList<Clazz> arrayList = this.f44924p.clazzList;
            if (arrayList != null && !arrayList.isEmpty()) {
                Context context = getContext();
                Course course = this.f44924p;
                startActivity(C14125v.m54290e(context, null, course.bbsid, null, course, course.role, position, course.clazzList));
                return;
            }
            m50464ia(position);
            return;
        }
        C6518a.m23606k(getActivity(), "课程bbsid不能为空").m23623s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Pa */
    public void m50436Pa(HeaderItem item) throws Resources.NotFoundException {
        String title = item.getTitle();
        if (!C26117w.m106867s(title)) {
            if (C26117w.m106852d(getResources().getString(C8207R.string.course_ppt), title)) {
                m50445Ua();
                C35163c.m139574C0();
                return;
            }
            if (C26117w.m106852d(getResources().getString(C8207R.string.course_chapter), title)) {
                C35163c.m139609f();
                m50417Da();
                return;
            }
            if (C26117w.m106852d(getResources().getString(C8207R.string.course_teacher_resource), title)) {
                C35163c.m139581I();
                m50449Xa();
                return;
            }
            if (C26117w.m106852d(getResources().getString(C8207R.string.course_teacher_notice), title)) {
                C35163c.m139579G();
                m50443Ta();
                return;
            }
            if (C26117w.m106852d(getResources().getString(C8207R.string.course_homework), title)) {
                C35163c.m139586N();
                m50438Qa();
                return;
            }
            if (C26117w.m106852d(getResources().getString(C8207R.string.course_exam), title)) {
                C35163c.m139647y();
                m50424Ha();
                return;
            }
            if (C26117w.m106852d(getResources().getString(C8207R.string.course_discuss), title)) {
                C35163c.m139645x();
                m50434Oa(this.f44924p.bbsid, null, -1);
                return;
            }
            if (C26117w.m106852d(getResources().getString(C8207R.string.course_teacher_statistic), title)) {
                C35163c.m139585M();
                m50427Ja();
                return;
            }
            if (Objects.equals(getResources().getString(C8207R.string.teach_course_ware), title)) {
                m50500La();
                return;
            }
            if (Objects.equals(getResources().getString(C8207R.string.teacher_course_knowledge_graph), title)) {
                m50503Ra();
            } else if (Objects.equals(getResources().getString(C8207R.string.teacher_course_task_engine), title)) {
                m50504Va();
            } else if (Objects.equals(getResources().getString(C8207R.string.teacher_course_task_train), title)) {
                m50499Ka();
            }
        }
    }

    /* renamed from: Qa */
    private void m50438Qa() {
        C6934g.m25647g().m25674q(getActivity(), "", 2, String.format(C40492a.m164682L2(), this.f44924p.f23564id));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Sa */
    public void m50441Sa() {
        if (!isAdded()) {
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m86631C5(this.f44924p.f23564id));
        webViewerParams.setUseClientTool(0);
        webViewerParams.setToolbarType(0);
        Intent intent = new Intent(getContext(), (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: Ua */
    private void m50445Ua() {
        C32300a.m131644a().m131646b().mo4595a(getContext(), new WebLink().setToolbarType(0).setUrl(C35143b.m139383h(this.f44924p.f23564id)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Za */
    public void m50453Za() {
        if (!isAdded()) {
            return;
        }
        if (this.f44931w == 1) {
            this.f44916h.setText(getResources().getString(C8207R.string.mission_control_close));
            this.f44916h.setCompoundDrawablesWithIntrinsicBounds(0, C8207R.drawable.mission_control_close, 0, 0);
            this.f44916h.setTextColor(getResources().getColor(C8207R.color.color_screen_close));
        } else {
            this.f44916h.setText(getResources().getString(C8207R.string.mission_control_open));
            this.f44916h.setCompoundDrawablesWithIntrinsicBounds(0, C8207R.drawable.mission_control_open, 0, 0);
            this.f44916h.setTextColor(getResources().getColor(C8207R.color.chaoxing_blue));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: j9 */
    public static /* synthetic */ void m50466j9(TeacherClazzListFragment teacherClazzListFragment, Clazz clazz, C32518b c32518b) {
        teacherClazzListFragment.getClass();
        if (!c32518b.m132375f()) {
            if (c32518b.m132376g()) {
                T t11 = c32518b.f125855c;
                if (t11 != 0) {
                    teacherClazzListFragment.m50465ib((CourseQrCode) ((DataModel) t11).getData(), clazz);
                    return;
                }
                return;
            }
            c32518b.m132373d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: sa */
    public void m50482sa(boolean checkStatus) {
        ClassCastScreenManager.m101093h().m101122a0(getContext(), "", checkStatus, this.f44931w, new C13094u(checkStatus));
    }

    /* renamed from: va */
    private void m50487va() {
        m50473ma();
        m50476oa();
        m50514na();
    }

    /* renamed from: Ca */
    public final void m50496Ca() {
        C22674c.m90873d(this, "", C35143b.m139379d());
    }

    /* renamed from: Na */
    public final void m50502Na(int position) {
        Context context = getContext();
        Course course = this.f44924p;
        startActivity(C14125v.m54290e(context, null, course.bbsid, null, course, 1, position, course.clazzList));
    }

    /* renamed from: Va */
    public final void m50504Va() {
        if (!isAdded()) {
            return;
        }
        InterfaceC32301b interfaceC32301bM131646b = C32300a.m131644a().m131646b();
        Context context = getContext();
        WebLink webLink = new WebLink();
        Course course = this.f44924p;
        interfaceC32301bM131646b.mo4595a(context, webLink.setUrl(C35143b.m139397v(course.f23564id, course.belongschoolid)));
    }

    /* renamed from: Wa */
    public final void m50505Wa() {
        C32300a.m131644a().m131646b().mo4595a(requireContext(), new WebLink().setUrl(C35143b.m139399x(this.f44924p.f23564id)).setToolbarType(2));
    }

    /* renamed from: cb */
    public final void m50507cb(Course course) {
        m50517ua(course);
        if (this.f44933y != null) {
            ArrayList<Clazz> arrayList = course.clazzList;
            if (arrayList != null && !arrayList.isEmpty()) {
                Iterator<Clazz> it = course.clazzList.iterator();
                while (it.hasNext()) {
                    if (Objects.equals(this.f44933y.getChatid(), it.next().chatid)) {
                        m50517ua(course);
                        return;
                    }
                }
                m50508eb();
                return;
            }
            m50508eb();
        }
    }

    /* renamed from: fa */
    public final void m50509fa() {
        C35163c.m139578F();
        Intent intent = new Intent(getActivity(), (Class<?>) CreateClassActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("courseid", this.f44924p.f23564id);
        bundle.putString("title", getString(C8207R.string.create_class_title));
        intent.putExtras(bundle);
        startActivity(intent);
    }

    /* renamed from: kb */
    public final void m50512kb(String personId) {
        if (!StringUtils.isEmpty(personId) && !"0".equals(personId) && !Objects.equals(this.f44924p.personid, personId) && this.f44924p.isMirror != 1) {
            C21097f.m83252H().m83271K(C8104e.m30969l().m30979m(), getViewLifecycleOwner());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        MobclickAgent.onEvent(getContext(), "openTeacherCourse");
        super.onActivityCreated(savedInstanceState);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 33028) {
            if (resultCode == 0 && data != null) {
                Course course = (Course) C12265d.m47318b().m47320c("course");
                if (course != null) {
                    if (data.getBooleanExtra("deleteCourse", false)) {
                        getActivity().finish();
                    }
                    Course course2 = this.f44924p;
                    course.objectid = course2.objectid;
                    course2.coursesetting = course.coursesetting;
                    course.mappingcourseid = course2.mappingcourseid;
                    this.f44924p = course;
                    m50455ab();
                    return;
                }
                return;
            }
            if (resultCode == -1 && data != null) {
                if (data.getBooleanExtra("deleteCourse", false)) {
                    getActivity().finish();
                    return;
                }
                Course course3 = (Course) C12265d.m47318b().m47320c("course");
                if (course3 != null) {
                    this.f44924p = course3;
                    m50455ab();
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 33027) {
            if (this.f44925q != 1) {
                if (resultCode == 0 && data != null) {
                    Course course4 = (Course) C12265d.m47318b().m47320c("course");
                    if (course4 != null) {
                        if (data.getBooleanExtra("deleteCourse", false)) {
                            getActivity().finish();
                        }
                        Course course5 = this.f44924p;
                        course4.coursesetting = course5.coursesetting;
                        course4.objectid = course5.objectid;
                        course4.mappingcourseid = course5.mappingcourseid;
                        this.f44924p = course4;
                        m50455ab();
                        return;
                    }
                    return;
                }
                if (resultCode == -1 && data != null) {
                    if (data.getBooleanExtra("deleteCourse", false)) {
                        getActivity().finish();
                        return;
                    }
                    return;
                } else {
                    if (resultCode != ClassTaskActivity.f43158P0) {
                        getActivity().finish();
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if (requestCode == 33031) {
            m50514na();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        EventBus.getDefault().register(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.serach_bar_clazz) {
            m50470ka();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) throws Resources.NotFoundException {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_teacher_clazz_list, container, false);
        this.f44928t = (TeacherCourseModel) new ViewModelProvider(this).get(TeacherCourseModel.class);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f44933y = (ChatCourseInfo) arguments.getParcelable("chatCourseInfo");
            this.f44925q = arguments.getInt("from", 0);
        }
        Course course = (Course) C12265d.m47318b().m47320c("course");
        this.f44924p = course;
        if (course == null) {
            if (getActivity() != null) {
                getActivity().finish();
            }
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return viewInflate;
        }
        initView(viewInflate);
        m50511gb();
        m50459db();
        m50515pa();
        m50487va();
        m50468jb();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        EventBus.getDefault().unregister(this);
        ClassCastScreenManager.m101093h().m101118W(this.f44912M);
        PPTActiveController.m25585e().m25589h();
        super.onDestroy();
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        m50482sa(true);
        ClassCastScreenManager.m101093h().m101123c(this, this.f44912M);
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void refreshCreateClazz(C37747a event) {
        m50514na();
    }

    /* renamed from: db */
    private void m50459db() {
    }
}
