package com.chaoxing.mobile.fanya.p229ui;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.os.Handler;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.aphone.C6934g;
import com.chaoxing.fanya.common.model.ClassStudentListData;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.app.InterfaceC8100a;
import com.chaoxing.library.app.InterfaceC8101b;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.LoadMoreFooter;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.course.bean.ClazzGroupPlan;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.fanya.CourseAuthority;
import com.chaoxing.mobile.fanya.model.ClassManageGroup;
import com.chaoxing.mobile.fanya.model.ClassManageInfo;
import com.chaoxing.mobile.fanya.model.ClassManageStudent;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
import com.chaoxing.mobile.fanya.model.StudentIntegral;
import com.chaoxing.mobile.fanya.p229ui.TeacherClassManageAdapter;
import com.chaoxing.mobile.fanya.persistence.C12314h;
import com.chaoxing.mobile.fanya.view.C13268a;
import com.chaoxing.mobile.fanya.view.EditStudentScoreCustomerDialog;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.fanya.viewmodel.ClassStudentListViewModel;
import com.chaoxing.mobile.resource.flower.C21127j;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.chaoxing.mobile.study.course.AbstractC22114a;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.mobile.webapp.jsprotocal.web.C23252g;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.C26167c;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import de.C32518b;
import de.C32535s;
import ge.C33346i;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import m30.C37624f;
import m30.C37625g;
import m30.C37627i;
import m30.InterfaceC37623e;
import m30.InterfaceC37626h;
import ml.C37768e;
import org.json.JSONArray;
import org.json.JSONObject;
import p1063wv.C41243d;
import p509d9.InterfaceC32467c;
import p678j9.C35109t;
import p746lm.InterfaceC37478d;
import p921rh.C39569b;
import p963tb.C40267b;
import p983ub.C40492a;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ClassStudentListFragment extends BaseFragment implements InterfaceC32467c {

    /* renamed from: M */
    public static final int f43061M = 65280;

    /* renamed from: N */
    public static final int f43062N = 65024;

    /* renamed from: O */
    public static final int f43063O = 65025;

    /* renamed from: P */
    public static final int f43064P = 65026;

    /* renamed from: Q */
    public static final int f43065Q = 65027;

    /* renamed from: R */
    public static final int f43066R = 65040;

    /* renamed from: S */
    public static final String f43067S = "from";

    /* renamed from: T */
    public static final String f43068T = "searchMore";

    /* renamed from: U */
    public static final int f43069U = 20;

    /* renamed from: A */
    public CourseAuthority f43070A;

    /* renamed from: B */
    public C21127j f43071B;

    /* renamed from: D */
    public ClassStudentListViewModel f43073D;

    /* renamed from: F */
    public ClassManageStudent f43075F;

    /* renamed from: e */
    public Clazz f43082e;

    /* renamed from: f */
    public Course f43083f;

    /* renamed from: g */
    public View f43084g;

    /* renamed from: h */
    public TextView f43085h;

    /* renamed from: i */
    public Button f43086i;

    /* renamed from: j */
    public SwipeRecyclerView f43087j;

    /* renamed from: k */
    public View f43088k;

    /* renamed from: l */
    public int f43089l;

    /* renamed from: m */
    public ClassManageGroup f43090m;

    /* renamed from: n */
    public View f43091n;

    /* renamed from: o */
    public int f43092o;

    /* renamed from: p */
    public String f43093p;

    /* renamed from: r */
    public TeacherClassManageAdapter f43095r;

    /* renamed from: t */
    public int f43097t;

    /* renamed from: u */
    public ClassManageInfo f43098u;

    /* renamed from: v */
    public ClazzGroupPlan f43099v;

    /* renamed from: w */
    public TextView f43100w;

    /* renamed from: x */
    public LoadMoreFooter f43101x;

    /* renamed from: z */
    public String f43103z;

    /* renamed from: q */
    public ArrayList<ClassManageStudent> f43094q = new ArrayList<>();

    /* renamed from: s */
    public boolean f43096s = false;

    /* renamed from: y */
    public Handler f43102y = new Handler();

    /* renamed from: C */
    public int f43072C = 0;

    /* renamed from: E */
    public boolean f43074E = false;

    /* renamed from: G */
    public InterfaceC37623e f43076G = new C12551k();

    /* renamed from: H */
    public InterfaceC37626h f43077H = new C12564x();

    /* renamed from: I */
    public Paint f43078I = new Paint();

    /* renamed from: J */
    public SwipeRecyclerView.InterfaceC32249g f43079J = new C12542d0();

    /* renamed from: K */
    public TeacherClassManageAdapter.InterfaceC13028j f43080K = new C12548h();

    /* renamed from: L */
    public InterfaceC8101b f43081L = new C12563w();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassStudentListFragment$a */
    public class C12535a extends RecyclerView.OnScrollListener {
        public C12535a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            ClassStudentListFragment.this.m48519Wa();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassStudentListFragment$a0 */
    public class C12536a0 implements InterfaceC39534f<String> {

        /* renamed from: a */
        public final /* synthetic */ ClassManageStudent f43105a;

        public C12536a0(final ClassManageStudent val$student) {
            this.f43105a = val$student;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            try {
                if (response.m160417g()) {
                    JSONObject jSONObject = new JSONObject(response.m160413a());
                    boolean zOptBoolean = jSONObject.optBoolean("status", false);
                    jSONObject.optString("msg");
                    if (zOptBoolean) {
                        this.f43105a.setRole(4);
                        ClassStudentListFragment.this.f43095r.notifyDataSetChanged();
                    } else {
                        C6518a.m23606k(ClassStudentListFragment.this.getContext(), "无权限操作").m23623s();
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassStudentListFragment$b */
    public class C12537b implements Observer<C32518b<Result>> {
        public C12537b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                if (ClassStudentListFragment.this.f43092o < 1) {
                    ClassStudentListFragment.this.f43088k.setVisibility(0);
                    return;
                } else {
                    ClassStudentListFragment.this.f43088k.setVisibility(8);
                    return;
                }
            }
            if (apiResponse.m132376g()) {
                ClassStudentListFragment.this.f43088k.setVisibility(8);
                ClassStudentListFragment.this.m48571Da(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                ClassStudentListFragment.this.f43088k.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassStudentListFragment$b0 */
    public class C12538b0 extends AbstractC22114a<String> {
        public C12538b0(Fragment fragment, InterfaceC22118e callback) {
            super(fragment, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public String mo25639c(String json) throws IOException {
            return json;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassStudentListFragment$c */
    public class C12539c extends AbstractC22114a<Result> {
        public C12539c(Fragment fragment, InterfaceC22118e callback) {
            super(fragment, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            Result result = new Result();
            result.setRawData(json);
            ClassStudentListFragment.this.m48515Ua(result);
            return result;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassStudentListFragment$c0 */
    public class ViewOnClickListenerC12540c0 implements View.OnClickListener {
        public ViewOnClickListenerC12540c0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ClassStudentListFragment.this.m48586za();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassStudentListFragment$d */
    public class C12541d implements Observer<C32518b<Result>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f43111a;

        public C12541d(final boolean val$refresh) {
            this.f43111a = val$refresh;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                if (ClassStudentListFragment.this.f43092o >= 1 && !this.f43111a) {
                    ClassStudentListFragment.this.f43088k.setVisibility(8);
                    return;
                } else {
                    ClassStudentListFragment.this.f43088k.setVisibility(0);
                    return;
                }
            }
            if (apiResponse.m132376g()) {
                ClassStudentListFragment.this.f43088k.setVisibility(8);
                ClassStudentListFragment.this.m48571Da(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                ClassStudentListFragment.this.f43088k.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassStudentListFragment$d0 */
    public class C12542d0 implements SwipeRecyclerView.InterfaceC32249g {
        public C12542d0() {
        }

        @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32249g
        /* renamed from: b */
        public void mo26576b() throws UnsupportedEncodingException {
            ClassStudentListFragment.this.f43101x.mo31684f();
            if (ClassStudentListFragment.this.m48573La()) {
                ClassStudentListFragment.this.m48522Ya();
            } else {
                ClassStudentListFragment.this.m48575Na(false);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassStudentListFragment$e */
    public class C12543e extends AbstractC22114a<Result> {
        public C12543e(Fragment fragment, InterfaceC22118e callback) {
            super(fragment, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            Result result = new Result();
            result.setRawData(json);
            ClassStudentListFragment.this.m48515Ua(result);
            return result;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassStudentListFragment$e0 */
    public class ViewOnClickListenerC12544e0 implements View.OnClickListener {
        public ViewOnClickListenerC12544e0() {
        }

        public /* synthetic */ ViewOnClickListenerC12544e0(ClassStudentListFragment classStudentListFragment, C12551k c12551k) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.btnLeft) {
                ClassStudentListFragment.this.onBackPressed();
            } else if (id2 == C8207R.id.btnRight) {
                if (ClassStudentListFragment.this.f43090m.getGroupId() == 0) {
                    ClassStudentListFragment.this.m48585ra();
                } else {
                    ClassStudentListFragment.this.m48517Va();
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassStudentListFragment$f */
    public class C12545f implements Observer<C35109t<DataModel<List<StudentIntegral>>>> {
        public C12545f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C35109t<DataModel<List<StudentIntegral>>> response) {
            List<StudentIntegral> data;
            if (response.isSuccessful() && (data = response.m139286g().getData()) != null && !data.isEmpty()) {
                ClassStudentListFragment.this.m48536hb(data);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassStudentListFragment$f0 */
    public static class C12546f0 {

        /* renamed from: a */
        public static final int f43117a = 1;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassStudentListFragment$g */
    public class C12547g extends ClickableSpan {
        public C12547g() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            ClassStudentListFragment.this.m48535ha();
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            super.updateDrawState(ds2);
            ds2.setUnderlineText(false);
            ds2.setColor(Color.parseColor("#0099ff"));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassStudentListFragment$h */
    public class C12548h implements TeacherClassManageAdapter.InterfaceC13028j {
        @Override // com.chaoxing.mobile.fanya.p229ui.TeacherClassManageAdapter.InterfaceC13028j
        /* renamed from: i */
        public CourseAuthority mo48601i() {
            return null;
        }

        public C12548h() {
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.TeacherClassManageAdapter.InterfaceC13028j
        /* renamed from: a */
        public ClassManageInfo mo48593a() {
            return ClassStudentListFragment.this.f43098u;
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.TeacherClassManageAdapter.InterfaceC13028j
        /* renamed from: b */
        public void mo48594b(ClassManageStudent student) {
            ClassStudentListFragment.this.m48539j8(student.getUid());
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.TeacherClassManageAdapter.InterfaceC13028j
        /* renamed from: c */
        public void mo48595c(ClassManageStudent student) {
            if (student == null) {
                return;
            }
            ClassStudentListFragment.this.m48530eb(student);
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.TeacherClassManageAdapter.InterfaceC13028j
        /* renamed from: d */
        public UserFlower mo48596d(ClassManageStudent person) {
            return ClassStudentListFragment.this.m48567ya(person);
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.TeacherClassManageAdapter.InterfaceC13028j
        /* renamed from: g */
        public void mo48599g(ClassManageStudent student) {
            if (student == null) {
                return;
            }
            ClassStudentListFragment.this.m48513Ta(student);
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.TeacherClassManageAdapter.InterfaceC13028j
        /* renamed from: f */
        public void mo48598f(ClassManageGroup group) {
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.TeacherClassManageAdapter.InterfaceC13028j
        /* renamed from: h */
        public void mo48600h(ClassManageGroup group) {
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.TeacherClassManageAdapter.InterfaceC13028j
        /* renamed from: k */
        public void mo48603k(ClassManageGroup group) {
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.TeacherClassManageAdapter.InterfaceC13028j
        /* renamed from: e */
        public void mo48597e() {
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.TeacherClassManageAdapter.InterfaceC13028j
        /* renamed from: j */
        public void mo48602j() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassStudentListFragment$i */
    public class DialogInterfaceOnClickListenerC12549i implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String[] f43120a;

        /* renamed from: b */
        public final /* synthetic */ int[] f43121b;

        /* renamed from: c */
        public final /* synthetic */ EditStudentScoreCustomerDialog f43122c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.fanya.ui.ClassStudentListFragment$i$a */
        public class a implements C13268a.c {
            public a() {
            }

            @Override // com.chaoxing.mobile.fanya.view.C13268a.c
            /* renamed from: a */
            public void mo45515a(int index, String item) {
                if (C26117w.m106867s(item)) {
                    return;
                }
                DialogInterfaceOnClickListenerC12549i dialogInterfaceOnClickListenerC12549i = DialogInterfaceOnClickListenerC12549i.this;
                dialogInterfaceOnClickListenerC12549i.f43120a[0] = item;
                dialogInterfaceOnClickListenerC12549i.f43121b[0] = index;
                dialogInterfaceOnClickListenerC12549i.f43122c.m50917G(item);
            }

            @Override // com.chaoxing.mobile.fanya.view.C13268a.c
            public void onDismiss() {
            }
        }

        public DialogInterfaceOnClickListenerC12549i(final String[] val$scoreItem, final int[] val$scoreIndex, final EditStudentScoreCustomerDialog val$editStudentScoreCustomerDialog) {
            this.f43120a = val$scoreItem;
            this.f43121b = val$scoreIndex;
            this.f43122c = val$editStudentScoreCustomerDialog;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            List<String> listM48555sa = ClassStudentListFragment.this.m48555sa();
            C13268a c13268a = new C13268a(ClassStudentListFragment.this.getContext());
            c13268a.m51008f(3);
            c13268a.m51007e(listM48555sa);
            c13268a.m51010h(listM48555sa.size() / 2);
            c13268a.m51009g(new a());
            c13268a.m51012j();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassStudentListFragment$j */
    public class DialogInterfaceOnClickListenerC12550j implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ClassManageStudent f43125a;

        /* renamed from: b */
        public final /* synthetic */ int[] f43126b;

        /* renamed from: c */
        public final /* synthetic */ String[] f43127c;

        /* renamed from: d */
        public final /* synthetic */ EditStudentScoreCustomerDialog f43128d;

        public DialogInterfaceOnClickListenerC12550j(final ClassManageStudent val$student, final int[] val$scoreIndex, final String[] val$scoreItem, final EditStudentScoreCustomerDialog val$editStudentScoreCustomerDialog) {
            this.f43125a = val$student;
            this.f43126b = val$scoreIndex;
            this.f43127c = val$scoreItem;
            this.f43128d = val$editStudentScoreCustomerDialog;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ClassStudentListFragment.this.m48544la(this.f43125a, this.f43126b[0], this.f43127c[0], this.f43128d.m50926t());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassStudentListFragment$k */
    public class C12551k implements InterfaceC37623e {
        public C12551k() {
        }

        @Override // m30.InterfaceC37623e
        /* renamed from: a7 */
        public void mo23861a7(C37625g menuBridge, int position) {
            if (!CommonUtils.isFastClick()) {
                Object item = ClassStudentListFragment.this.f43095r.getItem(position);
                if (item instanceof ClassManageStudent) {
                    ClassManageStudent classManageStudent = (ClassManageStudent) item;
                    int iM154651c = menuBridge.m154651c();
                    if (classManageStudent.getType() != 1) {
                        if (ClassStudentListFragment.this.f43072C == 0) {
                            ClassStudentListFragment.this.m48526bb(classManageStudent);
                            menuBridge.m154649a();
                            return;
                        }
                        if (ClassStudentListFragment.this.f43072C == 2) {
                            if (classManageStudent.getRole() == 3 || classManageStudent.getRole() == 4) {
                                if (iM154651c == 0) {
                                    ClassStudentListFragment.this.m48546ma(classManageStudent);
                                    menuBridge.m154649a();
                                    return;
                                } else {
                                    if (iM154651c == 1) {
                                        ClassStudentListFragment.this.m48526bb(classManageStudent);
                                        menuBridge.m154649a();
                                        return;
                                    }
                                    return;
                                }
                            }
                            return;
                        }
                        if (ClassStudentListFragment.this.f43072C == 1) {
                            if (ClassStudentListFragment.this.f43090m.getGroupId() == 0) {
                                ClassStudentListFragment.this.m48504Oa(classManageStudent);
                                menuBridge.m154649a();
                                return;
                            }
                            if (iM154651c == 0) {
                                ClassStudentListFragment.this.m48504Oa(classManageStudent);
                                menuBridge.m154649a();
                            } else if (iM154651c == 1) {
                                ClassStudentListFragment.this.f43075F = classManageStudent;
                                ClassStudentListFragment.this.m48577Xa(classManageStudent);
                                menuBridge.m154649a();
                            } else if (iM154651c == 2) {
                                ClassStudentListFragment.this.m48580cb(classManageStudent);
                                menuBridge.m154649a();
                            }
                        }
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassStudentListFragment$l */
    public class C12552l implements Observer<C32518b<CourseBaseResponse>> {

        /* renamed from: a */
        public final /* synthetic */ int f43131a;

        /* renamed from: b */
        public final /* synthetic */ ClassManageStudent f43132b;

        /* renamed from: c */
        public final /* synthetic */ String f43133c;

        public C12552l(final int val$index, final ClassManageStudent val$student, final String val$scroe) {
            this.f43131a = val$index;
            this.f43132b = val$student;
            this.f43133c = val$scroe;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                int i11 = this.f43131a;
                if (i11 < 10) {
                    C6518a.m23606k(ClassStudentListFragment.this.getContext(), "正在减分").m23623s();
                } else if (i11 > 10) {
                    C6518a.m23606k(ClassStudentListFragment.this.getContext(), "正在加分").m23623s();
                }
                ClassStudentListFragment.this.f43096s = true;
                ClassStudentListFragment.this.f43074E = true;
                return;
            }
            if (apiResponse.m132376g()) {
                ClassStudentListFragment.this.f43088k.setVisibility(8);
                ClassStudentListFragment.this.m48483Aa(apiResponse.f125855c, this.f43132b, this.f43133c);
            } else if (apiResponse.m132373d()) {
                ClassStudentListFragment.this.f43088k.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassStudentListFragment$m */
    public class C12553m extends AbstractC22114a<CourseBaseResponse> {
        public C12553m(Fragment fragment, InterfaceC22118e callback) {
            super(fragment, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse mo25639c(String json) throws IOException {
            return (CourseBaseResponse) C41243d.m166798a().m107935r(json, CourseBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassStudentListFragment$n */
    public class DialogInterfaceOnClickListenerC12554n implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ClassManageStudent f43136a;

        public DialogInterfaceOnClickListenerC12554n(final ClassManageStudent val$student) {
            this.f43136a = val$student;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ClassStudentListFragment.this.m48550oa(this.f43136a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassStudentListFragment$o */
    public class DialogInterfaceOnClickListenerC12555o implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ClassManageStudent f43138a;

        public DialogInterfaceOnClickListenerC12555o(final ClassManageStudent val$student) {
            this.f43138a = val$student;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ClassStudentListFragment.this.m48576Pa(this.f43138a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassStudentListFragment$p */
    public class C12556p implements Observer<C32518b<CourseBaseResponse>> {

        /* renamed from: a */
        public final /* synthetic */ ClassManageStudent f43140a;

        public C12556p(final ClassManageStudent val$student) {
            this.f43140a = val$student;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                ClassStudentListFragment.this.f43088k.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                ClassStudentListFragment.this.f43088k.setVisibility(8);
                ClassStudentListFragment.this.m48570Ca(apiResponse.f125855c, this.f43140a);
            } else if (apiResponse.m132373d()) {
                ClassStudentListFragment.this.f43088k.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassStudentListFragment$q */
    public class C12557q extends AbstractC22114a<CourseBaseResponse> {
        public C12557q(Fragment fragment, InterfaceC22118e callback) {
            super(fragment, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse mo25639c(String json) throws IOException {
            return (CourseBaseResponse) C41243d.m166798a().m107935r(json, CourseBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassStudentListFragment$r */
    public class C12558r implements Observer<C32518b<CourseBaseResponse>> {

        /* renamed from: a */
        public final /* synthetic */ ClassManageStudent f43143a;

        public C12558r(final ClassManageStudent val$student) {
            this.f43143a = val$student;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                ClassStudentListFragment.this.f43088k.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                ClassStudentListFragment.this.f43088k.setVisibility(8);
                ClassStudentListFragment.this.m48569Ba(this.f43143a, apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                ClassStudentListFragment.this.f43088k.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassStudentListFragment$s */
    public class C12559s extends AbstractC22114a<CourseBaseResponse> {
        public C12559s(Fragment fragment, InterfaceC22118e callback) {
            super(fragment, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse mo25639c(String json) throws IOException {
            return (CourseBaseResponse) C41243d.m166798a().m107935r(json, CourseBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassStudentListFragment$t */
    public class C12560t implements C26167c.e {

        /* renamed from: a */
        public final /* synthetic */ C26167c f43146a;

        public C12560t(final C26167c val$pwMenu) {
            this.f43146a = val$pwMenu;
        }

        @Override // com.fanzhou.widget.C26167c.e
        public void onClickItem(String item) {
            this.f43146a.m107252f();
            ClassStudentListFragment.this.m48509Ra(item);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassStudentListFragment$u */
    public class C12561u implements C21127j.b {
        public C12561u() {
        }

        @Override // com.chaoxing.mobile.resource.flower.C21127j.b
        /* renamed from: a */
        public void mo26400a() {
            ClassStudentListFragment.this.f43095r.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassStudentListFragment$v */
    public class DialogInterfaceOnClickListenerC12562v implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ClassManageStudent f43149a;

        public DialogInterfaceOnClickListenerC12562v(final ClassManageStudent val$student) {
            this.f43149a = val$student;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ClassStudentListFragment.this.m48578Za(this.f43149a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassStudentListFragment$w */
    public class C12563w implements InterfaceC8101b {
        public C12563w() {
        }

        @Override // com.chaoxing.library.app.InterfaceC8101b
        /* renamed from: J3 */
        public void mo27068J3(Activity activity, int what, Bundle message) {
            if (what != 14720 || message == null) {
                return;
            }
            try {
                String string = message.getString("value");
                if (C26117w.m106867s(string)) {
                    return;
                }
                JSONObject jSONObject = new JSONObject(string);
                String strOptString = jSONObject.optString("typeflag");
                String strOptString2 = jSONObject.optString(C39569b.a.f143600m);
                if (C26117w.m106852d(C23252g.f85761n, strOptString)) {
                    JSONObject jSONObject2 = new JSONObject(strOptString2);
                    String strOptString3 = jSONObject2.optString("uid");
                    jSONObject2.optString("loginName");
                    String strOptString4 = jSONObject2.optString("integral");
                    Iterator it = ClassStudentListFragment.this.f43094q.iterator();
                    while (it.hasNext()) {
                        ClassManageStudent classManageStudent = (ClassManageStudent) it.next();
                        if (C26117w.m106852d(classManageStudent.getUid(), strOptString3)) {
                            classManageStudent.setIntegral(Integer.parseInt(strOptString4));
                            ClassStudentListFragment.this.f43095r.notifyDataSetChanged();
                            return;
                        }
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassStudentListFragment$x */
    public class C12564x implements InterfaceC37626h {
        public C12564x() {
        }

        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public void mo23860a(C37624f swipeLeftMenu, C37624f swipeRightMenu, int position) {
            int itemViewType = ClassStudentListFragment.this.f43095r.getItemViewType(position);
            Object item = ClassStudentListFragment.this.f43095r.getItem(position);
            if (ClassStudentListFragment.this.f43070A == null || ClassStudentListFragment.this.f43070A.getClazzManage() != 1) {
                return;
            }
            if (itemViewType == TeacherClassManageAdapter.ITEM_TYPE.ITEM_TYPE_STUDENT_SLIDE_DELETE.ordinal()) {
                ClassStudentListFragment classStudentListFragment = ClassStudentListFragment.this;
                swipeRightMenu.m154641a(classStudentListFragment.m48561va(classStudentListFragment.getString(C8207R.string.delete_student_from_class), ClassStudentListFragment.this.getResources().getColor(C8207R.color.common_delete)));
                return;
            }
            if (itemViewType == TeacherClassManageAdapter.ITEM_TYPE.ITEM_TYPE_STUDENT_SLIDE_SETTING_DELETE.ordinal()) {
                ClassStudentListFragment classStudentListFragment2 = ClassStudentListFragment.this;
                swipeRightMenu.m154641a(classStudentListFragment2.m48561va(classStudentListFragment2.getString(C8207R.string.class_manager_setting_assistant), ClassStudentListFragment.this.getResources().getColor(C8207R.color.common_stick)));
                ClassStudentListFragment classStudentListFragment3 = ClassStudentListFragment.this;
                swipeRightMenu.m154641a(classStudentListFragment3.m48561va(classStudentListFragment3.getString(C8207R.string.delete_student_from_class), ClassStudentListFragment.this.getResources().getColor(C8207R.color.common_delete)));
                return;
            }
            if (itemViewType == TeacherClassManageAdapter.ITEM_TYPE.ITEM_TYPE_STUDENT_SLIDE_CANCEL_DELETE.ordinal()) {
                ClassStudentListFragment classStudentListFragment4 = ClassStudentListFragment.this;
                swipeRightMenu.m154641a(classStudentListFragment4.m48561va(classStudentListFragment4.getString(C8207R.string.class_manager_cancel_assistant), ClassStudentListFragment.this.getResources().getColor(C8207R.color.common_stick)));
                ClassStudentListFragment classStudentListFragment5 = ClassStudentListFragment.this;
                swipeRightMenu.m154641a(classStudentListFragment5.m48561va(classStudentListFragment5.getString(C8207R.string.delete_student_from_class), ClassStudentListFragment.this.getResources().getColor(C8207R.color.common_delete)));
                return;
            }
            if (itemViewType == TeacherClassManageAdapter.ITEM_TYPE.ITEM_TYPE_STUDENT_SLIDE_MOVE.ordinal()) {
                if (ClassStudentListFragment.this.f43090m.getGroupId() == 0) {
                    ClassStudentListFragment classStudentListFragment6 = ClassStudentListFragment.this;
                    swipeRightMenu.m154641a(classStudentListFragment6.m48561va(classStudentListFragment6.getString(C8207R.string.common_move), ClassStudentListFragment.this.getResources().getColor(C8207R.color.common_stick)));
                    return;
                }
                ClassStudentListFragment classStudentListFragment7 = ClassStudentListFragment.this;
                swipeRightMenu.m154641a(classStudentListFragment7.m48561va(classStudentListFragment7.getString(C8207R.string.common_move), ClassStudentListFragment.this.getResources().getColor(C8207R.color.common_move)));
                if (item instanceof ClassManageStudent) {
                    if (((ClassManageStudent) item).isGroupLeader()) {
                        ClassStudentListFragment classStudentListFragment8 = ClassStudentListFragment.this;
                        swipeRightMenu.m154641a(classStudentListFragment8.m48561va(classStudentListFragment8.getString(C8207R.string.class_cancel_group_leader), ClassStudentListFragment.this.getResources().getColor(C8207R.color.common_stick)));
                    } else {
                        ClassStudentListFragment classStudentListFragment9 = ClassStudentListFragment.this;
                        swipeRightMenu.m154641a(classStudentListFragment9.m48561va(classStudentListFragment9.getString(C8207R.string.class_set_group_leader), ClassStudentListFragment.this.getResources().getColor(C8207R.color.common_stick)));
                    }
                }
                ClassStudentListFragment classStudentListFragment10 = ClassStudentListFragment.this;
                swipeRightMenu.m154641a(classStudentListFragment10.m48561va(classStudentListFragment10.getString(C8207R.string.class_manager_move_out), ClassStudentListFragment.this.getResources().getColor(C8207R.color.common_delete)));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassStudentListFragment$y */
    public class C12565y implements InterfaceC39534f<String> {

        /* renamed from: a */
        public final /* synthetic */ ClassManageStudent f43153a;

        public C12565y(final ClassManageStudent val$student) {
            this.f43153a = val$student;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            try {
                if (response.m160417g()) {
                    JSONObject jSONObject = new JSONObject(response.m160413a());
                    int iOptInt = jSONObject.optInt("result");
                    String strOptString = jSONObject.optString("msg");
                    if (iOptInt == 1) {
                        this.f43153a.setRole(3);
                        ClassStudentListFragment.this.f43095r.notifyDataSetChanged();
                    } else if (!C26117w.m106865q(strOptString)) {
                        C6518a.m23606k(ClassStudentListFragment.this.getContext(), strOptString).m23623s();
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassStudentListFragment$z */
    public class C12566z extends AbstractC22114a<String> {
        public C12566z(Fragment fragment, InterfaceC22118e callback) {
            super(fragment, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public String mo25639c(String json) throws IOException {
            return json;
        }
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        return true;
    }

    /* renamed from: pa */
    public final void m48583pa(String userId) {
        for (int i11 = 0; i11 < this.f43094q.size(); i11++) {
            if (C26117w.m106852d(this.f43094q.get(i11).getUid(), userId)) {
                this.f43094q.remove(i11);
                this.f43090m.setGroupStudentCount(r3.getGroupStudentCount() - 1);
                return;
            }
        }
    }

    /* renamed from: qa */
    public final void m48584qa(ClassManageStudent student) {
        for (int i11 = 0; i11 < this.f43094q.size(); i11++) {
            if (C26117w.m106852d(this.f43094q.get(i11).getPersonId(), student.getPersonId())) {
                this.f43094q.remove(i11);
                this.f43090m.setGroupStudentCount(r4.getGroupStudentCount() - 1);
                return;
            }
        }
    }

    /* renamed from: Fa */
    private void m48489Fa() {
        this.f43095r = new TeacherClassManageAdapter(getActivity(), null, this.f43094q);
        this.f43087j.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.f43095r.m50253r(this.f43072C);
        this.f43095r.m50252p(this.f43090m);
        if (!m48573La()) {
            m48493Ha();
        }
        m48491Ga();
        this.f43087j.setSwipeMenuCreator(this.f43077H);
        this.f43087j.setOnItemMenuClickListener(this.f43076G);
        this.f43087j.setAdapter(this.f43095r);
        if (m48573La()) {
            return;
        }
        m48579ab(this.f43090m.getGroupStudentCount());
        List<String> listM48563wa = m48563wa();
        if (listM48563wa != null && !listM48563wa.isEmpty()) {
            this.f43086i.setVisibility(0);
            this.f43086i.setCompoundDrawablesWithIntrinsicBounds(C25727R.drawable.icon_group_add, 0, 0, 0);
        }
        m48575Na(true);
    }

    /* renamed from: Ga */
    private void m48491Ga() {
        LoadMoreFooter loadMoreFooter = new LoadMoreFooter(getContext());
        this.f43101x = loadMoreFooter;
        this.f43087j.m131409b(loadMoreFooter);
        this.f43087j.setLoadMoreView(this.f43101x);
        this.f43087j.setAutoLoadMore(true);
        this.f43101x.mo31679a(this.f43079J);
        this.f43087j.setLoadMoreListener(this.f43079J);
        this.f43101x.m31681c();
    }

    /* renamed from: Ia */
    private void m48495Ia() {
        C12551k c12551k = null;
        this.f43084g.setOnClickListener(new ViewOnClickListenerC12544e0(this, c12551k));
        this.f43086i.setOnClickListener(new ViewOnClickListenerC12544e0(this, c12551k));
        this.f43095r.m50254s(this.f43080K);
        this.f43087j.addOnScrollListener(new C12535a());
    }

    /* renamed from: Ka */
    private void m48499Ka(View rootView) {
        this.f43091n = rootView.findViewById(C8207R.id.titleBar);
        if (m48573La()) {
            this.f43091n.setVisibility(8);
        }
        this.f43084g = rootView.findViewById(C8207R.id.btnLeft);
        this.f43085h = (TextView) rootView.findViewById(C8207R.id.tvTitle);
        this.f43086i = (Button) rootView.findViewById(C8207R.id.btnRight);
        if (this.f43090m.getGroupId() == 0) {
            this.f43086i.setText(C8207R.string.common_batch_edit);
            this.f43086i.setTextColor(Color.parseColor(WheelView.f45509w));
        } else {
            ClassManageInfo classManageInfo = this.f43098u;
            if (classManageInfo == null || classManageInfo.getAddStudentBycouseSet() != 1) {
                this.f43086i.setVisibility(8);
            } else {
                this.f43086i.setVisibility(0);
                this.f43086i.setCompoundDrawablesWithIntrinsicBounds(C25727R.drawable.icon_group_add, 0, 0, 0);
            }
        }
        this.f43087j = (SwipeRecyclerView) rootView.findViewById(C8207R.id.rvStudnetlist);
        View viewFindViewById = rootView.findViewById(C8207R.id.pbWait);
        this.f43088k = viewFindViewById;
        viewFindViewById.setVisibility(8);
        TextView textView = (TextView) rootView.findViewById(C8207R.id.tvEmptyMessage);
        this.f43100w = textView;
        textView.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Oa */
    public void m48504Oa(ClassManageStudent student) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("class", this.f43082e);
        bundle.putParcelable("course", this.f43083f);
        bundle.putParcelable("group", this.f43090m);
        bundle.putParcelable("groupPlan", this.f43099v);
        bundle.putString("userId", student.getUid());
        ClassManageChooseGroupActivity.m48070y5(getActivity(), bundle, 65025);
    }

    /* renamed from: Qa */
    public static ClassStudentListFragment m48507Qa(Bundle bundle) {
        ClassStudentListFragment classStudentListFragment = new ClassStudentListFragment();
        classStudentListFragment.setArguments(bundle);
        return classStudentListFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ra */
    public void m48509Ra(String item) {
        if (C26117w.m106852d(item, getString(C8207R.string.class_manager_add_member))) {
            m48535ha();
        } else if (C26117w.m106852d(item, getString(C8207R.string.common_batch_edit))) {
            m48585ra();
        } else if (C26117w.m106852d(item, getString(C8207R.string.class_manage_batch_scoring))) {
            m48537ia();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Wa */
    public void m48519Wa() {
        if (this.f43101x.m31680b()) {
            return;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f43087j.getLayoutManager();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        if (this.f43095r.getItemCount() <= iFindLastVisibleItemPosition - linearLayoutManager.findFirstVisibleItemPosition() || iFindLastVisibleItemPosition <= 1) {
            this.f43101x.m31681c();
        } else {
            this.f43101x.m31683e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ya */
    public void m48522Ya() throws UnsupportedEncodingException {
        if (C26117w.m106867s(this.f43103z)) {
            return;
        }
        try {
            String strDecode = URLDecoder.decode(this.f43103z, "utf-8");
            int i11 = this.f43092o;
            int i12 = i11 < 1 ? 1 : 1 + i11;
            ((InterfaceC37478d) new C33346i().m135176k(new C12539c(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.fanya.ui.a0
                @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
                /* renamed from: a */
                public final void mo25642a() throws UnsupportedEncodingException {
                    this.f45096a.m48522Ya();
                }
            })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154072F1(this.f43099v == null ? C40492a.m164677K1(this.f43083f.f23564id, this.f43082e.f23564id, strDecode, this.f43090m.getGroupId(), i12, 20, this.f43097t) : C40492a.m164681L1(this.f43083f.f23564id, this.f43082e.f23564id, strDecode, this.f43090m.getGroupId(), i12, 20, this.f43097t, this.f43099v.getGroupPlanId())).observe(this, new C12537b());
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: bb */
    public void m48526bb(ClassManageStudent student) {
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.m24883z(C8207R.string.course_delete_student_message);
        customerDialog.m24869N(getString(C8207R.string.delete_student_from_class), new DialogInterfaceOnClickListenerC12554n(student)).m24864I(getString(C8207R.string.comment_cancle), null);
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: eb */
    public void m48530eb(ClassManageStudent student) {
        String[] strArr = {"0"};
        int[] iArr = {10};
        EditStudentScoreCustomerDialog editStudentScoreCustomerDialog = new EditStudentScoreCustomerDialog(getContext());
        editStudentScoreCustomerDialog.m50913C(new DialogInterfaceOnClickListenerC12549i(strArr, iArr, editStudentScoreCustomerDialog));
        editStudentScoreCustomerDialog.show();
        editStudentScoreCustomerDialog.m50917G(strArr[0]);
        editStudentScoreCustomerDialog.m50912B(new DialogInterfaceOnClickListenerC12550j(student, iArr, strArr, editStudentScoreCustomerDialog));
    }

    /* renamed from: fb */
    private void m48532fb() {
        this.f43073D.m51035e().observe(getViewLifecycleOwner(), new Observer() { // from class: com.chaoxing.mobile.fanya.ui.w
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ClassStudentListFragment.m48545m9(this.f45337a, (Boolean) obj);
            }
        });
        this.f43073D.m51034d().observe(getViewLifecycleOwner(), new Observer() { // from class: com.chaoxing.mobile.fanya.ui.x
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ClassStudentListFragment.m48552q9(this.f45340a, (CourseBaseResponse) obj);
            }
        });
    }

    /* renamed from: gb */
    private void m48534gb(ClassManageStudent student, String score) {
        if (student == null || C26117w.m106867s(score)) {
            return;
        }
        try {
            Iterator<ClassManageStudent> it = this.f43094q.iterator();
            while (it.hasNext()) {
                ClassManageStudent next = it.next();
                if (C26117w.m106852d(next.getUid(), student.getUid())) {
                    next.setIntegral(Integer.parseInt(score) + next.getIntegral());
                    this.f43095r.notifyDataSetChanged();
                    return;
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ha */
    public void m48535ha() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("class", this.f43082e);
        bundle.putParcelable("course", this.f43083f);
        bundle.putParcelable("group", this.f43090m);
        bundle.putParcelable("groupPlan", this.f43099v);
        bundle.putInt("mode", 1);
        C8107h.m31050e(this, ClassManageChooseAndEditStudentFragment.class, bundle, 65024);
    }

    /* renamed from: ia */
    private void m48537ia() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("class", this.f43082e);
        bundle.putParcelable("course", this.f43083f);
        bundle.putParcelable("group", this.f43090m);
        bundle.putParcelable("groupPlan", this.f43099v);
        bundle.putInt("mode", 2);
        C8107h.m31050e(this, ClassBatchScoreEditFragment.class, bundle, 65040);
    }

    /* renamed from: ib */
    private void m48538ib(List<ClassManageStudent> list) {
        new C12314h().m47564b(this.f43083f.f23564id, this.f43082e.f23564id, list).observe(this, new C12545f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ka */
    public void m48542ka(final ClassManageStudent student) {
        ((InterfaceC37478d) new C33346i().m135176k(new C12538b0(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.fanya.ui.e0
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f45175a.m48542ka(student);
            }
        })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154130b1(this.f43083f.f23564id, student.getUid()).mo160392i(new C12536a0(student));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: la */
    public void m48544la(final ClassManageStudent student, final int index, final String scroe, final String reason) {
        ((InterfaceC37478d) new C33346i().m135176k(new C12553m(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.fanya.ui.y
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f45346a.m48544la(student, index, scroe, reason);
            }
        })).m135169d(C32535s.a.f125886a, "https://study-api.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154121Y(this.f43082e.f23564id, AccountManager.m97946E().m97969F().getFid(), AccountManager.m97946E().m97969F().getPuid(), student.getUid(), scroe, reason).observe(this, new C12552l(index, student, scroe));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: oa */
    public void m48550oa(final ClassManageStudent student) {
        ((InterfaceC37478d) new C33346i().m135176k(new C12559s(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.fanya.ui.b0
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f45141a.m48550oa(student);
            }
        })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154061C(this.f43083f.f23564id, this.f43082e.f23564id, student.getPersonId()).observe(this, new C12558r(student));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: sa */
    public List<String> m48555sa() {
        ArrayList arrayList = new ArrayList();
        for (int i11 = -10; i11 < 11; i11++) {
            arrayList.add(i11 + "");
        }
        return arrayList;
    }

    /* renamed from: ta */
    private String m48557ta(ClassManageStudent student) {
        try {
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObjectM48559ua = m48559ua(student);
            if (jSONObjectM48559ua != null) {
                jSONArray.put(jSONObjectM48559ua);
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("memberInfo", jSONArray);
            return jSONObject.toString();
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: ua */
    private JSONObject m48559ua(ClassManageStudent person) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("uid", person.getUid());
            jSONObject.put("personId", person.getPersonId());
            jSONObject.put("name", person.getName());
            return jSONObject;
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: va */
    public C37627i m48561va(String menu, int backgroundColor) {
        this.f43078I.setTextSize(C6514d.m23595d(getContext(), 16.0f));
        return new C37627i(getContext()).m154664m(backgroundColor).m154670s(menu).m154672u(-1).m154674w(16).m154677z((int) (((int) this.f43078I.measureText(menu)) + C6514d.m23592a(getContext(), 24.0f))).m154666o(-1);
    }

    /* renamed from: wa */
    private List<String> m48563wa() {
        ArrayList arrayList = new ArrayList();
        if (this.f43098u != null && this.f43090m.getGroupId() != 0) {
            arrayList.add(getString(C8207R.string.class_manager_add_member));
        }
        CourseAuthority courseAuthority = this.f43070A;
        if (courseAuthority != null && courseAuthority.getClazzManage() == 1) {
            arrayList.add(getString(C8207R.string.common_batch_edit));
        }
        CourseAuthority courseAuthority2 = this.f43070A;
        if (courseAuthority2 != null && courseAuthority2.getClazzManage() == 1) {
            arrayList.add(getString(C8207R.string.class_manage_batch_scoring));
        }
        return arrayList;
    }

    /* renamed from: xa */
    private List<String> m48565xa() {
        ArrayList arrayList = new ArrayList();
        Iterator<ClassManageStudent> it = this.f43094q.iterator();
        while (it.hasNext()) {
            ClassManageStudent next = it.next();
            if (!C26117w.m106867s(next.getUid())) {
                arrayList.add(next.getUid());
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ya */
    public UserFlower m48567ya(ClassManageStudent member) {
        if (this.f43071B == null) {
            return null;
        }
        return this.f43071B.m83497d(member.getUid());
    }

    /* renamed from: Ea */
    public final boolean m48572Ea() {
        Iterator<ClassManageStudent> it = this.f43094q.iterator();
        while (it.hasNext()) {
            if (it.next().isGroupLeader()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: La */
    public final boolean m48573La() {
        return this.f43089l == 1;
    }

    /* renamed from: Ma */
    public void m48574Ma() {
        if (this.f43071B == null) {
            C21127j c21127j = new C21127j(getActivity(), getLoaderManager());
            this.f43071B = c21127j;
            c21127j.m83501h(new C12561u());
        }
        ArrayList arrayList = new ArrayList();
        if (this.f43094q != null) {
            arrayList.addAll(m48565xa());
        }
    }

    /* renamed from: Na */
    public final void m48575Na(final boolean refresh) {
        if (this.f43099v == null) {
            C6518a.m23606k(getContext(), "分组方案不存在").m23623s();
            return;
        }
        int i11 = this.f43092o;
        int i12 = (i11 < 1 || refresh) ? 1 : 1 + i11;
        ((InterfaceC37478d) new C33346i().m135176k(new C12543e(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.fanya.ui.c0
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f45155a.m48575Na(refresh);
            }
        })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154072F1(C26117w.m106867s(this.f43093p) ? C40492a.m164715U(this.f43083f.f23564id, this.f43082e.f23564id, this.f43090m.getGroupId(), i12, 20, this.f43097t, "0", this.f43099v.getGroupPlanId()) : C40492a.m164715U(this.f43083f.f23564id, this.f43082e.f23564id, this.f43090m.getGroupId(), i12, 20, this.f43097t, this.f43093p, this.f43099v.getGroupPlanId())).observe(getViewLifecycleOwner(), new C12541d(refresh));
    }

    /* renamed from: Pa */
    public final void m48576Pa(final ClassManageStudent student) {
        if (this.f43099v == null) {
            C6518a.m23606k(getContext(), "分组方案不存在").m23623s();
        } else {
            ((InterfaceC37478d) new C33346i().m135176k(new C12557q(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.fanya.ui.z
                @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
                /* renamed from: a */
                public final void mo25642a() {
                    this.f45385a.m48576Pa(student);
                }
            })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154062C0(this.f43083f.f23564id, this.f43082e.f23564id, student.getUid(), 0L, this.f43099v.getGroupPlanId()).observe(this, new C12556p(student));
        }
    }

    /* renamed from: Za */
    public void m48578Za(ClassManageStudent student) {
        this.f43073D.m51036f(this, this.f43090m.getGroupId() + "", this.f43083f.f23564id, this.f43082e.f23564id, student.getPersonId());
    }

    /* renamed from: cb */
    public final void m48580cb(ClassManageStudent student) {
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.m24858C("确定将学生移出该组吗？");
        customerDialog.m24869N(getString(C8207R.string.move_out), new DialogInterfaceOnClickListenerC12555o(student)).m24864I(getString(C8207R.string.comment_cancle), null);
        customerDialog.show();
    }

    /* renamed from: db */
    public final void m48581db(ClassManageStudent student) {
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.m24883z(C8207R.string.course_set_leader);
        customerDialog.m24869N(getString(C8207R.string.positive), new DialogInterfaceOnClickListenerC12562v(student)).m24864I(getString(C8207R.string.comment_cancle), null);
        customerDialog.show();
    }

    /* renamed from: ja */
    public void m48582ja(String kw2) throws UnsupportedEncodingException {
        this.f43103z = kw2;
        this.f43092o = 0;
        m48522Ya();
    }

    @Override // p509d9.InterfaceC32467c
    public boolean onBackPressed() {
        if (this.f43096s) {
            Intent intent = new Intent();
            intent.putExtra("isChanged", this.f43096s);
            intent.putExtra("isScoreChange", this.f43074E);
            if (this.f43074E) {
                intent.putParcelableArrayListExtra("mStudentList", this.f43094q);
            }
            getActivity().setResult(-1, intent);
        }
        getActivity().finish();
        return true;
    }

    /* renamed from: ra */
    public final void m48585ra() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("class", this.f43082e);
        bundle.putParcelable("course", this.f43083f);
        bundle.putParcelable("group", this.f43090m);
        bundle.putParcelable("groupPlan", this.f43099v);
        bundle.putInt("mode", 2);
        C8107h.m31050e(this, ClassManageChooseAndEditStudentFragment.class, bundle, 65027);
    }

    /* renamed from: za */
    public final void m48586za() {
        Bundle bundle = new Bundle();
        C12265d.m47318b().m47322e("course", this.f43083f);
        C12265d.m47318b().m47322e("clazz", this.f43082e);
        bundle.putParcelable("classInfo", this.f43098u);
        bundle.putParcelable("group", this.f43090m);
        bundle.putInt("option", this.f43072C);
        bundle.putParcelable("authority", this.f43070A);
        bundle.putParcelable("groupPlan", this.f43099v);
        bundle.putInt(f43068T, 0);
        bundle.putInt("from", 1);
        ClassManageSearchActivity.m48162n5(getActivity(), bundle, 65026);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Aa */
    public void m48483Aa(CourseBaseResponse data, ClassManageStudent student, String score) {
        if (data.getResult() == 1) {
            this.f43096s = true;
            this.f43074E = true;
            m48534gb(student, score);
            return;
        }
        C6518a.m23606k(getActivity(), data.getErrorMsg()).m23623s();
    }

    /* renamed from: Ha */
    private void m48493Ha() {
        View viewInflate = LayoutInflater.from(getActivity()).inflate(C8207R.layout.search_bar_normal_parent, (ViewGroup) null);
        viewInflate.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        viewInflate.setOnClickListener(new ViewOnClickListenerC12540c0());
        this.f43087j.m131410c(viewInflate);
    }

    /* renamed from: Ja */
    private boolean m48497Ja() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return false;
        }
        this.f43090m = (ClassManageGroup) arguments.getParcelable("group");
        this.f43098u = (ClassManageInfo) arguments.getParcelable("classInfo");
        this.f43099v = (ClazzGroupPlan) arguments.getParcelable("groupPlan");
        this.f43070A = (CourseAuthority) arguments.getParcelable("authority");
        this.f43072C = arguments.getInt("option", 0);
        this.f43097t = arguments.getInt(f43068T);
        this.f43089l = arguments.getInt("from");
        this.f43083f = (Course) C12265d.m47318b().m47320c("course");
        Clazz clazz = (Clazz) C12265d.m47318b().m47320c("clazz");
        this.f43082e = clazz;
        if (clazz != null && this.f43083f != null) {
            if (m48573La()) {
                if (this.f43097t == 0 && this.f43090m == null) {
                    return false;
                }
                if (this.f43090m == null) {
                    ClassManageGroup classManageGroup = new ClassManageGroup();
                    this.f43090m = classManageGroup;
                    classManageGroup.setGroupName(getString(C8207R.string.class_manager_no_group));
                    this.f43090m.setGroupId(0L);
                    this.f43090m.setType(2);
                    return true;
                }
                return true;
            }
            if (this.f43098u != null && this.f43090m != null) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: Sa */
    private void m48511Sa(ClassManageStudent student) {
        C6934g.m25647g().m25674q(getActivity(), "", 2, C40492a.m164777h2(this.f43082e.f23564id, student.getUid()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ta */
    public void m48513Ta(ClassManageStudent student) {
        if (C26117w.m106867s(student.getUrl())) {
            return;
        }
        C6934g.m25647g().m25674q(getActivity(), "", 2, C40492a.m164782i2(this.f43082e.f23564id, this.f43083f.f23564id, student.getUid(), "t", C37768e.m155323q(getContext()).m155333p(AccountManager.m97946E().m97969F().getUid(), this.f43083f.f23564id)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ua */
    public void m48515Ua(Result result) {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Va */
    public void m48517Va() {
        List<String> listM48563wa = m48563wa();
        if (listM48563wa != null && !listM48563wa.isEmpty()) {
            C26167c c26167c = new C26167c();
            c26167c.m107249c(getActivity(), listM48563wa);
            c26167c.m107257k(this.f43086i, 53);
            c26167c.m107256j(new C12560t(c26167c));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: hb */
    public void m48536hb(List<StudentIntegral> studentIntegralList) {
        for (StudentIntegral studentIntegral : studentIntegralList) {
            Iterator<ClassManageStudent> it = this.f43094q.iterator();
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
        this.f43095r.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j8 */
    public void m48539j8(String uId) {
        Intent intentM101054a = C24702w.m101054a(getContext(), uId);
        ChatCourseInfo chatCourseInfoM33903s0 = C8768q1.m33733O0(getContext()).m33903s0(this.f43082e, false);
        if (chatCourseInfoM33903s0 != null) {
            intentM101054a.putExtra(C10883e.f36845b, C10883e.f36854f0);
            intentM101054a.putExtra("clazzData", chatCourseInfoM33903s0);
        }
        startActivity(intentM101054a);
    }

    /* renamed from: m9 */
    public static /* synthetic */ void m48545m9(ClassStudentListFragment classStudentListFragment, Boolean bool) {
        classStudentListFragment.getClass();
        if (bool.booleanValue()) {
            classStudentListFragment.f43088k.setVisibility(0);
        } else {
            classStudentListFragment.f43088k.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ma */
    public void m48546ma(final ClassManageStudent student) {
        try {
            if (student.getRole() == 3) {
                m48542ka(student);
            } else {
                ((InterfaceC37478d) new C33346i().m135176k(new C12566z(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.fanya.ui.d0
                    @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
                    /* renamed from: a */
                    public final void mo25642a() {
                        this.f45159a.m48546ma(student);
                    }
                })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154189v0(this.f43082e.f23564id, this.f43083f.f23564id, "2", m48557ta(student)).mo160392i(new C12565y(student));
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: na */
    private void m48548na() {
        m48519Wa();
        if (this.f43094q.isEmpty()) {
            if (m48573La()) {
                this.f43100w.setText(C25727R.string.common_no_search_result);
            } else {
                ClassManageInfo classManageInfo = this.f43098u;
                if (classManageInfo != null && classManageInfo.getAddStudentBycouseSet() == 1 && this.f43090m.getGroupId() != 0) {
                    String string = getString(C8207R.string.class_manage_add_member_tips_1);
                    int iIndexOf = string.indexOf(getString(C8207R.string.class_manage_add_member_tips_1_1));
                    SpannableString spannableString = new SpannableString(string);
                    spannableString.setSpan(new C12547g(), iIndexOf, string.length(), 33);
                    this.f43100w.setMovementMethod(LinkMovementMethod.getInstance());
                    this.f43100w.setText(spannableString);
                } else if (this.f43090m.getGroupId() == 0) {
                    this.f43100w.setText(C8207R.string.class_manager_class_group_no_extra_member);
                } else {
                    this.f43100w.setText(C8207R.string.class_manager_class_group_no_member);
                }
            }
            this.f43100w.setVisibility(0);
            return;
        }
        this.f43100w.setVisibility(8);
    }

    /* renamed from: q9 */
    public static /* synthetic */ void m48552q9(ClassStudentListFragment classStudentListFragment, CourseBaseResponse courseBaseResponse) {
        classStudentListFragment.getClass();
        if (courseBaseResponse != null) {
            if (courseBaseResponse.getResult() == 1) {
                if (classStudentListFragment.f43075F != null) {
                    Iterator<ClassManageStudent> it = classStudentListFragment.f43094q.iterator();
                    while (it.hasNext()) {
                        ClassManageStudent next = it.next();
                        if (Objects.equals(classStudentListFragment.f43075F.getUid(), next.getUid())) {
                            next.setGroupLeader(!classStudentListFragment.f43075F.isGroupLeader());
                        } else {
                            next.setGroupLeader(false);
                        }
                    }
                    classStudentListFragment.f43095r.notifyDataSetChanged();
                }
                C6518a.m23606k(classStudentListFragment.getContext(), courseBaseResponse.getMsg()).m23623s();
                return;
            }
            C6518a.m23606k(classStudentListFragment.getContext(), courseBaseResponse.getErrorMsg()).m23623s();
        }
    }

    /* renamed from: Ba */
    public final void m48569Ba(ClassManageStudent student, CourseBaseResponse data) {
        if (data.isStatus()) {
            if (student != null) {
                this.f43096s = true;
                m48584qa(student);
                m48579ab(this.f43094q.size());
                this.f43095r.notifyDataSetChanged();
                return;
            }
            return;
        }
        C6518a.m23606k(getActivity(), data.getMsg()).m23623s();
    }

    /* renamed from: Ca */
    public final void m48570Ca(CourseBaseResponse data, ClassManageStudent student) {
        if (data.getResult() == 1) {
            if (student != null) {
                this.f43096s = true;
                m48584qa(student);
                m48579ab(this.f43094q.size());
                this.f43095r.notifyDataSetChanged();
                m48548na();
                return;
            }
            return;
        }
        C6518a.m23606k(getActivity(), data.getMsg()).m23623s();
    }

    /* renamed from: Da */
    public final void m48571Da(Result data) {
        if (data.getStatus() == 1) {
            ClassStudentListData classStudentListData = (ClassStudentListData) data.getData();
            if (classStudentListData != null) {
                this.f43090m.setGroupStudentCount(classStudentListData.getAllCount());
                List<ClassManageStudent> list = classStudentListData.getList();
                this.f43092o = classStudentListData.getPage();
                this.f43093p = classStudentListData.getLastClazzPersonId();
                if (this.f43092o <= 1) {
                    this.f43094q.clear();
                }
                m48538ib(list);
                this.f43094q.addAll(list);
                m48579ab(classStudentListData.getAllCount());
                this.f43095r.notifyDataSetChanged();
                if (this.f43092o >= classStudentListData.getPageCount()) {
                    this.f43087j.m131417o(false, false);
                    this.f43101x.mo31685g(false, false);
                } else {
                    this.f43087j.m131417o(false, true);
                    this.f43101x.mo31685g(false, true);
                }
                m48548na();
                return;
            }
            return;
        }
        if (!C26117w.m106867s(data.getMessage())) {
            C6518a.m23606k(getActivity(), data.getMessage()).m23623s();
        }
    }

    /* renamed from: Xa */
    public final void m48577Xa(ClassManageStudent student) {
        if (!student.isGroupLeader()) {
            if (m48572Ea()) {
                m48581db(student);
                return;
            } else {
                m48578Za(student);
                return;
            }
        }
        this.f43073D.m51033c(this, this.f43090m.getGroupId() + "", this.f43083f.f23564id, this.f43082e.f23564id, student.getPersonId());
    }

    /* renamed from: ab */
    public final void m48579ab(int num) {
        if (m48573La()) {
            return;
        }
        if (num == 0) {
            this.f43085h.setText(this.f43090m.getGroupName());
            return;
        }
        this.f43085h.setText(this.f43090m.getGroupName() + "(" + num + "人)");
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        if (getActivity() instanceof InterfaceC8100a) {
            ((InterfaceC8100a) getActivity()).addMessageReceiver(this.f43081L);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 65024) {
            if (resultCode == -1) {
                m48575Na(true);
                this.f43096s = true;
                return;
            }
            return;
        }
        if (requestCode == 65025) {
            if (resultCode == -1 && data != null) {
                String stringExtra = data.getStringExtra("userId");
                if (!C26117w.m106867s(stringExtra)) {
                    this.f43096s = true;
                    m48583pa(stringExtra);
                    m48579ab(this.f43094q.size());
                    m48548na();
                    this.f43095r.notifyDataSetChanged();
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 65026) {
            if (resultCode == -1 && data != null) {
                this.f43096s = true;
                m48575Na(true);
                return;
            }
            return;
        }
        if (requestCode == 65027) {
            if (resultCode == -1) {
                this.f43096s = true;
                m48575Na(true);
                return;
            }
            return;
        }
        if (requestCode == 65040 && resultCode == -1 && data != null) {
            this.f43096s = true;
            this.f43074E = true;
            Iterator it = data.getParcelableArrayListExtra("mStudentList").iterator();
            while (it.hasNext()) {
                ClassManageStudent classManageStudent = (ClassManageStudent) it.next();
                Iterator<ClassManageStudent> it2 = this.f43094q.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        ClassManageStudent next = it2.next();
                        if (C26117w.m106852d(next.getUid(), classManageStudent.getUid())) {
                            next.setIntegral(classManageStudent.getIntegral());
                            break;
                        }
                    }
                }
            }
            this.f43095r.notifyDataSetChanged();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f43073D = (ClassStudentListViewModel) new ViewModelProvider(this).get(ClassStudentListViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        if (!m48497Ja()) {
            getActivity().finish();
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        View viewInflate = inflater.inflate(C8207R.layout.fragment_class_manage_studentlist, (ViewGroup) null);
        m48499Ka(viewInflate);
        m48489Fa();
        m48495Ia();
        m48532fb();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        if ((getActivity() instanceof InterfaceC8100a) && this.f43081L != null) {
            ((InterfaceC8100a) getActivity()).removeMessageReceiver(this.f43081L);
        }
        super.onDestroyView();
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
