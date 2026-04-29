package com.chaoxing.mobile.resource.p246ui;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.ChildFragment;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.attachment.model.Region;
import com.chaoxing.mobile.downloadcenter.download.C12046d;
import com.chaoxing.mobile.login.C16758f;
import com.chaoxing.mobile.main.p235ui.FolderShelfParentActivity;
import com.chaoxing.mobile.resource.C21080a;
import com.chaoxing.mobile.resource.C21096e0;
import com.chaoxing.mobile.resource.C21232n;
import com.chaoxing.mobile.resource.C21234p;
import com.chaoxing.mobile.resource.C21586v;
import com.chaoxing.mobile.resource.C21591w;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.mobile.resource.ResNote;
import com.chaoxing.mobile.resource.ResTopic;
import com.chaoxing.mobile.resource.ResVideo;
import com.chaoxing.mobile.resource.ResWeb;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.chaoxing.mobile.resource.YunPan;
import com.chaoxing.mobile.resource.p246ui.C21584x;
import com.chaoxing.mobile.resource.p246ui.DialogC21578r;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.chaoxing.mobile.util.C22784o;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.SwipeListView;
import com.google.gson.Gson;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.analytics.MobclickAgent;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ml.C37771h;
import ml.C37773j;
import p1063wv.C41243d;
import p1161zl.C41950c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class SearchMySubDataFragment extends ChildFragment implements View.OnClickListener, AdapterView.OnItemClickListener {

    /* renamed from: A */
    public boolean f79182A;

    /* renamed from: i */
    public Activity f79184i;

    /* renamed from: j */
    public SwipeListView f79185j;

    /* renamed from: k */
    public C21584x f79186k;

    /* renamed from: l */
    public Button f79187l;

    /* renamed from: n */
    public List<Resource> f79189n;

    /* renamed from: p */
    public String f79191p;

    /* renamed from: q */
    public TextView f79192q;

    /* renamed from: r */
    public InterfaceC21548m f79193r;

    /* renamed from: s */
    public View f79194s;

    /* renamed from: t */
    public Resource f79195t;

    /* renamed from: u */
    public long f79196u;

    /* renamed from: v */
    public boolean f79197v;

    /* renamed from: x */
    public Resource f79199x;

    /* renamed from: h */
    public Handler f79183h = new Handler();

    /* renamed from: m */
    public List<Resource> f79188m = new ArrayList();

    /* renamed from: o */
    public C21234p f79190o = new C21234p();

    /* renamed from: w */
    public List<Resource> f79198w = new ArrayList();

    /* renamed from: y */
    public C21584x.c0 f79200y = new C21543h();

    /* renamed from: z */
    public C21584x.b0 f79201z = new C21546k();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.SearchMySubDataFragment$a */
    public class C21536a implements DialogC21578r.j {
        public C21536a() {
        }

        @Override // com.chaoxing.mobile.resource.p246ui.DialogC21578r.j
        /* renamed from: a */
        public void mo84374a() {
            SearchMySubDataFragment.this.m84993Z9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.SearchMySubDataFragment$b */
    public class RunnableC21537b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.ui.SearchMySubDataFragment$b$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                SearchMySubDataFragment.this.m85008na();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.ui.SearchMySubDataFragment$b$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                SearchMySubDataFragment.this.m85008na();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.ui.SearchMySubDataFragment$b$c */
        public class c implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ String val$kw;
            final /* synthetic */ List val$resultList;

            public c(final List val$resultList, final String val$kw) {
                this.val$resultList = val$resultList;
                this.val$kw = val$kw;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                SearchMySubDataFragment.this.f79189n.clear();
                SearchMySubDataFragment.this.f79189n.addAll(this.val$resultList);
                SearchMySubDataFragment.this.f79186k.notifyDataSetChanged();
                if (SearchMySubDataFragment.this.f79189n.isEmpty()) {
                    SearchMySubDataFragment.this.f79192q.setVisibility(0);
                } else {
                    SearchMySubDataFragment.this.f79192q.setVisibility(8);
                }
                SearchMySubDataFragment.this.f79182A = false;
                if (!C26117w.m106852d(this.val$kw, SearchMySubDataFragment.this.f79191p)) {
                    SearchMySubDataFragment.this.m85008na();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public RunnableC21537b() {
        }

        /* JADX WARN: Removed duplicated region for block: B:72:0x0184  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            String name;
            String author;
            NBSRunnableInstrumentation.preRunMethod(this);
            String str = SearchMySubDataFragment.this.f79191p;
            ArrayList arrayList = new ArrayList();
            for (Resource resource : SearchMySubDataFragment.this.f79198w) {
                if (!C26117w.m106852d(str, SearchMySubDataFragment.this.f79191p)) {
                    SearchMySubDataFragment.this.f79182A = false;
                    SearchMySubDataFragment.this.f79183h.post(new a());
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                Object objM82675A = ResourceClassBridge.m82675A(resource);
                if (objM82675A instanceof AppInfo) {
                    name = ((AppInfo) objM82675A).getName();
                } else if (objM82675A instanceof Course) {
                    name = ((Course) objM82675A).name;
                } else if (objM82675A instanceof Clazz) {
                    name = ((Clazz) objM82675A).course.name;
                } else if (objM82675A instanceof RssChannelInfo) {
                    name = ((RssChannelInfo) objM82675A).getChannel();
                } else if (objM82675A instanceof ResVideo) {
                    name = ((ResVideo) objM82675A).getTitle();
                } else if (objM82675A instanceof ResWeb) {
                    name = ((ResWeb) objM82675A).getResTitle();
                } else if (objM82675A instanceof FolderInfo) {
                    name = ((FolderInfo) objM82675A).getFolderName();
                } else if (objM82675A instanceof Region) {
                    name = ((Region) objM82675A).getName();
                } else if (objM82675A instanceof ResTopic) {
                    name = ((ResTopic) objM82675A).getTitle();
                } else if (objM82675A instanceof ResNote) {
                    name = ((ResNote) objM82675A).getTitle();
                } else if (!(objM82675A instanceof YunPan)) {
                    name = "";
                } else {
                    name = ((YunPan) objM82675A).getName();
                }
                if (resource.getCataid().equals("100000001")) {
                    author = ((AppInfo) objM82675A).getAuthor();
                } else if (resource.getCataid().equals("100000002")) {
                    if (objM82675A instanceof Course) {
                        author = ((Course) objM82675A).teacherfactor;
                    } else if (!(objM82675A instanceof Clazz)) {
                        author = "";
                    } else {
                        author = ((Clazz) objM82675A).course.teacherfactor;
                    }
                } else if (resource.getCataid().equals("100000011")) {
                    author = ((RssChannelInfo) objM82675A).getVideoOwner();
                } else if (resource.getCataid().equals("100000016")) {
                    author = ((ResVideo) objM82675A).getCreator();
                } else if (C26117w.m106852d(resource.getCataid(), "100000018")) {
                    author = ((Region) objM82675A).getCreatorName();
                } else if (C26117w.m106852d(resource.getCataid(), "100000020")) {
                    author = ((ResTopic) objM82675A).getCreaterName();
                } else if (C26117w.m106852d(resource.getCataid(), "100000021")) {
                    author = ((ResNote) objM82675A).getCreaterName();
                } else if (C26117w.m106852d(resource.getCataid(), "100000019")) {
                    author = ((YunPan) objM82675A).getAuthor();
                }
                StringBuilder sb2 = new StringBuilder("");
                if (!C26117w.m106865q(name)) {
                    sb2.append(name);
                }
                if (!C26117w.m106865q(author)) {
                    sb2.append(" " + author);
                }
                String string = sb2.toString();
                if (C26117w.m106865q(string)) {
                    if (!C26117w.m106852d(str, SearchMySubDataFragment.this.f79191p)) {
                        SearchMySubDataFragment.this.f79182A = false;
                        SearchMySubDataFragment.this.f79183h.post(new b());
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                } else if (string.toUpperCase().contains(str.toUpperCase())) {
                    arrayList.add(resource);
                }
            }
            SearchMySubDataFragment.this.f79183h.post(new c(arrayList, str));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.SearchMySubDataFragment$c */
    public class C21538c implements C21586v.c0 {

        /* renamed from: a */
        public final /* synthetic */ Resource f79203a;

        /* renamed from: b */
        public final /* synthetic */ int f79204b;

        public C21538c(final Resource val$resource, final int val$position) {
            this.f79203a = val$resource;
            this.f79204b = val$position;
        }

        @Override // com.chaoxing.mobile.resource.C21586v.c0
        /* renamed from: b */
        public void mo51414b(Context appContext, List<Resource> resourceList, boolean status, String message) {
            if (status) {
                if (C26117w.m106852d(this.f79203a.getCataid(), "100000017")) {
                    C6518a.m23606k(SearchMySubDataFragment.this.getActivity(), "操作成功").m23623s();
                } else if (C26117w.m106852d(this.f79203a.getCataid(), "100000001") && ResourceClassBridge.m82686e(this.f79203a.getContent()) != null && ResourceClassBridge.m82686e(this.f79203a.getContent()).equals(AccountManager.m97946E().m97969F().getPuid())) {
                    C6518a.m23606k(SearchMySubDataFragment.this.getActivity(), "操作成功").m23623s();
                    Resource resource = resourceList.get(0);
                    SearchMySubDataFragment.this.m84994aa(resource.getCataid(), resource.getKey());
                } else {
                    C6518a.m23605j(SearchMySubDataFragment.this.getActivity(), C8207R.string.cancel_subscription).m23623s();
                }
                Resource resource2 = (Resource) SearchMySubDataFragment.this.f79189n.remove(this.f79204b);
                SearchMySubDataFragment.this.f79186k.notifyDataSetChanged();
                if (resource2 != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(SearchMySubDataFragment.this.f79188m);
                    int iIndexOf = arrayList.indexOf(resource2);
                    if (iIndexOf < 0 || iIndexOf >= arrayList.size()) {
                        return;
                    }
                    arrayList.remove(iIndexOf);
                    SearchMySubDataFragment.this.f79188m.clear();
                    arrayList.addAll(arrayList);
                    arrayList.clear();
                }
            }
        }

        @Override // com.chaoxing.mobile.resource.C21586v.c0
        public void onStart() {
        }

        @Override // com.chaoxing.mobile.resource.C21586v.c0
        /* renamed from: a */
        public void mo51413a(Context appContext, List<Resource> resourceList, boolean status, String message) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.SearchMySubDataFragment$d */
    public class C21539d implements C21584x.x {
        public C21539d() {
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.x
        /* renamed from: a */
        public Resource mo85012a(Resource src) {
            if (src == null) {
                return null;
            }
            return SearchMySubDataFragment.this.m84995ca(src);
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.x
        /* renamed from: b */
        public void mo85013b(Resource folder) {
            if (folder != null) {
                SearchMySubDataFragment.this.m85003ma(folder);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.SearchMySubDataFragment$e */
    public class ViewOnTouchListenerC21540e implements View.OnTouchListener {
        public ViewOnTouchListenerC21540e() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            SearchMySubDataFragment.this.m84998fa();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.SearchMySubDataFragment$f */
    public class C21541f implements C21586v.u {
        public C21541f() {
        }

        @Override // com.chaoxing.mobile.resource.C21586v.u
        /* renamed from: b */
        public void mo85015b(Context context, List<Resource> resourceList, Account user) {
            SearchMySubDataFragment.this.f79188m.clear();
            SearchMySubDataFragment.this.f79188m.addAll(resourceList);
            if (SearchMySubDataFragment.this.f79188m.isEmpty()) {
                SearchMySubDataFragment.this.f79192q.setText("没有可以检索的内容");
                SearchMySubDataFragment.this.f79192q.setVisibility(0);
            } else if (SearchMySubDataFragment.this.f79191p != null) {
                SearchMySubDataFragment.this.m85008na();
            }
        }

        @Override // com.chaoxing.mobile.resource.C21586v.u
        /* renamed from: a */
        public void mo85014a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.SearchMySubDataFragment$g */
    public class RunnableC21542g implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.ui.SearchMySubDataFragment$g$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ List val$resourceList;

            public a(final List val$resourceList) {
                this.val$resourceList = val$resourceList;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (SearchMySubDataFragment.this.isAdded()) {
                    SearchMySubDataFragment.this.f79188m.clear();
                    SearchMySubDataFragment.this.f79188m.addAll(this.val$resourceList);
                    if (SearchMySubDataFragment.this.f79188m.isEmpty()) {
                        SearchMySubDataFragment.this.f79192q.setText("没有可以检索的内容");
                        SearchMySubDataFragment.this.f79192q.setVisibility(0);
                    } else if (SearchMySubDataFragment.this.f79191p != null) {
                        SearchMySubDataFragment.this.m85008na();
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public RunnableC21542g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Gson gsonM166798a = C41243d.m166798a();
            List<ResourceLog> listM155392v = C37771h.m155367z(SearchMySubDataFragment.this.f79184i).m155392v(AccountManager.m97946E().m97969F().getUid());
            ArrayList arrayList = new ArrayList();
            Iterator<ResourceLog> it = listM155392v.iterator();
            while (it.hasNext()) {
                try {
                    Resource resource = (Resource) gsonM166798a.m107935r(it.next().getResourceJson(), Resource.class);
                    if (resource != null) {
                        resource.setCfid(-65281L);
                        arrayList.add(resource);
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
            SearchMySubDataFragment.this.f79183h.post(new a(arrayList));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.SearchMySubDataFragment$h */
    public class C21543h implements C21584x.c0 {
        public C21543h() {
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.c0
        /* renamed from: a */
        public int mo84457a(long cfId) {
            return C21591w.m85350n().m85357o(cfId);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.SearchMySubDataFragment$i */
    public class DialogInterfaceOnClickListenerC21544i implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f79210a;

        public DialogInterfaceOnClickListenerC21544i(final CustomerDialog val$cd) {
            this.f79210a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f79210a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.SearchMySubDataFragment$j */
    public class DialogInterfaceOnClickListenerC21545j implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f79212a;

        /* renamed from: b */
        public final /* synthetic */ Resource f79213b;

        public DialogInterfaceOnClickListenerC21545j(final int val$position, final Resource val$item) {
            this.f79212a = val$position;
            this.f79213b = val$item;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            SearchMySubDataFragment.this.f79185j.m107220N();
            SearchMySubDataFragment.this.m85010qa(this.f79212a, this.f79213b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.SearchMySubDataFragment$k */
    public class C21546k implements C21584x.b0 {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.ui.SearchMySubDataFragment$k$a */
        public class a implements DialogInterface.OnClickListener {
            public a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
                SearchMySubDataFragment.this.f79185j.m107220N();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.ui.SearchMySubDataFragment$k$b */
        public class b implements DialogInterface.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ int f79217a;

            /* renamed from: b */
            public final /* synthetic */ Resource f79218b;

            public b(final int val$position, final Resource val$item) {
                this.f79217a = val$position;
                this.f79218b = val$item;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                SearchMySubDataFragment.this.f79185j.m107220N();
                SearchMySubDataFragment.this.m85010qa(this.f79217a, this.f79218b);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.ui.SearchMySubDataFragment$k$c */
        public class c implements C21586v.c0 {
            public c() {
            }

            @Override // com.chaoxing.mobile.resource.C21586v.c0
            /* renamed from: b */
            public void mo51414b(Context appContext, List<Resource> resourceList, boolean status, String message) {
                if (status) {
                    C6518a.m23605j(SearchMySubDataFragment.this.f79184i, C8207R.string.add_subscription_success).m23623s();
                }
            }

            @Override // com.chaoxing.mobile.resource.C21586v.c0
            public void onStart() {
            }

            @Override // com.chaoxing.mobile.resource.C21586v.c0
            /* renamed from: a */
            public void mo51413a(Context appContext, List<Resource> resourceList, boolean status, String message) {
            }
        }

        public C21546k() {
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.b0
        /* renamed from: a */
        public void mo84458a() {
            Resource resource = new Resource();
            resource.setCataid(C21232n.f78071J);
            SearchMySubDataFragment.this.f79190o.m83857i(SearchMySubDataFragment.this.getContext(), SearchMySubDataFragment.this, resource);
            MobclickAgent.onEvent(SearchMySubDataFragment.this.f79184i, "getIntoSharedResource");
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.b0
        /* renamed from: f */
        public void mo84463f(final Resource resource) {
            if (C16758f.m64957a(SearchMySubDataFragment.this.getContext(), false)) {
                C21586v.m85230F().m85280i0(SearchMySubDataFragment.this.getActivity(), resource, new c());
            }
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.b0
        /* renamed from: g */
        public void mo84464g(int position, Resource item) {
            SearchMySubDataFragment.this.f79185j.m107220N();
            SearchMySubDataFragment.this.f79195t = item;
            SearchMySubDataFragment.this.m85002ka(position);
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.b0
        /* renamed from: h */
        public void mo84465h(int position, Resource item) {
            SearchMySubDataFragment.this.f79185j.m107220N();
            if (C26117w.m106852d(item.getCataid(), "100000017")) {
                Intent intent = new Intent(SearchMySubDataFragment.this.f79184i, (Class<?>) CreateFolderActivity.class);
                intent.putExtra("resFolder", item);
                SearchMySubDataFragment.this.startActivity(intent);
            }
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.b0
        /* renamed from: i */
        public void mo84466i(Resource item) {
            SearchMySubDataFragment.this.f79185j.m107220N();
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.b0
        /* renamed from: e */
        public void mo84462e(final int position, final Resource item) throws InterruptedException {
            if (item.getCfid() == -65281) {
                SearchMySubDataFragment.this.m85005ba("single", item.getKey(), item.getCataid());
                SearchMySubDataFragment.this.f79185j.m107220N();
                return;
            }
            if (C26117w.m106852d(item.getCataid(), "100000017")) {
                SearchMySubDataFragment.this.m85004pa(position, item);
                return;
            }
            CustomerDialog customerDialog = new CustomerDialog(SearchMySubDataFragment.this.f79184i);
            String string = SearchMySubDataFragment.this.getString(C8207R.string.something_xuexitong_isremoveclloction, "(>﹏<)");
            if (C26117w.m106852d(item.getCataid(), "100000001") && ResourceClassBridge.m82686e(item.getContent()) != null && ResourceClassBridge.m82686e(item.getContent()).equals(AccountManager.m97946E().m97969F().getPuid())) {
                string = SearchMySubDataFragment.this.getString(C8207R.string.something_xuexitong_isdeleteclloction, "(>﹏<)");
            }
            customerDialog.m24858C(string);
            customerDialog.m24864I(SearchMySubDataFragment.this.getString(C8207R.string.something_xuexitong_cancle), new a());
            customerDialog.m24869N(SearchMySubDataFragment.this.getString(C8207R.string.something_xuexitong_ok), new b(position, item));
            customerDialog.show();
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.b0
        /* renamed from: c */
        public void mo84460c() {
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.b0
        /* renamed from: d */
        public void mo84461d() {
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.b0
        /* renamed from: b */
        public void mo84459b(int position, Resource item) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.SearchMySubDataFragment$l */
    public class C21547l implements DialogC21578r.h {

        /* renamed from: a */
        public final /* synthetic */ int f79221a;

        public C21547l(final int val$position) {
            this.f79221a = val$position;
        }

        @Override // com.chaoxing.mobile.resource.p246ui.DialogC21578r.h
        /* renamed from: a */
        public void mo44002a(long folderId, Resource folder) {
            SearchMySubDataFragment.this.f79195t.setCfid(folderId);
            SearchMySubDataFragment.this.f79188m.remove(this.f79221a);
            if (SearchMySubDataFragment.this.isAdded()) {
                C6518a.m23606k(SearchMySubDataFragment.this.f79184i, "操作成功").m23623s();
                C41950c.m169863q(SearchMySubDataFragment.this.f79184i, System.currentTimeMillis());
                C41950c.m169864r(SearchMySubDataFragment.this.f79184i, System.currentTimeMillis());
                SearchMySubDataFragment.this.m84993Z9();
            }
            SearchMySubDataFragment.this.f79195t.setOrder(C37773j.m155402w(SearchMySubDataFragment.this.f79184i).m155423x());
            C37773j.m155402w(SearchMySubDataFragment.this.f79184i).m155403A(SearchMySubDataFragment.this.f79195t);
            C21096e0 c21096e0 = new C21096e0();
            c21096e0.m83250w(true);
            c21096e0.m106456f(C21883s.m86766L5(SearchMySubDataFragment.this.f79184i, folderId, SearchMySubDataFragment.this.f79195t.getKey(), SearchMySubDataFragment.this.f79195t.getCataid()));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.SearchMySubDataFragment$m */
    public interface InterfaceC21548m {
        /* renamed from: e1 */
        void mo66226e1(String kw2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ca */
    public Resource m84995ca(Resource src) {
        List<Resource> list;
        FolderInfo folderInfoM82692k;
        if (src != null && (list = this.f79188m) != null && !list.isEmpty()) {
            if (src.getCfid() == -1) {
                if (this.f79199x == null) {
                    Resource resource = new Resource();
                    this.f79199x = resource;
                    resource.setCataid("100000017");
                    this.f79199x.setKey("");
                    this.f79199x.setCfid(-2L);
                    FolderInfo folderInfo = new FolderInfo();
                    folderInfo.setCfid(-1L);
                    folderInfo.setFolderName(getString(C8207R.string.note_root));
                    this.f79199x.setContent(C41243d.m166798a().m107913D(folderInfo));
                }
                return this.f79199x;
            }
            for (Resource resource2 : this.f79188m) {
                if (resource2 != null && C26117w.m106852d("100000017", resource2.getCataid()) && (folderInfoM82692k = ResourceClassBridge.m82692k(resource2)) != null && src.getCfid() == folderInfoM82692k.getCfid()) {
                    return resource2;
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: aa */
    public void m84994aa(String cataId, String key) {
        if (!"100000001".equals(cataId) || key == null) {
            return;
        }
        String strM84996da = m84996da(key);
        String absolutePath = new File(C12046d.m46428c(getContext()).getDirectory(), strM84996da + ".zip").getAbsolutePath();
        File file = new File(C12046d.m46429d(getContext()).getDirectory(), strM84996da);
        File file2 = new File(absolutePath);
        if (file.exists()) {
            C22784o.m91409i(file);
        }
        if (file2.exists()) {
            file2.delete();
        }
    }

    /* renamed from: da */
    private String m84996da(String key) {
        int iIndexOf = key.indexOf("_");
        return iIndexOf != -1 ? key.substring(iIndexOf + 1) : key;
    }

    /* renamed from: ea */
    public static Fragment m84997ea(Bundle args) {
        SearchMySubDataFragment searchMySubDataFragment = new SearchMySubDataFragment();
        searchMySubDataFragment.setArguments(args);
        return searchMySubDataFragment;
    }

    /* renamed from: ga */
    private void m84999ga() {
        this.f79189n = new ArrayList();
        this.f79190o.m83868x(this.f20927g);
        C21584x c21584x = new C21584x(this.f79184i, this.f79189n);
        this.f79186k = c21584x;
        c21584x.m85195W(false);
        this.f79186k.m85188P(this.f79201z);
        this.f79186k.m85175C(new C21539d());
        this.f79185j.setAdapter((BaseAdapter) this.f79186k);
        this.f79185j.setOnTouchListener(new ViewOnTouchListenerC21540e());
    }

    /* renamed from: ha */
    private void m85000ha(LayoutInflater inflater, View rootView) {
        rootView.findViewById(C8207R.id.headerBar).setVisibility(8);
        View viewFindViewById = rootView.findViewById(C8207R.id.pbWait);
        this.f79194s = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f79185j = (SwipeListView) rootView.findViewById(C8207R.id.listView);
        Button button = (Button) m24555u9(rootView, C8207R.id.btnBack);
        this.f79187l = button;
        button.setOnClickListener(this);
        this.f79185j.m107073x(false);
        this.f79185j.m107217F(SwipeListView.f100641V0);
        this.f79185j.setOpenLongClickMod(false);
        this.f79185j.setOnItemClickListener(this);
        TextView textView = (TextView) rootView.findViewById(C8207R.id.tvTip);
        this.f79192q = textView;
        textView.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ka */
    public void m85002ka(final int position) {
        C21080a c21080a = new C21080a(getActivity());
        c21080a.m83133e(C8207R.string.sub_moveToFolder);
        c21080a.m83132d(new C21547l(position));
        c21080a.m83131c(new C21536a());
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f79195t);
        c21080a.m83136h(this.f79195t.getCfid(), -1L, false, true, arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: pa */
    public void m85004pa(final int position, final Resource item) {
        int iMo84457a = this.f79200y.mo84457a(((FolderInfo) item.getContents()).getCfid());
        if (iMo84457a <= 0) {
            this.f79185j.m107220N();
            m85010qa(position, item);
            return;
        }
        CustomerDialog customerDialog = new CustomerDialog(this.f79184i);
        customerDialog.m24858C("该文件夹有" + iMo84457a + "个收藏，是否全部删除？");
        customerDialog.m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC21544i(customerDialog));
        customerDialog.m24869N(getString(C8207R.string.comment_ok), new DialogInterfaceOnClickListenerC21545j(position, item));
        customerDialog.show();
    }

    @Override // com.chaoxing.core.DefaultFragment
    /* renamed from: i9 */
    public boolean mo24544i9() {
        return this.f79197v;
    }

    /* renamed from: la */
    public void m85007la() {
        if (this.f79197v) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("changed", this.f79197v);
            Intent intent = new Intent();
            intent.putExtra("data", bundle);
            this.f79184i.setResult(-1, intent);
        }
        this.f79184i.finish();
    }

    /* renamed from: oa */
    public void m85009oa(InterfaceC21548m updateSearchListener) {
        this.f79193r = updateSearchListener;
    }

    /* renamed from: ra */
    public void m85011ra(String kw2) {
        this.f79191p = kw2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z9 */
    public void m84993Z9() {
        m85001ia();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: fa */
    public void m84998fa() {
        ((InputMethodManager) getActivity().getSystemService("input_method")).hideSoftInputFromWindow(getActivity().getWindow().getDecorView().getRootView().getWindowToken(), 0);
    }

    /* renamed from: ia */
    private void m85001ia() {
        C21586v.m85230F().m85263R(getActivity(), new C21541f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ma */
    public void m85003ma(Resource resource) {
        if (C26117w.m106852d(resource.getCataid(), "100000017")) {
            Bundle bundle = new Bundle();
            bundle.putParcelable("resource", resource);
            Intent intent = new Intent(this.f79184i, (Class<?>) FolderShelfParentActivity.class);
            intent.putExtra("data", bundle);
            this.f79184i.startActivity(intent);
            return;
        }
        this.f79190o.m83857i(getContext(), this, resource);
    }

    /* renamed from: ba */
    public final void m85005ba(String mode, String key, String cataid) throws InterruptedException {
        if (AccountManager.m97946E().m98012c0()) {
            return;
        }
        if ("single".equals(mode)) {
            C37771h.m155367z(this.f79184i).m155382l(AccountManager.m97946E().m97969F().getUid(), cataid, key);
            Iterator<Resource> it = this.f79188m.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Resource next = it.next();
                if (C26117w.m106852d(next.getKey(), key) && C26117w.m106852d(next.getCataid(), cataid)) {
                    it.remove();
                    break;
                }
            }
            Iterator<Resource> it2 = this.f79189n.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Resource next2 = it2.next();
                if (C26117w.m106852d(next2.getKey(), key) && C26117w.m106852d(next2.getCataid(), cataid)) {
                    it2.remove();
                    break;
                }
            }
        } else {
            C37771h.m155367z(this.f79184i).m155383m(AccountManager.m97946E().m97969F().getUid());
            this.f79188m.clear();
            this.f79189n.clear();
        }
        this.f79186k.notifyDataSetChanged();
        if (this.f79189n.isEmpty()) {
            this.f79192q.setVisibility(0);
        }
        this.f79197v = true;
    }

    /* renamed from: ja */
    public final void m85006ja() {
        if (AccountManager.m97946E().m98012c0()) {
            return;
        }
        new Thread(new RunnableC21542g()).start();
    }

    @Override // com.chaoxing.core.ChildFragment, com.chaoxing.core.DefaultFragment
    /* renamed from: n9 */
    public void mo24536n9() {
        m84998fa();
        m85007la();
    }

    /* renamed from: na */
    public void m85008na() {
        if (m24547l9() || this.f79182A) {
            return;
        }
        this.f79182A = true;
        if (this.f79198w.isEmpty() || this.f79198w.size() != this.f79188m.size()) {
            this.f79198w.clear();
            this.f79198w.addAll(this.f79188m);
        }
        if (this.f79198w.isEmpty()) {
            this.f79182A = false;
            return;
        }
        this.f79192q.setVisibility(8);
        if (C26117w.m106865q(this.f79191p)) {
            this.f79189n.clear();
            this.f79186k.notifyDataSetChanged();
            this.f79182A = false;
            return;
        }
        new Thread(new RunnableC21537b()).start();
    }

    @Override // com.chaoxing.core.DefaultFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f79184i = activity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.equals(this.f79187l)) {
            mo24536n9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View view = getView();
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f79196u = arguments.getLong("folderId");
        }
        if (view == null) {
            view = inflater.inflate(C8207R.layout.subsription_data_search, container, false);
            m85000ha(inflater, view);
            m84999ga();
            if (this.f79196u == -65281) {
                m85006ja();
            } else {
                m85001ia();
            }
        }
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return view;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        if (position > this.f79188m.size()) {
            NBSActionInstrumentation.onItemClickExit();
            return;
        }
        Resource resource = this.f79189n.get(position);
        if (resource != null) {
            m85003ma(resource);
            InterfaceC21548m interfaceC21548m = this.f79193r;
            if (interfaceC21548m != null) {
                interfaceC21548m.mo66226e1(this.f79191p);
            }
        }
        NBSActionInstrumentation.onItemClickExit();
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

    /* renamed from: qa */
    public final void m85010qa(final int position, final Resource resource) {
        C21586v.m85230F().m85285n0(getActivity(), resource, new C21538c(resource, position));
    }
}
