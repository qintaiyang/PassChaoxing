package com.chaoxing.fanya.aphone.p212ui.course;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.viewpager.widget.ViewPager;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.aphone.C6929b;
import com.chaoxing.fanya.aphone.C6930c;
import com.chaoxing.fanya.aphone.C6932e;
import com.chaoxing.fanya.aphone.p212ui.chapter.CourseChapterFragment;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.Knowledge;
import com.chaoxing.lib_calculator.C7649b;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.course.bean.CoursePrepareDescription;
import com.chaoxing.mobile.course.persistence.C11601v;
import com.chaoxing.mobile.editor.EditorForHtmlFragment;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.fanya.ClassPPT;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
import com.chaoxing.mobile.fanya.p229ui.C13188j0;
import com.chaoxing.mobile.fanya.p229ui.ClassPPTActivity;
import com.chaoxing.mobile.fanya.p229ui.ClassPPTFragment;
import com.chaoxing.mobile.group.branch.GroupSelectorFragment;
import com.chaoxing.mobile.resource.C21097f;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.chaoxing.mobile.resource.p246ui.CreateCourseActivity;
import com.chaoxing.mobile.resource.p246ui.ResourceSelectorFragment;
import com.chaoxing.mobile.widget.ScrollableViewPager;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import de.C32518b;
import de.C32535s;
import f80.C32994e;
import ge.AbstractC33340c;
import h80.C33605b;
import i80.AbstractC33877a;
import i80.InterfaceC33879c;
import i80.InterfaceC33880d;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k80.C35286a;
import m30.InterfaceC37621c;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.badge.BadgeAnchor;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.badge.BadgePagerTitleView;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONObject;
import p006a5.C0096f;
import p1063wv.C41243d;
import p584ft.C33154n;
import p678j9.C35109t;
import p684jg.InterfaceC35144c;
import p746lm.InterfaceC37478d;
import p963tb.C40267b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CoursePreparationListActivity extends BaseActivity {

    /* renamed from: A */
    public static final int f22404A = 30601;

    /* renamed from: a */
    public CToolbar f22405a;

    /* renamed from: b */
    public TextView f22406b;

    /* renamed from: c */
    public ScrollableViewPager f22407c;

    /* renamed from: d */
    public MagicIndicator f22408d;

    /* renamed from: e */
    public RoundedImageView f22409e;

    /* renamed from: f */
    public TextView f22410f;

    /* renamed from: g */
    public TextView f22411g;

    /* renamed from: h */
    public ViewPagerAdapter f22412h;

    /* renamed from: j */
    public ClassPPTFragment f22414j;

    /* renamed from: k */
    public TeacherCourseDataFragment f22415k;

    /* renamed from: l */
    public CourseChapterFragment f22416l;

    /* renamed from: q */
    public CourseListAdapter f22421q;

    /* renamed from: r */
    public View f22422r;

    /* renamed from: s */
    public Course f22423s;

    /* renamed from: u */
    public Course f22425u;

    /* renamed from: i */
    public int f22413i = 0;

    /* renamed from: m */
    public List<Resource> f22417m = new ArrayList();

    /* renamed from: n */
    public List<ClassPPT> f22418n = new ArrayList();

    /* renamed from: o */
    public List<Knowledge> f22419o = new ArrayList();

    /* renamed from: p */
    public List<Course> f22420p = new ArrayList();

    /* renamed from: t */
    public int f22424t = 0;

    /* renamed from: v */
    public ViewPager.OnPageChangeListener f22426v = new C7082i();

    /* renamed from: w */
    public AbstractC33877a f22427w = new C7083j();

    /* renamed from: x */
    public CToolbar.InterfaceC8173c f22428x = new C7084k();

    /* renamed from: y */
    public View.OnClickListener f22429y = new ViewOnClickListenerC7085l();

    /* renamed from: z */
    public C21097f.g0 f22430z = new C7075b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CoursePreparationListActivity$a */
    public class C7074a extends AbstractC33340c<CourseBaseResponse> {
        public C7074a() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CourseBaseResponse) C41243d.m166798a().m107935r(responseBody.string(), CourseBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CoursePreparationListActivity$b */
    public class C7075b implements C21097f.g0 {
        public C7075b() {
        }

        @Override // com.chaoxing.mobile.resource.C21097f.g0
        /* renamed from: a */
        public void mo26204a(List<Resource> courseList) {
            CoursePreparationListActivity.this.f22420p.clear();
            Iterator<Resource> it = C21097f.m83252H().m83264C().iterator();
            while (it.hasNext()) {
                Object objM82675A = ResourceClassBridge.m82675A(it.next());
                if (objM82675A instanceof Course) {
                    CoursePreparationListActivity.this.f22420p.add((Course) objM82675A);
                }
            }
        }

        @Override // com.chaoxing.mobile.resource.C21097f.g0
        public void onStart() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CoursePreparationListActivity$c */
    public class ViewOnClickListenerC7076c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f22433a;

        public ViewOnClickListenerC7076c(final CustomerDialog val$dialog) {
            this.f22433a = val$dialog;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) throws NoSuchAlgorithmException {
            NBSActionInstrumentation.onClickEventEnter(v11);
            CoursePreparationListActivity.this.m26190G5();
            this.f22433a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CoursePreparationListActivity$d */
    public class ViewOnClickListenerC7077d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f22435a;

        public ViewOnClickListenerC7077d(final CustomerDialog val$dialog) {
            this.f22435a = val$dialog;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C6930c.m25609d();
            CoursePreparationListActivity.this.f22418n.clear();
            CoursePreparationListActivity.this.f22417m.clear();
            this.f22435a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CoursePreparationListActivity$e */
    public class C7078e implements InterfaceC37621c {
        public C7078e() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View itemView, int position) {
            ((CheckBox) itemView.findViewById(C8207R.id.cb_selector)).setChecked(!r1.isChecked());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CoursePreparationListActivity$f */
    public class C7079f implements C13188j0.a {
        public C7079f() {
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.C13188j0.a
        /* renamed from: a */
        public void mo26205a(Course course, ArrayList<Knowledge> chapterList) {
            CoursePreparationListActivity.this.f22425u = course;
            CoursePreparationListActivity.this.f22419o.clear();
            CoursePreparationListActivity.this.f22419o.addAll(chapterList);
            CoursePreparationListActivity.this.m26195L5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CoursePreparationListActivity$g */
    public class C7080g implements C6930c.a {
        public C7080g() {
        }

        @Override // com.chaoxing.fanya.aphone.C6930c.a
        /* renamed from: a */
        public void mo25616a(List<Resource> chooseList) {
            CoursePreparationListActivity.this.f22417m.clear();
            CoursePreparationListActivity.this.f22417m.addAll(chooseList);
            CoursePreparationListActivity.this.m26195L5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CoursePreparationListActivity$h */
    public class C7081h implements Observer<C35109t<DataModel<List<CoursePrepareDescription>>>> {
        public C7081h() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C35109t<DataModel<List<CoursePrepareDescription>>> apiResponse) {
            DataModel<List<CoursePrepareDescription>> dataModelM139286g;
            if (apiResponse == null || !apiResponse.isSuccessful() || apiResponse.m139286g() == null || (dataModelM139286g = apiResponse.m139286g()) == null || dataModelM139286g.getResult() != 1 || dataModelM139286g.getData() == null || dataModelM139286g.getData().isEmpty()) {
                return;
            }
            CoursePreparationListActivity.this.m26192I5(dataModelM139286g.getData().get(0));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CoursePreparationListActivity$i */
    public class C7082i implements ViewPager.OnPageChangeListener {
        public C7082i() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int position) throws Resources.NotFoundException {
            if (position == 0) {
                if (CoursePreparationListActivity.this.f22414j != null) {
                    CoursePreparationListActivity.this.f22414j.m48414Qa();
                }
            } else if (position == 1) {
                if (CoursePreparationListActivity.this.f22416l != null) {
                    CoursePreparationListActivity.this.f22416l.m25729D9();
                }
            } else if (position == 2 && CoursePreparationListActivity.this.f22415k != null) {
                CoursePreparationListActivity.this.f22415k.m27042l9();
            }
            CoursePreparationListActivity.this.f22413i = position;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int state) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CoursePreparationListActivity$j */
    public class C7083j extends AbstractC33877a {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.fanya.aphone.ui.course.CoursePreparationListActivity$j$a */
        public class a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ int f22443a;

            public a(final int val$index) {
                this.f22443a = val$index;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) throws Resources.NotFoundException {
                NBSActionInstrumentation.onClickEventEnter(v11);
                CoursePreparationListActivity.this.f22407c.setCurrentItem(this.f22443a);
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C7083j() {
        }

        @Override // i80.AbstractC33877a
        /* renamed from: a */
        public int mo21812a() {
            return CoursePreparationListActivity.this.f22407c.getAdapter().getCount();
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
            ColorTransitionPagerTitleView colorTransitionPagerTitleView = new ColorTransitionPagerTitleView(context);
            colorTransitionPagerTitleView.setText(CoursePreparationListActivity.this.f22407c.getAdapter().getPageTitle(index));
            colorTransitionPagerTitleView.setTextSize(14.0f);
            colorTransitionPagerTitleView.setNormalColor(Color.parseColor("#333333"));
            colorTransitionPagerTitleView.setSelectedColor(Color.parseColor("#0099ff"));
            colorTransitionPagerTitleView.setOnClickListener(new a(index));
            badgePagerTitleView.setInnerPagerTitleView(colorTransitionPagerTitleView);
            badgePagerTitleView.setXBadgeRule(new C35286a(BadgeAnchor.CONTENT_RIGHT, -C33605b.m135900a(context, -4.0d)));
            badgePagerTitleView.setYBadgeRule(new C35286a(BadgeAnchor.CONTENT_TOP, -20));
            badgePagerTitleView.setAutoCancelBadge(false);
            return badgePagerTitleView;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CoursePreparationListActivity$k */
    public class C7084k implements CToolbar.InterfaceC8173c {
        public C7084k() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar cToolbar, View view) {
            if (view == CoursePreparationListActivity.this.f22405a.getLeftAction()) {
                CoursePreparationListActivity.this.onBackPressed();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CoursePreparationListActivity$l */
    public class ViewOnClickListenerC7085l implements View.OnClickListener {
        public ViewOnClickListenerC7085l() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11.getId() == C8207R.id.btn_quote) {
                if (CoursePreparationListActivity.this.f22424t == 2) {
                    CoursePreparationListActivity.this.setResult(-1);
                    CoursePreparationListActivity.this.finish();
                } else if (CoursePreparationListActivity.this.f22424t == 0) {
                    CoursePreparationListActivity.this.m26193J5();
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CoursePreparationListActivity$m */
    public class C7086m implements Observer<C32518b<String>> {
        public C7086m() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> apiResponse) {
            if (apiResponse.m132375f()) {
                CoursePreparationListActivity.this.f22422r.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                try {
                    if (new JSONObject(apiResponse.f125855c).optInt("status", 0) == 1) {
                        C6518a.m23606k(CoursePreparationListActivity.this, "引用成功！\n可至引用课程的章节模块查看").m23623s();
                    } else {
                        C6518a.m23606k(CoursePreparationListActivity.this, "导入失败").m23623s();
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                CoursePreparationListActivity.this.f22422r.setVisibility(8);
                return;
            }
            if (apiResponse.m132373d()) {
                CoursePreparationListActivity.this.f22422r.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CoursePreparationListActivity$n */
    public class C7087n implements Observer<C32518b<CourseBaseResponse>> {
        public C7087n() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                CoursePreparationListActivity.this.f22422r.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                if (apiResponse.f125855c.isStatus()) {
                    CourseBaseResponse courseBaseResponse = apiResponse.f125855c;
                    if (courseBaseResponse != null) {
                        C6518a.m23606k(CoursePreparationListActivity.this, courseBaseResponse.getMsg()).m23623s();
                    }
                } else {
                    C6518a.m23606k(CoursePreparationListActivity.this, apiResponse.f125855c.getMsg()).m23623s();
                }
                CoursePreparationListActivity.this.f22422r.setVisibility(8);
                return;
            }
            if (apiResponse.m132373d()) {
                CoursePreparationListActivity.this.f22422r.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CoursePreparationListActivity$o */
    public class C7088o extends AbstractC33340c<CourseBaseResponse> {
        public C7088o() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CourseBaseResponse) C41243d.m166798a().m107935r(responseBody.string(), CourseBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CoursePreparationListActivity$p */
    public class C7089p implements Observer<C32518b<CourseBaseResponse>> {
        public C7089p() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                CoursePreparationListActivity.this.f22422r.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                if (apiResponse.f125855c.isStatus()) {
                    if (apiResponse.f125855c != null) {
                        C6518a.m23606k(CoursePreparationListActivity.this, "引用成功！\n可至引用课程的资料模块查看").m23623s();
                    }
                } else {
                    C6518a.m23606k(CoursePreparationListActivity.this, apiResponse.f125855c.getMsg()).m23623s();
                }
                CoursePreparationListActivity.this.f22422r.setVisibility(8);
                return;
            }
            if (apiResponse.m132373d()) {
                CoursePreparationListActivity.this.f22422r.setVisibility(8);
            }
        }
    }

    /* renamed from: A5 */
    private void m26169A5() throws Resources.NotFoundException {
        this.f22412h = new ViewPagerAdapter(getSupportFragmentManager());
        this.f22407c.setScrollable(false);
        this.f22407c.setAdapter(this.f22412h);
        this.f22407c.addOnPageChangeListener(this.f22426v);
        this.f22407c.setOffscreenPageLimit(3);
        Bundle bundle = new Bundle();
        C12265d.m47318b().m47322e("course", this.f22423s);
        bundle.putInt(ResourceSelectorFragment.f79081U, this.f22424t == 0 ? 30577 : 30578);
        bundle.putInt(GroupSelectorFragment.f47336P, 36864);
        bundle.putInt("showToolBar", 1);
        ClassPPTFragment classPPTFragmentM48389ra = ClassPPTFragment.m48389ra(bundle);
        this.f22414j = classPPTFragmentM48389ra;
        this.f22412h.m27158d(classPPTFragmentM48389ra, C0096f.f296f);
        CourseChapterFragment courseChapterFragmentM25710A9 = CourseChapterFragment.m25710A9(this.f22423s, 0, 1);
        this.f22416l = courseChapterFragmentM25710A9;
        this.f22412h.m27158d(courseChapterFragmentM25710A9, C6929b.f21820f);
        CourseArgs courseArgs = new CourseArgs();
        courseArgs.setTitle(null);
        courseArgs.setCourseId(this.f22423s.f23564id);
        courseArgs.setCourseName(this.f22423s.name);
        courseArgs.setRootId("");
        courseArgs.setSearchKey("");
        courseArgs.setmNextPage(1);
        courseArgs.setSearch(false);
        courseArgs.setShowToolBar(false);
        courseArgs.setShowSearchBar(false);
        courseArgs.setShowQuoteButton(this.f22424t == 0);
        courseArgs.setUnitId("");
        TeacherCourseDataFragment teacherCourseDataFragmentM26952La = TeacherCourseDataFragment.m26952La(courseArgs);
        this.f22415k = teacherCourseDataFragmentM26952La;
        teacherCourseDataFragmentM26952La.m27037gb(1);
        this.f22412h.m27158d(this.f22415k, "资料");
        this.f22412h.notifyDataSetChanged();
        m26194K5();
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.titleBar);
        this.f22405a = cToolbar;
        cToolbar.setOnActionClickListener(this.f22428x);
        this.f22405a.getTitleView().setText(this.f22423s.name);
        TextView textView = (TextView) findViewById(C8207R.id.btn_quote);
        this.f22406b = textView;
        textView.setOnClickListener(this.f22429y);
        int i11 = this.f22424t;
        if (i11 == 0 || i11 == 2) {
            this.f22406b.setVisibility(0);
        } else {
            this.f22406b.setVisibility(8);
        }
        this.f22407c = (ScrollableViewPager) findViewById(C8207R.id.vp_course);
        this.f22408d = (MagicIndicator) findViewById(C8207R.id.tabs);
        View viewFindViewById = findViewById(C8207R.id.loading_view);
        this.f22422r = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f22409e = (RoundedImageView) findViewById(C8207R.id.iv_logo);
        this.f22410f = (TextView) findViewById(C8207R.id.tv_title);
        this.f22411g = (TextView) findViewById(C8207R.id.tv_content);
    }

    /* renamed from: C5 */
    public final void m26187C5(Course course) {
        ((InterfaceC37478d) C32535s.m132431c(C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154134d(course.f23564id, m26198v5()).observe(this, new C7086m());
    }

    /* renamed from: E5 */
    public final void m26188E5(Course course) throws NoSuchAlgorithmException {
        ((InterfaceC37478d) C32535s.m132429a().m135176k(new C7074a()).m135168c(C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154178r1(course.f23564id, AccountManager.m97946E().m97969F().getPuid(), m26200x5(), C33154n.m134641f(course.f23564id + "&" + AccountManager.m97946E().m97969F().getPuid() + InterfaceC35144c.f132714f), "copyData").observe(this, new C7089p());
    }

    /* renamed from: G5 */
    public final void m26190G5() throws NoSuchAlgorithmException {
        Course courseM26108o = this.f22421q.m26108o();
        if (courseM26108o == null) {
            return;
        }
        int i11 = this.f22413i;
        if (i11 == 0) {
            m26189F5(courseM26108o);
        } else if (i11 == 1) {
            m26187C5(courseM26108o);
        } else {
            m26188E5(courseM26108o);
        }
    }

    /* renamed from: H5 */
    public void m26191H5(boolean enable) {
        if (enable) {
            this.f22406b.setTextColor(getResources().getColor(C8207R.color.white));
            this.f22406b.setBackgroundColor(getResources().getColor(C8207R.color.chaoxing_blue));
            this.f22406b.setOnClickListener(this.f22429y);
        } else {
            this.f22406b.setTextColor(getResources().getColor(C25727R.color.gray_b2b2b2));
            this.f22406b.setBackgroundColor(getResources().getColor(C25727R.color.bg_color_f5f6f8));
            this.f22406b.setOnClickListener(null);
        }
    }

    /* renamed from: J5 */
    public final void m26193J5() {
        int i11 = this.f22413i;
        if (i11 == 0) {
            Intent intent = new Intent(this, (Class<?>) ClassPPTActivity.class);
            C12265d.m47318b().m47322e("course", this.f22423s);
            intent.putExtra(ResourceSelectorFragment.f79081U, 30577);
            intent.putExtra(GroupSelectorFragment.f47336P, 36865);
            startActivityForResult(intent, f22404A);
            return;
        }
        if (i11 != 1) {
            Course course = this.f22423s;
            C6930c.m25607b(this, "0", course.f23564id, course.name, true, "资料", 1, 36865, false, 0, new C7080g());
            return;
        }
        Course courseM25626h = C6932e.m25626h(this.f22423s);
        Bundle bundle = new Bundle();
        bundle.putInt("editMode", 1);
        bundle.putParcelable("course", courseM25626h);
        bundle.putInt("showToolbar", 0);
        C8107h.m31046a(this, CourseChapterFragment.class, bundle);
        C13188j0.m50812b().m50816e(new C7079f());
    }

    /* renamed from: K5 */
    public final void m26194K5() {
        CommonNavigator commonNavigator = new CommonNavigator(this);
        commonNavigator.setAdapter(this.f22427w);
        commonNavigator.setAdjustMode(true);
        this.f22408d.setNavigator(commonNavigator);
        C32994e.m134097a(this.f22408d, this.f22407c);
    }

    /* renamed from: L5 */
    public final void m26195L5() {
        if (this.f22420p.isEmpty()) {
            CustomerDialog customerDialog = new CustomerDialog(this);
            customerDialog.m24879v("未检测到引用课程，请至首页课程模块新建课程");
            customerDialog.m24869N(C7649b.f24733I, null);
            customerDialog.show();
            return;
        }
        CustomerDialog customerDialog2 = new CustomerDialog(this);
        View viewInflate = LayoutInflater.from(this).inflate(C8207R.layout.dialog_select_course_content_view, (ViewGroup) null, false);
        m26202z5(viewInflate, customerDialog2);
        customerDialog2.setContentView(viewInflate);
        customerDialog2.show();
    }

    /* renamed from: u5 */
    public final void m26197u5() {
        Intent intent = new Intent(this, (Class<?>) CreateCourseActivity.class);
        intent.putExtra("folderId", "-1");
        intent.putExtra("mode", 30721);
        startActivity(intent);
    }

    /* renamed from: v5 */
    public final String m26198v5() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ztid", this.f22425u.f23564id);
            JSONArray jSONArray = new JSONArray();
            Iterator<Knowledge> it = this.f22419o.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().f23564id);
            }
            jSONObject.put("knowledgeids", jSONArray);
            return jSONObject.toString();
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: w5 */
    public final String m26199w5() {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i11 = 0; i11 < this.f22418n.size(); i11++) {
            if (i11 == this.f22418n.size() - 1) {
                stringBuffer.append(this.f22418n.get(i11).getAid() + "");
            } else {
                stringBuffer.append(this.f22418n.get(i11).getAid() + ",");
            }
        }
        return stringBuffer.toString();
    }

    /* renamed from: x5 */
    public final String m26200x5() {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i11 = 0; i11 < this.f22417m.size(); i11++) {
            if (i11 == this.f22417m.size() - 1) {
                stringBuffer.append(this.f22417m.get(i11).getDataId() + "");
            } else {
                stringBuffer.append(this.f22417m.get(i11).getDataId() + ",");
            }
        }
        return stringBuffer.toString();
    }

    /* renamed from: z5 */
    public final void m26202z5(View view, CustomerDialog dialog) {
        ((TextView) view.findViewById(C8207R.id.tvTitle)).setText("选择课程");
        Button button = (Button) view.findViewById(C8207R.id.btnOk);
        button.setText(C7649b.f24733I);
        button.setOnClickListener(new ViewOnClickListenerC7076c(dialog));
        Button button2 = (Button) view.findViewById(C8207R.id.btnCancel);
        button2.setText(EditorForHtmlFragment.f41743O1);
        button2.setOnClickListener(new ViewOnClickListenerC7077d(dialog));
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) view.findViewById(C8207R.id.rv_course);
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.f22421q = new CourseListAdapter(this, this.f22420p);
        swipeRecyclerView.setOnItemClickListener(new C7078e());
        swipeRecyclerView.setAdapter(this.f22421q);
        this.f22421q.notifyDataSetChanged();
    }

    /* renamed from: F5 */
    public final void m26189F5(Course course) {
        ((InterfaceC37478d) C32535s.m132429a().m135176k(new C7088o()).m135168c("https://mobilelearn.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154078H1(course.f23564id, m26199w5()).observe(this, new C7087n());
    }

    /* renamed from: I5 */
    public final void m26192I5(CoursePrepareDescription description) {
        C26119y.m106942q(this, description.getImageUrl(), this.f22409e, C8207R.drawable.ic_default_image_bg);
        this.f22410f.setText(description.getCourseName());
        this.f22411g.setText(description.getTeacherFactor() + " " + description.getUseTimes() + "人引用");
    }

    /* renamed from: T4 */
    public final void m26196T4() {
        C21097f.m83252H().m83269I(this);
        C21097f.m83252H().m83283W(this.f22430z);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 30601 && resultCode == -1 && data != null) {
            this.f22418n.clear();
            this.f22418n.addAll(data.getParcelableArrayListExtra("selectList"));
            m26195L5();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) throws Resources.NotFoundException {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_course_preparation);
        this.f22423s = (Course) getIntent().getParcelableExtra("course");
        this.f22424t = getIntent().getIntExtra(ResourceSelectorFragment.f79081U, 0);
        initView();
        m26201y5();
        m26196T4();
        m26169A5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C21097f.m83252H().m83276P(this.f22430z);
        C13188j0.m50812b().m50813a();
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

    /* renamed from: y5 */
    public final void m26201y5() {
        C11601v.m44676b().m44677a(this.f22423s.f23564id).observe(this, new C7081h());
    }
}
