package com.chaoxing.mobile.resource;

import android.R;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import ax.C2815a;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.aphone.C6934g;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.p229ui.CourseChapterSelectorActivity;
import com.chaoxing.mobile.resource.C21093d;
import com.chaoxing.mobile.resource.C21097f;
import com.chaoxing.mobile.resource.ResCourseAdapter;
import com.chaoxing.mobile.resource.RvResCourseAdapter;
import com.chaoxing.mobile.resource.p246ui.AlreadyEndClassActivity;
import com.chaoxing.mobile.resource.p246ui.CourseIntegrityTipsActivity;
import com.chaoxing.mobile.resource.p246ui.CreateCourseActivity;
import com.chaoxing.mobile.resource.p246ui.ResCourseSearchActivity;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.mobile.webapp.p260ui.WebViewerUtil;
import com.chaoxing.mobile.widget.StiffSearchBar;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26104j;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.ListFooter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.analytics.MobclickAgent;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.text.SimpleDateFormat;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import l30.C37317b;
import m30.C37624f;
import m30.C37625g;
import m30.C37627i;
import m30.InterfaceC37621c;
import m30.InterfaceC37622d;
import m30.InterfaceC37623e;
import m30.InterfaceC37626h;
import ml.C37768e;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p065ce.C3185a;
import p1063wv.C41243d;
import p509d9.InterfaceC32467c;
import p740le.C37442g;
import p746lm.InterfaceC37478d;
import p963tb.C40267b;
import p983ub.C40492a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ResCourseFragment extends BaseFragment implements InterfaceC32467c, View.OnClickListener, RvResCourseAdapter.InterfaceC21012f {

    /* renamed from: C0 */
    public static final int f76584C0 = 1;

    /* renamed from: P0 */
    public static final int f76585P0 = 2;

    /* renamed from: V0 */
    public static final int f76586V0 = 1;

    /* renamed from: W0 */
    public static final int f76587W0 = 36968;

    /* renamed from: X0 */
    public static final int f76588X0 = 36969;

    /* renamed from: Y0 */
    public static final int f76589Y0 = 36976;

    /* renamed from: Z0 */
    public static final int f76590Z0 = 36977;

    /* renamed from: a1 */
    public static List<Resource> f76591a1 = new ArrayList();

    /* renamed from: b1 */
    public static final int f76592b1 = 26928;

    /* renamed from: c1 */
    public static final int f76593c1 = 26929;

    /* renamed from: d1 */
    public static final String f76594d1 = "sp_create_course";

    /* renamed from: e1 */
    public static final String f76595e1 = "sp_show_self_select";

    /* renamed from: A */
    public TextView f76596A;

    /* renamed from: C */
    public int f76598C;

    /* renamed from: D */
    public int f76599D;

    /* renamed from: E */
    public int f76600E;

    /* renamed from: F */
    public EndCourseListFooter f76601F;

    /* renamed from: I */
    public ListFooter f76604I;

    /* renamed from: J */
    public int f76605J;

    /* renamed from: L */
    public StudentNumberVerify f76607L;

    /* renamed from: W */
    public boolean f76618W;

    /* renamed from: Y */
    public Resource f76620Y;

    /* renamed from: e */
    public CToolbar f76625e;

    /* renamed from: f */
    public SwipeRecyclerView f76626f;

    /* renamed from: g */
    public View f76627g;

    /* renamed from: h */
    public View f76628h;

    /* renamed from: i */
    public View f76629i;

    /* renamed from: j */
    public TextView f76630j;

    /* renamed from: k */
    public ImageView f76631k;

    /* renamed from: l */
    public View f76632l;

    /* renamed from: m */
    public TextView f76633m;

    /* renamed from: n */
    public TextView f76634n;

    /* renamed from: o */
    public TextView f76635o;

    /* renamed from: p */
    public View f76636p;

    /* renamed from: q */
    public TextView f76637q;

    /* renamed from: r */
    public TextView f76638r;

    /* renamed from: s */
    public TextView f76639s;

    /* renamed from: t */
    public TextView f76640t;

    /* renamed from: w */
    public RvResCourseAdapter f76643w;

    /* renamed from: x */
    public C37768e f76644x;

    /* renamed from: y */
    public StiffSearchBar f76645y;

    /* renamed from: z */
    public Resource f76646z;

    /* renamed from: u */
    public C21234p f76641u = new C21234p();

    /* renamed from: v */
    public List<Resource> f76642v = new ArrayList();

    /* renamed from: B */
    public boolean f76597B = false;

    /* renamed from: G */
    public boolean f76602G = false;

    /* renamed from: H */
    public int f76603H = -1;

    /* renamed from: K */
    public String f76606K = "show_course_tips";

    /* renamed from: M */
    public boolean f76608M = false;

    /* renamed from: N */
    public CToolbar.InterfaceC8173c f76609N = new C20879z();

    /* renamed from: O */
    public C3185a.c f76610O = new C20853a0();

    /* renamed from: P */
    public InterfaceC37626h f76611P = new C20852a();

    /* renamed from: Q */
    public InterfaceC37623e f76612Q = new C20854b();

    /* renamed from: R */
    public Paint f76613R = new Paint();

    /* renamed from: S */
    public InterfaceC37621c f76614S = new C20856c();

    /* renamed from: T */
    public C21097f.h0 f76615T = new C20861h();

    /* renamed from: U */
    public boolean f76616U = false;

    /* renamed from: V */
    public C21097f.g0 f76617V = new C20862i();

    /* renamed from: X */
    public C21097f.i0 f76619X = new C20863j();

    /* renamed from: Z */
    public C21097f.c0 f76621Z = new C20869p();

    /* renamed from: a0 */
    public C21097f.d0 f76622a0 = new C20870q();

    /* renamed from: b0 */
    public C21093d.f f76623b0 = new C20871r();

    /* renamed from: c0 */
    public boolean f76624c0 = true;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResCourseFragment$a */
    public class C20852a implements InterfaceC37626h {
        public C20852a() {
        }

        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public void mo23860a(C37624f leftMenu, C37624f rightMenu, int position) {
            Resource resourceM82903q = ResCourseFragment.this.f76643w.m82903q(position);
            if (Objects.equals(resourceM82903q.getCataid(), "100000027")) {
                return;
            }
            if (resourceM82903q.getCataid() == "100000017") {
                ResCourseFragment resCourseFragment = ResCourseFragment.this;
                rightMenu.m154641a(resCourseFragment.m82434ca(resCourseFragment.getResources().getString(C8207R.string.common_Edit), ResCourseFragment.this.getResources().getColor(C8207R.color.common_edit)));
                ResCourseFragment resCourseFragment2 = ResCourseFragment.this;
                rightMenu.m154641a(resCourseFragment2.m82434ca(resCourseFragment2.getResources().getString(C25727R.string.common_delete), ResCourseFragment.this.getResources().getColor(C8207R.color.common_delete)));
                return;
            }
            if (resourceM82903q.getTopsign() == 0) {
                ResCourseFragment resCourseFragment3 = ResCourseFragment.this;
                rightMenu.m154641a(resCourseFragment3.m82434ca(resCourseFragment3.getResources().getString(C8207R.string.common_stick), ResCourseFragment.this.getResources().getColor(C8207R.color.common_stick)));
            } else {
                ResCourseFragment resCourseFragment4 = ResCourseFragment.this;
                rightMenu.m154641a(resCourseFragment4.m82434ca(resCourseFragment4.getResources().getString(C8207R.string.common_cancel_stick), ResCourseFragment.this.getResources().getColor(C8207R.color.common_stick)));
            }
            ResCourseFragment resCourseFragment5 = ResCourseFragment.this;
            rightMenu.m154641a(resCourseFragment5.m82434ca(resCourseFragment5.getResources().getString(C8207R.string.common_move), ResCourseFragment.this.getResources().getColor(C8207R.color.common_move)));
            ResCourseFragment resCourseFragment6 = ResCourseFragment.this;
            rightMenu.m154641a(resCourseFragment6.m82434ca(resCourseFragment6.getResources().getString(C25727R.string.common_delete), ResCourseFragment.this.getResources().getColor(C8207R.color.common_delete)));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResCourseFragment$a0 */
    public class C20853a0 implements C3185a.c {
        public C20853a0() {
        }

        @Override // p065ce.C3185a.c
        /* renamed from: a */
        public void mo5480a(String item) {
            if (C26117w.m106852d(item, ResCourseFragment.this.getString(C8207R.string.create_folder))) {
                ResCourseFragment.this.m82455ra();
                return;
            }
            if (C26117w.m106852d(item, ResCourseFragment.this.getString(C8207R.string.create_course))) {
                ResCourseFragment.this.m82475qa();
                return;
            }
            if (C26117w.m106852d(item, ResCourseFragment.this.getString(C8207R.string.common_batch_edit))) {
                ResCourseFragment.this.m82431X9(null);
            } else if (C26117w.m106852d(item, ResCourseFragment.this.getString(C8207R.string.optional_course))) {
                ResCourseFragment.this.m82396Ca();
            } else if (C26117w.m106852d(item, ResCourseFragment.this.getString(C8207R.string.import_course))) {
                ResCourseFragment.this.m82438ha();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResCourseFragment$b */
    public class C20854b implements InterfaceC37623e {
        public C20854b() {
        }

        @Override // m30.InterfaceC37623e
        /* renamed from: a7 */
        public void mo23861a7(C37625g menuBridge, int position) {
            Resource resourceM82903q = ResCourseFragment.this.f76643w.m82903q(position);
            int iM154651c = menuBridge.m154651c();
            if (resourceM82903q.getCataid() == "100000017") {
                if (iM154651c == 0) {
                    ResCourseFragment.this.m82477va(resourceM82903q);
                } else if (iM154651c == 1) {
                    ResCourseFragment.this.m82476ua(resourceM82903q);
                }
            } else if (iM154651c == 0) {
                ResCourseFragment.this.m82479xa(resourceM82903q);
            } else if (iM154651c == 1) {
                ResCourseFragment.this.m82478wa(resourceM82903q);
            } else if (iM154651c == 2) {
                ResCourseFragment.this.m82457sa(resourceM82903q);
            }
            ResCourseFragment.this.f76626f.m131421s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ResCourseFragment$b0 */
    public class C20855b0 extends ClickableSpan {
        public C20855b0() {
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            ds2.setColor(Color.parseColor("#FF0099ff"));
            ds2.setUnderlineText(false);
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            C6934g.m25647g().m25674q(ResCourseFragment.this.getActivity(), "", 2, C40492a.m164673J1());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResCourseFragment$c */
    public class C20856c implements InterfaceC37621c {
        public C20856c() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View view, int position) {
            Resource resource;
            Course course;
            if (!CommonUtils.isFastClick() && (resource = (Resource) ResCourseFragment.this.f76642v.get(position)) != null) {
                if (ResCourseFragment.this.f76598C == 26928) {
                    if (C26117w.m106852d(resource.getCataid(), "100000017")) {
                        if (ResCourseFragment.this.f76599D != 1) {
                            ResCourseFragment.this.m82394Ba(resource);
                            MobclickAgent.onEvent(ResCourseFragment.this.getContext(), "openFolder");
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putParcelable("resource", resource);
                        bundle.putInt("mode", 26928);
                        bundle.putInt("from", 1);
                        Intent intent = new Intent(ResCourseFragment.this.getActivity(), (Class<?>) ResCourseFragment.class);
                        intent.putExtras(bundle);
                        C37442g.m153804b(ResCourseFragment.this.getContext(), intent);
                        return;
                    }
                    ResCourseFragment.this.f76641u.m83857i(ResCourseFragment.this.getContext(), ResCourseFragment.this, resource);
                    return;
                }
                if (ResCourseFragment.this.f76598C == 26929) {
                    if (C26117w.m106852d(resource.getCataid(), "100000017")) {
                        ResCourseFragment.this.m82394Ba(resource);
                        return;
                    }
                    Object contents = resource.getContents();
                    if (contents instanceof Course) {
                        course = (Course) contents;
                    } else if (contents instanceof Clazz) {
                        course = ((Clazz) contents).course;
                    } else {
                        course = null;
                    }
                    CourseChapterSelectorActivity.m49263l5(ResCourseFragment.this, course, 36976);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ResCourseFragment$d */
    public class ViewOnClickListenerC20857d implements View.OnClickListener {
        public ViewOnClickListenerC20857d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ResCourseFragment.this.m82432Y9();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ResCourseFragment$e */
    public class C20858e extends ClickableSpan {
        public C20858e() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            ResCourseFragment.this.m82475qa();
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResCourseFragment$f */
    public class C20859f implements Observer<C32518b<Result>> {
        public C20859f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                return;
            }
            if (apiResponse.m132376g()) {
                ResCourseFragment.this.m82473ea(apiResponse.f125855c);
            } else {
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResCourseFragment$g */
    public class C20860g extends AbstractC33340c<Result> {
        public C20860g() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return ResCourseFragment.this.m82398Da(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResCourseFragment$h */
    public class C20861h implements C21097f.h0 {
        public C20861h() {
        }

        @Override // com.chaoxing.mobile.resource.C21097f.h0
        /* renamed from: a */
        public void mo45378a(boolean isOpen) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            if (ResCourseFragment.this.isAdded()) {
                ResCourseFragment.this.f76597B = isOpen;
                C22775j0.m91370i(ResCourseFragment.this.getContext(), "sp_show_self_select_" + AccountManager.m97946E().m97969F().getPuid(), Boolean.valueOf(ResCourseFragment.this.f76597B));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResCourseFragment$i */
    public class C20862i implements C21097f.g0 {
        public C20862i() {
        }

        @Override // com.chaoxing.mobile.resource.C21097f.g0
        /* renamed from: a */
        public void mo26204a(List<Resource> courseList) {
            if (!ResCourseFragment.this.isAdded() || ResCourseFragment.this.f76627g == null) {
                return;
            }
            ResCourseFragment.this.m82480ya(C21097f.m83252H().m83264C());
            if (ResCourseFragment.this.f76616U) {
                return;
            }
            ResCourseFragment.this.m82448na();
        }

        @Override // com.chaoxing.mobile.resource.C21097f.g0
        public void onStart() {
            if (ResCourseFragment.this.isAdded()) {
                View unused = ResCourseFragment.this.f76627g;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResCourseFragment$j */
    public class C20863j implements C21097f.i0 {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.ResCourseFragment$j$a */
        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                ResCourseFragment.this.m82448na();
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C20863j() {
        }

        @Override // com.chaoxing.mobile.resource.C21097f.i0
        /* renamed from: a */
        public void mo45379a(List<Resource> courseList, String message, Result result) {
            ResCourseFragment.this.f76618W = false;
            if (!ResCourseFragment.this.isAdded() || ResCourseFragment.this.f76627g == null) {
                return;
            }
            ResCourseFragment.this.m82419Oa(result);
            ResCourseFragment.this.f76627g.setVisibility(8);
            ResCourseFragment.this.m82480ya(courseList);
            ResCourseFragment.this.f76616U = true;
        }

        @Override // com.chaoxing.mobile.resource.C21097f.i0
        /* renamed from: b */
        public void mo45380b(String message) {
            ResCourseFragment.this.f76618W = false;
            if (!ResCourseFragment.this.isAdded() || ResCourseFragment.this.f76627g == null) {
                return;
            }
            ResCourseFragment.this.f76627g.setVisibility(8);
            if (ResCourseFragment.this.f76642v.isEmpty()) {
                ResCourseFragment.this.f76628h.setOnClickListener(new a());
                ResCourseFragment.this.f76628h.setVisibility(0);
            }
        }

        @Override // com.chaoxing.mobile.resource.C21097f.i0
        public void onStart() {
            if (!ResCourseFragment.this.isAdded() || ResCourseFragment.this.f76627g == null) {
                return;
            }
            ResCourseFragment.this.f76618W = true;
            ResCourseFragment.this.f76628h.setVisibility(8);
            if (ResCourseFragment.this.f76642v.isEmpty()) {
                ResCourseFragment.this.f76627g.setVisibility(0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResCourseFragment$k */
    public class C20864k implements Observer<C32518b<Result>> {
        public C20864k() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                return;
            }
            if (apiResponse.m132376g()) {
                ResCourseFragment.this.m82436fa(apiResponse.f125855c);
            } else {
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResCourseFragment$l */
    public class C20865l implements C21093d.g {
        public C20865l() {
        }

        @Override // com.chaoxing.mobile.resource.C21093d.g
        /* renamed from: a */
        public void mo45381a(Resource course, Result result) {
            if (ResCourseFragment.this.isAdded()) {
                ResCourseFragment.this.f76627g.setVisibility(8);
                if (result.getStatus() == 1) {
                    ResCourseFragment.this.m82444la();
                } else {
                    C6518a.m23606k(ResCourseFragment.this.getActivity(), result.getMessage()).m23623s();
                }
            }
        }

        @Override // com.chaoxing.mobile.resource.C21093d.g
        public void onStart() {
            ResCourseFragment.this.f76627g.setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResCourseFragment$m */
    public class DialogInterfaceOnClickListenerC20866m implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC20866m() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResCourseFragment$n */
    public class DialogInterfaceOnClickListenerC20867n implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f76663a;

        public DialogInterfaceOnClickListenerC20867n(final Resource val$resource) {
            this.f76663a = val$resource;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            ResCourseFragment.this.m82457sa(this.f76663a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResCourseFragment$o */
    public class C20868o implements C21097f.j0 {
        public C20868o() {
        }

        @Override // com.chaoxing.mobile.resource.C21097f.j0
        /* renamed from: a */
        public void mo45382a(Resource item, Result result) throws InterruptedException {
            if (ResCourseFragment.this.isAdded()) {
                if (result.getStatus() == 1) {
                    C37768e.m155323q(ResCourseFragment.this.getActivity()).m155327j(AccountManager.m97946E().m97969F().getUid(), item.getCataid(), item.getKey(), item.getPersonId());
                    C21097f.m83252H().m83302y(item);
                    String message = result.getMessage();
                    Object contents = item.getContents();
                    if (contents instanceof Course) {
                        message = ((Course) contents).roletype == 0 ? ResCourseFragment.this.getResources().getString(C8207R.string.delete_user_in_course_team_success) : ResCourseFragment.this.getResources().getString(C8207R.string.show_delete_course_in_end);
                    } else if (contents instanceof Clazz) {
                        message = ResCourseFragment.this.getString(C8207R.string.resource_delete_success);
                    }
                    C6518a.m23606k(ResCourseFragment.this.getActivity(), message).m23623s();
                } else {
                    ResCourseFragment.this.f76625e.getRightAction().setEnabled(true);
                    ResCourseFragment.this.f76627g.setVisibility(8);
                    result.getMessage();
                    C6518a.m23606k(ResCourseFragment.this.getActivity(), "操作失败").m23623s();
                }
                ResCourseFragment.this.m82452pa();
            }
        }

        @Override // com.chaoxing.mobile.resource.C21097f.j0
        /* renamed from: b */
        public void mo45383b(Resource item) {
            ResCourseFragment.this.f76625e.getRightAction().setEnabled(false);
            ResCourseFragment.this.f76627g.setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResCourseFragment$p */
    public class C20869p implements C21097f.c0 {
        public C20869p() {
        }

        @Override // com.chaoxing.mobile.resource.C21097f.c0
        /* renamed from: a */
        public List<Resource> mo45385a() {
            ArrayList arrayList = new ArrayList();
            arrayList.add(ResCourseFragment.this.f76620Y);
            return arrayList;
        }

        @Override // com.chaoxing.mobile.resource.C21097f.c0
        /* renamed from: b */
        public Resource mo45386b() {
            return C21097f.m83251B(ResCourseFragment.this.f76646z);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResCourseFragment$q */
    public class C20870q implements C21097f.d0 {
        public C20870q() {
        }

        @Override // com.chaoxing.mobile.resource.C21097f.d0
        /* renamed from: a */
        public void mo45387a(Resource folder, List<Resource> movedList) {
            ResCourseFragment.this.f76642v.clear();
            ResCourseFragment.this.f76643w.notifyDataSetChanged();
        }

        @Override // com.chaoxing.mobile.resource.C21097f.d0
        /* renamed from: c */
        public void mo45389c() {
            ResCourseFragment.this.f76642v.clear();
            ResCourseFragment.this.f76643w.notifyDataSetChanged();
        }

        @Override // com.chaoxing.mobile.resource.C21097f.d0
        /* renamed from: e */
        public void mo45391e(List<Resource> deleteList) {
            ResCourseFragment.this.f76642v.clear();
            ResCourseFragment.this.f76643w.notifyDataSetChanged();
        }

        @Override // com.chaoxing.mobile.resource.C21097f.d0
        /* renamed from: b */
        public void mo45388b(Resource item) {
            WebViewerUtil.m93623c().m93628g();
            for (Resource resource : ResCourseFragment.this.f76642v) {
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
            Iterator it2 = ResCourseFragment.this.f76642v.iterator();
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
            ResCourseFragment.this.f76643w.notifyDataSetChanged();
            ResCourseFragment.this.f76625e.getRightAction().setEnabled(true);
            ResCourseFragment.this.f76627g.setVisibility(8);
        }

        @Override // com.chaoxing.mobile.resource.C21097f.d0
        /* renamed from: d */
        public void mo45390d(Resource folder, Resource item) {
            Resource next;
            WebViewerUtil.m93623c().m93628g();
            Resource resourceM83251B = C21097f.m83251B(ResCourseFragment.this.f76646z);
            Resource resourceM83303z = C21097f.m83252H().m83303z(resourceM83251B, item.getCataid(), item.getKey());
            if (resourceM83303z != null) {
                Iterator<Resource> it = resourceM83303z.getParent().getSubResource().iterator();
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
                if (next == null) {
                    return;
                }
                next.setCfid(C21081a0.m83141a(folder).getCfid());
                Resource resourceM83303z2 = C21097f.m83252H().m83303z(resourceM83251B, folder.getCataid(), folder.getKey());
                if (resourceM83303z2 != null) {
                    next.setParent(resourceM83303z2);
                    List<Resource> subResource = resourceM83303z2.getSubResource();
                    int i11 = 0;
                    if (subResource.isEmpty()) {
                        resourceM83303z2.getSubResource().add(0, next);
                    } else {
                        while (true) {
                            if (i11 >= subResource.size()) {
                                break;
                            }
                            if (!C26117w.m106852d(subResource.get(i11).getCataid(), "100000017")) {
                                resourceM83303z2.getSubResource().add(i11, next);
                                break;
                            }
                            i11++;
                        }
                    }
                }
                Resource resourceM83303z3 = C21097f.m83252H().m83303z(resourceM83251B, ResCourseFragment.this.f76646z.getCataid(), ResCourseFragment.this.f76646z.getKey());
                if (resourceM83303z3 != null) {
                    resourceM83251B = resourceM83303z3;
                }
                ResCourseFragment.this.m82394Ba(resourceM83251B);
            }
        }

        @Override // com.chaoxing.mobile.resource.C21097f.d0
        /* renamed from: f */
        public void mo45392f(Resource folder, List<Resource> movedList) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResCourseFragment$r */
    public class C20871r implements C21093d.f {
        public C20871r() {
        }

        @Override // com.chaoxing.mobile.resource.C21093d.f
        /* renamed from: a */
        public void mo45394a() {
            if (ResCourseFragment.this.isAdded() && !ResCourseFragment.this.f76618W) {
                ResCourseFragment.this.m82444la();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResCourseFragment$s */
    public class C20872s extends C2815a<ArrayList<Resource>> {
        public C20872s() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResCourseFragment$t */
    public class C20873t extends AbstractC33340c<Result> {
        public C20873t() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return ResCourseFragment.this.m82400Ea(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResCourseFragment$u */
    public class C20874u implements InterfaceC37622d {
        public C20874u() {
        }

        @Override // m30.InterfaceC37622d
        /* renamed from: m */
        public void mo23858m(View view, int position) {
            Resource resource = (Resource) ResCourseFragment.this.f76642v.get(position);
            if (C26117w.m106852d("100000027", resource.getCataid()) || ResCourseFragment.this.f76598C == 26929) {
                return;
            }
            ResCourseFragment.this.m82431X9(resource);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ResCourseFragment$v */
    public class ViewOnClickListenerC20875v implements View.OnClickListener {
        public ViewOnClickListenerC20875v() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ResCourseFragment.this.m82466za();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResCourseFragment$w */
    public class C20876w extends RecyclerView.OnScrollListener {
        public C20876w() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            super.onScrollStateChanged(recyclerView, newState);
            ResCourseFragment.this.m82452pa();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ResCourseFragment$x */
    public class C20877x extends ClickableSpan {
        public C20877x() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            ResCourseFragment.this.m82475qa();
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            ds2.setColor(-16737793);
            ds2.setUnderlineText(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ResCourseFragment$y */
    public class C20878y extends ClickableSpan {
        public C20878y() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            ResCourseFragment.this.m82429U9();
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResCourseFragment$z */
    public class C20879z implements CToolbar.InterfaceC8173c {
        public C20879z() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == ResCourseFragment.this.f76625e.getLeftAction()) {
                ResCourseFragment.this.getActivity().onBackPressed();
            } else if (view == ResCourseFragment.this.f76625e.getRightAction()) {
                ResCourseFragment.this.m82467Ja();
            }
        }
    }

    /* renamed from: Aa */
    private void m82392Aa() {
        startActivity(new Intent(getContext(), (Class<?>) CourseIntegrityTipsActivity.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Da */
    public Result m82398Da(String rawData) {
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
                    ArrayList arrayList = (ArrayList) C41243d.m166798a().m107936s(jSONObject.optJSONArray("channelList").toString(), new C20872s().m2969g());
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

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ea */
    public Result m82400Ea(String rawData) {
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

    /* renamed from: Fa */
    private void m82402Fa() {
        Resource resource;
        ArrayList arrayList = new ArrayList();
        if (this.f76603H == 1) {
            arrayList.add(getString(C8207R.string.create_course));
        }
        if (this.f76597B && ((resource = this.f76646z) == null || C21081a0.m83141a(resource).getCfid() == -1)) {
            arrayList.add(getString(C8207R.string.optional_course));
        }
        Resource resource2 = this.f76646z;
        if (resource2 == null || C21081a0.m83141a(resource2).getCfid() == -1) {
            arrayList.add(getString(C8207R.string.import_course));
        }
        CToolbar cToolbar = this.f76625e;
        cToolbar.m31338d(cToolbar.getRightAction(), arrayList, this.f76610O);
    }

    /* renamed from: Ga */
    private void m82404Ga() {
        Resource resource = this.f76646z;
        if (resource == null || resource.getParent() != null || (this.f76646z.getSubResource() != null && this.f76646z.getSubResource().size() + f76591a1.size() != 0)) {
            this.f76632l.setVisibility(8);
            this.f76636p.setVisibility(8);
        } else if (C26117w.m106852d(AccountManager.m97946E().m97969F().getFid(), "0")) {
            m82421Pa();
        } else if (C26117w.m106852d(AccountManager.m97946E().m97969F().getRoleid(), "1")) {
            m82425Ra();
        } else {
            m82423Qa();
        }
    }

    /* renamed from: Ha */
    private void m82406Ha() {
        if (this.f76598C != 26928 || this.f76646z.getParent() != null) {
            this.f76629i.setVisibility(8);
        } else if (this.f76642v.isEmpty() || !m82437ga()) {
            this.f76629i.setVisibility(8);
        } else {
            this.f76629i.setVisibility(8);
        }
    }

    /* renamed from: Ia */
    private void m82408Ia() {
        Resource resource = this.f76646z;
        if (resource == null || resource.getParent() == null) {
            if (this.f76598C == 26928) {
                this.f76625e.getTitleView().setText(getString(C8207R.string.mine_courselist_title));
                this.f76625e.getRightAction().setVisibility(0);
                return;
            } else {
                this.f76625e.getTitleView().setText(getString(C8207R.string.mine_teach_title));
                this.f76625e.getRightAction().setVisibility(8);
                return;
            }
        }
        this.f76625e.getTitleView().setText(C21081a0.m83141a(this.f76646z).getFolderName());
        if (this.f76598C != 26928) {
            this.f76625e.getRightAction().setVisibility(8);
        } else if (this.f76597B || this.f76603H == 1) {
            this.f76625e.getRightAction().setVisibility(0);
        } else {
            this.f76625e.getRightAction().setVisibility(8);
        }
    }

    /* renamed from: Ka */
    private void m82411Ka() {
        try {
            String string = getString(C8207R.string.no_course_tip1);
            String string2 = getString(C8207R.string.no_course_tip3);
            int iIndexOf = string.indexOf(string2);
            SpannableString spannableString = new SpannableString(string);
            spannableString.setSpan(new ForegroundColorSpan(-16737793), iIndexOf, string2.length() + iIndexOf, 33);
            spannableString.setSpan(new C20878y(), iIndexOf, string2.length() + iIndexOf, 33);
            this.f76634n.setMovementMethod(LinkMovementMethod.getInstance());
            this.f76634n.setText(spannableString);
            this.f76634n.setHighlightColor(getResources().getColor(R.color.transparent));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: La */
    private void m82413La() {
        String string = getString(C8207R.string.create_course_tip1);
        String string2 = getString(C8207R.string.create_course_tip2);
        SpannableString spannableString = new SpannableString(string + string2);
        spannableString.setSpan(new ForegroundColorSpan(-16737793), string.length(), string.length() + string2.length(), 33);
        spannableString.setSpan(new C20877x(), string.length(), string.length() + string2.length(), 18);
        this.f76635o.setMovementMethod(LinkMovementMethod.getInstance());
        this.f76635o.setText(spannableString);
    }

    /* renamed from: Ma */
    private void m82415Ma() {
        String string = getString(C8207R.string.create_no_unit_course_tip1);
        String string2 = getString(C8207R.string.create_no_unit_course_tip2);
        int iIndexOf = string.indexOf(string2);
        SpannableString spannableString = new SpannableString(string);
        spannableString.setSpan(new ForegroundColorSpan(-16737793), iIndexOf, string2.length() + iIndexOf, 33);
        spannableString.setSpan(new C20858e(), iIndexOf, string2.length() + iIndexOf, 18);
        this.f76635o.setMovementMethod(LinkMovementMethod.getInstance());
        this.f76635o.setText(spannableString);
    }

    /* renamed from: Na */
    private void m82417Na(final Resource resource, Object object, String message) {
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.m24858C(message);
        String string = getString(C8207R.string.comment_delete);
        if ((object instanceof Course) && ((Course) object).roletype == 0) {
            string = "退出";
        }
        customerDialog.m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC20866m());
        customerDialog.m24869N(string, new DialogInterfaceOnClickListenerC20867n(resource));
        customerDialog.show();
    }

    /* renamed from: Pa */
    private void m82421Pa() {
        StudentNumberVerify studentNumberVerify = this.f76607L;
        if (studentNumberVerify == null || studentNumberVerify.getType() != 2) {
            this.f76632l.setVisibility(0);
            this.f76634n.setVisibility(0);
            this.f76636p.setVisibility(0);
            m82415Ma();
            m82411Ka();
            return;
        }
        this.f76636p.setVisibility(0);
        this.f76632l.setVisibility(8);
        this.f76637q.setText(getResources().getString(C8207R.string.student_no_number1));
        this.f76638r.setText(getResources().getString(C8207R.string.student_number) + this.f76607L.getUname());
        this.f76639s.setText(getResources().getString(C8207R.string.student_school) + this.f76607L.getSchoolname());
        this.f76640t.setVisibility(0);
        this.f76640t.setText(getResources().getString(C8207R.string.common_modify));
        this.f76640t.setOnClickListener(new ViewOnClickListenerC20857d());
    }

    /* renamed from: Qa */
    private void m82423Qa() {
        this.f76636p.setVisibility(0);
        this.f76632l.setVisibility(8);
        if (this.f76607L == null) {
            this.f76633m.setText(getResources().getString(C8207R.string.course_student_number_vertify));
            return;
        }
        this.f76637q.setText(getResources().getString(C8207R.string.student_no_number));
        this.f76638r.setText(getResources().getString(C8207R.string.student_number) + this.f76607L.getUname());
        this.f76639s.setText(getResources().getString(C8207R.string.student_school) + this.f76607L.getSchoolname());
        this.f76640t.setVisibility(8);
    }

    /* renamed from: Ra */
    private void m82425Ra() {
        this.f76632l.setVisibility(0);
        this.f76634n.setVisibility(8);
        this.f76636p.setVisibility(8);
        if (this.f76603H == 1) {
            this.f76635o.setVisibility(0);
            this.f76633m.setVisibility(8);
            m82413La();
        } else {
            this.f76633m.setVisibility(0);
            this.f76635o.setVisibility(8);
            this.f76633m.setText(getResources().getString(C8207R.string.no_create_course_authority));
        }
    }

    /* renamed from: Sa */
    private void m82427Sa() {
        this.f76626f.smoothScrollToPosition(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U9 */
    public void m82429U9() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m87229r3());
        webViewerParams.setUseClientTool(1);
        Intent intent = new Intent(getActivity(), (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: W9 */
    private void m82430W9() {
        Intent intent = new Intent(getActivity(), (Class<?>) ResCourseSearchActivity.class);
        intent.putExtra("mode", this.f76598C);
        intent.putExtra("filterCourse", this.f76608M);
        if (this.f76598C == 26929) {
            startActivityForResult(intent, 36976);
        } else {
            startActivity(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X9 */
    public void m82431X9(Resource item) {
        Intent intent = new Intent(getActivity(), (Class<?>) CourseListEditorActivity.class);
        intent.putExtra("operation", 0);
        intent.putExtra("folderKey", this.f76646z.getKey());
        if (item == null || item.getTopsign() == 0) {
            intent.putExtra("sortable", false);
        } else {
            intent.putExtra("sortable", true);
        }
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y9 */
    public void m82432Y9() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m87139l3());
        webViewerParams.setUseClientTool(1);
        Intent intent = new Intent(getActivity(), (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: Z9 */
    private void m82433Z9() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setTitle("");
        webViewerParams.setUrl(C21883s.m87214q3());
        webViewerParams.setUseClientTool(1);
        Intent intent = new Intent(getActivity(), (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ca */
    public C37627i m82434ca(String menu, int backgroundColor) {
        this.f76613R.setTextSize(C6514d.m23595d(getContext(), 16.0f));
        return new C37627i(getContext()).m154664m(backgroundColor).m154670s(menu).m154672u(-1).m154674w(16).m154677z((int) (((int) this.f76613R.measureText(menu)) + C6514d.m23592a(getContext(), 24.0f))).m154666o(-1);
    }

    /* renamed from: da */
    private SpannableString m82435da(String content, int start, int end) {
        SpannableString spannableString = new SpannableString(content);
        spannableString.setSpan(new C20855b0(), start, end, 33);
        return spannableString;
    }

    /* renamed from: ga */
    private boolean m82437ga() {
        Iterator<Resource> it = this.f76642v.iterator();
        while (it.hasNext()) {
            if (it.next().getContents() instanceof Clazz) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: ia */
    private boolean m82439ia() {
        return C21081a0.m83141a(this.f76646z).getCfid() == -1;
    }

    private void initView(View view) {
        CToolbar cToolbar = (CToolbar) view.findViewById(C8207R.id.toolbar);
        this.f76625e = cToolbar;
        cToolbar.setOnActionClickListener(this.f76609N);
        this.f76625e.getTitleView().setText(getString(C8207R.string.mine_courselist_title));
        View viewFindViewById = view.findViewById(C8207R.id.ll_tips);
        this.f76629i = viewFindViewById;
        viewFindViewById.setVisibility(8);
        TextView textView = (TextView) view.findViewById(C8207R.id.tv_course_tips);
        this.f76630j = textView;
        textView.setOnClickListener(this);
        ImageView imageView = (ImageView) view.findViewById(C8207R.id.iv_close);
        this.f76631k = imageView;
        imageView.setOnClickListener(this);
        this.f76625e.getRightAction().setActionIcon(this.f76625e.getIconPlus());
        this.f76625e.getRightAction().setVisibility(8);
        ListFooter listFooter = new ListFooter(getActivity());
        this.f76604I = listFooter;
        listFooter.setLoadEnable(false);
        this.f76604I.m107019e();
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) view.findViewById(C8207R.id.lv_course);
        this.f76626f = swipeRecyclerView;
        if (this.f76598C == 26928) {
            swipeRecyclerView.setSwipeItemMenuEnabled(true);
        } else {
            swipeRecyclerView.setSwipeItemMenuEnabled(false);
        }
        this.f76626f.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f76626f.setOnItemClickListener(this.f76614S);
        this.f76626f.setSwipeMenuCreator(this.f76611P);
        this.f76626f.setOnItemMenuClickListener(this.f76612Q);
        this.f76626f.setOnItemLongClickListener(new C20874u());
        StiffSearchBar stiffSearchBar = new StiffSearchBar(getActivity());
        this.f76645y = stiffSearchBar;
        if (this.f76600E == 1) {
            stiffSearchBar.setHint(getString(C8207R.string.search_course));
        } else {
            stiffSearchBar.setHint(getResources().getString(C8207R.string.chaoxing_finding));
        }
        this.f76645y.setOnClickListener(this);
        int i11 = this.f76605J;
        if (i11 != 0) {
            this.f76645y.setContentViewBackground(i11);
        }
        this.f76626f.m131410c(this.f76645y);
        EndCourseListFooter endCourseListFooter = new EndCourseListFooter(getActivity());
        this.f76601F = endCourseListFooter;
        endCourseListFooter.setIcon(C8207R.drawable.ic_course_end_class);
        this.f76601F.setLabel(getString(C8207R.string.already_delete_courses));
        this.f76601F.setOnClickListener(new ViewOnClickListenerC20875v());
        this.f76626f.m131409b(this.f76601F);
        this.f76626f.m131409b(this.f76604I);
        this.f76626f.addOnScrollListener(new C20876w());
        RvResCourseAdapter rvResCourseAdapter = new RvResCourseAdapter(getActivity(), this.f76642v);
        this.f76643w = rvResCourseAdapter;
        rvResCourseAdapter.m82894B(this);
        this.f76643w.m82896D(this.f76598C);
        if (this.f76598C == 26928) {
            this.f76643w.m82900H(true);
            if (this.f76599D == 1) {
                this.f76643w.m82899G(ResCourseAdapter.ShowMode.OTHER.ordinal());
            } else {
                this.f76643w.m82899G(ResCourseAdapter.ShowMode.NORMAL.ordinal());
            }
        } else {
            this.f76643w.m82899G(ResCourseAdapter.ShowMode.OTHER.ordinal());
        }
        this.f76626f.setAdapter(this.f76643w);
        View viewFindViewById2 = view.findViewById(C8207R.id.loading_transparent);
        this.f76627g = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        View viewFindViewById3 = view.findViewById(C8207R.id.reload);
        this.f76628h = viewFindViewById3;
        viewFindViewById3.setVisibility(8);
        View viewFindViewById4 = view.findViewById(C8207R.id.ll_teacher_tips);
        this.f76632l = viewFindViewById4;
        viewFindViewById4.setVisibility(8);
        TextView textView2 = (TextView) view.findViewById(C8207R.id.tv_no_course_tips);
        this.f76633m = textView2;
        textView2.setText(getResources().getString(C8207R.string.no_course_data));
        this.f76634n = (TextView) view.findViewById(C8207R.id.tv_bind_number);
        this.f76635o = (TextView) view.findViewById(C8207R.id.teacher_create_course);
        View viewFindViewById5 = view.findViewById(C8207R.id.ll_student_tips);
        this.f76636p = viewFindViewById5;
        viewFindViewById5.setVisibility(8);
        this.f76637q = (TextView) view.findViewById(C8207R.id.tv_tips1);
        this.f76639s = (TextView) view.findViewById(C8207R.id.tv_tips2);
        this.f76638r = (TextView) view.findViewById(C8207R.id.tv_tips3);
        this.f76640t = (TextView) view.findViewById(C8207R.id.tv_edit);
        if (getArguments().getInt("toolBar", 1) == 2) {
            this.f76625e.setVisibility(8);
        } else {
            this.f76625e.findViewById(C8207R.id.toolbar).setVisibility(0);
        }
        TextView textView3 = (TextView) view.findViewById(C8207R.id.tv_prompt_message);
        this.f76596A = textView3;
        textView3.setVisibility(8);
    }

    /* renamed from: j9 */
    public static void m82440j9() {
        f76591a1.clear();
    }

    /* renamed from: ja */
    private void m82441ja() {
        ((InterfaceC37478d) C32535s.m132429a().m135176k(new C20873t()).m135168c(C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154198y0(C21883s.m86986b0(C26104j.m106658d(new SimpleDateFormat(C37317b.f137893b).format(new Date()) + AccountManager.m97946E().m97969F().getPuid() + "ty^753@4';"), AccountManager.m97946E().m97969F().getPuid())).observe(this, new C20864k());
    }

    /* renamed from: oa */
    public static ResCourseFragment m82450oa() {
        return new ResCourseFragment();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: pa */
    public void m82452pa() {
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f76626f.getLayoutManager();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        this.f76626f.getFooterCount();
        this.f76626f.getHeaderCount();
        if (this.f76626f.getAdapter().getItemCount() - 1 <= iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition || iFindLastVisibleItemPosition == -1) {
            this.f76604I.m107015a();
        } else {
            this.f76604I.m107023i();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ra */
    public void m82455ra() {
        if (this.f76646z == null) {
            return;
        }
        Intent intent = new Intent(getActivity(), (Class<?>) CourseFolderCreatorActivity.class);
        intent.putExtra("operation", 0);
        startActivityForResult(intent, 36968);
    }

    /* renamed from: ta */
    private void m82459ta(Resource folder) {
        Intent intent = new Intent(getActivity(), (Class<?>) CourseFolderCreatorActivity.class);
        intent.putExtra("folderKey", folder.getKey());
        intent.putExtra("folderId", C21081a0.m83141a(folder).getCfid());
        intent.putExtra("folderName", C21081a0.m83141a(folder).getFolderName());
        intent.putExtra("operation", 1);
        startActivityForResult(intent, 36969);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: za */
    public void m82466za() {
        AlreadyEndClassActivity.m84056w5(this, this.f76598C, 0, 36977);
    }

    /* renamed from: Ja */
    public void m82467Ja() {
        Resource resource = this.f76646z;
        if (resource == null || C21081a0.m83141a(resource).getCfid() == -1) {
            m82402Fa();
            return;
        }
        int i11 = this.f76603H;
        if (i11 == 1 && this.f76597B) {
            m82402Fa();
            return;
        }
        if (i11 == 0 && this.f76597B) {
            m82396Ca();
        } else if (i11 != -1) {
            m82475qa();
        }
    }

    /* renamed from: aa */
    public final List<Resource> m82469aa(List<Resource> courses) {
        ArrayList arrayList = new ArrayList();
        for (Resource resource : courses) {
            Object contents = resource.getContents();
            if ((contents instanceof Course) && ((Course) contents).app != 1) {
                arrayList.add(resource);
            }
        }
        return arrayList;
    }

    /* renamed from: ba */
    public final List<Resource> m82471ba(List<Resource> courses) {
        ArrayList arrayList = new ArrayList();
        for (Resource resource : courses) {
            Object contents = resource.getContents();
            if (contents instanceof Course) {
                Course course = (Course) contents;
                if (!this.f76608M) {
                    arrayList.add(resource);
                } else if (!course.containsAppInfo(11) && course.roletype == 1) {
                    arrayList.add(resource);
                }
            }
        }
        return arrayList;
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        Resource resource = this.f76646z;
        return (resource == null || resource.getParent() == null || this.f76599D == 1) ? false : true;
    }

    /* renamed from: ka */
    public final void m82474ka() {
        if (this.f76598C != 26928) {
            return;
        }
        if (f76591a1 == null) {
            f76591a1 = new ArrayList();
        }
        List<Resource> list = f76591a1;
        if (list != null && list.isEmpty()) {
            ((InterfaceC37478d) C32535s.m132429a().m135176k(new C20860g()).m135168c(C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154084J1(C21883s.m87125k4()).observe(this, new C20859f());
        } else {
            this.f76642v.addAll(0, f76591a1);
            this.f76643w.notifyDataSetChanged();
            m82404Ga();
        }
    }

    @Override // p509d9.InterfaceC32467c
    public boolean onBackPressed() {
        Resource resource = this.f76646z;
        if (resource == null || resource.getParent() == null || this.f76599D == 1) {
            return false;
        }
        m82394Ba(this.f76646z.getParent());
        return true;
    }

    /* renamed from: qa */
    public void m82475qa() {
        Intent intent = new Intent(getActivity(), (Class<?>) CreateCourseActivity.class);
        Resource resource = this.f76646z;
        if (resource != null && resource.getParent() != null) {
            FolderInfo folderInfo = (FolderInfo) this.f76646z.getContents();
            intent.putExtra("mode", 30721);
            intent.putExtra("folderId", folderInfo.getCfid());
        }
        startActivity(intent);
    }

    /* renamed from: wa */
    public void m82478wa(Resource resource) {
        this.f76620Y = resource;
        C21097f.m83252H().m83282V(this.f76621Z);
        Intent intent = new Intent(getActivity(), (Class<?>) CourseListEditorActivity.class);
        intent.putExtra("operation", 1);
        intent.putExtra("moveMethod", 1);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ba */
    public void m82394Ba(Resource item) {
        m82404Ga();
        this.f76646z = item;
        this.f76642v.clear();
        if (this.f76598C == 26929) {
            ArrayList arrayList = new ArrayList();
            ArrayDeque arrayDeque = new ArrayDeque();
            arrayDeque.add(item);
            while (arrayDeque.size() != 0) {
                Resource resource = (Resource) arrayDeque.poll();
                if (resource.getSubResource() != null && !resource.getSubResource().isEmpty()) {
                    for (Resource resource2 : resource.getSubResource()) {
                        if (C26117w.m106852d(resource2.getCataid(), "100000017")) {
                            arrayDeque.add(resource2);
                        } else {
                            arrayList.add(resource2);
                        }
                    }
                }
            }
            this.f76642v.addAll(m82471ba(arrayList));
        } else {
            this.f76642v.addAll(item.getSubResource());
        }
        m82406Ha();
        this.f76643w.notifyDataSetChanged();
        m82408Ia();
        if (this.f76646z.getParent() == null) {
            if (this.f76598C == 26928) {
                this.f76642v.addAll(0, f76591a1);
            }
            if (this.f76602G) {
                this.f76601F.m82299e();
            } else {
                this.f76601F.m82295a();
            }
            if (!this.f76642v.isEmpty() || !this.f76618W) {
                this.f76645y.setVisibility(0);
                m82404Ga();
            } else {
                this.f76645y.setVisibility(0);
                m82404Ga();
            }
            this.f76596A.setVisibility(8);
            return;
        }
        this.f76601F.m82295a();
        if (this.f76642v.isEmpty()) {
            this.f76596A.setVisibility(0);
        } else {
            this.f76596A.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ca */
    public void m82396Ca() {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Oa */
    public void m82419Oa(Result result) {
        if (C26117w.m106865q(result.getRawData())) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(result.getRawData());
            int iOptInt = jSONObject.optInt("showEndCourse");
            this.f76603H = jSONObject.optInt("createcourse", 1);
            C22775j0.m91369h(getContext(), "sp_create_course_" + AccountManager.m97946E().m97969F().getPuid(), this.f76603H);
            if (getActivity() instanceof com.chaoxing.mobile.resource.p246ui.ResCourseActivity) {
                ((com.chaoxing.mobile.resource.p246ui.ResCourseActivity) getActivity()).m84770b5(this.f76603H);
            }
            this.f76625e.getRightAction().setVisibility(0);
            if (iOptInt == 1) {
                this.f76602G = true;
            } else {
                this.f76602G = false;
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: fa */
    public void m82436fa(Result data) {
        if (data.getStatus() == 1) {
            this.f76607L = (StudentNumberVerify) data.getData();
            m82404Ga();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ha */
    public void m82438ha() {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: la */
    public void m82444la() {
        C21097f.m83252H().m83269I(getActivity());
    }

    /* renamed from: ma */
    private void m82446ma() {
        C21097f.m83252H().m83281U(this.f76615T);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: na */
    public void m82448na() {
        C21097f.m83252H().m83271K(getActivity(), this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: sa */
    public void m82457sa(Resource item) {
        C21097f.m83252H().m83301x(getActivity(), this, item, new C20868o());
    }

    /* renamed from: V9 */
    public final boolean m82468V9(Resource resource) {
        if (C26117w.m106852d(resource.getCataid(), "100000017") && resource.getSubResource() != null && !resource.getSubResource().isEmpty()) {
            CustomerDialog customerDialog = new CustomerDialog(getActivity());
            customerDialog.m24858C("文件夹中存在课程不允许删除");
            customerDialog.m24867L(C8207R.string.f26861ok, null);
            customerDialog.show();
            return false;
        }
        return true;
    }

    @Override // com.chaoxing.mobile.resource.RvResCourseAdapter.InterfaceC21012f
    /* renamed from: c0 */
    public int mo82472c0(Resource item) {
        return C21093d.m83207h().m83212i(item);
    }

    /* renamed from: ea */
    public final void m82473ea(Result data) {
        List list;
        if (data.getStatus() == 1 && (list = (List) data.getData()) != null && !list.isEmpty()) {
            f76591a1.addAll(list);
            this.f76642v.addAll(0, f76591a1);
            this.f76643w.notifyDataSetChanged();
            m82404Ga();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        C21093d.m83207h().m83223t(this.f76623b0);
        this.f76597B = ((Boolean) C22775j0.m91366e(getContext(), "sp_show_self_select_" + AccountManager.m97946E().m97969F().getPuid(), Boolean.FALSE)).booleanValue();
        this.f76603H = C22775j0.m91364c(getContext(), "sp_create_course_" + AccountManager.m97946E().m97969F().getPuid(), -1);
        if (!this.f76597B) {
            m82446ma();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) throws InterruptedException {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 36968) {
            if (resultCode == -1) {
                WebViewerUtil.m93623c().m93628g();
                this.f76644x.m155326i(AccountManager.m97946E().m97969F().getUid());
                this.f76642v.clear();
                this.f76643w.notifyDataSetChanged();
                m82448na();
                return;
            }
            return;
        }
        if (requestCode == 36969) {
            if (resultCode == -1 && data != null) {
                WebViewerUtil.m93623c().m93628g();
                String stringExtra = data.getStringExtra("folderKey");
                String stringExtra2 = data.getStringExtra("folderName");
                Iterator<Resource> it = this.f76642v.iterator();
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
                this.f76643w.notifyDataSetChanged();
                for (Resource resource : this.f76646z.getSubResource()) {
                    if (C26117w.m106852d(resource.getCataid(), "100000017") && C26117w.m106852d(resource.getKey(), stringExtra)) {
                        FolderInfo folderInfo2 = (FolderInfo) resource.getContents();
                        folderInfo2.setFolderName(stringExtra2);
                        resource.setContent(C41243d.m166798a().m107913D(folderInfo2));
                        this.f76644x.m155339w(resource);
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
        if (requestCode == 36977 && resultCode == -1) {
            getActivity().setResult(-1, data);
            getActivity().finish();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        C21097f.m83252H().m83283W(this.f76617V);
        C21097f.m83252H().m83284X(this.f76619X);
        C21097f.m83252H().m83288k(this.f76622a0);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == this.f76645y.getId()) {
            m82430W9();
        } else if (id2 == C8207R.id.toolbar) {
            m82427Sa();
        } else if (id2 == C8207R.id.tv_course_tips) {
            m82392Aa();
        } else if (id2 == C8207R.id.iv_close) {
            C22775j0.m91370i(getContext(), AccountManager.m97946E().m97969F().getPuid() + this.f76606K, Boolean.FALSE);
            this.f76629i.setVisibility(8);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.activity_res_course, (ViewGroup) null);
        this.f76605J = getArguments().getInt("searchBarBackgroundColor");
        this.f76598C = getArguments().getInt("mode", 26928);
        this.f76600E = getArguments().getInt("openType", 0);
        this.f76599D = getArguments().getInt("from", 0);
        this.f76646z = (Resource) getArguments().getParcelable("resource");
        this.f76608M = getArguments().getBoolean("filterCourse", false);
        this.f76644x = new C37768e(getActivity());
        initView(viewInflate);
        if (AccountManager.m97946E().m98012c0()) {
            this.f76645y.setVisibility(8);
            this.f76625e.getRightAction().setVisibility(8);
        } else {
            m82441ja();
            m82474ka();
            m82444la();
        }
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        C21097f.m83252H().m83276P(this.f76617V);
        C21097f.m83252H().m83278R(this.f76619X);
        C21097f.m83252H().m83277Q(this.f76615T);
        C21097f.m83252H().m83279S(this.f76622a0);
        C21093d.m83207h().m83219p(this.f76623b0);
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        if (this.f76624c0) {
            this.f76624c0 = false;
        }
        if (!this.f76624c0) {
            C21093d.m83207h().m83214k(getActivity());
        }
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    /* renamed from: ua */
    public void m82476ua(final Resource resource) {
        String string;
        if (!m82468V9(resource)) {
            return;
        }
        Object contents = resource.getContents();
        if (C26117w.m106852d(resource.getCataid(), "100000017")) {
            m82417Na(resource, contents, getString(C8207R.string.delete_course_folder));
            return;
        }
        if (contents instanceof Course) {
            if (((Course) contents).roletype == 0) {
                string = "确认退出教师团队？";
            } else {
                string = getString(C8207R.string.delete_course);
            }
        } else if (contents instanceof Clazz) {
            if (((Clazz) contents).isretire == 0) {
                C6518a.m23606k(getActivity(), "教师不允许退课").m23623s();
                return;
            }
            string = getString(C8207R.string.comment__delete_message);
        } else {
            string = "真的要删除课程吗(>﹏<)";
        }
        m82417Na(resource, contents, string);
    }

    /* renamed from: va */
    public void m82477va(Resource resource) {
        if (C26117w.m106852d(resource.getCataid(), "100000017")) {
            m82459ta(resource);
        }
    }

    /* renamed from: xa */
    public void m82479xa(final Resource resource) {
        C21093d.m83207h().m83225x(getActivity(), resource, new C20865l());
    }

    /* renamed from: ya */
    public final void m82480ya(List<Resource> courseList) {
        Resource resourceM83267F = C21097f.m83252H().m83267F();
        Resource resource = this.f76646z;
        if (resource != null && C21081a0.m83141a(resource).getCfid() != C21081a0.m83141a(resourceM83267F).getCfid()) {
            Resource resourceM83303z = C21097f.m83252H().m83303z(resourceM83267F, this.f76646z.getCataid(), this.f76646z.getKey());
            if (resourceM83303z != null) {
                resourceM83267F = resourceM83303z;
            }
            m82394Ba(resourceM83267F);
            return;
        }
        m82394Ba(resourceM83267F);
    }

    @Override // com.chaoxing.mobile.resource.RvResCourseAdapter.InterfaceC21012f
    /* renamed from: b0 */
    public void mo82470b0(Resource resource) {
    }
}
