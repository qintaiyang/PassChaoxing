package com.chaoxing.mobile.course.p225ui;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import ax.C2815a;
import be.C2947a;
import com.android.common.utils.CommonUtils;
import com.android.common.utils.StringUtils;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.app.HubFragment;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.aphone.C6934g;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.course.C11516a;
import com.chaoxing.mobile.course.p225ui.MyCourseFragment.RunnableC11723c0;
import com.chaoxing.mobile.course.p225ui.adapter.RvResCourseAdapterNew;
import com.chaoxing.mobile.course.p225ui.view.CourseListItemDecoration;
import com.chaoxing.mobile.course.p225ui.view.CourseTipsFooter;
import com.chaoxing.mobile.course.viewmodel.CourseListViewModel;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
import com.chaoxing.mobile.fanya.p229ui.ClassTaskActivity;
import com.chaoxing.mobile.resource.C21081a0;
import com.chaoxing.mobile.resource.C21093d;
import com.chaoxing.mobile.resource.C21097f;
import com.chaoxing.mobile.resource.C21234p;
import com.chaoxing.mobile.resource.CourseFolderCreatorActivity;
import com.chaoxing.mobile.resource.CourseListEditorActivity;
import com.chaoxing.mobile.resource.DropCourseListFooter;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.mobile.resource.NewEndCourseListFooter;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.chaoxing.mobile.resource.StudentNumberVerify;
import com.chaoxing.mobile.resource.p246ui.AlreadyDropClassActivity;
import com.chaoxing.mobile.resource.p246ui.AlreadyEndClassActivity;
import com.chaoxing.mobile.resource.p246ui.CourseIntegrityTipsActivity;
import com.chaoxing.mobile.resource.p246ui.CreateCourseActivity;
import com.chaoxing.mobile.resource.p246ui.ResCourseActivity;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.mobile.webapp.p260ui.WebViewerUtil;
import com.chaoxing.mobile.widget.StiffSearchBar;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.UnitConfigInfo;
import com.chaoxing.webkit.WebLink;
import com.fanzhou.C25727R;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26104j;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.ListFooter;
import com.fanzhou.widget.SwipeBackLayout;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.analytics.MobclickAgent;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import cu.C32300a;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import ie.C33960f;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import jm.C35163c;
import l30.C37317b;
import m30.C37624f;
import m30.C37625g;
import m30.C37627i;
import m30.InterfaceC37621c;
import m30.InterfaceC37623e;
import m30.InterfaceC37626h;
import ml.C37768e;
import okhttp3.ResponseBody;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p065ce.C3185a;
import p1063wv.C41243d;
import p514df.C32562m;
import p684jg.C35143b;
import p746lm.C37477c;
import p746lm.InterfaceC37478d;
import p963tb.C40267b;
import p983ub.C40492a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MyCourseFragment extends BaseFragment {

    /* renamed from: o1 */
    public static final int f40223o1 = 1;

    /* renamed from: p1 */
    public static final int f40224p1 = 2;

    /* renamed from: q1 */
    public static final int f40225q1 = 1;

    /* renamed from: r1 */
    public static final int f40226r1 = 2;

    /* renamed from: s1 */
    public static final String f40227s1 = "CREATE_COURSE";

    /* renamed from: t1 */
    public static final int f40228t1 = 36968;

    /* renamed from: u1 */
    public static final int f40229u1 = 36969;

    /* renamed from: v1 */
    public static final int f40230v1 = 36976;

    /* renamed from: w1 */
    public static final int f40231w1 = 36977;

    /* renamed from: x1 */
    public static final int f40232x1 = 36978;

    /* renamed from: y1 */
    public static final String f40233y1 = "sp_create_course";

    /* renamed from: z1 */
    public static final String f40234z1 = "sp_show_self_select";

    /* renamed from: A */
    public C37768e f40235A;

    /* renamed from: B */
    public StiffSearchBar f40236B;

    /* renamed from: C */
    public Resource f40237C;

    /* renamed from: D */
    public TextView f40239D;

    /* renamed from: F */
    public int f40241F;

    /* renamed from: G */
    public int f40242G;

    /* renamed from: H */
    public int f40243H;

    /* renamed from: I */
    public NewEndCourseListFooter f40244I;

    /* renamed from: J */
    public DropCourseListFooter f40245J;

    /* renamed from: O */
    public ListFooter f40250O;

    /* renamed from: P */
    public CourseTipsFooter f40251P;

    /* renamed from: Q */
    public int f40253Q;

    /* renamed from: S */
    public StudentNumberVerify f40255S;

    /* renamed from: T */
    public View f40256T;

    /* renamed from: U */
    public RadioGroup f40257U;

    /* renamed from: V */
    public RadioButton f40258V;

    /* renamed from: W */
    public RadioButton f40260W;

    /* renamed from: X */
    public CourseListViewModel f40262X;

    /* renamed from: Y */
    public Resource f40264Y;

    /* renamed from: Z */
    public ChatCourseInfo f40266Z;

    /* renamed from: a0 */
    public int f40268a0;

    /* renamed from: e */
    public CToolbar f40275e;

    /* renamed from: f */
    public SwipeRecyclerView f40277f;

    /* renamed from: f1 */
    public boolean f40278f1;

    /* renamed from: g */
    public View f40279g;

    /* renamed from: h */
    public View f40281h;

    /* renamed from: h1 */
    public Resource f40282h1;

    /* renamed from: i */
    public View f40283i;

    /* renamed from: j */
    public TextView f40285j;

    /* renamed from: k */
    public ImageView f40287k;

    /* renamed from: l */
    public View f40289l;

    /* renamed from: m */
    public View f40291m;

    /* renamed from: m1 */
    public String f40292m1;

    /* renamed from: n */
    public TextView f40293n;

    /* renamed from: o */
    public TextView f40295o;

    /* renamed from: p */
    public TextView f40296p;

    /* renamed from: q */
    public View f40297q;

    /* renamed from: r */
    public TextView f40298r;

    /* renamed from: s */
    public TextView f40299s;

    /* renamed from: t */
    public TextView f40300t;

    /* renamed from: u */
    public TextView f40301u;

    /* renamed from: v */
    public TextView f40302v;

    /* renamed from: w */
    public SwipeBackLayout f40303w;

    /* renamed from: z */
    public RvResCourseAdapterNew f40306z;

    /* renamed from: x */
    public C21234p f40304x = new C21234p();

    /* renamed from: y */
    public List<Resource> f40305y = new ArrayList();

    /* renamed from: E */
    public boolean f40240E = false;

    /* renamed from: K */
    public boolean f40246K = false;

    /* renamed from: L */
    public boolean f40247L = false;

    /* renamed from: M */
    public boolean f40248M = false;

    /* renamed from: N */
    public int f40249N = -1;

    /* renamed from: R */
    public String f40254R = "show_course_tips";

    /* renamed from: b0 */
    public int f40270b0 = -1;

    /* renamed from: c0 */
    public int f40272c0 = -1;

    /* renamed from: C0 */
    public boolean f40238C0 = false;

    /* renamed from: P0 */
    public RvResCourseAdapterNew.InterfaceC11893e f40252P0 = new C11720b();

    /* renamed from: V0 */
    public RadioGroup.OnCheckedChangeListener f40259V0 = new C11722c();

    /* renamed from: W0 */
    public View.OnClickListener f40261W0 = new ViewOnClickListenerC11724d();

    /* renamed from: X0 */
    public CToolbar.InterfaceC8173c f40263X0 = new C11726e();

    /* renamed from: Y0 */
    public List<String> f40265Y0 = new ArrayList();

    /* renamed from: Z0 */
    public C3185a.c f40267Z0 = new C11728f();

    /* renamed from: a1 */
    public InterfaceC37626h f40269a1 = new C11730g();

    /* renamed from: b1 */
    public InterfaceC37623e f40271b1 = new C11732h();

    /* renamed from: c1 */
    public InterfaceC37621c f40273c1 = new C11740l();

    /* renamed from: d1 */
    public C21097f.h0 f40274d1 = new C11743o();

    /* renamed from: e1 */
    public C21097f.g0 f40276e1 = new C11744p();

    /* renamed from: g1 */
    public C21097f.i0 f40280g1 = new C11745q();

    /* renamed from: i1 */
    public C21097f.c0 f40284i1 = new C11751w();

    /* renamed from: j1 */
    public C21097f.d0 f40286j1 = new C11752x();

    /* renamed from: k1 */
    public C21093d.f f40288k1 = new C11754z();

    /* renamed from: l1 */
    public boolean f40290l1 = true;

    /* renamed from: n1 */
    public Handler f40294n1 = new Handler();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.MyCourseFragment$a */
    public class C11718a extends ClickableSpan {
        public C11718a() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            MyCourseFragment.this.m45371ya();
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.MyCourseFragment$a0 */
    public class C11719a0 extends C2815a<ArrayList<Resource>> {
        public C11719a0() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.MyCourseFragment$b */
    public class C11720b implements RvResCourseAdapterNew.InterfaceC11893e {
        public C11720b() {
        }

        @Override // com.chaoxing.mobile.course.p225ui.adapter.RvResCourseAdapterNew.InterfaceC11893e
        /* renamed from: d0 */
        public void mo45375d0(int position) {
            MyCourseFragment.this.m45354eb(position);
        }

        @Override // com.chaoxing.mobile.course.p225ui.adapter.RvResCourseAdapterNew.InterfaceC11893e
        /* renamed from: e0 */
        public void mo45376e0(Resource item, Course course, Clazz clazz) {
            MyCourseFragment.this.m45358ib(item, course, clazz);
        }

        @Override // com.chaoxing.mobile.course.p225ui.adapter.RvResCourseAdapterNew.InterfaceC11893e
        /* renamed from: c0 */
        public int mo45374c0(Resource item) {
            return C21093d.m83207h().m83212i(item);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.MyCourseFragment$b0 */
    public class RunnableC11721b0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ List val$allSearchList;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.course.ui.MyCourseFragment$b0$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ List val$resultList;

            public a(final List val$resultList) {
                this.val$resultList = val$resultList;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ArrayList arrayList = new ArrayList();
                Iterator it = this.val$resultList.iterator();
                while (it.hasNext()) {
                    Resource resource = (Resource) it.next();
                    if (C26117w.m106852d(resource.getCataid(), "100000017")) {
                        arrayList.add(resource);
                        it.remove();
                    }
                }
                this.val$resultList.addAll(arrayList);
                MyCourseFragment.this.f40305y.clear();
                MyCourseFragment.this.f40305y.addAll(this.val$resultList);
                MyCourseFragment.this.f40306z.notifyDataSetChanged();
                MyCourseFragment.this.f40306z.m45800C(MyCourseFragment.this.f40292m1);
                MyCourseFragment.this.m45327Eb();
                MyCourseFragment.this.f40291m.setVisibility(8);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public RunnableC11721b0(final List val$allSearchList) {
            this.val$allSearchList = val$allSearchList;
        }

        /* JADX WARN: Removed duplicated region for block: B:25:0x0077  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0083  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x008c  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x00bb A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:47:0x00ab A[SYNTHETIC] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            String folderName;
            String str;
            String string;
            NBSRunnableInstrumentation.preRunMethod(this);
            String str2 = MyCourseFragment.this.f40292m1;
            ArrayList arrayList = new ArrayList();
            for (Resource resource : this.val$allSearchList) {
                if (!C26117w.m106852d(str2, MyCourseFragment.this.f40292m1)) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                Object objM82675A = ResourceClassBridge.m82675A(resource);
                boolean z11 = objM82675A instanceof Course;
                if (z11) {
                    folderName = ((Course) objM82675A).name;
                } else if (objM82675A instanceof Clazz) {
                    folderName = ((Clazz) objM82675A).course.name;
                } else if (objM82675A instanceof FolderInfo) {
                    folderName = ((FolderInfo) objM82675A).getFolderName();
                } else {
                    continue;
                }
                if (!resource.getCataid().equals("100000002")) {
                    str = "";
                    StringBuilder sb2 = new StringBuilder("");
                    if (!C26117w.m106865q(folderName)) {
                        sb2.append(folderName);
                    }
                    if (!C26117w.m106865q(str)) {
                        sb2.append(" " + str);
                    }
                    string = sb2.toString();
                    if (!C26117w.m106865q(string)) {
                        if (!C26117w.m106852d(str2, MyCourseFragment.this.f40292m1)) {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                    } else if (string.toUpperCase().contains(str2.toUpperCase())) {
                        arrayList.add(resource);
                    }
                } else {
                    if (z11) {
                        str = ((Course) objM82675A).teacherfactor;
                    } else if (objM82675A instanceof Clazz) {
                        str = ((Clazz) objM82675A).course.teacherfactor;
                    }
                    StringBuilder sb22 = new StringBuilder("");
                    if (!C26117w.m106865q(folderName)) {
                    }
                    if (!C26117w.m106865q(str)) {
                    }
                    string = sb22.toString();
                    if (!C26117w.m106865q(string)) {
                    }
                }
            }
            MyCourseFragment.this.f40294n1.post(new a(arrayList));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.MyCourseFragment$c */
    public class C11722c implements RadioGroup.OnCheckedChangeListener {
        public C11722c() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup group, int checkedId) {
            if (checkedId == C8207R.id.rb_01) {
                C35163c.m139576D0();
                MyCourseFragment.this.f40258V.setTextColor(ContextCompat.getColor(MyCourseFragment.this.getContext(), C8207R.color.white));
                MyCourseFragment.this.f40260W.setTextColor(ContextCompat.getColor(MyCourseFragment.this.getContext(), C8207R.color.chaoxing_blue));
                MyCourseFragment.this.f40262X.m45974l(1);
                MyCourseFragment.this.f40244I.setLabel(MyCourseFragment.this.getString(C8207R.string.course_tea_end_footer));
                MyCourseFragment.this.f40245J.m82273a();
            } else if (checkedId == C8207R.id.rb_02) {
                C35163c.m139644w0();
                MyCourseFragment.this.f40260W.setTextColor(ContextCompat.getColor(MyCourseFragment.this.getContext(), C8207R.color.white));
                MyCourseFragment.this.f40258V.setTextColor(ContextCompat.getColor(MyCourseFragment.this.getContext(), C8207R.color.chaoxing_blue));
                MyCourseFragment.this.f40262X.m45974l(2);
                MyCourseFragment.this.f40244I.setLabel(MyCourseFragment.this.getString(C8207R.string.course_stu_end_footer));
                MyCourseFragment.this.f40245J.m82275c();
            }
            MyCourseFragment.this.m45328Fa();
            MyCourseFragment.this.m45332Ia();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.MyCourseFragment$c0 */
    public class RunnableC11723c0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC11723c0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            MyCourseFragment.this.m45343Ra();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.MyCourseFragment$d */
    public class ViewOnClickListenerC11724d implements View.OnClickListener {
        public ViewOnClickListenerC11724d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (v11 == MyCourseFragment.this.f40236B) {
                MyCourseFragment.this.m45239Aa();
            } else if (id2 == C8207R.id.toolbar) {
                MyCourseFragment.this.m45255Lb();
            } else if (id2 == C8207R.id.tv_course_tips) {
                MyCourseFragment.this.m45359jb();
            } else if (id2 == C8207R.id.iv_close) {
                C22775j0.m91370i(MyCourseFragment.this.getContext(), AccountManager.m97946E().m97969F().getPuid() + MyCourseFragment.this.f40254R, Boolean.FALSE);
                MyCourseFragment.this.f40283i.setVisibility(8);
            } else if (v11 == MyCourseFragment.this.f40256T) {
                MyCourseFragment.this.m45319zb(true);
                MyCourseFragment.this.m45248Gb();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.MyCourseFragment$d0 */
    public class C11725d0 extends AbstractC33340c<Result> {
        public C11725d0() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return MyCourseFragment.this.m45363ob(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.MyCourseFragment$e */
    public class C11726e implements CToolbar.InterfaceC8173c {
        public C11726e() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == MyCourseFragment.this.f40275e.getLeftAction()) {
                MyCourseFragment.this.getActivity().onBackPressed();
            } else if (view == MyCourseFragment.this.f40275e.getRightAction()) {
                MyCourseFragment.this.m45367ub();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.MyCourseFragment$e0 */
    public class ViewOnClickListenerC11727e0 implements View.OnClickListener {
        public ViewOnClickListenerC11727e0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            MyCourseFragment.this.m45360lb();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.MyCourseFragment$f */
    public class C11728f implements C3185a.c {
        public C11728f() {
        }

        @Override // p065ce.C3185a.c
        /* renamed from: a */
        public void mo5480a(String item) {
            if (C26117w.m106852d(item, MyCourseFragment.this.getString(C8207R.string.create_folder))) {
                MyCourseFragment.this.m45345Va();
                return;
            }
            if (C26117w.m106852d(item, MyCourseFragment.this.getString(C8207R.string.create_course))) {
                MyCourseFragment.this.m45344Ua();
                C35163c.m139588P();
            } else {
                if (C26117w.m106852d(item, MyCourseFragment.this.getString(C8207R.string.common_batch_edit))) {
                    MyCourseFragment.this.m45321Ba(null);
                    return;
                }
                if (C26117w.m106852d(item, MyCourseFragment.this.getString(C8207R.string.optional_course))) {
                    MyCourseFragment.this.m45361mb();
                } else if (C26117w.m106852d(item, MyCourseFragment.this.getString(C8207R.string.import_course))) {
                    MyCourseFragment.this.m45337La();
                    C35163c.m139587O();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.MyCourseFragment$f0 */
    public class ViewOnClickListenerC11729f0 implements View.OnClickListener {
        public ViewOnClickListenerC11729f0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            MyCourseFragment.this.m45355fb();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.MyCourseFragment$g */
    public class C11730g implements InterfaceC37626h {
        public C11730g() {
        }

        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public void mo23860a(C37624f leftMenu, C37624f rightMenu, int position) {
            Resource resourceM45801r = MyCourseFragment.this.f40306z.m45801r(position);
            if (Objects.equals(resourceM45801r.getCataid(), "100000027")) {
                MyCourseFragment myCourseFragment = MyCourseFragment.this;
                rightMenu.m154641a(myCourseFragment.m45247Ga(myCourseFragment.getResources().getString(C25727R.string.common_delete), C8207R.drawable.ic_course_list_delete));
                return;
            }
            if (Objects.equals(resourceM45801r.getCataid(), "100000017")) {
                MyCourseFragment myCourseFragment2 = MyCourseFragment.this;
                rightMenu.m154641a(myCourseFragment2.m45247Ga(myCourseFragment2.getResources().getString(C8207R.string.common_Edit), C8207R.drawable.ic_course_list_rename));
                MyCourseFragment myCourseFragment3 = MyCourseFragment.this;
                rightMenu.m154641a(myCourseFragment3.m45247Ga(myCourseFragment3.getResources().getString(C25727R.string.common_delete), C8207R.drawable.ic_course_list_delete));
                return;
            }
            if (!(resourceM45801r.getContents() instanceof Course)) {
                if (resourceM45801r.getContents() instanceof Clazz) {
                    Clazz clazz = (Clazz) resourceM45801r.getContents();
                    if (clazz.state != 1 && clazz.course.coursestate != 1) {
                        if (resourceM45801r.getTopsign() == 0) {
                            MyCourseFragment myCourseFragment4 = MyCourseFragment.this;
                            rightMenu.m154641a(myCourseFragment4.m45247Ga(myCourseFragment4.getResources().getString(C8207R.string.common_stick), C8207R.drawable.ic_course_list_stick));
                        } else {
                            MyCourseFragment myCourseFragment5 = MyCourseFragment.this;
                            rightMenu.m154641a(myCourseFragment5.m45247Ga(myCourseFragment5.getResources().getString(C8207R.string.common_cancel_stick), C8207R.drawable.ic_course_list_un_stick));
                        }
                    }
                    MyCourseFragment myCourseFragment6 = MyCourseFragment.this;
                    rightMenu.m154641a(myCourseFragment6.m45247Ga(myCourseFragment6.getResources().getString(C8207R.string.common_move), C8207R.drawable.ic_course_list_move));
                    MyCourseFragment myCourseFragment7 = MyCourseFragment.this;
                    rightMenu.m154641a(myCourseFragment7.m45247Ga(myCourseFragment7.getResources().getString(C8207R.string.course_portal), C8207R.drawable.ic_course_list_portal));
                    MyCourseFragment myCourseFragment8 = MyCourseFragment.this;
                    rightMenu.m154641a(myCourseFragment8.m45247Ga(myCourseFragment8.getResources().getString(C25727R.string.common_delete), C8207R.drawable.ic_course_list_quit));
                    return;
                }
                return;
            }
            Course course = (Course) resourceM45801r.getContents();
            if (course.coursestate != 1) {
                if (resourceM45801r.getTopsign() == 0) {
                    MyCourseFragment myCourseFragment9 = MyCourseFragment.this;
                    rightMenu.m154641a(myCourseFragment9.m45247Ga(myCourseFragment9.getResources().getString(C8207R.string.common_stick), C8207R.drawable.ic_course_list_stick));
                } else {
                    MyCourseFragment myCourseFragment10 = MyCourseFragment.this;
                    rightMenu.m154641a(myCourseFragment10.m45247Ga(myCourseFragment10.getResources().getString(C8207R.string.common_cancel_stick), C8207R.drawable.ic_course_list_un_stick));
                }
            }
            MyCourseFragment myCourseFragment11 = MyCourseFragment.this;
            rightMenu.m154641a(myCourseFragment11.m45247Ga(myCourseFragment11.getResources().getString(C8207R.string.common_move), C8207R.drawable.ic_course_list_move));
            if (course.roletype == 1) {
                int i11 = course.coursestate;
                if (i11 == 0) {
                    MyCourseFragment myCourseFragment12 = MyCourseFragment.this;
                    rightMenu.m154641a(myCourseFragment12.m45247Ga(myCourseFragment12.getResources().getString(C8207R.string.end_of_course), C8207R.drawable.ic_end_of_course));
                } else if (i11 == 1) {
                    MyCourseFragment myCourseFragment13 = MyCourseFragment.this;
                    rightMenu.m154641a(myCourseFragment13.m45247Ga(myCourseFragment13.getResources().getString(C8207R.string.cancel_end_of_course), C8207R.drawable.ic_cancel_end_of_course));
                }
            }
            MyCourseFragment myCourseFragment14 = MyCourseFragment.this;
            rightMenu.m154641a(myCourseFragment14.m45247Ga(myCourseFragment14.getResources().getString(C25727R.string.common_delete), C8207R.drawable.ic_course_list_delete));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.MyCourseFragment$g0 */
    public class ViewOnClickListenerC11731g0 implements View.OnClickListener {
        public ViewOnClickListenerC11731g0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            MyCourseFragment.this.m45356gb();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.MyCourseFragment$h */
    public class C11732h implements InterfaceC37623e {
        public C11732h() {
        }

        @Override // m30.InterfaceC37623e
        /* renamed from: a7 */
        public void mo23861a7(C37625g menuBridge, int position) throws Resources.NotFoundException {
            Resource resourceM45801r = MyCourseFragment.this.f40306z.m45801r(position);
            int iM154651c = menuBridge.m154651c();
            if (Objects.equals(resourceM45801r.getCataid(), "100000017")) {
                if (iM154651c == 0) {
                    MyCourseFragment.this.m45350ab(resourceM45801r);
                } else if (iM154651c == 1) {
                    MyCourseFragment.this.m45349Za(resourceM45801r);
                }
            } else if (Objects.equals(resourceM45801r.getCataid(), "100000027")) {
                MyCourseFragment.this.m45349Za(resourceM45801r);
            } else {
                if (resourceM45801r.getContents() instanceof Course) {
                    Course course = (Course) resourceM45801r.getContents();
                    if (course.coursestate == 1) {
                        if (iM154651c == 0) {
                            MyCourseFragment.this.m45351bb(resourceM45801r);
                        } else if (iM154651c == 1) {
                            MyCourseFragment.this.m45348Ya(resourceM45801r);
                        } else if (iM154651c == 2) {
                            MyCourseFragment.this.m45349Za(resourceM45801r);
                        }
                    } else if (course.roletype == 1) {
                        if (iM154651c == 0) {
                            MyCourseFragment.this.m45352cb(resourceM45801r);
                        } else if (iM154651c == 1) {
                            MyCourseFragment.this.m45351bb(resourceM45801r);
                        } else if (iM154651c == 2) {
                            MyCourseFragment.this.m45348Ya(resourceM45801r);
                        } else if (iM154651c == 3) {
                            MyCourseFragment.this.m45349Za(resourceM45801r);
                        }
                    } else if (iM154651c == 0) {
                        MyCourseFragment.this.m45352cb(resourceM45801r);
                    } else if (iM154651c == 1) {
                        MyCourseFragment.this.m45351bb(resourceM45801r);
                    } else if (iM154651c == 2) {
                        MyCourseFragment.this.m45349Za(resourceM45801r);
                    }
                }
                if (resourceM45801r.getContents() instanceof Clazz) {
                    Clazz clazz = (Clazz) resourceM45801r.getContents();
                    if (clazz.state == 1 || clazz.course.coursestate == 1) {
                        if (iM154651c == 0) {
                            MyCourseFragment.this.m45351bb(resourceM45801r);
                        } else if (iM154651c == 1) {
                            MyCourseFragment.this.m45357hb(resourceM45801r, clazz);
                        } else if (iM154651c == 2) {
                            MyCourseFragment.this.m45349Za(resourceM45801r);
                        }
                    } else if (iM154651c == 0) {
                        MyCourseFragment.this.m45352cb(resourceM45801r);
                    } else if (iM154651c == 1) {
                        MyCourseFragment.this.m45351bb(resourceM45801r);
                    } else if (iM154651c == 2) {
                        MyCourseFragment.this.m45357hb(resourceM45801r, clazz);
                    } else if (iM154651c == 3) {
                        MyCourseFragment.this.m45349Za(resourceM45801r);
                    }
                }
            }
            MyCourseFragment.this.f40277f.m131421s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.MyCourseFragment$h0 */
    public class C11733h0 extends RecyclerView.OnScrollListener {
        public C11733h0() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            super.onScrollStateChanged(recyclerView, newState);
            if (newState == 0) {
                int iFindFirstVisibleItemPosition = ((LinearLayoutManager) recyclerView.getLayoutManager()).findFirstVisibleItemPosition();
                if (MyCourseFragment.this.f40262X.m45968f() == 2) {
                    MyCourseFragment.this.f40270b0 = iFindFirstVisibleItemPosition;
                } else {
                    MyCourseFragment.this.f40272c0 = iFindFirstVisibleItemPosition;
                }
            }
            MyCourseFragment.this.m45268Ta();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.MyCourseFragment$i */
    public class DialogInterfaceOnClickListenerC11734i implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC11734i() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.MyCourseFragment$i0 */
    public class ViewOnClickListenerC11735i0 implements View.OnClickListener {
        public ViewOnClickListenerC11735i0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            MyCourseFragment.this.m45360lb();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.MyCourseFragment$j */
    public class DialogInterfaceOnClickListenerC11736j implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Course f40323a;

        public DialogInterfaceOnClickListenerC11736j(final Course val$course) {
            this.f40323a = val$course;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            MyCourseFragment myCourseFragment = MyCourseFragment.this;
            myCourseFragment.m45324Da(myCourseFragment, this.f40323a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.MyCourseFragment$j0 */
    public class C11737j0 extends ClickableSpan {
        public C11737j0() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            MyCourseFragment.this.m45344Ua();
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            ds2.setColor(-16737793);
            ds2.setUnderlineText(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.MyCourseFragment$k */
    public class C11738k implements SwipeBackLayout.InterfaceC26159c {
        public C11738k() {
        }

        @Override // com.fanzhou.widget.SwipeBackLayout.InterfaceC26159c
        /* renamed from: a */
        public void mo31730a() {
            MyCourseFragment.this.getActivity().onBackPressed();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.MyCourseFragment$k0 */
    public class C11739k0 extends ClickableSpan {
        public C11739k0() {
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            ds2.setColor(Color.parseColor("#FF0099ff"));
            ds2.setUnderlineText(false);
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            C6934g.m25647g().m25674q(MyCourseFragment.this.getActivity(), "", 2, C40492a.m164673J1());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.MyCourseFragment$l */
    public class C11740l implements InterfaceC37621c {
        public C11740l() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View view, int position) {
            Resource resource;
            if (CommonUtils.isFastClick() || (resource = (Resource) MyCourseFragment.this.f40305y.get(position)) == null) {
                return;
            }
            if (C26117w.m106852d(resource.getCataid(), "100000017")) {
                MyCourseFragment.this.m45288kb(resource);
                MobclickAgent.onEvent(MyCourseFragment.this.getContext(), "openFolder");
                return;
            }
            if (resource.getContents() instanceof Course) {
                C35163c.m139607e();
            } else {
                resource.getContents();
            }
            C21234p c21234p = MyCourseFragment.this.f40304x;
            Context context = MyCourseFragment.this.getContext();
            MyCourseFragment myCourseFragment = MyCourseFragment.this;
            c21234p.m83863q(context, myCourseFragment, resource, myCourseFragment.f40266Z);
            MyCourseFragment.this.f40304x.m83853d(MyCourseFragment.this.getContext(), resource);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.MyCourseFragment$m */
    public class ViewOnClickListenerC11741m implements View.OnClickListener {
        public ViewOnClickListenerC11741m() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            MyCourseFragment.this.m45322Ca();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.MyCourseFragment$n */
    public class C11742n extends ClickableSpan {
        public C11742n() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            MyCourseFragment.this.m45344Ua();
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.MyCourseFragment$o */
    public class C11743o implements C21097f.h0 {
        public C11743o() {
        }

        @Override // com.chaoxing.mobile.resource.C21097f.h0
        /* renamed from: a */
        public void mo45378a(boolean isOpen) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            if (MyCourseFragment.this.isAdded()) {
                MyCourseFragment.this.f40240E = isOpen;
                C22775j0.m91370i(MyCourseFragment.this.getContext(), "sp_show_self_select_" + AccountManager.m97946E().m97969F().getPuid(), Boolean.valueOf(MyCourseFragment.this.f40240E));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.MyCourseFragment$p */
    public class C11744p implements C21097f.g0 {
        public C11744p() {
        }

        @Override // com.chaoxing.mobile.resource.C21097f.g0
        /* renamed from: a */
        public void mo26204a(List<Resource> courseList) {
            if (!MyCourseFragment.this.isAdded() || MyCourseFragment.this.f40279g == null) {
                return;
            }
            MyCourseFragment.this.m45353db();
            if (!(MyCourseFragment.this.getActivity() instanceof MyCourseActivity) || ((MyCourseActivity) MyCourseFragment.this.getActivity()).m45236U4()) {
                return;
            }
            MyCourseFragment.this.m45343Ra();
        }

        @Override // com.chaoxing.mobile.resource.C21097f.g0
        public void onStart() {
            if (MyCourseFragment.this.isAdded()) {
                View unused = MyCourseFragment.this.f40279g;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.MyCourseFragment$q */
    public class C11745q implements C21097f.i0 {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.course.ui.MyCourseFragment$q$a */
        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                MyCourseFragment.this.m45343Ra();
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C11745q() {
        }

        @Override // com.chaoxing.mobile.resource.C21097f.i0
        /* renamed from: a */
        public void mo45379a(List<Resource> courseList, String message, Result result) {
            MyCourseFragment.this.f40278f1 = false;
            MyCourseFragment.this.f40279g.setVisibility(8);
            if (!MyCourseFragment.this.isAdded() || MyCourseFragment.this.f40279g == null) {
                return;
            }
            MyCourseFragment.this.m45325Db(result);
            if (MyCourseFragment.this.getActivity() instanceof MyCourseActivity) {
                ((MyCourseActivity) MyCourseFragment.this.getActivity()).m45237W4(true);
            }
            MyCourseFragment.this.m45353db();
        }

        @Override // com.chaoxing.mobile.resource.C21097f.i0
        /* renamed from: b */
        public void mo45380b(String message) {
            MyCourseFragment.this.f40278f1 = false;
            if (!MyCourseFragment.this.isAdded() || MyCourseFragment.this.f40279g == null) {
                return;
            }
            MyCourseFragment.this.f40279g.setVisibility(8);
            if (MyCourseFragment.this.f40305y.isEmpty()) {
                MyCourseFragment.this.f40281h.setOnClickListener(new a());
                MyCourseFragment.this.f40281h.setVisibility(0);
            }
        }

        @Override // com.chaoxing.mobile.resource.C21097f.i0
        public void onStart() {
            if (!MyCourseFragment.this.isAdded() || MyCourseFragment.this.f40279g == null) {
                return;
            }
            MyCourseFragment.this.f40278f1 = true;
            MyCourseFragment.this.f40281h.setVisibility(8);
            if (MyCourseFragment.this.f40305y.isEmpty()) {
                MyCourseFragment.this.f40279g.setVisibility(0);
            }
            MyCourseFragment.this.f40244I.m82340a();
            MyCourseFragment.this.f40250O.m107015a();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.MyCourseFragment$r */
    public class C11746r implements C21093d.g {
        public C11746r() {
        }

        @Override // com.chaoxing.mobile.resource.C21093d.g
        /* renamed from: a */
        public void mo45381a(Resource course, Result result) {
            if (MyCourseFragment.this.isAdded()) {
                MyCourseFragment.this.f40279g.setVisibility(8);
                if (result.getStatus() == 1) {
                    MyCourseFragment.this.m45262Pa();
                } else {
                    C6518a.m23606k(MyCourseFragment.this.getActivity(), result.getMessage()).m23623s();
                }
            }
        }

        @Override // com.chaoxing.mobile.resource.C21093d.g
        public void onStart() {
            MyCourseFragment.this.f40279g.setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.MyCourseFragment$s */
    public class DialogInterfaceOnClickListenerC11747s implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC11747s() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.MyCourseFragment$t */
    public class DialogInterfaceOnClickListenerC11748t implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f40337a;

        public DialogInterfaceOnClickListenerC11748t(final Resource val$resource) {
            this.f40337a = val$resource;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            MyCourseFragment.this.m45346Wa(this.f40337a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.MyCourseFragment$u */
    public class C11749u implements C21097f.j0 {
        public C11749u() {
        }

        @Override // com.chaoxing.mobile.resource.C21097f.j0
        /* renamed from: a */
        public void mo45382a(Resource item, Result result) throws InterruptedException {
            if (MyCourseFragment.this.isAdded()) {
                if (result.getStatus() == 1) {
                    C37768e.m155323q(MyCourseFragment.this.getActivity()).m155327j(AccountManager.m97946E().m97969F().getUid(), item.getCataid(), item.getKey(), item.getPersonId());
                    C21097f.m83252H().m83302y(item);
                    String message = result.getMessage();
                    Object contents = item.getContents();
                    if (contents instanceof Course) {
                        message = ((Course) contents).roletype == 0 ? MyCourseFragment.this.getResources().getString(C8207R.string.delete_user_in_course_team_success) : MyCourseFragment.this.getResources().getString(C8207R.string.show_delete_course_in_end);
                    } else if (contents instanceof Clazz) {
                        message = MyCourseFragment.this.getString(C8207R.string.resource_delete_success);
                    }
                    EventBus.getDefault().post(new C32562m(item));
                    C6518a.m23606k(MyCourseFragment.this.getActivity(), message).m23623s();
                } else {
                    MyCourseFragment.this.f40275e.getRightAction().setEnabled(true);
                    MyCourseFragment.this.f40279g.setVisibility(8);
                    String message2 = result.getMessage();
                    if (StringUtils.isEmpty(message2)) {
                        message2 = "操作失败";
                    }
                    C6518a.m23606k(MyCourseFragment.this.getActivity(), message2).m23623s();
                }
                MyCourseFragment.this.m45268Ta();
                MyCourseFragment.this.m45365rb();
            }
        }

        @Override // com.chaoxing.mobile.resource.C21097f.j0
        /* renamed from: b */
        public void mo45383b(Resource item) {
            MyCourseFragment.this.f40275e.getRightAction().setEnabled(false);
            MyCourseFragment.this.f40279g.setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.MyCourseFragment$v */
    public class C11750v implements Observer<C32518b<Result>> {
        public C11750v() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    MyCourseFragment.this.m45334Ja(apiResponse.f125855c);
                } else if (apiResponse.m132373d()) {
                    MyCourseFragment.this.f40238C0 = false;
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.MyCourseFragment$w */
    public class C11751w implements C21097f.c0 {
        public C11751w() {
        }

        @Override // com.chaoxing.mobile.resource.C21097f.c0
        /* renamed from: a */
        public List<Resource> mo45385a() {
            ArrayList arrayList = new ArrayList();
            arrayList.add(MyCourseFragment.this.f40282h1);
            return arrayList;
        }

        @Override // com.chaoxing.mobile.resource.C21097f.c0
        /* renamed from: b */
        public Resource mo45386b() {
            return C21097f.m83251B(MyCourseFragment.this.f40237C == null ? MyCourseFragment.this.f40264Y : MyCourseFragment.this.f40237C);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.MyCourseFragment$x */
    public class C11752x implements C21097f.d0 {
        public C11752x() {
        }

        @Override // com.chaoxing.mobile.resource.C21097f.d0
        /* renamed from: a */
        public void mo45387a(Resource folder, List<Resource> movedList) {
            MyCourseFragment.this.f40305y.clear();
            MyCourseFragment.this.f40306z.notifyDataSetChanged();
        }

        @Override // com.chaoxing.mobile.resource.C21097f.d0
        /* renamed from: c */
        public void mo45389c() {
            MyCourseFragment.this.f40305y.clear();
            MyCourseFragment.this.f40306z.notifyDataSetChanged();
        }

        @Override // com.chaoxing.mobile.resource.C21097f.d0
        /* renamed from: e */
        public void mo45391e(List<Resource> deleteList) {
            MyCourseFragment.this.f40305y.clear();
            MyCourseFragment.this.f40306z.notifyDataSetChanged();
        }

        @Override // com.chaoxing.mobile.resource.C21097f.d0
        /* renamed from: b */
        public void mo45388b(Resource item) {
            WebViewerUtil.m93623c().m93628g();
            for (Resource resource : MyCourseFragment.this.f40305y) {
                if (!C26117w.m106852d(resource.getCataid(), "100000027")) {
                    Iterator<Resource> it = resource.getParent().getSubResource().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Resource next = it.next();
                            if (!C26117w.m106852d(next.getCataid(), "100000027") && C26117w.m106852d(item.getCataid(), next.getCataid()) && C26117w.m106852d(item.getKey(), next.getKey())) {
                                it.remove();
                                break;
                            }
                        }
                    }
                }
            }
            Iterator it2 = MyCourseFragment.this.f40305y.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Resource resource2 = (Resource) it2.next();
                if (C26117w.m106852d(item.getCataid(), resource2.getCataid()) && C26117w.m106852d(item.getKey(), resource2.getKey())) {
                    it2.remove();
                    break;
                }
            }
            MyCourseFragment.this.f40306z.notifyDataSetChanged();
            MyCourseFragment.this.f40275e.getRightAction().setEnabled(true);
            MyCourseFragment.this.f40279g.setVisibility(8);
        }

        @Override // com.chaoxing.mobile.resource.C21097f.d0
        /* renamed from: d */
        public void mo45390d(Resource folder, Resource item) {
            Resource next;
            Resource resourceM83303z;
            WebViewerUtil.m93623c().m93628g();
            Resource resourceM83251B = C21097f.m83251B(MyCourseFragment.this.f40237C == null ? MyCourseFragment.this.f40264Y : MyCourseFragment.this.f40237C);
            Resource resourceM83303z2 = C21097f.m83252H().m83303z(resourceM83251B, item.getCataid(), item.getKey());
            if (resourceM83303z2 != null) {
                Iterator<Resource> it = resourceM83303z2.getParent().getSubResource().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (C26117w.m106852d(item.getCataid(), next.getCataid()) && C26117w.m106852d(item.getKey(), next.getKey())) {
                            it.remove();
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                MyCourseFragment.this.m45338Mb(item);
                if (next == null) {
                    return;
                }
                next.setCfid(C21081a0.m83141a(folder).getCfid());
                Resource resourceM83303z3 = C21097f.m83252H().m83303z(resourceM83251B, folder.getCataid(), folder.getKey());
                if (resourceM83303z3 != null) {
                    next.setParent(resourceM83303z3);
                    List<Resource> subResource = resourceM83303z3.getSubResource();
                    int i11 = 0;
                    if (!subResource.isEmpty()) {
                        while (true) {
                            if (i11 >= subResource.size()) {
                                break;
                            }
                            Resource resource = subResource.get(i11);
                            if (!C26117w.m106852d(resource.getCataid(), "100000017") && resource.getTopsign() != 1) {
                                resourceM83303z3.getSubResource().add(i11, next);
                                break;
                            }
                            i11++;
                        }
                    } else {
                        resourceM83303z3.getSubResource().add(0, next);
                    }
                }
                if (MyCourseFragment.this.f40242G == 1) {
                    MyCourseFragment.this.m45368vb();
                    return;
                }
                if (MyCourseFragment.this.f40237C == null) {
                    resourceM83303z = C21097f.m83252H().m83303z(resourceM83251B, MyCourseFragment.this.f40264Y.getCataid(), MyCourseFragment.this.f40264Y.getKey());
                } else {
                    resourceM83303z = C21097f.m83252H().m83303z(resourceM83251B, MyCourseFragment.this.f40237C.getCataid(), MyCourseFragment.this.f40237C.getKey());
                }
                MyCourseFragment.this.f40262X.m45972j(resourceM83303z.getSubResource());
                MyCourseFragment.this.m45338Mb(item);
            }
        }

        @Override // com.chaoxing.mobile.resource.C21097f.d0
        /* renamed from: f */
        public void mo45392f(Resource folder, List<Resource> movedList) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.MyCourseFragment$y */
    public class C11753y implements Observer<CourseBaseResponse> {
        public C11753y() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CourseBaseResponse response) {
            if (response == null) {
                return;
            }
            if (!response.isStatus()) {
                C6518a.m23606k(MyCourseFragment.this.getContext(), response.getMsg()).m23623s();
            } else {
                C6518a.m23606k(MyCourseFragment.this.getContext(), response.getMsg()).m23623s();
                MyCourseFragment.this.m45343Ra();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.MyCourseFragment$z */
    public class C11754z implements C21093d.f {
        public C11754z() {
        }

        @Override // com.chaoxing.mobile.resource.C21093d.f
        /* renamed from: a */
        public void mo45394a() {
            if (MyCourseFragment.this.isAdded() && !MyCourseFragment.this.f40278f1) {
                MyCourseFragment.this.m45262Pa();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Lb */
    public void m45255Lb() {
        m45335Jb(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Aa */
    public void m45239Aa() {
        Intent intent = new Intent(getActivity(), (Class<?>) MyCourseSearchActivity.class);
        intent.putExtra("mode", this.f40241F);
        startActivity(intent);
    }

    /* renamed from: Kb */
    private void m45253Kb() {
        this.f40262X.m45969g().observe(getViewLifecycleOwner(), new C11753y());
    }

    /* renamed from: Na */
    private void m45259Na() {
        if (this.f40237C != null) {
            this.f40275e.getTitleView().setText(((FolderInfo) this.f40237C.getContents()).getFolderName());
            return;
        }
        this.f40256T = LayoutInflater.from(getContext()).inflate(C8207R.layout.toolbar_title_radio_group_item, (ViewGroup) null, false);
        this.f40275e.getTitleLayoutParent().addView(this.f40256T);
        this.f40257U = (RadioGroup) this.f40256T.findViewById(C8207R.id.rgTabs);
        this.f40258V = (RadioButton) this.f40256T.findViewById(C8207R.id.rb_01);
        this.f40260W = (RadioButton) this.f40256T.findViewById(C8207R.id.rb_02);
        this.f40258V.setText(getString(C8207R.string.course_teach_list));
        this.f40260W.setText(getString(C8207R.string.course_study_list));
        this.f40257U.setOnCheckedChangeListener(this.f40259V0);
        if (this.f40262X.m45968f() == 1) {
            this.f40257U.check(C8207R.id.rb_01);
        } else {
            this.f40257U.check(C8207R.id.rb_02);
        }
    }

    /* renamed from: Sa */
    public static MyCourseFragment m45266Sa() {
        return new MyCourseFragment();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ta */
    public void m45268Ta() {
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f40277f.getLayoutManager();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        int itemCount = (this.f40277f.getAdapter().getItemCount() - this.f40277f.getFooterCount()) - this.f40277f.getHeaderCount();
        int i11 = this.f40262X.m45968f() == 2 ? this.f40270b0 : this.f40272c0;
        if (itemCount > iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition && itemCount <= iFindLastVisibleItemPosition && i11 > 0) {
            this.f40250O.m107023i();
            this.f40251P.m45892b();
            return;
        }
        this.f40250O.m107015a();
        if (this.f40262X.m45968f() != 2) {
            this.f40251P.m45892b();
        } else {
            if (this.f40305y.isEmpty()) {
                return;
            }
            this.f40251P.m45895e();
        }
    }

    private void initView(View view) {
        CToolbar cToolbar = (CToolbar) view.findViewById(C8207R.id.toolbar);
        this.f40275e = cToolbar;
        cToolbar.getLeftAction().setContentDescription(getString(C8207R.string.accessibility_back_content_description));
        this.f40275e.getRightAction().setContentDescription(getString(C8207R.string.accessibility_add_content_description));
        this.f40275e.getRightAction().setImportantForAccessibility(2);
        this.f40275e.setOnActionClickListener(this.f40263X0);
        View viewFindViewById = view.findViewById(C8207R.id.ll_tips);
        this.f40283i = viewFindViewById;
        viewFindViewById.setVisibility(8);
        TextView textView = (TextView) view.findViewById(C8207R.id.tv_course_tips);
        this.f40285j = textView;
        textView.setOnClickListener(this.f40261W0);
        ImageView imageView = (ImageView) view.findViewById(C8207R.id.iv_close);
        this.f40287k = imageView;
        imageView.setOnClickListener(this.f40261W0);
        this.f40275e.getRightAction().setActionIcon(this.f40275e.getIconPlus());
        this.f40275e.getRightAction().setVisibility(8);
        ListFooter listFooter = new ListFooter(getActivity());
        this.f40250O = listFooter;
        listFooter.setColor(getResources().getColor(C25727R.color.bg_color_f5f6f8));
        this.f40250O.setLoadEnable(false);
        this.f40250O.m107019e();
        CourseTipsFooter courseTipsFooter = new CourseTipsFooter(getActivity());
        this.f40251P = courseTipsFooter;
        courseTipsFooter.m45892b();
        this.f40251P.setOnClickListener(new ViewOnClickListenerC11727e0());
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) view.findViewById(C8207R.id.lv_course);
        this.f40277f = swipeRecyclerView;
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f40277f.addItemDecoration(new CourseListItemDecoration(getContext()));
        this.f40277f.setOnItemClickListener(this.f40273c1);
        this.f40277f.setSwipeMenuCreator(this.f40269a1);
        this.f40277f.setOnItemMenuClickListener(this.f40271b1);
        StiffSearchBar stiffSearchBar = new StiffSearchBar(getActivity());
        this.f40236B = stiffSearchBar;
        stiffSearchBar.setImportantForAccessibility(2);
        this.f40236B.setBackgroundColor(getResources().getColor(C25727R.color.bg_color_f5f6f8));
        if (this.f40243H == 1) {
            this.f40236B.setHint(getString(C8207R.string.search_course));
        } else {
            this.f40236B.setHint(getResources().getString(C8207R.string.chaoxing_finding));
        }
        this.f40236B.setOnClickListener(this.f40261W0);
        int i11 = this.f40253Q;
        if (i11 != 0) {
            this.f40236B.setContentViewBackground(i11);
        }
        this.f40236B.setContentViewBackground(C25727R.drawable.search_bg_white);
        this.f40277f.m131410c(this.f40236B);
        DropCourseListFooter dropCourseListFooter = new DropCourseListFooter(getActivity());
        this.f40245J = dropCourseListFooter;
        dropCourseListFooter.setLabel(getString(C8207R.string.already_drop_courses));
        this.f40245J.setOnClickListener(new ViewOnClickListenerC11729f0());
        this.f40277f.m131409b(this.f40245J);
        NewEndCourseListFooter newEndCourseListFooter = new NewEndCourseListFooter(getActivity());
        this.f40244I = newEndCourseListFooter;
        newEndCourseListFooter.setLabel(getString(C8207R.string.already_delete_courses));
        this.f40244I.setOnClickListener(new ViewOnClickListenerC11731g0());
        this.f40277f.m131409b(this.f40244I);
        this.f40277f.m131409b(this.f40250O);
        this.f40277f.m131409b(this.f40251P);
        if (this.f40242G == 1) {
            this.f40236B.m93833a();
        }
        this.f40277f.addOnScrollListener(new C11733h0());
        RvResCourseAdapterNew rvResCourseAdapterNew = new RvResCourseAdapterNew(getActivity(), this.f40305y);
        this.f40306z = rvResCourseAdapterNew;
        rvResCourseAdapterNew.m45799B(this.f40252P0);
        this.f40277f.setAdapter(this.f40306z);
        View viewFindViewById2 = view.findViewById(C8207R.id.loading_transparent);
        this.f40279g = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        View viewFindViewById3 = view.findViewById(C8207R.id.reload);
        this.f40281h = viewFindViewById3;
        viewFindViewById3.setVisibility(8);
        View viewFindViewById4 = view.findViewById(C8207R.id.ll_teacher_tips);
        this.f40289l = viewFindViewById4;
        viewFindViewById4.setVisibility(8);
        View viewFindViewById5 = view.findViewById(C8207R.id.no_course_tip);
        this.f40291m = viewFindViewById5;
        viewFindViewById5.setVisibility(8);
        TextView textView2 = (TextView) view.findViewById(C8207R.id.tv_no_course_tips);
        this.f40293n = textView2;
        textView2.setText(getResources().getString(C8207R.string.no_course_data));
        this.f40295o = (TextView) view.findViewById(C8207R.id.tv_bind_number);
        this.f40296p = (TextView) view.findViewById(C8207R.id.teacher_create_course);
        View viewFindViewById6 = view.findViewById(C8207R.id.ll_student_tips);
        this.f40297q = viewFindViewById6;
        viewFindViewById6.setVisibility(8);
        TextView textView3 = (TextView) view.findViewById(C8207R.id.help_tips);
        this.f40299s = textView3;
        textView3.setVisibility(8);
        this.f40299s.setOnClickListener(new ViewOnClickListenerC11735i0());
        this.f40298r = (TextView) view.findViewById(C8207R.id.tv_tips1);
        this.f40301u = (TextView) view.findViewById(C8207R.id.tv_tips2);
        this.f40300t = (TextView) view.findViewById(C8207R.id.tv_tips3);
        this.f40302v = (TextView) view.findViewById(C8207R.id.tv_edit);
        if (getArguments().getInt("toolBar", 1) == 2) {
            this.f40275e.setVisibility(8);
        } else {
            this.f40275e.findViewById(C8207R.id.toolbar).setVisibility(0);
        }
        TextView textView4 = (TextView) view.findViewById(C8207R.id.tv_prompt_message);
        this.f40239D = textView4;
        textView4.setVisibility(8);
        m45259Na();
        this.f40275e.getTitleView().setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: kb */
    public void m45288kb(Resource item) {
        if (this.f40242G != 1) {
            Bundle arguments = getArguments();
            arguments.putParcelable("resource", item);
            arguments.putInt("showMode", this.f40262X.m45968f());
            arguments.putInt("comeFrom", this.f40268a0);
            arguments.putParcelable("chatCourse", this.f40266Z);
            MyCourseFragment myCourseFragmentM45266Sa = m45266Sa();
            myCourseFragmentM45266Sa.setArguments(arguments);
            ((HubFragment) getParentFragment()).m22179j9(myCourseFragmentM45266Sa);
            return;
        }
        Intent intent = new Intent(getContext(), (Class<?>) MyCourseActivity.class);
        Bundle bundle = new Bundle();
        bundle.putInt("toolBar", 1);
        bundle.putParcelable("resource", item);
        bundle.putInt("showMode", this.f40262X.m45968f());
        bundle.putInt("comeFrom", this.f40268a0);
        bundle.putParcelable("chatCourse", this.f40266Z);
        bundle.putInt("mode", 26928);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    /* renamed from: pb */
    private void m45299pb() {
        ArrayList arrayList = new ArrayList();
        if (this.f40249N == 1) {
            arrayList.add(getString(C8207R.string.create_course));
        }
        if (this.f40240E && this.f40237C == null) {
            arrayList.add(getString(C8207R.string.optional_course));
        }
        if (this.f40237C == null) {
            arrayList.add(getString(C8207R.string.import_course));
        }
        CToolbar cToolbar = this.f40275e;
        cToolbar.m31338d(cToolbar.getRightAction(), arrayList, this.f40267Z0);
    }

    /* renamed from: tb */
    private void m45308tb() {
        this.f40275e.getTitleView().setVisibility(0);
        if (this.f40237C != null) {
            this.f40275e.getTitleView().setText(C21081a0.m83141a(this.f40237C).getFolderName());
            if (this.f40240E || this.f40249N == 1) {
                this.f40275e.getRightAction().setVisibility(0);
                return;
            } else {
                this.f40275e.getRightAction().setVisibility(8);
                return;
            }
        }
        if (!C33960f.m137131g(this.f40262X.m45971i()) || this.f40247L) {
            this.f40275e.getTitleLayoutParent().setDisplayedChild(1);
            return;
        }
        this.f40275e.getTitleView().setText(getString(C8207R.string.mine_courselist_title));
        this.f40275e.getRightAction().setVisibility(0);
        this.f40275e.getTitleLayoutParent().setDisplayedChild(0);
    }

    /* renamed from: Ab */
    public final void m45320Ab() {
        if (!this.f40246K) {
            this.f40244I.m82340a();
            return;
        }
        if (this.f40262X.m45968f() == 0) {
            if (this.f40242G == 1) {
                this.f40244I.m82340a();
                return;
            } else {
                this.f40244I.m82342c();
                return;
            }
        }
        if ((this.f40262X.m45968f() != 1 || !this.f40247L) && (this.f40262X.m45968f() != 2 || !this.f40248M)) {
            this.f40244I.m82340a();
        } else if (this.f40242G == 1) {
            this.f40244I.m82340a();
        } else {
            this.f40244I.m82342c();
        }
    }

    /* renamed from: Ba */
    public final void m45321Ba(Resource item) {
        Intent intent = new Intent(getActivity(), (Class<?>) CourseListEditorActivity.class);
        intent.putExtra("operation", 0);
        intent.putExtra("showMode", this.f40262X.m45968f());
        Resource resource = this.f40237C;
        if (resource == null) {
            resource = this.f40264Y;
        }
        intent.putExtra("folderKey", resource.getKey());
        if (item == null || item.getTopsign() == 0) {
            intent.putExtra("sortable", false);
        } else {
            intent.putExtra("sortable", true);
        }
        startActivity(intent);
    }

    /* renamed from: Ca */
    public final void m45322Ca() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m87139l3());
        webViewerParams.setUseClientTool(1);
        Intent intent = new Intent(getActivity(), (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: Cb */
    public final void m45323Cb(final Resource resource, Object object, String message) throws Resources.NotFoundException {
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.m24858C(message);
        String string = getString(C8207R.string.comment_delete);
        if (object instanceof Course) {
            if (((Course) object).roletype == 0) {
                string = getString(C8207R.string.common_exit);
            }
        } else if (object instanceof Clazz) {
            string = getResources().getString(C8207R.string.exit_course);
        }
        customerDialog.m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC11747s());
        customerDialog.m24869N(string, new DialogInterfaceOnClickListenerC11748t(resource));
        customerDialog.show();
    }

    /* renamed from: Da */
    public final void m45324Da(LifecycleOwner owner, Course course) {
        this.f40262X.m45964b(owner, course.f23564id, course.cpi, course.coursestate);
    }

    /* renamed from: Ea */
    public final void m45326Ea() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setTitle("");
        webViewerParams.setUrl(C21883s.m87214q3());
        webViewerParams.setUseClientTool(1);
        Intent intent = new Intent(getActivity(), (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: Eb */
    public final void m45327Eb() {
        if (this.f40305y.isEmpty()) {
            this.f40239D.setVisibility(0);
        } else {
            this.f40239D.setVisibility(8);
        }
    }

    /* renamed from: Fa */
    public final void m45328Fa() {
        if (this.f40237C != null) {
            this.f40237C = C21097f.m83252H().m83303z(this.f40264Y, this.f40237C.getCataid(), this.f40237C.getKey());
            this.f40244I.m82340a();
        }
        this.f40305y.clear();
        CourseListViewModel courseListViewModel = this.f40262X;
        Resource resource = this.f40237C;
        courseListViewModel.m45972j((resource == null && (resource = this.f40264Y) == null) ? new ArrayList<>() : resource.getSubResource());
        if (this.f40262X.m45968f() == 0) {
            this.f40305y.addAll(this.f40262X.m45965c());
        } else if (this.f40262X.m45968f() == 1) {
            this.f40305y.addAll(this.f40262X.m45971i());
        } else if (this.f40262X.m45968f() == 2) {
            this.f40305y.addAll(this.f40262X.m45970h());
        }
        if (this.f40242G != 1) {
            m45335Jb(0);
            this.f40306z.notifyDataSetChanged();
        } else {
            m45368vb();
        }
        m45335Jb(this.f40262X.m45968f() == 2 ? this.f40270b0 : this.f40272c0);
        m45327Eb();
        m45308tb();
        m45365rb();
        m45366sb();
        m45320Ab();
    }

    /* renamed from: Fb */
    public final void m45329Fb() {
        this.f40299s.setVisibility(0);
        StudentNumberVerify studentNumberVerify = this.f40255S;
        if (studentNumberVerify == null || studentNumberVerify.getType() != 2) {
            this.f40289l.setVisibility(0);
            this.f40295o.setVisibility(0);
            this.f40297q.setVisibility(0);
            m45372yb();
            m45369wb();
            return;
        }
        this.f40297q.setVisibility(0);
        this.f40289l.setVisibility(8);
        this.f40298r.setText(getResources().getString(C8207R.string.student_no_number1));
        this.f40300t.setText(getResources().getString(C8207R.string.student_number) + this.f40255S.getUname());
        this.f40301u.setText(getResources().getString(C8207R.string.student_school) + this.f40255S.getSchoolname());
        this.f40302v.setVisibility(0);
        this.f40302v.setText(getResources().getString(C8207R.string.common_modify));
        this.f40302v.setOnClickListener(new ViewOnClickListenerC11741m());
    }

    /* renamed from: Ha */
    public final SpannableString m45330Ha(String content, int start, int end) {
        SpannableString spannableString = new SpannableString(content);
        spannableString.setSpan(new C11739k0(), start, end, 33);
        return spannableString;
    }

    /* renamed from: Hb */
    public final void m45331Hb() {
        if (this.f40262X.m45968f() == 2) {
            this.f40297q.setVisibility(0);
            if (this.f40262X.m45968f() == 2) {
                this.f40299s.setVisibility(0);
            } else {
                this.f40299s.setVisibility(8);
            }
            this.f40289l.setVisibility(8);
            this.f40251P.m45892b();
            if (this.f40255S == null) {
                this.f40293n.setText(getResources().getString(C8207R.string.course_student_number_vertify));
                return;
            }
            this.f40298r.setText(getResources().getString(C8207R.string.student_no_number));
            List<UnitConfigInfo> unitConfigInfos = AccountManager.m97946E().m97969F().getUnitConfigInfos();
            if (!C33960f.m137141q(unitConfigInfos) || unitConfigInfos.size() > 1) {
                return;
            }
            this.f40300t.setText(getResources().getString(C8207R.string.student_number) + this.f40255S.getUname());
            this.f40301u.setText(getResources().getString(C8207R.string.student_school) + this.f40255S.getSchoolname());
            this.f40302v.setVisibility(8);
        }
    }

    /* renamed from: Ia */
    public final void m45332Ia() {
        if (this.f40242G == 1) {
            return;
        }
        if (this.f40237C == null) {
            if (this.f40262X.m45968f() == 0) {
                if (this.f40246K) {
                    this.f40244I.m82342c();
                } else {
                    this.f40244I.m82340a();
                }
            }
            if (!this.f40305y.isEmpty() || this.f40278f1) {
                this.f40236B.setVisibility(0);
                m45365rb();
            } else {
                this.f40236B.setVisibility(0);
                m45340Oa();
                m45365rb();
            }
            this.f40239D.setVisibility(8);
        } else {
            this.f40244I.m82340a();
            this.f40245J.m82273a();
            m45327Eb();
        }
        m45268Ta();
    }

    /* renamed from: Ib */
    public final void m45333Ib() {
        if (this.f40262X.m45968f() == 1) {
            this.f40289l.setVisibility(0);
            this.f40295o.setVisibility(8);
            this.f40297q.setVisibility(8);
            if (this.f40249N == 1) {
                this.f40296p.setVisibility(0);
                this.f40293n.setVisibility(0);
                m45370xb();
            } else {
                this.f40293n.setVisibility(0);
                this.f40296p.setVisibility(8);
                this.f40293n.setText(getResources().getString(C8207R.string.no_create_course_authority));
            }
        }
    }

    /* renamed from: Jb */
    public final void m45335Jb(int savePosition) {
        if (savePosition > 0) {
            try {
                this.f40277f.scrollToPosition(savePosition);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: Ka */
    public final boolean m45336Ka() {
        Iterator<Resource> it = this.f40305y.iterator();
        while (it.hasNext()) {
            if (it.next().getContents() instanceof Clazz) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: Mb */
    public final void m45338Mb(Resource item) {
        this.f40305y.clear();
        if (this.f40262X.m45968f() == 0) {
            this.f40305y.addAll(this.f40262X.m45965c());
        } else if (this.f40262X.m45968f() == 1) {
            this.f40305y.addAll(this.f40262X.m45971i());
        } else if (this.f40262X.m45968f() == 2) {
            this.f40305y.addAll(this.f40262X.m45970h());
        }
        this.f40306z.notifyDataSetChanged();
        this.f40275e.getRightAction().setEnabled(true);
        this.f40279g.setVisibility(8);
    }

    /* renamed from: Nb */
    public void m45339Nb(String keyword) {
        this.f40292m1 = keyword;
        if (C26117w.m106865q(keyword)) {
            return;
        }
        m45368vb();
    }

    /* renamed from: Oa */
    public final void m45340Oa() {
        if (this.f40238C0) {
            return;
        }
        this.f40238C0 = true;
        ((InterfaceC37478d) C32535s.m132429a().m135176k(new C11725d0()).m135168c(C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154198y0(C21883s.m86986b0(C26104j.m106658d(new SimpleDateFormat(C37317b.f137893b).format(new Date()) + AccountManager.m97946E().m97969F().getPuid() + "ty^753@4';"), AccountManager.m97946E().m97969F().getPuid())).observe(getViewLifecycleOwner(), new C11750v());
    }

    /* renamed from: Ob */
    public final void m45341Ob() {
        if (this.f40237C == null && this.f40264Y != null && C33960f.m137131g(this.f40262X.m45971i())) {
            if (!this.f40247L) {
                this.f40257U.check(C8207R.id.rb_02);
            }
            m45308tb();
        }
    }

    /* renamed from: Ua */
    public void m45344Ua() {
        Intent intent = new Intent(getActivity(), (Class<?>) CreateCourseActivity.class);
        Resource resource = this.f40237C;
        if (resource == null) {
            resource = this.f40264Y;
        }
        FolderInfo folderInfo = (FolderInfo) resource.getContents();
        intent.putExtra("mode", 30721);
        intent.putExtra("folderId", folderInfo.getCfid());
        startActivity(intent);
    }

    /* renamed from: Va */
    public final void m45345Va() {
        if (this.f40237C == null) {
            return;
        }
        Intent intent = new Intent(getActivity(), (Class<?>) CourseFolderCreatorActivity.class);
        intent.putExtra("operation", 0);
        startActivityForResult(intent, 36968);
    }

    /* renamed from: Xa */
    public final void m45347Xa(Resource folder) {
        Intent intent = new Intent(getActivity(), (Class<?>) CourseFolderCreatorActivity.class);
        intent.putExtra("folderKey", folder.getKey());
        intent.putExtra("folderId", C21081a0.m83141a(folder).getCfid());
        intent.putExtra("folderName", C21081a0.m83141a(folder).getFolderName());
        intent.putExtra("operation", 1);
        startActivityForResult(intent, 36969);
    }

    /* renamed from: Ya */
    public final void m45348Ya(Resource resource) {
        String str;
        String string = getString(C8207R.string.end_of_course);
        if (resource.getContents() instanceof Course) {
            Course course = (Course) resource.getContents();
            if (course.coursestate == 1) {
                string = getString(C8207R.string.positive);
                str = "取消结课后课程下所有班级都将关闭结课模式";
            } else {
                str = "所有班级都将进入结课模式，学习行为将不会计入学习记录";
            }
            CustomerDialog customerDialog = new CustomerDialog(getActivity());
            customerDialog.m24858C(str);
            customerDialog.m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC11734i());
            customerDialog.m24869N(string, new DialogInterfaceOnClickListenerC11736j(course));
            customerDialog.show();
        }
    }

    /* renamed from: bb */
    public void m45351bb(Resource resource) {
        this.f40282h1 = resource;
        C21097f.m83252H().m83282V(this.f40284i1);
        Intent intent = new Intent(getActivity(), (Class<?>) CourseListEditorActivity.class);
        intent.putExtra("operation", 1);
        intent.putExtra("moveMethod", 1);
        startActivity(intent);
    }

    /* renamed from: eb */
    public final void m45354eb(int position) {
        Resource resourceM45801r = this.f40306z.m45801r(position);
        if (C26117w.m106852d("100000027", resourceM45801r.getCataid())) {
            return;
        }
        m45321Ba(resourceM45801r);
    }

    /* renamed from: fb */
    public final void m45355fb() {
        AlreadyDropClassActivity.m84020t5(this, this.f40241F, this.f40262X.m45968f(), f40232x1);
    }

    /* renamed from: gb */
    public final void m45356gb() {
        AlreadyEndClassActivity.m84056w5(this, this.f40241F, this.f40262X.m45968f(), 36977);
    }

    /* renamed from: hb */
    public final void m45357hb(Resource resource, Clazz clazz) {
        WebLink webLink = new WebLink();
        Course course = clazz.course;
        webLink.setUrl(C37477c.m154035a(course == null ? "" : course.f23564id, clazz.f23564id));
        webLink.setToolbarType(2);
        C32300a.m131644a().m131646b().mo4595a(getContext(), webLink);
    }

    /* renamed from: ib */
    public final void m45358ib(Resource item, Course course, Clazz clazz) {
        if (Objects.equals(clazz.f23564id, "-100")) {
            return;
        }
        ClassTaskActivity.m48702c8(getContext(), clazz.f23564id, course.f23564id, 2);
    }

    /* renamed from: jb */
    public final void m45359jb() {
        startActivity(new Intent(getContext(), (Class<?>) CourseIntegrityTipsActivity.class));
    }

    /* renamed from: nb */
    public final Result m45362nb(String rawData) {
        Result result = new Result();
        result.setRawData(rawData);
        if (!C26117w.m106867s(rawData)) {
            try {
                JSONObject jSONObject = new JSONObject(rawData);
                int iOptInt = jSONObject.optInt("result");
                if (iOptInt != 1) {
                    result.setStatus(iOptInt);
                    return result;
                }
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("channelList");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    ArrayList arrayList = (ArrayList) C41243d.m166798a().m107936s(jSONObject.optJSONArray("channelList").toString(), new C11719a0().m2969g());
                    result.setStatus(iOptInt);
                    result.setData(arrayList);
                    return result;
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
                return result;
            }
        }
        return result;
    }

    /* renamed from: ob */
    public final Result m45363ob(String rawData) {
        Result result = new Result();
        result.setRawData(rawData);
        if (C26117w.m106867s(rawData)) {
            return result;
        }
        try {
            if (!new JSONObject(rawData).optBoolean("result")) {
                result.setStatus(0);
                return result;
            }
            result.setStatus(1);
            result.setData((StudentNumberVerify) C41243d.m166798a().m107935r(rawData, StudentNumberVerify.class));
            return result;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return result;
        }
    }

    /* renamed from: qb */
    public final void m45364qb() {
        C2947a.m4223g(f40227s1).observe(this, new Observer() { // from class: com.chaoxing.mobile.course.ui.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MyCourseFragment myCourseFragment = this.f40935a;
                myCourseFragment.f40294n1.postDelayed(myCourseFragment.new RunnableC11723c0(), 500L);
            }
        });
    }

    /* renamed from: rb */
    public final void m45365rb() {
        if (this.f40237C != null || this.f40264Y == null) {
            return;
        }
        if (C33960f.m137131g(this.f40305y)) {
            this.f40291m.setVisibility(0);
            if (C26117w.m106852d(AccountManager.m97946E().m97969F().getFid(), "0")) {
                m45329Fb();
            } else if (C26117w.m106852d(AccountManager.m97946E().m97969F().getRoleid(), "1")) {
                m45333Ib();
            } else {
                m45331Hb();
            }
            this.f40236B.m93833a();
        } else {
            this.f40236B.m93836d();
            this.f40291m.setVisibility(8);
            this.f40289l.setVisibility(8);
            this.f40297q.setVisibility(8);
            this.f40299s.setVisibility(8);
        }
        m45268Ta();
    }

    /* renamed from: sb */
    public final void m45366sb() {
        if (this.f40237C != null) {
            this.f40283i.setVisibility(8);
        } else if (this.f40305y.isEmpty() || !m45336Ka()) {
            this.f40283i.setVisibility(8);
        } else {
            this.f40283i.setVisibility(8);
        }
    }

    /* renamed from: ub */
    public void m45367ub() {
        if (this.f40237C == null) {
            m45299pb();
            return;
        }
        int i11 = this.f40249N;
        if (i11 == 1 && this.f40240E) {
            m45299pb();
            return;
        }
        if (i11 == 0 && this.f40240E) {
            m45361mb();
        } else if (i11 != -1) {
            m45344Ua();
        }
    }

    /* renamed from: wb */
    public final void m45369wb() {
        try {
            String string = getString(C8207R.string.no_course_tip1);
            String string2 = getString(C8207R.string.no_course_tip3);
            int iIndexOf = string.indexOf(string2);
            SpannableString spannableString = new SpannableString(string);
            spannableString.setSpan(new ForegroundColorSpan(-16737793), iIndexOf, string2.length() + iIndexOf, 33);
            spannableString.setSpan(new C11718a(), iIndexOf, string2.length() + iIndexOf, 33);
            this.f40295o.setMovementMethod(LinkMovementMethod.getInstance());
            this.f40295o.setText(spannableString);
            this.f40295o.setHighlightColor(getResources().getColor(R.color.transparent));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: xb */
    public final void m45370xb() {
        String string = getString(C8207R.string.create_course_tip1);
        String string2 = getString(C8207R.string.create_course_tip2);
        SpannableString spannableString = new SpannableString(string + string2);
        spannableString.setSpan(new ForegroundColorSpan(-16737793), string.length(), string.length() + string2.length(), 33);
        spannableString.setSpan(new C11737j0(), string.length(), string.length() + string2.length(), 18);
        this.f40296p.setMovementMethod(LinkMovementMethod.getInstance());
        this.f40296p.setText(spannableString);
    }

    /* renamed from: ya */
    public final void m45371ya() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m87229r3());
        webViewerParams.setUseClientTool(1);
        Intent intent = new Intent(getActivity(), (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: yb */
    public final void m45372yb() {
        String string = getString(C8207R.string.create_no_unit_course_tip1);
        String string2 = getString(C8207R.string.create_no_unit_course_tip2);
        int iIndexOf = string.indexOf(string2);
        SpannableString spannableString = new SpannableString(string);
        spannableString.setSpan(new ForegroundColorSpan(-16737793), iIndexOf, string2.length() + iIndexOf, 33);
        spannableString.setSpan(new C11742n(), iIndexOf, string2.length() + iIndexOf, 18);
        this.f40296p.setMovementMethod(LinkMovementMethod.getInstance());
        this.f40296p.setText(spannableString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ga */
    public C37627i m45247Ga(String menu, int icon) {
        return new C37627i(getContext()).m154667p(icon).m154677z((int) (((int) C6514d.m23592a(getContext(), 53.0f)) + C6514d.m23592a(getContext(), 12.0f))).m154666o(-2);
    }

    /* renamed from: Ma */
    private void m45257Ma() {
        this.f40253Q = getArguments().getInt("searchBarBackgroundColor");
        this.f40241F = getArguments().getInt("mode", 26928);
        this.f40243H = getArguments().getInt("openType", 0);
        this.f40242G = getArguments().getInt("from", 0);
        this.f40262X.m45974l(getArguments().getInt("showMode", 1));
        this.f40237C = (Resource) getArguments().getParcelable("resource");
        this.f40268a0 = getArguments().getInt("comeFrom", 0);
        this.f40266Z = (ChatCourseInfo) getArguments().getParcelable("chatCourse");
        this.f40240E = ((Boolean) C22775j0.m91366e(getContext(), "sp_show_self_select_" + AccountManager.m97946E().m97969F().getPuid(), Boolean.FALSE)).booleanValue();
        this.f40249N = C22775j0.m91364c(getContext(), "sp_create_course_" + AccountManager.m97946E().m97969F().getPuid(), -1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Pa */
    public void m45262Pa() {
        C21097f.m83252H().m83269I(getActivity());
    }

    /* renamed from: Db */
    public final void m45325Db(Result result) {
        boolean z11;
        boolean z12;
        if (C26117w.m106865q(result.getRawData())) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(result.getRawData());
            int iOptInt = jSONObject.optInt("showEndCourse");
            int iOptInt2 = jSONObject.optInt("teacherEndCourse", 0);
            int iOptInt3 = jSONObject.optInt("stuEndCourse", 0);
            this.f40249N = jSONObject.optInt("createcourse", 1);
            C22775j0.m91369h(getContext(), "sp_create_course_" + AccountManager.m97946E().m97969F().getPuid(), this.f40249N);
            if (getActivity() instanceof ResCourseActivity) {
                ((ResCourseActivity) getActivity()).m84770b5(this.f40249N);
            }
            this.f40275e.getRightAction().setVisibility(0);
            if (iOptInt3 == 1) {
                z11 = true;
            } else {
                z11 = false;
            }
            this.f40248M = z11;
            if (iOptInt2 == 1) {
                z12 = true;
            } else {
                z12 = false;
            }
            this.f40247L = z12;
            if (iOptInt == 1) {
                this.f40246K = true;
            } else {
                this.f40246K = false;
            }
            m45320Ab();
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: Ja */
    public final void m45334Ja(Result data) {
        if (data.getStatus() == 1) {
            this.f40255S = (StudentNumberVerify) data.getData();
            m45366sb();
        }
    }

    /* renamed from: La */
    public final void m45337La() {
        if (!isAdded()) {
            return;
        }
        String strM86933X4 = C21883s.m86933X4();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(strM86933X4);
        webViewerParams.setUseClientTool(1);
        Intent intent = new Intent(getActivity(), (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        getActivity().startActivity(intent);
    }

    /* renamed from: Qa */
    public final void m45342Qa() {
        C21097f.m83252H().m83281U(this.f40274d1);
    }

    /* renamed from: Ra */
    public final void m45343Ra() {
        C21097f.m83252H().m83271K(getActivity(), this);
    }

    /* renamed from: Wa */
    public final void m45346Wa(Resource item) {
        C21097f.m83252H().m83301x(getActivity(), this, item, new C11749u());
    }

    /* renamed from: Za */
    public void m45349Za(final Resource resource) throws Resources.NotFoundException {
        String string;
        Object contents = resource.getContents();
        if (C26117w.m106852d(resource.getCataid(), "100000017")) {
            if (!m45373za(resource)) {
                string = getString(C8207R.string.delete_course_folder_tips);
            } else {
                string = getString(C8207R.string.delete_course_folder);
            }
            m45323Cb(resource, contents, string);
            return;
        }
        String string2 = getString(C8207R.string.delete_course_folder);
        if (contents instanceof Course) {
            if (((Course) contents).roletype == 0) {
                string2 = getString(C8207R.string.course_exit_team);
            } else {
                string2 = getString(C8207R.string.delete_course);
            }
        } else if (contents instanceof Clazz) {
            if (((Clazz) contents).isretire == 0) {
                C6518a.m23606k(getActivity(), "教师不允许退课").m23623s();
                return;
            }
            string2 = getString(C8207R.string.student_delete_course_message);
        }
        m45323Cb(resource, contents, string2);
    }

    /* renamed from: ab */
    public void m45350ab(Resource resource) {
        if (C26117w.m106852d(resource.getCataid(), "100000017")) {
            m45347Xa(resource);
        }
    }

    /* renamed from: cb */
    public void m45352cb(final Resource resource) {
        C21093d.m83207h().m83225x(getActivity(), resource, new C11746r());
    }

    /* renamed from: db */
    public final void m45353db() {
        this.f40264Y = C21097f.m83252H().m83267F();
        m45328Fa();
        m45341Ob();
        m45332Ia();
    }

    /* renamed from: lb */
    public final void m45360lb() {
        C32300a.m131644a().m131646b().mo4595a(getContext(), new WebLink().setToolbarType(2).setUrl(C35143b.m139386k()));
    }

    /* renamed from: mb */
    public final void m45361mb() {
        if (!isAdded()) {
            return;
        }
        String str = C40267b.f146614d + "phone/categoryHead";
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setTitle(getString(C8207R.string.optional_course));
        webViewerParams.setUrl(str);
        webViewerParams.setUseClientTool(1);
        Intent intent = new Intent(getActivity(), (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        getActivity().startActivity(intent);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        C21093d.m83207h().m83223t(this.f40288k1);
        if (!this.f40240E) {
            m45342Qa();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) throws InterruptedException {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 36968) {
            if (resultCode == -1) {
                WebViewerUtil.m93623c().m93628g();
                this.f40235A.m155326i(AccountManager.m97946E().m97969F().getUid());
                this.f40305y.clear();
                this.f40306z.notifyDataSetChanged();
                m45343Ra();
                return;
            }
            return;
        }
        if (requestCode == 36969) {
            if (resultCode == -1 && data != null) {
                WebViewerUtil.m93623c().m93628g();
                String stringExtra = data.getStringExtra("folderKey");
                String stringExtra2 = data.getStringExtra("folderName");
                Iterator<Resource> it = this.f40305y.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Resource next = it.next();
                    if (C26117w.m106852d(next.getCataid(), "100000017") && C26117w.m106852d(next.getKey(), stringExtra)) {
                        FolderInfo folderInfo = (FolderInfo) next.getContents();
                        folderInfo.setFolderName(stringExtra2);
                        next.setContent(C41243d.m166798a().m107913D(folderInfo));
                        break;
                    }
                }
                this.f40306z.notifyDataSetChanged();
                Resource resource = this.f40237C;
                if (resource == null) {
                    resource = this.f40264Y;
                }
                for (Resource resource2 : resource.getSubResource()) {
                    if (C26117w.m106852d(resource2.getCataid(), "100000017") && C26117w.m106852d(resource2.getKey(), stringExtra)) {
                        FolderInfo folderInfo2 = (FolderInfo) resource2.getContents();
                        folderInfo2.setFolderName(stringExtra2);
                        resource2.setContent(C41243d.m166798a().m107913D(folderInfo2));
                        this.f40235A.m155339w(resource2);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (requestCode == 36976) {
            if (resultCode == -1) {
                getActivity().setResult(-1, data);
                getActivity().finish();
                return;
            }
            return;
        }
        if (requestCode == 36977) {
            if (resultCode == -1) {
                getActivity().setResult(-1, data);
                getActivity().finish();
                return;
            }
            return;
        }
        if (requestCode == 36978 && resultCode == -1) {
            getActivity().setResult(-1, data);
            getActivity().finish();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        C21097f.m83252H().m83283W(this.f40276e1);
        C21097f.m83252H().m83284X(this.f40280g1);
        C21097f.m83252H().m83288k(this.f40286j1);
        m45364qb();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_res_course_new, (ViewGroup) null);
        this.f40262X = (CourseListViewModel) new ViewModelProvider(this).get(CourseListViewModel.class);
        m45257Ma();
        this.f40235A = new C37768e(getActivity());
        initView(viewInflate);
        m45253Kb();
        if (AccountManager.m97946E().m98012c0()) {
            this.f40236B.m93833a();
            this.f40275e.getRightAction().setVisibility(8);
        } else if (this.f40237C != null && this.f40264Y != null) {
            m45328Fa();
        } else {
            m45262Pa();
        }
        m45241Bb();
        SwipeBackLayout swipeBackLayout = new SwipeBackLayout(getContext());
        this.f40303w = swipeBackLayout;
        swipeBackLayout.m107196u();
        this.f40303w.setOnSwipeBackListener(new C11738k());
        View viewM107188m = this.f40303w.m107188m(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewM107188m;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        C21097f.m83252H().m83276P(this.f40276e1);
        C21097f.m83252H().m83278R(this.f40280g1);
        C21097f.m83252H().m83277Q(this.f40274d1);
        C21097f.m83252H().m83279S(this.f40286j1);
        C21093d.m83207h().m83219p(this.f40288k1);
        super.onDestroyView();
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() throws Resources.NotFoundException {
        super.onPause();
        C11516a.m44203g().m44205h();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        if (this.f40290l1) {
            this.f40290l1 = false;
        }
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    /* renamed from: vb */
    public void m45368vb() {
        List<Resource> listM83264C = C21097f.m83252H().m83264C();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        copyOnWriteArrayList.clear();
        copyOnWriteArrayList.addAll(listM83264C);
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        this.f40239D.setVisibility(8);
        this.f40239D.setText(getResources().getString(C25727R.string.common_no_search_result));
        if (C26117w.m106865q(this.f40292m1)) {
            this.f40305y.clear();
            this.f40306z.notifyDataSetChanged();
        } else {
            new Thread(new RunnableC11721b0(copyOnWriteArrayList)).start();
        }
    }

    /* renamed from: za */
    public final boolean m45373za(Resource resource) {
        if (C26117w.m106852d(resource.getCataid(), "100000017") && resource.getSubResource() != null && !resource.getSubResource().isEmpty()) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zb */
    public void m45319zb(boolean click) {
    }

    /* renamed from: Bb */
    private void m45241Bb() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Gb */
    public void m45248Gb() {
    }
}
