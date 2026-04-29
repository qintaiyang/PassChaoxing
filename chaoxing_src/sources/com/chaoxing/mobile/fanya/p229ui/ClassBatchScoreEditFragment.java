package com.chaoxing.mobile.fanya.p229ui;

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
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.common.model.ClassStudentListData;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.LoadMoreFooter;
import com.chaoxing.mobile.course.bean.ClazzGroupPlan;
import com.chaoxing.mobile.fanya.C12275i;
import com.chaoxing.mobile.fanya.model.ClassManageGroup;
import com.chaoxing.mobile.fanya.model.ClassManageInfo;
import com.chaoxing.mobile.fanya.model.ClassManageStudent;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
import com.chaoxing.mobile.fanya.p229ui.ClassManageChooseAndEditStudentAdapter;
import com.chaoxing.mobile.fanya.view.C13268a;
import com.chaoxing.mobile.fanya.view.EditStudentScoreCustomerDialog;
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
import java.util.List;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import p1063wv.C41243d;
import p509d9.InterfaceC32467c;
import p746lm.InterfaceC37478d;
import p963tb.C40267b;
import p983ub.C40492a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ClassBatchScoreEditFragment extends BaseFragment implements InterfaceC32467c {

    /* renamed from: G */
    public static final String f42383G = "mode";

    /* renamed from: H */
    public static final int f42384H = 1;

    /* renamed from: I */
    public static final int f42385I = 1;

    /* renamed from: J */
    public static final int f42386J = 2;

    /* renamed from: K */
    public static final int f42387K = 3;

    /* renamed from: L */
    public static final int f42388L = Integer.MAX_VALUE;

    /* renamed from: M */
    public static final int f42389M = 65280;

    /* renamed from: N */
    public static final int f42390N = 65281;

    /* renamed from: O */
    public static final Logger f42391O = LoggerFactory.getLogger((Class<?>) ClassBatchScoreEditFragment.class);

    /* renamed from: A */
    public StiffSearchBar f42392A;

    /* renamed from: B */
    public int f42393B;

    /* renamed from: h */
    public CToolbar f42401h;

    /* renamed from: i */
    public SwipeRecyclerView f42402i;

    /* renamed from: j */
    public Clazz f42403j;

    /* renamed from: k */
    public Course f42404k;

    /* renamed from: l */
    public int f42405l;

    /* renamed from: m */
    public int f42406m;

    /* renamed from: n */
    public View f42407n;

    /* renamed from: o */
    public ClassManageChooseAndEditStudentAdapter f42408o;

    /* renamed from: p */
    public ClassManageGroup f42409p;

    /* renamed from: q */
    public TextView f42410q;

    /* renamed from: r */
    public LoadMoreFooter f42411r;

    /* renamed from: s */
    public View f42412s;

    /* renamed from: t */
    public TextView f42413t;

    /* renamed from: u */
    public TextView f42414u;

    /* renamed from: v */
    public ClassManageInfo f42415v;

    /* renamed from: w */
    public ClazzGroupPlan f42416w;

    /* renamed from: x */
    public boolean f42417x;

    /* renamed from: y */
    public View f42418y;

    /* renamed from: z */
    public String f42419z;

    /* renamed from: e */
    public ArrayList<ClassManageStudent> f42398e = new ArrayList<>();

    /* renamed from: f */
    public List<ClassManageGroup> f42399f = new ArrayList();

    /* renamed from: g */
    public List<ClassManageStudent> f42400g = new ArrayList();

    /* renamed from: C */
    public boolean f42394C = false;

    /* renamed from: D */
    public SwipeRecyclerView.InterfaceC32249g f42395D = new C12327e();

    /* renamed from: E */
    public ClassManageChooseAndEditStudentAdapter.InterfaceC12391g f42396E = new C12329g();

    /* renamed from: F */
    public CToolbar.InterfaceC8173c f42397F = new C12335m();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassBatchScoreEditFragment$a */
    public class DialogInterfaceOnClickListenerC12323a implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String[] f42420a;

        /* renamed from: b */
        public final /* synthetic */ int[] f42421b;

        /* renamed from: c */
        public final /* synthetic */ EditStudentScoreCustomerDialog f42422c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.fanya.ui.ClassBatchScoreEditFragment$a$a */
        public class a implements C13268a.c {
            public a() {
            }

            @Override // com.chaoxing.mobile.fanya.view.C13268a.c
            /* renamed from: a */
            public void mo45515a(int index, String item) {
                if (C26117w.m106867s(item)) {
                    return;
                }
                DialogInterfaceOnClickListenerC12323a dialogInterfaceOnClickListenerC12323a = DialogInterfaceOnClickListenerC12323a.this;
                dialogInterfaceOnClickListenerC12323a.f42420a[0] = item;
                dialogInterfaceOnClickListenerC12323a.f42421b[0] = index;
                dialogInterfaceOnClickListenerC12323a.f42422c.m50917G(item);
            }

            @Override // com.chaoxing.mobile.fanya.view.C13268a.c
            public void onDismiss() {
            }
        }

        public DialogInterfaceOnClickListenerC12323a(final String[] val$scoreItem, final int[] val$scoreIndex, final EditStudentScoreCustomerDialog val$editStudentScoreCustomerDialog) {
            this.f42420a = val$scoreItem;
            this.f42421b = val$scoreIndex;
            this.f42422c = val$editStudentScoreCustomerDialog;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            List<String> listM47665V9 = ClassBatchScoreEditFragment.this.m47665V9();
            C13268a c13268a = new C13268a(ClassBatchScoreEditFragment.this.getActivity());
            c13268a.m51008f(3);
            c13268a.m51007e(listM47665V9);
            c13268a.m51010h(listM47665V9.size() / 2);
            c13268a.m51009g(new a());
            c13268a.m51012j();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassBatchScoreEditFragment$b */
    public class DialogInterfaceOnClickListenerC12324b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int[] f42425a;

        /* renamed from: b */
        public final /* synthetic */ String[] f42426b;

        /* renamed from: c */
        public final /* synthetic */ EditStudentScoreCustomerDialog f42427c;

        public DialogInterfaceOnClickListenerC12324b(final int[] val$scoreIndex, final String[] val$scoreItem, final EditStudentScoreCustomerDialog val$editStudentScoreCustomerDialog) {
            this.f42425a = val$scoreIndex;
            this.f42426b = val$scoreItem;
            this.f42427c = val$editStudentScoreCustomerDialog;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ClassBatchScoreEditFragment.this.m47696M9(this.f42425a[0], this.f42426b[0], this.f42427c.m50926t());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassBatchScoreEditFragment$c */
    public class C12325c implements Observer<C32518b<CourseBaseResponse>> {

        /* renamed from: a */
        public final /* synthetic */ int f42429a;

        /* renamed from: b */
        public final /* synthetic */ String f42430b;

        public C12325c(final int val$index, final String val$scroe) {
            this.f42429a = val$index;
            this.f42430b = val$scroe;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                int i11 = this.f42429a;
                if (i11 < 10) {
                    C6518a.m23606k(ClassBatchScoreEditFragment.this.getContext(), "正在减分").m23623s();
                } else if (i11 > 10) {
                    C6518a.m23606k(ClassBatchScoreEditFragment.this.getContext(), "正在加分").m23623s();
                }
                ClassBatchScoreEditFragment.this.f42417x = true;
                return;
            }
            if (apiResponse.m132376g()) {
                ClassBatchScoreEditFragment.this.f42417x = true;
                ClassBatchScoreEditFragment.this.f42407n.setVisibility(8);
                for (int i12 = 0; i12 < ClassBatchScoreEditFragment.this.f42400g.size(); i12++) {
                    ((ClassManageStudent) ClassBatchScoreEditFragment.this.f42400g.get(i12)).setIntegral(Integer.parseInt(this.f42430b) + ((ClassManageStudent) ClassBatchScoreEditFragment.this.f42400g.get(i12)).getIntegral());
                }
                ClassBatchScoreEditFragment.this.f42408o.notifyDataSetChanged();
                return;
            }
            if (apiResponse.m132373d()) {
                ClassBatchScoreEditFragment.this.f42407n.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassBatchScoreEditFragment$d */
    public class C12326d extends AbstractC22114a<CourseBaseResponse> {
        public C12326d(Fragment fragment, InterfaceC22118e callback) {
            super(fragment, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse mo25639c(String json) throws IOException {
            return (CourseBaseResponse) C41243d.m166798a().m107935r(json, CourseBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassBatchScoreEditFragment$e */
    public class C12327e implements SwipeRecyclerView.InterfaceC32249g {
        public C12327e() {
        }

        @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32249g
        /* renamed from: b */
        public void mo26576b() {
            ClassBatchScoreEditFragment.this.f42411r.mo31684f();
            if (ClassBatchScoreEditFragment.this.m47711ja()) {
                return;
            }
            ClassBatchScoreEditFragment.this.m47712la(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassBatchScoreEditFragment$f */
    public class C12328f extends RecyclerView.OnScrollListener {
        public C12328f() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            ClassBatchScoreEditFragment.this.m47681oa();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassBatchScoreEditFragment$g */
    public class C12329g implements ClassManageChooseAndEditStudentAdapter.InterfaceC12391g {
        public C12329g() {
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.ClassManageChooseAndEditStudentAdapter.InterfaceC12391g
        /* renamed from: a */
        public ClassManageInfo mo47718a() {
            return ClassBatchScoreEditFragment.this.f42415v;
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.ClassManageChooseAndEditStudentAdapter.InterfaceC12391g
        /* renamed from: j */
        public boolean mo47724j(ClassManageStudent student) {
            return ClassBatchScoreEditFragment.this.f42400g.contains(student);
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.ClassManageChooseAndEditStudentAdapter.InterfaceC12391g
        /* renamed from: g */
        public void mo47721g(ClassManageStudent student) {
            if (mo47724j(student)) {
                ClassBatchScoreEditFragment.this.f42400g.remove(student);
            } else {
                ClassBatchScoreEditFragment.this.f42400g.add(student);
            }
            ClassBatchScoreEditFragment.this.m47700Q9();
            ClassBatchScoreEditFragment.this.m47698O9();
            ClassBatchScoreEditFragment.this.m47699P9();
            ClassBatchScoreEditFragment.this.f42408o.notifyDataSetChanged();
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
        /* renamed from: i */
        public void mo47723i(ClassManageGroup group) {
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.ClassManageChooseAndEditStudentAdapter.InterfaceC12391g
        /* renamed from: h */
        public void mo47722h(ClassManageStudent student, boolean checked) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassBatchScoreEditFragment$h */
    public class C12330h implements Observer<C32518b<Result>> {
        public C12330h() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                ClassBatchScoreEditFragment.this.f42407n.setVisibility(0);
                ClassBatchScoreEditFragment.this.f42418y.setVisibility(8);
            } else if (apiResponse.m132376g()) {
                ClassBatchScoreEditFragment.this.f42407n.setVisibility(8);
                ClassBatchScoreEditFragment.this.m47705X9(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                ClassBatchScoreEditFragment.this.f42407n.setVisibility(8);
                ClassBatchScoreEditFragment.this.f42418y.setVisibility(0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassBatchScoreEditFragment$i */
    public class C12331i extends AbstractC22114a<Result> {
        public C12331i(Fragment fragment, InterfaceC22118e callback) {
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
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassBatchScoreEditFragment$j */
    public class C12332j implements Observer<C32518b<Result>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f42438a;

        public C12332j(final boolean val$refresh) {
            this.f42438a = val$refresh;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                if (ClassBatchScoreEditFragment.this.f42406m >= 1 && !this.f42438a) {
                    ClassBatchScoreEditFragment.this.f42407n.setVisibility(8);
                } else {
                    ClassBatchScoreEditFragment.this.f42407n.setVisibility(0);
                }
                ClassBatchScoreEditFragment.this.f42418y.setVisibility(8);
                return;
            }
            if (apiResponse.m132376g()) {
                ClassBatchScoreEditFragment.this.f42407n.setVisibility(8);
                ClassBatchScoreEditFragment.this.m47707Z9(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                ClassBatchScoreEditFragment.this.f42407n.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassBatchScoreEditFragment$k */
    public class C12333k extends AbstractC22114a<Result> {
        public C12333k(Fragment fragment, InterfaceC22118e callback) {
            super(fragment, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            Result result = new Result();
            result.setRawData(json);
            ClassBatchScoreEditFragment.this.m47679na(result);
            return result;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassBatchScoreEditFragment$l */
    public class ViewOnClickListenerC12334l implements View.OnClickListener {
        public ViewOnClickListenerC12334l() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ClassBatchScoreEditFragment.this.m47683pa();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassBatchScoreEditFragment$m */
    public class C12335m implements CToolbar.InterfaceC8173c {
        public C12335m() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar cToolbar, View view) {
            if (view == ClassBatchScoreEditFragment.this.f42401h.getLeftAction()) {
                ClassBatchScoreEditFragment.this.m47695L9();
            } else if (view == ClassBatchScoreEditFragment.this.f42401h.getLeftAction2()) {
                ClassBatchScoreEditFragment.this.m47713ra();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassBatchScoreEditFragment$n */
    public class ViewOnClickListenerC12336n implements View.OnClickListener {
        public ViewOnClickListenerC12336n() {
        }

        public /* synthetic */ ViewOnClickListenerC12336n(ClassBatchScoreEditFragment classBatchScoreEditFragment, C12327e c12327e) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 != C8207R.id.tvDelete) {
                if (id2 != C8207R.id.tvGroup) {
                    StiffSearchBar unused = ClassBatchScoreEditFragment.this.f42392A;
                } else {
                    ClassBatchScoreEditFragment.this.m47714sa();
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: S9 */
    private void m47664S9(ClassManageGroup group) {
        for (int i11 = 0; i11 < this.f42399f.size(); i11++) {
            if (this.f42399f.get(i11).getGroupId() == group.getGroupId()) {
                this.f42399f.remove(i11);
                return;
            }
        }
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V9 */
    public List<String> m47665V9() {
        ArrayList arrayList = new ArrayList();
        for (int i11 = -10; i11 < 11; i11++) {
            arrayList.add(i11 + "");
        }
        return arrayList;
    }

    /* renamed from: aa */
    private void m47666aa() {
        ClassManageGroup classManageGroup = this.f42409p;
        if (classManageGroup == null || classManageGroup.getGroupId() == 0) {
            this.f42414u.setText(getResources().getString(C8207R.string.class_manage_batch_scoring));
        } else {
            this.f42414u.setText(getResources().getString(C8207R.string.class_manage_batch_scoring));
        }
        this.f42401h.getLeftAction2().setVisibility(8);
        this.f42401h.getLeftAction2().setText(getString(C8207R.string.select_all));
        this.f42401h.getLeftAction2().setPadding(20, 0, 5, 0);
        if (m47708ga()) {
            this.f42401h.getTitleView().setText("添加组员");
            this.f42401h.getRightAction().setText(getString(C8207R.string.finish));
            m47700Q9();
            this.f42401h.getRightAction().setVisibility(0);
            this.f42412s.setVisibility(8);
        } else if (m47710ia()) {
            this.f42401h.getTitleView().setText(getResources().getString(C8207R.string.class_manage_batch_scoring));
            this.f42401h.getRightAction().setVisibility(8);
            this.f42412s.setVisibility(0);
            m47698O9();
        } else if (m47709ha()) {
            this.f42401h.getTitleView().setText(this.f42415v.getClazzName());
            this.f42401h.getRightAction().setVisibility(8);
            this.f42412s.setVisibility(0);
            m47698O9();
        }
        ClassManageChooseAndEditStudentAdapter classManageChooseAndEditStudentAdapter = new ClassManageChooseAndEditStudentAdapter(getActivity(), this.f42399f, this.f42398e);
        this.f42408o = classManageChooseAndEditStudentAdapter;
        classManageChooseAndEditStudentAdapter.m47955q(this.f42396E);
        this.f42408o.m47957s(true);
        m47668ca();
        m47667ba();
        this.f42402i.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f42402i.setAdapter(this.f42408o);
    }

    /* renamed from: ba */
    private void m47667ba() {
        LoadMoreFooter loadMoreFooter = new LoadMoreFooter(getContext());
        this.f42411r = loadMoreFooter;
        this.f42402i.m131409b(loadMoreFooter);
        this.f42402i.setLoadMoreView(this.f42411r);
        this.f42402i.setAutoLoadMore(true);
        this.f42411r.mo31679a(this.f42395D);
        this.f42402i.setLoadMoreListener(this.f42395D);
        this.f42411r.m31681c();
    }

    /* renamed from: ca */
    private void m47668ca() {
        StiffSearchBar stiffSearchBar = new StiffSearchBar(getContext());
        this.f42392A = stiffSearchBar;
        stiffSearchBar.setHint("姓名/学号");
        if (!m47711ja() && m47708ga()) {
            this.f42402i.m131410c(this.f42392A);
        }
        this.f42392A.setOnClickListener(new ViewOnClickListenerC12336n(this, null));
    }

    /* renamed from: da */
    private void m47669da() {
        C12327e c12327e = null;
        this.f42413t.setOnClickListener(new ViewOnClickListenerC12336n(this, c12327e));
        this.f42414u.setOnClickListener(new ViewOnClickListenerC12336n(this, c12327e));
        this.f42402i.addOnScrollListener(new C12328f());
        m47698O9();
    }

    /* renamed from: fa */
    private void m47671fa(View rootView) {
        this.f42401h = (CToolbar) rootView.findViewById(C8207R.id.titleBar);
        if (m47711ja()) {
            this.f42401h.setVisibility(8);
        } else {
            this.f42401h.setVisibility(0);
        }
        this.f42401h.setOnActionClickListener(this.f42397F);
        this.f42402i = (SwipeRecyclerView) rootView.findViewById(C8207R.id.lvList);
        TextView textView = (TextView) rootView.findViewById(C8207R.id.tvEmptyMessage);
        this.f42410q = textView;
        textView.setVisibility(8);
        View viewFindViewById = rootView.findViewById(C8207R.id.pbWait);
        this.f42407n = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f42412s = rootView.findViewById(C8207R.id.llBottomView);
        TextView textView2 = (TextView) rootView.findViewById(C8207R.id.tvDelete);
        this.f42413t = textView2;
        textView2.setVisibility(8);
        this.f42414u = (TextView) rootView.findViewById(C8207R.id.tvGroup);
        View viewFindViewById2 = rootView.findViewById(C8207R.id.reload);
        this.f42418y = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ka */
    public void m47674ka() {
        InterfaceC37478d interfaceC37478d = (InterfaceC37478d) new C33346i().m135176k(new C12331i(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.fanya.ui.e
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f45174a.m47674ka();
            }
        })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class);
        String str = this.f42404k.f23564id;
        String str2 = this.f42403j.f23564id;
        ClazzGroupPlan clazzGroupPlan = this.f42416w;
        interfaceC37478d.m154162m0(str, str2, "t", clazzGroupPlan == null ? "" : clazzGroupPlan.getGroupPlanId()).observe(this, new C12330h());
    }

    /* renamed from: ma */
    public static ClassBatchScoreEditFragment m47677ma(Bundle data) {
        ClassBatchScoreEditFragment classBatchScoreEditFragment = new ClassBatchScoreEditFragment();
        classBatchScoreEditFragment.setArguments(data);
        return classBatchScoreEditFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: oa */
    public void m47681oa() {
        if (this.f42411r.m31680b()) {
            return;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f42402i.getLayoutManager();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        if (this.f42408o.getItemCount() <= iFindLastVisibleItemPosition - linearLayoutManager.findFirstVisibleItemPosition() || iFindLastVisibleItemPosition <= 1) {
            this.f42411r.m31681c();
        } else {
            this.f42411r.m31683e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: pa */
    public void m47683pa() {
        this.f42400g.clear();
        m47698O9();
        m47674ka();
    }

    /* renamed from: qa */
    private void m47685qa() {
        this.f42400g.clear();
        m47698O9();
        m47712la(true);
    }

    /* renamed from: L9 */
    public final void m47695L9() {
        if (this.f42417x) {
            Intent intent = new Intent();
            intent.putParcelableArrayListExtra("mStudentList", this.f42398e);
            getActivity().setResult(-1, intent);
        } else {
            getActivity().setResult(0);
        }
        getActivity().finish();
    }

    /* renamed from: M9 */
    public final void m47696M9(final int index, final String scroe, final String reason) {
        try {
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < this.f42400g.size(); i11++) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("uid", this.f42400g.get(i11).getUid());
                jSONObject.put("name", this.f42400g.get(i11).getName());
                arrayList.add(jSONObject);
            }
            ((InterfaceC37478d) new C33346i().m135176k(new C12326d(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.fanya.ui.c
                @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
                /* renamed from: a */
                public final void mo25642a() {
                    this.f45151a.m47696M9(index, scroe, reason);
                }
            })).m135169d(C32535s.a.f125886a, "https://mobilelearn.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154186u0(arrayList.toString(), this.f42404k.f23564id, this.f42403j.f23564id, scroe, "COURSEID", "courseId", reason).observe(this, new C12325c(index, scroe));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: O9 */
    public final void m47698O9() {
        if (this.f42400g.isEmpty()) {
            this.f42413t.setTextColor(Color.parseColor("#999999"));
            this.f42414u.setTextColor(Color.parseColor("#999999"));
            this.f42413t.setBackgroundColor(Color.parseColor("#f7f7f7"));
            this.f42414u.setBackgroundColor(Color.parseColor("#f7f7f7"));
            this.f42413t.setClickable(false);
            this.f42414u.setClickable(false);
            return;
        }
        this.f42413t.setTextColor(getResources().getColor(C8207R.color.white));
        this.f42414u.setTextColor(getResources().getColor(C8207R.color.white));
        this.f42413t.setBackgroundColor(Color.parseColor("#fb362d"));
        this.f42414u.setBackgroundColor(Color.parseColor("#74a3e0"));
        this.f42413t.setClickable(true);
        this.f42414u.setClickable(true);
    }

    /* renamed from: P9 */
    public final void m47699P9() {
        List<ClassManageStudent> list = this.f42400g;
        int size = list != null ? list.size() : 0;
        if (size <= 0 || size != this.f42398e.size()) {
            this.f42401h.getLeftAction2().setText(C8207R.string.grouplist_SelectAll);
        } else {
            this.f42401h.getLeftAction2().setText(C8207R.string.grouplist_CancelAll);
        }
    }

    /* renamed from: T9 */
    public final String m47702T9() {
        if (this.f42400g.isEmpty()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder(this.f42400g.get(0).getPersonId());
        if (this.f42400g.size() > 1) {
            for (int i11 = 1; i11 < this.f42400g.size(); i11++) {
                sb2.append(",");
                sb2.append(this.f42400g.get(i11).getPersonId());
            }
        }
        return sb2.toString();
    }

    /* renamed from: U9 */
    public final String m47703U9() {
        if (this.f42400g.isEmpty()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder(this.f42400g.get(0).getUid());
        if (this.f42400g.size() > 1) {
            for (int i11 = 1; i11 < this.f42400g.size(); i11++) {
                sb2.append(",");
                sb2.append(this.f42400g.get(i11).getUid());
            }
        }
        return sb2.toString();
    }

    /* renamed from: ga */
    public final boolean m47708ga() {
        return this.f42405l == 1;
    }

    /* renamed from: ha */
    public final boolean m47709ha() {
        return this.f42405l == 3;
    }

    /* renamed from: ia */
    public final boolean m47710ia() {
        return this.f42405l == 2;
    }

    /* renamed from: ja */
    public final boolean m47711ja() {
        return this.f42393B == 1;
    }

    /* renamed from: la */
    public final void m47712la(final boolean refresh) {
        String strM164715U;
        ClassManageGroup classManageGroup;
        ClassManageGroup classManageGroup2;
        int i11 = this.f42406m;
        int i12 = (i11 < 1 || refresh) ? 1 : i11 + 1;
        long groupId = 0;
        if (C26117w.m106867s(this.f42419z)) {
            String str = this.f42404k.f23564id;
            String str2 = this.f42403j.f23564id;
            if (!m47708ga() && !m47709ha() && (classManageGroup2 = this.f42409p) != null) {
                groupId = classManageGroup2.getGroupId();
            }
            int i13 = this.f42409p == null ? 1 : 0;
            ClazzGroupPlan clazzGroupPlan = this.f42416w;
            strM164715U = C40492a.m164715U(str, str2, groupId, i12, Integer.MAX_VALUE, i13, "0", clazzGroupPlan != null ? clazzGroupPlan.getGroupPlanId() : "");
        } else {
            String str3 = this.f42404k.f23564id;
            String str4 = this.f42403j.f23564id;
            if (!m47708ga() && !m47709ha() && (classManageGroup = this.f42409p) != null) {
                groupId = classManageGroup.getGroupId();
            }
            int i14 = this.f42409p == null ? 1 : 0;
            String str5 = this.f42419z;
            ClazzGroupPlan clazzGroupPlan2 = this.f42416w;
            strM164715U = C40492a.m164715U(str3, str4, groupId, i12, Integer.MAX_VALUE, i14, str5, clazzGroupPlan2 != null ? clazzGroupPlan2.getGroupPlanId() : "");
        }
        ((InterfaceC37478d) new C33346i().m135176k(new C12333k(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.fanya.ui.d
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f45157a.m47712la(refresh);
            }
        })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154072F1(strM164715U).observe(this, new C12332j(refresh));
    }

    /* renamed from: ra */
    public final void m47713ra() {
        if (this.f42394C) {
            this.f42400g.clear();
        } else {
            this.f42400g.clear();
            this.f42400g.addAll(this.f42398e);
        }
        this.f42408o.notifyDataSetChanged();
        m47698O9();
        m47699P9();
        this.f42394C = !this.f42394C;
    }

    /* renamed from: sa */
    public final void m47714sa() {
        String[] strArr = {"0"};
        int[] iArr = {10};
        EditStudentScoreCustomerDialog editStudentScoreCustomerDialog = new EditStudentScoreCustomerDialog(getContext());
        editStudentScoreCustomerDialog.m50913C(new DialogInterfaceOnClickListenerC12323a(strArr, iArr, editStudentScoreCustomerDialog));
        editStudentScoreCustomerDialog.show();
        editStudentScoreCustomerDialog.m50917G(strArr[0]);
        editStudentScoreCustomerDialog.m50912B(new DialogInterfaceOnClickListenerC12324b(iArr, strArr, editStudentScoreCustomerDialog));
    }

    /* renamed from: ea */
    private boolean m47670ea() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return false;
        }
        this.f42403j = (Clazz) arguments.getParcelable("class");
        this.f42404k = (Course) arguments.getParcelable("course");
        this.f42415v = (ClassManageInfo) arguments.getParcelable("classInfo");
        this.f42416w = (ClazzGroupPlan) arguments.getParcelable("groupPlan");
        this.f42393B = arguments.getInt("from");
        this.f42405l = arguments.getInt("mode");
        if (!m47708ga() && !m47710ia()) {
            if (m47709ha() && this.f42415v == null) {
                return false;
            }
        } else {
            this.f42409p = (ClassManageGroup) arguments.getParcelable("group");
        }
        if (this.f42403j == null || this.f42404k == null) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: na */
    public void m47679na(Result result) {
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

    /* renamed from: N9 */
    public final void m47697N9() {
        if (!m47708ga() && !m47710ia()) {
            if (m47709ha()) {
                m47674ka();
                return;
            }
            return;
        }
        m47712la(true);
    }

    /* renamed from: Q9 */
    public final void m47700Q9() {
        if (m47708ga()) {
            if (getActivity() instanceof AddClassGroupMemberSearchActivity) {
                m47715ta();
                return;
            }
            if (this.f42400g.isEmpty()) {
                this.f42401h.getRightAction().setTextColor(Color.parseColor(WheelView.f45511y));
                this.f42401h.getRightAction().setText(getString(C8207R.string.finish));
                this.f42401h.getRightAction().setClickable(false);
                return;
            }
            this.f42401h.getRightAction().setTextColor(Color.parseColor(WheelView.f45509w));
            this.f42401h.getRightAction().setText(getString(C8207R.string.finish) + "(" + this.f42400g.size() + ")");
            this.f42401h.getRightAction().setClickable(true);
        }
    }

    /* renamed from: R9 */
    public final void m47701R9() {
        ClassManageGroup classManageGroup;
        m47681oa();
        if (this.f42398e.isEmpty() && this.f42399f.isEmpty()) {
            if (m47708ga()) {
                this.f42410q.setText(C8207R.string.class_manager_class_group_no_extra_member);
            } else if (m47710ia() && (classManageGroup = this.f42409p) != null && classManageGroup.getGroupId() == 0) {
                this.f42410q.setText(C8207R.string.class_manager_class_group_no_extra_member);
            } else if (this.f42409p == null) {
                this.f42410q.setText(C8207R.string.class_manager_class_current_no_students);
            } else {
                this.f42410q.setText(C8207R.string.class_manager_class_group_no_member);
            }
            this.f42410q.setVisibility(0);
            return;
        }
        this.f42410q.setVisibility(8);
    }

    /* renamed from: W9 */
    public final void m47704W9(CourseBaseResponse data) {
        if (data.getResult() == 1) {
            this.f42417x = true;
            C6518a.m23606k(getActivity(), getResources().getString(C8207R.string.add_success)).m23623s();
            if (m47708ga()) {
                m47695L9();
                return;
            } else {
                if (!m47710ia()) {
                    m47709ha();
                    return;
                }
                return;
            }
        }
        C6518a.m23606k(getActivity(), data.getMsg()).m23623s();
    }

    /* renamed from: X9 */
    public final void m47705X9(Result data) {
        if (data.getStatus() == 1) {
            ClassManageInfo classManageInfo = (ClassManageInfo) data.getData();
            this.f42415v = classManageInfo;
            if (classManageInfo != null) {
                List<ClassManageGroup> group = classManageInfo.getGroup();
                if (group != null && !group.isEmpty()) {
                    this.f42399f.clear();
                    ClassManageGroup classManageGroup = new ClassManageGroup();
                    classManageGroup.setType(1);
                    this.f42399f.add(classManageGroup);
                    this.f42399f.addAll(group);
                }
                if (this.f42415v.getStudentCount() > 0) {
                    m47712la(true);
                }
            }
        }
    }

    /* renamed from: Y9 */
    public final void m47706Y9(CourseBaseResponse data) {
        if (data.isStatus()) {
            this.f42417x = true;
            if (m47710ia()) {
                m47685qa();
                return;
            } else {
                if (m47709ha()) {
                    m47683pa();
                    return;
                }
                return;
            }
        }
        C6518a.m23606k(getContext(), data.getMsg()).m23623s();
    }

    /* renamed from: Z9 */
    public final void m47707Z9(Result data) {
        if (data.getStatus() == 1) {
            ClassStudentListData classStudentListData = (ClassStudentListData) data.getData();
            if (classStudentListData != null) {
                this.f42406m = classStudentListData.getPage();
                this.f42419z = classStudentListData.getLastClazzPersonId();
                List<T> list = classStudentListData.getList();
                if (this.f42406m <= 1) {
                    this.f42398e.clear();
                    if (m47709ha() && list != 0 && !list.isEmpty()) {
                        ClassManageStudent classManageStudent = new ClassManageStudent();
                        classManageStudent.setType(1);
                        this.f42398e.add(classManageStudent);
                    }
                }
                this.f42398e.addAll(list);
                m47701R9();
                this.f42408o.notifyDataSetChanged();
                if (this.f42406m >= classStudentListData.getPageCount()) {
                    this.f42402i.m131417o(false, false);
                    this.f42411r.mo31685g(false, false);
                    return;
                } else {
                    this.f42402i.m131417o(false, true);
                    this.f42411r.mo31685g(false, true);
                    return;
                }
            }
            return;
        }
        this.f42418y.setVisibility(0);
        this.f42418y.setOnClickListener(new ViewOnClickListenerC12334l());
        C6518a.m23606k(getActivity(), data.getMessage()).m23623s();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 65280) {
            if (resultCode == -1) {
                this.f42417x = true;
                if (m47710ia() || m47709ha()) {
                    m47685qa();
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 65281 && resultCode == -1 && m47708ga()) {
            getActivity().setResult(-1);
            getActivity().finish();
        }
    }

    @Override // p509d9.InterfaceC32467c
    public boolean onBackPressed() {
        m47695L9();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        if (!m47670ea()) {
            getActivity().finish();
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        View viewInflate = inflater.inflate(C8207R.layout.fragment_class_manage_choose_edit_students, (ViewGroup) null);
        m47671fa(viewInflate);
        m47666aa();
        m47669da();
        if (!m47711ja()) {
            m47697N9();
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

    /* renamed from: ta */
    public final void m47715ta() {
        ((AddClassGroupMemberSearchActivity) getActivity()).m47625s5(this.f42400g);
    }
}
