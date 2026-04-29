package com.chaoxing.fanya.aphone.p212ui.course;

import ae.C0133a;
import am.C0164d;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager.widget.ViewPager;
import ax.C2815a;
import com.android.common.utils.DateUtils;
import com.android.common.utils.StringUtils;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.aphone.C6928a;
import com.chaoxing.fanya.aphone.C6929b;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.CourseLazyWebFragment;
import com.chaoxing.fanya.aphone.view.tablayout.ScaleTransitionPagerTitleView;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.CourseSetting;
import com.chaoxing.fanya.common.model.Knowledge;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.app.InterfaceC8100a;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.library.widget.ActionView;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.C8528c;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.chat.C8560b;
import com.chaoxing.mobile.clouddisk.CloudVideoObject;
import com.chaoxing.mobile.clouddisk.bean.CloudMediaResponse;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.common.view.BottomItem;
import com.chaoxing.mobile.conferenceys.C11442b;
import com.chaoxing.mobile.course.C11516a;
import com.chaoxing.mobile.course.bean.Curriculum;
import com.chaoxing.mobile.course.bean.StudentInClazzResult;
import com.chaoxing.mobile.course.bean.ZhiBoStatus;
import com.chaoxing.mobile.course.curriculum.bean.ChaoXingClass;
import com.chaoxing.mobile.course.curriculum.bean.TecentMeeting;
import com.chaoxing.mobile.course.p225ui.view.CourseCurriculumHeader;
import com.chaoxing.mobile.course.persistence.C11559b;
import com.chaoxing.mobile.course.persistence.C11582i0;
import com.chaoxing.mobile.course.viewmodel.StudentCourseViewModel;
import com.chaoxing.mobile.courseschedule.C12010a;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.fanya.CourseAuthority;
import com.chaoxing.mobile.fanya.p229ui.TeacherCourseActivity;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.note.p238ui.ShowNoteActivity;
import com.chaoxing.mobile.note.util.C18599q;
import com.chaoxing.mobile.recent.C20742j;
import com.chaoxing.mobile.resource.C21097f;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.mobile.study.util.C22674c;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.jsprotocal.web.C23252g;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.mobile.widget.ScrollableViewPager;
import com.chaoxing.mobile.widget.StiffSearchBar;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.videoplayer.C24946R;
import com.chaoxing.videoplayer.model.ClarityItem;
import com.chaoxing.videoplayer.model.VideoAddress;
import com.chaoxing.videoplayer.model.VideoItem;
import com.chaoxing.videoplayer.simple.ExtendPlayerActivity;
import com.chaoxing.webkit.WebLink;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.google.android.material.appbar.AppBarLayout;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.umeng.analytics.MobclickAgent;
import cu.C32300a;
import de.C32518b;
import e20.InterfaceC32703g;
import f80.C32994e;
import h80.C33605b;
import i20.InterfaceC33815h;
import i80.AbstractC33877a;
import i80.InterfaceC33879c;
import i80.InterfaceC33880d;
import ie.C33960f;
import ie.C33964j;
import ie.C33968n;
import ie.InterfaceC33958d;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import k80.C35286a;
import ml.C37771h;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.badge.BadgeAnchor;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.badge.BadgePagerTitleView;
import org.json.JSONObject;
import p1119yd.C41628a;
import p684jg.C35143b;
import p684jg.InterfaceC35144c;
import p742lg.C37458b;
import p742lg.DialogC37457a;
import p742lg.DialogC37459c;
import p921rh.C39569b;
import p963tb.C40267b;
import p983ub.C40492a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class StudentCurriculumCourseActivity extends BaseActivity {

    /* renamed from: P */
    public static final int f22869P = 0;

    /* renamed from: Q */
    public static final int f22870Q = 1;

    /* renamed from: R */
    public static final int f22871R = 2;

    /* renamed from: S */
    public static final int f22872S = 28928;

    /* renamed from: T */
    public static final int f22873T = 28929;

    /* renamed from: U */
    public static final int f22874U = 28930;

    /* renamed from: V */
    public static final int f22875V = 28931;

    /* renamed from: W */
    public static final int f22876W = 28932;

    /* renamed from: X */
    public static final int f22877X = 28933;

    /* renamed from: Y */
    public static final int f22878Y = 28934;

    /* renamed from: Z */
    public static final int f22879Z = 28935;

    /* renamed from: a0 */
    public static final int f22880a0 = 28936;

    /* renamed from: b0 */
    public static final int f22881b0 = 28937;

    /* renamed from: A */
    public boolean f22882A;

    /* renamed from: B */
    public String f22883B;

    /* renamed from: C */
    public CourseAuthority f22884C;

    /* renamed from: K */
    public DialogC37457a f22892K;

    /* renamed from: L */
    public C37458b f22893L;

    /* renamed from: M */
    public String f22894M;

    /* renamed from: N */
    public ChaoXingClass f22895N;

    /* renamed from: O */
    public String f22896O;

    /* renamed from: a */
    public CToolbar f22897a;

    /* renamed from: b */
    public MagicIndicator f22898b;

    /* renamed from: c */
    public ScrollableViewPager f22899c;

    /* renamed from: d */
    public TextView f22900d;

    /* renamed from: e */
    public SmartRefreshLayout f22901e;

    /* renamed from: f */
    public View f22902f;

    /* renamed from: g */
    public View f22903g;

    /* renamed from: h */
    public TextView f22904h;

    /* renamed from: i */
    public StiffSearchBar f22905i;

    /* renamed from: j */
    public TextView f22906j;

    /* renamed from: k */
    public View f22907k;

    /* renamed from: l */
    public CourseCurriculumHeader f22908l;

    /* renamed from: m */
    public Clazz f22909m;

    /* renamed from: n */
    public Curriculum f22910n;

    /* renamed from: o */
    public Course f22911o;

    /* renamed from: p */
    public int f22912p;

    /* renamed from: q */
    public String f22913q;

    /* renamed from: t */
    public boolean f22916t;

    /* renamed from: v */
    public C7208b0 f22918v;

    /* renamed from: w */
    public AppBarLayout f22919w;

    /* renamed from: y */
    public StudentCourseViewModel f22921y;

    /* renamed from: z */
    public String f22922z;

    /* renamed from: r */
    public int f22914r = 0;

    /* renamed from: s */
    public int f22915s = 0;

    /* renamed from: u */
    public boolean f22917u = false;

    /* renamed from: x */
    public int f22920x = 0;

    /* renamed from: D */
    public AppBarLayout.OnOffsetChangedListener f22885D = new C7218k();

    /* renamed from: E */
    public InterfaceC33815h f22886E = new C7227t();

    /* renamed from: F */
    public ViewPager.OnPageChangeListener f22887F = new C7228u();

    /* renamed from: G */
    public CToolbar.InterfaceC8173c f22888G = new C7229v();

    /* renamed from: H */
    public View.OnClickListener f22889H = new ViewOnClickListenerC7230w();

    /* renamed from: I */
    public AbstractC33877a f22890I = new C7212e();

    /* renamed from: J */
    public int f22891J = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCurriculumCourseActivity$a */
    public class C7205a implements Observer<Clazz> {
        public C7205a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Clazz clazz) throws InterruptedException, Resources.NotFoundException {
            if (clazz != null) {
                StudentCurriculumCourseActivity.this.m26701R6(clazz);
            } else {
                StudentCurriculumCourseActivity studentCurriculumCourseActivity = StudentCurriculumCourseActivity.this;
                studentCurriculumCourseActivity.m26739k7(studentCurriculumCourseActivity.f22909m);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCurriculumCourseActivity$a0 */
    public class C7206a0 implements InterfaceC22118e {
        public C7206a0() {
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            StudentCurriculumCourseActivity.this.m26696N7();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCurriculumCourseActivity$b */
    public class C7207b implements InterfaceC22118e {
        public C7207b() {
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            StudentCurriculumCourseActivity.this.m26704T6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCurriculumCourseActivity$b0 */
    public static class C7208b0 extends FragmentStatePagerAdapter {

        /* renamed from: a */
        public final List<Fragment> f22926a;

        /* renamed from: b */
        public final List<String> f22927b;

        public /* synthetic */ C7208b0(FragmentManager fragmentManager, C7218k c7218k) {
            this(fragmentManager);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getItemPosition(Object object) {
            return -2;
        }

        public C7208b0(FragmentManager fm2) {
            super(fm2);
            this.f22926a = new ArrayList();
            this.f22927b = new ArrayList();
        }

        /* renamed from: e */
        private void m26796e(int index, Fragment fragment, String title) {
            if (index > this.f22926a.size()) {
                index = this.f22926a.size();
            }
            this.f22926a.add(index, fragment);
            this.f22927b.add(index, title);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: f */
        public void m26797f(Fragment fragment, String title) {
            this.f22926a.add(fragment);
            this.f22927b.add(title);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public int m26798h(String tag) {
            return this.f22927b.indexOf(tag);
        }

        /* renamed from: g */
        public void m26799g() {
            this.f22926a.clear();
            this.f22927b.clear();
            notifyDataSetChanged();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return this.f22926a.size();
        }

        @Override // androidx.fragment.app.FragmentStatePagerAdapter
        public Fragment getItem(int position) {
            if (this.f22926a.isEmpty()) {
                return null;
            }
            return this.f22926a.get(position);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public CharSequence getPageTitle(int position) {
            return this.f22927b.get(position);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCurriculumCourseActivity$c */
    public class C7209c implements Observer<CourseAuthority> {

        /* renamed from: a */
        public final /* synthetic */ Clazz f22928a;

        public C7209c(final Clazz val$clazz) {
            this.f22928a = val$clazz;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CourseAuthority courseAuthority) throws InterruptedException, Resources.NotFoundException {
            StudentCurriculumCourseActivity.this.f22884C = courseAuthority;
            StudentCurriculumCourseActivity.this.m26739k7(this.f22928a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCurriculumCourseActivity$c0 */
    public class C7210c0 implements SensorEventListener {
        public C7210c0() {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent event) {
            if (event.sensor.getType() == 1) {
                float[] fArr = event.values;
                float f11 = fArr[0];
                float f12 = fArr[1];
                float f13 = fArr[2];
                if ((Math.abs(f11) > 17.0f || Math.abs(f12) > 17.0f || Math.abs(f13) > 17.0f) && !C11516a.m44203g().m44207j()) {
                    C11516a.m44203g().m44209l(StudentCurriculumCourseActivity.this);
                }
            }
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int accuracy) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCurriculumCourseActivity$d */
    public class C7211d implements InterfaceC22118e {

        /* renamed from: a */
        public final /* synthetic */ Clazz f22931a;

        public C7211d(final Clazz val$clazz) {
            this.f22931a = val$clazz;
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() throws InterruptedException, Resources.NotFoundException {
            StudentCurriculumCourseActivity.this.m26701R6(this.f22931a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCurriculumCourseActivity$e */
    public class C7212e extends AbstractC33877a {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCurriculumCourseActivity$e$a */
        public class a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ int f22934a;

            public a(final int val$index) {
                this.f22934a = val$index;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) throws Resources.NotFoundException {
                NBSActionInstrumentation.onClickEventEnter(v11);
                StudentCurriculumCourseActivity.this.f22899c.setCurrentItem(this.f22934a);
                StudentCurriculumCourseActivity.this.m26734i7();
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C7212e() {
        }

        @Override // i80.AbstractC33877a
        /* renamed from: a */
        public int mo21812a() {
            return StudentCurriculumCourseActivity.this.f22899c.getAdapter().getCount();
        }

        @Override // i80.AbstractC33877a
        /* renamed from: b */
        public InterfaceC33879c mo21813b(Context context) {
            LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
            linePagerIndicator.setColors(Integer.valueOf(Color.parseColor("#0099ff")));
            linePagerIndicator.setMode(1);
            linePagerIndicator.setRoundRadius(C33605b.m135900a(context, 3.0d));
            linePagerIndicator.setLineHeight(C33605b.m135900a(context, 2.0d));
            return linePagerIndicator;
        }

        @Override // i80.AbstractC33877a
        /* renamed from: c */
        public InterfaceC33880d mo21814c(Context context, int index) {
            BadgePagerTitleView badgePagerTitleView = new BadgePagerTitleView(context);
            ScaleTransitionPagerTitleView scaleTransitionPagerTitleView = new ScaleTransitionPagerTitleView(context);
            scaleTransitionPagerTitleView.setText(StudentCurriculumCourseActivity.this.f22899c.getAdapter().getPageTitle(index));
            scaleTransitionPagerTitleView.setTextSize(17.0f);
            scaleTransitionPagerTitleView.setNormalColor(Color.parseColor("#999999"));
            scaleTransitionPagerTitleView.setSelectedColor(Color.parseColor("#333333"));
            scaleTransitionPagerTitleView.setOnClickListener(new a(index));
            badgePagerTitleView.setInnerPagerTitleView(scaleTransitionPagerTitleView);
            Fragment item = StudentCurriculumCourseActivity.this.f22918v.getItem(index);
            if (item != null && (item instanceof StudentMissionFragment)) {
                if (badgePagerTitleView.getBadgeView() != null) {
                    TextView textView = (TextView) badgePagerTitleView.getBadgeView();
                    StudentCurriculumCourseActivity.this.f22891J = 100;
                    if (StudentCurriculumCourseActivity.this.f22891J == 0) {
                        badgePagerTitleView.setBadgeView(null);
                    } else if (StudentCurriculumCourseActivity.this.f22891J <= 99) {
                        textView.setText(StudentCurriculumCourseActivity.this.f22891J + "");
                        textView.setBackgroundResource(C8207R.drawable.shape_mission_circle);
                        badgePagerTitleView.setBadgeView(textView);
                    } else {
                        textView.setText("99+");
                        textView.setBackgroundResource(C8207R.drawable.shape_mission_badge_circle);
                        badgePagerTitleView.setBadgeView(textView);
                    }
                } else {
                    TextView textView2 = (TextView) LayoutInflater.from(context).inflate(C8207R.layout.mission_count_badge_layout, (ViewGroup) null);
                    if (StudentCurriculumCourseActivity.this.f22891J == 0) {
                        badgePagerTitleView.setBadgeView(null);
                    } else if (StudentCurriculumCourseActivity.this.f22891J <= 99) {
                        textView2.setText(StudentCurriculumCourseActivity.this.f22891J + "");
                        textView2.setBackgroundResource(C8207R.drawable.shape_mission_circle);
                        badgePagerTitleView.setBadgeView(textView2);
                    } else {
                        textView2.setText("99+");
                        textView2.setBackgroundResource(C8207R.drawable.shape_mission_badge_circle);
                        badgePagerTitleView.setBadgeView(textView2);
                    }
                }
            }
            badgePagerTitleView.setXBadgeRule(new C35286a(BadgeAnchor.CONTENT_RIGHT, -C33605b.m135900a(context, -4.0d)));
            badgePagerTitleView.setYBadgeRule(new C35286a(BadgeAnchor.CONTENT_TOP, -20));
            badgePagerTitleView.setAutoCancelBadge(false);
            return badgePagerTitleView;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCurriculumCourseActivity$f */
    public class C7213f implements InterfaceC33958d {
        public C7213f() {
        }

        @Override // ie.InterfaceC33958d
        public void run() throws Throwable {
            if (StudentCurriculumCourseActivity.this.f22915s == StudentCurriculumCourseActivity.this.f22918v.m26798h(StudentCurriculumCourseActivity.this.getString(C8207R.string.student_course_knowledge)) && StudentCurriculumCourseActivity.this.f22909m != null && StudentCurriculumCourseActivity.this.f22909m.state != 1 && StudentCurriculumCourseActivity.this.f22909m.isfiled != 1) {
                StudentCourseViewModel studentCourseViewModel = StudentCurriculumCourseActivity.this.f22921y;
                StudentCurriculumCourseActivity studentCurriculumCourseActivity = StudentCurriculumCourseActivity.this;
                studentCourseViewModel.m46100C(studentCurriculumCourseActivity, studentCurriculumCourseActivity.f22909m, StudentCurriculumCourseActivity.this.f22922z);
            }
            C6929b.m25603c().m25605d(AccountManager.m97946E().m97969F().getPuid(), StudentCurriculumCourseActivity.this.f22899c.getAdapter().getPageTitle(StudentCurriculumCourseActivity.this.f22915s).toString(), StudentCurriculumCourseActivity.this.f22911o.f23564id, StudentCurriculumCourseActivity.this.f22909m.f23564id, StudentCurriculumCourseActivity.this.f22922z);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCurriculumCourseActivity$g */
    public class C7214g implements Observer<ZhiBoStatus> {
        public C7214g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ZhiBoStatus zhiBoStatus) {
            if (StudentCurriculumCourseActivity.this.f22910n.getZhiBoButton() == null || StudentCurriculumCourseActivity.this.f22910n.getZhiBoButton().getCode() == zhiBoStatus.getCode()) {
                return;
            }
            StudentCurriculumCourseActivity.this.f22910n.getZhiBoButton().setCode(zhiBoStatus.getCode());
            StudentCurriculumCourseActivity.this.f22910n.getZhiBoButton().setAppurl(zhiBoStatus.getAppurl());
            StudentCurriculumCourseActivity.this.f22908l.m45881f(StudentCurriculumCourseActivity.this.f22910n, StudentCurriculumCourseActivity.this.f22908l.m45882g());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCurriculumCourseActivity$h */
    public class C7215h implements CourseCurriculumHeader.InterfaceC11941d {
        public C7215h() {
        }

        @Override // com.chaoxing.mobile.course.p225ui.view.CourseCurriculumHeader.InterfaceC11941d
        /* renamed from: b */
        public void mo26803b() {
            if (StudentCurriculumCourseActivity.this.f22910n == null || !C33960f.m137137m(StudentCurriculumCourseActivity.this.f22910n.getAttendanceUrl())) {
                return;
            }
            C32300a.m131644a().m131646b().mo4595a(StudentCurriculumCourseActivity.this, new WebLink().setUrl(StudentCurriculumCourseActivity.this.f22910n.getAttendanceUrl()).setToolbarType(2));
        }

        @Override // com.chaoxing.mobile.course.p225ui.view.CourseCurriculumHeader.InterfaceC11941d
        /* renamed from: c */
        public void mo26804c() {
            StudentCurriculumCourseActivity.this.m26763D6();
        }

        @Override // com.chaoxing.mobile.course.p225ui.view.CourseCurriculumHeader.InterfaceC11941d
        /* renamed from: d */
        public void mo26805d() {
            StudentCurriculumCourseActivity.this.m26792z6(13);
        }

        @Override // com.chaoxing.mobile.course.p225ui.view.CourseCurriculumHeader.InterfaceC11941d
        /* renamed from: e */
        public void mo26806e() {
            StudentCurriculumCourseActivity.this.m26780e7();
        }

        @Override // com.chaoxing.mobile.course.p225ui.view.CourseCurriculumHeader.InterfaceC11941d
        /* renamed from: f */
        public void mo26807f() {
            if (C33960f.m137137m(StudentCurriculumCourseActivity.this.f22910n.getClassRoomLive().getLivePlatform().getWebUrl())) {
                C32300a.m131644a().m131646b().mo4595a(StudentCurriculumCourseActivity.this, new WebLink().setUrl(StudentCurriculumCourseActivity.this.f22910n.getClassRoomLive().getLivePlatform().getWebUrl()).setToolbarType(2));
            }
        }

        @Override // com.chaoxing.mobile.course.p225ui.view.CourseCurriculumHeader.InterfaceC11941d
        /* renamed from: g */
        public void mo26808g() throws Resources.NotFoundException {
            if (StudentCurriculumCourseActivity.this.f22910n != null) {
                if (C33960f.m137137m(StudentCurriculumCourseActivity.this.f22910n.getMeetCode())) {
                    StudentCurriculumCourseActivity studentCurriculumCourseActivity = StudentCurriculumCourseActivity.this;
                    C11442b.m43902i(studentCurriculumCourseActivity, studentCurriculumCourseActivity.f22910n.getMeetCode());
                } else if (!C33960f.m137127c(StudentCurriculumCourseActivity.this.f22910n.getOnlineLocationUrl())) {
                    StudentCurriculumCourseActivity studentCurriculumCourseActivity2 = StudentCurriculumCourseActivity.this;
                    C22674c.m90871b(studentCurriculumCourseActivity2, null, studentCurriculumCourseActivity2.f22910n.getOnlineLocationUrl());
                } else {
                    Intent intent = new Intent(StudentCurriculumCourseActivity.this, (Class<?>) ShowNoteActivity.class);
                    intent.putExtra("uId", AccountManager.m97946E().m97969F().getPuid());
                    intent.putExtra("noteId", StudentCurriculumCourseActivity.this.f22910n.getNoteCid());
                    StudentCurriculumCourseActivity.this.startActivity(intent);
                }
            }
        }

        @Override // com.chaoxing.mobile.course.p225ui.view.CourseCurriculumHeader.InterfaceC11941d
        /* renamed from: i */
        public void mo26810i() {
            if (StudentCurriculumCourseActivity.this.f22910n.getZhiBoButton().getCode() == 1 || StudentCurriculumCourseActivity.this.f22910n.getZhiBoButton().getCode() == 3) {
                C32300a.m131644a().m131646b().mo4595a(StudentCurriculumCourseActivity.this, new WebLink().setUrl(StudentCurriculumCourseActivity.this.f22910n.getZhiBoButton().getAppurl()).setToolbarType(2));
            }
        }

        @Override // com.chaoxing.mobile.course.p225ui.view.CourseCurriculumHeader.InterfaceC11941d
        /* renamed from: j */
        public void mo26811j() {
            StudentCurriculumCourseActivity.this.m26764D7(StudentCurriculumCourseActivity.this.f22908l.getCurriculum());
        }

        @Override // com.chaoxing.mobile.course.p225ui.view.CourseCurriculumHeader.InterfaceC11941d
        /* renamed from: k */
        public void mo26812k() {
            Curriculum curriculum = StudentCurriculumCourseActivity.this.f22908l.getCurriculum();
            if (curriculum != null) {
                if (!StringUtils.isEmpty(curriculum.getUnitNoteUrl())) {
                    C32300a.m131644a().m131646b().mo4595a(StudentCurriculumCourseActivity.this, new WebLink().setUrl(StudentCurriculumCourseActivity.this.f22910n.getUnitNoteUrl()).setToolbarType(2));
                    return;
                }
                Intent intent = new Intent(StudentCurriculumCourseActivity.this, (Class<?>) ShowNoteActivity.class);
                intent.putExtra("noteId", curriculum.getCourseNoteCid());
                StudentCurriculumCourseActivity.this.startActivity(intent);
            }
        }

        @Override // com.chaoxing.mobile.course.p225ui.view.CourseCurriculumHeader.InterfaceC11941d
        /* renamed from: l */
        public void mo26813l() {
            if (StudentCurriculumCourseActivity.this.f22910n == null || !C33960f.m137137m(StudentCurriculumCourseActivity.this.f22910n.getPunchButton().getUrl())) {
                return;
            }
            C32300a.m131644a().m131646b().mo4595a(StudentCurriculumCourseActivity.this, new WebLink().setUrl(StudentCurriculumCourseActivity.this.f22910n.getPunchButton().getUrl()).setToolbarType(2));
        }

        @Override // com.chaoxing.mobile.course.p225ui.view.CourseCurriculumHeader.InterfaceC11941d
        /* renamed from: m */
        public void mo26814m() {
            if (C33960f.m137137m(StudentCurriculumCourseActivity.this.f22910n.getClassRoomLive().getLiveButton().getWebUrl())) {
                C32300a.m131644a().m131646b().mo4595a(StudentCurriculumCourseActivity.this, new WebLink().setUrl(StudentCurriculumCourseActivity.this.f22910n.getClassRoomLive().getLiveButton().getWebUrl()).setToolbarType(2));
            }
        }

        @Override // com.chaoxing.mobile.course.p225ui.view.CourseCurriculumHeader.InterfaceC11941d
        /* renamed from: n */
        public void mo26815n() {
            if (StudentCurriculumCourseActivity.this.f22910n != null) {
                if (C33960f.m137137m(StudentCurriculumCourseActivity.this.f22910n.getTeachPlanPPT())) {
                    C32300a.m131644a().m131646b().mo4595a(StudentCurriculumCourseActivity.this, new WebLink().setUrl(StudentCurriculumCourseActivity.this.f22910n.getTeachPlanPPT()));
                } else if (C33960f.m137137m(StudentCurriculumCourseActivity.this.f22910n.getTeachPlanId())) {
                    StudentCurriculumCourseActivity.this.m26778Z6();
                }
            }
        }

        @Override // com.chaoxing.mobile.course.p225ui.view.CourseCurriculumHeader.InterfaceC11941d
        /* renamed from: a */
        public void mo26802a() {
        }

        @Override // com.chaoxing.mobile.course.p225ui.view.CourseCurriculumHeader.InterfaceC11941d
        /* renamed from: h */
        public void mo26809h() {
        }

        @Override // com.chaoxing.mobile.course.p225ui.view.CourseCurriculumHeader.InterfaceC11941d
        /* renamed from: o */
        public void mo26816o() {
        }

        @Override // com.chaoxing.mobile.course.p225ui.view.CourseCurriculumHeader.InterfaceC11941d
        /* renamed from: p */
        public void mo26817p() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCurriculumCourseActivity$i */
    public class C7216i implements DialogC37457a.d {
        public C7216i() {
        }

        @Override // p742lg.DialogC37457a.d
        /* renamed from: a */
        public void mo26818a() {
            StudentCurriculumCourseActivity.this.m26767F7();
        }

        @Override // p742lg.DialogC37457a.d
        /* renamed from: b */
        public void mo26819b(String position, String onlinePosition) {
            StudentCurriculumCourseActivity.this.m26770K7(position, onlinePosition);
        }

        @Override // p742lg.DialogC37457a.d
        /* renamed from: c */
        public void mo26820c() {
            C32300a.m131644a().m131646b().mo4595a(StudentCurriculumCourseActivity.this, new WebLink().setToolbarType(2).setUrl("https://kb.chaoxing.com/res/app/curriculum/locationHistory.html"));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCurriculumCourseActivity$j */
    public class C7217j implements Observer<C32518b<DataModel>> {
        public C7217j() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<DataModel> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    DataModel dataModel = apiResponse.f125855c;
                    if (dataModel != null && dataModel.getResult() == 1) {
                        StudentCurriculumCourseActivity.this.f22882A = true;
                        StudentCurriculumCourseActivity.this.f22921y.m46122x(StudentCurriculumCourseActivity.this.f22910n.getLessonConfigUuid(), StudentCurriculumCourseActivity.this.f22910n.getLessonId(), StudentCurriculumCourseActivity.this.f22910n.getCurriculumId());
                        return;
                    }
                    return;
                }
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCurriculumCourseActivity$k */
    public class C7218k implements AppBarLayout.OnOffsetChangedListener {
        @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
        public void onOffsetChanged(AppBarLayout appBarLayout, int verticalOffset) {
            if (verticalOffset == 0) {
                if (StudentCurriculumCourseActivity.this.f22920x != 0) {
                    StudentCurriculumCourseActivity.this.f22920x = 0;
                }
            } else if (Math.abs(verticalOffset) >= appBarLayout.getTotalScrollRange()) {
                if (StudentCurriculumCourseActivity.this.f22920x != 1) {
                    StudentCurriculumCourseActivity.this.f22920x = 1;
                }
            } else if (StudentCurriculumCourseActivity.this.f22920x != 2) {
                StudentCurriculumCourseActivity.this.f22920x = 2;
            }
            if (StudentCurriculumCourseActivity.this.f22915s == StudentCurriculumCourseActivity.this.f22918v.m26798h(StudentCurriculumCourseActivity.this.getString(C8207R.string.student_course_knowledge))) {
                StudentCurriculumCourseActivity.this.f22901e.mo121881n0(false);
                if (StudentCurriculumCourseActivity.this.f22920x == 1) {
                    StudentCurriculumCourseActivity.this.f22905i.setVisibility(8);
                    return;
                } else {
                    if (StudentCurriculumCourseActivity.this.f22905i.getVisibility() != 0) {
                        StudentCurriculumCourseActivity.this.f22905i.setVisibility(8);
                        return;
                    }
                    return;
                }
            }
            if (StudentCurriculumCourseActivity.this.f22915s == StudentCurriculumCourseActivity.this.f22918v.m26798h(StudentCurriculumCourseActivity.this.getString(C8207R.string.student_course_mission))) {
                StudentCurriculumCourseActivity.this.f22901e.mo121881n0(verticalOffset == 0);
                StudentCurriculumCourseActivity.this.f22905i.setVisibility(8);
            } else {
                if (StudentCurriculumCourseActivity.this.f22915s != StudentCurriculumCourseActivity.this.f22918v.m26798h(StudentCurriculumCourseActivity.this.getString(C8207R.string.student_course_resource))) {
                    StudentCurriculumCourseActivity.this.f22901e.mo121881n0(false);
                    StudentCurriculumCourseActivity.this.f22905i.setVisibility(8);
                    return;
                }
                if (StudentCurriculumCourseActivity.this.f22920x == 1) {
                    StudentCurriculumCourseActivity.this.f22905i.setVisibility(8);
                } else if (StudentCurriculumCourseActivity.this.f22905i.getVisibility() != 0) {
                    StudentCurriculumCourseActivity.this.f22905i.setVisibility(0);
                }
                StudentCurriculumCourseActivity.this.f22901e.mo121881n0(verticalOffset == 0);
            }
        }

        public C7218k() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCurriculumCourseActivity$l */
    public class C7219l implements C37458b.e {
        public C7219l() {
        }

        @Override // p742lg.C37458b.e
        /* renamed from: a */
        public void mo26822a(BottomItem item) {
            StudentCurriculumCourseActivity.this.f22895N = null;
            StudentCurriculumCourseActivity.this.f22896O = null;
            StudentCurriculumCourseActivity.this.f22894M = "";
            int id2 = item.getId();
            if (id2 == -1) {
                StudentCurriculumCourseActivity.this.m26761A6();
                return;
            }
            if (id2 == 1) {
                StudentCurriculumCourseActivity.this.m26788w6();
                return;
            }
            if (id2 == 2) {
                StudentCurriculumCourseActivity.this.m26785r6();
                return;
            }
            if (id2 == 3) {
                StudentCurriculumCourseActivity.this.m26791y6();
            } else if (id2 == 4 || id2 == 5) {
                StudentCurriculumCourseActivity.this.m26790x7(item);
            }
        }

        @Override // p742lg.C37458b.e
        public void onCancel() {
            if (StudentCurriculumCourseActivity.this.f22892K == null || !StudentCurriculumCourseActivity.this.f22892K.isShowing()) {
                return;
            }
            StudentCurriculumCourseActivity.this.f22892K.show();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCurriculumCourseActivity$m */
    public class C7220m implements DialogC37459c.c {

        /* renamed from: a */
        public final /* synthetic */ BottomItem f22943a;

        public C7220m(final BottomItem val$item) {
            this.f22943a = val$item;
        }

        @Override // p742lg.DialogC37459c.c
        /* renamed from: a */
        public void mo26823a(String onlinePositionUrl) {
            StudentCurriculumCourseActivity.this.f22892K.m153901w(this.f22943a.getTitle());
            StudentCurriculumCourseActivity.this.f22894M = onlinePositionUrl;
            if (StudentCurriculumCourseActivity.this.f22892K.isShowing()) {
                return;
            }
            StudentCurriculumCourseActivity.this.f22892K.show();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCurriculumCourseActivity$n */
    public class C7221n implements Observer<C32518b<DataModel<String>>> {
        public C7221n() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<DataModel<String>> apiResponse) {
            DataModel<String> dataModel;
            if (apiResponse.m132376g() && (dataModel = apiResponse.f125855c) != null) {
                if (dataModel.getResult() == 2) {
                    StudentCurriculumCourseActivity.this.m26779c7(apiResponse.f125855c.getData());
                } else if (apiResponse.f125855c.getResult() == 1) {
                    StudentCurriculumCourseActivity.this.m26762B6();
                } else if (apiResponse.f125855c.getResult() == 0) {
                    C6518a.m23606k(StudentCurriculumCourseActivity.this, apiResponse.f125855c.getErrorMsg()).m23623s();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCurriculumCourseActivity$o */
    public class C7222o implements Observer<C32518b<DataModel<TecentMeeting>>> {
        public C7222o() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<DataModel<TecentMeeting>> apiResponse) {
            String str;
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    DataModel<TecentMeeting> dataModel = apiResponse.f125855c;
                    if (dataModel != null) {
                        if (dataModel.getResult() == 1 && apiResponse.f125855c.getData() != null) {
                            TecentMeeting data = apiResponse.f125855c.getData();
                            str = "{\n    \"insertMethod\": \"zss_editor.insertMethod({\n    \"methodType\": \"method_meeting\",\n    \"meetingTitle\": \"\",\n    \"meetCode\": " + data.getMeeting_code() + ",\n    \"meetingLink\": " + data.getJoin_url() + "\n})\"\n}";
                        } else {
                            str = "{\n    \"insertMethod\": \"zss_editor.insertMethod({\\\"methodType\\\":\\\"method_meeting\\\", \\\"meetingTitle\\\":\\\"\\\", \\\"meetingLink\\\":\\\"\\\"})\"\n}";
                        }
                        C18599q.m73202F(StudentCurriculumCourseActivity.this, null, 14, null, false, false, true, true, StudentCurriculumCourseActivity.f22880a0, "", "", str);
                        return;
                    }
                    return;
                }
                if (apiResponse.m132373d()) {
                    C18599q.m73202F(StudentCurriculumCourseActivity.this, null, 14, null, false, false, true, true, StudentCurriculumCourseActivity.f22880a0, "", "", "{\n    \"insertMethod\": \"zss_editor.insertMethod({\\\"methodType\\\":\\\"method_meeting\\\", \\\"meetingTitle\\\":\\\"\\\", \\\"meetingLink\\\":\\\"\\\"})\"\n}");
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCurriculumCourseActivity$p */
    public class C7223p implements Observer<C32518b<DataModel<ChaoXingClass>>> {
        public C7223p() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<DataModel<ChaoXingClass>> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    DataModel<ChaoXingClass> dataModel = apiResponse.f125855c;
                    if (dataModel != null && dataModel.getResult() == 1) {
                        StudentCurriculumCourseActivity.this.f22895N = apiResponse.f125855c.getData();
                        StudentCurriculumCourseActivity.this.f22892K.m153894p(StudentCurriculumCourseActivity.this.f22895N);
                        if (StudentCurriculumCourseActivity.this.f22895N != null) {
                            StudentCurriculumCourseActivity studentCurriculumCourseActivity = StudentCurriculumCourseActivity.this;
                            studentCurriculumCourseActivity.f22896O = studentCurriculumCourseActivity.f22895N.getUuid();
                            WebViewerParams webViewerParams = new WebViewerParams();
                            webViewerParams.setUrl(C12010a.m46276a(StudentCurriculumCourseActivity.this.f22895N.getUuid(), StudentCurriculumCourseActivity.this.f22895N.getQrcode()));
                            webViewerParams.setUseClientTool(2);
                            Intent intent = new Intent(StudentCurriculumCourseActivity.this, (Class<?>) WebAppViewerActivity.class);
                            intent.putExtra("webViewerParams", webViewerParams);
                            StudentCurriculumCourseActivity.this.startActivityForResult(intent, StudentCurriculumCourseActivity.f22879Z);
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
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCurriculumCourseActivity$q */
    public class C7224q implements Observer<Curriculum> {
        public C7224q() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Curriculum curriculum) {
            StudentCurriculumCourseActivity.this.m26783p7();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCurriculumCourseActivity$r */
    public class C7225r extends C2815a<ArrayList<Attachment>> {
        public C7225r() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCurriculumCourseActivity$s */
    public class C7226s implements Observer<C32518b<String>> {

        /* renamed from: a */
        public final /* synthetic */ Curriculum f22950a;

        public C7226s(final Curriculum val$finalCurriculum) {
            this.f22950a = val$finalCurriculum;
        }

        /* renamed from: b */
        public final void m26829b(String errorMsg) {
            StudentCurriculumCourseActivity.this.f22908l.setNoteTitleClickable(true);
            C6518a.m23606k(StudentCurriculumCourseActivity.this, errorMsg).m23623s();
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> apiResponse) {
            String strOptString;
            int iOptInt = 0;
            if (apiResponse.m132375f()) {
                StudentCurriculumCourseActivity.this.f22908l.setNoteTitleClickable(false);
                return;
            }
            if (apiResponse.m132376g()) {
                StudentCurriculumCourseActivity.this.f22908l.setNoteTitleClickable(true);
                try {
                    JSONObject jSONObject = new JSONObject(apiResponse.f125855c);
                    iOptInt = jSONObject.optInt("result");
                    strOptString = jSONObject.optString("errorMsg");
                } catch (Exception e11) {
                    e11.printStackTrace();
                    strOptString = null;
                }
                if (iOptInt == 1) {
                    StudentCurriculumCourseActivity.this.f22882A = true;
                    StudentCurriculumCourseActivity.this.f22921y.m46122x(this.f22950a.getLessonConfigUuid(), this.f22950a.getLessonId(), this.f22950a.getCurriculumId());
                    return;
                } else {
                    m26829b(strOptString);
                    return;
                }
            }
            if (apiResponse.m132373d()) {
                m26829b(C41628a.m168537a(apiResponse.f125856d));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCurriculumCourseActivity$t */
    public class C7227t implements InterfaceC33815h {
        public C7227t() {
        }

        @Override // i20.InterfaceC33815h
        /* renamed from: Q7 */
        public void mo26508Q7(@NonNull InterfaceC32703g refreshLayout) {
            Fragment item;
            if (StudentCurriculumCourseActivity.this.f22914r == 0 || StudentCurriculumCourseActivity.this.f22914r == 2 || StudentCurriculumCourseActivity.this.f22915s == -1 || (item = StudentCurriculumCourseActivity.this.f22918v.getItem(StudentCurriculumCourseActivity.this.f22915s)) == null) {
                return;
            }
            if (item instanceof StudentMissionFragment) {
                ((StudentMissionFragment) item).m26877X9(true);
            } else if (item instanceof StudentCourseDataFragment) {
                ((StudentCourseDataFragment) item).onRefresh();
            } else {
                StudentCurriculumCourseActivity.this.f22901e.mo121849V();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCurriculumCourseActivity$u */
    public class C7228u implements ViewPager.OnPageChangeListener {
        public C7228u() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int position) {
            StudentCurriculumCourseActivity.this.f22915s = position;
            if (position == StudentCurriculumCourseActivity.this.f22918v.m26798h(StudentCurriculumCourseActivity.this.getString(C8207R.string.student_course_knowledge))) {
                StudentCurriculumCourseActivity.this.m26681E7();
                if (StudentCurriculumCourseActivity.this.f22920x == 1) {
                    StudentCurriculumCourseActivity.this.f22905i.setVisibility(8);
                } else {
                    StudentCurriculumCourseActivity.this.f22905i.setVisibility(8);
                }
                StudentCurriculumCourseActivity.this.f22901e.mo121881n0(false);
                return;
            }
            if (position == StudentCurriculumCourseActivity.this.f22918v.m26798h(StudentCurriculumCourseActivity.this.getString(C8207R.string.student_course_mission))) {
                StudentCurriculumCourseActivity.this.f22901e.mo121881n0(true);
                StudentCurriculumCourseActivity.this.f22905i.setVisibility(8);
                if (StudentCurriculumCourseActivity.this.f22918v.getItem(position) instanceof StudentMissionFragment) {
                    StudentMissionFragment studentMissionFragment = (StudentMissionFragment) StudentCurriculumCourseActivity.this.f22918v.getItem(position);
                    if (studentMissionFragment.m26876W9()) {
                        return;
                    }
                    studentMissionFragment.m26877X9(false);
                    return;
                }
                return;
            }
            if (position != StudentCurriculumCourseActivity.this.f22918v.m26798h(StudentCurriculumCourseActivity.this.getString(C8207R.string.student_course_resource))) {
                StudentCurriculumCourseActivity.this.f22905i.setVisibility(8);
                StudentCurriculumCourseActivity.this.f22901e.mo121881n0(false);
            } else {
                if (StudentCurriculumCourseActivity.this.f22920x == 1) {
                    StudentCurriculumCourseActivity.this.f22905i.setVisibility(8);
                } else {
                    StudentCurriculumCourseActivity.this.f22905i.setVisibility(0);
                }
                StudentCurriculumCourseActivity.this.f22901e.mo121881n0(false);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int state) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCurriculumCourseActivity$v */
    public class C7229v implements CToolbar.InterfaceC8173c {
        public C7229v() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == StudentCurriculumCourseActivity.this.f22897a.getLeftAction()) {
                StudentCurriculumCourseActivity.this.onBackPressed();
            } else if (view == StudentCurriculumCourseActivity.this.f22897a.getRightAction()) {
                StudentCurriculumCourseActivity.this.m26763D6();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCurriculumCourseActivity$w */
    public class ViewOnClickListenerC7230w implements View.OnClickListener {
        public ViewOnClickListenerC7230w() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.iv_video_play) {
                StudentCurriculumCourseActivity.this.m26707U6();
            } else if (id2 == C8207R.id.reload) {
                StudentCurriculumCourseActivity.this.m26773Q6();
            } else if (id2 == C8207R.id.search_bar) {
                StudentCurriculumCourseActivity.this.m26679C6();
            } else if (id2 == C8207R.id.iv_qa) {
                StudentCurriculumCourseActivity.this.m26688I7();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCurriculumCourseActivity$x */
    public class C7231x implements Observer<C32518b<CloudMediaResponse>> {
        public C7231x() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudMediaResponse> response) {
            CloudMediaResponse cloudMediaResponse;
            if (response.m132375f()) {
                return;
            }
            if (response.m132376g() && (cloudMediaResponse = response.f125855c) != null) {
                StudentCurriculumCourseActivity.this.m26695N6(cloudMediaResponse);
            } else {
                C6518a.m23606k(StudentCurriculumCourseActivity.this, "暂时无法播放，请稍后再试!").m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCurriculumCourseActivity$y */
    public class C7232y implements Observer<C32518b<Boolean>> {
        public C7232y() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Boolean> response) {
            if (response.m132375f()) {
                StudentCurriculumCourseActivity.this.f22902f.setVisibility(0);
            } else if (Boolean.TRUE == response.f125855c) {
                StudentCurriculumCourseActivity.this.m26696N7();
            } else {
                StudentCurriculumCourseActivity.this.f22902f.setVisibility(8);
                StudentCurriculumCourseActivity.this.m26737j7();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCurriculumCourseActivity$z */
    public class C7233z implements Observer<C32518b<StudentInClazzResult>> {
        public C7233z() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<StudentInClazzResult> response) throws Resources.NotFoundException {
            StudentInClazzResult studentInClazzResult;
            boolean z11 = false;
            if (response.m132375f()) {
                StudentCurriculumCourseActivity.this.f22902f.setVisibility(0);
                return;
            }
            if (response.m132376g() && (studentInClazzResult = response.f125855c) != null) {
                StudentInClazzResult studentInClazzResult2 = studentInClazzResult;
                StudentCurriculumCourseActivity.this.m26772M7(studentInClazzResult2);
                StudentCurriculumCourseActivity.this.m26787u6(studentInClazzResult2);
                StudentCurriculumCourseActivity.this.f22914r = studentInClazzResult2.getWhetherStudentInClazz();
                StudentCurriculumCourseActivity.this.f22883B = studentInClazzResult2.getCreatetime();
                if (StudentCurriculumCourseActivity.this.f22914r != 3) {
                    StudentCurriculumCourseActivity.this.f22922z = studentInClazzResult2.getPersonid();
                    if (C26117w.m106867s(StudentCurriculumCourseActivity.this.f22909m.f23564id) || C26117w.m106852d("0", StudentCurriculumCourseActivity.this.f22909m.f23564id)) {
                        StudentCurriculumCourseActivity.this.f22909m.f23564id = studentInClazzResult2.getClazzid();
                        StudentCurriculumCourseActivity.this.f22921y.m46098A(StudentCurriculumCourseActivity.this.f22909m);
                        StudentCurriculumCourseActivity.this.f22921y.m46099B(StudentCurriculumCourseActivity.this.f22911o);
                    }
                    StudentCurriculumCourseActivity studentCurriculumCourseActivity = StudentCurriculumCourseActivity.this;
                    if (studentInClazzResult2.getWhetherStudentInClazz() == 2 || studentInClazzResult2.getWhetherStudentInClazz() == 0) {
                        z11 = true;
                    }
                    studentCurriculumCourseActivity.f22916t = z11;
                    StudentCurriculumCourseActivity.this.m26773Q6();
                    return;
                }
                StudentCurriculumCourseActivity.this.f22902f.setVisibility(8);
                StudentCurriculumCourseActivity.this.m26737j7();
                C6518a.m23606k(StudentCurriculumCourseActivity.this.getApplication(), "连接服务器失败，请稍后重试!").m23623s();
                return;
            }
            StudentCurriculumCourseActivity.this.f22902f.setVisibility(8);
            StudentCurriculumCourseActivity.this.m26752u7();
        }
    }

    /* renamed from: K6 */
    private String m26691K6(String courseid, String clazzid, String cpi, String ut2, String t11) {
        return C33964j.m137169c(String.format("courseid=%s&clazzid=%s&cpi=%s&ut=%s&t=%s%s", courseid, clazzid, cpi, ut2, t11, InterfaceC35144c.f132714f));
    }

    /* renamed from: X6 */
    private void m26713X6(String address) {
        this.f22882A = true;
        CourseCurriculumHeader courseCurriculumHeader = this.f22908l;
        Curriculum curriculum = courseCurriculumHeader != null ? courseCurriculumHeader.getCurriculum() : null;
        if (curriculum == null) {
            return;
        }
        curriculum.setLocation(address);
        m26771L7(curriculum);
        this.f22921y.m46122x(curriculum.getLessonConfigUuid(), curriculum.getLessonId(), curriculum.getCurriculumId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C6 */
    public void m26679C6() {
        Clazz clazz = this.f22909m;
        if (clazz == null || clazz.course == null) {
            return;
        }
        if (this.f22915s != this.f22918v.m26798h(getString(C8207R.string.student_course_resource))) {
            C12265d.m47318b().m47322e("course", this.f22911o);
            Intent intent = new Intent(this, (Class<?>) KnowLedgeSearchActivity.class);
            intent.putExtra("from", 0);
            intent.putExtra(C0164d.f693a, 29);
            startActivityForResult(intent, 28928);
            return;
        }
        Intent intent2 = new Intent(this, (Class<?>) ResourceDataSearchActivity.class);
        CourseArgs courseArgs = new CourseArgs();
        courseArgs.setCourseId(this.f22909m.course.f23564id);
        courseArgs.setPersonId(this.f22922z);
        courseArgs.setBusiness(this.f22911o.isMirror == 1);
        courseArgs.setClazzId(this.f22909m.f23564id);
        courseArgs.setTeacher(false);
        intent2.putExtra("courseArgs", courseArgs);
        startActivity(intent2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E7 */
    public void m26681E7() {
        Clazz clazz = this.f22909m;
        if (!clazz.course.canStudy) {
            this.f22904h.setVisibility(8);
            return;
        }
        if (clazz.isstart) {
            this.f22904h.setVisibility(8);
            return;
        }
        this.f22904h.setVisibility(0);
        this.f22904h.setText("等待开课  开课时间：" + DateUtils.getDateTimeStr(this.f22909m.begindate));
    }

    /* renamed from: G6 */
    private StudentCourseFragment m26684G6() {
        Clazz clazz = this.f22909m;
        clazz.course = this.f22911o;
        clazz.cpi = this.f22922z;
        Bundle bundle = new Bundle();
        bundle.putInt("from", this.f22912p);
        bundle.putString("knowledgeId", this.f22913q);
        bundle.putBoolean("showDivider", false);
        bundle.putInt("whetherStudentInClazz", this.f22914r);
        return StudentCourseFragment.m26603Q9(bundle);
    }

    /* renamed from: L6 */
    private CourseLazyWebFragment m26693L6(String url) {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(url);
        webViewerParams.setToolbarType(0);
        webViewerParams.setUseClientTool(0);
        return CourseLazyWebFragment.m25926s9(webViewerParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N7 */
    public void m26696N7() {
        this.f22921y.m46105g(this.f22911o.f23564id, this.f22909m.f23564id, this, new C7206a0()).observe(this, new C7233z());
    }

    /* renamed from: P6 */
    private void m26699P6() throws Resources.NotFoundException {
        if (this.f22911o.app == 1 || this.f22916t) {
            if (this.f22899c.getAdapter().getCount() > 1) {
                this.f22915s = this.f22918v.m26798h(getResources().getString(C8207R.string.student_course_knowledge));
            } else {
                this.f22915s = 0;
            }
            this.f22899c.setCurrentItem(this.f22915s);
            this.f22901e.mo121881n0(false);
            this.f22905i.setVisibility(0);
            m26734i7();
        } else {
            this.f22915s = 0;
            this.f22899c.setCurrentItem(0);
            this.f22905i.setVisibility(8);
            m26734i7();
        }
        CommonNavigator commonNavigator = new CommonNavigator(this);
        commonNavigator.setAdapter(this.f22890I);
        commonNavigator.setAdjustMode(true);
        commonNavigator.setIndicatorOnTop(true);
        this.f22898b.setNavigator(commonNavigator);
        C32994e.m134097a(this.f22898b, this.f22899c);
        this.f22898b.m156238c(this.f22915s);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R6 */
    public void m26701R6(Clazz clazz) throws InterruptedException, Resources.NotFoundException {
        Course course = clazz.course;
        String str = course == null ? "" : course.f23564id;
        if (C33960f.m137127c(str)) {
            m26739k7(clazz);
        } else {
            this.f22921y.m46120v(str, clazz.f23564id, this, new C7211d(clazz)).observe(this, new C7209c(clazz));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T6 */
    public void m26704T6() {
        this.f22921y.m46121w(this.f22914r, this.f22909m, this, new C7207b()).observe(this, new C7205a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U6 */
    public void m26707U6() {
        if (C26117w.m106867s(this.f22911o.objectid)) {
            C6518a.m23606k(this, "暂时无法播放，请稍后再试….").m23623s();
        } else {
            C6518a.m23606k(this, "正在努力加载中，请稍候...").m23617m(1).m23623s();
            C11582i0.m44510l().m44516g(this.f22911o.objectid).observe(this, new C7231x());
        }
    }

    /* renamed from: f7 */
    private void m26726f7() {
        Course course = this.f22911o;
        if (course.clazzList == null) {
            course.clazzList = new ArrayList<>();
        }
        if (this.f22911o.clazzList.isEmpty()) {
            Clazz clazz = new Clazz();
            Clazz clazz2 = this.f22909m;
            clazz.name = clazz2.name;
            clazz.f23564id = clazz2.f23564id;
            clazz.bbsid = clazz2.bbsid;
            clazz.chatid = clazz2.chatid;
            this.f22911o.clazzList.add(clazz);
        }
        String str = this.f22909m.bbsid;
        Course course2 = this.f22911o;
        startActivity(C14125v.m54290e(this, null, str, null, course2, 0, 0, course2.clazzList));
    }

    /* renamed from: g7 */
    private void m26729g7() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("class", C6928a.m25597b(this.f22909m, this.f22911o));
        new Intent(this, (Class<?>) StudentClassFragment.class).putExtras(bundle);
        C8107h.m31046a(this, StudentClassFragment.class, bundle);
    }

    /* renamed from: h7 */
    private void m26731h7(String url, int requestCode) {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(url);
        webViewerParams.setUseClientTool(2);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, requestCode);
        overridePendingTransition(0, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i7 */
    public void m26734i7() {
        if (this.f22898b.getVisibility() == 0) {
            C33968n.m137221b(new C7213f());
        }
    }

    private void initView() throws Resources.NotFoundException {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.toolbar);
        this.f22897a = cToolbar;
        ActionView rightAction = cToolbar.getRightAction();
        rightAction.setText(C8207R.string.edit);
        rightAction.setTextColor(getResources().getColor(C8207R.color.chaoxing_blue));
        rightAction.setVisibility(0);
        this.f22897a.setOnActionClickListener(this.f22888G);
        this.f22908l = (CourseCurriculumHeader) findViewById(C8207R.id.course_curriculum_header);
        this.f22897a.getRightAction().setVisibility(8);
        String title = this.f22911o.name;
        Curriculum curriculum = this.f22910n;
        if (curriculum != null) {
            title = C33960f.m137137m(curriculum.getTitle()) ? this.f22910n.getTitle() : this.f22911o.name;
        }
        this.f22897a.getTitleView().setText(title);
        TextView textView = (TextView) findViewById(C8207R.id.tv_review);
        this.f22900d = textView;
        textView.setVisibility(8);
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) findViewById(C8207R.id.refresh_layout);
        this.f22901e = smartRefreshLayout;
        smartRefreshLayout.mo121881n0(true);
        this.f22919w = (AppBarLayout) findViewById(C8207R.id.appbar);
        View viewFindViewById = findViewById(C8207R.id.loading_transparent);
        this.f22907k = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f22898b = (MagicIndicator) findViewById(C8207R.id.tabs);
        ScrollableViewPager scrollableViewPager = (ScrollableViewPager) findViewById(C8207R.id.vp_course);
        this.f22899c = scrollableViewPager;
        scrollableViewPager.setScrollable(false);
        C7208b0 c7208b0 = new C7208b0(getSupportFragmentManager(), null);
        this.f22918v = c7208b0;
        this.f22899c.setAdapter(c7208b0);
        this.f22899c.addOnPageChangeListener(this.f22887F);
        this.f22899c.setOffscreenPageLimit(5);
        this.f22902f = findViewById(C8207R.id.pbWait);
        this.f22903g = findViewById(C8207R.id.reload);
        this.f22901e.mo121848U(this.f22886E);
        this.f22904h = (TextView) findViewById(C8207R.id.open_course_time);
        StiffSearchBar stiffSearchBar = (StiffSearchBar) findViewById(C8207R.id.search_bar);
        this.f22905i = stiffSearchBar;
        stiffSearchBar.m93835c(10, 10);
        this.f22905i.setVisibility(8);
        this.f22905i.setOnClickListener(this.f22889H);
        TextView textView2 = (TextView) findViewById(C8207R.id.tv_delete_tip);
        this.f22906j = textView2;
        textView2.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j7 */
    public void m26737j7() {
        this.f22903g.setVisibility(0);
        this.f22903g.setOnClickListener(this.f22889H);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k7 */
    public void m26739k7(Clazz clazz) throws InterruptedException, Resources.NotFoundException {
        if (clazz == null) {
            this.f22902f.setVisibility(8);
            m26752u7();
            this.f22917u = false;
            return;
        }
        this.f22909m = clazz;
        this.f22902f.setVisibility(8);
        this.f22903g.setVisibility(8);
        Clazz clazz2 = this.f22909m;
        if (clazz2.course == null) {
            C6518a.m23606k(this, getResources().getString(C8207R.string.course_already_delete)).m23623s();
            C37771h.m155367z(this).m155382l(AccountManager.m97946E().m97969F().getUid(), "100000002", this.f22909m.f23564id);
            C20742j.m82062g().m82063e("100000002", this.f22909m.f23564id);
            finish();
            return;
        }
        if (clazz2.hideclazz == 1 && clazz.forbidintoclazz == 1) {
            C6518a.m23606k(this, "该班级教师已设置不可查看").m23623s();
            C37771h.m155367z(this).m155382l(AccountManager.m97946E().m97969F().getUid(), "100000002", this.f22909m.f23564id);
            C20742j.m82062g().m82063e("100000002", this.f22909m.f23564id);
            finish();
            return;
        }
        m26750t6();
        this.f22906j.setVisibility(8);
        Course course = this.f22911o;
        int i11 = course.isMirror;
        String str = course.fid;
        Clazz clazz3 = this.f22909m;
        Course course2 = clazz3.course;
        this.f22911o = course2;
        course2.isMirror = i11;
        course2.fid = str;
        if (!this.f22916t) {
            this.f22921y.m46123y(clazz3);
            C11559b.m44301l(this).m44309n(this.f22909m, this.f22911o);
        }
        this.f22921y.m46099B(this.f22911o);
        this.f22921y.m46098A(this.f22909m);
        m26782o7();
        m26681E7();
        m26755v7();
        this.f22917u = true;
    }

    /* renamed from: s6 */
    private void m26748s6() {
        StudentCourseViewModel studentCourseViewModel = this.f22921y;
        Course course = this.f22911o;
        studentCourseViewModel.m46104f(course.isMirror, course.fid).observe(this, new C7232y());
    }

    /* renamed from: t6 */
    private void m26750t6() {
        CourseSetting.Setting setting;
        CourseSetting courseSetting = this.f22909m.course.coursesetting;
        if (courseSetting == null || courseSetting.getData() == null || this.f22909m.course.coursesetting.getData().isEmpty() || (setting = this.f22909m.course.coursesetting.getData().get(0)) == null || setting.getCoursefacecheck() != 1) {
            return;
        }
        m26731h7(C40492a.m164655F0(this.f22911o.f23564id, this.f22909m.f23564id, this.f22922z), 28930);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u7 */
    public void m26752u7() throws Resources.NotFoundException {
        this.f22897a.getRightAction().setVisibility(0);
        Bundle bundle = new Bundle();
        bundle.putInt("from", this.f22912p);
        bundle.putString("classId", this.f22909m.f23564id);
        bundle.putBoolean("showDivider", false);
        bundle.putParcelable("authority", this.f22884C);
        bundle.putString("joinClazzTime", this.f22883B);
        this.f22918v.m26797f(StudentMissionFragment.m26835aa(bundle), getResources().getString(C8207R.string.student_course_mission));
        this.f22918v.m26797f(m26684G6(), getResources().getString(C8207R.string.student_course_knowledge));
        this.f22918v.m26797f(m26686H6(), getResources().getString(C8207R.string.student_course_detail));
        this.f22898b.setVisibility(0);
        this.f22918v.notifyDataSetChanged();
        m26699P6();
        Clazz clazz = this.f22909m;
        int i11 = clazz.state;
        if (i11 != 1 && clazz.isfiled != 1) {
            this.f22900d.setVisibility(8);
            return;
        }
        if (i11 == 1) {
            this.f22900d.setText(getResources().getString(C8207R.string.review_class_chapter));
        }
        if (this.f22909m.isfiled == 1) {
            this.f22900d.setText(getResources().getString(C8207R.string.end_class_chapter));
        }
        this.f22900d.setVisibility(0);
    }

    /* renamed from: v6 */
    private VideoItem m26754v6(String hdUrl, String objectId) {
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

    /* renamed from: v7 */
    private void m26755v7() throws Resources.NotFoundException {
        this.f22897a.getRightAction2().setVisibility(0);
        if (this.f22909m.isfiled == 1) {
            this.f22918v.m26797f(m26684G6(), getResources().getString(C8207R.string.student_course_knowledge));
            this.f22918v.m26797f(m26686H6(), getResources().getString(C8207R.string.student_course_detail));
            CourseAuthority courseAuthority = this.f22884C;
            if (courseAuthority != null && courseAuthority.getExpandreadstate() == 1) {
                C7208b0 c7208b0 = this.f22918v;
                String str = this.f22911o.f23564id;
                Clazz clazz = this.f22909m;
                c7208b0.m26797f(m26693L6(C40492a.m164650E0(str, clazz.f23564id, clazz.course.personid)), getResources().getString(C8207R.string.student_course_expand_read));
            }
            this.f22898b.setVisibility(0);
        } else if (this.f22916t) {
            this.f22918v.m26797f(m26684G6(), getResources().getString(C8207R.string.student_course_knowledge));
            this.f22898b.setVisibility(8);
            this.f22897a.getRightAction2().setVisibility(8);
        } else {
            CourseAuthority courseAuthority2 = this.f22884C;
            if (courseAuthority2 != null && courseAuthority2.getPhoneTask() == 1) {
                Bundle bundle = new Bundle();
                bundle.putInt("from", this.f22912p);
                bundle.putString("classId", this.f22909m.f23564id);
                bundle.putParcelable("authority", this.f22884C);
                bundle.putString("joinClazzTime", this.f22883B);
                this.f22918v.m26797f(StudentMissionFragment.m26835aa(bundle), getResources().getString(C8207R.string.student_course_mission));
            }
            CourseAuthority courseAuthority3 = this.f22884C;
            if (courseAuthority3 != null && courseAuthority3.getKnowledgeMap() == 1) {
                C7208b0 c7208b02 = this.f22918v;
                Clazz clazz2 = this.f22909m;
                String str2 = clazz2.f23564id;
                String str3 = clazz2.course.f23564id;
                String str4 = this.f22922z;
                c7208b02.m26797f(m26693L6(C35143b.m139389n(str2, str3, str4, clazz2.bbsid, str4)), getString(C8207R.string.student_course_knowledge_graph));
            }
            CourseAuthority courseAuthority4 = this.f22884C;
            if (courseAuthority4 != null && courseAuthority4.getPhoneChapter() == 1) {
                this.f22918v.m26797f(m26684G6(), getResources().getString(C8207R.string.student_course_knowledge));
            }
            CourseAuthority courseAuthority5 = this.f22884C;
            if (courseAuthority5 != null && courseAuthority5.getExpandreadstate() == 1) {
                this.f22918v.m26797f(m26693L6(C40492a.m164650E0(this.f22911o.f23564id, this.f22909m.f23564id, this.f22922z)), getResources().getString(C8207R.string.student_course_expand_read));
            }
            if (this.f22911o.containsAppInfo(15)) {
                long time = new Date().getTime();
                Clazz clazz3 = this.f22909m;
                String strM26691K6 = m26691K6(clazz3.course.f23564id, clazz3.f23564id, this.f22922z, "s", time + "");
                C7208b0 c7208b03 = this.f22918v;
                Clazz clazz4 = this.f22909m;
                c7208b03.m26797f(m26693L6(C35143b.m139395t(clazz4.course.f23564id, clazz4.f23564id, this.f22922z, "s", time + "", strM26691K6)), getResources().getString(C8207R.string.student_course_train));
            }
            CourseAuthority courseAuthority6 = this.f22884C;
            if (courseAuthority6 != null && courseAuthority6.getPhoneMore() == 1) {
                this.f22918v.m26797f(m26686H6(), getResources().getString(C8207R.string.student_course_detail));
            }
            if (this.f22918v.getCount() > 1) {
                this.f22898b.setVisibility(0);
            } else {
                this.f22898b.setVisibility(8);
            }
        }
        this.f22918v.notifyDataSetChanged();
        m26699P6();
        Clazz clazz5 = this.f22909m;
        int i11 = clazz5.state;
        if (i11 == 1 || clazz5.isfiled == 1) {
            if (i11 == 1) {
                this.f22900d.setText(getResources().getString(C8207R.string.review_class_chapter));
            }
            if (this.f22909m.isfiled == 1) {
                this.f22900d.setText(getResources().getString(C8207R.string.end_class_chapter));
            }
            this.f22900d.setVisibility(0);
            return;
        }
        if (this.f22914r != 2) {
            this.f22900d.setVisibility(8);
        } else {
            this.f22900d.setText(getResources().getString(C8207R.string.review_no_class_chapter));
            this.f22900d.setVisibility(0);
        }
    }

    /* renamed from: A6 */
    public final void m26761A6() {
        C18599q.m73202F(this, null, 14, null, false, false, true, true, f22878Y, "", "", "{\n    \"insertMethod\": \"zss_editor.insertMethod({\\\"methodType\\\":\\\"method_other\\\"})\"\n}");
    }

    /* renamed from: B6 */
    public final void m26762B6() {
        this.f22921y.m46107i("《" + this.f22911o.name + "》" + this.f22909m.name, AccountManager.m97946E().m97969F().getPuid()).observe(this, new C7222o());
    }

    /* renamed from: D6 */
    public final void m26763D6() {
        Curriculum curriculum = this.f22910n;
        if (curriculum == null || !C33960f.m137137m(curriculum.getEditUrl())) {
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUseClientTool(2);
        webViewerParams.setUrl(this.f22910n.getEditUrl());
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, 28931);
    }

    /* renamed from: D7 */
    public final void m26764D7(Curriculum curriculum) {
        if (this.f22892K == null) {
            this.f22892K = new DialogC37457a(this);
        }
        this.f22892K.m153895q(curriculum);
        this.f22892K.m153897s(false);
        this.f22892K.m153900v(new C7216i());
        this.f22892K.show();
    }

    /* renamed from: E6 */
    public final BottomItem m26765E6(String title, int icon) {
        BottomItem bottomItem = new BottomItem();
        bottomItem.setTitle(title);
        bottomItem.setLeft(icon);
        return bottomItem;
    }

    /* renamed from: F6 */
    public final List<BottomItem> m26766F6() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(m26765E6(getResources().getString(C8207R.string.curriculum_chaoxing_class), C8207R.drawable.icon_curriculum_chaoxing_class));
        arrayList.add(m26765E6(getResources().getString(C8207R.string.curriculum_tecent_metting), C8207R.drawable.icon_curriculum_tecent_metting));
        arrayList.add(m26765E6(getResources().getString(C8207R.string.curriculum_dingding), C8207R.drawable.icon_curriculum_dingding));
        arrayList.add(m26765E6(getResources().getString(C8207R.string.curriculum_other), C8207R.drawable.icon_curriculum_other));
        return arrayList;
    }

    /* renamed from: F7 */
    public final void m26767F7() {
        if (this.f22893L == null) {
            C37458b c37458b = new C37458b();
            this.f22893L = c37458b;
            c37458b.m153916m(this, m26766F6(), "选择线上教学方式");
            this.f22893L.m153913j(new C7219l());
        }
        this.f22893L.m153914k(this.f22897a);
    }

    /* renamed from: G7 */
    public void m26768G7() {
        if (this.f22915s != this.f22918v.m26798h(getString(C8207R.string.student_course_knowledge)) || this.f22905i.getVisibility() == 0) {
            return;
        }
        this.f22905i.setVisibility(0);
    }

    /* renamed from: K7 */
    public final void m26770K7(String position, String onlinePosition) {
        if (this.f22910n == null) {
            return;
        }
        ChaoXingClass chaoXingClass = this.f22895N;
        String qrcode = chaoXingClass != null ? chaoXingClass.getQrcode() : null;
        HashMap<String, String> map = new HashMap<>();
        if (C33960f.m137137m(position)) {
            map.put("location", position);
        }
        if (C33960f.m137137m(onlinePosition)) {
            map.put("onlineLocation", onlinePosition);
        }
        if (C33960f.m137137m(this.f22896O)) {
            map.put("onlineLocationNoteCid", this.f22896O);
        }
        if (C33960f.m137137m(this.f22894M)) {
            map.put("onlineLocationUrl", this.f22894M);
        }
        if (C33960f.m137137m(qrcode)) {
            map.put(C8560b.f28103g0, qrcode);
        }
        map.put("puid", AccountManager.m97946E().m97969F().getPuid());
        map.put("lessonConfigUuid", this.f22910n.getLessonConfigUuid());
        map.put("lessonId", this.f22910n.getLessonId());
        map.put("updateLocationType", "0");
        if (!StringUtils.isEmpty(this.f22910n.getCurriculumId())) {
            map.put("curriculumId", this.f22910n.getCurriculumId());
        }
        this.f22921y.m46101D(map).observe(this, new C7217j());
    }

    /* renamed from: L7 */
    public final void m26771L7(Curriculum curriculum) {
        this.f22892K.m153895q(curriculum);
        this.f22892K.m153903y();
        if (this.f22892K.isShowing()) {
            return;
        }
        this.f22892K.show();
    }

    /* renamed from: M7 */
    public final void m26772M7(StudentInClazzResult inClazzResult) {
        if (inClazzResult == null || inClazzResult.getUpdatePersonId() != 1) {
            return;
        }
        C21097f.m83252H().m83271K(C8104e.m30969l().m30979m(), this);
    }

    /* renamed from: Q6 */
    public void m26773Q6() {
        this.f22902f.setVisibility(0);
        m26704T6();
    }

    /* renamed from: S6 */
    public final void m26774S6() {
        Curriculum curriculum = this.f22910n;
        if (curriculum != null) {
            this.f22921y.m46122x(curriculum.getLessonConfigUuid(), this.f22910n.getLessonId(), this.f22910n.getCurriculumId());
        }
    }

    /* renamed from: V6 */
    public final void m26775V6() {
        this.f22921y.m46111m().observe(this, new C7224q());
    }

    /* renamed from: W6 */
    public final void m26776W6() {
        this.f22921y.m46119u().observe(this, new C7214g());
    }

    /* renamed from: Y6 */
    public void m26777Y6() {
        this.f22901e.mo121849V();
    }

    /* renamed from: Z6 */
    public final void m26778Z6() {
        Intent intent = new Intent(this, (Class<?>) ShowNoteActivity.class);
        intent.putExtra("courseId", this.f22911o.f23564id);
        Clazz clazz = this.f22909m;
        if (clazz != null) {
            intent.putExtra("classId", clazz.f23564id);
        }
        intent.putExtra("editorName", this.f22911o.name);
        intent.putExtra("teachPlanId", this.f22910n.getTeachPlanId());
        intent.putExtra("role", this.f22911o.role);
        intent.putExtra(C10883e.f36843a, C10883e.f36860i0);
        startActivity(intent);
    }

    /* renamed from: c7 */
    public final void m26779c7(String url) {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(url);
        webViewerParams.setUseClientTool(2);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, f22881b0);
    }

    /* renamed from: e7 */
    public void m26780e7() {
        if (this.f22911o == null) {
            return;
        }
        Intent intent = new Intent(this, (Class<?>) TeacherCourseActivity.class);
        Course course = this.f22911o;
        if (course.isMirror == 1) {
            C8528c.m32296c(course.fid);
        } else {
            C40267b.m163477b(null, null, null, null, null, null);
        }
        C12265d.m47318b().m47322e("course", this.f22911o);
        startActivity(intent);
    }

    /* renamed from: m7 */
    public final void m26781m7() {
        Curriculum curriculum = this.f22910n;
        if (curriculum == null || curriculum.getShowZhiBoButton() != 1 || this.f22910n.getZhiBoButton() == null || this.f22910n.getZhiBoButton().getCode() == 3) {
            return;
        }
        this.f22921y.m46124z(this.f22910n.getLessonConfigUuid(), this.f22910n.getLessonId(), this.f22910n.getCurriculumId());
    }

    /* renamed from: o7 */
    public final void m26782o7() {
        this.f22908l.m45881f(this.f22910n, false);
        this.f22908l.setOnOptionListener(new C7215h());
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (!this.f22882A) {
            super.onBackPressed();
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("curriculumChanged", this.f22882A);
        setResult(-1, intent);
        finish();
    }

    @Override // com.chaoxing.library.app.BaseActivity, com.chaoxing.library.app.InterfaceC8100a
    public boolean onReceiveMessage(int what, Bundle message) {
        if (message == null) {
            return true;
        }
        try {
            JSONObject jSONObject = new JSONObject(message.getString("value"));
            String strOptString = jSONObject.optString(C39569b.a.f143600m);
            String strOptString2 = jSONObject.optString("typeflag");
            if (C23252g.f85772y.equals(strOptString2)) {
                if (jSONObject.optInt("agreed", 0) == 0) {
                    finish();
                }
                if (C8104e.m30969l().m30980n() == null) {
                    return true;
                }
                C8104e.m30969l().m30980n().finish();
                return true;
            }
            if (C23252g.f85746C.equals(strOptString2)) {
                m26713X6(new JSONObject(strOptString).optString("address"));
                return true;
            }
            if (C23252g.f85747D.equals(strOptString2)) {
                JSONObject jSONObjectOptJSONObject = new JSONObject(strOptString).optJSONObject("meetInfo");
                m26789x6(jSONObjectOptJSONObject.optString("uuid"), jSONObjectOptJSONObject.optString("title"), jSONObjectOptJSONObject.optString("qrcode"));
                return true;
            }
            ComponentCallbacks2 componentCallbacks2PreviousActivity = previousActivity();
            if (!(componentCallbacks2PreviousActivity instanceof InterfaceC8100a)) {
                return true;
            }
            ((InterfaceC8100a) componentCallbacks2PreviousActivity).sendMessage(14720, message);
            return true;
        } catch (Exception e11) {
            e11.printStackTrace();
            return true;
        }
    }

    /* renamed from: p7 */
    public final void m26783p7() {
        Curriculum curriculum;
        Curriculum value = this.f22921y.m46111m().getValue();
        if (value != null) {
            if (C33960f.m137127c(value.getEditUrl()) && (curriculum = this.f22910n) != null) {
                value.setEditUrl(curriculum.getEditUrl());
                value.setAttendanceUrl(this.f22910n.getAttendanceUrl());
                value.setHasLocationHistory(this.f22910n.getHasLocationHistory());
                value.setSupportCXMeet(this.f22910n.getSupportCXMeet());
                value.setSupportTXMeet(this.f22910n.getSupportTXMeet());
                value.setShowPunchButton(this.f22910n.getShowPunchButton());
                value.setPunchButton(this.f22910n.getPunchButton());
                value.setShowZhiBoButton(this.f22910n.getShowZhiBoButton());
                value.setZhiBoButton(this.f22910n.getZhiBoButton());
                value.setOnlineWayList(this.f22910n.getOnlineWayList());
                value.setClassRoomLive(this.f22910n.getClassRoomLive());
                value.setCustomList(this.f22910n.getCustomList());
                value.setUnitNoteUrl(this.f22910n.getUnitNoteUrl());
            }
            this.f22910n = value;
            CourseCurriculumHeader courseCurriculumHeader = this.f22908l;
            courseCurriculumHeader.m45881f(value, courseCurriculumHeader.m45882g());
        }
    }

    /* renamed from: q6 */
    public final void m26784q6(String noteId) {
        CourseCurriculumHeader courseCurriculumHeader = this.f22908l;
        Curriculum curriculum = courseCurriculumHeader != null ? courseCurriculumHeader.getCurriculum() : null;
        if (curriculum == null) {
            return;
        }
        this.f22921y.m46102d(curriculum.getLessonId(), curriculum.getLessonConfigUuid(), noteId, curriculum.getCurriculumId()).observe(this, new C7226s(curriculum));
    }

    /* renamed from: r6 */
    public final void m26785r6() {
        this.f22921y.m46103e(AccountManager.m97946E().m97969F().getPuid(), AccountManager.m97946E().m97969F().getFid()).observe(this, new C7221n());
    }

    /* renamed from: r7 */
    public void m26786r7(int unReadMissionCount) {
        this.f22891J = unReadMissionCount;
        this.f22890I.m136930e();
    }

    /* renamed from: w6 */
    public final void m26788w6() {
        this.f22921y.m46106h(this.f22911o.f23564id, this.f22909m.f23564id, "《" + this.f22911o.name + "》" + this.f22909m.name, AccountManager.m97946E().m97969F().getPuid()).observe(this, new C7223p());
    }

    /* renamed from: x6 */
    public void m26789x6(String uuid, String title, String qrcode) {
        ChaoXingClass chaoXingClass = new ChaoXingClass();
        this.f22895N = chaoXingClass;
        chaoXingClass.setUuid(uuid);
        this.f22895N.setTitle(title);
        this.f22895N.setQrcode(qrcode);
        this.f22892K.m153894p(this.f22895N);
        if (this.f22892K.isShowing()) {
            return;
        }
        this.f22892K.show();
    }

    /* renamed from: x7 */
    public final void m26790x7(BottomItem item) {
        DialogC37459c dialogC37459c = new DialogC37459c(this);
        dialogC37459c.m153925i(item.getTitle(), "输入" + item.getTitle() + "地址");
        dialogC37459c.show();
        dialogC37459c.m153923g(new C7220m(item));
    }

    /* renamed from: y6 */
    public final void m26791y6() {
        C18599q.m73202F(this, null, 14, null, false, false, true, true, f22877X, "", "", "{\n    \"insertMethod\": \"zss_editor.insertMethod({\\\"methodType\\\":\\\"method_dingding\\\"})\"\n}");
    }

    /* renamed from: z6 */
    public void m26792z6(int type) {
        CourseCurriculumHeader courseCurriculumHeader = this.f22908l;
        Curriculum curriculum = courseCurriculumHeader != null ? courseCurriculumHeader.getCurriculum() : null;
        if (curriculum == null) {
            return;
        }
        String attachmentArr = curriculum.getAttachmentArr();
        ArrayList arrayList = C33960f.m137127c(attachmentArr) ? null : (ArrayList) C0133a.m638c(attachmentArr, new C7225r().m2969g());
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        C18599q.m73202F(this, null, type, arrayList, false, false, true, true, f22876W, curriculum.getCourseNoteContent(), curriculum.getCourseNoteTitle(), null);
    }

    /* renamed from: H6 */
    private StudentCourseMoreFragment m26686H6() {
        StudentCourseMoreFragment studentCourseMoreFragmentM26645I9 = StudentCourseMoreFragment.m26645I9();
        Bundle bundle = new Bundle();
        bundle.putBoolean("showDivider", false);
        bundle.putParcelable("authority", this.f22884C);
        studentCourseMoreFragmentM26645I9.setArguments(bundle);
        return studentCourseMoreFragmentM26645I9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I7 */
    public void m26688I7() {
        String str = String.format(C40492a.m164757d2(), this.f22909m.course.f23564id);
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setTitle("答疑");
        webViewerParams.setUseClientTool(2);
        webViewerParams.setUrl(str);
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N6 */
    public void m26695N6(CloudMediaResponse cloudMediaResponse) {
        String hd2;
        if (cloudMediaResponse.getResult()) {
            CloudVideoObject data = cloudMediaResponse.getData();
            Intent intent = new Intent(this, (Class<?>) ExtendPlayerActivity.class);
            if (data != null) {
                hd2 = data.getHd();
                if (C26117w.m106867s(hd2)) {
                    hd2 = data.getSd();
                }
            } else {
                hd2 = "";
            }
            if (C26117w.m106867s(hd2)) {
                C6518a.m23606k(this, "获取视频播放地址出错！").m23623s();
                return;
            }
            VideoItem videoItemM26754v6 = m26754v6(hd2, this.f22911o.objectid);
            Bundle bundle = new Bundle();
            bundle.putParcelable("videoItem", videoItemM26754v6);
            bundle.putBoolean("videoCompleteExist", true);
            intent.putExtras(bundle);
            startActivity(intent);
            return;
        }
        C6518a.m23606k(this, "获取视频播放地址出错！").m23623s();
    }

    /* renamed from: J7 */
    public final void m26769J7() {
        m26775V6();
        m26776W6();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        int intExtra;
        Attachment attachment;
        Attachment attachment2;
        String cid;
        Fragment item;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 28928) {
            if (resultCode == -1 && data != null) {
                Knowledge knowledge = (Knowledge) data.getSerializableExtra("knowledge");
                int i11 = this.f22915s;
                if (this.f22899c.getAdapter().getCount() > i11 && (item = ((FragmentStatePagerAdapter) this.f22899c.getAdapter()).getItem(i11)) != null && (item instanceof StudentCourseFragment) && item.isAdded()) {
                    ((StudentCourseFragment) item).m26631S9(knowledge);
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode != 28931 && requestCode != 28930) {
            if (requestCode == 28932) {
                if (resultCode == -1 && data != null && (attachment2 = (Attachment) data.getParcelableExtra("noteAttachment")) != null && attachment2.getAtt_note() != null && (cid = attachment2.getAtt_note().getCid()) != null) {
                    m26784q6(cid);
                    return;
                }
                return;
            }
            if (requestCode != 28934 && requestCode != 28936 && requestCode != 28933) {
                if (requestCode == 28935) {
                    if (!this.f22892K.isShowing()) {
                        this.f22892K.show();
                        return;
                    }
                    return;
                } else {
                    if (requestCode == 28937 && resultCode == -1) {
                        m26785r6();
                        return;
                    }
                    return;
                }
            }
            if (resultCode == -1 && data != null && (attachment = (Attachment) data.getParcelableExtra("noteAttachment")) != null && attachment.getAtt_note() != null) {
                this.f22896O = attachment.getAtt_note().getCid();
                this.f22892K.m153899u(attachment.getAtt_note().getTitle());
            }
            if (!this.f22892K.isShowing()) {
                this.f22892K.show();
                return;
            }
            return;
        }
        if (data != null && (intExtra = data.getIntExtra("level", -1)) != -1 && intExtra > 0) {
            data.putExtra("level", intExtra - 1);
            setResult(-1, data);
            finish();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) throws Resources.NotFoundException {
        Course course;
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_student_curriculum_course);
        MobclickAgent.onEvent(this, "openStudentCourse");
        this.f22913q = getIntent().getStringExtra("knowledgeId");
        this.f22912p = getIntent().getIntExtra("from", 0);
        Curriculum curriculum = (Curriculum) getIntent().getParcelableExtra("curriculum");
        this.f22910n = curriculum;
        if (curriculum != null) {
            Clazz clazz = new Clazz();
            this.f22909m = clazz;
            clazz.name = this.f22910n.getClassName();
            this.f22909m.f23564id = this.f22910n.getClassId();
            Course course2 = new Course();
            course2.f23564id = this.f22910n.getCourseId();
            course2.name = this.f22910n.getCourseName();
            course2.fid = this.f22910n.getFid();
            course2.isMirror = this.f22910n.getIsMirror();
            this.f22909m.course = course2;
        }
        Clazz clazz2 = this.f22909m;
        if (clazz2 != null && (course = clazz2.course) != null) {
            this.f22911o = course;
            StudentCourseViewModel studentCourseViewModel = (StudentCourseViewModel) new ViewModelProvider(this).get(StudentCourseViewModel.class);
            this.f22921y = studentCourseViewModel;
            studentCourseViewModel.m46098A(this.f22909m);
            this.f22921y.m46099B(this.f22911o);
            initView();
            m26759y7();
            if (this.f22911o.isMirror == 1) {
                m26748s6();
            } else {
                m26696N7();
            }
            m26774S6();
            m26769J7();
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        C6518a.m23606k(this, "未获取到参数").m23623s();
        finish();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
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
        super.onResume();
        m26781m7();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    /* renamed from: u6 */
    public final void m26787u6(StudentInClazzResult inClazzResult) {
        String str;
        String personid;
        if (inClazzResult.getWhetherStudentInClazz() == 1 && inClazzResult.getPopupagreement() == 1) {
            Course course = this.f22911o;
            String str2 = "";
            if (course == null) {
                str = "";
            } else {
                str = course.f23564id;
            }
            Clazz clazz = this.f22909m;
            if (clazz != null) {
                str2 = clazz.f23564id;
            }
            if (C26117w.m106867s(inClazzResult.getPersonid())) {
                personid = "0";
            } else {
                personid = inClazzResult.getPersonid();
            }
            m26731h7(C35143b.m139378c(str, str2, personid), 28929);
        }
    }

    /* renamed from: M6 */
    private void m26694M6(Result data) {
    }

    /* renamed from: y7 */
    private void m26759y7() {
    }
}
