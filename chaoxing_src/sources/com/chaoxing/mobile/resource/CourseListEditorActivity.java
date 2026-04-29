package com.chaoxing.mobile.resource;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.lib_calculator.C7649b;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.editor.EditorForHtmlFragment;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.resource.C21097f;
import com.chaoxing.mobile.resource.ResCourseAdapter;
import com.chaoxing.mobile.resource.home.HomeResource;
import com.chaoxing.mobile.webapp.p260ui.WebViewerUtil;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.C25727R;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.mobeta.android.dslv.DragSortListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ml.C37764a;
import ml.C37768e;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CourseListEditorActivity extends BaseActivity implements View.OnClickListener, DragSortListView.InterfaceC29071j {

    /* renamed from: D */
    public static final int f76371D = -2;

    /* renamed from: E */
    public static final int f76372E = 9507;

    /* renamed from: a */
    public Button f76376a;

    /* renamed from: b */
    public Button f76377b;

    /* renamed from: c */
    public TextView f76378c;

    /* renamed from: d */
    public Button f76379d;

    /* renamed from: e */
    public DragSortListView f76380e;

    /* renamed from: f */
    public View f76381f;

    /* renamed from: g */
    public Button f76382g;

    /* renamed from: h */
    public Button f76383h;

    /* renamed from: i */
    public View f76384i;

    /* renamed from: j */
    public View f76385j;

    /* renamed from: k */
    public Resource f76386k;

    /* renamed from: m */
    public Account f76388m;

    /* renamed from: o */
    public ResCourseAdapter f76390o;

    /* renamed from: p */
    public C37768e f76391p;

    /* renamed from: q */
    public int f76392q;

    /* renamed from: r */
    public String f76393r;

    /* renamed from: s */
    public int f76394s;

    /* renamed from: t */
    public boolean f76395t;

    /* renamed from: u */
    public int f76396u;

    /* renamed from: w */
    public C37764a f76398w;

    /* renamed from: l */
    public Handler f76387l = new Handler();

    /* renamed from: n */
    public List<Resource> f76389n = new ArrayList();

    /* renamed from: v */
    public List<Resource> f76397v = new ArrayList();

    /* renamed from: x */
    public DragSortListView.InterfaceC29065d f76399x = new C20800d();

    /* renamed from: y */
    public AdapterView.OnItemClickListener f76400y = new C20801e();

    /* renamed from: z */
    public ResCourseAdapter.InterfaceC20850m f76401z = new C20802f();

    /* renamed from: A */
    public C21097f.c0 f76373A = new C20797a();

    /* renamed from: B */
    public C21097f.d0 f76374B = new C20798b();

    /* renamed from: C */
    public C21097f.g0 f76375C = new C20799c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.CourseListEditorActivity$a */
    public class C20797a implements C21097f.c0 {
        public C20797a() {
        }

        @Override // com.chaoxing.mobile.resource.C21097f.c0
        /* renamed from: a */
        public List<Resource> mo45385a() {
            return CourseListEditorActivity.this.f76397v;
        }

        @Override // com.chaoxing.mobile.resource.C21097f.c0
        /* renamed from: b */
        public Resource mo45386b() {
            return C21097f.m83251B(CourseListEditorActivity.this.f76386k);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.CourseListEditorActivity$b */
    public class C20798b implements C21097f.d0 {
        public C20798b() {
        }

        @Override // com.chaoxing.mobile.resource.C21097f.d0
        /* renamed from: f */
        public void mo45392f(Resource folder, List<Resource> movedList) {
            CourseListEditorActivity.this.f76397v.clear();
            CourseListEditorActivity.this.f76390o.notifyDataSetChanged();
            CourseListEditorActivity.this.m82259P5();
        }

        @Override // com.chaoxing.mobile.resource.C21097f.d0
        /* renamed from: a */
        public void mo45387a(Resource folder, List<Resource> movedList) {
            WebViewerUtil.m93623c().m93628g();
            CourseListEditorActivity.this.f76379d.setEnabled(true);
            CourseListEditorActivity.this.f76381f.setVisibility(8);
            if (CourseListEditorActivity.this.m82227C5()) {
                for (Resource resource : movedList) {
                    Iterator<Resource> it = CourseListEditorActivity.this.f76386k.getSubResource().iterator();
                    while (it.hasNext()) {
                        Resource next = it.next();
                        if (C26117w.m106852d(resource.getCataid(), next.getCataid()) && C26117w.m106852d(resource.getKey(), next.getKey())) {
                            it.remove();
                        }
                    }
                }
                for (Resource resource2 : movedList) {
                    Iterator it2 = CourseListEditorActivity.this.f76389n.iterator();
                    while (it2.hasNext()) {
                        Resource resource3 = (Resource) it2.next();
                        if (C26117w.m106852d(resource2.getCataid(), resource3.getCataid()) && C26117w.m106852d(resource2.getKey(), resource3.getKey())) {
                            it2.remove();
                        }
                    }
                }
                CourseListEditorActivity.this.f76397v.clear();
                CourseListEditorActivity.this.f76390o.notifyDataSetChanged();
                CourseListEditorActivity.this.m82259P5();
            }
        }

        @Override // com.chaoxing.mobile.resource.C21097f.d0
        /* renamed from: c */
        public void mo45389c() {
            WebViewerUtil.m93623c().m93628g();
        }

        @Override // com.chaoxing.mobile.resource.C21097f.d0
        /* renamed from: e */
        public void mo45391e(List<Resource> deleteList) {
            WebViewerUtil.m93623c().m93628g();
            CourseListEditorActivity.this.f76379d.setEnabled(true);
            CourseListEditorActivity.this.f76381f.setVisibility(8);
            if (CourseListEditorActivity.this.m82227C5()) {
                for (Resource resource : deleteList) {
                    Iterator<Resource> it = CourseListEditorActivity.this.f76386k.getSubResource().iterator();
                    while (it.hasNext()) {
                        Resource next = it.next();
                        if (C26117w.m106852d(resource.getCataid(), next.getCataid()) && C26117w.m106852d(resource.getKey(), next.getKey())) {
                            it.remove();
                        }
                    }
                }
                for (Resource resource2 : deleteList) {
                    Iterator it2 = CourseListEditorActivity.this.f76389n.iterator();
                    while (it2.hasNext()) {
                        Resource resource3 = (Resource) it2.next();
                        if (C26117w.m106852d(resource2.getCataid(), resource3.getCataid()) && C26117w.m106852d(resource2.getKey(), resource3.getKey())) {
                            it2.remove();
                        }
                    }
                }
                CourseListEditorActivity.this.f76397v.clear();
                CourseListEditorActivity.this.f76390o.notifyDataSetChanged();
                CourseListEditorActivity.this.m82259P5();
            }
        }

        @Override // com.chaoxing.mobile.resource.C21097f.d0
        /* renamed from: b */
        public void mo45388b(Resource item) {
        }

        @Override // com.chaoxing.mobile.resource.C21097f.d0
        /* renamed from: d */
        public void mo45390d(Resource folder, Resource item) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.CourseListEditorActivity$c */
    public class C20799c implements C21097f.g0 {
        public C20799c() {
        }

        @Override // com.chaoxing.mobile.resource.C21097f.g0
        /* renamed from: a */
        public void mo26204a(List<Resource> courseList) {
            Resource resourceM83263A;
            if (CourseListEditorActivity.this.isFinishing()) {
                return;
            }
            CourseListEditorActivity.this.f76381f.setVisibility(8);
            if (CourseListEditorActivity.this.m82228E5()) {
                return;
            }
            Resource resourceM83267F = C21097f.m83252H().m83267F();
            if (CourseListEditorActivity.this.m82227C5() && !C26117w.m106865q(CourseListEditorActivity.this.f76393r) && (resourceM83263A = C21097f.m83252H().m83263A("100000017", CourseListEditorActivity.this.f76393r)) != null) {
                resourceM83267F = resourceM83263A;
            }
            CourseListEditorActivity.this.m82231O5(resourceM83267F);
        }

        @Override // com.chaoxing.mobile.resource.C21097f.g0
        public void onStart() {
            CourseListEditorActivity.this.isFinishing();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.CourseListEditorActivity$d */
    public class C20800d implements DragSortListView.InterfaceC29065d {
        public C20800d() {
        }

        @Override // com.mobeta.android.dslv.DragSortListView.InterfaceC29065d
        /* renamed from: c */
        public void mo82265c(int from, int to2) {
            if (((Resource) CourseListEditorActivity.this.f76389n.get(from)).getTopsign() != ((Resource) CourseListEditorActivity.this.f76389n.get(to2)).getTopsign()) {
                return;
            }
            CourseListEditorActivity.this.f76389n.add(to2, (Resource) CourseListEditorActivity.this.f76389n.remove(from));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.CourseListEditorActivity$e */
    public class C20801e implements AdapterView.OnItemClickListener {
        public C20801e() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (CommonUtils.isFastClick()) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            Resource resource = (Resource) parent.getItemAtPosition(position);
            if (CourseListEditorActivity.this.m82227C5()) {
                ((CheckBox) view.findViewById(C8207R.id.cb_selector)).setChecked(!r1.isChecked());
            } else if (CourseListEditorActivity.this.m82228E5()) {
                if (CourseListEditorActivity.this.m82262w5(resource)) {
                    CourseListEditorActivity.this.m82258L5(resource);
                } else if (C21081a0.m83141a(resource).getCfid() == -2) {
                    C6518a.m23606k(CourseListEditorActivity.this, "已在首页").m23623s();
                } else {
                    C6518a.m23606k(CourseListEditorActivity.this, "不能移动到该目录").m23623s();
                }
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.CourseListEditorActivity$f */
    public class C20802f implements ResCourseAdapter.InterfaceC20850m {
        public C20802f() {
        }

        @Override // com.chaoxing.mobile.resource.ResCourseAdapter.InterfaceC20850m
        /* renamed from: a */
        public boolean mo82266a(Resource item) {
            return CourseListEditorActivity.this.m82262w5(item);
        }

        @Override // com.chaoxing.mobile.resource.ResCourseAdapter.InterfaceC20850m
        /* renamed from: b */
        public void mo82267b(boolean checked, Resource item) {
            if (checked) {
                CourseListEditorActivity.this.f76397v.add(item);
            } else {
                CourseListEditorActivity.this.f76397v.remove(item);
            }
            CourseListEditorActivity.this.m82259P5();
        }

        @Override // com.chaoxing.mobile.resource.ResCourseAdapter.InterfaceC20850m
        /* renamed from: c */
        public boolean mo82268c(Resource item) {
            return CourseListEditorActivity.this.m82254G5(item);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.CourseListEditorActivity$g */
    public class DialogInterfaceOnClickListenerC20803g implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f76408a;

        public DialogInterfaceOnClickListenerC20803g(final CustomerDialog val$cd) {
            this.f76408a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f76408a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.CourseListEditorActivity$h */
    public class DialogInterfaceOnClickListenerC20804h implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC20804h() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CourseListEditorActivity.this.m82252y5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.CourseListEditorActivity$i */
    public class C20805i implements C21097f.j0 {
        public C20805i() {
        }

        @Override // com.chaoxing.mobile.resource.C21097f.j0
        /* renamed from: a */
        public void mo45382a(Resource item, Result result) throws InterruptedException {
            if (CourseListEditorActivity.this.isFinishing()) {
                return;
            }
            if (result.getStatus() != 1) {
                CourseListEditorActivity.this.f76379d.setEnabled(true);
                CourseListEditorActivity.this.f76381f.setVisibility(8);
                C6518a.m23606k(CourseListEditorActivity.this, result.getMessage()).m23623s();
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(CourseListEditorActivity.this.f76397v);
            CourseListEditorActivity.this.f76397v.clear();
            CourseListEditorActivity.this.f76391p.m155326i(CourseListEditorActivity.this.f76388m.getUid());
            C21097f.m83252H().m83290m(arrayList);
            C21097f c21097fM83252H = C21097f.m83252H();
            CourseListEditorActivity courseListEditorActivity = CourseListEditorActivity.this;
            c21097fM83252H.m83271K(courseListEditorActivity, courseListEditorActivity);
        }

        @Override // com.chaoxing.mobile.resource.C21097f.j0
        /* renamed from: b */
        public void mo45383b(Resource item) {
            CourseListEditorActivity.this.f76379d.setEnabled(false);
            CourseListEditorActivity.this.f76381f.setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.CourseListEditorActivity$j */
    public class RunnableC20806j implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Resource val$folder;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.CourseListEditorActivity$j$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C21093d.m83207h().m83216m();
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(CourseListEditorActivity.this.f76397v);
                CourseListEditorActivity.this.f76397v.clear();
                C21097f.m83252H().m83291n(RunnableC20806j.this.val$folder, arrayList);
                CourseListEditorActivity.this.finish();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public RunnableC20806j(final Resource val$folder) {
            this.val$folder = val$folder;
        }

        @Override // java.lang.Runnable
        public void run() throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            for (Resource resource : CourseListEditorActivity.this.f76397v) {
                HomeResource homeResource = new HomeResource();
                homeResource.setUserId(CourseListEditorActivity.this.f76388m.getUid());
                homeResource.setCataid(resource.getCataid());
                homeResource.setKey(resource.getKey());
                homeResource.setUpdateTime(System.currentTimeMillis());
                homeResource.setResourceJson(C41243d.m166798a().m107913D(resource));
                if (!CourseListEditorActivity.this.f76398w.m155305k(CourseListEditorActivity.this.f76388m.getUid(), homeResource.getCataid(), homeResource.getKey())) {
                    CourseListEditorActivity.this.f76398w.m155301g(homeResource);
                }
            }
            CourseListEditorActivity.this.f76387l.post(new a());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.CourseListEditorActivity$k */
    public class C20807k implements C21097f.j0 {

        /* renamed from: a */
        public final /* synthetic */ Resource f76412a;

        public C20807k(final Resource val$folder) {
            this.f76412a = val$folder;
        }

        @Override // com.chaoxing.mobile.resource.C21097f.j0
        /* renamed from: a */
        public void mo45382a(Resource item, Result result) throws InterruptedException {
            if (CourseListEditorActivity.this.isFinishing()) {
                return;
            }
            if (result.getStatus() != 1) {
                CourseListEditorActivity.this.f76379d.setEnabled(true);
                CourseListEditorActivity.this.f76381f.setVisibility(8);
                C6518a.m23606k(CourseListEditorActivity.this, result.getMessage()).m23623s();
                return;
            }
            if (CourseListEditorActivity.this.f76394s == 0) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(CourseListEditorActivity.this.f76397v);
                CourseListEditorActivity.this.f76397v.clear();
                CourseListEditorActivity.this.f76391p.m155326i(CourseListEditorActivity.this.f76388m.getUid());
                C21097f.m83252H().m83292o(this.f76412a, arrayList);
                C21097f c21097fM83252H = C21097f.m83252H();
                CourseListEditorActivity courseListEditorActivity = CourseListEditorActivity.this;
                c21097fM83252H.m83271K(courseListEditorActivity, courseListEditorActivity);
            } else {
                Resource resource = (Resource) CourseListEditorActivity.this.f76397v.get(0);
                long cfid = resource.getCfid();
                resource.setCfid(C21081a0.m83141a(this.f76412a).getCfid());
                resource.setOrder(CourseListEditorActivity.this.f76391p.m155334r(CourseListEditorActivity.this.f76388m.getUid()));
                CourseListEditorActivity.this.f76391p.m155339w(resource);
                resource.setCfid(cfid);
                C21097f.m83252H().m83274N(this.f76412a, resource);
            }
            CourseListEditorActivity.this.finish();
        }

        @Override // com.chaoxing.mobile.resource.C21097f.j0
        /* renamed from: b */
        public void mo45383b(Resource item) {
            CourseListEditorActivity.this.f76379d.setEnabled(false);
            CourseListEditorActivity.this.f76381f.setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.CourseListEditorActivity$l */
    public class C20808l implements C21097f.j0 {
        public C20808l() {
        }

        @Override // com.chaoxing.mobile.resource.C21097f.j0
        /* renamed from: a */
        public void mo45382a(Resource item, Result result) throws InterruptedException {
            if (CourseListEditorActivity.this.isFinishing()) {
                return;
            }
            if (result.getStatus() != 1) {
                CourseListEditorActivity.this.f76379d.setEnabled(true);
                CourseListEditorActivity.this.f76381f.setVisibility(8);
                C6518a.m23606k(CourseListEditorActivity.this, result.getMessage()).m23623s();
                return;
            }
            CourseListEditorActivity.this.f76391p.m155326i(CourseListEditorActivity.this.f76388m.getUid());
            C21097f.m83252H().m83287a0();
            C21097f c21097fM83252H = C21097f.m83252H();
            CourseListEditorActivity courseListEditorActivity = CourseListEditorActivity.this;
            c21097fM83252H.m83271K(courseListEditorActivity, courseListEditorActivity);
            CourseListEditorActivity.this.f76379d.setEnabled(true);
            CourseListEditorActivity.this.f76381f.setVisibility(8);
            CourseListEditorActivity.this.finish();
        }

        @Override // com.chaoxing.mobile.resource.C21097f.j0
        /* renamed from: b */
        public void mo45383b(Resource item) {
            CourseListEditorActivity.this.f76379d.setEnabled(false);
            CourseListEditorActivity.this.f76381f.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C5 */
    public boolean m82227C5() {
        return this.f76392q == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E5 */
    public boolean m82228E5() {
        return this.f76392q == 1;
    }

    /* renamed from: F5 */
    private boolean m82229F5() {
        return (this.f76397v.isEmpty() || this.f76397v.isEmpty() || this.f76397v.size() != this.f76389n.size()) ? false : true;
    }

    /* renamed from: I5 */
    private void m82230I5() {
        Intent intent = new Intent(this, (Class<?>) CourseFolderCreatorActivity.class);
        intent.putExtra("operation", 0);
        startActivityForResult(intent, f76372E);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O5 */
    public void m82231O5(Resource folder) {
        this.f76386k = folder;
        ArrayList arrayList = new ArrayList();
        if (m82227C5()) {
            List<Resource> listM82253A5 = m82253A5(folder);
            List<Resource> listM82264z5 = m82264z5(folder);
            arrayList.addAll(listM82253A5);
            arrayList.addAll(listM82264z5);
            listM82253A5.clear();
            listM82264z5.clear();
        } else if (m82228E5()) {
            for (Resource resource : folder.getSubResource()) {
                if (C26117w.m106852d(resource.getCataid(), "100000017")) {
                    arrayList.add(resource);
                }
            }
        }
        this.f76389n.clear();
        if (m82228E5() && folder.getParent() == null) {
            this.f76389n.add(C21097f.m83252H().m83267F());
        }
        this.f76389n.addAll(arrayList);
        this.f76390o.notifyDataSetChanged();
        arrayList.clear();
    }

    private void initView() {
        this.f76376a = (Button) findViewById(C8207R.id.btnLeft);
        this.f76377b = (Button) findViewById(C8207R.id.btnLeft2);
        this.f76376a.setOnClickListener(this);
        this.f76377b.setOnClickListener(this);
        this.f76378c = (TextView) findViewById(C8207R.id.tvTitle);
        this.f76385j = findViewById(C8207R.id.tv_operation_hint);
        if (m82227C5()) {
            this.f76378c.setText(getString(C8207R.string.common_batch_edit));
            this.f76385j.setVisibility(0);
        } else if (m82228E5()) {
            this.f76378c.setText(getString(C8207R.string.common_move_to));
            this.f76385j.setVisibility(8);
        }
        this.f76379d = (Button) findViewById(C8207R.id.btnRight);
        if (m82227C5()) {
            this.f76379d.setText(getString(C8207R.string.comment_finish));
            this.f76379d.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            this.f76379d.setTextColor(Color.parseColor(WheelView.f45509w));
            this.f76377b.setText(getString(C25727R.string.public_select_all));
            this.f76377b.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            this.f76377b.setTextColor(Color.parseColor(WheelView.f45509w));
            this.f76377b.setVisibility(0);
        } else if (m82228E5()) {
            this.f76379d.setText("");
            this.f76379d.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_create_folder, 0, 0, 0);
            this.f76379d.setVisibility(0);
        }
        this.f76379d.setOnClickListener(this);
        this.f76380e = (DragSortListView) findViewById(C8207R.id.lv_course);
        if (m82227C5()) {
            this.f76380e.setDragEnabled(true);
            this.f76380e.setDropListener(this);
        } else {
            this.f76380e.setDragEnabled(false);
        }
        ResCourseAdapter resCourseAdapter = new ResCourseAdapter(this, this.f76389n);
        this.f76390o = resCourseAdapter;
        resCourseAdapter.m82384y(m82227C5());
        if (m82227C5()) {
            this.f76390o.m82382w(ResCourseAdapter.ShowMode.EDIT.ordinal());
            this.f76390o.m82378s(this.f76401z);
        } else if (m82228E5()) {
            this.f76390o.m82382w(ResCourseAdapter.ShowMode.MOVE.ordinal());
            this.f76390o.m82378s(this.f76401z);
        }
        this.f76380e.setAdapter((ListAdapter) this.f76390o);
        this.f76380e.setOnItemClickListener(this.f76400y);
        this.f76384i = findViewById(C8207R.id.edit_toolbar);
        if (m82227C5()) {
            this.f76384i.setVisibility(0);
        } else {
            this.f76384i.setVisibility(8);
        }
        Button button = (Button) findViewById(C8207R.id.btn_delete);
        this.f76382g = button;
        button.setOnClickListener(this);
        Button button2 = (Button) findViewById(C8207R.id.btn_move);
        this.f76383h = button2;
        button2.setOnClickListener(this);
        this.f76381f = findViewById(C8207R.id.loading);
        this.f76380e.setDragListener(this.f76399x);
    }

    /* renamed from: A5 */
    public final List<Resource> m82253A5(Resource folder) {
        ArrayList arrayList = new ArrayList();
        for (Resource resource : folder.getSubResource()) {
            if (!C26117w.m106852d(resource.getCataid(), "100000017")) {
                Object contents = resource.getContents();
                if (resource.getTopsign() == 1) {
                    int i11 = this.f76396u;
                    if (i11 == 0) {
                        arrayList.add(resource);
                    } else if (i11 == 1) {
                        if (contents instanceof Course) {
                            arrayList.add(resource);
                        }
                    } else if (i11 == 2 && (contents instanceof Clazz)) {
                        arrayList.add(resource);
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: G5 */
    public final boolean m82254G5(Resource item) {
        for (Resource resource : this.f76397v) {
            if (C26117w.m106852d(item.getCataid(), resource.getCataid()) && C26117w.m106852d(item.getKey(), resource.getKey())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: J5 */
    public final void m82256J5() {
        if (this.f76397v.isEmpty()) {
            return;
        }
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C("真的要删除课程吗(>﹏<)");
        customerDialog.m24864I(EditorForHtmlFragment.f41743O1, new DialogInterfaceOnClickListenerC20803g(customerDialog));
        customerDialog.m24869N(C7649b.f24733I, new DialogInterfaceOnClickListenerC20804h());
        customerDialog.show();
    }

    /* renamed from: K5 */
    public final void m82257K5() {
        if (this.f76397v.isEmpty()) {
            return;
        }
        C21097f.m83252H().m83282V(this.f76373A);
        Intent intent = new Intent(this, (Class<?>) CourseListEditorActivity.class);
        intent.putExtra("operation", 1);
        startActivity(intent);
    }

    /* renamed from: P5 */
    public final void m82259P5() {
        if (this.f76397v.isEmpty()) {
            this.f76382g.setBackgroundColor(0);
            this.f76382g.setTextColor(-10066330);
            this.f76383h.setBackgroundColor(0);
            this.f76383h.setTextColor(-10066330);
        } else {
            this.f76382g.setBackgroundColor(getResources().getColor(C8207R.color.color_commen_del));
            this.f76382g.setTextColor(-1);
            this.f76383h.setBackgroundColor(getResources().getColor(C8207R.color.color_commen_move));
            this.f76383h.setTextColor(-1);
        }
        if (m82229F5()) {
            this.f76377b.setText(getString(C25727R.string.public_cancel_select_all));
            this.f76377b.setTextColor(Color.parseColor(WheelView.f45509w));
            this.f76377b.setVisibility(0);
        } else {
            this.f76377b.setText(getString(C25727R.string.public_select_all));
            this.f76377b.setTextColor(Color.parseColor(WheelView.f45509w));
            this.f76377b.setVisibility(0);
        }
    }

    /* renamed from: R5 */
    public final void m82260R5(boolean isSelectAll) {
        if (isSelectAll) {
            this.f76397v.clear();
            this.f76397v.addAll(this.f76389n);
        } else {
            this.f76397v.clear();
        }
        this.f76390o.notifyDataSetChanged();
        m82259P5();
    }

    @Override // com.mobeta.android.dslv.DragSortListView.InterfaceC29071j
    /* renamed from: U */
    public void mo27104U(int from, int to2) {
        if (from == to2) {
            return;
        }
        this.f76390o.notifyDataSetChanged();
        this.f76379d.setVisibility(0);
    }

    /* renamed from: x5 */
    public final Resource m82263x5() {
        Resource resource = new Resource();
        resource.setCataid("100000017");
        FolderInfo folderInfo = new FolderInfo();
        folderInfo.setCfid(-2L);
        folderInfo.setFolderName("加到首页");
        resource.setContent(C41243d.m166798a().m107913D(folderInfo));
        return resource;
    }

    /* renamed from: z5 */
    public final List<Resource> m82264z5(Resource folder) {
        ArrayList arrayList = new ArrayList();
        for (Resource resource : folder.getSubResource()) {
            if (!C26117w.m106852d(resource.getCataid(), "100000017")) {
                Object contents = resource.getContents();
                if (resource.getTopsign() == 0) {
                    int i11 = this.f76396u;
                    if (i11 == 0) {
                        arrayList.add(resource);
                    } else if (i11 == 1) {
                        if (contents instanceof Course) {
                            arrayList.add(resource);
                        }
                    } else if (i11 == 2 && (contents instanceof Clazz)) {
                        arrayList.add(resource);
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y5 */
    public void m82252y5() {
        C21097f.m83252H().m83300w(this, this.f76397v, new C20805i());
    }

    /* renamed from: H5 */
    public final void m82255H5() {
        C21097f.m83252H().m83269I(this);
    }

    /* renamed from: L5 */
    public final void m82258L5(final Resource folder) {
        if (C21081a0.m83141a(folder).getCfid() == -2) {
            this.f76379d.setEnabled(false);
            this.f76381f.setVisibility(0);
            new Thread(new RunnableC20806j(folder)).start();
            return;
        }
        C21097f.m83252H().m83273M(this, this, folder, this.f76397v, new C20807k(folder));
    }

    /* renamed from: T5 */
    public final void m82261T5() {
        C21097f.m83252H().m83286Z(this, this.f76386k, this.f76389n, new C20808l());
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) throws InterruptedException {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 9507 && resultCode == -1 && data != null) {
            WebViewerUtil.m93623c().m93628g();
            Resource resource = (Resource) data.getParcelableExtra("newFolder");
            resource.setOwner(this.f76388m.getUid());
            resource.setUnitId(this.f76388m.getFid());
            if (this.f76389n.size() > 2) {
                resource.setOrder(this.f76389n.get(1).getOrder() - 1);
            }
            this.f76391p.m155324g(resource);
            this.f76389n.add(1, resource);
            this.f76390o.notifyDataSetChanged();
            C21097f.m83252H().m83269I(this);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (CommonUtils.isFastClick()) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        int id2 = v11.getId();
        if (id2 == C8207R.id.btnLeft) {
            onBackPressed();
        } else if (id2 == C8207R.id.btnRight) {
            if (m82227C5()) {
                m82261T5();
            } else if (m82228E5()) {
                m82230I5();
            }
        } else if (id2 == C8207R.id.btn_delete) {
            m82256J5();
        } else if (id2 == C8207R.id.btn_move) {
            m82257K5();
        } else if (id2 == C8207R.id.btnLeft2) {
            if (m82229F5()) {
                m82260R5(false);
            } else {
                m82260R5(true);
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_course_list_editor);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f76392q = extras.getInt("operation");
            this.f76393r = extras.getString("folderKey");
            this.f76394s = extras.getInt("moveMethod");
            this.f76396u = extras.getInt("showMode", 0);
        }
        this.f76398w = new C37764a(this);
        if (m82228E5()) {
            this.f76397v.addAll(C21097f.m83252H().m83266E().mo45385a());
        }
        this.f76388m = AccountManager.m97946E().m97969F();
        this.f76391p = new C37768e(this);
        C21097f.m83252H().m83283W(this.f76375C);
        C21097f.m83252H().m83288k(this.f76374B);
        initView();
        if (m82227C5()) {
            m82255H5();
        } else if (m82228E5()) {
            m82231O5(C21097f.m83252H().m83266E().mo45386b());
        }
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        C21097f.m83252H().m83276P(this.f76375C);
        C21097f.m83252H().m83279S(this.f76374B);
        C21097f.m83252H().m83296s();
        super.onDestroy();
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

    /* renamed from: w5 */
    public final boolean m82262w5(Resource item) {
        FolderInfo folderInfo = (FolderInfo) item.getContents();
        boolean z11 = false;
        if (folderInfo.getCfid() == -2) {
            for (Resource resource : this.f76397v) {
                if (!this.f76398w.m155305k(this.f76388m.getUid(), resource.getCataid(), resource.getKey())) {
                    z11 = true;
                }
            }
            return z11;
        }
        for (Resource resource2 : this.f76397v) {
            if (folderInfo.getCfid() == resource2.getCfid()) {
                return false;
            }
            if (C26117w.m106852d(resource2.getCataid(), "100000017") && ((FolderInfo) item.getContents()).getCfid() == folderInfo.getCfid()) {
                return false;
            }
        }
        return true;
    }
}
