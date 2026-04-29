package com.chaoxing.fanya.aphone.p212ui.course;

import android.R;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.common.utils.CommonUtils;
import com.android.common.utils.DateUtils;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.fanya.aphone.p212ui.CourseKnowledgeFooter;
import com.chaoxing.fanya.aphone.p212ui.CourseKnowledgeHeader;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.ChapterDetailActivity;
import com.chaoxing.fanya.aphone.p212ui.course.CourseKnowledgeAdapter;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.Knowledge;
import com.chaoxing.fanya.common.model.KnowledgeShowStatus;
import com.chaoxing.lib_calculator.C7649b;
import com.chaoxing.library.app.DialogC8106g;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.course.viewmodel.StudentCourseViewModel;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import de.C32535s;
import ie.C33960f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import jm.C35163c;
import okhttp3.ResponseBody;
import org.json.JSONObject;
import p540e9.SharedPreferencesC32779b;
import p746lm.InterfaceC37478d;
import p963tb.C40267b;
import p983ub.C40492a;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class StudentCourseFragment extends BaseFragment {

    /* renamed from: E */
    public static final String f22808E = "sp_course_resource_";

    /* renamed from: F */
    public static final String f22809F = "student_chapter_show_tasks_tips";

    /* renamed from: G */
    public static final int f22810G = 2;

    /* renamed from: H */
    public static final int f22811H = 38448;

    /* renamed from: A */
    public StudentCourseViewModel f22812A;

    /* renamed from: e */
    public SwipeRecyclerView f22816e;

    /* renamed from: f */
    public View f22817f;

    /* renamed from: g */
    public PopupWindow f22818g;

    /* renamed from: h */
    public ImageView f22819h;

    /* renamed from: j */
    public TextView f22821j;

    /* renamed from: k */
    public TextView f22822k;

    /* renamed from: l */
    public EditText f22823l;

    /* renamed from: m */
    public CourseKnowledgeHeader f22824m;

    /* renamed from: n */
    public CourseKnowledgeFooter f22825n;

    /* renamed from: o */
    public TextView f22826o;

    /* renamed from: p */
    public View f22827p;

    /* renamed from: q */
    public Clazz f22828q;

    /* renamed from: r */
    public int f22829r;

    /* renamed from: s */
    public String f22830s;

    /* renamed from: t */
    public CourseKnowledgeAdapter f22831t;

    /* renamed from: x */
    public LinearLayoutManager f22835x;

    /* renamed from: i */
    public String f22820i = C40267b.f146614d + "img/code";

    /* renamed from: u */
    public List<Knowledge> f22832u = new ArrayList();

    /* renamed from: v */
    public Handler f22833v = new Handler();

    /* renamed from: w */
    public boolean f22834w = false;

    /* renamed from: y */
    public int f22836y = 0;

    /* renamed from: z */
    public boolean f22837z = true;

    /* renamed from: B */
    public CourseKnowledgeAdapter.InterfaceC7039n f22813B = new C7194d();

    /* renamed from: C */
    public CourseKnowledgeAdapter.InterfaceC7041p f22814C = new C7197g();

    /* renamed from: D */
    public Map<String, List<Knowledge>> f22815D = new HashMap();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseFragment$a */
    public class ViewOnClickListenerC7191a implements View.OnClickListener {
        public ViewOnClickListenerC7191a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            SharedPreferencesC32779b.m133260k(StudentCourseFragment.this.getContext(), "sp_course_resource_").edit().putBoolean(StudentCourseFragment.this.m26598K9(), false).apply();
            StudentCourseFragment.this.m26607aa();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseFragment$b */
    public class ViewOnClickListenerC7192b implements View.OnClickListener {
        public ViewOnClickListenerC7192b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            StudentCourseFragment.this.m26634W9();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseFragment$c */
    public class C7193c extends RecyclerView.OnScrollListener {
        public C7193c() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            super.onScrollStateChanged(recyclerView, newState);
            if (newState == 2) {
                StudentCourseFragment.this.m26604R9();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseFragment$d */
    public class C7194d implements CourseKnowledgeAdapter.InterfaceC7039n {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseFragment$d$a */
        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                StudentCourseFragment studentCourseFragment = StudentCourseFragment.this;
                studentCourseFragment.m26599L9(studentCourseFragment.f22820i);
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseFragment$d$b */
        public class b implements View.OnClickListener {
            public b() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                StudentCourseFragment studentCourseFragment = StudentCourseFragment.this;
                studentCourseFragment.m26600M9(studentCourseFragment.f22823l);
                StudentCourseFragment.this.f22818g.dismiss();
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseFragment$d$c */
        public class c implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ Knowledge f22844a;

            public c(final Knowledge val$chapter) {
                this.f22844a = val$chapter;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                String string = StudentCourseFragment.this.f22823l.getText().toString();
                if (!C26117w.m106867s(string)) {
                    StudentCourseFragment.this.m26635X9(string, this.f22844a.f23564id);
                } else {
                    StudentCourseFragment.this.f22822k.setVisibility(0);
                    StudentCourseFragment.this.f22822k.setText("请输入验证码");
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C7194d() {
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.CourseKnowledgeAdapter.InterfaceC7039n
        /* renamed from: a */
        public void mo26073a(final Knowledge chapter) {
            View viewInflate = LayoutInflater.from(StudentCourseFragment.this.getContext()).inflate(C8207R.layout.pw_chapter_check, (ViewGroup) null);
            StudentCourseFragment.this.f22818g = new PopupWindow(viewInflate, -1, -1, true);
            StudentCourseFragment.this.f22818g.setAnimationStyle(C25727R.style.popup_window);
            StudentCourseFragment.this.f22818g.setBackgroundDrawable(new ColorDrawable(StudentCourseFragment.this.getContext().getResources().getColor(R.color.transparent)));
            StudentCourseFragment.this.f22818g.setFocusable(true);
            StudentCourseFragment.this.f22818g.setOutsideTouchable(true);
            StudentCourseFragment.this.f22818g.setInputMethodMode(1);
            StudentCourseFragment.this.f22818g.setSoftInputMode(16);
            LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(C8207R.id.dismissVerify);
            StudentCourseFragment.this.f22823l = (EditText) viewInflate.findViewById(C8207R.id.verify_code);
            StudentCourseFragment.this.f22821j = (TextView) viewInflate.findViewById(C8207R.id.tv_tip);
            StudentCourseFragment.this.f22821j.setVisibility(8);
            StudentCourseFragment.this.f22822k = (TextView) viewInflate.findViewById(C8207R.id.verify_tip);
            StudentCourseFragment.this.f22822k.setVisibility(8);
            TextView textView = (TextView) viewInflate.findViewById(C8207R.id.tv_refresh);
            StudentCourseFragment.this.f22819h = (ImageView) viewInflate.findViewById(C8207R.id.iv_verify);
            textView.setOnClickListener(new a());
            Button button = (Button) viewInflate.findViewById(C8207R.id.check);
            linearLayout.setOnClickListener(new b());
            button.setOnClickListener(new c(chapter));
            StudentCourseFragment studentCourseFragment = StudentCourseFragment.this;
            studentCourseFragment.m26599L9(studentCourseFragment.f22820i);
            StudentCourseFragment.this.f22818g.showAtLocation(viewInflate.findViewById(C8207R.id.exam_parent), 17, 0, 0);
            C6778g.m24682d().m24684b(StudentCourseFragment.this.f22818g);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseFragment$e */
    public class C7195e implements InterfaceC39534f<ResponseBody> {
        public C7195e() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<ResponseBody> call, C39533e0<ResponseBody> response) {
            ResponseBody responseBodyM160413a;
            byte[] bArrBytes;
            try {
                if (response.m160417g() && StudentCourseFragment.this.isAdded() && (responseBodyM160413a = response.m160413a()) != null && (bArrBytes = responseBodyM160413a.bytes()) != null) {
                    Bitmap bitmapDecodeByteArray = NBSBitmapFactoryInstrumentation.decodeByteArray(bArrBytes, 0, bArrBytes.length);
                    if (bitmapDecodeByteArray != null) {
                        StudentCourseFragment.this.f22819h.setVisibility(0);
                        StudentCourseFragment.this.f22821j.setVisibility(8);
                        StudentCourseFragment.this.f22819h.setImageBitmap(bitmapDecodeByteArray);
                    } else {
                        StudentCourseFragment.this.f22819h.setVisibility(8);
                        StudentCourseFragment.this.f22821j.setVisibility(0);
                        StudentCourseFragment.this.f22821j.setText("图片获取失败，\n请稍后再试");
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<ResponseBody> apiResponse, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseFragment$f */
    public class C7196f implements InterfaceC39534f<ResponseBody> {
        public C7196f() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<ResponseBody> call, C39533e0<ResponseBody> response) {
            ResponseBody responseBodyM160413a;
            try {
                if (response.m160417g() && StudentCourseFragment.this.isAdded() && (responseBodyM160413a = response.m160413a()) != null) {
                    String string = responseBodyM160413a.toString();
                    if (C33960f.m137137m(string)) {
                        if ("success".equals(new JSONObject(string).optString("status"))) {
                            StudentCourseFragment studentCourseFragment = StudentCourseFragment.this;
                            studentCourseFragment.m26600M9(studentCourseFragment.f22823l);
                            StudentCourseFragment.this.f22818g.dismiss();
                            if (StudentCourseFragment.this.getContext() instanceof StudentCourseActivity) {
                                ((StudentCourseActivity) StudentCourseFragment.this.getContext()).m26455A6();
                                return;
                            } else {
                                if (StudentCourseFragment.this.getContext() instanceof StudentCurriculumCourseActivity) {
                                    ((StudentCurriculumCourseActivity) StudentCourseFragment.this.getContext()).m26773Q6();
                                    return;
                                }
                                return;
                            }
                        }
                        StudentCourseFragment.this.f22822k.setText("验证码错误");
                        StudentCourseFragment.this.f22822k.setVisibility(0);
                        StudentCourseFragment studentCourseFragment2 = StudentCourseFragment.this;
                        studentCourseFragment2.m26599L9(studentCourseFragment2.f22820i);
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<ResponseBody> apiResponse, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseFragment$g */
    public class C7197g implements CourseKnowledgeAdapter.InterfaceC7041p {
        public C7197g() {
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.CourseKnowledgeAdapter.InterfaceC7041p
        /* renamed from: a */
        public void mo26095a(int position, Knowledge item) {
            StudentCourseFragment.this.m26629J9(position, item);
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.CourseKnowledgeAdapter.InterfaceC7041p
        /* renamed from: b */
        public void mo26096b(int position, Knowledge item) {
            StudentCourseFragment.this.f22831t.notifyDataSetChanged();
            StudentCourseFragment.this.m26631S9(item);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseFragment$h */
    public class C7198h implements Observer<Clazz> {
        public C7198h() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Clazz clazz) {
            if (clazz != null) {
                StudentCourseFragment.this.f22828q = clazz;
                StudentCourseFragment.this.m26605V9();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseFragment$i */
    public class C7199i implements InterfaceC22118e {
        public C7199i() {
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            StudentCourseFragment.this.m26602P9();
        }
    }

    /* renamed from: G9 */
    public final void m26626G9(int position, Knowledge chapter) {
        chapter.setExpanded(true);
        this.f22832u.addAll(position + 1, this.f22815D.get(chapter.f23564id));
        this.f22831t.notifyDataSetChanged();
    }

    /* renamed from: H9 */
    public final int m26627H9() {
        for (int i11 = 0; i11 < this.f22832u.size(); i11++) {
            Knowledge knowledge = this.f22832u.get(i11);
            if (knowledge.getShowStatus() == KnowledgeShowStatus.JOB_NOT_OVER && knowledge.unfinishcount > 0) {
                return i11;
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K9 */
    public String m26598K9() {
        Clazz clazz = this.f22828q;
        return AccountManager.m97946E().m97969F().getPuid() + "_" + (clazz == null ? "" : clazz.f23564id) + "_" + f22809F;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L9 */
    public void m26599L9(final String url) {
        this.f22819h.setVisibility(8);
        this.f22821j.setVisibility(0);
        this.f22821j.setText("图片加载中。。。");
        this.f22823l.setText("");
        ((InterfaceC37478d) C32535s.m132431c(C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154196x1(url).mo160392i(new C7195e());
    }

    /* renamed from: N9 */
    private void m26601N9() {
        if (this.f22828q == null) {
            return;
        }
        this.f22832u.clear();
        this.f22832u.addAll(this.f22828q.course.chapterList);
        for (Knowledge knowledge : this.f22832u) {
            if (knowledge.layer == 1) {
                knowledge.setExpanded(true);
            }
        }
        m26633U9();
        m26636Z9();
        if (C26117w.m106865q(this.f22830s)) {
            return;
        }
        m26632T9();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P9 */
    public void m26602P9() {
        this.f22812A.m46121w(this.f22836y, this.f22828q, getActivity(), new C7199i()).observe(this, new C7198h());
    }

    /* renamed from: Q9 */
    public static StudentCourseFragment m26603Q9(Bundle args) {
        StudentCourseFragment studentCourseFragment = new StudentCourseFragment();
        studentCourseFragment.setArguments(args);
        return studentCourseFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R9 */
    public void m26604R9() {
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f22816e.getLayoutManager();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        int itemCount = (this.f22816e.getOriginAdapter().getItemCount() - this.f22816e.getHeaderCount()) - this.f22816e.getFooterCount();
        int i11 = iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition;
        if (this.f22816e.getOriginAdapter().getItemCount() + this.f22816e.getHeaderCount() == i11 || (itemCount > i11 && iFindLastVisibleItemPosition != -1)) {
            this.f22825n.m25685b();
        } else {
            this.f22825n.m25684a();
        }
        if (iFindFirstVisibleItemPosition <= 1) {
            if (getContext() instanceof StudentCourseActivity) {
                ((StudentCourseActivity) getActivity()).m26477c7();
            } else if (getContext() instanceof StudentCurriculumCourseActivity) {
                ((StudentCurriculumCourseActivity) getActivity()).m26768G7();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V9 */
    public void m26605V9() {
        Clazz clazz = this.f22828q;
        if (clazz != null) {
            Iterator<Knowledge> it = clazz.course.chapterList.iterator();
            while (it.hasNext()) {
                Knowledge next = it.next();
                for (Knowledge knowledge : this.f22832u) {
                    if (C26117w.m106852d(next.f23564id, knowledge.f23564id)) {
                        knowledge.status = next.status;
                        knowledge.unfinishcount = next.unfinishcount;
                        knowledge.setShowStatus(next.getShowStatus());
                    }
                }
            }
            this.f22831t.notifyDataSetChanged();
            m26636Z9();
            m26633U9();
        }
    }

    private void initView(View view) {
        this.f22816e = (SwipeRecyclerView) view.findViewById(C8207R.id.rv_knowledge);
        View viewFindViewById = view.findViewById(C8207R.id.loading);
        this.f22817f = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f22826o = (TextView) view.findViewById(C8207R.id.tv_empty);
        this.f22827p = view.findViewById(C8207R.id.tipsView);
        ImageView imageView = (ImageView) view.findViewById(C8207R.id.icon_close);
        m26607aa();
        imageView.setOnClickListener(new ViewOnClickListenerC7191a());
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        this.f22835x = linearLayoutManager;
        this.f22816e.setLayoutManager(linearLayoutManager);
        CourseKnowledgeHeader courseKnowledgeHeader = new CourseKnowledgeHeader(getContext());
        this.f22824m = courseKnowledgeHeader;
        courseKnowledgeHeader.setOnClickListener(new ViewOnClickListenerC7192b());
        this.f22825n = new CourseKnowledgeFooter(getContext());
        this.f22816e.m131410c(this.f22824m);
        this.f22816e.m131409b(this.f22825n);
        this.f22816e.addOnScrollListener(new C7193c());
        m26601N9();
        CourseKnowledgeAdapter courseKnowledgeAdapter = new CourseKnowledgeAdapter(getContext(), this.f22832u);
        this.f22831t = courseKnowledgeAdapter;
        courseKnowledgeAdapter.m26067M(this.f22828q);
        this.f22831t.m26072R(this.f22837z);
        this.f22831t.m26071Q(this.f22813B);
        this.f22825n.m25684a();
        this.f22816e.setAdapter(this.f22831t);
        this.f22831t.m26070P(this.f22814C);
    }

    /* renamed from: I9 */
    public final void m26628I9(int position, Knowledge chapter) {
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        chapter.setExpanded(false);
        Iterator<Knowledge> it = this.f22832u.iterator();
        while (it.hasNext()) {
            Knowledge next = it.next();
            if (position + 1 <= i11) {
                if (next.layer <= 1) {
                    break;
                }
                arrayList.add(next);
                it.remove();
            }
            i11++;
        }
        this.f22815D.remove(chapter.f23564id);
        this.f22815D.put(chapter.f23564id, arrayList);
        this.f22831t.notifyDataSetChanged();
        m26604R9();
    }

    /* renamed from: T9 */
    public final void m26632T9() {
        String string;
        Iterator<Knowledge> it = this.f22828q.course.chapterList.iterator();
        while (it.hasNext()) {
            Knowledge next = it.next();
            if (this.f22830s.equals(next.f23564id)) {
                if (2 == this.f22829r) {
                    if (next.layer == 1) {
                        return;
                    }
                    if (this.f22828q.course.canStudy) {
                        Intent intent = new Intent(getContext(), (Class<?>) ChapterDetailActivity.class);
                        intent.putExtra("knowledgeId", next.f23564id);
                        intent.putExtra("clazzId", this.f22828q.f23564id);
                        intent.putExtra("comefrom", ChapterDetailActivity.f21979P);
                        intent.putExtra("isMirror", this.f22828q.course.isMirror);
                        startActivityForResult(intent, f22811H);
                    } else {
                        Intent intent2 = new Intent(getContext(), (Class<?>) ChapterDetailActivity.class);
                        intent2.putExtra("knowledgeId", next.f23564id);
                        intent2.putExtra("courseId", this.f22828q.course.f23564id);
                        intent2.putExtra("comefrom", ChapterDetailActivity.f21981R);
                        intent2.putExtra("isMirror", this.f22828q.course.isMirror);
                        startActivityForResult(intent2, f22811H);
                    }
                } else {
                    if (next.layer == 1 || next.getShowStatus() == KnowledgeShowStatus.CAN_NOT_LOOK) {
                        return;
                    }
                    if (next.getShowStatus() == KnowledgeShowStatus.LOCK) {
                        if ("close".equals(next.status)) {
                            string = getContext().getString(C8207R.string.knowledge_is_close);
                        } else if ("time".equals(next.status)) {
                            string = getContext().getString(C8207R.string.knowledge_is_time) + DateUtils.getDateTimeStr(next.begintime);
                        } else {
                            string = getContext().getString(C8207R.string.knowledge_is_task);
                        }
                        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
                        builder.setTitle("提示");
                        builder.setMessage(string);
                        builder.setPositiveButton(C7649b.f24733I, (DialogInterface.OnClickListener) null);
                        C6778g.m24682d().m24683a(builder.show());
                        return;
                    }
                    if (this.f22828q.course.canStudy) {
                        Intent intent3 = new Intent(getContext(), (Class<?>) ChapterDetailActivity.class);
                        intent3.putExtra("knowledgeId", next.f23564id);
                        intent3.putExtra("clazzId", this.f22828q.f23564id);
                        intent3.putExtra("comefrom", ChapterDetailActivity.f21979P);
                        intent3.putExtra("isMirror", this.f22828q.course.isMirror);
                        startActivityForResult(intent3, f22811H);
                    } else {
                        Intent intent4 = new Intent(getContext(), (Class<?>) ChapterDetailActivity.class);
                        intent4.putExtra("knowledgeId", next.f23564id);
                        intent4.putExtra("courseId", this.f22828q.course.f23564id);
                        intent4.putExtra("comefrom", ChapterDetailActivity.f21981R);
                        intent4.putExtra("isMirror", this.f22828q.course.isMirror);
                        startActivityForResult(intent4, f22811H);
                    }
                }
            }
        }
    }

    /* renamed from: U9 */
    public final void m26633U9() {
        if (this.f22832u.isEmpty()) {
            this.f22826o.setVisibility(0);
        } else {
            this.f22826o.setVisibility(8);
        }
    }

    /* renamed from: X9 */
    public final void m26635X9(String code, String nodeid) {
        this.f22817f.setVisibility(0);
        ((InterfaceC37478d) C32535s.m132431c(C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154196x1(C40492a.m164734Y2(this.f22828q.chatid, nodeid, code, AccountManager.m97946E().m97969F().getPuid())).mo160392i(new C7196f());
    }

    /* renamed from: Z9 */
    public final void m26636Z9() {
        Clazz clazz = this.f22828q;
        if (clazz.isfiled == 1 || clazz.state == 1) {
            this.f22824m.m25686a();
            return;
        }
        Course course = clazz.course;
        int i11 = course.jobcount;
        if (i11 == 0) {
            this.f22824m.m25686a();
        } else {
            this.f22824m.m25687b(course.jobFinishCount, i11);
            this.f22824m.m25688c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M9 */
    public void m26600M9(View view) {
        ((InputMethodManager) getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    /* renamed from: Y9 */
    private void m26606Y9(Clazz clazz) {
        if (isAdded()) {
            if (this.f22812A == null) {
                this.f22812A = (StudentCourseViewModel) new ViewModelProvider(this).get(StudentCourseViewModel.class);
            }
            this.f22812A.m46098A(clazz);
            if (isAdded()) {
                m26601N9();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: aa */
    public void m26607aa() {
        if (m26608ba()) {
            this.f22827p.setVisibility(0);
        } else {
            this.f22827p.setVisibility(8);
        }
    }

    /* renamed from: ba */
    private boolean m26608ba() {
        Clazz clazz;
        if (SharedPreferencesC32779b.m133260k(getContext(), "sp_course_resource_").getBoolean(m26598K9(), true) && (clazz = this.f22828q) != null && clazz.state != 1) {
            return true;
        }
        return false;
    }

    /* renamed from: J9 */
    public final void m26629J9(int position, Knowledge chapter) {
        if (chapter.isExpanded()) {
            m26628I9(position, chapter);
        } else {
            m26626G9(position, chapter);
        }
    }

    /* renamed from: O9 */
    public final void m26630O9() {
        m26602P9();
    }

    /* renamed from: S9 */
    public void m26631S9(Knowledge chapter) {
        String string;
        C35163c.m139628o0();
        if (!CommonUtils.isFastClick() && chapter != null && chapter.layer != 1 && chapter.getShowStatus() != KnowledgeShowStatus.CAN_NOT_LOOK) {
            if (chapter.getShowStatus() == KnowledgeShowStatus.LOCK) {
                if ("close".equals(chapter.status)) {
                    string = getContext().getString(C8207R.string.knowledge_is_close);
                } else if ("time".equals(chapter.status)) {
                    string = getContext().getString(C8207R.string.knowledge_is_time) + "\n" + DateUtils.getDateTimeStr(chapter.begintime) + "至\n" + DateUtils.getDateTimeStr(chapter.endtime);
                } else {
                    string = getContext().getString(C8207R.string.knowledge_is_task);
                }
                DialogC8106g dialogC8106g = new DialogC8106g(getContext());
                dialogC8106g.m31017B(string);
                dialogC8106g.m31025J(getResources().getString(C8207R.string.common_know), null);
                dialogC8106g.show();
                return;
            }
            Clazz clazz = this.f22828q;
            boolean z11 = clazz.course.canStudy;
            String str = ChapterDetailActivity.f21982S;
            if (!z11) {
                Intent intent = new Intent(getContext(), (Class<?>) ChapterDetailActivity.class);
                intent.putExtra("knowledgeId", chapter.f23564id);
                intent.putExtra("isMirror", this.f22828q.course.isMirror);
                Clazz clazz2 = this.f22828q;
                if (clazz2.isfiled == 1) {
                    intent.putExtra("comefrom", ChapterDetailActivity.f21982S);
                    intent.putExtra("courseId", this.f22828q.course.isMirror);
                } else if (clazz2.state == 1) {
                    intent.putExtra("comefrom", ChapterDetailActivity.f21982S);
                    intent.putExtra("clazzId", this.f22828q.f23564id);
                } else {
                    intent.putExtra("comefrom", ChapterDetailActivity.f21981R);
                    intent.putExtra("courseId", this.f22828q.course.f23564id);
                }
                startActivity(intent);
                return;
            }
            if (clazz.isfiled == 1) {
                Intent intent2 = new Intent(getContext(), (Class<?>) ChapterDetailActivity.class);
                intent2.putExtra("knowledgeId", chapter.f23564id);
                intent2.putExtra("courseId", this.f22828q.course.f23564id);
                intent2.putExtra("clazzId", this.f22828q.f23564id);
                intent2.putExtra("comefrom", ChapterDetailActivity.f21982S);
                intent2.putExtra("isMirror", this.f22828q.course.isMirror);
                startActivity(intent2);
                return;
            }
            Intent intent3 = new Intent(getContext(), (Class<?>) ChapterDetailActivity.class);
            intent3.putExtra("knowledgeId", chapter.f23564id);
            intent3.putExtra("clazzId", this.f22828q.f23564id);
            if (this.f22828q.state != 1) {
                str = ChapterDetailActivity.f21979P;
            }
            intent3.putExtra("comefrom", str);
            intent3.putExtra("isMirror", this.f22828q.course.isMirror);
            startActivity(intent3);
        }
    }

    /* renamed from: W9 */
    public final void m26634W9() {
        int iM26627H9 = m26627H9();
        if (iM26627H9 > 2) {
            this.f22835x.scrollToPositionWithOffset(iM26627H9 + 1, 0);
            this.f22835x.setStackFromEnd(true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 38448) {
            getActivity().finish();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_student_course, container, false);
        Bundle arguments = getArguments();
        StudentCourseViewModel studentCourseViewModel = (StudentCourseViewModel) new ViewModelProvider(getActivity()).get(StudentCourseViewModel.class);
        this.f22812A = studentCourseViewModel;
        Clazz clazzM46109k = studentCourseViewModel.m46109k();
        this.f22828q = clazzM46109k;
        if (clazzM46109k == null) {
            C6518a.m23606k(getContext(), "参数错误").m23623s();
            getActivity().finish();
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return viewInflate;
        }
        if (arguments != null) {
            this.f22829r = arguments.getInt("from", 0);
            this.f22830s = arguments.getString("knowledgeId");
            this.f22836y = arguments.getInt("whetherStudentInClazz");
            this.f22837z = arguments.getBoolean("showDivider", true);
            this.f22834w = true;
            initView(viewInflate);
        } else {
            C6518a.m23606k(getContext(), "参数错误").m23623s();
            getActivity().finish();
        }
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        if (!this.f22834w) {
            m26630O9();
        } else {
            this.f22834w = false;
        }
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }
}
