package com.chaoxing.mobile.course.p225ui;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Paint;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.aphone.view.DialogC7400c;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.CourseSetting;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.clouddisk.bean.CloudMediaResponse;
import com.chaoxing.mobile.common.view.BottomItem;
import com.chaoxing.mobile.course.C11516a;
import com.chaoxing.mobile.course.bean.CourseUnit;
import com.chaoxing.mobile.course.bean.UnitCourseItem;
import com.chaoxing.mobile.course.p225ui.adapter.TeacherUnitCourseAdapter;
import com.chaoxing.mobile.course.viewmodel.TeacherUnitCourseViewModel;
import com.chaoxing.mobile.fanya.CourseAuthority;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
import com.chaoxing.mobile.fanya.p229ui.C13224v0;
import com.chaoxing.mobile.recent.C20742j;
import com.chaoxing.mobile.resource.C21097f;
import com.chaoxing.mobile.resource.CourseQrCode;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.mobile.study.model.Data;
import com.chaoxing.mobile.widget.StiffSearchBar;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.chaoxing.study.screencast.ClassCastScreenManager;
import com.chaoxing.study.screencast.InterfaceC24744a;
import com.chaoxing.study.screencast.InterfaceC24745b;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.analytics.pro.C30777bt;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import de.C32518b;
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;
import m30.C37624f;
import m30.C37625g;
import m30.C37627i;
import m30.InterfaceC37621c;
import m30.InterfaceC37622d;
import m30.InterfaceC37623e;
import m30.InterfaceC37626h;
import mh.C37748b;
import ml.C37771h;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import tf.C40279a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TeacherUnitFragment extends BaseFragment {

    /* renamed from: P */
    public static final int f40570P = 1;

    /* renamed from: Q */
    public static final int f40571Q = 14711;

    /* renamed from: R */
    public static final int f40572R = 14712;

    /* renamed from: S */
    public static final int f40573S = 14713;

    /* renamed from: T */
    public static final int f40574T = 14720;

    /* renamed from: U */
    public static final int f40575U = 14721;

    /* renamed from: A */
    public C11516a f40576A;

    /* renamed from: B */
    public SensorManager f40577B;

    /* renamed from: C */
    public Sensor f40578C;

    /* renamed from: D */
    public C11827b0 f40579D;

    /* renamed from: M */
    public DialogC7400c f40588M;

    /* renamed from: e */
    public CToolbar f40591e;

    /* renamed from: f */
    public SwipeRecyclerView f40592f;

    /* renamed from: g */
    public View f40593g;

    /* renamed from: h */
    public TextView f40594h;

    /* renamed from: i */
    public View f40595i;

    /* renamed from: j */
    public TextView f40596j;

    /* renamed from: k */
    public StiffSearchBar f40597k;

    /* renamed from: l */
    public View f40598l;

    /* renamed from: m */
    public ImageView f40599m;

    /* renamed from: n */
    public ImageView f40600n;

    /* renamed from: o */
    public TeacherUnitCourseViewModel f40601o;

    /* renamed from: p */
    public TeacherUnitCourseAdapter f40602p;

    /* renamed from: q */
    public boolean f40603q = false;

    /* renamed from: r */
    public int f40604r = -1;

    /* renamed from: s */
    public int f40605s = 0;

    /* renamed from: t */
    public Observer<Course> f40606t = new C11844s();

    /* renamed from: u */
    public Observer<C32518b<CourseBaseResponse>> f40607u = new C11848w();

    /* renamed from: v */
    public Observer<C32518b<DataModel<CourseQrCode>>> f40608v = new C11849x();

    /* renamed from: w */
    public Observer<Data> f40609w = new C11850y();

    /* renamed from: x */
    public Observer<List<UnitCourseItem>> f40610x = new C11851z();

    /* renamed from: y */
    public Observer<CourseAuthority> f40611y = new C11824a();

    /* renamed from: z */
    public Observer<CloudMediaResponse> f40612z = new C11826b();

    /* renamed from: E */
    public TeacherUnitCourseAdapter.InterfaceC11905h f40580E = new C11829d();

    /* renamed from: F */
    public InterfaceC37621c f40581F = new C11832g();

    /* renamed from: G */
    public InterfaceC37622d f40582G = new C11833h();

    /* renamed from: H */
    public InterfaceC37623e f40583H = new C11834i();

    /* renamed from: I */
    public InterfaceC37626h f40584I = new C11835j();

    /* renamed from: J */
    public Paint f40585J = new Paint();

    /* renamed from: K */
    public View.OnClickListener f40586K = new ViewOnClickListenerC11837l();

    /* renamed from: L */
    public CToolbar.InterfaceC8173c f40587L = new C11838m();

    /* renamed from: N */
    public InterfaceC24745b f40589N = new C11842q();

    /* renamed from: O */
    public String f40590O = "";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherUnitFragment$a */
    public class C11824a implements Observer<CourseAuthority> {
        public C11824a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CourseAuthority courseAuthority) {
            TeacherUnitFragment.this.f40602p.m45826q(TeacherUnitFragment.this.f40601o.m46212F());
            TeacherUnitFragment.this.m45693X9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherUnitFragment$a0 */
    public class C11825a0 implements C40279a.h {

        /* renamed from: a */
        public CourseUnit f40614a;

        public C11825a0(CourseUnit unit) {
            this.f40614a = unit;
        }

        @Override // tf.C40279a.h
        /* renamed from: a */
        public void mo26404a(String item) {
            if (C26117w.m106852d(item, TeacherUnitFragment.this.getString(C8207R.string.teacher_course_new_unit))) {
                TeacherUnitFragment.this.f40601o.m46249s(TeacherUnitFragment.this, TeacherUnitFragment.f40573S);
            } else if (C26117w.m106852d(item, TeacherUnitFragment.this.getString(C8207R.string.new_unit_from_teach_package))) {
                TeacherUnitFragment.this.f40601o.m46234b0(TeacherUnitFragment.this, TeacherUnitFragment.f40575U);
            } else if (C26117w.m106852d(item, TeacherUnitFragment.this.getString(C8207R.string.edit))) {
                TeacherUnitFragment.this.f40601o.m46261y(TeacherUnitFragment.this, this.f40614a, 14720);
            }
        }

        @Override // tf.C40279a.h
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherUnitFragment$b */
    public class C11826b implements Observer<CloudMediaResponse> {
        public C11826b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CloudMediaResponse cloudMediaResponse) {
            TeacherUnitFragment.this.f40601o.m46252t0(TeacherUnitFragment.this.getActivity(), cloudMediaResponse);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherUnitFragment$b0 */
    public class C11827b0 implements SensorEventListener {
        public C11827b0() {
        }

        public /* synthetic */ C11827b0(TeacherUnitFragment teacherUnitFragment, C11836k c11836k) {
            this();
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent event) {
            if (event.sensor.getType() == 1) {
                float[] fArr = event.values;
                float f11 = fArr[0];
                float f12 = fArr[1];
                float f13 = fArr[2];
                if ((Math.abs(f11) > 17.0f || Math.abs(f12) > 17.0f || Math.abs(f13) > 17.0f) && !TeacherUnitFragment.this.f40576A.m44207j()) {
                    TeacherUnitFragment.this.f40576A.m44209l(TeacherUnitFragment.this.requireActivity());
                }
            }
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int accuracy) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherUnitFragment$c */
    public class C11828c implements InterfaceC24744a {

        /* renamed from: a */
        public final /* synthetic */ boolean f40618a;

        @Override // com.chaoxing.study.screencast.InterfaceC24744a
        /* renamed from: a */
        public void mo33693a(int controlStatus) {
            if (controlStatus != 2) {
                TeacherUnitFragment.this.f40604r = controlStatus;
            } else if (!this.f40618a && TeacherUnitFragment.this.isAdded()) {
                TeacherUnitFragment.this.f40601o.m46245p0(TeacherUnitFragment.this.getActivity());
            }
            TeacherUnitFragment.this.m45663da();
        }

        public C11828c(final boolean val$checkStatus) {
            this.f40618a = val$checkStatus;
        }

        @Override // com.chaoxing.study.screencast.InterfaceC24744a
        /* renamed from: f */
        public void mo33694f() {
            TeacherUnitFragment.this.f40594h.setEnabled(false);
            TeacherUnitFragment.this.f40594h.setClickable(false);
        }

        @Override // com.chaoxing.study.screencast.InterfaceC24744a
        public void onError(String s11) {
            TeacherUnitFragment.this.f40594h.setEnabled(true);
            TeacherUnitFragment.this.f40594h.setClickable(true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherUnitFragment$d */
    public class C11829d implements TeacherUnitCourseAdapter.InterfaceC11905h {
        public C11829d() {
        }

        @Override // com.chaoxing.mobile.course.p225ui.adapter.TeacherUnitCourseAdapter.InterfaceC11905h
        /* renamed from: a */
        public void mo45705a(Clazz clazz) {
            TeacherUnitFragment.this.m45694Z9(clazz);
        }

        @Override // com.chaoxing.mobile.course.p225ui.adapter.TeacherUnitCourseAdapter.InterfaceC11905h
        /* renamed from: b */
        public void mo45706b() {
            TeacherUnitFragment.this.f40601o.m46247r(TeacherUnitFragment.this.getActivity(), TeacherUnitFragment.f40571Q);
        }

        @Override // com.chaoxing.mobile.course.p225ui.adapter.TeacherUnitCourseAdapter.InterfaceC11905h
        /* renamed from: c */
        public void mo45707c(CourseUnit unit) {
            TeacherUnitFragment.this.m45701ja(unit);
        }

        @Override // com.chaoxing.mobile.course.p225ui.adapter.TeacherUnitCourseAdapter.InterfaceC11905h
        /* renamed from: d */
        public void mo45708d(CourseUnit unit, String title) {
            TeacherUnitFragment.this.m45696ba(title, unit);
        }

        @Override // com.chaoxing.mobile.course.p225ui.adapter.TeacherUnitCourseAdapter.InterfaceC11905h
        /* renamed from: e */
        public void mo45709e(CourseUnit unit, boolean isFold, int position) {
            TeacherUnitFragment.this.m45685N9(unit, isFold, position);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherUnitFragment$e */
    public class C11830e implements InterfaceC22118e {

        /* renamed from: a */
        public final /* synthetic */ CourseUnit f40621a;

        public C11830e(final CourseUnit val$unit) {
            this.f40621a = val$unit;
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            TeacherUnitFragment.this.m45686O9(this.f40621a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherUnitFragment$f */
    public class C11831f implements Observer<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ CourseUnit f40623a;

        public C11831f(final CourseUnit val$unit) {
            this.f40623a = val$unit;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean aBoolean) {
            if (aBoolean.booleanValue()) {
                TeacherUnitFragment.this.f40601o.m46243n0(TeacherUnitFragment.this.getActivity(), this.f40623a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherUnitFragment$g */
    public class C11832g implements InterfaceC37621c {
        public C11832g() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View view, int position) {
            int itemViewType = TeacherUnitFragment.this.f40602p.getItemViewType(position);
            UnitCourseItem unitCourseItem = TeacherUnitFragment.this.f40601o.m46225S().get(position);
            if (itemViewType == 256) {
                TeacherUnitFragment.this.f40601o.m46237g0(TeacherUnitFragment.this.getActivity(), unitCourseItem.getClazz());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherUnitFragment$h */
    public class C11833h implements InterfaceC37622d {
        public C11833h() {
        }

        @Override // m30.InterfaceC37622d
        /* renamed from: m */
        public void mo23858m(View view, int position) {
            if (TeacherUnitFragment.this.f40601o.m46210E() != null && TeacherUnitFragment.this.f40601o.m46210E().role == 1 && TeacherUnitFragment.this.f40602p.getItemViewType(position) == 256) {
                TeacherUnitFragment.this.f40601o.m46238h0(TeacherUnitFragment.this, TeacherUnitFragment.f40571Q);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherUnitFragment$i */
    public class C11834i implements InterfaceC37623e {
        public C11834i() {
        }

        @Override // m30.InterfaceC37623e
        /* renamed from: a7 */
        public void mo23861a7(C37625g menuBridge, int position) {
            if (!CommonUtils.isFastClick()) {
                int itemViewType = TeacherUnitFragment.this.f40602p.getItemViewType(position);
                UnitCourseItem unitCourseItem = TeacherUnitFragment.this.f40601o.m46225S().get(position);
                if (itemViewType == 256) {
                    if (TeacherUnitFragment.this.f40601o.m46210E() != null && TeacherUnitFragment.this.f40601o.m46210E().role == 1) {
                        if (menuBridge.m154651c() == 0) {
                            TeacherUnitFragment.this.f40601o.m46238h0(TeacherUnitFragment.this, TeacherUnitFragment.f40571Q);
                        } else if (menuBridge.m154651c() == 1) {
                            TeacherUnitFragment.this.f40601o.m46258w0(TeacherUnitFragment.this.getActivity(), unitCourseItem.getClazz());
                        } else if (menuBridge.m154651c() == 2) {
                            TeacherUnitFragment.this.m45700ia(unitCourseItem.getClazz());
                        }
                    } else if (menuBridge.m154651c() == 0) {
                        TeacherUnitFragment.this.f40601o.m46258w0(TeacherUnitFragment.this.getActivity(), unitCourseItem.getClazz());
                    } else if (menuBridge.m154651c() == 1) {
                        TeacherUnitFragment.this.m45700ia(unitCourseItem.getClazz());
                    }
                    menuBridge.m154649a();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherUnitFragment$j */
    public class C11835j implements InterfaceC37626h {
        public C11835j() {
        }

        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public void mo23860a(C37624f swipeLeftMenu, C37624f swipeRightMenu, int position) {
            if (TeacherUnitFragment.this.f40602p.getItemViewType(position) == 256) {
                if (TeacherUnitFragment.this.f40601o.m46210E() != null && TeacherUnitFragment.this.f40601o.m46210E().role == 1) {
                    TeacherUnitFragment teacherUnitFragment = TeacherUnitFragment.this;
                    swipeRightMenu.m154641a(teacherUnitFragment.m45660T9(teacherUnitFragment.getResources().getString(C8207R.string.clazz_option_sort), ContextCompat.getColor(TeacherUnitFragment.this.getActivity(), C8207R.color.public_swipe_menu_blue)));
                }
                TeacherUnitFragment teacherUnitFragment2 = TeacherUnitFragment.this;
                swipeRightMenu.m154641a(teacherUnitFragment2.m45660T9(teacherUnitFragment2.getString(C8207R.string.common_rename), ContextCompat.getColor(TeacherUnitFragment.this.getActivity(), C8207R.color.public_swipe_menu_orange)));
                TeacherUnitFragment teacherUnitFragment3 = TeacherUnitFragment.this;
                swipeRightMenu.m154641a(teacherUnitFragment3.m45660T9(teacherUnitFragment3.getString(C25727R.string.common_delete), ContextCompat.getColor(TeacherUnitFragment.this.getActivity(), C8207R.color.public_swipe_menu_red)));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherUnitFragment$k */
    public class C11836k implements InterfaceC22118e {
        public C11836k() {
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            TeacherUnitFragment.this.m45693X9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherUnitFragment$l */
    public class ViewOnClickListenerC11837l implements View.OnClickListener {
        public ViewOnClickListenerC11837l() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.ll_screen_cast) {
                if (TeacherUnitFragment.this.f40604r == 1) {
                    TeacherUnitFragment.this.m45665ha();
                } else if (!CommonUtils.isFastClick(300L)) {
                    TeacherUnitFragment.this.m45691U9(false);
                } else {
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
            } else if (v11 == TeacherUnitFragment.this.f40597k) {
                TeacherUnitFragment.this.f40601o.m46259x(TeacherUnitFragment.this.getActivity(), TeacherUnitFragment.f40571Q);
            } else if (id2 == C8207R.id.video_play) {
                TeacherUnitFragment.this.f40601o.m46232Z();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherUnitFragment$m */
    public class C11838m implements CToolbar.InterfaceC8173c {
        public C11838m() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar cToolbar, View view) {
            if (view == TeacherUnitFragment.this.f40591e.getLeftAction()) {
                TeacherUnitFragment.this.getActivity().onBackPressed();
            } else if (view == TeacherUnitFragment.this.f40591e.getRightAction()) {
                TeacherUnitFragment.this.f40601o.m46240j0(TeacherUnitFragment.this, TeacherUnitFragment.f40572R);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherUnitFragment$n */
    public class DialogInterfaceOnClickListenerC11839n implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Clazz f40632a;

        public DialogInterfaceOnClickListenerC11839n(final Clazz val$clazz) {
            this.f40632a = val$clazz;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            TeacherUnitFragment.this.m45687P9(this.f40632a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherUnitFragment$o */
    public class C11840o implements InterfaceC22118e {

        /* renamed from: a */
        public final /* synthetic */ Clazz f40634a;

        public C11840o(final Clazz val$clazz) {
            this.f40634a = val$clazz;
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            TeacherUnitFragment.this.m45687P9(this.f40634a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherUnitFragment$p */
    public class DialogInterfaceOnClickListenerC11841p implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC11841p() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            TeacherUnitFragment.this.m45691U9(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherUnitFragment$q */
    public class C11842q implements InterfaceC24745b {
        public C11842q() {
        }

        @Override // com.chaoxing.study.screencast.InterfaceC24745b
        /* renamed from: a */
        public void mo25595a(int state) {
            TeacherUnitFragment.this.f40604r = state;
            TeacherUnitFragment.this.m45663da();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherUnitFragment$r */
    public class C11843r implements InterfaceC22118e {
        public C11843r() {
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            TeacherUnitFragment.this.m45699fa();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherUnitFragment$s */
    public class C11844s implements Observer<Course> {
        public C11844s() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Course course) throws InterruptedException {
            TeacherUnitFragment.this.f40595i.setVisibility(8);
            TeacherUnitFragment.this.f40603q = true;
            if (course == null) {
                TeacherUnitFragment.this.f40596j.setVisibility(8);
                TeacherUnitFragment.this.f40596j.setText(TeacherUnitFragment.this.getResources().getString(C8207R.string.course_already_delete));
                C37771h.m155367z(TeacherUnitFragment.this.getContext()).m155382l(AccountManager.m97946E().m97969F().getUid(), "100000002", "tea_" + TeacherUnitFragment.this.f40601o.m46210E().f23564id);
                C20742j.m82062g().m82063e("100000002", "tea_" + TeacherUnitFragment.this.f40601o.m46210E().f23564id);
                TeacherUnitFragment.this.getActivity().finish();
                return;
            }
            if (course.role != 4) {
                TeacherUnitFragment.this.f40601o.m46235d0();
                TeacherUnitFragment.this.f40601o.m46212F();
                TeacherUnitFragment.this.m45698ea();
                TeacherUnitFragment.this.m45690S9();
                return;
            }
            TeacherUnitFragment.this.f40596j.setVisibility(0);
            TeacherUnitFragment.this.f40596j.setText(TeacherUnitFragment.this.getResources().getString(C8207R.string.course_delete_no_authority));
            TeacherUnitFragment.this.f40591e.getRightAction().setVisibility(8);
            C37771h.m155367z(TeacherUnitFragment.this.getContext()).m155382l(AccountManager.m97946E().m97969F().getUid(), "100000002", "tea_" + course.f23564id);
            C20742j.m82062g().m82063e("100000002", "tea_" + course.f23564id);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherUnitFragment$t */
    public class C11845t implements InterfaceC22118e {
        public C11845t() {
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            TeacherUnitFragment.this.m45692W9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherUnitFragment$u */
    public class C11846u implements InterfaceC22118e {
        public C11846u() {
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            TeacherUnitFragment.this.m45697ca();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherUnitFragment$v */
    public class C11847v implements InterfaceC22118e {
        public C11847v() {
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            TeacherUnitFragment.this.m45690S9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherUnitFragment$w */
    public class C11848w implements Observer<C32518b<CourseBaseResponse>> {
        public C11848w() {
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
                            C6518a.m23606k(TeacherUnitFragment.this.getContext(), TeacherUnitFragment.this.getResources().getString(C8207R.string.teacher_course_delete_clazz)).m23623s();
                            C21097f.m83252H().m83271K(TeacherUnitFragment.this.getContext(), TeacherUnitFragment.this);
                            TeacherUnitFragment.this.f40601o.m46207C0();
                            TeacherUnitFragment.this.f40602p.notifyDataSetChanged();
                            return;
                        }
                        C6518a.m23606k(TeacherUnitFragment.this.getContext(), courseBaseResponse2.getMsg()).m23623s();
                        return;
                    }
                    return;
                }
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherUnitFragment$x */
    public class C11849x implements Observer<C32518b<DataModel<CourseQrCode>>> {
        public C11849x() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<DataModel<CourseQrCode>> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    TeacherUnitFragment.this.f40595i.setVisibility(8);
                    DataModel<CourseQrCode> dataModel = apiResponse.f125855c;
                    if (dataModel != null && dataModel.getData() != null) {
                        TeacherUnitFragment.this.m45702ka(apiResponse.f125855c.getData(), TeacherUnitFragment.this.f40601o.m46219L());
                        return;
                    }
                    return;
                }
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherUnitFragment$y */
    public class C11850y implements Observer<Data> {
        public C11850y() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Data data) {
            if (data == null || data.getResult() == 1) {
                return;
            }
            C6518a.m23606k(TeacherUnitFragment.this.getContext(), data.getErrorMsg()).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherUnitFragment$z */
    public class C11851z implements Observer<List<UnitCourseItem>> {
        public C11851z() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<UnitCourseItem> unitCourseItems) {
            TeacherUnitFragment.this.f40595i.setVisibility(8);
            if (unitCourseItems != null) {
                TeacherUnitFragment.this.f40602p.notifyDataSetChanged();
                TeacherUnitFragment.this.m45688Q9();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T9 */
    public C37627i m45660T9(String menu, int backgroundColor) {
        this.f40585J.setTextSize(C6514d.m23595d(getActivity(), 16.0f));
        return new C37627i(getActivity()).m154664m(backgroundColor).m154670s(menu).m154672u(-1).m154674w(16).m154677z((int) (((int) this.f40585J.measureText(menu)) + C6514d.m23592a(getActivity(), 24.0f))).m154666o(-1);
    }

    /* renamed from: V9 */
    private void m45661V9() {
        this.f40601o = (TeacherUnitCourseViewModel) new ViewModelProvider(this).get(TeacherUnitCourseViewModel.class);
        Course course = (Course) getArguments().getParcelable("course");
        int i11 = getArguments().getInt("from", 0);
        this.f40605s = i11;
        this.f40601o.m46264z0(i11);
        this.f40601o.m46260x0(course);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ha */
    public void m45665ha() {
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.m24858C(getResources().getString(C8207R.string.close_ppt)).m24869N(getResources().getString(C8207R.string.screen_cast_status), new DialogInterfaceOnClickListenerC11841p()).m24862G(C25727R.string.dialog_cancel_button, null);
        customerDialog.show();
    }

    private void initView(View view) {
        CToolbar cToolbar = (CToolbar) view.findViewById(C8207R.id.toolBar);
        this.f40591e = cToolbar;
        cToolbar.getTitleView().setText(this.f40601o.m46210E().name);
        this.f40591e.setOnActionClickListener(this.f40587L);
        this.f40591e.getRightAction().setActionIcon(this.f40591e.getIconMore());
        TextView textView = (TextView) view.findViewById(C8207R.id.tv_delete_tip);
        this.f40596j = textView;
        textView.setVisibility(8);
        StiffSearchBar stiffSearchBar = (StiffSearchBar) view.findViewById(C8207R.id.search_bar);
        this.f40597k = stiffSearchBar;
        stiffSearchBar.setHint(getString(C8207R.string.search_clazz));
        this.f40598l = view.findViewById(C8207R.id.rl_cover);
        this.f40599m = (ImageView) view.findViewById(C8207R.id.video_play);
        this.f40600n = (ImageView) view.findViewById(C8207R.id.iv_cover);
        this.f40598l.setVisibility(8);
        if (this.f40605s == 1) {
            this.f40591e.setVisibility(8);
            this.f40597k.setVisibility(8);
            this.f40598l.setVisibility(8);
        } else {
            this.f40591e.setVisibility(0);
            this.f40597k.setVisibility(0);
        }
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) view.findViewById(C8207R.id.rv_unit);
        this.f40592f = swipeRecyclerView;
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f40592f.setSwipeMenuCreator(this.f40584I);
        this.f40592f.setOnItemClickListener(this.f40581F);
        this.f40592f.setOnItemMenuClickListener(this.f40583H);
        this.f40592f.setOnItemLongClickListener(this.f40582G);
        this.f40593g = view.findViewById(C8207R.id.ll_screen_cast);
        this.f40594h = (TextView) view.findViewById(C8207R.id.tv_screen_control);
        View viewFindViewById = view.findViewById(C8207R.id.pbWait);
        this.f40595i = viewFindViewById;
        viewFindViewById.setVisibility(8);
        TeacherUnitCourseAdapter teacherUnitCourseAdapter = new TeacherUnitCourseAdapter(getContext(), this.f40601o.m46225S());
        this.f40602p = teacherUnitCourseAdapter;
        teacherUnitCourseAdapter.m45828s(this.f40605s);
        this.f40602p.m45829t(this.f40580E);
        this.f40592f.setAdapter(this.f40602p);
    }

    /* renamed from: la */
    private void m45669la() {
        this.f40601o.m46216I().observe(getViewLifecycleOwner(), this.f40606t);
        this.f40601o.m46229W().observe(getViewLifecycleOwner(), this.f40610x);
        this.f40601o.m46223Q().observe(getViewLifecycleOwner(), this.f40608v);
        this.f40601o.m46220M().observe(getViewLifecycleOwner(), this.f40607u);
        this.f40601o.m46205B().observe(getViewLifecycleOwner(), this.f40611y);
        this.f40601o.m46231Y().observe(getViewLifecycleOwner(), this.f40612z);
        this.f40601o.m46221N().observe(getViewLifecycleOwner(), this.f40609w);
    }

    /* renamed from: N9 */
    public final void m45685N9(CourseUnit unit, boolean isFold, int parentPosition) {
        UnitCourseItem unitCourseItem = this.f40601o.m46225S().get(parentPosition);
        if (unitCourseItem.getType() == 153) {
            if (unitCourseItem.getUnit().isFold()) {
                unitCourseItem.getUnit().setFold(false);
                this.f40602p.notifyDataSetChanged();
            }
            this.f40601o.m46251t(unitCourseItem.getUnit(), isFold);
            this.f40602p.notifyDataSetChanged();
        }
        m45688Q9();
    }

    /* renamed from: O9 */
    public final void m45686O9(CourseUnit unit) {
        this.f40601o.m46255v(getActivity(), new C11830e(unit));
        this.f40601o.m46218K().observe(this, new C11831f(unit));
    }

    /* renamed from: P9 */
    public final void m45687P9(Clazz clazz) {
        this.f40601o.m46262y0(clazz);
        this.f40601o.m46257w(clazz.f23564id, this, new C11840o(clazz));
    }

    /* renamed from: Q9 */
    public final void m45688Q9() {
        boolean z11 = false;
        for (UnitCourseItem unitCourseItem : this.f40601o.m46225S()) {
            if (unitCourseItem.getType() == 153) {
                if (unitCourseItem.getUnit().isFold() || z11) {
                    unitCourseItem.getUnit().setFold(true);
                    this.f40602p.notifyDataSetChanged();
                } else {
                    this.f40602p.notifyDataSetChanged();
                    z11 = true;
                }
            }
        }
    }

    /* renamed from: R9 */
    public final List<BottomItem> m45689R9() {
        ArrayList arrayList = new ArrayList();
        BottomItem bottomItem = new BottomItem();
        bottomItem.setTitle(getResources().getString(C8207R.string.teacher_course_new_unit));
        arrayList.add(bottomItem);
        BottomItem bottomItem2 = new BottomItem();
        bottomItem2.setTitle(getResources().getString(C8207R.string.new_unit_from_teach_package));
        arrayList.add(bottomItem2);
        BottomItem bottomItem3 = new BottomItem();
        bottomItem3.setTitle(getResources().getString(C8207R.string.edit));
        arrayList.add(bottomItem3);
        return arrayList;
    }

    /* renamed from: S9 */
    public final void m45690S9() {
        this.f40595i.setVisibility(0);
        this.f40601o.m46217J(this, new C11847v());
    }

    /* renamed from: W9 */
    public final void m45692W9() {
        this.f40601o.m46214G(this, new C11845t());
    }

    /* renamed from: X9 */
    public final void m45693X9() {
        if (this.f40603q) {
            this.f40595i.setVisibility(8);
        } else {
            this.f40595i.setVisibility(0);
        }
        this.f40601o.m46208D(this, new C11836k());
    }

    /* renamed from: Z9 */
    public final void m45694Z9(Clazz clazz) {
        this.f40595i.setVisibility(8);
        this.f40601o.m46262y0(clazz);
        TeacherUnitCourseViewModel teacherUnitCourseViewModel = this.f40601o;
        teacherUnitCourseViewModel.m46241k0(clazz, teacherUnitCourseViewModel.m46210E().getId());
    }

    /* renamed from: aa */
    public final void m45695aa(CourseUnit unit) {
        if (C26117w.m106865q(this.f40601o.m46210E().bbsid)) {
            C6518a.m23606k(getActivity(), "课程bbsid不能为空").m23623s();
        } else if (this.f40601o.m46210E().clazzList == null || this.f40601o.m46210E().clazzList.isEmpty()) {
            m45686O9(unit);
        } else {
            this.f40601o.m46243n0(getActivity(), unit);
        }
    }

    /* renamed from: ca */
    public final void m45697ca() {
        this.f40601o.m46254u0(this, new C11846u());
    }

    /* renamed from: ea */
    public final void m45698ea() {
        CourseSetting.Setting setting;
        Course courseM46210E = this.f40601o.m46210E();
        CourseSetting courseSetting = courseM46210E.coursesetting;
        if (courseSetting == null) {
            this.f40598l.setVisibility(0);
        } else if (courseSetting.getData() != null && !courseM46210E.coursesetting.getData().isEmpty() && (setting = courseM46210E.coursesetting.getData().get(0)) != null) {
            if (setting.getHiddencoursecover() == 1 || this.f40605s == 1) {
                this.f40598l.setVisibility(8);
            } else {
                this.f40598l.setVisibility(0);
            }
        }
        C26119y.m106942q(getContext(), ImageUrlBuilder.m98169l(courseM46210E.imageurl).m98180k(C6515e.m23596a(requireActivity()).getWidth()).m98174e((int) C6514d.m23592a(getContext(), 202.0f)).m98177h(ImageUrlBuilder.ResizeMode.C).m98171b(), this.f40600n, C8207R.drawable.ic_default_image_bg);
        this.f40599m.setVisibility(C33960f.m137127c(courseM46210E.objectid) ? 8 : 0);
        this.f40591e.getRightAction().setVisibility(0);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void editClassName(C13224v0 event) {
        DialogC7400c dialogC7400c = this.f40588M;
        if (dialogC7400c != null && dialogC7400c.isShowing()) {
            String strM50858a = event.m50858a();
            String strM50859b = event.m50859b();
            if (!C26117w.m106867s(strM50859b) && C26117w.m106852d(strM50858a, this.f40588M.m27489s())) {
                this.f40588M.m27494x(strM50859b);
            }
        }
        m45697ca();
    }

    /* renamed from: fa */
    public final void m45699fa() {
        this.f40601o.m46256v0(getActivity(), new C11843r());
    }

    /* renamed from: ia */
    public final void m45700ia(Clazz clazz) {
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.m24858C(getString(C8207R.string.course_delete_message)).m24867L(C25727R.string.common_delete, new DialogInterfaceOnClickListenerC11839n(clazz)).m24862G(C8207R.string.comment_cancle, null);
        customerDialog.show();
    }

    /* renamed from: ja */
    public final void m45701ja(CourseUnit unit) {
        C40279a c40279a = new C40279a();
        c40279a.m163557B(getContext(), m45689R9(), "", true);
        c40279a.m163574x(new C11825a0(unit));
        c40279a.m163576z(getActivity().getWindow().getDecorView());
    }

    /* renamed from: ka */
    public final void m45702ka(CourseQrCode qrCode, Clazz clazz) {
        if (qrCode == null) {
            return;
        }
        if (this.f40588M == null) {
            this.f40588M = new DialogC7400c(getActivity());
        }
        this.f40588M.m27486p(qrCode);
        this.f40588M.m27495y(clazz.f23564id);
        this.f40588M.m27494x(clazz.name);
        this.f40588M.m27479A(this.f40601o.m46210E().name);
        this.f40588M.m27496z(this.f40601o.m46210E());
        this.f40588M.m27482D(false);
        this.f40588M.show();
    }

    /* renamed from: Y9 */
    private void m45662Y9() {
        EventBus.getDefault().register(this);
        this.f40591e.setOnActionClickListener(this.f40587L);
        this.f40593g.setOnClickListener(this.f40586K);
        this.f40597k.setOnClickListener(this.f40586K);
        this.f40599m.setOnClickListener(this.f40586K);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: da */
    public void m45663da() {
        if (isAdded()) {
            if (this.f40604r == 1) {
                this.f40594h.setText(getResources().getString(C8207R.string.mission_control_close));
                this.f40594h.setCompoundDrawablesWithIntrinsicBounds(0, C8207R.drawable.mission_control_close, 0, 0);
                this.f40594h.setTextColor(getResources().getColor(C8207R.color.color_screen_close));
            } else {
                this.f40594h.setText(getResources().getString(C8207R.string.mission_control_open));
                this.f40594h.setCompoundDrawablesWithIntrinsicBounds(0, C8207R.drawable.mission_control_open, 0, 0);
                this.f40594h.setTextColor(getResources().getColor(C8207R.color.chaoxing_blue));
            }
        }
    }

    /* renamed from: ga */
    private void m45664ga() {
        C11516a c11516aM44203g = C11516a.m44203g();
        this.f40576A = c11516aM44203g;
        if (!c11516aM44203g.m44206i(getContext())) {
            this.f40576A.m44209l(requireActivity());
        }
        SensorManager sensorManager = (SensorManager) getActivity().getSystemService(C30777bt.f117979ac);
        this.f40577B = sensorManager;
        this.f40578C = sensorManager.getDefaultSensor(1);
        if (this.f40579D == null) {
            this.f40579D = new C11827b0(this, null);
        }
    }

    /* renamed from: N8 */
    public void m45684N8(String keyword) {
        if (!C26117w.m106867s(keyword) && !C26117w.m106852d(this.f40590O, keyword)) {
            this.f40590O = keyword;
            this.f40601o.m46211E0(keyword);
        }
    }

    /* renamed from: U9 */
    public final void m45691U9(boolean checkStatus) {
        ClassCastScreenManager.m101093h().m101122a0(getContext(), "", checkStatus, this.f40604r, new C11828c(checkStatus));
    }

    /* renamed from: ba */
    public final void m45696ba(String title, CourseUnit unit) {
        if (C26117w.m106852d(getResources().getString(C8207R.string.course_ppt), title)) {
            this.f40601o.m46248r0(getActivity(), unit);
            return;
        }
        if (C26117w.m106852d(getResources().getString(C8207R.string.course_chapter), title)) {
            this.f40601o.m46236f0(getActivity(), unit);
            return;
        }
        if (C26117w.m106852d(getResources().getString(C8207R.string.course_teacher_resource), title)) {
            this.f40601o.m46250s0(getActivity(), unit);
            return;
        }
        if (C26117w.m106852d(getResources().getString(C8207R.string.course_teacher_notice), title)) {
            this.f40601o.m46246q0(getActivity(), unit);
            return;
        }
        if (C26117w.m106852d(getResources().getString(C8207R.string.course_homework), title)) {
            this.f40601o.m46244o0(getActivity(), unit);
            return;
        }
        if (C26117w.m106852d(getResources().getString(C8207R.string.course_exam), title)) {
            this.f40601o.m46239i0(getActivity(), unit);
        } else if (C26117w.m106852d(getResources().getString(C8207R.string.course_discuss), title)) {
            m45695aa(unit);
        } else if (C26117w.m106852d(getResources().getString(C8207R.string.course_teacher_statistic), title)) {
            this.f40601o.m46242m0(getActivity(), unit);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        ArrayList parcelableArrayListExtra;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 14712) {
            if (resultCode == 0 && data != null) {
                Course course = (Course) data.getParcelableExtra("course");
                if (data.getBooleanExtra("deleteCourse", false)) {
                    getActivity().finish();
                }
                Course courseM46210E = this.f40601o.m46210E();
                course.objectid = courseM46210E.objectid;
                courseM46210E.coursesetting = course.coursesetting;
                course.mappingcourseid = courseM46210E.mappingcourseid;
                this.f40601o.m46260x0(course);
                m45698ea();
                return;
            }
            if (resultCode == -1 && data != null) {
                if (data.getBooleanExtra("deleteCourse", false)) {
                    getActivity().finish();
                } else {
                    Course course2 = (Course) data.getParcelableExtra("course");
                    Course courseM46210E2 = this.f40601o.m46210E();
                    course2.objectid = courseM46210E2.objectid;
                    courseM46210E2.coursesetting = course2.coursesetting;
                    course2.mappingcourseid = courseM46210E2.mappingcourseid;
                    this.f40601o.m46260x0(course2);
                }
                m45698ea();
                return;
            }
            return;
        }
        if (requestCode == 14713) {
            if (resultCode == -1 && data != null) {
                CourseUnit courseUnit = (CourseUnit) data.getParcelableExtra("unit");
                m45688Q9();
                this.f40601o.m46204A0(courseUnit);
                return;
            }
            return;
        }
        if (requestCode == 14721) {
            if (resultCode == -1) {
                m45699fa();
            }
        } else {
            if (requestCode == 14720) {
                if (data != null && (parcelableArrayListExtra = data.getParcelableArrayListExtra("list")) != null) {
                    this.f40601o.m46213F0(parcelableArrayListExtra);
                    this.f40602p.notifyDataSetChanged();
                    m45688Q9();
                    return;
                }
                return;
            }
            if (requestCode == 14711) {
                m45697ca();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = LayoutInflater.from(getContext()).inflate(C8207R.layout.fragment_teacher_unit, (ViewGroup) null);
        m45661V9();
        initView(viewInflate);
        m45662Y9();
        m45692W9();
        m45664ga();
        m45669la();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        EventBus.getDefault().unregister(this);
        ClassCastScreenManager.m101093h().m101118W(this.f40589N);
        super.onDestroyView();
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() throws Resources.NotFoundException {
        super.onPause();
        this.f40576A.m44205h();
        SensorManager sensorManager = this.f40577B;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this.f40579D, this.f40578C);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        ClassCastScreenManager.m101093h().m101123c(this, this.f40589N);
        m45691U9(true);
        SensorManager sensorManager = this.f40577B;
        if (sensorManager != null) {
            sensorManager.registerListener(this.f40579D, this.f40578C, 3);
        }
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void refreshCreateClazz(C37748b event) {
        if (event.m155280a() == null) {
            return;
        }
        m45697ca();
    }
}
