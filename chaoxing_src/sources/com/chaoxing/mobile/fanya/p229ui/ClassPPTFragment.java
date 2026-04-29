package com.chaoxing.mobile.fanya.p229ui;

import ae.C0133a;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Paint;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.launcher.C3731a;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.app.HubFragment;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.aphone.C6929b;
import com.chaoxing.fanya.aphone.C6932e;
import com.chaoxing.fanya.aphone.p212ui.course.CoursePreparationListActivity;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.libhtmleditor.C7662R;
import com.chaoxing.libhtmleditor.manager.C7688e;
import com.chaoxing.library.app.InterfaceC8100a;
import com.chaoxing.library.app.InterfaceC8101b;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.LoadMoreFooter;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudSelectRules;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.common.view.BottomItem;
import com.chaoxing.mobile.course.viewmodel.CoursePptViewModel;
import com.chaoxing.mobile.fanya.C12263b;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.fanya.ClassPPT;
import com.chaoxing.mobile.fanya.ClassTaskData;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
import com.chaoxing.mobile.fanya.p229ui.ClassPPTAdapter;
import com.chaoxing.mobile.group.branch.GroupSelectorFragment;
import com.chaoxing.mobile.note.p238ui.ShowNoteActivity;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.YunPan;
import com.chaoxing.mobile.resource.p246ui.ResourceSelectorFragment;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.router.clouddisk.services.ICloudDiskService;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.SwipeBackLayout;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import de.C32518b;
import de.C32535s;
import e20.InterfaceC32703g;
import ge.AbstractC33340c;
import i20.InterfaceC33815h;
import ie.C33960f;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import jm.C35163c;
import m30.C37624f;
import m30.C37625g;
import m30.C37627i;
import m30.InterfaceC37621c;
import m30.InterfaceC37622d;
import m30.InterfaceC37623e;
import m30.InterfaceC37626h;
import okhttp3.ResponseBody;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import p065ce.C3185a;
import p1063wv.C41243d;
import p514df.C32541b0;
import p716kf.C35305a;
import p746lm.C37477c;
import p746lm.InterfaceC37478d;
import p899qv.C39327a;
import tf.C40279a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ClassPPTFragment extends BaseFragment {

    /* renamed from: C0 */
    public static final int f42937C0 = 1006;

    /* renamed from: P0 */
    public static final int f42938P0 = 100;

    /* renamed from: Q */
    public static final int f42939Q = 1;

    /* renamed from: R */
    public static final int f42940R = 0;

    /* renamed from: S */
    public static final int f42941S = 36864;

    /* renamed from: T */
    public static final int f42942T = 36865;

    /* renamed from: U */
    public static final int f42943U = 30576;

    /* renamed from: V */
    public static final int f42944V = 30577;

    /* renamed from: V0 */
    public static List<String> f42945V0 = null;

    /* renamed from: W */
    public static final int f42946W = 30578;

    /* renamed from: X */
    public static final int f42947X = 37137;

    /* renamed from: Y */
    public static final int f42948Y = 37138;

    /* renamed from: Z */
    public static final int f42949Z = 37141;

    /* renamed from: a0 */
    public static final int f42950a0 = 37142;

    /* renamed from: b0 */
    public static final int f42951b0 = 37143;

    /* renamed from: c0 */
    public static final int f42952c0 = 1005;

    /* renamed from: A */
    public ClassPPT f42953A;

    /* renamed from: B */
    public CoursePptViewModel f42954B;

    /* renamed from: G */
    public ClassPPT f42959G;

    /* renamed from: e */
    public Context f42969e;

    /* renamed from: f */
    public Course f42970f;

    /* renamed from: g */
    public Clazz f42971g;

    /* renamed from: h */
    public SwipeRecyclerView f42972h;

    /* renamed from: i */
    public SmartRefreshLayout f42973i;

    /* renamed from: j */
    public View f42974j;

    /* renamed from: k */
    public View f42975k;

    /* renamed from: l */
    public CToolbar f42976l;

    /* renamed from: m */
    public SwipeBackLayout f42977m;

    /* renamed from: q */
    public ClassPPTAdapter f42981q;

    /* renamed from: r */
    public TextView f42982r;

    /* renamed from: s */
    public ImageView f42983s;

    /* renamed from: t */
    public LoadMoreFooter f42984t;

    /* renamed from: z */
    public ClassPPT f42990z;

    /* renamed from: n */
    public List<ClassPPT> f42978n = new ArrayList();

    /* renamed from: o */
    public List<ClassPPT> f42979o = new ArrayList();

    /* renamed from: p */
    public List<ClassPPT> f42980p = new ArrayList();

    /* renamed from: u */
    public int f42985u = 1;

    /* renamed from: v */
    public List<ClassPPT> f42986v = new ArrayList();

    /* renamed from: w */
    public int f42987w = f42943U;

    /* renamed from: x */
    public int f42988x = 36864;

    /* renamed from: y */
    public int f42989y = 0;

    /* renamed from: C */
    public CToolbar.InterfaceC8173c f42955C = new C12517n0();

    /* renamed from: D */
    public C3185a.c f42956D = new C12519o0();

    /* renamed from: E */
    public ClassPPTAdapter.InterfaceC12485b f42957E = new C12490a();

    /* renamed from: F */
    public int f42958F = 0;

    /* renamed from: H */
    public int f42960H = -1;

    /* renamed from: I */
    public SwipeRecyclerView.InterfaceC32249g f42961I = new C12496d();

    /* renamed from: J */
    public InterfaceC37622d f42962J = new C12498e();

    /* renamed from: K */
    public InterfaceC37621c f42963K = new C12500f();

    /* renamed from: L */
    public InterfaceC37623e f42964L = new C12502g();

    /* renamed from: M */
    public InterfaceC37626h f42965M = new C12516n();

    /* renamed from: N */
    public Paint f42966N = new Paint();

    /* renamed from: O */
    public InterfaceC33815h f42967O = new C12518o();

    /* renamed from: P */
    public InterfaceC8101b f42968P = new C12507i0();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassPPTFragment$a */
    public class C12490a implements ClassPPTAdapter.InterfaceC12485b {
        public C12490a() {
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.ClassPPTAdapter.InterfaceC12485b
        /* renamed from: a */
        public boolean mo48331a(ClassPPT item) {
            return ClassPPTFragment.this.m48403Da(item);
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.ClassPPTAdapter.InterfaceC12485b
        /* renamed from: b */
        public void mo48332b(boolean select, ClassPPT item) {
            if (select) {
                ClassPPTFragment.this.f42986v.add(item);
            } else {
                ClassPPTFragment.this.m48363Ra(item);
            }
            ClassPPTFragment.this.m48429eb();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassPPTFragment$a0 */
    public class C12491a0 implements Observer<C32518b<CourseBaseResponse>> {
        public C12491a0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                ClassPPTFragment.this.f42974j.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                if (apiResponse.f125855c.getResult() == 1) {
                    EventBus.getDefault().post(new C32541b0(ClassPPTFragment.this.f42990z));
                } else if (apiResponse.f125855c != null) {
                    C6518a.m23606k(ClassPPTFragment.this.getContext(), apiResponse.f125855c.getErrorMsg()).m23623s();
                }
                ClassPPTFragment.this.f42974j.setVisibility(8);
                return;
            }
            if (apiResponse.m132373d()) {
                ClassPPTFragment.this.f42974j.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassPPTFragment$b */
    public class C12492b implements C40279a.h {
        public C12492b() {
        }

        @Override // tf.C40279a.h
        /* renamed from: a */
        public void mo26404a(String item) {
            if (C26117w.m106852d(item, ClassPPTFragment.this.getResources().getString(C8207R.string.choose_from_cloud))) {
                C35163c.m139601b();
                ClassPPTFragment.this.m48375ga();
                return;
            }
            if (C26117w.m106852d(item, ClassPPTFragment.this.getResources().getString(C8207R.string.cloud_pc_upload))) {
                ClassPPTFragment classPPTFragment = ClassPPTFragment.this;
                classPPTFragment.f42960H = classPPTFragment.getId();
                C35163c.m139603c();
                ClassPPTFragment.this.m48376ia();
                return;
            }
            if (C26117w.m106852d(item, ClassPPTFragment.this.getResources().getString(C7662R.string.course_teach_res_lib))) {
                ClassPPTFragment classPPTFragment2 = ClassPPTFragment.this;
                classPPTFragment2.f42960H = classPPTFragment2.getId();
                C35163c.m139605d();
                ClassPPTFragment.this.m48409La();
            }
        }

        @Override // tf.C40279a.h
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassPPTFragment$b0 */
    public class C12493b0 extends AbstractC33340c<CourseBaseResponse> {
        public C12493b0() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CourseBaseResponse) C41243d.m166798a().m107935r(responseBody.string(), CourseBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassPPTFragment$c */
    public class C12494c implements Observer<List<Object>> {
        public C12494c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Object> selectedCloudList) {
            if (selectedCloudList != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : selectedCloudList) {
                    if (obj instanceof CloudDiskFile1) {
                        arrayList.add((CloudDiskFile1) obj);
                    } else {
                        Resource resource = (Resource) obj;
                        if (resource.getContents() instanceof YunPan) {
                            arrayList.add(C10355f0.m39488k(resource));
                        }
                    }
                }
                ClassPPTFragment.this.m48430fa(arrayList);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassPPTFragment$c0 */
    public class C12495c0 implements Observer<C32518b<CourseBaseResponse>> {

        /* renamed from: a */
        public final /* synthetic */ List f42996a;

        public C12495c0(final List val$attachments) {
            this.f42996a = val$attachments;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                ClassPPTFragment.this.f42974j.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                if (apiResponse.f125855c.getResult() == 1) {
                    CourseBaseResponse courseBaseResponse = apiResponse.f125855c;
                    if (courseBaseResponse != null) {
                        ClassPPTFragment.this.m48419Wa(courseBaseResponse.getMsg(), this.f42996a);
                    }
                } else if (apiResponse.f125855c != null) {
                    C6518a.m23606k(ClassPPTFragment.this.getContext(), apiResponse.f125855c.getErrorMsg()).m23623s();
                }
                ClassPPTFragment.this.f42974j.setVisibility(8);
                return;
            }
            if (apiResponse.m132373d()) {
                ClassPPTFragment.this.f42974j.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassPPTFragment$d */
    public class C12496d implements SwipeRecyclerView.InterfaceC32249g {
        public C12496d() {
        }

        @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32249g
        /* renamed from: b */
        public void mo26576b() {
            ClassPPTFragment.this.f42984t.mo31684f();
            ClassPPTFragment classPPTFragment = ClassPPTFragment.this;
            classPPTFragment.m48405Fa(true, classPPTFragment.f42985u);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassPPTFragment$d0 */
    public class C12497d0 extends AbstractC33340c<CourseBaseResponse> {
        public C12497d0() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CourseBaseResponse) C41243d.m166798a().m107935r(responseBody.string(), CourseBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassPPTFragment$e */
    public class C12498e implements InterfaceC37622d {
        public C12498e() {
        }

        @Override // m30.InterfaceC37622d
        /* renamed from: m */
        public void mo23858m(View itemView, int position) {
            if (ClassPPTFragment.this.m48404Ea() || ClassPPTFragment.this.f42981q.m48323o(position).getTopsign() == 1) {
                return;
            }
            ClassPPTFragment.this.m48428ea();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassPPTFragment$e0 */
    public class DialogInterfaceOnClickListenerC12499e0 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ List f43001a;

        public DialogInterfaceOnClickListenerC12499e0(final List val$attachments) {
            this.f43001a = val$attachments;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ClassPPTFragment.this.m48422Za(this.f43001a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassPPTFragment$f */
    public class C12500f implements InterfaceC37621c {
        public C12500f() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View itemView, int position) {
            if (C33960f.m137134j(1000L)) {
                return;
            }
            ClassPPT classPPTM48323o = ClassPPTFragment.this.f42981q.m48323o(position);
            if (!ClassPPTFragment.this.m48404Ea()) {
                ClassPPTFragment.this.m48408Ka(classPPTM48323o);
            } else if (ClassPPTFragment.this.f42988x != 36865) {
                ClassPPTFragment.this.m48412Oa(classPPTM48323o);
            } else {
                ((CheckBox) itemView.findViewById(C8207R.id.cb_selector)).setChecked(!r3.isChecked());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassPPTFragment$f0 */
    public class C12501f0 implements Observer<C32518b<CourseBaseResponse>> {
        public C12501f0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                ClassPPTFragment.this.f42974j.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                if (apiResponse.f125855c.getResult() == 1) {
                    if (apiResponse.f125855c != null) {
                        C6518a.m23606k(ClassPPTFragment.this.getContext(), apiResponse.f125855c.getMsg()).m23623s();
                        ClassPPTFragment.this.m48405Fa(true, 1);
                    }
                } else if (apiResponse.f125855c != null) {
                    C6518a.m23606k(ClassPPTFragment.this.getContext(), apiResponse.f125855c.getErrorMsg()).m23623s();
                }
                ClassPPTFragment.this.f42974j.setVisibility(8);
                return;
            }
            if (apiResponse.m132373d()) {
                ClassPPTFragment.this.f42974j.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassPPTFragment$g */
    public class C12502g implements InterfaceC37623e {
        public C12502g() {
        }

        @Override // m30.InterfaceC37623e
        /* renamed from: a7 */
        public void mo23861a7(C37625g menuBridge, int position) throws Resources.NotFoundException {
            if (!CommonUtils.isFastClick()) {
                ClassPPT classPPTM48323o = ClassPPTFragment.this.f42981q.m48323o(position);
                ClassPPTFragment.this.f42953A = classPPTM48323o;
                int iM154651c = menuBridge.m154651c();
                menuBridge.m154649a();
                if (classPPTM48323o.getType() != 4 && classPPTM48323o.getType() != 7) {
                    if (classPPTM48323o.getType() != 1 && classPPTM48323o.getType() != 8 && classPPTM48323o.getType() != 9) {
                        if (classPPTM48323o.getType() == 5 || classPPTM48323o.getType() == 6) {
                            if (iM154651c == 0) {
                                ClassPPTFragment.this.m48421Ya(classPPTM48323o);
                                return;
                            }
                            if (iM154651c == 1) {
                                ClassPPTFragment.this.m48432ja(classPPTM48323o);
                                return;
                            }
                            if (iM154651c == 2) {
                                ClassPPTFragment.this.m48431ha(classPPTM48323o);
                                return;
                            } else if (iM154651c == 3) {
                                ClassPPTFragment.this.m48415Sa(classPPTM48323o);
                                return;
                            } else {
                                if (iM154651c == 4) {
                                    ClassPPTFragment.this.m48417Ua(classPPTM48323o);
                                    return;
                                }
                                return;
                            }
                        }
                        return;
                    }
                    if (iM154651c == 0) {
                        ClassPPTFragment.this.m48421Ya(classPPTM48323o);
                        return;
                    }
                    if (iM154651c == 1) {
                        ClassPPTFragment.this.m48425cb(classPPTM48323o);
                        return;
                    }
                    if (iM154651c == 2) {
                        ClassPPTFragment.this.m48431ha(classPPTM48323o);
                        return;
                    } else if (iM154651c == 3) {
                        ClassPPTFragment.this.m48415Sa(classPPTM48323o);
                        return;
                    } else {
                        if (iM154651c == 4) {
                            ClassPPTFragment.this.m48417Ua(classPPTM48323o);
                            return;
                        }
                        return;
                    }
                }
                if (iM154651c == 0) {
                    ClassPPTFragment.this.m48421Ya(classPPTM48323o);
                    return;
                }
                if (iM154651c == 1) {
                    ClassPPTFragment.this.m48431ha(classPPTM48323o);
                } else if (iM154651c == 2) {
                    ClassPPTFragment.this.m48413Pa(classPPTM48323o);
                } else if (iM154651c == 3) {
                    ClassPPTFragment.this.m48417Ua(classPPTM48323o);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassPPTFragment$g0 */
    public class C12503g0 extends AbstractC33340c<ClassTaskData> {
        public C12503g0() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public ClassTaskData mo879a(ResponseBody responseBody) throws IOException {
            return (ClassTaskData) C41243d.m166798a().m107935r(responseBody.string(), ClassTaskData.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassPPTFragment$h */
    public class C12504h implements Observer<C32518b<DataModel<ClassPPT>>> {
        public C12504h() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<DataModel<ClassPPT>> apiResponse) {
            if (apiResponse.m132375f()) {
                ClassPPTFragment.this.f42974j.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                ClassPPTFragment.this.f42974j.setVisibility(8);
                DataModel<ClassPPT> dataModel = apiResponse.f125855c;
                if (dataModel != null) {
                    if (dataModel.getResult() == 1) {
                        ClassPPTFragment.this.m48405Fa(true, 1);
                        return;
                    } else {
                        C6518a.m23606k(ClassPPTFragment.this.getContext(), apiResponse.f125855c.getErrorMsg()).m23623s();
                        return;
                    }
                }
                return;
            }
            if (apiResponse.m132373d()) {
                ClassPPTFragment.this.f42974j.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassPPTFragment$h0 */
    public class C12505h0 extends AbstractC33340c<CourseBaseResponse> {
        public C12505h0() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CourseBaseResponse) C41243d.m166798a().m107935r(responseBody.string(), CourseBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassPPTFragment$i */
    public class C12506i implements Observer<C32518b<CourseBaseResponse>> {

        /* renamed from: a */
        public final /* synthetic */ ClassPPT f43009a;

        public C12506i(final ClassPPT val$moveFolder) {
            this.f43009a = val$moveFolder;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                ClassPPTFragment.this.f42974j.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                ClassPPTFragment.this.m48343Aa(apiResponse, this.f43009a);
                ClassPPTFragment.this.f42974j.setVisibility(8);
            } else if (apiResponse.m132373d()) {
                ClassPPTFragment.this.f42974j.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassPPTFragment$i0 */
    public class C12507i0 implements InterfaceC8101b {
        public C12507i0() {
        }

        @Override // com.chaoxing.library.app.InterfaceC8101b
        /* renamed from: J3 */
        public void mo27068J3(Activity activity, int i11, Bundle bundle) {
            ArrayList<CloudDiskFile1> arrayListM39480g;
            if (i11 != 14720 || ClassPPTFragment.this.f42960H == -1 || ClassPPTFragment.this.f42960H != ClassPPTFragment.this.getId() || bundle == null || (arrayListM39480g = C10355f0.m39480g(bundle.getString("value"), AccountManager.m97946E().m97969F())) == null) {
                return;
            }
            ClassPPTFragment.this.m48385pa(arrayListM39480g);
            ClassPPTFragment.this.f42960H = -1;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassPPTFragment$j */
    public class C12508j extends AbstractC33340c<CourseBaseResponse> {
        public C12508j() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CourseBaseResponse) C41243d.m166798a().m107935r(responseBody.string(), CourseBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassPPTFragment$j0 */
    public class C12509j0 implements Observer<C32518b<ClassTaskData>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f43013a;

        public C12509j0(final boolean val$refresh) {
            this.f43013a = val$refresh;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<ClassTaskData> apiResponse) throws Resources.NotFoundException {
            if (apiResponse.m132375f()) {
                if (this.f43013a) {
                    ClassPPTFragment.this.f42974j.setVisibility(8);
                    return;
                } else {
                    ClassPPTFragment.this.f42974j.setVisibility(0);
                    return;
                }
            }
            if (apiResponse.m132376g()) {
                if (apiResponse.f125855c.getResult() == 1) {
                    ClassPPTFragment.this.m48401Ba(apiResponse);
                } else if (apiResponse.f125855c != null) {
                    C6518a.m23606k(ClassPPTFragment.this.getContext(), apiResponse.f125855c.getErrorMsg()).m23623s();
                }
                ClassPPTFragment.this.f42974j.setVisibility(8);
                return;
            }
            if (apiResponse.m132373d()) {
                ClassPPTFragment.this.f42974j.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassPPTFragment$k */
    public class C12510k implements SwipeBackLayout.InterfaceC26159c {
        public C12510k() {
        }

        @Override // com.fanzhou.widget.SwipeBackLayout.InterfaceC26159c
        /* renamed from: a */
        public void mo31730a() {
            ClassPPTFragment.this.getActivity().onBackPressed();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassPPTFragment$k0 */
    public class C12511k0 extends AbstractC33340c<ClassTaskData> {
        public C12511k0() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public ClassTaskData mo879a(ResponseBody responseBody) throws IOException {
            return (ClassTaskData) C41243d.m166798a().m107935r(responseBody.string(), ClassTaskData.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassPPTFragment$l */
    public class C12512l implements Observer<C32518b<CourseBaseResponse>> {

        /* renamed from: a */
        public final /* synthetic */ ClassPPT f43017a;

        public C12512l(final ClassPPT val$task) {
            this.f43017a = val$task;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseBaseResponse> apiResponse) throws Resources.NotFoundException {
            if (apiResponse.m132375f()) {
                ClassPPTFragment.this.f42974j.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                ClassPPTFragment.this.m48402Ca(apiResponse, this.f43017a);
                ClassPPTFragment.this.f42974j.setVisibility(8);
            } else if (apiResponse.m132373d()) {
                ClassPPTFragment.this.f42974j.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassPPTFragment$l0 */
    public class ViewOnClickListenerC12513l0 implements View.OnClickListener {
        public ViewOnClickListenerC12513l0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ClassPPTFragment classPPTFragment = ClassPPTFragment.this;
            classPPTFragment.m48405Fa(true, classPPTFragment.f42985u);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassPPTFragment$m */
    public class C12514m extends AbstractC33340c<CourseBaseResponse> {
        public C12514m() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CourseBaseResponse) C41243d.m166798a().m107935r(responseBody.string(), CourseBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassPPTFragment$m0 */
    public class C12515m0 extends RecyclerView.OnScrollListener {
        public C12515m0() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            super.onScrollStateChanged(recyclerView, newState);
            ClassPPTFragment.this.m48352Ha();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassPPTFragment$n */
    public class C12516n implements InterfaceC37626h {
        public C12516n() {
        }

        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public void mo23860a(C37624f swipeLeftMenu, C37624f swipeRightMenu, int position) {
            int itemViewType = ClassPPTFragment.this.f42981q.getItemViewType(position);
            ClassPPT classPPTM48323o = ClassPPTFragment.this.f42981q.m48323o(position);
            if (ClassPPTFragment.this.m48404Ea()) {
                return;
            }
            if (classPPTM48323o.getType() == 1 || classPPTM48323o.getType() == 8 || classPPTM48323o.getType() == 9) {
                if (classPPTM48323o.getTopsign() == 0) {
                    ClassPPTFragment classPPTFragment = ClassPPTFragment.this;
                    swipeRightMenu.m154641a(classPPTFragment.m48393ta(classPPTFragment.getString(C8207R.string.common_stick), ClassPPTFragment.this.getResources().getColor(C8207R.color.common_edit)));
                } else if (classPPTM48323o.getTopsign() == 1) {
                    ClassPPTFragment classPPTFragment2 = ClassPPTFragment.this;
                    swipeRightMenu.m154641a(classPPTFragment2.m48393ta(classPPTFragment2.getString(C8207R.string.common_cancel_stick), ClassPPTFragment.this.getResources().getColor(C8207R.color.common_edit)));
                }
                ClassPPTFragment classPPTFragment3 = ClassPPTFragment.this;
                swipeRightMenu.m154641a(classPPTFragment3.m48393ta(classPPTFragment3.getString(C8207R.string.course_ppt_update), ClassPPTFragment.this.getResources().getColor(C8207R.color.color_4cbfbf)));
                ClassPPTFragment classPPTFragment4 = ClassPPTFragment.this;
                swipeRightMenu.m154641a(classPPTFragment4.m48393ta(classPPTFragment4.getString(C8207R.string.common_move), ClassPPTFragment.this.getResources().getColor(C8207R.color.color_3e9cfa)));
                ClassPPTFragment classPPTFragment5 = ClassPPTFragment.this;
                swipeRightMenu.m154641a(classPPTFragment5.m48393ta(classPPTFragment5.getString(C8207R.string.common_rename), ClassPPTFragment.this.getResources().getColor(C8207R.color.common_stick)));
                ClassPPTFragment classPPTFragment6 = ClassPPTFragment.this;
                swipeRightMenu.m154641a(classPPTFragment6.m48393ta(classPPTFragment6.getString(C25727R.string.common_delete), ClassPPTFragment.this.getResources().getColor(C8207R.color.common_delete)));
                return;
            }
            if (classPPTM48323o.getType() == 4 || classPPTM48323o.getType() == 7) {
                if (classPPTM48323o.getTopsign() == 0) {
                    ClassPPTFragment classPPTFragment7 = ClassPPTFragment.this;
                    swipeRightMenu.m154641a(classPPTFragment7.m48393ta(classPPTFragment7.getString(C8207R.string.common_stick), ClassPPTFragment.this.getResources().getColor(C8207R.color.common_edit)));
                } else if (itemViewType == ClassPPTAdapter.ItemType.ITEM_TYPE_FOLDER_UN_TOP.ordinal()) {
                    ClassPPTFragment classPPTFragment8 = ClassPPTFragment.this;
                    swipeRightMenu.m154641a(classPPTFragment8.m48393ta(classPPTFragment8.getString(C8207R.string.common_cancel_stick), ClassPPTFragment.this.getResources().getColor(C8207R.color.common_edit)));
                }
                ClassPPTFragment classPPTFragment9 = ClassPPTFragment.this;
                swipeRightMenu.m154641a(classPPTFragment9.m48393ta(classPPTFragment9.getString(C8207R.string.common_move), ClassPPTFragment.this.getResources().getColor(C8207R.color.color_3e9cfa)));
                ClassPPTFragment classPPTFragment10 = ClassPPTFragment.this;
                swipeRightMenu.m154641a(classPPTFragment10.m48393ta(classPPTFragment10.getString(C8207R.string.common_modify), ClassPPTFragment.this.getResources().getColor(C8207R.color.common_stick)));
                ClassPPTFragment classPPTFragment11 = ClassPPTFragment.this;
                swipeRightMenu.m154641a(classPPTFragment11.m48393ta(classPPTFragment11.getString(C25727R.string.common_delete), ClassPPTFragment.this.getResources().getColor(C8207R.color.common_delete)));
                return;
            }
            if (classPPTM48323o.getType() == 5 || classPPTM48323o.getType() == 6) {
                if (classPPTM48323o.getTopsign() == 0) {
                    ClassPPTFragment classPPTFragment12 = ClassPPTFragment.this;
                    swipeRightMenu.m154641a(classPPTFragment12.m48393ta(classPPTFragment12.getString(C8207R.string.common_stick), ClassPPTFragment.this.getResources().getColor(C8207R.color.common_edit)));
                } else if (classPPTM48323o.getTopsign() == 1) {
                    ClassPPTFragment classPPTFragment13 = ClassPPTFragment.this;
                    swipeRightMenu.m154641a(classPPTFragment13.m48393ta(classPPTFragment13.getString(C8207R.string.common_cancel_stick), ClassPPTFragment.this.getResources().getColor(C8207R.color.common_edit)));
                }
                ClassPPTFragment classPPTFragment14 = ClassPPTFragment.this;
                swipeRightMenu.m154641a(classPPTFragment14.m48393ta(classPPTFragment14.getString(C8207R.string.course_copy_teach_plan), ClassPPTFragment.this.getResources().getColor(C8207R.color.color_4cbfbf)));
                ClassPPTFragment classPPTFragment15 = ClassPPTFragment.this;
                swipeRightMenu.m154641a(classPPTFragment15.m48393ta(classPPTFragment15.getString(C8207R.string.common_move), ClassPPTFragment.this.getResources().getColor(C8207R.color.color_3e9cfa)));
                ClassPPTFragment classPPTFragment16 = ClassPPTFragment.this;
                swipeRightMenu.m154641a(classPPTFragment16.m48393ta(classPPTFragment16.getString(C8207R.string.common_rename), ClassPPTFragment.this.getResources().getColor(C8207R.color.common_stick)));
                ClassPPTFragment classPPTFragment17 = ClassPPTFragment.this;
                swipeRightMenu.m154641a(classPPTFragment17.m48393ta(classPPTFragment17.getString(C25727R.string.common_delete), ClassPPTFragment.this.getResources().getColor(C8207R.color.common_delete)));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassPPTFragment$n0 */
    public class C12517n0 implements CToolbar.InterfaceC8173c {
        public C12517n0() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view != ClassPPTFragment.this.f42976l.getRightAction()) {
                if (view == ClassPPTFragment.this.f42976l.getLeftAction()) {
                    ClassPPTFragment.this.getActivity().onBackPressed();
                }
            } else {
                if (ClassPPTFragment.this.f42987w == 30576) {
                    ClassPPTFragment.this.m48418Va();
                    return;
                }
                if (ClassPPTFragment.this.f42987w == 30578 || ClassPPTFragment.this.f42987w == 30577) {
                    Intent intent = new Intent();
                    intent.putParcelableArrayListExtra("selectList", (ArrayList) ClassPPTFragment.this.f42986v);
                    ClassPPTFragment.this.getActivity().setResult(-1, intent);
                    ClassPPTFragment.this.getActivity().finish();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassPPTFragment$o */
    public class C12518o implements InterfaceC33815h {
        public C12518o() {
        }

        @Override // i20.InterfaceC33815h
        /* renamed from: Q7 */
        public void mo26508Q7(@NonNull InterfaceC32703g refreshLayout) {
            ClassPPTFragment.this.f42985u = 1;
            ClassPPTFragment classPPTFragment = ClassPPTFragment.this;
            classPPTFragment.m48405Fa(true, classPPTFragment.f42985u);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassPPTFragment$o0 */
    public class C12519o0 implements C3185a.c {
        public C12519o0() {
        }

        @Override // p065ce.C3185a.c
        /* renamed from: a */
        public void mo5480a(String item) {
            if (C26117w.m106852d(ClassPPTFragment.this.getContext().getString(C8207R.string.class_upload_ppt), item)) {
                ClassPPTFragment.this.f42958F = 0;
                ClassPPTFragment.this.m48416Ta(null);
                return;
            }
            if (C26117w.m106852d(ClassPPTFragment.this.getContext().getString(C8207R.string.create_folder), item)) {
                C35163c.m139594V();
                ClassPPTFragment.this.m48379ka();
            } else if (C26117w.m106852d(ClassPPTFragment.this.getContext().getString(C8207R.string.common_batch_edit), item)) {
                C35163c.m139590R();
                ClassPPTFragment.this.m48428ea();
            } else if (C26117w.m106852d(ClassPPTFragment.this.getContext().getString(C8207R.string.create_teach_plan), item)) {
                C35163c.m139589Q();
                ClassPPTFragment.this.m48410Ma();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassPPTFragment$p */
    public class DialogInterfaceOnClickListenerC12520p implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ClassPPT f43026a;

        public DialogInterfaceOnClickListenerC12520p(final ClassPPT val$task) {
            this.f43026a = val$task;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ClassPPTFragment.this.m48436oa(this.f43026a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassPPTFragment$q */
    public class C12521q implements Observer<C32518b<CourseBaseResponse>> {

        /* renamed from: a */
        public final /* synthetic */ ClassPPT f43028a;

        public C12521q(final ClassPPT val$task) {
            this.f43028a = val$task;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseBaseResponse> apiResponse) throws Resources.NotFoundException {
            if (apiResponse.m132375f()) {
                ClassPPTFragment.this.f42974j.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                ClassPPTFragment.this.m48441za(apiResponse, this.f43028a);
                ClassPPTFragment.this.f42974j.setVisibility(8);
            } else if (apiResponse.m132373d()) {
                ClassPPTFragment.this.f42974j.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassPPTFragment$r */
    public class C12522r extends AbstractC33340c<CourseBaseResponse> {
        public C12522r() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CourseBaseResponse) C41243d.m166798a().m107935r(responseBody.string(), CourseBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassPPTFragment$s */
    public class C12523s implements Observer<C32518b<CourseBaseResponse>> {

        /* renamed from: a */
        public final /* synthetic */ ClassPPT f43031a;

        public C12523s(final ClassPPT val$task) {
            this.f43031a = val$task;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseBaseResponse> apiResponse) throws Resources.NotFoundException {
            if (apiResponse.m132375f()) {
                ClassPPTFragment.this.f42974j.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                ClassPPTFragment.this.m48441za(apiResponse, this.f43031a);
                ClassPPTFragment.this.f42974j.setVisibility(8);
            } else if (apiResponse.m132373d()) {
                ClassPPTFragment.this.f42974j.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassPPTFragment$t */
    public class C12524t extends AbstractC33340c<CourseBaseResponse> {
        public C12524t() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CourseBaseResponse) C41243d.m166798a().m107935r(responseBody.string(), CourseBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassPPTFragment$u */
    public class ViewOnClickListenerC12525u implements View.OnClickListener {
        public ViewOnClickListenerC12525u() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ClassPPTFragment.this.f42958F = 0;
            ClassPPTFragment.this.m48426da(null);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassPPTFragment$v */
    public class C12526v implements Observer<C32518b<ClassTaskData>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f43035a;

        public C12526v(final boolean val$refresh) {
            this.f43035a = val$refresh;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<ClassTaskData> apiResponse) throws Resources.NotFoundException {
            if (apiResponse.m132375f()) {
                if (this.f43035a) {
                    ClassPPTFragment.this.f42974j.setVisibility(8);
                    return;
                } else {
                    ClassPPTFragment.this.f42974j.setVisibility(0);
                    return;
                }
            }
            if (apiResponse.m132376g()) {
                if (apiResponse.f125855c.getResult() == 1) {
                    ClassPPTFragment.this.m48401Ba(apiResponse);
                } else if (apiResponse.f125855c != null) {
                    C6518a.m23606k(ClassPPTFragment.this.getContext(), apiResponse.f125855c.getErrorMsg()).m23623s();
                }
                ClassPPTFragment.this.f42974j.setVisibility(8);
                return;
            }
            if (apiResponse.m132373d()) {
                ClassPPTFragment.this.f42974j.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassPPTFragment$w */
    public class C12527w implements Observer<C32518b<CourseBaseResponse>> {

        /* renamed from: a */
        public final /* synthetic */ List f43037a;

        public C12527w(final List val$selectedCloudList) {
            this.f43037a = val$selectedCloudList;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                ClassPPTFragment.this.f42974j.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                if (apiResponse.f125855c.getResult() == 1) {
                    ClassPPTFragment.this.m48433la(this.f43037a, false);
                } else if (apiResponse.f125855c.getResult() != 2 && apiResponse.f125855c.getResult() != 3) {
                    if (apiResponse.f125855c != null) {
                        C6518a.m23606k(ClassPPTFragment.this.getContext(), apiResponse.f125855c.getErrorMsg()).m23623s();
                    }
                } else if (apiResponse.f125855c != null) {
                    ClassPPTFragment.this.m48420Xa(apiResponse, this.f43037a);
                }
                ClassPPTFragment.this.f42974j.setVisibility(8);
                return;
            }
            if (apiResponse.m132373d()) {
                ClassPPTFragment.this.f42974j.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassPPTFragment$x */
    public class C12528x extends AbstractC33340c<CourseBaseResponse> {
        public C12528x() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CourseBaseResponse) C41243d.m166798a().m107935r(responseBody.string(), CourseBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassPPTFragment$y */
    public class DialogInterfaceOnClickListenerC12529y implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ C32518b f43040a;

        /* renamed from: b */
        public final /* synthetic */ List f43041b;

        public DialogInterfaceOnClickListenerC12529y(final C32518b val$response, final List val$selectedCloudList) {
            this.f43040a = val$response;
            this.f43041b = val$selectedCloudList;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            if (((CourseBaseResponse) this.f43040a.f125855c).getResult() != 3) {
                ClassPPTFragment.this.m48433la(this.f43041b, false);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassPPTFragment$z */
    public class DialogInterfaceOnClickListenerC12530z implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ C32518b f43043a;

        /* renamed from: b */
        public final /* synthetic */ List f43044b;

        public DialogInterfaceOnClickListenerC12530z(final C32518b val$response, final List val$selectedCloudList) {
            this.f43043a = val$response;
            this.f43044b = val$selectedCloudList;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            if (((CourseBaseResponse) this.f43043a.f125855c).getResult() == 3) {
                ClassPPTFragment.this.m48433la(this.f43044b, false);
            } else {
                ClassPPTFragment.this.m48433la(this.f43044b, true);
            }
        }
    }

    /* renamed from: ya */
    private static List<String> m48399ya() {
        if (C33960f.m137131g(f42945V0)) {
            ArrayList arrayList = new ArrayList();
            f42945V0 = arrayList;
            arrayList.add("ppt");
            f42945V0.add("pptx");
            f42945V0.add("pptm");
            f42945V0.add("pdf");
            f42945V0.add("doc");
            f42945V0.add("docx");
        }
        return f42945V0;
    }

    /* renamed from: cb */
    public final void m48425cb(ClassPPT task) {
        this.f42958F = 1;
        m48426da(task);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void updateList(C32541b0 event) {
        this.f42985u = 1;
        if (this.f42990z == null) {
            m48405Fa(true, 1);
            return;
        }
        if (event.m132439a() != null) {
            if (event.m132439a().getAid() == this.f42990z.getAid()) {
                m48405Fa(true, this.f42985u);
            }
        } else {
            if (event.m132440b() == null || event.m132440b().getAid() != this.f42990z.getAid()) {
                return;
            }
            m48405Fa(true, this.f42985u);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Aa */
    public void m48343Aa(C32518b<CourseBaseResponse> apiResponse, ClassPPT moveFolder) {
        if (apiResponse.f125855c.getResult() != 1) {
            C6518a.m23606k(getContext(), apiResponse.f125855c.getErrorMsg()).m23623s();
        } else {
            EventBus.getDefault().post(new C32541b0(this.f42990z, moveFolder));
            C6518a.m23606k(getContext(), apiResponse.f125855c.getMsg()).m23623s();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ha */
    public void m48352Ha() {
        if (this.f42984t.m31680b()) {
            return;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f42972h.getLayoutManager();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        int footerCount = this.f42972h.getFooterCount();
        if (((this.f42972h.getAdapter().getItemCount() - footerCount) - this.f42972h.getHeaderCount()) - 1 <= iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition || iFindLastVisibleItemPosition == -1) {
            this.f42984t.m31681c();
        } else {
            this.f42984t.m31683e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ra */
    public void m48363Ra(ClassPPT item) {
        Iterator<ClassPPT> it = this.f42986v.iterator();
        while (it.hasNext()) {
            if (item.getAid() == it.next().getAid()) {
                it.remove();
                return;
            }
        }
    }

    /* renamed from: ca */
    private void m48374ca() {
        LoadMoreFooter loadMoreFooter = new LoadMoreFooter(getContext());
        this.f42984t = loadMoreFooter;
        this.f42972h.m131409b(loadMoreFooter);
        this.f42972h.setLoadMoreView(this.f42984t);
        this.f42972h.setAutoLoadMore(true);
        this.f42984t.mo31679a(this.f42961I);
        this.f42972h.setLoadMoreListener(this.f42961I);
        this.f42984t.m31681c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ia */
    public void m48376ia() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C35305a.m140470a(10, m48387qa()));
        webViewerParams.setUseClientTool(0);
        webViewerParams.setToolbarType(0);
        webViewerParams.setPostFields(m48437ua());
        Intent intent = new Intent(getContext(), (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    private void initView(View view) {
        CToolbar cToolbar = (CToolbar) view.findViewById(C8207R.id.toolBar);
        this.f42976l = cToolbar;
        ClassPPT classPPT = this.f42990z;
        if (classPPT != null) {
            cToolbar.setTitle(classPPT.getTitle());
        } else {
            cToolbar.setTitle(getResources().getString(C8207R.string.course_ppt));
        }
        this.f42976l.setOnActionClickListener(this.f42955C);
        m48429eb();
        View viewFindViewById = view.findViewById(C8207R.id.viewLoading);
        this.f42974j = viewFindViewById;
        viewFindViewById.setVisibility(8);
        View viewFindViewById2 = view.findViewById(C8207R.id.viewReload);
        this.f42975k = viewFindViewById2;
        viewFindViewById2.setOnClickListener(new ViewOnClickListenerC12513l0());
        this.f42982r = (TextView) view.findViewById(C8207R.id.showEmpty);
        this.f42983s = (ImageView) view.findViewById(C8207R.id.ivEmpty);
        this.f42973i = (SmartRefreshLayout) view.findViewById(C8207R.id.refresh_layout);
        if (m48404Ea()) {
            this.f42973i.mo121881n0(false);
        } else {
            this.f42973i.mo121881n0(true);
            this.f42973i.mo121848U(this.f42967O);
        }
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) view.findViewById(C8207R.id.rv_ppt);
        this.f42972h = swipeRecyclerView;
        swipeRecyclerView.addOnScrollListener(new C12515m0());
        m48374ca();
        this.f42972h.setLayoutManager(new LinearLayoutManager(getContext()));
        ClassPPTAdapter classPPTAdapter = new ClassPPTAdapter(this.f42969e, this.f42980p);
        this.f42981q = classPPTAdapter;
        classPPTAdapter.m48329u(this.f42957E);
        m48406Ia(this.f42988x);
        this.f42972h.setOnItemClickListener(this.f42963K);
        this.f42972h.setSwipeMenuCreator(this.f42965M);
        this.f42972h.setOnItemMenuClickListener(this.f42964L);
        this.f42972h.setOnItemLongClickListener(this.f42962J);
        this.f42972h.setAdapter(this.f42981q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ka */
    public void m48379ka() {
        Intent intent = new Intent(getContext(), (Class<?>) CreatePptFolderActivity.class);
        intent.putExtra("mode", 0);
        intent.putExtra(ResourceSelectorFragment.f79081U, this.f42987w);
        intent.putExtra("course", (Parcelable) C6932e.m25626h(this.f42970f));
        intent.putExtra("folder", this.f42990z);
        startActivityForResult(intent, 37142);
    }

    /* renamed from: qa */
    private String m48387qa() {
        StringBuilder sb2 = new StringBuilder();
        List<String> listM48399ya = m48399ya();
        for (int i11 = 0; i11 < listM48399ya.size(); i11++) {
            String str = listM48399ya.get(i11);
            if (i11 == listM48399ya.size() - 1) {
                sb2.append(str);
            } else {
                sb2.append(str + ",");
            }
        }
        return sb2.toString();
    }

    /* renamed from: ra */
    public static ClassPPTFragment m48389ra(Bundle bundle) {
        ClassPPTFragment classPPTFragment = new ClassPPTFragment();
        classPPTFragment.setArguments(bundle);
        return classPPTFragment;
    }

    /* renamed from: sa */
    private List<BottomItem> m48391sa() {
        ArrayList arrayList = new ArrayList();
        if (!C39327a.f143039q) {
            BottomItem bottomItem = new BottomItem();
            bottomItem.setTitle(getResources().getString(C8207R.string.choose_from_cloud));
            arrayList.add(bottomItem);
            BottomItem bottomItem2 = new BottomItem();
            bottomItem2.setTitle(getResources().getString(C8207R.string.cloud_pc_upload));
            arrayList.add(bottomItem2);
        }
        BottomItem bottomItem3 = new BottomItem();
        bottomItem3.setTitle(getResources().getString(C7662R.string.course_teach_res_lib));
        arrayList.add(bottomItem3);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ta */
    public C37627i m48393ta(String menu, int backgroundColor) {
        this.f42966N.setTextSize(C6514d.m23595d(getContext(), 16.0f));
        return new C37627i(getContext()).m154664m(backgroundColor).m154670s(menu).m154672u(-1).m154674w(16).m154677z((int) (((int) this.f42966N.measureText(menu)) + C6514d.m23592a(getContext(), 24.0f))).m154666o(-1);
    }

    /* renamed from: Ba */
    public final void m48401Ba(C32518b<ClassTaskData> apiResponse) throws Resources.NotFoundException {
        if (apiResponse.f125855c.getResult() != 1) {
            C6518a.m23606k(getContext(), apiResponse.f125855c.getMsg()).m23623s();
            return;
        }
        ClassTaskData classTaskData = apiResponse.f125855c;
        if (this.f42985u == 1) {
            this.f42978n.clear();
            this.f42979o.clear();
            this.f42980p.clear();
            this.f42973i.mo121849V();
        }
        if (this.f42985u >= classTaskData.getData().getTotalCount()) {
            this.f42972h.m131417o(false, false);
            this.f42984t.mo31685g(false, false);
        } else {
            this.f42985u++;
            this.f42972h.m131417o(false, true);
            this.f42984t.mo31685g(false, true);
        }
        if (classTaskData.getData() != null) {
            List<ClassPPT> list = classTaskData.getData().getList();
            for (ClassPPT classPPT : list) {
                if (classPPT.getTopsign() == 1) {
                    this.f42979o.add(classPPT);
                } else {
                    this.f42978n.add(classPPT);
                }
            }
            this.f42980p.addAll(list);
            this.f42981q.notifyDataSetChanged();
        }
        m48414Qa();
    }

    /* renamed from: Ca */
    public final void m48402Ca(C32518b<CourseBaseResponse> apiResponse, ClassPPT task) throws Resources.NotFoundException {
        if (apiResponse.f125855c.getResult() != 1) {
            C6518a.m23606k(getContext(), apiResponse.f125855c.getErrorMsg()).m23623s();
            return;
        }
        if (task != null) {
            if (task.getTopsign() == 1) {
                Iterator<ClassPPT> it = this.f42979o.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (it.next().getAid() == task.getAid()) {
                        it.remove();
                        break;
                    }
                }
            } else {
                Iterator<ClassPPT> it2 = this.f42978n.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    } else if (it2.next().getAid() == task.getAid()) {
                        it2.remove();
                        break;
                    }
                }
            }
        }
        if (task.getTopsign() == 0) {
            task.setTopsign(1);
            this.f42979o.add(0, task);
        } else {
            task.setTopsign(0);
            this.f42978n.add(0, task);
        }
        this.f42980p.clear();
        this.f42980p.addAll(this.f42979o);
        this.f42980p.addAll(this.f42978n);
        this.f42981q.notifyDataSetChanged();
        m48414Qa();
    }

    /* renamed from: Da */
    public final boolean m48403Da(ClassPPT item) {
        Iterator<ClassPPT> it = this.f42986v.iterator();
        while (it.hasNext()) {
            if (item.getAid() == it.next().getAid()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: Ea */
    public boolean m48404Ea() {
        int i11 = this.f42987w;
        return i11 == 30577 || i11 == 30578;
    }

    /* renamed from: Ja */
    public final void m48407Ja(ClassPPT task) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("folder", task);
        C12265d.m47318b().m47322e("course", this.f42970f);
        C12265d.m47318b().m47322e("clazz", this.f42971g);
        bundle.putInt(ResourceSelectorFragment.f79081U, this.f42987w);
        bundle.putInt(GroupSelectorFragment.f47336P, this.f42988x);
        bundle.putInt("showToolBar", this.f42989y);
        ClassPPTFragment classPPTFragment = new ClassPPTFragment();
        classPPTFragment.setArguments(bundle);
        ((HubFragment) getParentFragment()).m22180k9(classPPTFragment, false, true);
    }

    /* renamed from: Ka */
    public final void m48408Ka(ClassPPT task) {
        if (task == null) {
            return;
        }
        if (task.getType() == 4 || task.getType() == 7) {
            m48407Ja(task);
            return;
        }
        if (task.getType() == 5) {
            m48411Na(task);
            C35163c.m139598Z();
            return;
        }
        try {
            C35163c.m139597Y();
            JSONObject jSONObject = !C26117w.m106865q(task.getExtraInfo()) ? new JSONObject(task.getExtraInfo()) : null;
            if (jSONObject != null) {
                WebViewerParams webViewerParams = new WebViewerParams();
                webViewerParams.setUrl(jSONObject.optString("url"));
                webViewerParams.setUseClientTool(2);
                Intent intent = new Intent(this.f42969e, (Class<?>) WebAppViewerActivity.class);
                intent.putExtra("webViewerParams", webViewerParams);
                startActivity(intent);
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: La */
    public final void m48409La() {
        try {
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUrl(C21883s.m86658E2(C26117w.m106867s(this.f42970f.name) ? "" : URLEncoder.encode(this.f42970f.name, "utf-8"), this.f42970f.f23564id));
            webViewerParams.setUseClientTool(0);
            webViewerParams.setToolbarType(0);
            Intent intent = new Intent(getContext(), (Class<?>) WebAppViewerActivity.class);
            intent.putExtra("webViewerParams", webViewerParams);
            startActivity(intent);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: Ma */
    public final void m48410Ma() {
        if (this.f42970f == null) {
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        webViewerParams.setUrl(C37477c.m154048n(this.f42970f.f23564id, AccountManager.m97946E().m97969F().getFid()));
        Intent intent = new Intent(getContext(), (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, 1005);
    }

    /* renamed from: Na */
    public final void m48411Na(ClassPPT task) {
        long aid = task.getAid();
        Intent intent = new Intent(this.f42969e, (Class<?>) ShowNoteActivity.class);
        intent.putExtra("courseId", this.f42970f.f23564id);
        intent.putExtra("isMirror", this.f42970f.isMirror);
        Clazz clazz = this.f42971g;
        if (clazz != null) {
            intent.putExtra("classId", clazz.f23564id);
        }
        intent.putExtra("editorName", this.f42970f.name);
        intent.putExtra("role", this.f42970f.role);
        intent.putExtra("teachPlanId", aid + "");
        intent.putExtra(C10883e.f36843a, C10883e.f36860i0);
        if (C39327a.f143039q) {
            intent.putExtra("list_tools", new int[]{C7688e.f24982k, C7688e.f24978g, C7688e.f24984m, C7688e.f24983l, C7688e.f24977f, C7688e.f24997z, C7688e.f24971b, C7688e.f24979h, C7688e.f24987p, C7688e.f24951I, C7688e.f24961S, C7688e.f24981j, C7688e.f24948F, C7688e.f24964V, C7688e.f24946D, C7688e.f24970a0, C7688e.f24950H, C7688e.f24975d, C7688e.f24954L});
        } else {
            intent.putExtra("list_tools", new int[]{C7688e.f24982k, C7688e.f24978g, C7688e.f24984m, C7688e.f24983l, C7688e.f24977f, C7688e.f24997z, C7688e.f24971b, C7688e.f24979h, C7688e.f24987p, C7688e.f24951I, C7688e.f24961S, C7688e.f24981j, C7688e.f24952J, C7688e.f24948F, C7688e.f24964V, C7688e.f24946D, C7688e.f24970a0, C7688e.f24990s, C7688e.f24950H, C7688e.f24975d, C7688e.f24954L});
        }
        startActivityForResult(intent, 1006);
    }

    /* renamed from: Oa */
    public final void m48412Oa(ClassPPT task) {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m86795N6(task.getAid(), this.f42987w == 30578 ? 1 : 0));
        webViewerParams.setUseClientTool(2);
        Intent intent = new Intent(this.f42969e, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: Pa */
    public final void m48413Pa(ClassPPT task) {
        Intent intent = new Intent(getContext(), (Class<?>) CreatePptFolderActivity.class);
        intent.putExtra("mode", 1);
        intent.putExtra("course", (Parcelable) C6932e.m25626h(this.f42970f));
        intent.putExtra("editItem", task);
        intent.putExtra("folder", this.f42990z);
        startActivityForResult(intent, 37141);
    }

    /* renamed from: Qa */
    public void m48414Qa() throws Resources.NotFoundException {
        if (this.f42980p.isEmpty()) {
            String string = getResources().getString(C8207R.string.course_no_ppt_activity_add);
            String string2 = getResources().getString(C8207R.string.course_no_teach_plan);
            SpannableString spannableString = new SpannableString(string2);
            int iIndexOf = string2.indexOf(string);
            spannableString.setSpan(new ForegroundColorSpan(-16737793), iIndexOf, string.length() + iIndexOf, 33);
            this.f42982r.setText(spannableString);
            this.f42982r.setOnClickListener(new ViewOnClickListenerC12525u());
            if (m48404Ea()) {
                this.f42983s.setVisibility(0);
                this.f42982r.setVisibility(8);
                if (getActivity() instanceof CoursePreparationListActivity) {
                    ((CoursePreparationListActivity) getActivity()).m26191H5(false);
                }
            } else {
                this.f42983s.setVisibility(8);
                this.f42982r.setVisibility(0);
            }
        } else {
            this.f42983s.setVisibility(8);
            this.f42982r.setVisibility(8);
            if (getActivity() instanceof CoursePreparationListActivity) {
                ((CoursePreparationListActivity) getActivity()).m26191H5(true);
            }
        }
        m48352Ha();
    }

    /* renamed from: Sa */
    public final void m48415Sa(ClassPPT task) {
        Intent intent = new Intent(getContext(), (Class<?>) MissionNameEditActivity.class);
        intent.putExtra(C6929b.f21816b, task);
        startActivityForResult(intent, 37138);
    }

    /* renamed from: Ua */
    public void m48417Ua(final ClassPPT task) throws Resources.NotFoundException {
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        String string = getResources().getString(C8207R.string.delete_ppt);
        if ((task.getType() == 4 || task.getType() == 7) && task.getChildFileNum() > 0) {
            string = "该文件夹下有" + task.getChildFileNum() + "个文件，是否全部删除？";
        }
        customerDialog.m24858C(string).m24867L(C25727R.string.common_delete, new DialogInterfaceOnClickListenerC12520p(task)).m24862G(C25727R.string.dialog_cancel_button, null);
        customerDialog.show();
    }

    /* renamed from: Wa */
    public final void m48419Wa(String msg, List<CloudDiskFile1> attachments) {
        CustomerDialog customerDialog = new CustomerDialog(getContext());
        customerDialog.m24858C(msg).m24869N("更新", new DialogInterfaceOnClickListenerC12499e0(attachments)).m24862G(C25727R.string.dialog_cancel_button, null);
        customerDialog.show();
    }

    /* renamed from: Xa */
    public final void m48420Xa(C32518b<CourseBaseResponse> response, List<CloudDiskFile1> selectedCloudList) {
        CustomerDialog customerDialog = new CustomerDialog(getContext());
        customerDialog.m24858C(response.f125855c.getMsg()).m24869N(response.f125855c.getResult() == 3 ? "添加" : "更新", new DialogInterfaceOnClickListenerC12530z(response, selectedCloudList)).m24862G(C25727R.string.dialog_cancel_button, new DialogInterfaceOnClickListenerC12529y(response, selectedCloudList));
        customerDialog.show();
    }

    /* renamed from: ab */
    public final void m48423ab(ClassPPT folder) {
        Iterator<ClassPPT> it = this.f42980p.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ClassPPT next = it.next();
            if (next.getAid() == folder.getAid()) {
                next.setTitle(folder.getTitle());
                next.setShareType(folder.getShareType());
                break;
            }
        }
        this.f42981q.notifyDataSetChanged();
    }

    /* renamed from: bb */
    public final void m48424bb(ClassPPT task) {
        Iterator<ClassPPT> it = this.f42980p.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ClassPPT next = it.next();
            if (next.getAid() == task.getAid()) {
                next.setTitle(task.getTitle());
                break;
            }
        }
        this.f42981q.notifyDataSetChanged();
    }

    /* renamed from: eb */
    public void m48429eb() {
        if (this.f42989y == 1) {
            this.f42976l.setVisibility(8);
            return;
        }
        this.f42976l.setVisibility(0);
        this.f42976l.getRightAction().setVisibility(0);
        if (this.f42987w != 30577) {
            this.f42976l.getRightAction().setActionIcon(this.f42976l.getIconPlus());
            return;
        }
        List<ClassPPT> list = this.f42986v;
        if (list == null || list.isEmpty()) {
            this.f42976l.getRightAction().setVisibility(8);
            return;
        }
        this.f42976l.getRightAction().setText("确定(" + this.f42986v.size() + ")");
        this.f42976l.getRightAction().setTextColor(getResources().getColor(C8207R.color.chaoxing_blue));
    }

    /* renamed from: fa */
    public final void m48430fa(List<CloudDiskFile1> selectedCloudList) {
        String str;
        if (this.f42958F != 0) {
            m48427db(selectedCloudList);
            return;
        }
        String strM107913D = C41243d.m166798a().m107913D(selectedCloudList);
        InterfaceC37478d interfaceC37478d = (InterfaceC37478d) C32535s.m132429a().m135176k(new C12528x()).m135168c("https://mobilelearn.chaoxing.com/").m160426g(InterfaceC37478d.class);
        String str2 = this.f42970f.f23564id;
        if (this.f42990z == null) {
            str = "0";
        } else {
            str = this.f42990z.getAid() + "";
        }
        interfaceC37478d.m154170p(str2, strM107913D, str).observe(this, new C12527w(selectedCloudList));
    }

    /* renamed from: ha */
    public final void m48431ha(ClassPPT task) {
        Intent intent = new Intent(getContext(), (Class<?>) PptFolderListActivity.class);
        intent.putExtra("course", (Parcelable) this.f42970f);
        intent.putExtra("parentFolder", this.f42990z);
        intent.putExtra(ResourceSelectorFragment.f79081U, this.f42987w);
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        arrayList.add(task);
        intent.putParcelableArrayListExtra("moveList", arrayList);
        startActivityForResult(intent, 37143);
    }

    /* renamed from: ja */
    public final void m48432ja(ClassPPT task) {
        this.f42954B.m46026a(this.f42970f.f23564id, task.getAid() + "", task.getPaid() + "").observe(this, new C12504h());
    }

    /* renamed from: ua */
    public final HashMap<String, String> m48437ua() {
        HashMap<String, String> map = new HashMap<>();
        map.put("destPathArr", C0133a.m642g(new String[]{getResources().getString(C8207R.string.course), this.f42970f.name, getResources().getString(C8207R.string.course_courseware)}));
        return map;
    }

    /* renamed from: va */
    public final void m48438va(boolean refresh, int page) {
        String str;
        if (this.f42970f == null) {
            return;
        }
        InterfaceC37478d interfaceC37478d = (InterfaceC37478d) C32535s.m132429a().m135176k(new C12503g0()).m135168c("https://mobilelearn.chaoxing.com/").m160426g(InterfaceC37478d.class);
        String str2 = this.f42970f.f23564id;
        Clazz clazz = this.f42971g;
        String str3 = clazz == null ? "" : clazz.f23564id;
        if (this.f42990z == null) {
            str = "0";
        } else {
            str = this.f42990z.getAid() + "";
        }
        interfaceC37478d.m154074G0(str2, str3, page, 100, str, 1).observe(getViewLifecycleOwner(), new C12526v(refresh));
    }

    /* renamed from: wa */
    public final void m48439wa(boolean refresh, int page, int ifPPTList) {
        if (this.f42970f == null) {
            return;
        }
        InterfaceC37478d interfaceC37478d = (InterfaceC37478d) C32535s.m132429a().m135176k(new C12511k0()).m135168c("https://mobilelearn.chaoxing.com/").m160426g(InterfaceC37478d.class);
        String str = this.f42970f.f23564id;
        Clazz clazz = this.f42971g;
        interfaceC37478d.m154093M1(str, clazz == null ? "" : clazz.f23564id, AccountManager.m97946E().m97969F().getPuid(), page, 100, ifPPTList).observe(getViewLifecycleOwner(), new C12509j0(refresh));
    }

    /* renamed from: xa */
    public List<ClassPPT> m48440xa() {
        return this.f42986v;
    }

    /* renamed from: za */
    public final void m48441za(C32518b<CourseBaseResponse> apiResponse, ClassPPT task) throws Resources.NotFoundException {
        if (apiResponse.f125855c.getResult() != 1) {
            C6518a.m23606k(getContext(), apiResponse.f125855c.getErrorMsg()).m23623s();
            return;
        }
        if (task != null) {
            Iterator<ClassPPT> it = this.f42980p.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (it.next().getAid() == task.getAid()) {
                    it.remove();
                    break;
                }
            }
        }
        if (task != null) {
            Iterator<ClassPPT> it2 = this.f42978n.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                } else if (it2.next().getAid() == task.getAid()) {
                    it2.remove();
                    break;
                }
            }
        }
        this.f42981q.notifyDataSetChanged();
        m48414Qa();
    }

    /* renamed from: Ga */
    private void m48350Ga(ClassPPT moveFolder) {
        String str;
        InterfaceC37478d interfaceC37478d = (InterfaceC37478d) C32535s.m132429a().m135176k(new C12508j()).m135168c("https://mobilelearn.chaoxing.com/").m160426g(InterfaceC37478d.class);
        String str2 = this.f42953A.getAid() + "";
        if (this.f42990z == null) {
            str = "0";
        } else {
            str = this.f42990z.getAid() + "";
        }
        interfaceC37478d.m154174q0(str2, str, moveFolder.getAid() + "", this.f42970f.f23564id).observe(this, new C12506i(moveFolder));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ga */
    public void m48375ga() {
        List<String> listM48399ya = m48399ya();
        CloudSelectRules cloudSelectRules = new CloudSelectRules();
        cloudSelectRules.setMaxCount(100);
        cloudSelectRules.setTitleClickAble(1);
        cloudSelectRules.setFolderEnable(1);
        cloudSelectRules.setSupportExp(listM48399ya);
        cloudSelectRules.setSubscribeSupportExp(new ArrayList());
        ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39758a(this, cloudSelectRules).observe(this, new C12494c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: pa */
    public void m48385pa(ArrayList<CloudDiskFile1> selectedCloudList) {
        Iterator<CloudDiskFile1> it = selectedCloudList.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            try {
                if (Long.parseLong(it.next().getSize()) > 209715200) {
                    it.remove();
                    i11++;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        m48430fa(selectedCloudList);
        if (i11 > 0) {
            C6518a.m23606k(getActivity(), "部分PPT大于200M，无法打开").m23623s();
        }
    }

    /* renamed from: Fa */
    public void m48405Fa(boolean refresh, int page) {
        if (!isAdded()) {
            return;
        }
        this.f42985u = page;
        if (m48404Ea()) {
            m48439wa(refresh, page, 2);
        } else {
            m48438va(refresh, page);
        }
    }

    /* renamed from: Ia */
    public void m48406Ia(int mode) {
        if (mode == 36865) {
            this.f42981q.m48330v(true);
            this.f42981q.notifyDataSetChanged();
        } else {
            this.f42981q.m48330v(false);
            this.f42981q.notifyDataSetChanged();
        }
    }

    /* renamed from: Ta */
    public void m48416Ta(ClassPPT task) {
        C35163c.m139599a();
        this.f42959G = task;
        C40279a c40279a = new C40279a();
        c40279a.m163557B(getContext(), m48391sa(), "", false);
        c40279a.m163574x(new C12492b());
        c40279a.m163576z(this.f42976l);
    }

    /* renamed from: Va */
    public final void m48418Va() {
        String string = getContext().getString(C8207R.string.class_upload_ppt);
        String string2 = getContext().getString(C8207R.string.create_teach_plan);
        String string3 = getContext().getString(C8207R.string.create_folder);
        String string4 = getContext().getString(C8207R.string.common_batch_edit);
        ArrayList arrayList = new ArrayList();
        arrayList.add(string);
        arrayList.add(string2);
        arrayList.add(string3);
        arrayList.add(string4);
        CToolbar cToolbar = this.f42976l;
        cToolbar.m31338d(cToolbar.getRightAction(), arrayList, this.f42956D);
    }

    /* renamed from: Ya */
    public final void m48421Ya(ClassPPT task) {
        int i11;
        String str;
        if (task.getTopsign() == 0) {
            i11 = 1;
        } else {
            i11 = 0;
        }
        InterfaceC37478d interfaceC37478d = (InterfaceC37478d) C32535s.m132429a().m135176k(new C12514m()).m135168c("https://mobilelearn.chaoxing.com/").m160426g(InterfaceC37478d.class);
        String str2 = this.f42970f.f23564id;
        String str3 = task.getAid() + "";
        if (this.f42990z == null) {
            str = "0";
        } else {
            str = this.f42990z.getAid() + "";
        }
        interfaceC37478d.m154089L0(str2, str3, i11, str).observe(this, new C12512l(task));
    }

    /* renamed from: Za */
    public final void m48422Za(List<CloudDiskFile1> attachments) {
        String strM107913D = C41243d.m166798a().m107913D(attachments);
        ((InterfaceC37478d) C32535s.m132429a().m135176k(new C12505h0()).m135168c("https://mobilelearn.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154086K0(this.f42959G.getAid() + "", strM107913D).observe(this, new C12501f0());
    }

    /* renamed from: da */
    public final void m48426da(ClassPPT task) {
        m48416Ta(task);
    }

    /* renamed from: db */
    public final void m48427db(List<CloudDiskFile1> attachments) {
        String strM107913D = C41243d.m166798a().m107913D(attachments);
        ((InterfaceC37478d) C32535s.m132429a().m135176k(new C12497d0()).m135168c("https://mobilelearn.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154069E1(this.f42959G.getAid() + "", strM107913D).observe(this, new C12495c0(attachments));
    }

    /* renamed from: ea */
    public final void m48428ea() {
        EventBus.getDefault().postSticky(new C12263b(this.f42978n));
        Intent intent = new Intent(getContext(), (Class<?>) EditAllPptTaskActivity.class);
        intent.putExtra("folder", this.f42990z);
        intent.putExtra("course", (Parcelable) C6932e.m25626h(this.f42970f));
        startActivity(intent);
    }

    /* renamed from: la */
    public final void m48433la(List<CloudDiskFile1> attachments, boolean isUpdate) {
        String str;
        String str2;
        String str3;
        String strM107913D = C41243d.m166798a().m107913D(attachments);
        InterfaceC37478d interfaceC37478d = (InterfaceC37478d) C32535s.m132429a().m135176k(new C12493b0()).m135168c("https://mobilelearn.chaoxing.com/").m160426g(InterfaceC37478d.class);
        String str4 = this.f42970f.f23564id;
        Clazz clazz = this.f42971g;
        if (clazz == null) {
            str = "";
        } else {
            str = clazz.f23564id;
        }
        String fid = AccountManager.m97946E().m97969F().getFid();
        if (!isUpdate) {
            str2 = "";
        } else {
            str2 = "1";
        }
        if (this.f42990z == null) {
            str3 = "0";
        } else {
            str3 = this.f42990z.getAid() + "";
        }
        interfaceC37478d.m154188v(str4, str, strM107913D, fid, str2, str3).observe(this, new C12491a0());
    }

    /* renamed from: ma */
    public final void m48434ma(ClassPPT task) {
        ((InterfaceC37478d) C32535s.m132429a().m135176k(new C12524t()).m135168c("https://mobilelearn.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154173q(task.getAid() + "").observe(this, new C12523s(task));
    }

    /* renamed from: na */
    public final void m48435na(ClassPPT task) {
        ((InterfaceC37478d) C32535s.m132429a().m135176k(new C12522r()).m135168c("https://mobilelearn.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154173q(task.getAid() + "").observe(this, new C12521q(task));
    }

    /* renamed from: oa */
    public final void m48436oa(ClassPPT task) {
        if (task.getType() != 4 && task.getType() != 7) {
            m48434ma(task);
        } else {
            m48435na(task);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        if (getActivity() instanceof InterfaceC8100a) {
            ((InterfaceC8100a) getActivity()).addMessageReceiver(this.f42968P);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        ClassPPT classPPT;
        ClassPPT classPPT2;
        ClassPPT classPPT3;
        if (requestCode != 37137 && requestCode != 1005) {
            if (requestCode == 37138) {
                if (resultCode == -1 && data != null && (classPPT3 = (ClassPPT) data.getParcelableExtra(C6929b.f21816b)) != null) {
                    m48424bb(classPPT3);
                }
            } else if (requestCode == 37142) {
                if (resultCode == -1 && data != null && (classPPT2 = (ClassPPT) data.getParcelableExtra("folder")) != null) {
                    this.f42980p.add(0, classPPT2);
                    this.f42981q.notifyDataSetChanged();
                }
            } else if (requestCode == 37141 && resultCode == -1 && data != null && (classPPT = (ClassPPT) data.getParcelableExtra("folder")) != null) {
                m48423ab(classPPT);
            }
        } else if (resultCode == -1) {
            this.f42985u = 1;
            m48405Fa(true, 1);
        }
        if (requestCode == 37143 && resultCode == -1 && data != null) {
            m48350Ga((ClassPPT) data.getParcelableExtra("folder"));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f42969e = activity;
        EventBus.getDefault().register(this);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        if (container == null) {
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        this.f42954B = (CoursePptViewModel) new ViewModelProvider(this).get(CoursePptViewModel.class);
        Bundle arguments = getArguments();
        this.f42988x = arguments.getInt(GroupSelectorFragment.f47336P, 36864);
        this.f42989y = arguments.getInt("showToolBar", 0);
        this.f42990z = (ClassPPT) arguments.getParcelable("folder");
        this.f42987w = arguments.getInt(ResourceSelectorFragment.f79081U, f42943U);
        this.f42970f = (Course) C12265d.m47318b().m47320c("course");
        this.f42971g = (Clazz) C12265d.m47318b().m47320c("clazz");
        View viewInflate = inflater.inflate(C8207R.layout.class_ppt_task_list, (ViewGroup) null);
        initView(viewInflate);
        m48405Fa(false, this.f42985u);
        SwipeBackLayout swipeBackLayout = new SwipeBackLayout(getContext());
        this.f42977m = swipeBackLayout;
        swipeBackLayout.m107196u();
        this.f42977m.setOnSwipeBackListener(new C12510k());
        View viewM107188m = this.f42977m.m107188m(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewM107188m;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        EventBus.getDefault().removeAllStickyEvents();
        EventBus.getDefault().unregister(this);
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        if ((getActivity() instanceof InterfaceC8100a) && this.f42968P != null) {
            ((InterfaceC8100a) getActivity()).removeMessageReceiver(this.f42968P);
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
