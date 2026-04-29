package com.chaoxing.mobile.resource;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Paint;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.p229ui.CourseChapterSelectorActivity;
import com.chaoxing.mobile.resource.C21093d;
import com.chaoxing.mobile.resource.C21097f;
import com.chaoxing.mobile.resource.RvResCourseAdapter;
import com.chaoxing.mobile.webapp.p260ui.WebViewerUtil;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import m30.C37624f;
import m30.C37625g;
import m30.C37627i;
import m30.InterfaceC37621c;
import m30.InterfaceC37623e;
import m30.InterfaceC37626h;
import ml.C37768e;
import p1063wv.C41243d;
import p740le.C37442g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class SearchMyCourseFragment extends BaseFragment implements View.OnClickListener, InterfaceC37621c {

    /* renamed from: B */
    public static final int f77131B = 34960;

    /* renamed from: C */
    public static final int f77132C = 34961;

    /* renamed from: f */
    public SwipeRecyclerView f77135f;

    /* renamed from: g */
    public RvResCourseAdapter f77136g;

    /* renamed from: h */
    public Button f77137h;

    /* renamed from: j */
    public List<Resource> f77139j;

    /* renamed from: l */
    public String f77141l;

    /* renamed from: m */
    public TextView f77142m;

    /* renamed from: n */
    public InterfaceC21027m f77143n;

    /* renamed from: o */
    public View f77144o;

    /* renamed from: p */
    public int f77145p;

    /* renamed from: q */
    public boolean f77146q;

    /* renamed from: s */
    public C37768e f77148s;

    /* renamed from: y */
    public Resource f77154y;

    /* renamed from: e */
    public Handler f77134e = new Handler();

    /* renamed from: i */
    public List<Resource> f77138i = new ArrayList();

    /* renamed from: k */
    public C21234p f77140k = new C21234p();

    /* renamed from: r */
    public Resource f77147r = null;

    /* renamed from: t */
    public C21097f.g0 f77149t = new C21019e();

    /* renamed from: u */
    public InterfaceC37626h f77150u = new C21020f();

    /* renamed from: v */
    public InterfaceC37623e f77151v = new C21021g();

    /* renamed from: w */
    public Paint f77152w = new Paint();

    /* renamed from: x */
    public RvResCourseAdapter.InterfaceC21012f f77153x = new C21025k();

    /* renamed from: z */
    public C21097f.c0 f77155z = new C21026l();

    /* renamed from: A */
    public C21097f.d0 f77133A = new C21017c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.SearchMyCourseFragment$a */
    public class RunnableC21015a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.SearchMyCourseFragment$a$a */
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
                for (int size = this.val$resultList.size() - 1; size >= 0; size--) {
                    Resource resource = (Resource) this.val$resultList.get(size);
                    if (C26117w.m106852d(resource.getCataid(), "100000017")) {
                        arrayList.add(resource);
                        this.val$resultList.remove(size);
                    }
                }
                this.val$resultList.addAll(arrayList);
                SearchMyCourseFragment.this.f77139j.clear();
                SearchMyCourseFragment.this.f77139j.addAll(SearchMyCourseFragment.this.m82919F9(this.val$resultList));
                SearchMyCourseFragment.this.f77136g.notifyDataSetChanged();
                if (SearchMyCourseFragment.this.f77139j.isEmpty()) {
                    SearchMyCourseFragment.this.f77142m.setVisibility(0);
                } else {
                    SearchMyCourseFragment.this.f77142m.setVisibility(8);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public RunnableC21015a() {
        }

        /* JADX WARN: Removed duplicated region for block: B:25:0x007b  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0087  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0090  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x00bf A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:47:0x00af A[SYNTHETIC] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            String folderName;
            String str;
            String string;
            NBSRunnableInstrumentation.preRunMethod(this);
            String str2 = SearchMyCourseFragment.this.f77141l;
            ArrayList arrayList = new ArrayList();
            for (Resource resource : SearchMyCourseFragment.this.f77138i) {
                if (!C26117w.m106852d(str2, SearchMyCourseFragment.this.f77141l)) {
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
                        if (!C26117w.m106852d(str2, SearchMyCourseFragment.this.f77141l)) {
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
            SearchMyCourseFragment.this.f77134e.post(new a(arrayList));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.SearchMyCourseFragment$b */
    public class C21016b implements C21097f.j0 {
        public C21016b() {
        }

        @Override // com.chaoxing.mobile.resource.C21097f.j0
        /* renamed from: a */
        public void mo45382a(Resource item, Result result) throws InterruptedException {
            if (SearchMyCourseFragment.this.isAdded()) {
                SearchMyCourseFragment.this.f77144o.setVisibility(8);
                if (result.getStatus() != 1) {
                    C6518a.m23606k(SearchMyCourseFragment.this.getActivity(), result.getMessage()).m23623s();
                } else {
                    C37768e.m155323q(SearchMyCourseFragment.this.getActivity()).m155327j(AccountManager.m97946E().m97969F().getUid(), item.getCataid(), item.getKey(), item.getPersonId());
                    C21097f.m83252H().m83302y(item);
                }
            }
        }

        @Override // com.chaoxing.mobile.resource.C21097f.j0
        /* renamed from: b */
        public void mo45383b(Resource item) {
            SearchMyCourseFragment.this.f77144o.setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.SearchMyCourseFragment$c */
    public class C21017c implements C21097f.d0 {
        public C21017c() {
        }

        @Override // com.chaoxing.mobile.resource.C21097f.d0
        /* renamed from: b */
        public void mo45388b(Resource item) {
            Iterator it = SearchMyCourseFragment.this.f77138i.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Resource resource = (Resource) it.next();
                if (C26117w.m106852d(item.getCataid(), resource.getCataid()) && C26117w.m106852d(item.getKey(), resource.getKey())) {
                    it.remove();
                    break;
                }
            }
            Iterator it2 = SearchMyCourseFragment.this.f77139j.iterator();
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
            SearchMyCourseFragment.this.f77136g.notifyDataSetChanged();
        }

        @Override // com.chaoxing.mobile.resource.C21097f.d0
        /* renamed from: d */
        public void mo45390d(Resource folder, Resource item) {
            Resource next;
            WebViewerUtil.m93623c().m93628g();
            C21097f.m83251B(SearchMyCourseFragment.this.f77147r);
            Resource resourceM83263A = C21097f.m83252H().m83263A(item.getCataid(), item.getKey());
            if (resourceM83263A != null) {
                Iterator<Resource> it = resourceM83263A.getParent().getSubResource().iterator();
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
                if (next != null) {
                    next.setCfid(C21081a0.m83141a(folder).getCfid());
                    Resource resourceM83263A2 = C21097f.m83252H().m83263A(folder.getCataid(), folder.getKey());
                    if (resourceM83263A2 != null) {
                        next.setParent(resourceM83263A2);
                        Iterator it2 = SearchMyCourseFragment.this.f77139j.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            Resource resource = (Resource) it2.next();
                            if (C26117w.m106852d(next.getCataid(), resource.getCataid()) && C26117w.m106852d(next.getKey(), resource.getKey())) {
                                resource.setParent(resourceM83263A2);
                                break;
                            }
                        }
                        SearchMyCourseFragment.this.f77136g.notifyDataSetChanged();
                        List<Resource> subResource = resourceM83263A2.getSubResource();
                        if (subResource.isEmpty()) {
                            resourceM83263A2.getSubResource().add(0, next);
                            return;
                        }
                        for (int i11 = 0; i11 < subResource.size(); i11++) {
                            if (!C26117w.m106852d(subResource.get(i11).getCataid(), "100000017")) {
                                resourceM83263A2.getSubResource().add(i11, next);
                                return;
                            }
                        }
                    }
                }
            }
        }

        @Override // com.chaoxing.mobile.resource.C21097f.d0
        /* renamed from: e */
        public void mo45391e(List<Resource> deleteList) {
        }

        @Override // com.chaoxing.mobile.resource.C21097f.d0
        /* renamed from: c */
        public void mo45389c() {
        }

        @Override // com.chaoxing.mobile.resource.C21097f.d0
        /* renamed from: a */
        public void mo45387a(Resource folder, List<Resource> movedList) {
        }

        @Override // com.chaoxing.mobile.resource.C21097f.d0
        /* renamed from: f */
        public void mo45392f(Resource folder, List<Resource> movedList) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.SearchMyCourseFragment$d */
    public class ViewOnTouchListenerC21018d implements View.OnTouchListener {
        public ViewOnTouchListenerC21018d() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            SearchMyCourseFragment.this.m82922I9();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.SearchMyCourseFragment$e */
    public class C21019e implements C21097f.g0 {
        public C21019e() {
        }

        @Override // com.chaoxing.mobile.resource.C21097f.g0
        /* renamed from: a */
        public void mo26204a(List<Resource> courseList) {
            if (SearchMyCourseFragment.this.isAdded()) {
                SearchMyCourseFragment.this.f77144o.setVisibility(8);
                SearchMyCourseFragment.this.f77138i.clear();
                List<Resource> listM83264C = C21097f.m83252H().m83264C();
                if (SearchMyCourseFragment.this.f77145p == 26929) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(listM83264C);
                    SearchMyCourseFragment.this.f77138i.addAll(SearchMyCourseFragment.this.m82919F9(arrayList));
                } else {
                    SearchMyCourseFragment.this.f77138i.addAll(listM83264C);
                }
                SearchMyCourseFragment.this.f77136g.notifyDataSetChanged();
                SearchMyCourseFragment.this.f77147r = C21097f.m83252H().m83267F();
                if (SearchMyCourseFragment.this.f77138i.isEmpty()) {
                    SearchMyCourseFragment.this.f77142m.setVisibility(0);
                    SearchMyCourseFragment.this.f77142m.setText(SearchMyCourseFragment.this.getResources().getString(C25727R.string.common_no_search_result));
                } else if (SearchMyCourseFragment.this.f77141l != null) {
                    SearchMyCourseFragment.this.m82950T9();
                }
            }
        }

        @Override // com.chaoxing.mobile.resource.C21097f.g0
        public void onStart() {
            if (SearchMyCourseFragment.this.isAdded()) {
                SearchMyCourseFragment.this.f77144o.setVisibility(0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.SearchMyCourseFragment$f */
    public class C21020f implements InterfaceC37626h {
        public C21020f() {
        }

        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public void mo23860a(C37624f leftMenu, C37624f rightMenu, int position) {
            Resource resourceM82903q = SearchMyCourseFragment.this.f77136g.m82903q(position);
            if (resourceM82903q.getCataid() == "100000027") {
                return;
            }
            if (resourceM82903q.getCataid() == "100000017") {
                SearchMyCourseFragment searchMyCourseFragment = SearchMyCourseFragment.this;
                rightMenu.m154641a(searchMyCourseFragment.m82921H9(searchMyCourseFragment.getResources().getString(C8207R.string.common_Edit), SearchMyCourseFragment.this.getResources().getColor(C8207R.color.common_edit)));
                SearchMyCourseFragment searchMyCourseFragment2 = SearchMyCourseFragment.this;
                rightMenu.m154641a(searchMyCourseFragment2.m82921H9(searchMyCourseFragment2.getResources().getString(C25727R.string.common_delete), SearchMyCourseFragment.this.getResources().getColor(C8207R.color.common_delete)));
                return;
            }
            if (resourceM82903q.getTopsign() == 0) {
                SearchMyCourseFragment searchMyCourseFragment3 = SearchMyCourseFragment.this;
                rightMenu.m154641a(searchMyCourseFragment3.m82921H9(searchMyCourseFragment3.getResources().getString(C8207R.string.common_stick), SearchMyCourseFragment.this.getResources().getColor(C8207R.color.common_stick)));
            } else {
                SearchMyCourseFragment searchMyCourseFragment4 = SearchMyCourseFragment.this;
                rightMenu.m154641a(searchMyCourseFragment4.m82921H9(searchMyCourseFragment4.getResources().getString(C8207R.string.common_cancel_stick), SearchMyCourseFragment.this.getResources().getColor(C8207R.color.common_stick)));
            }
            SearchMyCourseFragment searchMyCourseFragment5 = SearchMyCourseFragment.this;
            rightMenu.m154641a(searchMyCourseFragment5.m82921H9(searchMyCourseFragment5.getResources().getString(C8207R.string.common_move), SearchMyCourseFragment.this.getResources().getColor(C8207R.color.common_move)));
            SearchMyCourseFragment searchMyCourseFragment6 = SearchMyCourseFragment.this;
            rightMenu.m154641a(searchMyCourseFragment6.m82921H9(searchMyCourseFragment6.getResources().getString(C25727R.string.common_delete), SearchMyCourseFragment.this.getResources().getColor(C8207R.color.common_delete)));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.SearchMyCourseFragment$g */
    public class C21021g implements InterfaceC37623e {
        public C21021g() {
        }

        @Override // m30.InterfaceC37623e
        /* renamed from: a7 */
        public void mo23861a7(C37625g menuBridge, int position) {
            Resource resourceM82903q = SearchMyCourseFragment.this.f77136g.m82903q(position);
            int iM154651c = menuBridge.m154651c();
            if (resourceM82903q.getCataid() == "100000017") {
                if (iM154651c == 0) {
                    if (C26117w.m106852d(resourceM82903q.getCataid(), "100000017")) {
                        SearchMyCourseFragment.this.m82928P9(resourceM82903q);
                    }
                } else if (iM154651c == 1) {
                    SearchMyCourseFragment.this.m82949Q9(resourceM82903q);
                }
            } else if (iM154651c == 0) {
                SearchMyCourseFragment.this.m82929R9(resourceM82903q);
            } else if (iM154651c == 1) {
                SearchMyCourseFragment.this.m82948M9(resourceM82903q);
            } else if (iM154651c == 2) {
                SearchMyCourseFragment.this.m82927O9(resourceM82903q);
            }
            SearchMyCourseFragment.this.f77135f.m131421s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.SearchMyCourseFragment$h */
    public class C21022h implements C21093d.g {
        public C21022h() {
        }

        @Override // com.chaoxing.mobile.resource.C21093d.g
        /* renamed from: a */
        public void mo45381a(Resource course, Result result) {
            if (SearchMyCourseFragment.this.isAdded()) {
                SearchMyCourseFragment.this.f77144o.setVisibility(8);
                if (result.getStatus() == 1) {
                    SearchMyCourseFragment.this.m82925L9();
                } else {
                    C6518a.m23606k(SearchMyCourseFragment.this.getActivity(), result.getMessage()).m23623s();
                }
            }
        }

        @Override // com.chaoxing.mobile.resource.C21093d.g
        public void onStart() {
            SearchMyCourseFragment.this.f77144o.setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.SearchMyCourseFragment$i */
    public class DialogInterfaceOnClickListenerC21023i implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC21023i() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.SearchMyCourseFragment$j */
    public class DialogInterfaceOnClickListenerC21024j implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f77164a;

        public DialogInterfaceOnClickListenerC21024j(final Resource val$resource) {
            this.f77164a = val$resource;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            SearchMyCourseFragment.this.m82927O9(this.f77164a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.SearchMyCourseFragment$k */
    public class C21025k implements RvResCourseAdapter.InterfaceC21012f {
        @Override // com.chaoxing.mobile.resource.RvResCourseAdapter.InterfaceC21012f
        /* renamed from: c0 */
        public int mo82472c0(Resource item) {
            return 0;
        }

        public C21025k() {
        }

        @Override // com.chaoxing.mobile.resource.RvResCourseAdapter.InterfaceC21012f
        /* renamed from: b0 */
        public void mo82470b0(Resource resource) {
            SearchMyCourseFragment.this.m82930S9(resource);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.SearchMyCourseFragment$l */
    public class C21026l implements C21097f.c0 {
        public C21026l() {
        }

        @Override // com.chaoxing.mobile.resource.C21097f.c0
        /* renamed from: a */
        public List<Resource> mo45385a() {
            ArrayList arrayList = new ArrayList();
            arrayList.add(SearchMyCourseFragment.this.f77154y);
            return arrayList;
        }

        @Override // com.chaoxing.mobile.resource.C21097f.c0
        /* renamed from: b */
        public Resource mo45386b() {
            return C21097f.m83251B(SearchMyCourseFragment.this.f77147r);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.SearchMyCourseFragment$m */
    public interface InterfaceC21027m {
        /* renamed from: e1 */
        void mo82337e1(String kw2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F9 */
    public List<Resource> m82919F9(List<Resource> courses) {
        ArrayList arrayList = new ArrayList();
        for (Resource resource : courses) {
            Object contents = resource.getContents();
            if (contents instanceof Course) {
                Course course = (Course) contents;
                if (!this.f77146q) {
                    arrayList.add(resource);
                } else if (!course.containsAppInfo(11) && course.roletype == 1) {
                    arrayList.add(resource);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: G9 */
    public static SearchMyCourseFragment m82920G9(Bundle args) {
        SearchMyCourseFragment searchMyCourseFragment = new SearchMyCourseFragment();
        searchMyCourseFragment.setArguments(args);
        return searchMyCourseFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H9 */
    public C37627i m82921H9(String menu, int backgroundColor) {
        this.f77152w.setTextSize(C6514d.m23595d(getContext(), 16.0f));
        return new C37627i(getContext()).m154664m(backgroundColor).m154670s(menu).m154672u(-1).m154674w(16).m154677z((int) (((int) this.f77152w.measureText(menu)) + C6514d.m23592a(getContext(), 24.0f))).m154666o(-1);
    }

    /* renamed from: J9 */
    private void m82923J9() {
        this.f77139j = new ArrayList();
        RvResCourseAdapter rvResCourseAdapter = new RvResCourseAdapter(getActivity(), this.f77139j);
        this.f77136g = rvResCourseAdapter;
        rvResCourseAdapter.m82893A(true);
        this.f77136g.m82896D(this.f77145p);
        this.f77136g.m82894B(this.f77153x);
        this.f77135f.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f77135f.setSwipeMenuCreator(this.f77150u);
        this.f77135f.setOnItemMenuClickListener(this.f77151v);
        this.f77135f.setAdapter(this.f77136g);
        this.f77135f.setOnTouchListener(new ViewOnTouchListenerC21018d());
    }

    /* renamed from: K9 */
    private void m82924K9(View rootView) {
        rootView.findViewById(C8207R.id.headerBar).setVisibility(8);
        View viewFindViewById = rootView.findViewById(C8207R.id.pbWait);
        this.f77144o = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f77135f = (SwipeRecyclerView) rootView.findViewById(C8207R.id.listView);
        Button button = (Button) rootView.findViewById(C8207R.id.btnBack);
        this.f77137h = button;
        button.setOnClickListener(this);
        this.f77135f.setOnItemClickListener(this);
        TextView textView = (TextView) rootView.findViewById(C8207R.id.tvTip);
        this.f77142m = textView;
        textView.setVisibility(8);
    }

    /* renamed from: N9 */
    public static SearchMyCourseFragment m82926N9() {
        return new SearchMyCourseFragment();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P9 */
    public void m82928P9(Resource folder) {
        Intent intent = new Intent(getActivity(), (Class<?>) CourseFolderCreatorActivity.class);
        intent.putExtra("folderKey", folder.getKey());
        intent.putExtra("folderId", C21081a0.m83141a(folder).getCfid());
        intent.putExtra("folderName", C21081a0.m83141a(folder).getFolderName());
        intent.putExtra("operation", 1);
        startActivityForResult(intent, 34961);
    }

    /* renamed from: M9 */
    public final void m82948M9(Resource resource) {
        this.f77154y = resource;
        C21097f.m83252H().m83282V(this.f77155z);
        Intent intent = new Intent(getActivity(), (Class<?>) CourseListEditorActivity.class);
        intent.putExtra("operation", 1);
        intent.putExtra("moveMethod", 1);
        startActivity(intent);
    }

    /* renamed from: T9 */
    public void m82950T9() {
        List<Resource> list = this.f77138i;
        if (list == null || list.isEmpty()) {
            return;
        }
        this.f77142m.setVisibility(8);
        if (!C26117w.m106865q(this.f77141l)) {
            new Thread(new RunnableC21015a()).start();
        } else {
            this.f77139j.clear();
            this.f77136g.notifyDataSetChanged();
        }
    }

    /* renamed from: U9 */
    public void m82951U9(InterfaceC21027m updateSearchListener) {
        this.f77143n = updateSearchListener;
    }

    /* renamed from: V9 */
    public final void m82952V9(final Resource resource, String message) {
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.m24879v(getString(C8207R.string.comment_reminder));
        customerDialog.m24858C(message);
        customerDialog.m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC21023i());
        customerDialog.m24869N(getString(C25727R.string.common_delete), new DialogInterfaceOnClickListenerC21024j(resource));
        customerDialog.show();
    }

    /* renamed from: W9 */
    public void m82953W9(String kw2) {
        this.f77141l = kw2;
        this.f77136g.m82895C(kw2);
        if (C26117w.m106865q(kw2)) {
            return;
        }
        m82950T9();
    }

    @Override // m30.InterfaceC37621c
    /* renamed from: a */
    public void mo20919a(View parent, int position) {
        if (position > this.f77138i.size()) {
            return;
        }
        Resource resource = this.f77139j.get(position);
        int i11 = this.f77145p;
        if (i11 != 26928) {
            if (i11 == 26929) {
                Object contents = resource.getContents();
                CourseChapterSelectorActivity.m49263l5(this, contents instanceof Course ? (Course) contents : contents instanceof Clazz ? ((Clazz) contents).course : null, 34960);
                return;
            }
            return;
        }
        if (resource != null) {
            if (C26117w.m106852d(resource.getCataid(), "100000017")) {
                Bundle bundle = new Bundle();
                bundle.putInt("mode", 26928);
                bundle.putInt("from", 1);
                bundle.putParcelable("resource", resource);
                Intent intent = new Intent(getActivity(), (Class<?>) ResCourseFragment.class);
                intent.putExtras(bundle);
                C37442g.m153804b(getContext(), intent);
            } else {
                this.f77140k.m83857i(getContext(), this, resource);
            }
            InterfaceC21027m interfaceC21027m = this.f77143n;
            if (interfaceC21027m != null) {
                interfaceC21027m.mo82337e1(this.f77141l);
            }
        }
    }

    /* renamed from: E9 */
    private boolean m82918E9(Resource resource) {
        if (C26117w.m106852d(resource.getCataid(), "100000017") && resource.getSubResource() != null && !resource.getSubResource().isEmpty()) {
            CustomerDialog customerDialog = new CustomerDialog(getActivity());
            customerDialog.m24879v("提示");
            customerDialog.m24858C("文件夹中存在课程不允许删除");
            customerDialog.m24867L(C8207R.string.f26861ok, null);
            customerDialog.show();
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I9 */
    public void m82922I9() {
        ((InputMethodManager) getActivity().getSystemService("input_method")).hideSoftInputFromWindow(getActivity().getWindow().getDecorView().getRootView().getWindowToken(), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L9 */
    public void m82925L9() {
        C21097f.m83252H().m83269I(getActivity());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O9 */
    public void m82927O9(Resource item) {
        C21097f.m83252H().m83301x(getActivity(), this, item, new C21016b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R9 */
    public void m82929R9(Resource resource) {
        C21093d.m83207h().m83225x(getActivity(), resource, new C21022h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S9 */
    public void m82930S9(Resource resource) {
        if (C26117w.m106852d(resource.getCataid(), "100000017")) {
            Bundle bundle = new Bundle();
            bundle.putParcelable("resource", resource);
            bundle.putInt("mode", this.f77145p);
            bundle.putInt("from", 1);
            Intent intent = new Intent(getActivity(), (Class<?>) ResCourseFragment.class);
            intent.putExtras(bundle);
            C37442g.m153804b(getContext(), intent);
        }
    }

    /* renamed from: Q9 */
    public void m82949Q9(final Resource resource) {
        String string;
        if (!m82918E9(resource)) {
            return;
        }
        if (C26117w.m106852d(resource.getCataid(), "100000017")) {
            m82952V9(resource, getString(C8207R.string.delete_course_folder));
            return;
        }
        Object contents = resource.getContents();
        if (contents instanceof Course) {
            string = getString(C8207R.string.delete_course);
        } else if (contents instanceof Clazz) {
            if (((Clazz) contents).isretire == 0) {
                C6518a.m23606k(getActivity(), "教师不允许退课").m23623s();
                return;
            }
            string = getString(C8207R.string.comment__delete_message);
        } else {
            string = "真的要删除课程吗(>﹏<)";
        }
        m82952V9(resource, string);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) throws InterruptedException {
        if (requestCode == 34960) {
            if (resultCode == -1) {
                getActivity().setResult(resultCode, data);
                getActivity().finish();
            }
        } else if (requestCode == 34961 && resultCode == -1 && data != null) {
            WebViewerUtil.m93623c().m93628g();
            String stringExtra = data.getStringExtra("folderKey");
            String stringExtra2 = data.getStringExtra("folderName");
            Iterator<Resource> it = this.f77138i.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Resource next = it.next();
                if (C26117w.m106852d(next.getCataid(), "100000017") && C26117w.m106852d(next.getKey(), stringExtra)) {
                    FolderInfo folderInfo = (FolderInfo) next.getContents();
                    folderInfo.setFolderName(stringExtra2);
                    next.setContent(C41243d.m166798a().m107913D(folderInfo));
                    this.f77148s.m155339w(next);
                    break;
                }
            }
            this.f77136g.notifyDataSetChanged();
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        C21097f.m83252H().m83283W(this.f77149t);
        C21097f.m83252H().m83288k(this.f77133A);
        this.f77148s = new C37768e(getActivity());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.equals(this.f77137h)) {
            m82922I9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View view = getView();
        this.f77145p = ((Integer) getArguments().get("mode")).intValue();
        this.f77146q = getArguments().getBoolean("filterCourse", false);
        if (view == null) {
            view = inflater.inflate(C8207R.layout.my_course_data_search, container, false);
            m82924K9(view);
            m82923J9();
            m82925L9();
        }
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        C21097f.m83252H().m83276P(this.f77149t);
        C21097f.m83252H().m83279S(this.f77133A);
        super.onDestroy();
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
