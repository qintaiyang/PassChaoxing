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
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.aphone.p212ui.course.CourseArgs;
import com.chaoxing.fanya.aphone.p212ui.course.TeacherCourseDataFragment;
import com.chaoxing.fanya.aphone.p212ui.course.microCourse.TeacherKnowledgeGraphActivity;
import com.chaoxing.fanya.aphone.p212ui.course.microCourse.data.KnowledgeGraphNode;
import com.chaoxing.fanya.aphone.view.tablayout.ScaleTransitionPagerTitleView;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.course.bean.CozeAuth;
import com.chaoxing.mobile.fanya.CourseAuthority;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.recent.C20742j;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment;
import com.chaoxing.mobile.widget.ScrollableViewPager;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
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
import java.util.List;
import k80.C35286a;
import kotlin.C35487h2;
import kotlin.InterfaceC36764z;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35635a0;
import ml.C37771h;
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
public final class TeacherKnowledgeGraphActivity extends BaseActivity {

    /* renamed from: k */
    @NotNull
    public static final C7338a f23385k = new C7338a(null);

    /* renamed from: a */
    public TeacherKnowledgeGraphViewModel f23386a;

    /* renamed from: b */
    public CToolbar f23387b;

    /* renamed from: c */
    public MagicIndicator f23388c;

    /* renamed from: d */
    public ImageView f23389d;

    /* renamed from: e */
    public ImageView f23390e;

    /* renamed from: f */
    public ScrollableViewPager f23391f;

    /* renamed from: g */
    public KnowledgePageAdapter f23392g;

    /* renamed from: h */
    public int f23393h;

    /* renamed from: i */
    public Course f23394i;

    /* renamed from: j */
    @NotNull
    public final AbstractC33877a f23395j = new C7339b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class KnowledgePageAdapter extends FragmentStatePagerAdapter {

        /* renamed from: a */
        @NotNull
        public final List<Fragment> f23396a;

        /* renamed from: b */
        @NotNull
        public final List<String> f23397b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public KnowledgePageAdapter(@NotNull FragmentManager fm2) {
            super(fm2);
            C35645f0.m144276p(fm2, "fm");
            this.f23396a = new ArrayList();
            this.f23397b = new ArrayList();
        }

        /* renamed from: c */
        private final void m27366c(int i11, Fragment fragment, String str) {
            if (i11 > this.f23396a.size()) {
                i11 = this.f23396a.size();
            }
            this.f23396a.add(i11, fragment);
            this.f23397b.add(i11, str);
        }

        /* renamed from: d */
        public final void m27367d(@NotNull Fragment fragment, @NotNull String title) {
            C35645f0.m144276p(fragment, "fragment");
            C35645f0.m144276p(title, "title");
            this.f23396a.add(fragment);
            this.f23397b.add(title);
        }

        @Override // androidx.fragment.app.FragmentStatePagerAdapter, androidx.viewpager.widget.PagerAdapter
        public void destroyItem(@NotNull ViewGroup container, int i11, @NotNull Object object) {
            C35645f0.m144276p(container, "container");
            C35645f0.m144276p(object, "object");
            super.destroyItem(container, i11, object);
        }

        /* renamed from: e */
        public final void m27368e() {
            this.f23396a.clear();
            this.f23397b.clear();
            notifyDataSetChanged();
        }

        /* renamed from: f */
        public final int m27369f(@NotNull String tag) {
            C35645f0.m144276p(tag, "tag");
            return this.f23397b.indexOf(tag);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return this.f23396a.size();
        }

        @Override // androidx.fragment.app.FragmentStatePagerAdapter
        @NotNull
        public Fragment getItem(int i11) {
            return this.f23396a.get(i11);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getItemPosition(@NotNull Object object) {
            C35645f0.m144276p(object, "object");
            return -2;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @NotNull
        public CharSequence getPageTitle(int i11) {
            return this.f23397b.get(i11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33599g
    public static final class Params implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<Params> CREATOR = new C7337a();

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
        /* renamed from: com.chaoxing.fanya.aphone.ui.course.microCourse.TeacherKnowledgeGraphActivity$Params$a */
        public static final class C7337a implements Parcelable.Creator<Params> {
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
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.microCourse.TeacherKnowledgeGraphActivity$a */
    public static final class C7338a {
        public /* synthetic */ C7338a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C7338a() {
        }

        @InterfaceC38930o
        /* renamed from: a */
        public final void m27372a(@NotNull Params data, @NotNull Context context) {
            C35645f0.m144276p(data, "data");
            C35645f0.m144276p(context, "context");
            Intent intent = new Intent(context, (Class<?>) TeacherKnowledgeGraphActivity.class);
            Bundle bundle = new Bundle();
            bundle.putParcelable("params", data);
            intent.putExtras(bundle);
            context.startActivity(intent);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.microCourse.TeacherKnowledgeGraphActivity$b */
    public static final class C7339b extends AbstractC33877a {
        public C7339b() {
        }

        @Override // i80.AbstractC33877a
        /* renamed from: a */
        public int mo21812a() {
            ScrollableViewPager scrollableViewPager = TeacherKnowledgeGraphActivity.this.f23391f;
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
            ScrollableViewPager scrollableViewPager = TeacherKnowledgeGraphActivity.this.f23391f;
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
            final TeacherKnowledgeGraphActivity teacherKnowledgeGraphActivity = TeacherKnowledgeGraphActivity.this;
            scaleTransitionPagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.fanya.aphone.ui.course.microCourse.c0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws Resources.NotFoundException {
                    TeacherKnowledgeGraphActivity.C7339b.m27374j(teacherKnowledgeGraphActivity, i11, view);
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
        public static final void m27374j(TeacherKnowledgeGraphActivity teacherKnowledgeGraphActivity, int i11, View view) throws Resources.NotFoundException {
            NBSActionInstrumentation.onClickEventEnter(view);
            ScrollableViewPager scrollableViewPager = teacherKnowledgeGraphActivity.f23391f;
            if (scrollableViewPager == null) {
                C35645f0.m144260S("mViewPager");
                scrollableViewPager = null;
            }
            scrollableViewPager.setCurrentItem(i11);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.microCourse.TeacherKnowledgeGraphActivity$c */
    public static final class C7340c implements Observer, InterfaceC35635a0 {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39210l f23399a;

        public C7340c(InterfaceC39210l function) {
            C35645f0.m144276p(function, "function");
            this.f23399a = function;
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
            return this.f23399a;
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f23399a.invoke(obj);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    /* renamed from: A5 */
    public static final void m27329A5(TeacherKnowledgeGraphActivity teacherKnowledgeGraphActivity, CToolbar cToolbar, View view) {
        if (C35645f0.m144267g(view, cToolbar != null ? cToolbar.getLeftAction() : null)) {
            teacherKnowledgeGraphActivity.onBackPressed();
            return;
        }
        if (C35645f0.m144267g(view, cToolbar != null ? cToolbar.getRightAction() : null)) {
            teacherKnowledgeGraphActivity.m27335I5();
            return;
        }
        if (C35645f0.m144267g(view, cToolbar != null ? cToolbar.getRightAction2() : null)) {
            teacherKnowledgeGraphActivity.m27336J5();
        }
    }

    /* renamed from: F5 */
    private final void m27332F5() throws Resources.NotFoundException {
        Object obj;
        String str;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        C35645f0.m144275o(supportFragmentManager, "getSupportFragmentManager(...)");
        this.f23392g = new KnowledgePageAdapter(supportFragmentManager);
        ScrollableViewPager scrollableViewPager = this.f23391f;
        KnowledgePageAdapter knowledgePageAdapter = null;
        if (scrollableViewPager == null) {
            C35645f0.m144260S("mViewPager");
            scrollableViewPager = null;
        }
        KnowledgePageAdapter knowledgePageAdapter2 = this.f23392g;
        if (knowledgePageAdapter2 == null) {
            C35645f0.m144260S("mPagerAdapter");
            knowledgePageAdapter2 = null;
        }
        scrollableViewPager.setAdapter(knowledgePageAdapter2);
        ScrollableViewPager scrollableViewPager2 = this.f23391f;
        if (scrollableViewPager2 == null) {
            C35645f0.m144260S("mViewPager");
            scrollableViewPager2 = null;
        }
        scrollableViewPager2.setOffscreenPageLimit(5);
        TeacherKnowledgeGraphViewModel teacherKnowledgeGraphViewModel = this.f23386a;
        if (teacherKnowledgeGraphViewModel == null) {
            C35645f0.m144260S("mViewModel");
            teacherKnowledgeGraphViewModel = null;
        }
        String courseId = teacherKnowledgeGraphViewModel.m27389o().getCourseId();
        TeacherKnowledgeGraphViewModel teacherKnowledgeGraphViewModel2 = this.f23386a;
        if (teacherKnowledgeGraphViewModel2 == null) {
            C35645f0.m144260S("mViewModel");
            teacherKnowledgeGraphViewModel2 = null;
        }
        String clazzId = teacherKnowledgeGraphViewModel2.m27389o().getClazzId();
        TeacherKnowledgeGraphViewModel teacherKnowledgeGraphViewModel3 = this.f23386a;
        if (teacherKnowledgeGraphViewModel3 == null) {
            C35645f0.m144260S("mViewModel");
            teacherKnowledgeGraphViewModel3 = null;
        }
        String cpi = teacherKnowledgeGraphViewModel3.m27389o().getCpi();
        TeacherKnowledgeGraphViewModel teacherKnowledgeGraphViewModel4 = this.f23386a;
        if (teacherKnowledgeGraphViewModel4 == null) {
            C35645f0.m144260S("mViewModel");
            teacherKnowledgeGraphViewModel4 = null;
        }
        teacherKnowledgeGraphViewModel4.m27389o().getBbsId();
        TeacherKnowledgeGraphViewModel teacherKnowledgeGraphViewModel5 = this.f23386a;
        if (teacherKnowledgeGraphViewModel5 == null) {
            C35645f0.m144260S("mViewModel");
            teacherKnowledgeGraphViewModel5 = null;
        }
        String topicId = teacherKnowledgeGraphViewModel5.m27389o().getTopicId();
        TeacherKnowledgeGraphViewModel teacherKnowledgeGraphViewModel6 = this.f23386a;
        if (teacherKnowledgeGraphViewModel6 == null) {
            C35645f0.m144260S("mViewModel");
            teacherKnowledgeGraphViewModel6 = null;
        }
        teacherKnowledgeGraphViewModel6.m27389o().getTopicTitle();
        TeacherKnowledgeGraphViewModel teacherKnowledgeGraphViewModel7 = this.f23386a;
        if (teacherKnowledgeGraphViewModel7 == null) {
            C35645f0.m144260S("mViewModel");
            teacherKnowledgeGraphViewModel7 = null;
        }
        CourseAuthority value = teacherKnowledgeGraphViewModel7.m27383g().getValue();
        if (value != null) {
            String strM139390o = C35143b.m139390o(clazzId, courseId, cpi, topicId);
            C35645f0.m144273m(strM139390o);
            Fragment fragmentM27363y5 = m27363y5(strM139390o);
            KnowledgePageAdapter knowledgePageAdapter3 = this.f23392g;
            if (knowledgePageAdapter3 == null) {
                C35645f0.m144260S("mPagerAdapter");
                knowledgePageAdapter3 = null;
            }
            String string = getString(C8207R.string.knowledge_graph_tab_statitic);
            C35645f0.m144275o(string, "getString(...)");
            knowledgePageAdapter3.m27367d(fragmentM27363y5, string);
            TeacherKnowledgeGraphViewModel teacherKnowledgeGraphViewModel8 = this.f23386a;
            if (teacherKnowledgeGraphViewModel8 == null) {
                C35645f0.m144260S("mViewModel");
                teacherKnowledgeGraphViewModel8 = null;
            }
            String value2 = teacherKnowledgeGraphViewModel8.m27387m().getValue();
            if (TextUtils.isEmpty(value2) || "0".equals(value2)) {
                obj = "0";
                str = "getString(...)";
            } else {
                obj = "0";
                str = "getString(...)";
                KnowledgeGraphContentFragment knowledgeGraphContentFragmentM27305tb = KnowledgeGraphContentFragment.m27305tb(C40492a.m164732Y0(clazzId, courseId, value2, 0, 1, "false", cpi, -1, C40111a.f146200j));
                C35645f0.m144275o(knowledgeGraphContentFragmentM27305tb, "newInstance(...)");
                KnowledgePageAdapter knowledgePageAdapter4 = this.f23392g;
                if (knowledgePageAdapter4 == null) {
                    C35645f0.m144260S("mPagerAdapter");
                    knowledgePageAdapter4 = null;
                }
                String string2 = getString(C8207R.string.knowledge_graph_tab_content);
                C35645f0.m144275o(string2, str);
                knowledgePageAdapter4.m27367d(knowledgeGraphContentFragmentM27305tb, string2);
            }
            if (value.getInformation() == 1) {
                CourseArgs courseArgs = new CourseArgs();
                courseArgs.setTitle(null);
                courseArgs.setCourseId(courseId);
                courseArgs.setRootId("");
                courseArgs.setSearchKey("");
                courseArgs.setmNextPage(1);
                courseArgs.setSearch(false);
                courseArgs.setShowToolBar(true);
                courseArgs.setShowSearchBar(true);
                courseArgs.setUnitId("");
                TeacherCourseDataFragment teacherCourseDataFragmentM26954Ma = TeacherCourseDataFragment.m26954Ma(courseArgs, true, topicId);
                KnowledgePageAdapter knowledgePageAdapter5 = this.f23392g;
                if (knowledgePageAdapter5 == null) {
                    C35645f0.m144260S("mPagerAdapter");
                    knowledgePageAdapter5 = null;
                }
                C35645f0.m144273m(teacherCourseDataFragmentM26954Ma);
                String string3 = getString(C8207R.string.knowledge_graph_tab_resource);
                C35645f0.m144275o(string3, str);
                knowledgePageAdapter5.m27367d(teacherCourseDataFragmentM26954Ma, string3);
            }
            if (value.getPhoneDiscuss() == 1 && !TextUtils.isEmpty(value2) && !obj.equals(value2)) {
                CToolbar cToolbar = this.f23387b;
                if (cToolbar == null) {
                    C35645f0.m144260S("mToolBar");
                    cToolbar = null;
                }
                cToolbar.getRightAction2().setVisibility(0);
                CToolbar cToolbar2 = this.f23387b;
                if (cToolbar2 == null) {
                    C35645f0.m144260S("mToolBar");
                    cToolbar2 = null;
                }
                cToolbar2.getRightAction2().setText(getString(C8207R.string.knowledge_graph_tab_topic));
                CToolbar cToolbar3 = this.f23387b;
                if (cToolbar3 == null) {
                    C35645f0.m144260S("mToolBar");
                    cToolbar3 = null;
                }
                cToolbar3.getRightAction2().setTextColor(getResources().getColor(C8207R.color.chaoxing_blue));
            }
        }
        MagicIndicator magicIndicator = this.f23388c;
        if (magicIndicator == null) {
            C35645f0.m144260S("mTabs");
            magicIndicator = null;
        }
        magicIndicator.setVisibility(0);
        KnowledgePageAdapter knowledgePageAdapter6 = this.f23392g;
        if (knowledgePageAdapter6 == null) {
            C35645f0.m144260S("mPagerAdapter");
        } else {
            knowledgePageAdapter = knowledgePageAdapter6;
        }
        knowledgePageAdapter.notifyDataSetChanged();
        m27364z5();
    }

    @InterfaceC38930o
    /* renamed from: G5 */
    public static final void m27333G5(@NotNull Params params, @NotNull Context context) {
        f23385k.m27372a(params, context);
    }

    /* renamed from: H5 */
    private final void m27334H5() {
        CToolbar cToolbar = this.f23387b;
        if (cToolbar == null) {
            C35645f0.m144260S("mToolBar");
            cToolbar = null;
        }
        TeacherKnowledgeGraphViewModel teacherKnowledgeGraphViewModel = this.f23386a;
        if (teacherKnowledgeGraphViewModel == null) {
            C35645f0.m144260S("mViewModel");
            teacherKnowledgeGraphViewModel = null;
        }
        KnowledgeGraphNode knowledgeNode = teacherKnowledgeGraphViewModel.m27389o().getKnowledgeNode();
        cToolbar.setTitle(knowledgeNode != null ? knowledgeNode.getNextName() : null);
        TeacherKnowledgeGraphViewModel teacherKnowledgeGraphViewModel2 = this.f23386a;
        if (teacherKnowledgeGraphViewModel2 == null) {
            C35645f0.m144260S("mViewModel");
            teacherKnowledgeGraphViewModel2 = null;
        }
        Params paramsM27389o = teacherKnowledgeGraphViewModel2.m27389o();
        TeacherKnowledgeGraphViewModel teacherKnowledgeGraphViewModel3 = this.f23386a;
        if (teacherKnowledgeGraphViewModel3 == null) {
            C35645f0.m144260S("mViewModel");
            teacherKnowledgeGraphViewModel3 = null;
        }
        KnowledgeGraphNode knowledgeNode2 = teacherKnowledgeGraphViewModel3.m27389o().getKnowledgeNode();
        paramsM27389o.setTopicId(String.valueOf(knowledgeNode2 != null ? Integer.valueOf(knowledgeNode2.getNextId()) : null));
        m27354j5();
        m27361w5();
    }

    /* renamed from: I5 */
    private final void m27335I5() {
        CozeCourse cozeCourse = new CozeCourse();
        Course course = this.f23394i;
        Course course2 = null;
        if (course == null) {
            C35645f0.m144260S("mCourse");
            course = null;
        }
        cozeCourse.setCourseId(course.f23564id);
        Course course3 = this.f23394i;
        if (course3 == null) {
            C35645f0.m144260S("mCourse");
            course3 = null;
        }
        cozeCourse.setCourseName(course3.name);
        cozeCourse.setTeacher(true);
        TeacherKnowledgeGraphViewModel teacherKnowledgeGraphViewModel = this.f23386a;
        if (teacherKnowledgeGraphViewModel == null) {
            C35645f0.m144260S("mViewModel");
            teacherKnowledgeGraphViewModel = null;
        }
        cozeCourse.setPersonId(teacherKnowledgeGraphViewModel.m27389o().getCpi());
        Course course4 = this.f23394i;
        if (course4 == null) {
            C35645f0.m144260S("mCourse");
            course4 = null;
        }
        cozeCourse.setUnitId(course4.belongschoolid);
        Course course5 = this.f23394i;
        if (course5 == null) {
            C35645f0.m144260S("mCourse");
            course5 = null;
        }
        if (course5.clazzList != null) {
            Course course6 = this.f23394i;
            if (course6 == null) {
                C35645f0.m144260S("mCourse");
                course6 = null;
            }
            ArrayList<Clazz> clazzList = course6.clazzList;
            C35645f0.m144275o(clazzList, "clazzList");
            if (!clazzList.isEmpty()) {
                Course course7 = this.f23394i;
                if (course7 == null) {
                    C35645f0.m144260S("mCourse");
                } else {
                    course2 = course7;
                }
                cozeCourse.setClazzId(course2.clazzList.get(0).f23564id);
            }
        }
        C5993c.m20589c().m20594g(this, cozeCourse);
    }

    /* renamed from: J5 */
    private final void m27336J5() {
        Course course;
        TeacherKnowledgeGraphViewModel teacherKnowledgeGraphViewModel = this.f23386a;
        Course course2 = null;
        if (teacherKnowledgeGraphViewModel == null) {
            C35645f0.m144260S("mViewModel");
            teacherKnowledgeGraphViewModel = null;
        }
        teacherKnowledgeGraphViewModel.m27389o().getCourseId();
        TeacherKnowledgeGraphViewModel teacherKnowledgeGraphViewModel2 = this.f23386a;
        if (teacherKnowledgeGraphViewModel2 == null) {
            C35645f0.m144260S("mViewModel");
            teacherKnowledgeGraphViewModel2 = null;
        }
        teacherKnowledgeGraphViewModel2.m27389o().getClazzId();
        TeacherKnowledgeGraphViewModel teacherKnowledgeGraphViewModel3 = this.f23386a;
        if (teacherKnowledgeGraphViewModel3 == null) {
            C35645f0.m144260S("mViewModel");
            teacherKnowledgeGraphViewModel3 = null;
        }
        String bbsId = teacherKnowledgeGraphViewModel3.m27389o().getBbsId();
        TeacherKnowledgeGraphViewModel teacherKnowledgeGraphViewModel4 = this.f23386a;
        if (teacherKnowledgeGraphViewModel4 == null) {
            C35645f0.m144260S("mViewModel");
            teacherKnowledgeGraphViewModel4 = null;
        }
        String value = teacherKnowledgeGraphViewModel4.m27387m().getValue();
        if (C26117w.m106865q(bbsId)) {
            C6518a.m23606k(this, "课程bbsid不能为空").m23623s();
            return;
        }
        Course course3 = this.f23394i;
        if (course3 == null) {
            C35645f0.m144260S("mCourse");
            course3 = null;
        }
        if (course3.clazzList != null) {
            Course course4 = this.f23394i;
            if (course4 == null) {
                C35645f0.m144260S("mCourse");
                course4 = null;
            }
            if (!course4.clazzList.isEmpty()) {
                Course course5 = this.f23394i;
                if (course5 == null) {
                    C35645f0.m144260S("mCourse");
                    course5 = null;
                }
                String str = course5.bbsid;
                Course course6 = this.f23394i;
                if (course6 == null) {
                    C35645f0.m144260S("mCourse");
                    course = null;
                } else {
                    course = course6;
                }
                Course course7 = this.f23394i;
                if (course7 == null) {
                    C35645f0.m144260S("mCourse");
                    course7 = null;
                }
                int i11 = course7.role;
                Course course8 = this.f23394i;
                if (course8 == null) {
                    C35645f0.m144260S("mCourse");
                } else {
                    course2 = course8;
                }
                startActivity(C14125v.m54291f(this, null, str, null, course, i11, -1, course2.clazzList, value));
            }
        }
    }

    /* renamed from: K5 */
    private final void m27337K5() {
        CToolbar cToolbar = this.f23387b;
        if (cToolbar == null) {
            C35645f0.m144260S("mToolBar");
            cToolbar = null;
        }
        TeacherKnowledgeGraphViewModel teacherKnowledgeGraphViewModel = this.f23386a;
        if (teacherKnowledgeGraphViewModel == null) {
            C35645f0.m144260S("mViewModel");
            teacherKnowledgeGraphViewModel = null;
        }
        KnowledgeGraphNode knowledgeNode = teacherKnowledgeGraphViewModel.m27389o().getKnowledgeNode();
        cToolbar.setTitle(knowledgeNode != null ? knowledgeNode.getPreName() : null);
        TeacherKnowledgeGraphViewModel teacherKnowledgeGraphViewModel2 = this.f23386a;
        if (teacherKnowledgeGraphViewModel2 == null) {
            C35645f0.m144260S("mViewModel");
            teacherKnowledgeGraphViewModel2 = null;
        }
        Params paramsM27389o = teacherKnowledgeGraphViewModel2.m27389o();
        TeacherKnowledgeGraphViewModel teacherKnowledgeGraphViewModel3 = this.f23386a;
        if (teacherKnowledgeGraphViewModel3 == null) {
            C35645f0.m144260S("mViewModel");
            teacherKnowledgeGraphViewModel3 = null;
        }
        KnowledgeGraphNode knowledgeNode2 = teacherKnowledgeGraphViewModel3.m27389o().getKnowledgeNode();
        paramsM27389o.setTopicId(String.valueOf(knowledgeNode2 != null ? Integer.valueOf(knowledgeNode2.getPreId()) : null));
        m27354j5();
        m27361w5();
    }

    /* renamed from: L5 */
    private final void m27338L5() {
        TeacherKnowledgeGraphViewModel teacherKnowledgeGraphViewModel = this.f23386a;
        TeacherKnowledgeGraphViewModel teacherKnowledgeGraphViewModel2 = null;
        if (teacherKnowledgeGraphViewModel == null) {
            C35645f0.m144260S("mViewModel");
            teacherKnowledgeGraphViewModel = null;
        }
        teacherKnowledgeGraphViewModel.m27387m().observe(this, new C7340c(new InterfaceC39210l() { // from class: com.chaoxing.fanya.aphone.ui.course.microCourse.w
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return TeacherKnowledgeGraphActivity.m27341R5(this.f23440a, (String) obj);
            }
        }));
        TeacherKnowledgeGraphViewModel teacherKnowledgeGraphViewModel3 = this.f23386a;
        if (teacherKnowledgeGraphViewModel3 == null) {
            C35645f0.m144260S("mViewModel");
            teacherKnowledgeGraphViewModel3 = null;
        }
        teacherKnowledgeGraphViewModel3.m27383g().observe(this, new C7340c(new InterfaceC39210l() { // from class: com.chaoxing.fanya.aphone.ui.course.microCourse.x
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return TeacherKnowledgeGraphActivity.m27339O5(this.f23441a, (CourseAuthority) obj);
            }
        }));
        TeacherKnowledgeGraphViewModel teacherKnowledgeGraphViewModel4 = this.f23386a;
        if (teacherKnowledgeGraphViewModel4 == null) {
            C35645f0.m144260S("mViewModel");
        } else {
            teacherKnowledgeGraphViewModel2 = teacherKnowledgeGraphViewModel4;
        }
        teacherKnowledgeGraphViewModel2.m27388n().observe(this, new C7340c(new InterfaceC39210l() { // from class: com.chaoxing.fanya.aphone.ui.course.microCourse.y
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return TeacherKnowledgeGraphActivity.m27340P5(this.f23442a, (KnowledgeGraphNode) obj);
            }
        }));
    }

    /* renamed from: O5 */
    public static final C35487h2 m27339O5(TeacherKnowledgeGraphActivity teacherKnowledgeGraphActivity, CourseAuthority courseAuthority) {
        if (courseAuthority != null) {
            teacherKnowledgeGraphActivity.m27361w5();
        }
        return C35487h2.f133515a;
    }

    private final void initView() {
        String topicTitle;
        View viewFindViewById = findViewById(C8207R.id.toolbar);
        C35645f0.m144275o(viewFindViewById, "findViewById(...)");
        CToolbar cToolbar = (CToolbar) viewFindViewById;
        this.f23387b = cToolbar;
        ImageView imageView = null;
        if (cToolbar == null) {
            C35645f0.m144260S("mToolBar");
            cToolbar = null;
        }
        cToolbar.getRightAction().setActionIcon(C5947R.drawable.cxai_ic_star_home);
        CToolbar cToolbar2 = this.f23387b;
        if (cToolbar2 == null) {
            C35645f0.m144260S("mToolBar");
            cToolbar2 = null;
        }
        cToolbar2.getRightAction().setVisibility(8);
        TeacherKnowledgeGraphViewModel teacherKnowledgeGraphViewModel = this.f23386a;
        if (teacherKnowledgeGraphViewModel == null) {
            C35645f0.m144260S("mViewModel");
            teacherKnowledgeGraphViewModel = null;
        }
        teacherKnowledgeGraphViewModel.m27389o();
        TeacherKnowledgeGraphViewModel teacherKnowledgeGraphViewModel2 = this.f23386a;
        if (teacherKnowledgeGraphViewModel2 == null) {
            C35645f0.m144260S("mViewModel");
            teacherKnowledgeGraphViewModel2 = null;
        }
        if (TextUtils.isEmpty(teacherKnowledgeGraphViewModel2.m27389o().getTopicTitle())) {
            topicTitle = "知识点";
        } else {
            TeacherKnowledgeGraphViewModel teacherKnowledgeGraphViewModel3 = this.f23386a;
            if (teacherKnowledgeGraphViewModel3 == null) {
                C35645f0.m144260S("mViewModel");
                teacherKnowledgeGraphViewModel3 = null;
            }
            topicTitle = teacherKnowledgeGraphViewModel3.m27389o().getTopicTitle();
        }
        CToolbar cToolbar3 = this.f23387b;
        if (cToolbar3 == null) {
            C35645f0.m144260S("mToolBar");
            cToolbar3 = null;
        }
        cToolbar3.setTitle(topicTitle);
        View viewFindViewById2 = findViewById(C8207R.id.tabs);
        C35645f0.m144275o(viewFindViewById2, "findViewById(...)");
        this.f23388c = (MagicIndicator) viewFindViewById2;
        View viewFindViewById3 = findViewById(C8207R.id.vp_pager);
        C35645f0.m144275o(viewFindViewById3, "findViewById(...)");
        this.f23391f = (ScrollableViewPager) viewFindViewById3;
        CToolbar cToolbar4 = this.f23387b;
        if (cToolbar4 == null) {
            C35645f0.m144260S("mToolBar");
            cToolbar4 = null;
        }
        cToolbar4.setOnActionClickListener(new CToolbar.InterfaceC8173c() { // from class: com.chaoxing.fanya.aphone.ui.course.microCourse.z
            @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
            public final void onActionClick(CToolbar cToolbar5, View view) {
                TeacherKnowledgeGraphActivity.m27329A5(this.f23443a, cToolbar5, view);
            }
        });
        View viewFindViewById4 = findViewById(C8207R.id.iv_next);
        C35645f0.m144275o(viewFindViewById4, "findViewById(...)");
        ImageView imageView2 = (ImageView) viewFindViewById4;
        this.f23390e = imageView2;
        if (imageView2 == null) {
            C35645f0.m144260S("mIvNext");
            imageView2 = null;
        }
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.fanya.aphone.ui.course.microCourse.a0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TeacherKnowledgeGraphActivity.m27330C5(this.f23405a, view);
            }
        });
        View viewFindViewById5 = findViewById(C8207R.id.iv_previous);
        C35645f0.m144275o(viewFindViewById5, "findViewById(...)");
        ImageView imageView3 = (ImageView) viewFindViewById5;
        this.f23389d = imageView3;
        if (imageView3 == null) {
            C35645f0.m144260S("mIvPrevious");
        } else {
            imageView = imageView3;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.fanya.aphone.ui.course.microCourse.b0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TeacherKnowledgeGraphActivity.m27331E5(this.f23407a, view);
            }
        });
    }

    /* renamed from: j5 */
    private final void m27354j5() {
        TeacherKnowledgeGraphViewModel teacherKnowledgeGraphViewModel = this.f23386a;
        if (teacherKnowledgeGraphViewModel == null) {
            C35645f0.m144260S("mViewModel");
            teacherKnowledgeGraphViewModel = null;
        }
        teacherKnowledgeGraphViewModel.m27381d();
    }

    /* renamed from: l5 */
    private final void m27355l5() {
        TeacherKnowledgeGraphViewModel teacherKnowledgeGraphViewModel;
        TeacherKnowledgeGraphViewModel teacherKnowledgeGraphViewModel2 = this.f23386a;
        TeacherKnowledgeGraphViewModel teacherKnowledgeGraphViewModel3 = null;
        if (teacherKnowledgeGraphViewModel2 == null) {
            C35645f0.m144260S("mViewModel");
            teacherKnowledgeGraphViewModel = null;
        } else {
            teacherKnowledgeGraphViewModel = teacherKnowledgeGraphViewModel2;
        }
        TeacherKnowledgeGraphViewModel teacherKnowledgeGraphViewModel4 = this.f23386a;
        if (teacherKnowledgeGraphViewModel4 == null) {
            C35645f0.m144260S("mViewModel");
            teacherKnowledgeGraphViewModel4 = null;
        }
        String courseId = teacherKnowledgeGraphViewModel4.m27389o().getCourseId();
        TeacherKnowledgeGraphViewModel teacherKnowledgeGraphViewModel5 = this.f23386a;
        if (teacherKnowledgeGraphViewModel5 == null) {
            C35645f0.m144260S("mViewModel");
        } else {
            teacherKnowledgeGraphViewModel3 = teacherKnowledgeGraphViewModel5;
        }
        teacherKnowledgeGraphViewModel.m27382f(courseId, teacherKnowledgeGraphViewModel3.m27389o().getClazzId(), false, this, new InterfaceC22118e() { // from class: com.chaoxing.fanya.aphone.ui.course.microCourse.r
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                TeacherKnowledgeGraphActivity.m27356n5(this.f23435a);
            }
        }).observe(this, new C7340c(new InterfaceC39210l() { // from class: com.chaoxing.fanya.aphone.ui.course.microCourse.t
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return TeacherKnowledgeGraphActivity.m27357q5(this.f23437a, (C35109t) obj);
            }
        }));
    }

    /* renamed from: s5 */
    private final void m27358s5() {
        TeacherKnowledgeGraphViewModel teacherKnowledgeGraphViewModel = this.f23386a;
        if (teacherKnowledgeGraphViewModel == null) {
            C35645f0.m144260S("mViewModel");
            teacherKnowledgeGraphViewModel = null;
        }
        teacherKnowledgeGraphViewModel.m27384h(this, new InterfaceC22118e() { // from class: com.chaoxing.fanya.aphone.ui.course.microCourse.u
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                TeacherKnowledgeGraphActivity.m27359t5(this.f23438a);
            }
        });
    }

    /* renamed from: v5 */
    public static final C35487h2 m27360v5(TeacherKnowledgeGraphActivity teacherKnowledgeGraphActivity, Result result) throws InterruptedException {
        if (result == null || result.getStatus() != 1) {
            C6518a.m23606k(teacherKnowledgeGraphActivity, result == null ? "获取课程信息出错！" : result.getMessage()).m23623s();
        } else {
            Course course = (Course) result.getData();
            Course course2 = null;
            CToolbar cToolbar = null;
            if (course != null) {
                teacherKnowledgeGraphActivity.f23394i = course;
                TeacherKnowledgeGraphViewModel teacherKnowledgeGraphViewModel = teacherKnowledgeGraphActivity.f23386a;
                if (teacherKnowledgeGraphViewModel == null) {
                    C35645f0.m144260S("mViewModel");
                    teacherKnowledgeGraphViewModel = null;
                }
                teacherKnowledgeGraphViewModel.m27389o().setCourseName(course.name);
                TeacherKnowledgeGraphViewModel teacherKnowledgeGraphViewModel2 = teacherKnowledgeGraphActivity.f23386a;
                if (teacherKnowledgeGraphViewModel2 == null) {
                    C35645f0.m144260S("mViewModel");
                    teacherKnowledgeGraphViewModel2 = null;
                }
                teacherKnowledgeGraphViewModel2.m27389o().setUnitId(course.belongschoolid);
                if (course.role == 4) {
                    CToolbar cToolbar2 = teacherKnowledgeGraphActivity.f23387b;
                    if (cToolbar2 == null) {
                        C35645f0.m144260S("mToolBar");
                    } else {
                        cToolbar = cToolbar2;
                    }
                    cToolbar.getRightAction2().setVisibility(8);
                    C37771h.m155367z(teacherKnowledgeGraphActivity).m155382l(AccountManager.m97946E().m97969F().getUid(), "100000002", "tea_" + course.f23564id);
                    C20742j.m82062g().m82063e("100000002", "tea_" + course.f23564id);
                }
            } else {
                C6518a.m23606k(teacherKnowledgeGraphActivity, teacherKnowledgeGraphActivity.getResources().getString(C8207R.string.course_already_delete)).m23623s();
                C37771h c37771hM155367z = C37771h.m155367z(teacherKnowledgeGraphActivity);
                String uid = AccountManager.m97946E().m97969F().getUid();
                StringBuilder sb2 = new StringBuilder();
                sb2.append("tea_");
                Course course3 = teacherKnowledgeGraphActivity.f23394i;
                if (course3 == null) {
                    C35645f0.m144260S("mCourse");
                    course3 = null;
                }
                sb2.append(course3.f23564id);
                c37771hM155367z.m155382l(uid, "100000002", sb2.toString());
                C20742j c20742jM82062g = C20742j.m82062g();
                StringBuilder sb3 = new StringBuilder();
                sb3.append("tea_");
                Course course4 = teacherKnowledgeGraphActivity.f23394i;
                if (course4 == null) {
                    C35645f0.m144260S("mCourse");
                } else {
                    course2 = course4;
                }
                sb3.append(course2.f23564id);
                c20742jM82062g.m82063e("100000002", sb3.toString());
            }
        }
        return C35487h2.f133515a;
    }

    /* renamed from: w5 */
    private final void m27361w5() {
        TeacherKnowledgeGraphViewModel teacherKnowledgeGraphViewModel = this.f23386a;
        if (teacherKnowledgeGraphViewModel == null) {
            C35645f0.m144260S("mViewModel");
            teacherKnowledgeGraphViewModel = null;
        }
        teacherKnowledgeGraphViewModel.m27386k(this, new InterfaceC22118e() { // from class: com.chaoxing.fanya.aphone.ui.course.microCourse.s
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                TeacherKnowledgeGraphActivity.m27362x5(this.f23436a);
            }
        });
    }

    /* renamed from: y5 */
    private final Fragment m27363y5(String str) {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(str);
        webViewerParams.setToolbarType(0);
        webViewerParams.setUseClientTool(0);
        WebAppViewerFragment webAppViewerFragmentM93488qa = WebAppViewerFragment.m93488qa(webViewerParams);
        C35645f0.m144273m(webAppViewerFragmentM93488qa);
        return webAppViewerFragmentM93488qa;
    }

    /* renamed from: z5 */
    private final void m27364z5() throws Resources.NotFoundException {
        ScrollableViewPager scrollableViewPager = this.f23391f;
        MagicIndicator magicIndicator = null;
        if (scrollableViewPager == null) {
            C35645f0.m144260S("mViewPager");
            scrollableViewPager = null;
        }
        scrollableViewPager.setCurrentItem(this.f23393h);
        CommonNavigator commonNavigator = new CommonNavigator(this);
        commonNavigator.setAdapter(this.f23395j);
        commonNavigator.setIndicatorOnTop(true);
        MagicIndicator magicIndicator2 = this.f23388c;
        if (magicIndicator2 == null) {
            C35645f0.m144260S("mTabs");
            magicIndicator2 = null;
        }
        magicIndicator2.setNavigator(commonNavigator);
        MagicIndicator magicIndicator3 = this.f23388c;
        if (magicIndicator3 == null) {
            C35645f0.m144260S("mTabs");
            magicIndicator3 = null;
        }
        ScrollableViewPager scrollableViewPager2 = this.f23391f;
        if (scrollableViewPager2 == null) {
            C35645f0.m144260S("mViewPager");
            scrollableViewPager2 = null;
        }
        C32994e.m134097a(magicIndicator3, scrollableViewPager2);
        MagicIndicator magicIndicator4 = this.f23388c;
        if (magicIndicator4 == null) {
            C35645f0.m144260S("mTabs");
        } else {
            magicIndicator = magicIndicator4;
        }
        magicIndicator.m156238c(this.f23393h);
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
                this.f23393h = numValueOf.intValue();
                ScrollableViewPager scrollableViewPager2 = this.f23391f;
                if (scrollableViewPager2 == null) {
                    C35645f0.m144260S("mViewPager");
                } else {
                    scrollableViewPager = scrollableViewPager2;
                }
                scrollableViewPager.setCurrentItem(this.f23393h);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: u5 */
    public final void m27365u5() {
        Course course = new Course();
        TeacherKnowledgeGraphViewModel teacherKnowledgeGraphViewModel = this.f23386a;
        TeacherKnowledgeGraphViewModel teacherKnowledgeGraphViewModel2 = null;
        if (teacherKnowledgeGraphViewModel == null) {
            C35645f0.m144260S("mViewModel");
            teacherKnowledgeGraphViewModel = null;
        }
        course.f23564id = teacherKnowledgeGraphViewModel.m27389o().getCourseId();
        TeacherKnowledgeGraphViewModel teacherKnowledgeGraphViewModel3 = this.f23386a;
        if (teacherKnowledgeGraphViewModel3 == null) {
            C35645f0.m144260S("mViewModel");
        } else {
            teacherKnowledgeGraphViewModel2 = teacherKnowledgeGraphViewModel3;
        }
        teacherKnowledgeGraphViewModel2.m27385j(course, this).observe(this, new C7340c(new InterfaceC39210l() { // from class: com.chaoxing.fanya.aphone.ui.course.microCourse.v
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return TeacherKnowledgeGraphActivity.m27360v5(this.f23439a, (Result) obj);
            }
        }));
    }

    /* renamed from: C5 */
    public static final void m27330C5(TeacherKnowledgeGraphActivity teacherKnowledgeGraphActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        teacherKnowledgeGraphActivity.m27334H5();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: E5 */
    public static final void m27331E5(TeacherKnowledgeGraphActivity teacherKnowledgeGraphActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        teacherKnowledgeGraphActivity.m27337K5();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: P5 */
    public static final C35487h2 m27340P5(TeacherKnowledgeGraphActivity teacherKnowledgeGraphActivity, KnowledgeGraphNode knowledgeGraphNode) {
        TeacherKnowledgeGraphViewModel teacherKnowledgeGraphViewModel = null;
        if (knowledgeGraphNode.getNextId() > 0) {
            ImageView imageView = teacherKnowledgeGraphActivity.f23390e;
            if (imageView == null) {
                C35645f0.m144260S("mIvNext");
                imageView = null;
            }
            imageView.setVisibility(0);
        } else {
            ImageView imageView2 = teacherKnowledgeGraphActivity.f23390e;
            if (imageView2 == null) {
                C35645f0.m144260S("mIvNext");
                imageView2 = null;
            }
            imageView2.setVisibility(8);
        }
        if (knowledgeGraphNode.getPreId() > 0) {
            ImageView imageView3 = teacherKnowledgeGraphActivity.f23389d;
            if (imageView3 == null) {
                C35645f0.m144260S("mIvPrevious");
                imageView3 = null;
            }
            imageView3.setVisibility(0);
        } else {
            ImageView imageView4 = teacherKnowledgeGraphActivity.f23389d;
            if (imageView4 == null) {
                C35645f0.m144260S("mIvPrevious");
                imageView4 = null;
            }
            imageView4.setVisibility(8);
        }
        TeacherKnowledgeGraphViewModel teacherKnowledgeGraphViewModel2 = teacherKnowledgeGraphActivity.f23386a;
        if (teacherKnowledgeGraphViewModel2 == null) {
            C35645f0.m144260S("mViewModel");
        } else {
            teacherKnowledgeGraphViewModel = teacherKnowledgeGraphViewModel2;
        }
        teacherKnowledgeGraphViewModel.m27389o().setKnowledgeNode(knowledgeGraphNode);
        return C35487h2.f133515a;
    }

    /* renamed from: R5 */
    public static final C35487h2 m27341R5(TeacherKnowledgeGraphActivity teacherKnowledgeGraphActivity, String str) throws Resources.NotFoundException {
        teacherKnowledgeGraphActivity.m27332F5();
        return C35487h2.f133515a;
    }

    private final void initData() {
        m27358s5();
        m27365u5();
        m27354j5();
        m27355l5();
    }

    /* renamed from: n5 */
    public static final void m27356n5(TeacherKnowledgeGraphActivity teacherKnowledgeGraphActivity) {
        teacherKnowledgeGraphActivity.m27355l5();
    }

    /* renamed from: q5 */
    public static final C35487h2 m27357q5(TeacherKnowledgeGraphActivity teacherKnowledgeGraphActivity, C35109t c35109t) {
        if (c35109t.isSuccessful() && ((CourseBaseResponse) c35109t.m139286g()).isStatus() && ((CourseBaseResponse) c35109t.m139286g()).getData() != null) {
            CToolbar cToolbar = null;
            if (((CozeAuth) ((CourseBaseResponse) c35109t.m139286g()).getData()).isShowAiAssistant()) {
                CToolbar cToolbar2 = teacherKnowledgeGraphActivity.f23387b;
                if (cToolbar2 == null) {
                    C35645f0.m144260S("mToolBar");
                } else {
                    cToolbar = cToolbar2;
                }
                cToolbar.getRightAction().setVisibility(0);
            } else {
                CToolbar cToolbar3 = teacherKnowledgeGraphActivity.f23387b;
                if (cToolbar3 == null) {
                    C35645f0.m144260S("mToolBar");
                } else {
                    cToolbar = cToolbar3;
                }
                cToolbar.getRightAction().setVisibility(8);
            }
        }
        return C35487h2.f133515a;
    }

    /* renamed from: t5 */
    public static final void m27359t5(TeacherKnowledgeGraphActivity teacherKnowledgeGraphActivity) {
        teacherKnowledgeGraphActivity.m27358s5();
    }

    /* renamed from: x5 */
    public static final void m27362x5(TeacherKnowledgeGraphActivity teacherKnowledgeGraphActivity) {
        teacherKnowledgeGraphActivity.m27361w5();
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
        this.f23386a = (TeacherKnowledgeGraphViewModel) companion.getInstance(application).create(TeacherKnowledgeGraphViewModel.class);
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
            TeacherKnowledgeGraphViewModel teacherKnowledgeGraphViewModel = this.f23386a;
            if (teacherKnowledgeGraphViewModel == null) {
                C35645f0.m144260S("mViewModel");
                teacherKnowledgeGraphViewModel = null;
            }
            teacherKnowledgeGraphViewModel.m27390p(params);
        }
        initView();
        m27338L5();
        initData();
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
