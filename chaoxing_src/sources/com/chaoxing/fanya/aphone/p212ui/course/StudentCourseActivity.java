package com.chaoxing.fanya.aphone.p212ui.course;

import am.C0164d;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager.widget.ViewPager;
import com.android.common.utils.DateUtils;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.aicore.coze.CozeCourse;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.C5993c;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.aphone.C6928a;
import com.chaoxing.fanya.aphone.C6929b;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.CourseLazyWebFragment;
import com.chaoxing.fanya.aphone.p212ui.course.MyAlarmReceiver;
import com.chaoxing.fanya.aphone.view.tablayout.ScaleTransitionPagerTitleView;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.CourseSetting;
import com.chaoxing.fanya.common.model.Knowledge;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.app.InterfaceC8100a;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.clouddisk.CloudVideoObject;
import com.chaoxing.mobile.clouddisk.bean.CloudMediaResponse;
import com.chaoxing.mobile.course.C11516a;
import com.chaoxing.mobile.course.bean.AIAssistantImage;
import com.chaoxing.mobile.course.bean.CozeAuth;
import com.chaoxing.mobile.course.bean.ResponseStatus;
import com.chaoxing.mobile.course.bean.StudentInClazzResult;
import com.chaoxing.mobile.course.bean.TimeTipGreeting;
import com.chaoxing.mobile.course.p225ui.view.FloatingAIAssistantView;
import com.chaoxing.mobile.course.persistence.C11559b;
import com.chaoxing.mobile.course.persistence.C11582i0;
import com.chaoxing.mobile.course.viewmodel.StudentCourseViewModel;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.fanya.CourseAuthority;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.recent.C20742j;
import com.chaoxing.mobile.resource.C21097f;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.jsprotocal.web.C23252g;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.mobile.widget.ScrollableViewPager;
import com.chaoxing.mobile.widget.StiffSearchBar;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.chaoxing.videoplayer.C24946R;
import com.chaoxing.videoplayer.model.ClarityItem;
import com.chaoxing.videoplayer.model.VideoAddress;
import com.chaoxing.videoplayer.model.VideoItem;
import com.chaoxing.videoplayer.simple.ExtendPlayerActivity;
import com.chaoxing.webkit.WebLink;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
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
import io.noties.markwon.image.C34306j;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.security.NoSuchAlgorithmException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import jm.C35163c;
import k80.C35286a;
import ml.C37771h;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.badge.BadgeAnchor;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.badge.BadgePagerTitleView;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;
import p005a4.InterfaceC0070f;
import p1144z3.AbstractC41852e;
import p514df.C32572r;
import p678j9.C35109t;
import p684jg.C35143b;
import p684jg.InterfaceC35144c;
import p983ub.C40492a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class StudentCourseActivity extends BaseActivity {

    /* renamed from: Q */
    public static final int f22646Q = 0;

    /* renamed from: R */
    public static final int f22647R = 1;

    /* renamed from: S */
    public static final int f22648S = 2;

    /* renamed from: T */
    public static final int f22649T = 28928;

    /* renamed from: U */
    public static final int f22650U = 28929;

    /* renamed from: V */
    public static final int f22651V = 28930;

    /* renamed from: W */
    public static final int f22652W = 1;

    /* renamed from: A */
    public C7169z f22653A;

    /* renamed from: B */
    public AppBarLayout f22654B;

    /* renamed from: D */
    public StudentCourseViewModel f22656D;

    /* renamed from: E */
    public String f22657E;

    /* renamed from: F */
    public String f22658F;

    /* renamed from: G */
    public CourseAuthority f22659G;

    /* renamed from: H */
    public StudentInClazzResult f22660H;

    /* renamed from: a */
    public CToolbar f22669a;

    /* renamed from: b */
    public ImageView f22670b;

    /* renamed from: c */
    public ImageView f22671c;

    /* renamed from: d */
    public MagicIndicator f22672d;

    /* renamed from: e */
    public ScrollableViewPager f22673e;

    /* renamed from: f */
    public TextView f22674f;

    /* renamed from: g */
    public SmartRefreshLayout f22675g;

    /* renamed from: h */
    public View f22676h;

    /* renamed from: i */
    public View f22677i;

    /* renamed from: j */
    public TextView f22678j;

    /* renamed from: k */
    public StiffSearchBar f22679k;

    /* renamed from: l */
    public TextView f22680l;

    /* renamed from: m */
    public TextView f22681m;

    /* renamed from: n */
    public TextView f22682n;

    /* renamed from: o */
    public ImageView f22683o;

    /* renamed from: p */
    public FloatingAIAssistantView f22684p;

    /* renamed from: q */
    public View f22685q;

    /* renamed from: r */
    public View f22686r;

    /* renamed from: s */
    public Clazz f22687s;

    /* renamed from: t */
    public Course f22688t;

    /* renamed from: u */
    public int f22689u;

    /* renamed from: v */
    public String f22690v;

    /* renamed from: y */
    public boolean f22693y;

    /* renamed from: w */
    public int f22691w = 0;

    /* renamed from: x */
    public int f22692x = 0;

    /* renamed from: z */
    public boolean f22694z = false;

    /* renamed from: C */
    public int f22655C = 0;

    /* renamed from: I */
    public AppBarLayout.OnOffsetChangedListener f22661I = new C7161r();

    /* renamed from: J */
    public InterfaceC33815h f22662J = new C7162s();

    /* renamed from: K */
    public ViewPager.OnPageChangeListener f22663K = new C7163t();

    /* renamed from: L */
    public CToolbar.InterfaceC8173c f22664L = new C7164u();

    /* renamed from: M */
    public View.OnClickListener f22665M = new ViewOnClickListenerC7165v();

    /* renamed from: N */
    public AbstractC33877a f22666N = new C7158o();

    /* renamed from: O */
    public int f22667O = 0;

    /* renamed from: P */
    public final Handler f22668P = new Handler(new C7160q());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseActivity$a */
    public class C7143a implements InterfaceC22118e {
        public C7143a() {
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            StudentCourseActivity.this.m26482g7();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseActivity$a0 */
    public class C7144a0 implements SensorEventListener {
        public C7144a0() {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent event) {
            if (event.sensor.getType() == 1) {
                float[] fArr = event.values;
                float f11 = fArr[0];
                float f12 = fArr[1];
                float f13 = fArr[2];
                if ((Math.abs(f11) > 17.0f || Math.abs(f12) > 17.0f || Math.abs(f13) > 17.0f) && !C11516a.m44203g().m44207j()) {
                    C11516a.m44203g().m44209l(StudentCourseActivity.this);
                }
            }
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int accuracy) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseActivity$b */
    public class C7145b implements Observer<Clazz> {
        public C7145b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Clazz clazz) throws InterruptedException, Resources.NotFoundException {
            if (clazz != null) {
                StudentCourseActivity.this.m26456B6(clazz);
            } else {
                StudentCourseActivity studentCourseActivity = StudentCourseActivity.this;
                studentCourseActivity.m26467Q6(studentCourseActivity.f22687s);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseActivity$c */
    public class C7146c implements InterfaceC22118e {
        public C7146c() {
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            StudentCourseActivity.this.m26457C6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseActivity$d */
    public class C7147d implements Observer<CourseAuthority> {

        /* renamed from: a */
        public final /* synthetic */ Clazz f22699a;

        public C7147d(final Clazz val$clazz) {
            this.f22699a = val$clazz;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CourseAuthority courseAuthority) throws InterruptedException, Resources.NotFoundException {
            StudentCourseActivity.this.f22659G = courseAuthority;
            StudentCourseActivity.this.m26467Q6(this.f22699a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseActivity$e */
    public class C7148e implements InterfaceC22118e {

        /* renamed from: a */
        public final /* synthetic */ Clazz f22701a;

        public C7148e(final Clazz val$clazz) {
            this.f22701a = val$clazz;
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() throws InterruptedException, Resources.NotFoundException {
            StudentCourseActivity.this.m26456B6(this.f22701a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseActivity$f */
    public class C7149f implements Observer<C35109t<CourseBaseResponse<CozeAuth>>> {
        public C7149f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C35109t<CourseBaseResponse<CozeAuth>> response) {
            if (response.isSuccessful() && response.m139286g().isStatus() && response.m139286g().getData() != null) {
                if (response.m139286g().getData().isShowAiAssistant() && StudentCourseActivity.this.f22691w == 1) {
                    StudentCourseActivity.this.f22669a.getRightAction().setVisibility(0);
                } else {
                    StudentCourseActivity.this.f22669a.getRightAction().setVisibility(8);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseActivity$g */
    public class C7150g implements InterfaceC22118e {
        public C7150g() {
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            StudentCourseActivity.this.m26488o6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseActivity$h */
    public class C7151h implements Observer<C32518b<ResponseStatus<AIAssistantImage>>> {
        public C7151h() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<ResponseStatus<AIAssistantImage>> response) {
            ResponseStatus<AIAssistantImage> responseStatus;
            if (!response.m132375f() && response.m132376g() && (responseStatus = response.f125855c) != null) {
                StudentCourseActivity.this.m26495v6(responseStatus);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseActivity$i */
    public class C7152i implements Observer<C32518b<ResponseStatus<AIAssistantImage>>> {
        public C7152i() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<ResponseStatus<AIAssistantImage>> response) {
            ResponseStatus<AIAssistantImage> responseStatus;
            if (!response.m132375f() && response.m132376g() && (responseStatus = response.f125855c) != null) {
                StudentCourseActivity.this.m26495v6(responseStatus);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseActivity$j */
    public class C7153j implements MyAlarmReceiver.InterfaceC7117a {
        public C7153j() {
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.MyAlarmReceiver.InterfaceC7117a
        public void callback() {
            StudentCourseActivity.this.m26487n6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseActivity$k */
    public class C7154k implements FloatingAIAssistantView.InterfaceC11945b {
        public C7154k() {
        }

        @Override // com.chaoxing.mobile.course.p225ui.view.FloatingAIAssistantView.InterfaceC11945b
        public void onClick() throws NoSuchAlgorithmException, UnsupportedEncodingException {
            StudentCourseActivity.this.m26460F6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseActivity$l */
    public class C7155l implements Observer<C32518b<ResponseStatus<TimeTipGreeting>>> {
        public C7155l() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<ResponseStatus<TimeTipGreeting>> response) throws ParseException {
            ResponseStatus<TimeTipGreeting> responseStatus;
            if (!response.m132375f() && response.m132376g() && (responseStatus = response.f125855c) != null) {
                StudentCourseActivity.this.m26498y6(responseStatus);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseActivity$m */
    public class C7156m implements Observer<C32518b<ResponseStatus<TimeTipGreeting>>> {
        public C7156m() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<ResponseStatus<TimeTipGreeting>> response) throws ParseException {
            ResponseStatus<TimeTipGreeting> responseStatus;
            if (!response.m132375f() && response.m132376g() && (responseStatus = response.f125855c) != null) {
                StudentCourseActivity.this.m26498y6(responseStatus);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseActivity$n */
    public class C7157n extends AbstractC41852e<Drawable> {

        /* renamed from: d */
        public final /* synthetic */ SpannableStringBuilder f22711d;

        public C7157n(final SpannableStringBuilder val$spannableString) {
            this.f22711d = val$spannableString;
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo5112b(@NonNull Drawable resource, @Nullable InterfaceC0070f<? super Drawable> transition) {
            int lineHeight = StudentCourseActivity.this.f22682n.getLineHeight();
            resource.setBounds(0, 0, lineHeight, lineHeight);
            ImageSpan imageSpan = new ImageSpan(resource);
            this.f22711d.append((CharSequence) " ");
            int length = this.f22711d.length();
            this.f22711d.setSpan(imageSpan, length - 1, length, 33);
            StudentCourseActivity.this.f22682n.setText(this.f22711d);
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: f */
        public void mo17499f(@Nullable Drawable placeholder) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseActivity$o */
    public class C7158o extends AbstractC33877a {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseActivity$o$a */
        public class a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ int f22714a;

            public a(final int val$index) {
                this.f22714a = val$index;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) throws Resources.NotFoundException {
                NBSActionInstrumentation.onClickEventEnter(v11);
                StudentCourseActivity.this.f22673e.setCurrentItem(this.f22714a);
                StudentCourseActivity.this.m26466N6();
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C7158o() {
        }

        @Override // i80.AbstractC33877a
        /* renamed from: a */
        public int mo21812a() {
            return StudentCourseActivity.this.f22673e.getAdapter().getCount();
        }

        @Override // i80.AbstractC33877a
        /* renamed from: b */
        public InterfaceC33879c mo21813b(Context context) {
            LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
            linePagerIndicator.setColors(Integer.valueOf(Color.parseColor("#0099ff")));
            linePagerIndicator.setMode(2);
            linePagerIndicator.setRoundRadius(C33605b.m135900a(context, 3.0d));
            linePagerIndicator.setLineHeight(C33605b.m135900a(context, 3.0d));
            linePagerIndicator.setLineWidth(C33605b.m135900a(context, 16.0d));
            return linePagerIndicator;
        }

        @Override // i80.AbstractC33877a
        /* renamed from: c */
        public InterfaceC33880d mo21814c(Context context, int index) {
            BadgePagerTitleView badgePagerTitleView = new BadgePagerTitleView(context);
            ScaleTransitionPagerTitleView scaleTransitionPagerTitleView = new ScaleTransitionPagerTitleView(context);
            scaleTransitionPagerTitleView.setText(StudentCourseActivity.this.f22673e.getAdapter().getPageTitle(index));
            scaleTransitionPagerTitleView.setTextSize(17.0f);
            scaleTransitionPagerTitleView.setNormalColor(Color.parseColor("#999999"));
            scaleTransitionPagerTitleView.setSelectedColor(Color.parseColor("#333333"));
            scaleTransitionPagerTitleView.setOnClickListener(new a(index));
            badgePagerTitleView.setInnerPagerTitleView(scaleTransitionPagerTitleView);
            Fragment item = StudentCourseActivity.this.f22653A.getItem(index);
            if (item != null && (item instanceof StudentMissionFragment)) {
                if (badgePagerTitleView.getBadgeView() != null) {
                    TextView textView = (TextView) badgePagerTitleView.getBadgeView();
                    StudentCourseActivity.this.f22667O = 100;
                    if (StudentCourseActivity.this.f22667O == 0) {
                        badgePagerTitleView.setBadgeView(null);
                    } else if (StudentCourseActivity.this.f22667O <= 99) {
                        textView.setText(StudentCourseActivity.this.f22667O + "");
                        textView.setBackgroundResource(C8207R.drawable.shape_mission_circle);
                        badgePagerTitleView.setBadgeView(textView);
                    } else {
                        textView.setText("99+");
                        textView.setBackgroundResource(C8207R.drawable.shape_mission_badge_circle);
                        badgePagerTitleView.setBadgeView(textView);
                    }
                } else {
                    TextView textView2 = (TextView) LayoutInflater.from(context).inflate(C8207R.layout.mission_count_badge_layout, (ViewGroup) null);
                    if (StudentCourseActivity.this.f22667O == 0) {
                        badgePagerTitleView.setBadgeView(null);
                    } else if (StudentCourseActivity.this.f22667O <= 99) {
                        textView2.setText(StudentCourseActivity.this.f22667O + "");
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
            badgePagerTitleView.setFocusable(true);
            badgePagerTitleView.setFocusableInTouchMode(true);
            badgePagerTitleView.setImportantForAccessibility(1);
            return badgePagerTitleView;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseActivity$p */
    public class C7159p implements InterfaceC33958d {
        public C7159p() {
        }

        @Override // ie.InterfaceC33958d
        public void run() throws Throwable {
            if (StudentCourseActivity.this.f22692x == StudentCourseActivity.this.f22653A.m26516h(StudentCourseActivity.this.getString(C8207R.string.student_course_knowledge)) && StudentCourseActivity.this.f22687s != null && StudentCourseActivity.this.f22687s.state != 1 && StudentCourseActivity.this.f22687s.isfiled != 1) {
                StudentCourseViewModel studentCourseViewModel = StudentCourseActivity.this.f22656D;
                StudentCourseActivity studentCourseActivity = StudentCourseActivity.this;
                studentCourseViewModel.m46100C(studentCourseActivity, studentCourseActivity.f22687s, StudentCourseActivity.this.f22657E);
            }
            C6929b.m25603c().m25605d(AccountManager.m97946E().m97969F().getPuid(), StudentCourseActivity.this.f22673e.getAdapter().getPageTitle(StudentCourseActivity.this.f22692x).toString(), StudentCourseActivity.this.f22688t.f23564id, StudentCourseActivity.this.f22687s.f23564id, StudentCourseActivity.this.f22657E);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseActivity$q */
    public class C7160q implements Handler.Callback {
        public C7160q() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(@NonNull Message message) {
            if (message.what != 1) {
                return false;
            }
            StudentCourseActivity.this.f22682n.setVisibility(8);
            StudentCourseActivity.this.f22668P.removeMessages(1);
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseActivity$r */
    public class C7161r implements AppBarLayout.OnOffsetChangedListener {
        @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
        public void onOffsetChanged(AppBarLayout appBarLayout, int verticalOffset) {
            if (verticalOffset == 0) {
                if (StudentCourseActivity.this.f22655C != 0) {
                    StudentCourseActivity.this.f22655C = 0;
                }
            } else if (Math.abs(verticalOffset) >= appBarLayout.getTotalScrollRange()) {
                if (StudentCourseActivity.this.f22655C != 1) {
                    StudentCourseActivity.this.f22655C = 1;
                }
            } else if (StudentCourseActivity.this.f22655C != 2) {
                StudentCourseActivity.this.f22655C = 2;
            }
            if (StudentCourseActivity.this.f22692x == StudentCourseActivity.this.f22653A.m26516h(StudentCourseActivity.this.getString(C8207R.string.student_course_knowledge))) {
                StudentCourseActivity.this.f22675g.mo121881n0(false);
                if (StudentCourseActivity.this.f22655C == 1) {
                    StudentCourseActivity.this.f22679k.setVisibility(8);
                    return;
                } else {
                    if (StudentCourseActivity.this.f22679k.getVisibility() != 0) {
                        StudentCourseActivity.this.f22679k.setVisibility(8);
                        return;
                    }
                    return;
                }
            }
            if (StudentCourseActivity.this.f22692x == StudentCourseActivity.this.f22653A.m26516h(StudentCourseActivity.this.getString(C8207R.string.student_course_mission))) {
                StudentCourseActivity.this.f22675g.mo121881n0(verticalOffset == 0);
                StudentCourseActivity.this.f22679k.setVisibility(8);
            } else {
                if (StudentCourseActivity.this.f22692x != StudentCourseActivity.this.f22653A.m26516h(StudentCourseActivity.this.getString(C8207R.string.student_course_resource))) {
                    StudentCourseActivity.this.f22675g.mo121881n0(false);
                    StudentCourseActivity.this.f22679k.setVisibility(8);
                    return;
                }
                if (StudentCourseActivity.this.f22655C == 1) {
                    StudentCourseActivity.this.f22679k.setVisibility(8);
                } else if (StudentCourseActivity.this.f22679k.getVisibility() != 0) {
                    StudentCourseActivity.this.f22679k.setVisibility(0);
                }
                StudentCourseActivity.this.f22675g.mo121881n0(verticalOffset == 0);
            }
        }

        public C7161r() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseActivity$s */
    public class C7162s implements InterfaceC33815h {
        public C7162s() {
        }

        @Override // i20.InterfaceC33815h
        /* renamed from: Q7 */
        public void mo26508Q7(@NonNull InterfaceC32703g refreshLayout) {
            Fragment item;
            if (StudentCourseActivity.this.f22691w == 0 || StudentCourseActivity.this.f22691w == 2 || StudentCourseActivity.this.f22692x == -1 || (item = StudentCourseActivity.this.f22653A.getItem(StudentCourseActivity.this.f22692x)) == null) {
                return;
            }
            if (item instanceof StudentMissionFragment) {
                ((StudentMissionFragment) item).m26877X9(true);
            } else if (item instanceof StudentCourseDataFragment) {
                ((StudentCourseDataFragment) item).onRefresh();
            } else {
                StudentCourseActivity.this.f22675g.mo121849V();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseActivity$t */
    public class C7163t implements ViewPager.OnPageChangeListener {
        public C7163t() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int position) {
            StudentCourseActivity.this.f22692x = position;
            if (position == StudentCourseActivity.this.f22653A.m26516h(StudentCourseActivity.this.getString(C8207R.string.student_course_knowledge))) {
                C35163c.m139626n0();
                StudentCourseActivity.this.m26475Y6();
                if (StudentCourseActivity.this.f22655C == 1) {
                    StudentCourseActivity.this.f22679k.setVisibility(8);
                } else {
                    StudentCourseActivity.this.f22679k.setVisibility(8);
                }
                StudentCourseActivity.this.f22675g.mo121881n0(false);
                return;
            }
            if (position == StudentCourseActivity.this.f22653A.m26516h(StudentCourseActivity.this.getString(C8207R.string.student_course_mission))) {
                C35163c.m139646x0();
                StudentCourseActivity.this.f22675g.mo121881n0(true);
                StudentCourseActivity.this.f22679k.setVisibility(8);
                if (StudentCourseActivity.this.f22653A.getItem(position) instanceof StudentMissionFragment) {
                    StudentMissionFragment studentMissionFragment = (StudentMissionFragment) StudentCourseActivity.this.f22653A.getItem(position);
                    if (studentMissionFragment.m26876W9()) {
                        return;
                    }
                    studentMissionFragment.m26877X9(false);
                    return;
                }
                return;
            }
            if (position == StudentCourseActivity.this.f22653A.m26516h(StudentCourseActivity.this.getString(C8207R.string.student_course_resource))) {
                if (StudentCourseActivity.this.f22655C == 1) {
                    StudentCourseActivity.this.f22679k.setVisibility(8);
                } else {
                    StudentCourseActivity.this.f22679k.setVisibility(0);
                }
                StudentCourseActivity.this.f22675g.mo121881n0(false);
                return;
            }
            if (position != StudentCourseActivity.this.f22653A.m26516h(StudentCourseActivity.this.getString(C8207R.string.student_course_detail))) {
                StudentCourseActivity.this.f22679k.setVisibility(8);
                StudentCourseActivity.this.f22675g.mo121881n0(false);
            } else {
                C35163c.m139630p0();
                StudentCourseActivity.this.f22679k.setVisibility(8);
                StudentCourseActivity.this.f22675g.mo121881n0(false);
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
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseActivity$u */
    public class C7164u implements CToolbar.InterfaceC8173c {
        public C7164u() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == StudentCourseActivity.this.f22669a.getLeftAction()) {
                StudentCourseActivity.this.onBackPressed();
            } else if (view == StudentCourseActivity.this.f22669a.getRightAction()) {
                StudentCourseActivity.this.m26461G6();
            } else if (view == StudentCourseActivity.this.f22669a.getRightAction2()) {
                StudentCourseActivity.this.m26463K6();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseActivity$v */
    public class ViewOnClickListenerC7165v implements View.OnClickListener {
        public ViewOnClickListenerC7165v() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.iv_video_play) {
                StudentCourseActivity.this.m26458D6();
            } else if (id2 == C8207R.id.reload) {
                StudentCourseActivity.this.m26455A6();
            } else if (id2 == C8207R.id.search_bar) {
                StudentCourseActivity.this.m26486m6();
            } else if (id2 == C8207R.id.iv_qa) {
                StudentCourseActivity.this.m26479e7();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseActivity$w */
    public class C7166w implements Observer<C32518b<CloudMediaResponse>> {
        public C7166w() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudMediaResponse> response) {
            CloudMediaResponse cloudMediaResponse;
            if (response.m132375f()) {
                return;
            }
            if (response.m132376g() && (cloudMediaResponse = response.f125855c) != null) {
                StudentCourseActivity.this.m26497x6(cloudMediaResponse);
            } else {
                C6518a.m23606k(StudentCourseActivity.this, "暂时无法播放，请稍后再试!").m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseActivity$x */
    public class C7167x implements Observer<C32518b<Boolean>> {
        public C7167x() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Boolean> response) {
            if (response.m132375f()) {
                StudentCourseActivity.this.f22676h.setVisibility(0);
            } else if (Boolean.TRUE == response.f125855c) {
                StudentCourseActivity.this.m26482g7();
            } else {
                StudentCourseActivity.this.f22676h.setVisibility(8);
                StudentCourseActivity.this.m26418P6();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseActivity$y */
    public class C7168y implements Observer<C32518b<StudentInClazzResult>> {
        public C7168y() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<StudentInClazzResult> response) throws Resources.NotFoundException {
            StudentInClazzResult studentInClazzResult;
            boolean z11 = false;
            if (response.m132375f()) {
                StudentCourseActivity.this.f22676h.setVisibility(0);
                return;
            }
            if (response.m132376g() && (studentInClazzResult = response.f125855c) != null) {
                StudentCourseActivity.this.f22660H = studentInClazzResult;
                StudentCourseActivity.this.m26480f7();
                StudentCourseActivity.this.m26484j6();
                StudentCourseActivity studentCourseActivity = StudentCourseActivity.this;
                studentCourseActivity.f22691w = studentCourseActivity.f22660H.getWhetherStudentInClazz();
                StudentCourseActivity studentCourseActivity2 = StudentCourseActivity.this;
                studentCourseActivity2.f22658F = studentCourseActivity2.f22660H.getCreatetime();
                if (StudentCourseActivity.this.f22691w != 3 && StudentCourseActivity.this.f22691w != 4) {
                    StudentCourseActivity studentCourseActivity3 = StudentCourseActivity.this;
                    studentCourseActivity3.f22657E = studentCourseActivity3.f22660H.getPersonid();
                    if (C26117w.m106867s(StudentCourseActivity.this.f22687s.f23564id) || C26117w.m106852d("0", StudentCourseActivity.this.f22687s.f23564id)) {
                        StudentCourseActivity.this.f22687s.f23564id = StudentCourseActivity.this.f22660H.getClazzid();
                        StudentCourseActivity.this.f22656D.m46098A(StudentCourseActivity.this.f22687s);
                    }
                    StudentCourseActivity studentCourseActivity4 = StudentCourseActivity.this;
                    if (studentCourseActivity4.f22660H.getWhetherStudentInClazz() == 2 || StudentCourseActivity.this.f22660H.getWhetherStudentInClazz() == 0) {
                        z11 = true;
                    }
                    studentCourseActivity4.f22693y = z11;
                    if (!StudentCourseActivity.this.m26476Z6()) {
                        StudentCourseActivity.this.m26455A6();
                        return;
                    }
                    return;
                }
                StudentCourseActivity.this.f22676h.setVisibility(8);
                StudentCourseActivity.this.m26418P6();
                C6518a.m23606k(StudentCourseActivity.this.getApplication(), "连接服务器失败，请稍后重试!").m23623s();
                return;
            }
            StudentCourseActivity.this.f22676h.setVisibility(8);
            StudentCourseActivity.this.m26472V6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseActivity$z */
    public static class C7169z extends FragmentStatePagerAdapter {

        /* renamed from: a */
        public final List<Fragment> f22726a;

        /* renamed from: b */
        public final List<String> f22727b;

        public /* synthetic */ C7169z(FragmentManager fragmentManager, C7154k c7154k) {
            this(fragmentManager);
        }

        @Override // androidx.fragment.app.FragmentStatePagerAdapter, androidx.viewpager.widget.PagerAdapter
        public void destroyItem(@NonNull ViewGroup container, int position, @NonNull Object object) {
            Fragment fragment = (Fragment) object;
            if (fragment instanceof CourseLazyWebFragment) {
                ((CourseLazyWebFragment) fragment).m25928t9();
            }
            super.destroyItem(container, position, object);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getItemPosition(@NonNull Object object) {
            return -2;
        }

        public C7169z(FragmentManager fm2) {
            super(fm2);
            this.f22726a = new ArrayList();
            this.f22727b = new ArrayList();
        }

        /* renamed from: e */
        private void m26514e(int index, Fragment fragment, String title) {
            if (index > this.f22726a.size()) {
                index = this.f22726a.size();
            }
            this.f22726a.add(index, fragment);
            this.f22727b.add(index, title);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: f */
        public void m26515f(Fragment fragment, String title) {
            this.f22726a.add(fragment);
            this.f22727b.add(title);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public int m26516h(String tag) {
            return this.f22727b.indexOf(tag);
        }

        /* renamed from: g */
        public void m26517g() {
            this.f22726a.clear();
            this.f22727b.clear();
            notifyDataSetChanged();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return this.f22726a.size();
        }

        @Override // androidx.fragment.app.FragmentStatePagerAdapter
        public Fragment getItem(int position) {
            if (this.f22726a.isEmpty()) {
                return null;
            }
            return this.f22726a.get(position);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public CharSequence getPageTitle(int position) {
            return this.f22727b.get(position);
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, com.chaoxing.library.app.InterfaceC8100a
    public boolean onReceiveMessage(int what, Bundle message) {
        if (message != null) {
            try {
                JSONObject jSONObject = new JSONObject(message.getString("value"));
                if (C23252g.f85772y.equals(jSONObject.optString("typeflag"))) {
                    int iOptInt = jSONObject.optInt("agreed", 0);
                    if (iOptInt == 0) {
                        finish();
                    } else if (iOptInt == 1) {
                        m26455A6();
                    }
                    if (C8104e.m30969l().m30980n() != null) {
                        C8104e.m30969l().m30980n().finish();
                    }
                } else {
                    ComponentCallbacks2 componentCallbacks2PreviousActivity = previousActivity();
                    if (componentCallbacks2PreviousActivity instanceof InterfaceC8100a) {
                        ((InterfaceC8100a) componentCallbacks2PreviousActivity).sendMessage(14720, message);
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return true;
    }

    /* renamed from: t6 */
    public final String m26493t6(String courseid, String clazzid, String cpi, String ut2, String t11) {
        return C33964j.m137169c(String.format("courseid=%s&clazzid=%s&cpi=%s&ut=%s&t=%s%s", courseid, clazzid, cpi, ut2, t11, InterfaceC35144c.f132714f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P6 */
    public void m26418P6() {
        this.f22677i.setVisibility(0);
        this.f22677i.setOnClickListener(this.f22665M);
    }

    private void initView() throws Resources.NotFoundException {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.toolbar);
        this.f22669a = cToolbar;
        cToolbar.setOnActionClickListener(this.f22664L);
        this.f22669a.getLeftAction().setContentDescription(getString(C8207R.string.accessibility_back_content_description));
        this.f22669a.getTitleView().setFocusable(false);
        this.f22669a.getTitleView().setImportantForAccessibility(2);
        this.f22669a.getRightAction2().setText(C8207R.string.service_online);
        this.f22669a.getRightAction2().setTextColor(Color.parseColor(WheelView.f45509w));
        this.f22669a.getRightAction().setActionIcon(C5947R.drawable.cxai_ic_star_home);
        this.f22669a.getRightAction().setVisibility(8);
        this.f22669a.getTitleView().setText(this.f22688t.name);
        TextView textView = (TextView) findViewById(C8207R.id.tv_review);
        this.f22674f = textView;
        textView.setVisibility(8);
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) findViewById(C8207R.id.refresh_layout);
        this.f22675g = smartRefreshLayout;
        smartRefreshLayout.mo121881n0(true);
        this.f22654B = (AppBarLayout) findViewById(C8207R.id.appbar);
        this.f22670b = (ImageView) findViewById(C8207R.id.iv_logo);
        View viewFindViewById = findViewById(C8207R.id.course_image);
        this.f22685q = viewFindViewById;
        viewFindViewById.setVisibility(8);
        View viewFindViewById2 = findViewById(C8207R.id.loading_transparent);
        this.f22686r = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        ImageView imageView = (ImageView) findViewById(C8207R.id.iv_video_play);
        this.f22671c = imageView;
        imageView.setVisibility(8);
        this.f22671c.setOnClickListener(this.f22665M);
        this.f22672d = (MagicIndicator) findViewById(C8207R.id.tabs);
        ScrollableViewPager scrollableViewPager = (ScrollableViewPager) findViewById(C8207R.id.vp_course);
        this.f22673e = scrollableViewPager;
        scrollableViewPager.setScrollable(false);
        C7169z c7169z = new C7169z(getSupportFragmentManager(), null);
        this.f22653A = c7169z;
        this.f22673e.setAdapter(c7169z);
        this.f22673e.addOnPageChangeListener(this.f22663K);
        this.f22673e.setOffscreenPageLimit(5);
        this.f22676h = findViewById(C8207R.id.pbWait);
        this.f22677i = findViewById(C8207R.id.reload);
        this.f22675g.mo121848U(this.f22662J);
        this.f22678j = (TextView) findViewById(C8207R.id.open_course_time);
        StiffSearchBar stiffSearchBar = (StiffSearchBar) findViewById(C8207R.id.search_bar);
        this.f22679k = stiffSearchBar;
        stiffSearchBar.m93835c(10, 10);
        this.f22679k.setVisibility(8);
        this.f22679k.setImportantForAccessibility(2);
        this.f22679k.setOnClickListener(this.f22665M);
        TextView textView2 = (TextView) findViewById(C8207R.id.iv_qa);
        this.f22680l = textView2;
        textView2.setVisibility(8);
        this.f22680l.setOnClickListener(this.f22665M);
        TextView textView3 = (TextView) findViewById(C8207R.id.tv_delete_tip);
        this.f22681m = textView3;
        textView3.setVisibility(8);
        FloatingAIAssistantView floatingAIAssistantView = (FloatingAIAssistantView) findViewById(C8207R.id.cl_floating_ai_assistant);
        this.f22684p = floatingAIAssistantView;
        floatingAIAssistantView.setOnTouchListener(new C7154k());
        this.f22683o = (ImageView) findViewById(C8207R.id.iv_ai_assistant);
        TextView textView4 = (TextView) findViewById(C8207R.id.tv_greeting);
        this.f22682n = textView4;
        textView4.setVisibility(8);
    }

    /* renamed from: A6 */
    public void m26455A6() {
        this.f22676h.setVisibility(0);
        m26457C6();
    }

    /* renamed from: B6 */
    public final void m26456B6(Clazz clazz) throws InterruptedException, Resources.NotFoundException {
        Course course = clazz.course;
        String str = course == null ? "" : course.f23564id;
        if (C33960f.m137127c(str)) {
            m26467Q6(clazz);
        } else {
            this.f22656D.m46120v(str, clazz.f23564id, this, new C7148e(clazz)).observe(this, new C7147d(clazz));
        }
    }

    /* renamed from: C6 */
    public final void m26457C6() {
        this.f22656D.m46121w(this.f22691w, this.f22687s, this, new C7146c()).observe(this, new C7145b());
    }

    /* renamed from: D6 */
    public final void m26458D6() {
        if (C26117w.m106867s(this.f22688t.objectid)) {
            C6518a.m23606k(this, "暂时无法播放，请稍后再试….").m23623s();
        } else {
            C6518a.m23606k(this, "正在努力加载中，请稍候...").m23623s();
            C11582i0.m44510l().m44516g(this.f22688t.objectid).observe(this, new C7166w());
        }
    }

    /* renamed from: E6 */
    public void m26459E6() {
        this.f22675g.mo121849V();
    }

    /* renamed from: F6 */
    public final void m26460F6() throws NoSuchAlgorithmException, UnsupportedEncodingException {
        CourseAuthority courseAuthority = this.f22659G;
        if (courseAuthority == null || courseAuthority.getAiAssistant() != 1) {
            return;
        }
        AccountManager.m97946E().m97969F().getPuid();
        String strM137169c = C33964j.m137169c("78asdf%@#!34DsSJ#&%" + this.f22688t.belongschoolid + "%%" + this.f22688t.f23564id + C34306j.f129810a + this.f22687s.f23564id + this.f22657E);
        String strEncode = this.f22688t.name;
        try {
            strEncode = URLEncoder.encode(strEncode, "UTF-8");
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        String str = strEncode;
        Course course = this.f22688t;
        C32300a.m131644a().m131646b().mo4595a(this, new WebLink().setUrl(course.isMirror != 1 ? C40492a.m164849w(course.f23564id, course.belongschoolid, this.f22687s.f23564id, this.f22657E, str, strM137169c) : C40492a.m164786j1(course.f23564id, course.belongschoolid, this.f22687s.f23564id, this.f22657E, str, strM137169c)));
    }

    /* renamed from: G6 */
    public final void m26461G6() {
        CozeCourse cozeCourse = new CozeCourse();
        cozeCourse.setCourseId(this.f22688t.f23564id);
        cozeCourse.setCourseName(this.f22688t.name);
        cozeCourse.setTeacher(false);
        cozeCourse.setClazzId(this.f22687s.f23564id);
        cozeCourse.setPersonId(this.f22657E);
        cozeCourse.setUnitId(this.f22688t.belongschoolid);
        C5993c.m20589c().m20594g(this, cozeCourse);
    }

    /* renamed from: H6 */
    public final void m26462H6() {
        Course course = this.f22688t;
        if (course.clazzList == null) {
            course.clazzList = new ArrayList<>();
        }
        if (this.f22688t.clazzList.isEmpty()) {
            Clazz clazz = new Clazz();
            Clazz clazz2 = this.f22687s;
            clazz.name = clazz2.name;
            clazz.f23564id = clazz2.f23564id;
            clazz.bbsid = clazz2.bbsid;
            clazz.chatid = clazz2.chatid;
            this.f22688t.clazzList.add(clazz);
        }
        String str = this.f22687s.bbsid;
        Course course2 = this.f22688t;
        startActivity(C14125v.m54290e(this, null, str, null, course2, 0, 0, course2.clazzList));
    }

    /* renamed from: L6 */
    public final void m26464L6() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("class", C6928a.m25597b(this.f22687s, this.f22688t));
        new Intent(this, (Class<?>) StudentClassFragment.class).putExtras(bundle);
        C8107h.m31046a(this, StudentClassFragment.class, bundle);
    }

    /* renamed from: M6 */
    public final void m26465M6(String url, int requestCode) {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(url);
        webViewerParams.setUseClientTool(2);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, requestCode);
        overridePendingTransition(0, 0);
    }

    /* renamed from: N6 */
    public final void m26466N6() {
        if (this.f22672d.getVisibility() == 0) {
            C33968n.m137221b(new C7159p());
        }
    }

    /* renamed from: Q6 */
    public final void m26467Q6(Clazz clazz) throws InterruptedException, Resources.NotFoundException {
        if (clazz == null) {
            this.f22676h.setVisibility(8);
            m26472V6();
            this.f22694z = false;
            return;
        }
        this.f22687s = clazz;
        this.f22676h.setVisibility(8);
        this.f22677i.setVisibility(8);
        Clazz clazz2 = this.f22687s;
        if (clazz2.course == null) {
            C6518a.m23606k(this, getResources().getString(C8207R.string.course_already_delete)).m23623s();
            C37771h.m155367z(this).m155382l(AccountManager.m97946E().m97969F().getUid(), "100000002", this.f22687s.f23564id);
            C20742j.m82062g().m82063e("100000002", this.f22687s.f23564id);
            finish();
            return;
        }
        if (clazz2.hideclazz == 1 && clazz.forbidintoclazz == 1) {
            C6518a.m23606k(this, "该班级教师已设置不可查看").m23623s();
            C37771h.m155367z(this).m155382l(AccountManager.m97946E().m97969F().getUid(), "100000002", this.f22687s.f23564id);
            C20742j.m82062g().m82063e("100000002", this.f22687s.f23564id);
            finish();
            return;
        }
        this.f22681m.setVisibility(8);
        Course course = this.f22688t;
        int i11 = course.isMirror;
        String str = course.fid;
        Clazz clazz3 = this.f22687s;
        Course course2 = clazz3.course;
        this.f22688t = course2;
        course2.isMirror = i11;
        course2.fid = str;
        if (!this.f22693y) {
            this.f22656D.m46123y(clazz3);
            C11559b.m44301l(this).m44309n(this.f22687s, this.f22688t);
        }
        m26483i6();
        this.f22656D.m46098A(this.f22687s);
        this.f22656D.m46099B(this.f22688t);
        m26469S6();
        m26475Y6();
        m26473W6();
        m26471U6();
        m26488o6();
        this.f22694z = true;
    }

    /* renamed from: R6 */
    public final void m26468R6(String time) throws ParseException {
        MyAlarmReceiver.m26323a(new C7153j());
        AlarmManager alarmManager = (AlarmManager) getSystemService(NotificationCompat.CATEGORY_ALARM);
        try {
            Date date = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss").parse(time);
            PendingIntent broadcast = PendingIntent.getBroadcast(this, 0, new Intent(this, (Class<?>) MyAlarmReceiver.class), 134217728);
            long time2 = date.getTime();
            if (alarmManager != null) {
                if (Build.VERSION.SDK_INT >= 23) {
                    alarmManager.setExactAndAllowWhileIdle(0, time2, broadcast);
                } else {
                    alarmManager.setExact(0, time2, broadcast);
                }
            }
        } catch (ParseException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: S6 */
    public final void m26469S6() {
        CourseSetting.Setting setting;
        C26119y.m106942q(this, this.f22687s.course.imageurl != null ? ImageUrlBuilder.m98169l(this.f22688t.imageurl).m98180k(C6515e.m23596a(this).getWidth()).m98174e((int) C6514d.m23592a(this, 202.0f)).m98177h(ImageUrlBuilder.ResizeMode.C).m98171b() : null, this.f22670b, C8207R.drawable.ic_default_image_bg);
        CourseSetting courseSetting = this.f22687s.course.coursesetting;
        if (courseSetting == null || this.f22688t.isMirror == 1) {
            this.f22685q.setVisibility(8);
        } else if (courseSetting.getData() != null && !this.f22687s.course.coursesetting.getData().isEmpty() && (setting = this.f22687s.course.coursesetting.getData().get(0)) != null) {
            if (setting.getHiddencoursecover() == 1) {
                this.f22685q.setVisibility(8);
            } else {
                this.f22685q.setVisibility(0);
            }
        }
        if (C26117w.m106865q(this.f22687s.course.objectid)) {
            this.f22671c.setVisibility(8);
        } else {
            this.f22671c.setVisibility(0);
        }
        CourseAuthority courseAuthority = this.f22659G;
        if (courseAuthority == null || courseAuthority.getIsthirdaq() != 1) {
            this.f22680l.setVisibility(8);
        } else {
            this.f22680l.setVisibility(8);
        }
    }

    /* renamed from: T6 */
    public void m26470T6(int unReadMissionCount) {
        this.f22667O = unReadMissionCount;
        this.f22666N.m136930e();
    }

    /* renamed from: U6 */
    public final void m26471U6() {
        this.f22683o.setVisibility(8);
        CourseAuthority courseAuthority = this.f22659G;
        if (courseAuthority == null || courseAuthority.getAiAssistant() != 1) {
            return;
        }
        Course course = this.f22688t;
        if (course.isMirror != 1) {
            this.f22656D.m46112n(course.belongschoolid, course.f23564id).observe(this, new C7151h());
        } else {
            this.f22656D.m46115q(course.belongschoolid, course.f23564id).observe(this, new C7152i());
        }
    }

    /* renamed from: V6 */
    public final void m26472V6() throws Resources.NotFoundException {
        this.f22669a.getRightAction2().setVisibility(0);
        Bundle bundle = new Bundle();
        bundle.putInt("from", this.f22689u);
        bundle.putString("classId", this.f22687s.f23564id);
        bundle.putParcelable("authority", this.f22659G);
        bundle.putString("joinClazzTime", this.f22658F);
        this.f22653A.m26515f(StudentMissionFragment.m26835aa(bundle), getResources().getString(C8207R.string.student_course_mission));
        this.f22653A.m26515f(m26491r6(), getResources().getString(C8207R.string.student_course_knowledge));
        this.f22653A.m26515f(m26492s6(), getResources().getString(C8207R.string.student_course_detail));
        this.f22672d.setVisibility(0);
        this.f22653A.notifyDataSetChanged();
        m26499z6();
        Clazz clazz = this.f22687s;
        int i11 = clazz.state;
        if (i11 != 1 && clazz.isfiled != 1) {
            this.f22674f.setVisibility(8);
            return;
        }
        if (i11 == 1) {
            this.f22674f.setText(getResources().getString(C8207R.string.review_class_chapter));
        }
        if (this.f22687s.isfiled == 1) {
            this.f22674f.setText(getResources().getString(C8207R.string.end_class_chapter));
        }
        this.f22674f.setVisibility(0);
    }

    /* renamed from: W6 */
    public final void m26473W6() throws Resources.NotFoundException {
        this.f22669a.getRightAction2().setVisibility(0);
        if (this.f22687s.isfiled == 1) {
            this.f22653A.m26515f(m26491r6(), getResources().getString(C8207R.string.student_course_knowledge));
            this.f22653A.m26515f(m26492s6(), getResources().getString(C8207R.string.student_course_detail));
            CourseAuthority courseAuthority = this.f22659G;
            if (courseAuthority != null && courseAuthority.getExpandreadstate() == 1) {
                C7169z c7169z = this.f22653A;
                String str = this.f22688t.f23564id;
                Clazz clazz = this.f22687s;
                c7169z.m26515f(m26494u6(C40492a.m164650E0(str, clazz.f23564id, clazz.course.personid)), getResources().getString(C8207R.string.student_course_expand_read));
            }
            this.f22672d.setVisibility(0);
        } else if (this.f22693y) {
            this.f22653A.m26515f(m26491r6(), getResources().getString(C8207R.string.student_course_knowledge));
            this.f22672d.setVisibility(8);
            this.f22669a.getRightAction2().setVisibility(8);
        } else {
            CourseAuthority courseAuthority2 = this.f22659G;
            if (courseAuthority2 != null && courseAuthority2.getPhoneTask() == 1) {
                Bundle bundle = new Bundle();
                bundle.putInt("from", this.f22689u);
                bundle.putString("classId", this.f22687s.f23564id);
                bundle.putParcelable("authority", this.f22659G);
                bundle.putString("joinClazzTime", this.f22658F);
                this.f22653A.m26515f(StudentMissionFragment.m26835aa(bundle), getResources().getString(C8207R.string.student_course_mission));
            }
            CourseAuthority courseAuthority3 = this.f22659G;
            if (courseAuthority3 != null && courseAuthority3.getKnowledgeMap() == 1) {
                C7169z c7169z2 = this.f22653A;
                Clazz clazz2 = this.f22687s;
                String str2 = clazz2.f23564id;
                String str3 = clazz2.course.f23564id;
                String str4 = this.f22657E;
                c7169z2.m26515f(m26494u6(C35143b.m139389n(str2, str3, str4, clazz2.bbsid, str4)), getString(C8207R.string.student_course_knowledge_graph));
            }
            CourseAuthority courseAuthority4 = this.f22659G;
            if (courseAuthority4 != null && courseAuthority4.getPhoneChapter() == 1) {
                this.f22653A.m26515f(m26491r6(), getResources().getString(C8207R.string.student_course_knowledge));
            }
            CourseAuthority courseAuthority5 = this.f22659G;
            if (courseAuthority5 != null && courseAuthority5.getExpandreadstate() == 1) {
                this.f22653A.m26515f(m26494u6(C40492a.m164650E0(this.f22688t.f23564id, this.f22687s.f23564id, this.f22657E)), getResources().getString(C8207R.string.student_course_expand_read));
            }
            if (this.f22688t.containsAppInfo(15)) {
                long time = new Date().getTime();
                Clazz clazz3 = this.f22687s;
                String strM26493t6 = m26493t6(clazz3.course.f23564id, clazz3.f23564id, this.f22657E, "s", time + "");
                C7169z c7169z3 = this.f22653A;
                Clazz clazz4 = this.f22687s;
                c7169z3.m26515f(m26494u6(C35143b.m139395t(clazz4.course.f23564id, clazz4.f23564id, this.f22657E, "s", time + "", strM26493t6)), getResources().getString(C8207R.string.student_course_train));
            }
            CourseAuthority courseAuthority6 = this.f22659G;
            if (courseAuthority6 != null && courseAuthority6.getPhoneMore() == 1) {
                this.f22653A.m26515f(m26492s6(), getResources().getString(C8207R.string.student_course_detail));
            }
            if (this.f22653A.getCount() > 1) {
                this.f22672d.setVisibility(0);
            } else {
                this.f22672d.setVisibility(8);
            }
        }
        this.f22653A.notifyDataSetChanged();
        m26499z6();
        Clazz clazz5 = this.f22687s;
        int i11 = clazz5.state;
        if (i11 == 1 || clazz5.isfiled == 1) {
            if (i11 == 1) {
                this.f22674f.setText(getResources().getString(C8207R.string.review_class_chapter));
            }
            if (this.f22687s.isfiled == 1) {
                this.f22674f.setText(getResources().getString(C8207R.string.end_class_chapter));
            }
            this.f22674f.setVisibility(0);
            return;
        }
        if (this.f22691w != 2) {
            this.f22674f.setVisibility(8);
        } else {
            this.f22674f.setText(getResources().getString(C8207R.string.review_no_class_chapter));
            this.f22674f.setVisibility(0);
        }
    }

    /* renamed from: Y6 */
    public final void m26475Y6() {
        Clazz clazz = this.f22687s;
        if (!clazz.course.canStudy) {
            this.f22678j.setVisibility(8);
            return;
        }
        if (clazz.isstart) {
            this.f22678j.setVisibility(8);
            return;
        }
        this.f22678j.setVisibility(0);
        this.f22678j.setText("等待开课  开课时间：" + DateUtils.getDateTimeStr(this.f22687s.begindate));
    }

    /* renamed from: Z6 */
    public final boolean m26476Z6() {
        return this.f22660H.getWhetherStudentInClazz() == 1 && this.f22660H.getPopupagreement() == 1;
    }

    /* renamed from: c7 */
    public void m26477c7() {
        if (this.f22692x != this.f22653A.m26516h(getString(C8207R.string.student_course_knowledge)) || this.f22679k.getVisibility() == 0) {
            return;
        }
        this.f22679k.setVisibility(0);
    }

    /* renamed from: e6 */
    public void m26478e6() throws Resources.NotFoundException {
        if (this.f22692x <= 0) {
            this.f22673e.setCurrentItem(this.f22653A.m26516h(getString(C8207R.string.student_course_knowledge)));
        }
    }

    /* renamed from: f7 */
    public final void m26480f7() {
        StudentInClazzResult studentInClazzResult = this.f22660H;
        if (studentInClazzResult == null || studentInClazzResult.getUpdatePersonId() != 1) {
            return;
        }
        C21097f.m83252H().m83271K(C8104e.m30969l().m30979m(), this);
    }

    /* renamed from: g6 */
    public final void m26481g6() {
        StudentCourseViewModel studentCourseViewModel = this.f22656D;
        Course course = this.f22688t;
        studentCourseViewModel.m46104f(course.isMirror, course.fid).observe(this, new C7167x());
    }

    /* renamed from: g7 */
    public final void m26482g7() {
        this.f22656D.m46105g(this.f22688t.f23564id, this.f22687s.f23564id, this, new C7143a()).observe(this, new C7168y());
    }

    /* renamed from: i6 */
    public final void m26483i6() {
        Course course;
        CourseSetting courseSetting;
        CourseSetting.Setting setting;
        Clazz clazz = this.f22687s;
        if (clazz == null || (course = clazz.course) == null || (courseSetting = course.coursesetting) == null || courseSetting.getData() == null || this.f22687s.course.coursesetting.getData().isEmpty() || (setting = this.f22687s.course.coursesetting.getData().get(0)) == null || setting.getCoursefacecheck() != 1) {
            return;
        }
        m26465M6(C40492a.m164655F0(this.f22688t.f23564id, this.f22687s.f23564id, this.f22657E), 28930);
    }

    /* renamed from: k6 */
    public final VideoItem m26485k6(String hdUrl, String objectId) {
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

    /* renamed from: m6 */
    public final void m26486m6() {
        Clazz clazz = this.f22687s;
        if (clazz == null || clazz.course == null) {
            return;
        }
        if (this.f22692x != this.f22653A.m26516h(getString(C8207R.string.student_course_resource))) {
            C12265d.m47318b().m47322e("course", this.f22688t);
            Intent intent = new Intent(this, (Class<?>) KnowLedgeSearchActivity.class);
            intent.putExtra("from", 0);
            intent.putExtra(C0164d.f693a, 29);
            startActivityForResult(intent, 28928);
            return;
        }
        Intent intent2 = new Intent(this, (Class<?>) ResourceDataSearchActivity.class);
        CourseArgs courseArgs = new CourseArgs();
        courseArgs.setCourseId(this.f22687s.course.f23564id);
        courseArgs.setPersonId(this.f22657E);
        courseArgs.setClazzId(this.f22687s.f23564id);
        courseArgs.setClazzState(this.f22687s.state);
        courseArgs.setBusiness(this.f22688t.isMirror == 1);
        courseArgs.setTeacher(false);
        intent2.putExtra("courseArgs", courseArgs);
        startActivity(intent2);
    }

    /* renamed from: n6 */
    public final void m26487n6() {
        if (this.f22688t.isMirror != 1) {
            this.f22656D.m46118t().observe(this, new C7155l());
        } else {
            this.f22656D.m46116r().observe(this, new C7156m());
        }
    }

    /* renamed from: o6 */
    public final void m26488o6() {
        this.f22656D.m46108j(this.f22688t.f23564id, this.f22687s.f23564id, false, this, new C7150g()).observe(this, new C7149f());
    }

    @Subscribe(priority = 0, threadMode = ThreadMode.MAIN)
    public void onLeftCourse(C32572r event) {
        if (event == null || event.m132475a() == null) {
            return;
        }
        C6335d.m22919d().m23008u().mo22935D("onLeftCourse...");
        Clazz clazz = this.f22687s;
        if (clazz == null || clazz.course == null) {
            return;
        }
        ChatCourseInfo chatCourseInfoM132475a = event.m132475a();
        boolean zM106852d = C26117w.m106852d(chatCourseInfoM132475a.courseid, this.f22687s.course.f23564id);
        boolean zM106852d2 = C26117w.m106852d(chatCourseInfoM132475a.classid, this.f22687s.f23564id);
        C6335d.m22919d().m23008u().mo22935D("onLeftCourse courseInfo= " + event + ";" + this.f22687s.f23564id + ";" + this.f22687s.course.f23564id);
        if (zM106852d && zM106852d2) {
            finish();
        }
    }

    /* renamed from: p6 */
    public Clazz m26489p6() {
        return this.f22687s;
    }

    /* renamed from: q6 */
    public Course m26490q6() {
        return this.f22688t;
    }

    /* renamed from: r6 */
    public final StudentCourseFragment m26491r6() {
        Clazz clazz = this.f22687s;
        clazz.course = this.f22688t;
        clazz.cpi = this.f22657E;
        Bundle bundle = new Bundle();
        bundle.putInt("from", this.f22689u);
        bundle.putString("knowledgeId", this.f22690v);
        bundle.putInt("whetherStudentInClazz", this.f22691w);
        return StudentCourseFragment.m26603Q9(bundle);
    }

    /* renamed from: u6 */
    public final CourseLazyWebFragment m26494u6(String url) {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(url);
        webViewerParams.setToolbarType(0);
        webViewerParams.setUseClientTool(0);
        return CourseLazyWebFragment.m25926s9(webViewerParams);
    }

    /* renamed from: z6 */
    public final void m26499z6() throws Resources.NotFoundException {
        CourseAuthority courseAuthority = this.f22659G;
        if (courseAuthority != null) {
            int phoneDefaultNavigationMode = courseAuthority.getPhoneDefaultNavigationMode();
            if (phoneDefaultNavigationMode == 1) {
                this.f22692x = this.f22653A.m26516h(getResources().getString(C8207R.string.student_course_mission));
                this.f22675g.mo121881n0(true);
            } else if (phoneDefaultNavigationMode == 2) {
                this.f22692x = this.f22653A.m26516h(getResources().getString(C8207R.string.student_course_knowledge));
                this.f22675g.mo121881n0(false);
            } else if (phoneDefaultNavigationMode != 3) {
                this.f22675g.mo121881n0(false);
                this.f22692x = 0;
            } else {
                this.f22692x = this.f22653A.m26516h(getResources().getString(C8207R.string.student_course_detail));
                this.f22675g.mo121881n0(false);
            }
            if (this.f22692x < 0) {
                this.f22692x = 0;
            }
            this.f22673e.setCurrentItem(this.f22692x);
            m26477c7();
        } else if (this.f22693y) {
            if (this.f22673e.getAdapter().getCount() > 1) {
                this.f22692x = this.f22653A.m26516h(getResources().getString(C8207R.string.student_course_knowledge));
            } else {
                this.f22692x = 0;
            }
            this.f22673e.setCurrentItem(this.f22692x);
            this.f22675g.mo121881n0(false);
            m26477c7();
        } else {
            this.f22692x = 0;
            this.f22673e.setCurrentItem(0);
            this.f22679k.setVisibility(8);
        }
        m26466N6();
        CommonNavigator commonNavigator = new CommonNavigator(this);
        commonNavigator.setAdapter(this.f22666N);
        commonNavigator.setAdjustMode(true);
        commonNavigator.setIndicatorOnTop(true);
        this.f22672d.setNavigator(commonNavigator);
        C32994e.m134097a(this.f22672d, this.f22673e);
        this.f22672d.m156238c(this.f22692x);
    }

    /* renamed from: K6 */
    public final void m26463K6() {
        C32300a.m131644a().m131646b().mo4595a(this, new WebLink().setToolbarType(2).setUrl(String.format(C40492a.m164825r0(), this.f22688t.f23564id)));
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: e7 */
    public final void m26479e7() {
        String str = String.format(C40492a.m164757d2(), this.f22687s.course.f23564id);
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setTitle("答疑");
        webViewerParams.setUseClientTool(2);
        webViewerParams.setUrl(str);
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: j6 */
    public final void m26484j6() {
        String str;
        String personid;
        if (m26476Z6()) {
            Course course = this.f22688t;
            String str2 = "";
            if (course == null) {
                str = "";
            } else {
                str = course.f23564id;
            }
            Clazz clazz = this.f22687s;
            if (clazz != null) {
                str2 = clazz.f23564id;
            }
            if (C26117w.m106867s(this.f22660H.getPersonid())) {
                personid = "0";
            } else {
                personid = this.f22660H.getPersonid();
            }
            m26465M6(C35143b.m139378c(str, str2, personid), 28929);
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        int intExtra;
        Fragment item;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 28928) {
            if (resultCode == -1 && data != null) {
                Knowledge knowledge = (Knowledge) data.getSerializableExtra("knowledge");
                int i11 = this.f22692x;
                if (this.f22673e.getAdapter().getCount() > i11 && (item = ((FragmentStatePagerAdapter) this.f22673e.getAdapter()).getItem(i11)) != null && (item instanceof StudentCourseFragment) && item.isAdded()) {
                    ((StudentCourseFragment) item).m26631S9(knowledge);
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 28930 && data != null && (intExtra = data.getIntExtra("level", -1)) != -1 && intExtra > 0) {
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
        setContentView(C8207R.layout.activity_student_course);
        MobclickAgent.onEvent(this, "openStudentCourse");
        this.f22690v = getIntent().getStringExtra("knowledgeId");
        this.f22689u = getIntent().getIntExtra("from", 0);
        Clazz clazz = (Clazz) getIntent().getParcelableExtra("clazz");
        this.f22687s = clazz;
        if (clazz != null && (course = clazz.course) != null) {
            this.f22688t = course;
            StudentCourseViewModel studentCourseViewModel = (StudentCourseViewModel) new ViewModelProvider(this).get(StudentCourseViewModel.class);
            this.f22656D = studentCourseViewModel;
            studentCourseViewModel.m46098A(this.f22687s);
            this.f22656D.m46099B(this.f22688t);
            initView();
            m26474X6();
            if (this.f22688t.isMirror == 1) {
                m26481g6();
            } else {
                m26482g7();
            }
            EventBus.getDefault().register(this);
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        C6518a.m23606k(this, "未获取到参数").m23623s();
        finish();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        EventBus.getDefault().unregister(this);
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

    /* renamed from: s6 */
    public final StudentCourseMoreFragment m26492s6() {
        StudentCourseMoreFragment studentCourseMoreFragmentM26645I9 = StudentCourseMoreFragment.m26645I9();
        Bundle bundle = new Bundle();
        bundle.putParcelable("authority", this.f22659G);
        studentCourseMoreFragmentM26645I9.setArguments(bundle);
        return studentCourseMoreFragmentM26645I9;
    }

    /* renamed from: v6 */
    public final void m26495v6(ResponseStatus<AIAssistantImage> data) {
        if (data.isStatus() == 0) {
            AIAssistantImage data2 = data.getData();
            if (data2 != null) {
                this.f22683o.setVisibility(0);
                ComponentCallbacks2C5403c.m17354E(getApplicationContext()).load(data2.getButtonImg()).m17547m1(this.f22683o);
            }
            m26487n6();
        }
    }

    /* renamed from: x6 */
    public final void m26497x6(CloudMediaResponse cloudMediaResponse) {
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
            VideoItem videoItemM26485k6 = m26485k6(hd2, this.f22688t.objectid);
            Bundle bundle = new Bundle();
            bundle.putParcelable("videoItem", videoItemM26485k6);
            bundle.putBoolean("videoCompleteExist", true);
            intent.putExtras(bundle);
            startActivity(intent);
            return;
        }
        C6518a.m23606k(this, "获取视频播放地址出错！").m23623s();
    }

    /* renamed from: y6 */
    public final void m26498y6(ResponseStatus<TimeTipGreeting> data) throws ParseException {
        TimeTipGreeting data2;
        if (data.isStatus() == 0 && (data2 = data.getData()) != null) {
            ComponentCallbacks2C5403c.m17354E(getApplicationContext()).mo17593u().load(data2.getCurIconUrl()).m17544j1(new C7157n(new SpannableStringBuilder(data2.getCurAlertTip())));
            this.f22682n.setVisibility(0);
            this.f22668P.sendEmptyMessageDelayed(1, data2.getDuration());
            if (!C26117w.m106867s(data2.getNextAlertTime())) {
                m26468R6(data2.getNextAlertTime());
            }
        }
    }

    /* renamed from: w6 */
    public final void m26496w6(Result data) {
    }

    /* renamed from: X6 */
    public final void m26474X6() {
    }
}
