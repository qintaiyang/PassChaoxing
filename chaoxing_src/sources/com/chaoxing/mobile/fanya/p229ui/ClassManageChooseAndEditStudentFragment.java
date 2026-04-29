package com.chaoxing.mobile.fanya.p229ui;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.common.model.ClassStudentListData;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.LoadMoreFooter;
import com.chaoxing.mobile.course.bean.ClazzGroupPlan;
import com.chaoxing.mobile.fanya.C12275i;
import com.chaoxing.mobile.fanya.model.ClassManageGroup;
import com.chaoxing.mobile.fanya.model.ClassManageInfo;
import com.chaoxing.mobile.fanya.model.ClassManageStudent;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
import com.chaoxing.mobile.fanya.model.StudentIntegral;
import com.chaoxing.mobile.fanya.p229ui.ClassManageChooseAndEditStudentAdapter;
import com.chaoxing.mobile.fanya.persistence.C12314h;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.study.course.AbstractC22114a;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.mobile.widget.StiffSearchBar;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import de.C32518b;
import de.C32535s;
import ge.C33346i;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
import p1063wv.C41243d;
import p509d9.InterfaceC32467c;
import p678j9.C35109t;
import p746lm.InterfaceC37478d;
import p963tb.C40267b;
import p983ub.C40492a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ClassManageChooseAndEditStudentFragment extends BaseFragment implements InterfaceC32467c {

    /* renamed from: H */
    public static final String f42627H = "mode";

    /* renamed from: I */
    public static final int f42628I = 1;

    /* renamed from: J */
    public static final int f42629J = 1;

    /* renamed from: K */
    public static final int f42630K = 2;

    /* renamed from: L */
    public static final int f42631L = 3;

    /* renamed from: M */
    public static final int f42632M = 20;

    /* renamed from: N */
    public static final int f42633N = 65280;

    /* renamed from: O */
    public static final int f42634O = 65281;

    /* renamed from: A */
    public StiffSearchBar f42635A;

    /* renamed from: B */
    public int f42636B;

    /* renamed from: G */
    public String f42641G;

    /* renamed from: h */
    public CToolbar f42645h;

    /* renamed from: i */
    public SwipeRecyclerView f42646i;

    /* renamed from: j */
    public Clazz f42647j;

    /* renamed from: k */
    public Course f42648k;

    /* renamed from: l */
    public int f42649l;

    /* renamed from: m */
    public int f42650m;

    /* renamed from: n */
    public View f42651n;

    /* renamed from: o */
    public ClassManageChooseAndEditStudentAdapter f42652o;

    /* renamed from: p */
    public ClassManageGroup f42653p;

    /* renamed from: q */
    public TextView f42654q;

    /* renamed from: r */
    public LoadMoreFooter f42655r;

    /* renamed from: s */
    public View f42656s;

    /* renamed from: t */
    public TextView f42657t;

    /* renamed from: u */
    public TextView f42658u;

    /* renamed from: v */
    public ClassManageInfo f42659v;

    /* renamed from: w */
    public ClazzGroupPlan f42660w;

    /* renamed from: x */
    public boolean f42661x;

    /* renamed from: y */
    public View f42662y;

    /* renamed from: z */
    public String f42663z;

    /* renamed from: e */
    public List<ClassManageStudent> f42642e = new ArrayList();

    /* renamed from: f */
    public List<ClassManageGroup> f42643f = new ArrayList();

    /* renamed from: g */
    public List<ClassManageStudent> f42644g = new ArrayList();

    /* renamed from: C */
    public SwipeRecyclerView.InterfaceC32249g f42637C = new C12404k();

    /* renamed from: D */
    public ClassManageChooseAndEditStudentAdapter.InterfaceC12391g f42638D = new C12407n();

    /* renamed from: E */
    public CToolbar.InterfaceC8173c f42639E = new C12399f();

    /* renamed from: F */
    public boolean f42640F = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageChooseAndEditStudentFragment$a */
    public class C12394a extends AbstractC22114a<Result> {
        public C12394a(Fragment fragment, InterfaceC22118e callback) {
            super(fragment, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            Result result = new Result();
            result.setRawData(json);
            ClassManageChooseAndEditStudentFragment.this.m48031za(result);
            return result;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageChooseAndEditStudentFragment$b */
    public class C12395b implements Observer<C32518b<CourseBaseResponse>> {
        public C12395b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                ClassManageChooseAndEditStudentFragment.this.f42651n.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                ClassManageChooseAndEditStudentFragment.this.f42651n.setVisibility(8);
                ClassManageChooseAndEditStudentFragment.this.m47997ha(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                ClassManageChooseAndEditStudentFragment.this.f42651n.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageChooseAndEditStudentFragment$c */
    public class C12396c extends AbstractC22114a<CourseBaseResponse> {
        public C12396c(Fragment fragment, InterfaceC22118e callback) {
            super(fragment, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse mo25639c(String json) throws IOException {
            return (CourseBaseResponse) C41243d.m166798a().m107935r(json, CourseBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageChooseAndEditStudentFragment$d */
    public class ViewOnClickListenerC12397d implements View.OnClickListener {
        public ViewOnClickListenerC12397d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ClassManageChooseAndEditStudentFragment.this.m47963Ba();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageChooseAndEditStudentFragment$e */
    public class C12398e implements Observer<C35109t<DataModel<List<StudentIntegral>>>> {
        public C12398e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C35109t<DataModel<List<StudentIntegral>>> response) {
            List<StudentIntegral> data;
            if (response.isSuccessful() && (data = response.m139286g().getData()) != null && !data.isEmpty()) {
                ClassManageChooseAndEditStudentFragment.this.m47973Ha(data);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageChooseAndEditStudentFragment$f */
    public class C12399f implements CToolbar.InterfaceC8173c {
        public C12399f() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar cToolbar, View view) {
            if (view == ClassManageChooseAndEditStudentFragment.this.f42645h.getLeftAction()) {
                ClassManageChooseAndEditStudentFragment.this.m47987U9();
            } else if (view == ClassManageChooseAndEditStudentFragment.this.f42645h.getRightAction()) {
                ClassManageChooseAndEditStudentFragment.this.m48033Fa();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageChooseAndEditStudentFragment$g */
    public class C12400g implements Observer<C32518b<Result>> {
        public C12400g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                if (ClassManageChooseAndEditStudentFragment.this.f42650m < 1) {
                    ClassManageChooseAndEditStudentFragment.this.f42651n.setVisibility(0);
                } else {
                    ClassManageChooseAndEditStudentFragment.this.f42651n.setVisibility(8);
                }
                ClassManageChooseAndEditStudentFragment.this.f42662y.setVisibility(8);
                return;
            }
            if (apiResponse.m132376g()) {
                ClassManageChooseAndEditStudentFragment.this.f42640F = false;
                ClassManageChooseAndEditStudentFragment.this.f42651n.setVisibility(8);
                ClassManageChooseAndEditStudentFragment.this.m48003la(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                ClassManageChooseAndEditStudentFragment.this.f42640F = false;
                ClassManageChooseAndEditStudentFragment.this.f42651n.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageChooseAndEditStudentFragment$h */
    public class C12401h extends AbstractC22114a<Result> {
        public C12401h(Fragment fragment, InterfaceC22118e callback) {
            super(fragment, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            Result result = new Result();
            result.setRawData(json);
            ClassManageChooseAndEditStudentFragment.this.m48031za(result);
            return result;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageChooseAndEditStudentFragment$i */
    public class DialogInterfaceOnClickListenerC12402i implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC12402i() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ClassManageChooseAndEditStudentFragment.this.m48036ca();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageChooseAndEditStudentFragment$j */
    public class C12403j implements Observer<C32518b<CourseBaseResponse>> {
        public C12403j() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                ClassManageChooseAndEditStudentFragment.this.f42651n.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                ClassManageChooseAndEditStudentFragment.this.f42651n.setVisibility(8);
                ClassManageChooseAndEditStudentFragment.this.m48000ja(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                ClassManageChooseAndEditStudentFragment.this.f42651n.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageChooseAndEditStudentFragment$k */
    public class C12404k implements SwipeRecyclerView.InterfaceC32249g {
        public C12404k() {
        }

        @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32249g
        /* renamed from: b */
        public void mo26576b() {
            ClassManageChooseAndEditStudentFragment.this.f42655r.mo31684f();
            if (!ClassManageChooseAndEditStudentFragment.this.m48023va()) {
                ClassManageChooseAndEditStudentFragment.this.m48027xa(false);
            } else {
                ClassManageChooseAndEditStudentFragment classManageChooseAndEditStudentFragment = ClassManageChooseAndEditStudentFragment.this;
                classManageChooseAndEditStudentFragment.m48034W9(classManageChooseAndEditStudentFragment.f42641G);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageChooseAndEditStudentFragment$l */
    public class C12405l extends AbstractC22114a<CourseBaseResponse> {
        public C12405l(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
            super(context, owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse mo25639c(String json) throws IOException {
            return (CourseBaseResponse) C41243d.m166798a().m107935r(json, CourseBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageChooseAndEditStudentFragment$m */
    public class C12406m extends RecyclerView.OnScrollListener {
        public C12406m() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            ClassManageChooseAndEditStudentFragment.this.m47961Aa();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageChooseAndEditStudentFragment$n */
    public class C12407n implements ClassManageChooseAndEditStudentAdapter.InterfaceC12391g {
        public C12407n() {
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.ClassManageChooseAndEditStudentAdapter.InterfaceC12391g
        /* renamed from: a */
        public ClassManageInfo mo47718a() {
            return ClassManageChooseAndEditStudentFragment.this.f42659v;
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.ClassManageChooseAndEditStudentAdapter.InterfaceC12391g
        /* renamed from: i */
        public void mo47723i(ClassManageGroup group) {
            if (group == null) {
                return;
            }
            ClassManageChooseAndEditStudentFragment.this.m47968Ea(group);
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.ClassManageChooseAndEditStudentAdapter.InterfaceC12391g
        /* renamed from: j */
        public boolean mo47724j(ClassManageStudent student) {
            return ClassManageChooseAndEditStudentFragment.this.f42644g.contains(student);
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.ClassManageChooseAndEditStudentAdapter.InterfaceC12391g
        /* renamed from: g */
        public void mo47721g(ClassManageStudent student) {
            if (mo47724j(student)) {
                ClassManageChooseAndEditStudentFragment.this.f42644g.remove(student);
            } else {
                ClassManageChooseAndEditStudentFragment.this.f42644g.add(student);
            }
            ClassManageChooseAndEditStudentFragment.this.m47990Y9();
            ClassManageChooseAndEditStudentFragment.this.m47989X9();
            ClassManageChooseAndEditStudentFragment.this.f42652o.notifyDataSetChanged();
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.ClassManageChooseAndEditStudentAdapter.InterfaceC12391g
        /* renamed from: b */
        public void mo47719b(ClassManageStudent student) {
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.ClassManageChooseAndEditStudentAdapter.InterfaceC12391g
        /* renamed from: f */
        public void mo47720f(ClassManageGroup group) {
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.ClassManageChooseAndEditStudentAdapter.InterfaceC12391g
        /* renamed from: h */
        public void mo47722h(ClassManageStudent student, boolean checked) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageChooseAndEditStudentFragment$o */
    public class DialogInterfaceOnClickListenerC12408o implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ClassManageGroup f42678a;

        public DialogInterfaceOnClickListenerC12408o(final ClassManageGroup val$group) {
            this.f42678a = val$group;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ClassManageChooseAndEditStudentFragment.this.m47993da(this.f42678a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageChooseAndEditStudentFragment$p */
    public class C12409p implements Observer<C32518b<CourseBaseResponse>> {

        /* renamed from: a */
        public final /* synthetic */ ClassManageGroup f42680a;

        public C12409p(final ClassManageGroup val$group) {
            this.f42680a = val$group;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                ClassManageChooseAndEditStudentFragment.this.f42651n.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                ClassManageChooseAndEditStudentFragment.this.f42651n.setVisibility(8);
                ClassManageChooseAndEditStudentFragment.this.m48037ka(apiResponse.f125855c, this.f42680a);
            } else if (apiResponse.m132373d()) {
                ClassManageChooseAndEditStudentFragment.this.f42651n.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageChooseAndEditStudentFragment$q */
    public class C12410q extends AbstractC22114a<CourseBaseResponse> {
        public C12410q(Fragment fragment, InterfaceC22118e callback) {
            super(fragment, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse mo25639c(String json) throws IOException {
            return (CourseBaseResponse) C41243d.m166798a().m107935r(json, CourseBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageChooseAndEditStudentFragment$r */
    public class C12411r implements Observer<C32518b<Result>> {
        public C12411r() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                ClassManageChooseAndEditStudentFragment.this.f42651n.setVisibility(0);
                ClassManageChooseAndEditStudentFragment.this.f42662y.setVisibility(8);
            } else if (apiResponse.m132376g()) {
                ClassManageChooseAndEditStudentFragment.this.f42651n.setVisibility(8);
                ClassManageChooseAndEditStudentFragment.this.m47998ia(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                ClassManageChooseAndEditStudentFragment.this.f42651n.setVisibility(8);
                ClassManageChooseAndEditStudentFragment.this.f42662y.setVisibility(0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageChooseAndEditStudentFragment$s */
    public class C12412s extends AbstractC22114a<Result> {
        public C12412s(Fragment fragment, InterfaceC22118e callback) {
            super(fragment, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            Result result = new Result();
            result.setRawData(json);
            C12275i.m47384a().m47385b(result);
            return result;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageChooseAndEditStudentFragment$t */
    public class C12413t implements Observer<C32518b<Result>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f42685a;

        public C12413t(final boolean val$refresh) {
            this.f42685a = val$refresh;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                if (ClassManageChooseAndEditStudentFragment.this.f42650m >= 1 && !this.f42685a) {
                    ClassManageChooseAndEditStudentFragment.this.f42651n.setVisibility(8);
                } else {
                    ClassManageChooseAndEditStudentFragment.this.f42651n.setVisibility(0);
                }
                ClassManageChooseAndEditStudentFragment.this.f42662y.setVisibility(8);
                return;
            }
            if (apiResponse.m132376g()) {
                ClassManageChooseAndEditStudentFragment.this.f42651n.setVisibility(8);
                ClassManageChooseAndEditStudentFragment.this.m48003la(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                ClassManageChooseAndEditStudentFragment.this.f42651n.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageChooseAndEditStudentFragment$u */
    public class ViewOnClickListenerC12414u implements View.OnClickListener {
        public ViewOnClickListenerC12414u() {
        }

        public /* synthetic */ ViewOnClickListenerC12414u(ClassManageChooseAndEditStudentFragment classManageChooseAndEditStudentFragment, C12404k c12404k) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.tvDelete) {
                ClassManageChooseAndEditStudentFragment.this.m48032Da();
            } else if (id2 == C8207R.id.tvGroup) {
                ClassManageChooseAndEditStudentFragment.this.m48035aa();
            } else if (v11 == ClassManageChooseAndEditStudentFragment.this.f42635A) {
                ClassManageChooseAndEditStudentFragment.this.m47994ea();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: ba */
    private void m47992ba(ClassManageGroup group) {
        for (int i11 = 0; i11 < this.f42643f.size(); i11++) {
            if (this.f42643f.get(i11).getGroupId() == group.getGroupId()) {
                this.f42643f.remove(i11);
                return;
            }
        }
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Aa */
    public void m47961Aa() {
        if (this.f42655r.m31680b()) {
            return;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f42646i.getLayoutManager();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        if (this.f42652o.getItemCount() <= iFindLastVisibleItemPosition - linearLayoutManager.findFirstVisibleItemPosition() || iFindLastVisibleItemPosition <= 1) {
            this.f42655r.m31681c();
        } else {
            this.f42655r.m31683e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ba */
    public void m47963Ba() {
        this.f42644g.clear();
        m47989X9();
        m48025wa();
    }

    /* renamed from: Ca */
    private void m47965Ca() {
        this.f42644g.clear();
        m47989X9();
        m48027xa(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ea */
    public void m47968Ea(ClassManageGroup group) {
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.m24858C("确定解散该分组?");
        customerDialog.m24869N(getString(C8207R.string.comment_ok), new DialogInterfaceOnClickListenerC12408o(group)).m24864I(getString(C8207R.string.comment_cancle), null);
        customerDialog.show();
    }

    /* renamed from: Ia */
    private void m47975Ia(List<ClassManageStudent> list) {
        new C12314h().m47564b(this.f42648k.f23564id, this.f42647j.f23564id, list).observe(this, new C12398e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U9 */
    public void m47987U9() {
        if (this.f42661x) {
            getActivity().setResult(-1);
        } else {
            getActivity().setResult(0);
        }
        getActivity().finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: da */
    public void m47993da(final ClassManageGroup group) {
        if (this.f42660w == null) {
            C6518a.m23606k(getContext(), "分组方案不存在").m23623s();
        } else {
            ((InterfaceC37478d) new C33346i().m135176k(new C12410q(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.fanya.ui.n
                @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
                /* renamed from: a */
                public final void mo25642a() {
                    this.f45254a.m47993da(group);
                }
            })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154063C1(this.f42648k.f23564id, this.f42647j.f23564id, group.getGroupId(), this.f42660w.getGroupPlanId()).observe(this, new C12409p(group));
        }
    }

    /* renamed from: fa */
    private String m47995fa() {
        if (this.f42644g.isEmpty()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder(this.f42644g.get(0).getPersonId());
        if (this.f42644g.size() > 1) {
            for (int i11 = 1; i11 < this.f42644g.size(); i11++) {
                sb2.append(",");
                sb2.append(this.f42644g.get(i11).getPersonId());
            }
        }
        return sb2.toString();
    }

    /* renamed from: ga */
    private String m47996ga() {
        if (this.f42644g.isEmpty()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder(this.f42644g.get(0).getUid());
        if (this.f42644g.size() > 1) {
            for (int i11 = 1; i11 < this.f42644g.size(); i11++) {
                sb2.append(",");
                sb2.append(this.f42644g.get(i11).getUid());
            }
        }
        return sb2.toString();
    }

    /* renamed from: ma */
    private void m48005ma() {
        ClassManageGroup classManageGroup = this.f42653p;
        if (classManageGroup == null || classManageGroup.getGroupId() != 0) {
            this.f42658u.setText(getResources().getString(C8207R.string.common_move));
        } else {
            this.f42658u.setText(getResources().getString(C8207R.string.class_manage_sub_group));
        }
        if (m48017sa()) {
            this.f42645h.getTitleView().setText("添加组员");
            this.f42645h.getRightAction().setText(getString(C8207R.string.finish));
            m47990Y9();
            this.f42645h.getRightAction().setVisibility(0);
            this.f42656s.setVisibility(8);
        } else if (m48021ua()) {
            this.f42645h.getTitleView().setText(getResources().getString(C8207R.string.course_class_group_manager_batch));
            this.f42645h.getRightAction().setVisibility(8);
            this.f42656s.setVisibility(0);
            m47989X9();
        } else if (m48019ta()) {
            this.f42645h.getTitleView().setText(this.f42659v.getClazzName());
            this.f42645h.getRightAction().setVisibility(8);
            this.f42656s.setVisibility(0);
            m47989X9();
        }
        ClassManageChooseAndEditStudentAdapter classManageChooseAndEditStudentAdapter = new ClassManageChooseAndEditStudentAdapter(getActivity(), this.f42643f, this.f42642e);
        this.f42652o = classManageChooseAndEditStudentAdapter;
        classManageChooseAndEditStudentAdapter.m47955q(this.f42638D);
        m48009oa();
        m48007na();
        this.f42646i.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f42646i.setAdapter(this.f42652o);
    }

    /* renamed from: na */
    private void m48007na() {
        LoadMoreFooter loadMoreFooter = new LoadMoreFooter(getContext());
        this.f42655r = loadMoreFooter;
        this.f42646i.m131409b(loadMoreFooter);
        this.f42646i.setLoadMoreView(this.f42655r);
        this.f42646i.setAutoLoadMore(true);
        this.f42655r.mo31679a(this.f42637C);
        this.f42646i.setLoadMoreListener(this.f42637C);
        this.f42655r.m31681c();
    }

    /* renamed from: oa */
    private void m48009oa() {
        StiffSearchBar stiffSearchBar = new StiffSearchBar(getContext());
        this.f42635A = stiffSearchBar;
        stiffSearchBar.setHint("姓名/学号");
        if (!m48023va() && m48017sa()) {
            this.f42646i.m131410c(this.f42635A);
        }
        this.f42635A.setOnClickListener(new ViewOnClickListenerC12414u(this, null));
    }

    /* renamed from: pa */
    private void m48011pa() {
        C12404k c12404k = null;
        this.f42657t.setOnClickListener(new ViewOnClickListenerC12414u(this, c12404k));
        this.f42658u.setOnClickListener(new ViewOnClickListenerC12414u(this, c12404k));
        this.f42646i.addOnScrollListener(new C12406m());
    }

    /* renamed from: ra */
    private void m48015ra(View rootView) {
        this.f42645h = (CToolbar) rootView.findViewById(C8207R.id.titleBar);
        if (m48023va()) {
            this.f42645h.setVisibility(8);
        } else {
            this.f42645h.setVisibility(0);
        }
        this.f42645h.setOnActionClickListener(this.f42639E);
        this.f42646i = (SwipeRecyclerView) rootView.findViewById(C8207R.id.lvList);
        TextView textView = (TextView) rootView.findViewById(C8207R.id.tvEmptyMessage);
        this.f42654q = textView;
        textView.setVisibility(8);
        View viewFindViewById = rootView.findViewById(C8207R.id.pbWait);
        this.f42651n = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f42656s = rootView.findViewById(C8207R.id.llBottomView);
        TextView textView2 = (TextView) rootView.findViewById(C8207R.id.tvDelete);
        this.f42657t = textView2;
        textView2.setVisibility(8);
        this.f42658u = (TextView) rootView.findViewById(C8207R.id.tvGroup);
        View viewFindViewById2 = rootView.findViewById(C8207R.id.reload);
        this.f42662y = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
    }

    /* renamed from: sa */
    private boolean m48017sa() {
        return this.f42649l == 1;
    }

    /* renamed from: ta */
    private boolean m48019ta() {
        return this.f42649l == 3;
    }

    /* renamed from: ua */
    private boolean m48021ua() {
        return this.f42649l == 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: va */
    public boolean m48023va() {
        return this.f42636B == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: wa */
    public void m48025wa() {
        if (this.f42660w == null) {
            C6518a.m23606k(getContext(), "分组方案不存在").m23623s();
        } else {
            ((InterfaceC37478d) new C33346i().m135176k(new C12412s(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.fanya.ui.k
                @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
                /* renamed from: a */
                public final void mo25642a() {
                    this.f45221a.m48025wa();
                }
            })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154162m0(this.f42648k.f23564id, this.f42647j.f23564id, "t", this.f42660w.getGroupPlanId()).observe(this, new C12411r());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: xa */
    public void m48027xa(final boolean refresh) {
        String strM164715U;
        int i11 = this.f42650m;
        int i12 = (i11 < 1 || refresh) ? 1 : 1 + i11;
        if (this.f42660w == null) {
            C6518a.m23606k(getContext(), "分组方案不存在").m23623s();
            return;
        }
        long groupId = 0;
        if (C26117w.m106867s(this.f42663z)) {
            String str = this.f42648k.f23564id;
            String str2 = this.f42647j.f23564id;
            if (!m48017sa() && !m48019ta()) {
                groupId = this.f42653p.getGroupId();
            }
            strM164715U = C40492a.m164715U(str, str2, groupId, i12, 20, 0, "0", this.f42660w.getGroupPlanId());
        } else {
            String str3 = this.f42648k.f23564id;
            String str4 = this.f42647j.f23564id;
            if (!m48017sa() && !m48019ta()) {
                groupId = this.f42653p.getGroupId();
            }
            strM164715U = C40492a.m164715U(str3, str4, groupId, i12, 20, 0, this.f42663z, this.f42660w.getGroupPlanId());
        }
        ((InterfaceC37478d) new C33346i().m135176k(new C12394a(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.fanya.ui.l
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f45225a.m48027xa(refresh);
            }
        })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154072F1(strM164715U).observe(this, new C12413t(refresh));
    }

    /* renamed from: ya */
    public static ClassManageChooseAndEditStudentFragment m48029ya(Bundle data) {
        ClassManageChooseAndEditStudentFragment classManageChooseAndEditStudentFragment = new ClassManageChooseAndEditStudentFragment();
        classManageChooseAndEditStudentFragment.setArguments(data);
        return classManageChooseAndEditStudentFragment;
    }

    /* renamed from: Da */
    public final void m48032Da() {
        if (this.f42644g.isEmpty()) {
            return;
        }
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.m24883z(C8207R.string.course_delete_student_message);
        customerDialog.m24869N(getString(C8207R.string.delete_student_from_class), new DialogInterfaceOnClickListenerC12402i()).m24864I(getString(C8207R.string.comment_cancle), null);
        customerDialog.show();
    }

    /* renamed from: Fa */
    public void m48033Fa() {
        if (this.f42660w == null) {
            C6518a.m23606k(getContext(), "分组方案不存在").m23623s();
        } else {
            ((InterfaceC37478d) new C33346i().m135176k(new C12396c(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.fanya.ui.j
                @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
                /* renamed from: a */
                public final void mo25642a() {
                    this.f45216a.m48033Fa();
                }
            })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154062C0(this.f42648k.f23564id, this.f42647j.f23564id, m47996ga(), this.f42653p.getGroupId(), this.f42660w.getGroupPlanId()).observe(this, new C12395b());
        }
    }

    /* renamed from: aa */
    public final void m48035aa() {
        if (this.f42644g.isEmpty()) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("class", this.f42647j);
        bundle.putParcelable("course", this.f42648k);
        bundle.putParcelable("group", this.f42653p);
        bundle.putParcelable("groupPlan", this.f42660w);
        bundle.putString("userId", m47996ga());
        ClassManageChooseGroupActivity.m48070y5(getActivity(), bundle, 65280);
    }

    /* renamed from: ca */
    public final void m48036ca() {
        ((InterfaceC37478d) new C33346i().m135176k(new C12405l(getContext(), this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.fanya.ui.m
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f45250a.m48036ca();
            }
        })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154061C(this.f42648k.f23564id, this.f42647j.f23564id, m47995fa()).observe(this, new C12403j());
    }

    /* renamed from: Ga */
    private void m47971Ga() {
        ((AddClassGroupMemberSearchActivity) getActivity()).m47625s5(this.f42644g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ha */
    public void m47973Ha(List<StudentIntegral> studentIntegralList) {
        for (StudentIntegral studentIntegral : studentIntegralList) {
            Iterator<ClassManageStudent> it = this.f42642e.iterator();
            while (true) {
                if (it.hasNext()) {
                    ClassManageStudent next = it.next();
                    if (C26117w.m106852d(studentIntegral.getUid(), next.getUid())) {
                        next.setIntegral(studentIntegral.getScore());
                        break;
                    }
                }
            }
        }
        this.f42652o.notifyDataSetChanged();
    }

    /* renamed from: V9 */
    private void m47988V9() {
        if (!m48017sa() && !m48021ua()) {
            if (m48019ta()) {
                m48025wa();
                return;
            }
            return;
        }
        m48027xa(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X9 */
    public void m47989X9() {
        if (!m48021ua() && !m48019ta()) {
            return;
        }
        if (this.f42644g.isEmpty()) {
            this.f42657t.setTextColor(Color.parseColor("#999999"));
            this.f42658u.setTextColor(Color.parseColor("#999999"));
            this.f42657t.setBackgroundColor(Color.parseColor("#f7f7f7"));
            this.f42658u.setBackgroundColor(Color.parseColor("#f7f7f7"));
            this.f42657t.setClickable(false);
            this.f42658u.setClickable(false);
            return;
        }
        this.f42657t.setTextColor(getResources().getColor(C8207R.color.white));
        this.f42658u.setTextColor(getResources().getColor(C8207R.color.white));
        this.f42657t.setBackgroundColor(Color.parseColor("#fb362d"));
        this.f42658u.setBackgroundColor(Color.parseColor("#74a3e0"));
        this.f42657t.setClickable(true);
        this.f42658u.setClickable(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y9 */
    public void m47990Y9() {
        if (m48017sa()) {
            if (getActivity() instanceof AddClassGroupMemberSearchActivity) {
                m47971Ga();
                return;
            }
            if (this.f42644g.isEmpty()) {
                this.f42645h.getRightAction().setTextColor(Color.parseColor(WheelView.f45511y));
                this.f42645h.getRightAction().setText(getString(C8207R.string.finish));
                this.f42645h.getRightAction().setClickable(false);
                return;
            }
            this.f42645h.getRightAction().setTextColor(Color.parseColor(WheelView.f45509w));
            this.f42645h.getRightAction().setText(getString(C8207R.string.finish) + "(" + this.f42644g.size() + ")");
            this.f42645h.getRightAction().setClickable(true);
        }
    }

    /* renamed from: Z9 */
    private void m47991Z9() {
        ClassManageGroup classManageGroup;
        m47961Aa();
        if (this.f42642e.isEmpty() && this.f42643f.isEmpty()) {
            if (m48017sa()) {
                this.f42654q.setText(C8207R.string.class_manager_class_group_no_extra_member);
            } else if (m48021ua() && (classManageGroup = this.f42653p) != null && classManageGroup.getGroupId() == 0) {
                this.f42654q.setText(C8207R.string.class_manager_class_group_no_extra_member);
            } else {
                this.f42654q.setText(C8207R.string.class_manager_class_group_no_member);
            }
            this.f42654q.setVisibility(0);
            return;
        }
        this.f42654q.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ea */
    public void m47994ea() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            arguments.putInt("from", 1);
            arguments.putParcelable("groupPlan", this.f42660w);
        }
        AddClassGroupMemberSearchActivity.m47624q5(getActivity(), arguments, 65281);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ha */
    public void m47997ha(CourseBaseResponse data) {
        if (data.getResult() == 1) {
            this.f42661x = true;
            C6518a.m23606k(getActivity(), getResources().getString(C8207R.string.add_success)).m23623s();
            if (m48017sa()) {
                m47987U9();
                return;
            } else {
                if (!m48021ua()) {
                    m48019ta();
                    return;
                }
                return;
            }
        }
        C6518a.m23606k(getActivity(), data.getMsg()).m23623s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ia */
    public void m47998ia(Result data) {
        if (data.getStatus() == 1) {
            ClassManageInfo classManageInfo = (ClassManageInfo) data.getData();
            this.f42659v = classManageInfo;
            if (classManageInfo != null) {
                List<ClassManageGroup> group = classManageInfo.getGroup();
                if (group != null && !group.isEmpty()) {
                    this.f42643f.clear();
                    ClassManageGroup classManageGroup = new ClassManageGroup();
                    classManageGroup.setType(1);
                    this.f42643f.add(classManageGroup);
                    this.f42643f.addAll(group);
                }
                if (this.f42659v.getStudentCount() > 0) {
                    m48027xa(true);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ja */
    public void m48000ja(CourseBaseResponse data) {
        if (data.isStatus()) {
            this.f42661x = true;
            if (m48021ua()) {
                m47965Ca();
                return;
            } else {
                if (m48019ta()) {
                    m47963Ba();
                    return;
                }
                return;
            }
        }
        C6518a.m23606k(getContext(), data.getMsg()).m23623s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: la */
    public void m48003la(Result data) {
        if (data.getStatus() == 1) {
            ClassStudentListData classStudentListData = (ClassStudentListData) data.getData();
            if (classStudentListData != null) {
                this.f42650m = classStudentListData.getPage();
                this.f42663z = classStudentListData.getLastClazzPersonId();
                List<ClassManageStudent> list = classStudentListData.getList();
                if (this.f42650m <= 1) {
                    this.f42642e.clear();
                    if (m48019ta() && list != null && !list.isEmpty()) {
                        ClassManageStudent classManageStudent = new ClassManageStudent();
                        classManageStudent.setType(1);
                        this.f42642e.add(classManageStudent);
                    }
                }
                m47975Ia(list);
                this.f42642e.addAll(list);
                m47991Z9();
                this.f42652o.notifyDataSetChanged();
                if (this.f42650m >= classStudentListData.getPageCount()) {
                    this.f42646i.m131417o(false, false);
                    this.f42655r.mo31685g(false, false);
                    return;
                } else {
                    this.f42646i.m131417o(false, true);
                    this.f42655r.mo31685g(false, true);
                    return;
                }
            }
            return;
        }
        this.f42662y.setVisibility(0);
        this.f42662y.setOnClickListener(new ViewOnClickListenerC12397d());
        C6518a.m23606k(getActivity(), data.getMessage()).m23623s();
    }

    /* renamed from: qa */
    private boolean m48013qa() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return false;
        }
        this.f42647j = (Clazz) arguments.getParcelable("class");
        this.f42648k = (Course) arguments.getParcelable("course");
        this.f42659v = (ClassManageInfo) arguments.getParcelable("classInfo");
        this.f42660w = (ClazzGroupPlan) arguments.getParcelable("groupPlan");
        this.f42636B = arguments.getInt("from");
        this.f42649l = arguments.getInt("mode");
        if (!m48017sa() && !m48021ua()) {
            if (m48019ta() && this.f42659v == null) {
                return false;
            }
        } else {
            ClassManageGroup classManageGroup = (ClassManageGroup) arguments.getParcelable("group");
            this.f42653p = classManageGroup;
            if (classManageGroup == null) {
                return false;
            }
        }
        if (this.f42647j == null || this.f42648k == null) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: za */
    public void m48031za(Result result) {
        String rawData = result.getRawData();
        if (!C26117w.m106865q(rawData)) {
            try {
                JSONObject jSONObject = new JSONObject(rawData);
                int iOptInt = jSONObject.optInt("result");
                result.setStatus(iOptInt);
                if (iOptInt == 1) {
                    result.setData((ClassStudentListData) C41243d.m166798a().m107936s(jSONObject.optString("data"), DataParser.type(ClassStudentListData.class, ClassManageStudent.class)));
                    if (result.getData() == null) {
                        result.setData(new ClassStudentListData());
                        return;
                    }
                    return;
                }
                result.setMessage(jSONObject.optString("msg"));
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: W9 */
    public void m48034W9(final String keyword) {
        if (!C26117w.m106867s(keyword)) {
            this.f42641G = keyword;
            if (this.f42640F) {
                return;
            }
            if (this.f42660w == null) {
                C6518a.m23606k(getContext(), "分组方案不存在").m23623s();
                return;
            }
            this.f42644g.clear();
            this.f42640F = true;
            this.f42650m = 1;
            ((InterfaceC37478d) new C33346i().m135176k(new C12401h(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.fanya.ui.i
                @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
                /* renamed from: a */
                public final void mo25642a() {
                    this.f45213a.m48034W9(keyword);
                }
            })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154072F1(C40492a.m164681L1(this.f42648k.f23564id, this.f42647j.f23564id, keyword, 0L, 1, 20, 0, this.f42660w.getGroupPlanId())).observe(this, new C12400g());
        }
    }

    /* renamed from: ka */
    public final void m48037ka(CourseBaseResponse data, ClassManageGroup group) {
        if (data.isStatus()) {
            this.f42661x = true;
            if (group != null) {
                m47992ba(group);
                m47991Z9();
                this.f42652o.notifyDataSetChanged();
                return;
            }
            return;
        }
        C6518a.m23606k(getContext(), data.getMsg()).m23623s();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 65280) {
            if (resultCode == -1) {
                this.f42661x = true;
                if (m48021ua() || m48019ta()) {
                    m47965Ca();
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 65281 && resultCode == -1 && m48017sa()) {
            getActivity().setResult(-1);
            getActivity().finish();
        }
    }

    @Override // p509d9.InterfaceC32467c
    public boolean onBackPressed() {
        m47987U9();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        if (!m48013qa()) {
            getActivity().finish();
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        View viewInflate = inflater.inflate(C8207R.layout.fragment_class_manage_choose_edit_students, (ViewGroup) null);
        m48015ra(viewInflate);
        m48005ma();
        m48011pa();
        if (!m48023va()) {
            m47988V9();
        }
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }
}
