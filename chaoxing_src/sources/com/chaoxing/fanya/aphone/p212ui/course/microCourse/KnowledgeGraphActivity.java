package com.chaoxing.fanya.aphone.p212ui.course.microCourse;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.database.sqlite.SQLiteException;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager.widget.PagerAdapter;
import com.chaoxing.aicore.coze.CozeCourse;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.C5993c;
import com.chaoxing.fanya.aphone.C6932e;
import com.chaoxing.fanya.aphone.p212ui.course.StudentCourseDataFragment;
import com.chaoxing.fanya.aphone.p212ui.course.microCourse.KnowledgeGraphActivity;
import com.chaoxing.fanya.aphone.p212ui.course.microCourse.data.KnowledgeGraphNode;
import com.chaoxing.fanya.aphone.view.tablayout.ScaleTransitionPagerTitleView;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.course.bean.CozeAuth;
import com.chaoxing.mobile.fanya.CourseAuthority;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.bean.CourseGroupClassItem;
import com.chaoxing.mobile.group.p230ui.CreateTopicActivityNew;
import com.chaoxing.mobile.group.p230ui.TopicSubListFragment;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment;
import com.chaoxing.mobile.widget.ScrollableViewPager;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import f80.C32994e;
import h70.InterfaceC33599g;
import h80.C33605b;
import i80.AbstractC33877a;
import i80.InterfaceC33879c;
import i80.InterfaceC33880d;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import k80.C35286a;
import kotlin.C35487h2;
import kotlin.InterfaceC36764z;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35677v0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35635a0;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.badge.BadgeAnchor;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.badge.BadgePagerTitleView;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import p50.InterfaceC38930o;
import p678j9.C35109t;
import p684jg.C35143b;
import p921rh.C39569b;
import p951t.C40111a;
import p983ub.C40492a;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public final class KnowledgeGraphActivity extends BaseActivity {

    /* renamed from: j */
    @NotNull
    public static final C7331a f23359j = new C7331a(null);

    /* renamed from: a */
    public KnowledgeGraphViewModel f23360a;

    /* renamed from: b */
    public CToolbar f23361b;

    /* renamed from: c */
    public MagicIndicator f23362c;

    /* renamed from: d */
    public ImageView f23363d;

    /* renamed from: e */
    public ImageView f23364e;

    /* renamed from: f */
    public ScrollableViewPager f23365f;

    /* renamed from: g */
    public KnowledgePageAdapter f23366g;

    /* renamed from: h */
    public int f23367h;

    /* renamed from: i */
    @NotNull
    public final AbstractC33877a f23368i = new C7332b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class KnowledgePageAdapter extends FragmentStatePagerAdapter {

        /* renamed from: a */
        @NotNull
        public final List<Fragment> f23369a;

        /* renamed from: b */
        @NotNull
        public final List<String> f23370b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public KnowledgePageAdapter(@NotNull FragmentManager fm2) {
            super(fm2);
            C35645f0.m144276p(fm2, "fm");
            this.f23369a = new ArrayList();
            this.f23370b = new ArrayList();
        }

        /* renamed from: c */
        private final void m27292c(int i11, Fragment fragment, String str) {
            if (i11 > this.f23369a.size()) {
                i11 = this.f23369a.size();
            }
            this.f23369a.add(i11, fragment);
            this.f23370b.add(i11, str);
        }

        /* renamed from: d */
        public final void m27293d(@NotNull Fragment fragment, @NotNull String title) {
            C35645f0.m144276p(fragment, "fragment");
            C35645f0.m144276p(title, "title");
            this.f23369a.add(fragment);
            this.f23370b.add(title);
        }

        @Override // androidx.fragment.app.FragmentStatePagerAdapter, androidx.viewpager.widget.PagerAdapter
        public void destroyItem(@NotNull ViewGroup container, int i11, @NotNull Object object) {
            C35645f0.m144276p(container, "container");
            C35645f0.m144276p(object, "object");
            super.destroyItem(container, i11, object);
        }

        /* renamed from: e */
        public final void m27294e() {
            this.f23369a.clear();
            this.f23370b.clear();
            notifyDataSetChanged();
        }

        /* renamed from: f */
        public final int m27295f(@NotNull String tag) {
            C35645f0.m144276p(tag, "tag");
            return this.f23370b.indexOf(tag);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return this.f23369a.size();
        }

        @Override // androidx.fragment.app.FragmentStatePagerAdapter
        @NotNull
        public Fragment getItem(int i11) {
            return this.f23369a.get(i11);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getItemPosition(@NotNull Object object) {
            C35645f0.m144276p(object, "object");
            return -2;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @NotNull
        public CharSequence getPageTitle(int i11) {
            return this.f23370b.get(i11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33599g
    public static final class Params implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<Params> CREATOR = new C7330a();

        @NotNull
        private final String bbsId;

        @NotNull
        private final String clazzId;

        @NotNull
        private final String courseId;

        @Nullable
        private String courseName;

        @NotNull
        private String cpi;

        @Nullable
        private KnowledgeGraphNode knowledgeNode;

        @NotNull
        private String topicId;

        @NotNull
        private final String topicTitle;

        @Nullable
        private String unitId;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.fanya.aphone.ui.course.microCourse.KnowledgeGraphActivity$Params$a */
        public static final class C7330a implements Parcelable.Creator<Params> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Params createFromParcel(Parcel parcel) {
                C35645f0.m144276p(parcel, "parcel");
                return new Params(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : KnowledgeGraphNode.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Params[] newArray(int i11) {
                return new Params[i11];
            }
        }

        public Params(@NotNull String courseId, @NotNull String clazzId, @NotNull String cpi, @NotNull String topicId, @NotNull String topicTitle, @NotNull String bbsId, @Nullable KnowledgeGraphNode knowledgeGraphNode, @Nullable String str, @Nullable String str2) {
            C35645f0.m144276p(courseId, "courseId");
            C35645f0.m144276p(clazzId, "clazzId");
            C35645f0.m144276p(cpi, "cpi");
            C35645f0.m144276p(topicId, "topicId");
            C35645f0.m144276p(topicTitle, "topicTitle");
            C35645f0.m144276p(bbsId, "bbsId");
            this.courseId = courseId;
            this.clazzId = clazzId;
            this.cpi = cpi;
            this.topicId = topicId;
            this.topicTitle = topicTitle;
            this.bbsId = bbsId;
            this.knowledgeNode = knowledgeGraphNode;
            this.courseName = str;
            this.unitId = str2;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Params)) {
                return false;
            }
            Params params = (Params) obj;
            return C35645f0.m144267g(this.courseId, params.courseId) && C35645f0.m144267g(this.clazzId, params.clazzId) && C35645f0.m144267g(this.cpi, params.cpi) && C35645f0.m144267g(this.topicId, params.topicId) && C35645f0.m144267g(this.topicTitle, params.topicTitle) && C35645f0.m144267g(this.bbsId, params.bbsId) && C35645f0.m144267g(this.knowledgeNode, params.knowledgeNode) && C35645f0.m144267g(this.courseName, params.courseName) && C35645f0.m144267g(this.unitId, params.unitId);
        }

        public static /* synthetic */ Params copy$default(Params params, String str, String str2, String str3, String str4, String str5, String str6, KnowledgeGraphNode knowledgeGraphNode, String str7, String str8, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = params.courseId;
            }
            if ((i11 & 2) != 0) {
                str2 = params.clazzId;
            }
            if ((i11 & 4) != 0) {
                str3 = params.cpi;
            }
            if ((i11 & 8) != 0) {
                str4 = params.topicId;
            }
            if ((i11 & 16) != 0) {
                str5 = params.topicTitle;
            }
            if ((i11 & 32) != 0) {
                str6 = params.bbsId;
            }
            if ((i11 & 64) != 0) {
                knowledgeGraphNode = params.knowledgeNode;
            }
            if ((i11 & 128) != 0) {
                str7 = params.courseName;
            }
            if ((i11 & 256) != 0) {
                str8 = params.unitId;
            }
            String str9 = str7;
            String str10 = str8;
            String str11 = str6;
            KnowledgeGraphNode knowledgeGraphNode2 = knowledgeGraphNode;
            String str12 = str5;
            String str13 = str3;
            return params.copy(str, str2, str13, str4, str12, str11, knowledgeGraphNode2, str9, str10);
        }

        @NotNull
        public final String component1() {
            return this.courseId;
        }

        @NotNull
        public final String component2() {
            return this.clazzId;
        }

        @NotNull
        public final String component3() {
            return this.cpi;
        }

        @NotNull
        public final String component4() {
            return this.topicId;
        }

        @NotNull
        public final String component5() {
            return this.topicTitle;
        }

        @NotNull
        public final String component6() {
            return this.bbsId;
        }

        @Nullable
        public final KnowledgeGraphNode component7() {
            return this.knowledgeNode;
        }

        @Nullable
        public final String component8() {
            return this.courseName;
        }

        @Nullable
        public final String component9() {
            return this.unitId;
        }

        @NotNull
        public final Params copy(@NotNull String courseId, @NotNull String clazzId, @NotNull String cpi, @NotNull String topicId, @NotNull String topicTitle, @NotNull String bbsId, @Nullable KnowledgeGraphNode knowledgeGraphNode, @Nullable String str, @Nullable String str2) {
            C35645f0.m144276p(courseId, "courseId");
            C35645f0.m144276p(clazzId, "clazzId");
            C35645f0.m144276p(cpi, "cpi");
            C35645f0.m144276p(topicId, "topicId");
            C35645f0.m144276p(topicTitle, "topicTitle");
            C35645f0.m144276p(bbsId, "bbsId");
            return new Params(courseId, clazzId, cpi, topicId, topicTitle, bbsId, knowledgeGraphNode, str, str2);
        }

        @NotNull
        public final String getBbsId() {
            return this.bbsId;
        }

        @NotNull
        public final String getClazzId() {
            return this.clazzId;
        }

        @NotNull
        public final String getCourseId() {
            return this.courseId;
        }

        @Nullable
        public final String getCourseName() {
            return this.courseName;
        }

        @NotNull
        public final String getCpi() {
            return this.cpi;
        }

        @Nullable
        public final KnowledgeGraphNode getKnowledgeNode() {
            return this.knowledgeNode;
        }

        @NotNull
        public final String getTopicId() {
            return this.topicId;
        }

        @NotNull
        public final String getTopicTitle() {
            return this.topicTitle;
        }

        @Nullable
        public final String getUnitId() {
            return this.unitId;
        }

        public int hashCode() {
            int iHashCode = ((((((((((this.courseId.hashCode() * 31) + this.clazzId.hashCode()) * 31) + this.cpi.hashCode()) * 31) + this.topicId.hashCode()) * 31) + this.topicTitle.hashCode()) * 31) + this.bbsId.hashCode()) * 31;
            KnowledgeGraphNode knowledgeGraphNode = this.knowledgeNode;
            int iHashCode2 = (iHashCode + (knowledgeGraphNode == null ? 0 : knowledgeGraphNode.hashCode())) * 31;
            String str = this.courseName;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.unitId;
            return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
        }

        public final void setCourseName(@Nullable String str) {
            this.courseName = str;
        }

        public final void setCpi(@NotNull String str) {
            C35645f0.m144276p(str, "<set-?>");
            this.cpi = str;
        }

        public final void setKnowledgeNode(@Nullable KnowledgeGraphNode knowledgeGraphNode) {
            this.knowledgeNode = knowledgeGraphNode;
        }

        public final void setTopicId(@NotNull String str) {
            C35645f0.m144276p(str, "<set-?>");
            this.topicId = str;
        }

        public final void setUnitId(@Nullable String str) {
            this.unitId = str;
        }

        @NotNull
        public String toString() {
            return "Params(courseId=" + this.courseId + ", clazzId=" + this.clazzId + ", cpi=" + this.cpi + ", topicId=" + this.topicId + ", topicTitle=" + this.topicTitle + ", bbsId=" + this.bbsId + ", knowledgeNode=" + this.knowledgeNode + ", courseName=" + this.courseName + ", unitId=" + this.unitId + ')';
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int i11) {
            C35645f0.m144276p(dest, "dest");
            dest.writeString(this.courseId);
            dest.writeString(this.clazzId);
            dest.writeString(this.cpi);
            dest.writeString(this.topicId);
            dest.writeString(this.topicTitle);
            dest.writeString(this.bbsId);
            KnowledgeGraphNode knowledgeGraphNode = this.knowledgeNode;
            if (knowledgeGraphNode == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                knowledgeGraphNode.writeToParcel(dest, i11);
            }
            dest.writeString(this.courseName);
            dest.writeString(this.unitId);
        }

        public /* synthetic */ Params(String str, String str2, String str3, String str4, String str5, String str6, KnowledgeGraphNode knowledgeGraphNode, String str7, String str8, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, str4, str5, str6, (i11 & 64) != 0 ? null : knowledgeGraphNode, str7, str8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.microCourse.KnowledgeGraphActivity$a */
    public static final class C7331a {
        public /* synthetic */ C7331a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C7331a() {
        }

        @InterfaceC38930o
        /* renamed from: a */
        public final void m27298a(@NotNull Params data, @NotNull Context context) {
            C35645f0.m144276p(data, "data");
            C35645f0.m144276p(context, "context");
            Intent intent = new Intent(context, (Class<?>) KnowledgeGraphActivity.class);
            Bundle bundle = new Bundle();
            bundle.putParcelable("params", data);
            intent.putExtras(bundle);
            context.startActivity(intent);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.microCourse.KnowledgeGraphActivity$b */
    public static final class C7332b extends AbstractC33877a {
        public C7332b() {
        }

        @Override // i80.AbstractC33877a
        /* renamed from: a */
        public int mo21812a() {
            ScrollableViewPager scrollableViewPager = KnowledgeGraphActivity.this.f23365f;
            if (scrollableViewPager == null) {
                C35645f0.m144260S("mViewPager");
                scrollableViewPager = null;
            }
            PagerAdapter adapter = scrollableViewPager.getAdapter();
            C35645f0.m144273m(adapter);
            return adapter.getCount();
        }

        @Override // i80.AbstractC33877a
        /* renamed from: b */
        public InterfaceC33879c mo21813b(Context context) {
            C35645f0.m144276p(context, "context");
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
        public InterfaceC33880d mo21814c(Context context, final int i11) {
            C35645f0.m144276p(context, "context");
            BadgePagerTitleView badgePagerTitleView = new BadgePagerTitleView(context);
            ScaleTransitionPagerTitleView scaleTransitionPagerTitleView = new ScaleTransitionPagerTitleView(context);
            ScrollableViewPager scrollableViewPager = KnowledgeGraphActivity.this.f23365f;
            if (scrollableViewPager == null) {
                C35645f0.m144260S("mViewPager");
                scrollableViewPager = null;
            }
            PagerAdapter adapter = scrollableViewPager.getAdapter();
            C35645f0.m144273m(adapter);
            scaleTransitionPagerTitleView.setText(adapter.getPageTitle(i11));
            scaleTransitionPagerTitleView.setTextSize(17.0f);
            scaleTransitionPagerTitleView.setNormalColor(Color.parseColor("#999999"));
            scaleTransitionPagerTitleView.setSelectedColor(Color.parseColor("#333333"));
            scaleTransitionPagerTitleView.setPadding(C33605b.m135900a(context, 16.0d), 0, C33605b.m135900a(context, 16.0d), 0);
            final KnowledgeGraphActivity knowledgeGraphActivity = KnowledgeGraphActivity.this;
            scaleTransitionPagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.fanya.aphone.ui.course.microCourse.m
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws Resources.NotFoundException {
                    KnowledgeGraphActivity.C7332b.m27300j(knowledgeGraphActivity, i11, view);
                }
            });
            badgePagerTitleView.setInnerPagerTitleView(scaleTransitionPagerTitleView);
            badgePagerTitleView.setXBadgeRule(new C35286a(BadgeAnchor.CONTENT_RIGHT, -C33605b.m135900a(context, -4.0d)));
            badgePagerTitleView.setYBadgeRule(new C35286a(BadgeAnchor.CONTENT_TOP, -20));
            badgePagerTitleView.setAutoCancelBadge(false);
            badgePagerTitleView.setFocusable(true);
            badgePagerTitleView.setFocusableInTouchMode(true);
            badgePagerTitleView.setImportantForAccessibility(1);
            return badgePagerTitleView;
        }

        /* renamed from: j */
        public static final void m27300j(KnowledgeGraphActivity knowledgeGraphActivity, int i11, View view) throws Resources.NotFoundException {
            NBSActionInstrumentation.onClickEventEnter(view);
            ScrollableViewPager scrollableViewPager = knowledgeGraphActivity.f23365f;
            if (scrollableViewPager == null) {
                C35645f0.m144260S("mViewPager");
                scrollableViewPager = null;
            }
            scrollableViewPager.setCurrentItem(i11);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.microCourse.KnowledgeGraphActivity$c */
    public static final class C7333c implements Observer, InterfaceC35635a0 {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39210l f23372a;

        public C7333c(InterfaceC39210l function) {
            C35645f0.m144276p(function, "function");
            this.f23372a = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof InterfaceC35635a0)) {
                return C35645f0.m144267g(getFunctionDelegate(), ((InterfaceC35635a0) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.InterfaceC35635a0
        @NotNull
        public final InterfaceC36764z<?> getFunctionDelegate() {
            return this.f23372a;
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f23372a.invoke(obj);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    /* renamed from: A5 */
    public static final void m27256A5(KnowledgeGraphActivity knowledgeGraphActivity, CToolbar cToolbar, View view) {
        if (C35645f0.m144267g(view, cToolbar != null ? cToolbar.getLeftAction() : null)) {
            knowledgeGraphActivity.onBackPressed();
            return;
        }
        if (C35645f0.m144267g(view, cToolbar != null ? cToolbar.getRightAction() : null)) {
            knowledgeGraphActivity.m27261I5();
        }
    }

    /* renamed from: F5 */
    private final void m27259F5() throws Resources.NotFoundException {
        KnowledgePageAdapter knowledgePageAdapter;
        Object obj;
        String str;
        char c11;
        String str2;
        String str3;
        String str4;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        C35645f0.m144275o(supportFragmentManager, "getSupportFragmentManager(...)");
        this.f23366g = new KnowledgePageAdapter(supportFragmentManager);
        ScrollableViewPager scrollableViewPager = this.f23365f;
        if (scrollableViewPager == null) {
            C35645f0.m144260S("mViewPager");
            scrollableViewPager = null;
        }
        KnowledgePageAdapter knowledgePageAdapter2 = this.f23366g;
        if (knowledgePageAdapter2 == null) {
            C35645f0.m144260S("mPagerAdapter");
            knowledgePageAdapter2 = null;
        }
        scrollableViewPager.setAdapter(knowledgePageAdapter2);
        ScrollableViewPager scrollableViewPager2 = this.f23365f;
        if (scrollableViewPager2 == null) {
            C35645f0.m144260S("mViewPager");
            scrollableViewPager2 = null;
        }
        scrollableViewPager2.setOffscreenPageLimit(5);
        KnowledgeGraphViewModel knowledgeGraphViewModel = this.f23360a;
        if (knowledgeGraphViewModel == null) {
            C35645f0.m144260S("mViewModel");
            knowledgeGraphViewModel = null;
        }
        String courseId = knowledgeGraphViewModel.m27327n().getCourseId();
        KnowledgeGraphViewModel knowledgeGraphViewModel2 = this.f23360a;
        if (knowledgeGraphViewModel2 == null) {
            C35645f0.m144260S("mViewModel");
            knowledgeGraphViewModel2 = null;
        }
        String clazzId = knowledgeGraphViewModel2.m27327n().getClazzId();
        KnowledgeGraphViewModel knowledgeGraphViewModel3 = this.f23360a;
        if (knowledgeGraphViewModel3 == null) {
            C35645f0.m144260S("mViewModel");
            knowledgeGraphViewModel3 = null;
        }
        String cpi = knowledgeGraphViewModel3.m27327n().getCpi();
        KnowledgeGraphViewModel knowledgeGraphViewModel4 = this.f23360a;
        if (knowledgeGraphViewModel4 == null) {
            C35645f0.m144260S("mViewModel");
            knowledgeGraphViewModel4 = null;
        }
        String bbsId = knowledgeGraphViewModel4.m27327n().getBbsId();
        KnowledgeGraphViewModel knowledgeGraphViewModel5 = this.f23360a;
        if (knowledgeGraphViewModel5 == null) {
            C35645f0.m144260S("mViewModel");
            knowledgeGraphViewModel5 = null;
        }
        String topicId = knowledgeGraphViewModel5.m27327n().getTopicId();
        KnowledgeGraphViewModel knowledgeGraphViewModel6 = this.f23360a;
        if (knowledgeGraphViewModel6 == null) {
            C35645f0.m144260S("mViewModel");
            knowledgeGraphViewModel6 = null;
        }
        knowledgeGraphViewModel6.m27327n().getTopicTitle();
        CToolbar cToolbar = this.f23361b;
        if (cToolbar == null) {
            C35645f0.m144260S("mToolBar");
            cToolbar = null;
        }
        cToolbar.getRightAction().setVisibility(0);
        KnowledgeGraphViewModel knowledgeGraphViewModel7 = this.f23360a;
        if (knowledgeGraphViewModel7 == null) {
            C35645f0.m144260S("mViewModel");
            knowledgeGraphViewModel7 = null;
        }
        CourseAuthority value = knowledgeGraphViewModel7.m27322g().getValue();
        if (value != null) {
            String strM139391p = C35143b.m139391p(clazzId, courseId, cpi, topicId);
            C35645f0.m144273m(strM139391p);
            Fragment fragmentM27291y5 = m27291y5(strM139391p);
            KnowledgePageAdapter knowledgePageAdapter3 = this.f23366g;
            if (knowledgePageAdapter3 == null) {
                C35645f0.m144260S("mPagerAdapter");
                knowledgePageAdapter3 = null;
            }
            String string = getString(C8207R.string.knowledge_graph_tab_statitic);
            C35645f0.m144275o(string, "getString(...)");
            knowledgePageAdapter3.m27293d(fragmentM27291y5, string);
            KnowledgeGraphViewModel knowledgeGraphViewModel8 = this.f23360a;
            if (knowledgeGraphViewModel8 == null) {
                C35645f0.m144260S("mViewModel");
                knowledgeGraphViewModel8 = null;
            }
            String value2 = knowledgeGraphViewModel8.m27325l().getValue();
            if (value.getMicroCourse() != 1 || TextUtils.isEmpty(value2) || "0".equals(value2)) {
                obj = "0";
                str = "getString(...)";
                c11 = 0;
                str2 = cpi;
            } else {
                str2 = cpi;
                obj = "0";
                str = "getString(...)";
                c11 = 0;
                String strM164732Y0 = C40492a.m164732Y0(clazzId, courseId, value2, 0, 1, C40111a.f146200j, str2, 0, C40111a.f146200j);
                clazzId = clazzId;
                courseId = courseId;
                KnowledgeGraphContentFragment knowledgeGraphContentFragmentM27305tb = KnowledgeGraphContentFragment.m27305tb(strM164732Y0);
                C35645f0.m144275o(knowledgeGraphContentFragmentM27305tb, "newInstance(...)");
                KnowledgePageAdapter knowledgePageAdapter4 = this.f23366g;
                if (knowledgePageAdapter4 == null) {
                    C35645f0.m144260S("mPagerAdapter");
                    knowledgePageAdapter4 = null;
                }
                String string2 = getString(C8207R.string.knowledge_graph_tab_content);
                C35645f0.m144275o(string2, str);
                knowledgePageAdapter4.m27293d(knowledgeGraphContentFragmentM27305tb, string2);
            }
            if (value.getShowSelfTest() == 1) {
                String strM139394s = C35143b.m139394s(clazzId, courseId, str2, topicId, C40111a.f146200j);
                C35645f0.m144273m(strM139394s);
                Fragment fragmentM27291y52 = m27291y5(strM139394s);
                KnowledgePageAdapter knowledgePageAdapter5 = this.f23366g;
                if (knowledgePageAdapter5 == null) {
                    C35645f0.m144260S("mPagerAdapter");
                    knowledgePageAdapter5 = null;
                }
                String string3 = getString(C8207R.string.knowledge_graph_tab_self_test);
                C35645f0.m144275o(string3, str);
                knowledgePageAdapter5.m27293d(fragmentM27291y52, string3);
            }
            if (value.getPhoneCourseData() == 1) {
                KnowledgeGraphViewModel knowledgeGraphViewModel9 = this.f23360a;
                if (knowledgeGraphViewModel9 == null) {
                    C35645f0.m144260S("mViewModel");
                    knowledgeGraphViewModel9 = null;
                }
                str4 = value2;
                String str5 = str2;
                str3 = topicId;
                StudentCourseDataFragment studentCourseDataFragmentM26538S9 = StudentCourseDataFragment.m26538S9(courseId, clazzId, "", "", 0, str5, 0, knowledgeGraphViewModel9.m27327n().getUnitId(), str3);
                str2 = str5;
                KnowledgePageAdapter knowledgePageAdapter6 = this.f23366g;
                if (knowledgePageAdapter6 == null) {
                    C35645f0.m144260S("mPagerAdapter");
                    knowledgePageAdapter6 = null;
                }
                C35645f0.m144273m(studentCourseDataFragmentM26538S9);
                String string4 = getString(C8207R.string.knowledge_graph_tab_resource);
                C35645f0.m144275o(string4, str);
                knowledgePageAdapter6.m27293d(studentCourseDataFragmentM26538S9, string4);
            } else {
                str3 = topicId;
                str4 = value2;
            }
            if (value.getPhoneDiscuss() == 1 && !TextUtils.isEmpty(str4) && !obj.equals(str4)) {
                Bundle bundle = new Bundle();
                Group group = new Group();
                group.setBbsid(bbsId);
                bundle.putParcelable(CreateTopicActivityNew.f51311b1, group);
                CourseGroupClassItem courseGroupClassItem = new CourseGroupClassItem();
                courseGroupClassItem.setClassId(clazzId);
                courseGroupClassItem.setClassBbsid(bbsId);
                courseGroupClassItem.setCourseId(courseId);
                bundle.putParcelable("courseGroupClassInfo", courseGroupClassItem);
                bundle.putInt("from", 11);
                bundle.putString(TopicSubListFragment.f55034H2, str4);
                TopicSubListFragment topicSubListFragmentM60680cd = TopicSubListFragment.m60680cd(bundle);
                KnowledgePageAdapter knowledgePageAdapter7 = this.f23366g;
                if (knowledgePageAdapter7 == null) {
                    C35645f0.m144260S("mPagerAdapter");
                    knowledgePageAdapter7 = null;
                }
                C35645f0.m144273m(topicSubListFragmentM60680cd);
                String string5 = getString(C8207R.string.knowledge_graph_tab_topic);
                C35645f0.m144275o(string5, str);
                knowledgePageAdapter7.m27293d(topicSubListFragmentM60680cd, string5);
            }
            if (value.getPhoneWrongQuestion() == 1) {
                C35677v0 c35677v0 = C35677v0.f133720a;
                String strM164736Z0 = C40492a.m164736Z0();
                C35645f0.m144275o(strM164736Z0, "getKnowledgeMistakesCollectionUrl(...)");
                Object[] objArr = new Object[4];
                objArr[c11] = courseId;
                objArr[1] = clazzId;
                objArr[2] = str2;
                objArr[3] = str3;
                String str6 = String.format(strM164736Z0, Arrays.copyOf(objArr, 4));
                C35645f0.m144275o(str6, "format(...)");
                Fragment fragmentM27291y53 = m27291y5(str6);
                KnowledgePageAdapter knowledgePageAdapter8 = this.f23366g;
                if (knowledgePageAdapter8 == null) {
                    C35645f0.m144260S("mPagerAdapter");
                    knowledgePageAdapter8 = null;
                }
                String string6 = getString(C8207R.string.knowledge_graph_tab_wrong_mistakes);
                C35645f0.m144275o(string6, str);
                knowledgePageAdapter8.m27293d(fragmentM27291y53, string6);
            }
        }
        MagicIndicator magicIndicator = this.f23362c;
        if (magicIndicator == null) {
            C35645f0.m144260S("mTabs");
            magicIndicator = null;
        }
        magicIndicator.setVisibility(0);
        KnowledgePageAdapter knowledgePageAdapter9 = this.f23366g;
        if (knowledgePageAdapter9 == null) {
            C35645f0.m144260S("mPagerAdapter");
            knowledgePageAdapter = null;
        } else {
            knowledgePageAdapter = knowledgePageAdapter9;
        }
        knowledgePageAdapter.notifyDataSetChanged();
        m27286z5();
    }

    @InterfaceC38930o
    /* renamed from: G5 */
    public static final void m27260G5(@NotNull Params params, @NotNull Context context) {
        f23359j.m27298a(params, context);
    }

    /* renamed from: I5 */
    private final void m27261I5() {
        CozeCourse cozeCourse = new CozeCourse();
        KnowledgeGraphViewModel knowledgeGraphViewModel = this.f23360a;
        KnowledgeGraphViewModel knowledgeGraphViewModel2 = null;
        if (knowledgeGraphViewModel == null) {
            C35645f0.m144260S("mViewModel");
            knowledgeGraphViewModel = null;
        }
        cozeCourse.setCourseId(knowledgeGraphViewModel.m27327n().getCourseId());
        KnowledgeGraphViewModel knowledgeGraphViewModel3 = this.f23360a;
        if (knowledgeGraphViewModel3 == null) {
            C35645f0.m144260S("mViewModel");
            knowledgeGraphViewModel3 = null;
        }
        cozeCourse.setCourseName(knowledgeGraphViewModel3.m27327n().getCourseName());
        cozeCourse.setTeacher(false);
        KnowledgeGraphViewModel knowledgeGraphViewModel4 = this.f23360a;
        if (knowledgeGraphViewModel4 == null) {
            C35645f0.m144260S("mViewModel");
            knowledgeGraphViewModel4 = null;
        }
        cozeCourse.setClazzId(knowledgeGraphViewModel4.m27327n().getClazzId());
        KnowledgeGraphViewModel knowledgeGraphViewModel5 = this.f23360a;
        if (knowledgeGraphViewModel5 == null) {
            C35645f0.m144260S("mViewModel");
            knowledgeGraphViewModel5 = null;
        }
        cozeCourse.setPersonId(knowledgeGraphViewModel5.m27327n().getCpi());
        KnowledgeGraphViewModel knowledgeGraphViewModel6 = this.f23360a;
        if (knowledgeGraphViewModel6 == null) {
            C35645f0.m144260S("mViewModel");
        } else {
            knowledgeGraphViewModel2 = knowledgeGraphViewModel6;
        }
        cozeCourse.setUnitId(knowledgeGraphViewModel2.m27327n().getUnitId());
        C5993c.m20589c().m20594g(this, cozeCourse);
    }

    /* renamed from: K5 */
    private final void m27262K5() {
        KnowledgeGraphViewModel knowledgeGraphViewModel = this.f23360a;
        KnowledgeGraphViewModel knowledgeGraphViewModel2 = null;
        if (knowledgeGraphViewModel == null) {
            C35645f0.m144260S("mViewModel");
            knowledgeGraphViewModel = null;
        }
        knowledgeGraphViewModel.m27322g().observe(this, new C7333c(new InterfaceC39210l() { // from class: com.chaoxing.fanya.aphone.ui.course.microCourse.h
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return KnowledgeGraphActivity.m27265P5(this.f23422a, (CourseAuthority) obj);
            }
        }));
        KnowledgeGraphViewModel knowledgeGraphViewModel3 = this.f23360a;
        if (knowledgeGraphViewModel3 == null) {
            C35645f0.m144260S("mViewModel");
            knowledgeGraphViewModel3 = null;
        }
        knowledgeGraphViewModel3.m27325l().observe(this, new C7333c(new InterfaceC39210l() { // from class: com.chaoxing.fanya.aphone.ui.course.microCourse.i
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return KnowledgeGraphActivity.m27263L5(this.f23423a, (String) obj);
            }
        }));
        KnowledgeGraphViewModel knowledgeGraphViewModel4 = this.f23360a;
        if (knowledgeGraphViewModel4 == null) {
            C35645f0.m144260S("mViewModel");
        } else {
            knowledgeGraphViewModel2 = knowledgeGraphViewModel4;
        }
        knowledgeGraphViewModel2.m27326m().observe(this, new C7333c(new InterfaceC39210l() { // from class: com.chaoxing.fanya.aphone.ui.course.microCourse.j
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return KnowledgeGraphActivity.m27264O5(this.f23424a, (KnowledgeGraphNode) obj);
            }
        }));
    }

    /* renamed from: P5 */
    public static final C35487h2 m27265P5(KnowledgeGraphActivity knowledgeGraphActivity, CourseAuthority courseAuthority) throws Resources.NotFoundException {
        if (courseAuthority != null) {
            if (courseAuthority.getMicroCourse() == 1) {
                knowledgeGraphActivity.m27290w5();
            } else {
                knowledgeGraphActivity.m27259F5();
            }
        }
        return C35487h2.f133515a;
    }

    private final void initView() {
        String topicTitle;
        View viewFindViewById = findViewById(C8207R.id.toolbar);
        C35645f0.m144275o(viewFindViewById, "findViewById(...)");
        CToolbar cToolbar = (CToolbar) viewFindViewById;
        this.f23361b = cToolbar;
        ImageView imageView = null;
        if (cToolbar == null) {
            C35645f0.m144260S("mToolBar");
            cToolbar = null;
        }
        cToolbar.getRightAction().setActionIcon(C5947R.drawable.cxai_ic_star_home);
        CToolbar cToolbar2 = this.f23361b;
        if (cToolbar2 == null) {
            C35645f0.m144260S("mToolBar");
            cToolbar2 = null;
        }
        cToolbar2.getRightAction().setVisibility(8);
        KnowledgeGraphViewModel knowledgeGraphViewModel = this.f23360a;
        if (knowledgeGraphViewModel == null) {
            C35645f0.m144260S("mViewModel");
            knowledgeGraphViewModel = null;
        }
        knowledgeGraphViewModel.m27327n();
        KnowledgeGraphViewModel knowledgeGraphViewModel2 = this.f23360a;
        if (knowledgeGraphViewModel2 == null) {
            C35645f0.m144260S("mViewModel");
            knowledgeGraphViewModel2 = null;
        }
        if (TextUtils.isEmpty(knowledgeGraphViewModel2.m27327n().getTopicTitle())) {
            topicTitle = "知识点";
        } else {
            KnowledgeGraphViewModel knowledgeGraphViewModel3 = this.f23360a;
            if (knowledgeGraphViewModel3 == null) {
                C35645f0.m144260S("mViewModel");
                knowledgeGraphViewModel3 = null;
            }
            topicTitle = knowledgeGraphViewModel3.m27327n().getTopicTitle();
        }
        CToolbar cToolbar3 = this.f23361b;
        if (cToolbar3 == null) {
            C35645f0.m144260S("mToolBar");
            cToolbar3 = null;
        }
        cToolbar3.setTitle(topicTitle);
        View viewFindViewById2 = findViewById(C8207R.id.tabs);
        C35645f0.m144275o(viewFindViewById2, "findViewById(...)");
        this.f23362c = (MagicIndicator) viewFindViewById2;
        View viewFindViewById3 = findViewById(C8207R.id.vp_pager);
        C35645f0.m144275o(viewFindViewById3, "findViewById(...)");
        this.f23365f = (ScrollableViewPager) viewFindViewById3;
        CToolbar cToolbar4 = this.f23361b;
        if (cToolbar4 == null) {
            C35645f0.m144260S("mToolBar");
            cToolbar4 = null;
        }
        cToolbar4.setOnActionClickListener(new CToolbar.InterfaceC8173c() { // from class: com.chaoxing.fanya.aphone.ui.course.microCourse.e
            @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
            public final void onActionClick(CToolbar cToolbar5, View view) {
                KnowledgeGraphActivity.m27256A5(this.f23413a, cToolbar5, view);
            }
        });
        View viewFindViewById4 = findViewById(C8207R.id.iv_next);
        C35645f0.m144275o(viewFindViewById4, "findViewById(...)");
        ImageView imageView2 = (ImageView) viewFindViewById4;
        this.f23364e = imageView2;
        if (imageView2 == null) {
            C35645f0.m144260S("mIvNext");
            imageView2 = null;
        }
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.fanya.aphone.ui.course.microCourse.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KnowledgeGraphActivity.m27257C5(this.f23416a, view);
            }
        });
        View viewFindViewById5 = findViewById(C8207R.id.iv_previous);
        C35645f0.m144275o(viewFindViewById5, "findViewById(...)");
        ImageView imageView3 = (ImageView) viewFindViewById5;
        this.f23363d = imageView3;
        if (imageView3 == null) {
            C35645f0.m144260S("mIvPrevious");
        } else {
            imageView = imageView3;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.fanya.aphone.ui.course.microCourse.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KnowledgeGraphActivity.m27258E5(this.f23419a, view);
            }
        });
    }

    /* renamed from: j5 */
    private final void m27278j5() {
        KnowledgeGraphViewModel knowledgeGraphViewModel = this.f23360a;
        if (knowledgeGraphViewModel == null) {
            C35645f0.m144260S("mViewModel");
            knowledgeGraphViewModel = null;
        }
        knowledgeGraphViewModel.m27320d();
    }

    /* renamed from: l5 */
    private final void m27279l5() {
        KnowledgeGraphViewModel knowledgeGraphViewModel;
        KnowledgeGraphViewModel knowledgeGraphViewModel2 = this.f23360a;
        KnowledgeGraphViewModel knowledgeGraphViewModel3 = null;
        if (knowledgeGraphViewModel2 == null) {
            C35645f0.m144260S("mViewModel");
            knowledgeGraphViewModel = null;
        } else {
            knowledgeGraphViewModel = knowledgeGraphViewModel2;
        }
        KnowledgeGraphViewModel knowledgeGraphViewModel4 = this.f23360a;
        if (knowledgeGraphViewModel4 == null) {
            C35645f0.m144260S("mViewModel");
            knowledgeGraphViewModel4 = null;
        }
        String courseId = knowledgeGraphViewModel4.m27327n().getCourseId();
        KnowledgeGraphViewModel knowledgeGraphViewModel5 = this.f23360a;
        if (knowledgeGraphViewModel5 == null) {
            C35645f0.m144260S("mViewModel");
        } else {
            knowledgeGraphViewModel3 = knowledgeGraphViewModel5;
        }
        knowledgeGraphViewModel.m27321f(courseId, knowledgeGraphViewModel3.m27327n().getClazzId(), false, this, new InterfaceC22118e() { // from class: com.chaoxing.fanya.aphone.ui.course.microCourse.k
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                KnowledgeGraphActivity.m27280n5(this.f23425a);
            }
        }).observe(this, new Observer() { // from class: com.chaoxing.fanya.aphone.ui.course.microCourse.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KnowledgeGraphActivity.m27281q5(this.f23426a, (C35109t) obj);
            }
        });
    }

    /* renamed from: t5 */
    public static final void m27282t5(KnowledgeGraphActivity knowledgeGraphActivity, Clazz clazz) {
        if (clazz != null) {
            KnowledgeGraphViewModel knowledgeGraphViewModel = knowledgeGraphActivity.f23360a;
            KnowledgeGraphViewModel knowledgeGraphViewModel2 = null;
            if (knowledgeGraphViewModel == null) {
                C35645f0.m144260S("mViewModel");
                knowledgeGraphViewModel = null;
            }
            knowledgeGraphViewModel.m27327n().setCourseName(clazz.course.name);
            KnowledgeGraphViewModel knowledgeGraphViewModel3 = knowledgeGraphActivity.f23360a;
            if (knowledgeGraphViewModel3 == null) {
                C35645f0.m144260S("mViewModel");
            } else {
                knowledgeGraphViewModel2 = knowledgeGraphViewModel3;
            }
            knowledgeGraphViewModel2.m27327n().setUnitId(clazz.course.belongschoolid);
        }
        knowledgeGraphActivity.m27279l5();
    }

    /* renamed from: u5 */
    private final void m27283u5() {
        KnowledgeGraphViewModel knowledgeGraphViewModel = this.f23360a;
        if (knowledgeGraphViewModel == null) {
            C35645f0.m144260S("mViewModel");
            knowledgeGraphViewModel = null;
        }
        knowledgeGraphViewModel.m27323h(this, new InterfaceC22118e() { // from class: com.chaoxing.fanya.aphone.ui.course.microCourse.b
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                KnowledgeGraphActivity.m27284v5(this.f23406a);
            }
        });
    }

    /* renamed from: z5 */
    private final void m27286z5() throws Resources.NotFoundException {
        ScrollableViewPager scrollableViewPager = this.f23365f;
        MagicIndicator magicIndicator = null;
        if (scrollableViewPager == null) {
            C35645f0.m144260S("mViewPager");
            scrollableViewPager = null;
        }
        scrollableViewPager.setCurrentItem(this.f23367h);
        CommonNavigator commonNavigator = new CommonNavigator(this);
        commonNavigator.setAdapter(this.f23368i);
        commonNavigator.setIndicatorOnTop(true);
        MagicIndicator magicIndicator2 = this.f23362c;
        if (magicIndicator2 == null) {
            C35645f0.m144260S("mTabs");
            magicIndicator2 = null;
        }
        magicIndicator2.setNavigator(commonNavigator);
        MagicIndicator magicIndicator3 = this.f23362c;
        if (magicIndicator3 == null) {
            C35645f0.m144260S("mTabs");
            magicIndicator3 = null;
        }
        ScrollableViewPager scrollableViewPager2 = this.f23365f;
        if (scrollableViewPager2 == null) {
            C35645f0.m144260S("mViewPager");
            scrollableViewPager2 = null;
        }
        C32994e.m134097a(magicIndicator3, scrollableViewPager2);
        MagicIndicator magicIndicator4 = this.f23362c;
        if (magicIndicator4 == null) {
            C35645f0.m144260S("mTabs");
        } else {
            magicIndicator = magicIndicator4;
        }
        magicIndicator.m156238c(this.f23367h);
    }

    /* renamed from: H5 */
    public final void m27287H5() {
        CToolbar cToolbar = this.f23361b;
        if (cToolbar == null) {
            C35645f0.m144260S("mToolBar");
            cToolbar = null;
        }
        KnowledgeGraphViewModel knowledgeGraphViewModel = this.f23360a;
        if (knowledgeGraphViewModel == null) {
            C35645f0.m144260S("mViewModel");
            knowledgeGraphViewModel = null;
        }
        KnowledgeGraphNode knowledgeNode = knowledgeGraphViewModel.m27327n().getKnowledgeNode();
        cToolbar.setTitle(knowledgeNode != null ? knowledgeNode.getNextName() : null);
        KnowledgeGraphViewModel knowledgeGraphViewModel2 = this.f23360a;
        if (knowledgeGraphViewModel2 == null) {
            C35645f0.m144260S("mViewModel");
            knowledgeGraphViewModel2 = null;
        }
        Params paramsM27327n = knowledgeGraphViewModel2.m27327n();
        KnowledgeGraphViewModel knowledgeGraphViewModel3 = this.f23360a;
        if (knowledgeGraphViewModel3 == null) {
            C35645f0.m144260S("mViewModel");
            knowledgeGraphViewModel3 = null;
        }
        KnowledgeGraphNode knowledgeNode2 = knowledgeGraphViewModel3.m27327n().getKnowledgeNode();
        paramsM27327n.setTopicId(String.valueOf(knowledgeNode2 != null ? Integer.valueOf(knowledgeNode2.getNextId()) : null));
        m27278j5();
        m27290w5();
    }

    /* renamed from: J5 */
    public final void m27288J5() {
        CToolbar cToolbar = this.f23361b;
        if (cToolbar == null) {
            C35645f0.m144260S("mToolBar");
            cToolbar = null;
        }
        KnowledgeGraphViewModel knowledgeGraphViewModel = this.f23360a;
        if (knowledgeGraphViewModel == null) {
            C35645f0.m144260S("mViewModel");
            knowledgeGraphViewModel = null;
        }
        KnowledgeGraphNode knowledgeNode = knowledgeGraphViewModel.m27327n().getKnowledgeNode();
        cToolbar.setTitle(knowledgeNode != null ? knowledgeNode.getPreName() : null);
        KnowledgeGraphViewModel knowledgeGraphViewModel2 = this.f23360a;
        if (knowledgeGraphViewModel2 == null) {
            C35645f0.m144260S("mViewModel");
            knowledgeGraphViewModel2 = null;
        }
        Params paramsM27327n = knowledgeGraphViewModel2.m27327n();
        KnowledgeGraphViewModel knowledgeGraphViewModel3 = this.f23360a;
        if (knowledgeGraphViewModel3 == null) {
            C35645f0.m144260S("mViewModel");
            knowledgeGraphViewModel3 = null;
        }
        KnowledgeGraphNode knowledgeNode2 = knowledgeGraphViewModel3.m27327n().getKnowledgeNode();
        paramsM27327n.setTopicId(String.valueOf(knowledgeNode2 != null ? Integer.valueOf(knowledgeNode2.getPreId()) : null));
        m27278j5();
        m27290w5();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(@NotNull String value) {
        C35645f0.m144276p(value, "value");
        if (TextUtils.isEmpty(value)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(value);
            if ("knowledge_graph_event".equals(jSONObject.optString("typeflag"))) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(C39569b.a.f143600m);
                ScrollableViewPager scrollableViewPager = null;
                Integer numValueOf = jSONObjectOptJSONObject != null ? Integer.valueOf(jSONObjectOptJSONObject.optInt("selectIndex")) : null;
                C35645f0.m144273m(numValueOf);
                this.f23367h = numValueOf.intValue();
                ScrollableViewPager scrollableViewPager2 = this.f23365f;
                if (scrollableViewPager2 == null) {
                    C35645f0.m144260S("mViewPager");
                } else {
                    scrollableViewPager = scrollableViewPager2;
                }
                scrollableViewPager.setCurrentItem(this.f23367h);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: s5 */
    public final void m27289s5() {
        KnowledgeGraphViewModel knowledgeGraphViewModel = this.f23360a;
        if (knowledgeGraphViewModel == null) {
            C35645f0.m144260S("mViewModel");
            knowledgeGraphViewModel = null;
        }
        C6932e.m25624f(this, knowledgeGraphViewModel.m27327n().getClazzId(), this, new Observer() { // from class: com.chaoxing.fanya.aphone.ui.course.microCourse.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KnowledgeGraphActivity.m27282t5(this.f23411a, (Clazz) obj);
            }
        });
    }

    /* renamed from: w5 */
    public final void m27290w5() {
        KnowledgeGraphViewModel knowledgeGraphViewModel = this.f23360a;
        if (knowledgeGraphViewModel == null) {
            C35645f0.m144260S("mViewModel");
            knowledgeGraphViewModel = null;
        }
        knowledgeGraphViewModel.m27324j(this, new InterfaceC22118e() { // from class: com.chaoxing.fanya.aphone.ui.course.microCourse.c
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                KnowledgeGraphActivity.m27285x5(this.f23408a);
            }
        });
    }

    /* renamed from: y5 */
    public final Fragment m27291y5(String str) {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(str);
        webViewerParams.setToolbarType(0);
        webViewerParams.setUseClientTool(0);
        WebAppViewerFragment webAppViewerFragmentM93488qa = WebAppViewerFragment.m93488qa(webViewerParams);
        C35645f0.m144273m(webAppViewerFragmentM93488qa);
        return webAppViewerFragmentM93488qa;
    }

    /* renamed from: C5 */
    public static final void m27257C5(KnowledgeGraphActivity knowledgeGraphActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        knowledgeGraphActivity.m27287H5();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: E5 */
    public static final void m27258E5(KnowledgeGraphActivity knowledgeGraphActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        knowledgeGraphActivity.m27288J5();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: L5 */
    public static final C35487h2 m27263L5(KnowledgeGraphActivity knowledgeGraphActivity, String str) throws Resources.NotFoundException {
        knowledgeGraphActivity.m27259F5();
        return C35487h2.f133515a;
    }

    /* renamed from: O5 */
    public static final C35487h2 m27264O5(KnowledgeGraphActivity knowledgeGraphActivity, KnowledgeGraphNode knowledgeGraphNode) {
        KnowledgeGraphViewModel knowledgeGraphViewModel = null;
        if (knowledgeGraphNode.getNextId() > 0) {
            ImageView imageView = knowledgeGraphActivity.f23364e;
            if (imageView == null) {
                C35645f0.m144260S("mIvNext");
                imageView = null;
            }
            imageView.setVisibility(0);
        } else {
            ImageView imageView2 = knowledgeGraphActivity.f23364e;
            if (imageView2 == null) {
                C35645f0.m144260S("mIvNext");
                imageView2 = null;
            }
            imageView2.setVisibility(8);
        }
        if (knowledgeGraphNode.getPreId() > 0) {
            ImageView imageView3 = knowledgeGraphActivity.f23363d;
            if (imageView3 == null) {
                C35645f0.m144260S("mIvPrevious");
                imageView3 = null;
            }
            imageView3.setVisibility(0);
        } else {
            ImageView imageView4 = knowledgeGraphActivity.f23363d;
            if (imageView4 == null) {
                C35645f0.m144260S("mIvPrevious");
                imageView4 = null;
            }
            imageView4.setVisibility(8);
        }
        KnowledgeGraphViewModel knowledgeGraphViewModel2 = knowledgeGraphActivity.f23360a;
        if (knowledgeGraphViewModel2 == null) {
            C35645f0.m144260S("mViewModel");
        } else {
            knowledgeGraphViewModel = knowledgeGraphViewModel2;
        }
        knowledgeGraphViewModel.m27327n().setKnowledgeNode(knowledgeGraphNode);
        return C35487h2.f133515a;
    }

    private final void initData() {
        m27289s5();
        m27283u5();
        m27278j5();
    }

    /* renamed from: n5 */
    public static final void m27280n5(KnowledgeGraphActivity knowledgeGraphActivity) {
        knowledgeGraphActivity.m27279l5();
    }

    /* renamed from: q5 */
    public static final void m27281q5(KnowledgeGraphActivity knowledgeGraphActivity, C35109t c35109t) {
        if (c35109t.isSuccessful() && ((CourseBaseResponse) c35109t.m139286g()).isStatus() && ((CourseBaseResponse) c35109t.m139286g()).getData() != null) {
            CToolbar cToolbar = null;
            if (((CozeAuth) ((CourseBaseResponse) c35109t.m139286g()).getData()).isShowAiAssistant()) {
                CToolbar cToolbar2 = knowledgeGraphActivity.f23361b;
                if (cToolbar2 == null) {
                    C35645f0.m144260S("mToolBar");
                } else {
                    cToolbar = cToolbar2;
                }
                cToolbar.getRightAction().setVisibility(0);
                return;
            }
            CToolbar cToolbar3 = knowledgeGraphActivity.f23361b;
            if (cToolbar3 == null) {
                C35645f0.m144260S("mToolBar");
            } else {
                cToolbar = cToolbar3;
            }
            cToolbar.getRightAction().setVisibility(8);
        }
    }

    /* renamed from: v5 */
    public static final void m27284v5(KnowledgeGraphActivity knowledgeGraphActivity) {
        knowledgeGraphActivity.m27283u5();
    }

    /* renamed from: x5 */
    public static final void m27285x5(KnowledgeGraphActivity knowledgeGraphActivity) {
        knowledgeGraphActivity.m27290w5();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) throws SQLiteException {
        Params params;
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(bundle);
        setContentView(C8207R.layout.activity_knowlege_graph);
        EventBus.getDefault().register(this);
        ViewModelProvider.AndroidViewModelFactory.Companion companion = ViewModelProvider.AndroidViewModelFactory.Companion;
        Application application = getApplication();
        C35645f0.m144275o(application, "getApplication(...)");
        this.f23360a = (KnowledgeGraphViewModel) companion.getInstance(application).create(KnowledgeGraphViewModel.class);
        if (getIntent().getExtras() != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                Bundle extras = getIntent().getExtras();
                C35645f0.m144273m(extras);
                Object parcelable = extras.getParcelable("params", Params.class);
                C35645f0.m144273m(parcelable);
                params = (Params) parcelable;
            } else {
                Bundle extras2 = getIntent().getExtras();
                C35645f0.m144273m(extras2);
                Parcelable parcelable2 = extras2.getParcelable("params");
                C35645f0.m144273m(parcelable2);
                params = (Params) parcelable2;
            }
            KnowledgeGraphViewModel knowledgeGraphViewModel = this.f23360a;
            if (knowledgeGraphViewModel == null) {
                C35645f0.m144260S("mViewModel");
                knowledgeGraphViewModel = null;
            }
            knowledgeGraphViewModel.m27328o(params);
        }
        initView();
        initData();
        m27262K5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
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
}
