package com.chaoxing.mobile.resource;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.app.HubFragment;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.bookshelf.BookshelfActivity;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.document.Book;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.app.LoadMoreFooter;
import com.chaoxing.mobile.attachment.model.Region;
import com.chaoxing.mobile.attention.model.SharedData;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.common.LabelHeader;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.p230ui.ContainerFragmentActivity;
import com.chaoxing.mobile.group.p230ui.TopicImageViewerActivity;
import com.chaoxing.mobile.resource.C21248r;
import com.chaoxing.mobile.resource.C21268u;
import com.chaoxing.mobile.resource.C21586v;
import com.chaoxing.mobile.resource.C21593y;
import com.chaoxing.mobile.resource.ResourceAdapter;
import com.chaoxing.mobile.resource.p246ui.C21572l;
import com.chaoxing.mobile.resource.p246ui.HisSubscripeDataFragment;
import com.chaoxing.mobile.resource.viewmodel.ResourceViewModel;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.mobile.widget.StiffSearchBar;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.InterfaceC24110v;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.C25727R;
import com.fanzhou.bookstore.p292ui.OpdsBookDetailActivity;
import com.fanzhou.common.ImageObject;
import com.fanzhou.common.PreviewConfig;
import com.fanzhou.loader.Result;
import com.fanzhou.scholarship.p293ui.BookDetailActivity;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.SwipeBackLayout;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.analytics.MobclickAgent;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import m30.C37624f;
import m30.C37625g;
import m30.C37627i;
import m30.InterfaceC37621c;
import m30.InterfaceC37623e;
import m30.InterfaceC37626h;
import p065ce.C3185a;
import p1161zl.C41948a;
import p862pp.C39121a;
import p899qv.C39327a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ResourceFragment extends BaseFragment {

    /* renamed from: O */
    public static final String f76966O = "from";

    /* renamed from: P */
    public static final int f76967P = 1;

    /* renamed from: Q */
    public static final String f76968Q = "folderKey";

    /* renamed from: A */
    public ResourceViewModel f76969A;

    /* renamed from: E */
    public String f76973E;

    /* renamed from: F */
    public boolean f76974F;

    /* renamed from: e */
    public SwipeBackLayout f76983e;

    /* renamed from: f */
    public CToolbar f76984f;

    /* renamed from: g */
    public StiffSearchBar f76985g;

    /* renamed from: h */
    public LoadMoreFooter f76986h;

    /* renamed from: i */
    public SwipeRecyclerView f76987i;

    /* renamed from: j */
    public View f76988j;

    /* renamed from: k */
    public View f76989k;

    /* renamed from: l */
    public TextView f76990l;

    /* renamed from: m */
    public ResourceAdapter f76991m;

    /* renamed from: u */
    public int f76999u;

    /* renamed from: v */
    public String f77000v;

    /* renamed from: w */
    public Resource f77001w;

    /* renamed from: n */
    public List<Resource> f76992n = new ArrayList();

    /* renamed from: o */
    public List<String> f76993o = new ArrayList();

    /* renamed from: p */
    public List<Resource> f76994p = new ArrayList();

    /* renamed from: q */
    public List<SharedData> f76995q = new ArrayList();

    /* renamed from: r */
    public List<TalentData> f76996r = new ArrayList();

    /* renamed from: s */
    public List<RecommendSubscripData> f76997s = new ArrayList();

    /* renamed from: t */
    public List<SubscribePublicCnt> f76998t = new ArrayList();

    /* renamed from: x */
    public List<Resource> f77002x = new ArrayList();

    /* renamed from: y */
    public C21234p f77003y = new C21234p();

    /* renamed from: z */
    public C21268u f77004z = new C21268u();

    /* renamed from: B */
    public CToolbar.InterfaceC8173c f76970B = new C20991y();

    /* renamed from: C */
    public SwipeRecyclerView.InterfaceC32249g f76971C = new C20969d0();

    /* renamed from: D */
    public View.OnClickListener f76972D = new ViewOnClickListenerC20971e0();

    /* renamed from: G */
    public Comparator<Resource> f76975G = new C20972f();

    /* renamed from: H */
    public C21586v.z f76976H = new C20973g();

    /* renamed from: I */
    public C21586v.a0 f76977I = new C20974h();

    /* renamed from: J */
    public InterfaceC37626h f76978J = new C20975i();

    /* renamed from: K */
    public Paint f76979K = new Paint();

    /* renamed from: L */
    public InterfaceC37621c f76980L = new C20976j();

    /* renamed from: M */
    public InterfaceC37623e f76981M = new C20979m();

    /* renamed from: N */
    public ResourceAdapter.InterfaceC20933m f76982N = new C20980n();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceFragment$a */
    public class C20962a implements C3185a.c {

        /* renamed from: a */
        public final /* synthetic */ String f77005a;

        /* renamed from: b */
        public final /* synthetic */ String f77006b;

        /* renamed from: c */
        public final /* synthetic */ String f77007c;

        public C20962a(final String val$menu, final String val$menu2, final String val$menu3) {
            this.f77005a = val$menu;
            this.f77006b = val$menu2;
            this.f77007c = val$menu3;
        }

        @Override // p065ce.C3185a.c
        /* renamed from: a */
        public void mo5480a(String item) {
            if (C26117w.m106852d(item, this.f77005a)) {
                ResourceFragment.this.m82805ja();
            } else if (C26117w.m106852d(item, this.f77006b)) {
                ResourceFragment.this.m82798aa();
            } else if (C26117w.m106852d(item, this.f77007c)) {
                ResourceFragment.this.m82838ta();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ResourceFragment$a0 */
    public class ViewOnClickListenerC20963a0 implements View.OnClickListener {
        public ViewOnClickListenerC20963a0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ResourceFragment.this.m82842ya();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceFragment$b */
    public class C20964b implements InterfaceC24110v {
        public C20964b() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            ResourceFolderEditorActivity.m82755g5(ResourceFragment.this.getContext(), ResourceFragment.this.f77001w.getKey());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ResourceFragment$b0 */
    public class ViewOnClickListenerC20965b0 implements View.OnClickListener {
        public ViewOnClickListenerC20965b0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ResourceFragment.this.m82840va();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceFragment$c */
    public class C20966c implements InterfaceC24110v {
        public C20966c() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            ResourceListEditorActivity.m82881z5(ResourceFragment.this.getActivity(), ResourceFragment.this.f77001w.getKey());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceFragment$c0 */
    public class C20967c0 implements InterfaceC24110v {
        public C20967c0() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            ResSubjectActivity.m82495T4(ResourceFragment.this.getActivity());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceFragment$d */
    public class C20968d implements InterfaceC24110v {
        public C20968d() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            C21572l.m85063a(ResourceFragment.this.getActivity(), (FolderInfo) ResourceFragment.this.f77001w.getContents());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceFragment$d0 */
    public class C20969d0 implements SwipeRecyclerView.InterfaceC32249g {
        public C20969d0() {
        }

        @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32249g
        /* renamed from: b */
        public void mo26576b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ResourceFragment$e */
    public class RunnableC20970e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ List val$searchContentList;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.ResourceFragment$e$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (ResourceFragment.this.isAdded()) {
                    ResourceFragment.this.f76974F = false;
                    ResourceFragment resourceFragment = ResourceFragment.this;
                    resourceFragment.m82836ra(resourceFragment.f76973E);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.ResourceFragment$e$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ String val$lastKeyword;
            final /* synthetic */ List val$resultList;

            public b(final List val$resultList, final String val$lastKeyword) {
                this.val$resultList = val$resultList;
                this.val$lastKeyword = val$lastKeyword;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (!ResourceFragment.this.isAdded()) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                ResourceFragment.this.f76992n.clear();
                ResourceFragment.this.f76992n.addAll(this.val$resultList);
                ResourceFragment.this.f76991m.notifyDataSetChanged();
                if (ResourceFragment.this.f76992n.isEmpty()) {
                    ResourceFragment.this.f76990l.setText(C8207R.string.search_none);
                    ResourceFragment.this.f76990l.setVisibility(0);
                } else {
                    ResourceFragment.this.f76990l.setVisibility(8);
                }
                ResourceFragment.this.m82809la();
                ResourceFragment.this.f76974F = false;
                if (!C26117w.m106852d(this.val$lastKeyword, ResourceFragment.this.f76973E)) {
                    ResourceFragment resourceFragment = ResourceFragment.this;
                    resourceFragment.m82836ra(resourceFragment.f76973E);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public RunnableC20970e(final List val$searchContentList) {
            this.val$searchContentList = val$searchContentList;
        }

        @Override // java.lang.Runnable
        public void run() {
            String title;
            NBSRunnableInstrumentation.preRunMethod(this);
            String str = ResourceFragment.this.f76973E;
            String upperCase = ResourceFragment.this.f76973E.toUpperCase();
            ArrayList arrayList = new ArrayList();
            StringBuilder sb2 = new StringBuilder();
            for (Resource resource : this.val$searchContentList) {
                if (!C26117w.m106852d(str, ResourceFragment.this.f76973E)) {
                    ResourceFragment.this.m22178i9().post(new a());
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                Object contents = resource.getContents();
                String createrName = "";
                if (contents instanceof AppInfo) {
                    title = ((AppInfo) contents).getName();
                } else if (contents instanceof Course) {
                    title = ((Course) contents).name;
                } else if (contents instanceof Clazz) {
                    title = ((Clazz) contents).course.name;
                } else if (contents instanceof RssChannelInfo) {
                    title = ((RssChannelInfo) contents).getChannel();
                } else if (contents instanceof ResVideo) {
                    title = ((ResVideo) contents).getTitle();
                } else if (contents instanceof ResWeb) {
                    title = ((ResWeb) contents).getResTitle();
                } else if (contents instanceof FolderInfo) {
                    title = ((FolderInfo) contents).getFolderName();
                } else if (contents instanceof Region) {
                    title = ((Region) contents).getName();
                } else if (contents instanceof YunPan) {
                    title = ((YunPan) contents).getName();
                } else if (contents instanceof ResTopic) {
                    title = ((ResTopic) contents).getTitle();
                } else if (contents instanceof ResNote) {
                    title = ((ResNote) contents).getTitle();
                } else if (!(contents instanceof ResNotice)) {
                    title = "";
                } else {
                    title = ((ResNotice) contents).getTitle();
                }
                if (resource.getCataid().equals("100000001")) {
                    createrName = ((AppInfo) contents).getAuthor();
                } else if (resource.getCataid().equals("100000002")) {
                    if (contents instanceof Course) {
                        createrName = ((Course) contents).teacherfactor;
                    } else if (contents instanceof Clazz) {
                        createrName = ((Clazz) contents).course.teacherfactor;
                    }
                } else if (resource.getCataid().equals("100000011")) {
                    createrName = ((RssChannelInfo) contents).getVideoOwner();
                } else if (resource.getCataid().equals("100000016")) {
                    createrName = ((ResVideo) contents).getCreator();
                } else if (C26117w.m106852d(resource.getCataid(), "100000018")) {
                    createrName = ((Region) contents).getCreatorName();
                } else if (C26117w.m106852d(resource.getCataid(), "100000020")) {
                    createrName = ((ResTopic) contents).getCreaterName();
                } else if (C26117w.m106852d(resource.getCataid(), "100000021")) {
                    createrName = ((ResNote) contents).getCreaterName();
                } else if (C26117w.m106852d(resource.getCataid(), "100000019")) {
                    createrName = ((YunPan) contents).getAuthor();
                } else if (C26117w.m106852d(resource.getCataid(), "100000019")) {
                    createrName = ((ResNotice) contents).getCreaterName();
                }
                sb2.delete(0, sb2.length());
                if (!C26117w.m106865q(title)) {
                    sb2.append(title);
                }
                if (!C26117w.m106865q(createrName)) {
                    sb2.append(" " + createrName);
                }
                sb2.replace(0, sb2.length(), sb2.toString().toUpperCase());
                if (sb2.length() > 0 && sb2.indexOf(upperCase) != -1) {
                    arrayList.add(resource);
                }
            }
            ResourceFragment.this.m22178i9().post(new b(arrayList, str));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ResourceFragment$e0 */
    public class ViewOnClickListenerC20971e0 implements View.OnClickListener {
        public ViewOnClickListenerC20971e0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            v11.getId();
            if (v11.equals(ResourceFragment.this.f76985g)) {
                ResourceFragment.this.startActivity(new Intent(ResourceFragment.this.getContext(), (Class<?>) ResourceSearchActivity.class));
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceFragment$f */
    public class C20972f implements Comparator<Resource> {
        public C20972f() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Resource resource, Resource resource2) {
            return Integer.compare(resource2.getTopsign(), resource.getTopsign());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceFragment$g */
    public class C20973g implements C21586v.z {
        public C20973g() {
        }

        @Override // com.chaoxing.mobile.resource.C21586v.z
        /* renamed from: b */
        public void mo82324b() {
            if (ResourceFragment.this.isAdded()) {
                if (!ResourceFragment.this.m82802ga()) {
                    ResourceFragment resourceFragment = ResourceFragment.this;
                    resourceFragment.m82822wa(resourceFragment.f77001w);
                } else {
                    ResourceFragment.this.m82775Ea();
                    ResourceFragment resourceFragment2 = ResourceFragment.this;
                    resourceFragment2.m82836ra(resourceFragment2.f76973E);
                }
            }
        }

        @Override // com.chaoxing.mobile.resource.C21586v.z
        /* renamed from: a */
        public void mo82323a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceFragment$h */
    public class C20974h implements C21586v.a0 {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.ResourceFragment$h$a */
        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                C21586v.m85231G(ResourceFragment.this.getContext()).m85283l0(ResourceFragment.this.getContext(), ResourceFragment.this.f76977I);
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C20974h() {
        }

        @Override // com.chaoxing.mobile.resource.C21586v.a0
        /* renamed from: a */
        public void mo82845a(boolean status, String message) {
            if (ResourceFragment.this.isAdded()) {
                ResourceFragment.this.f76988j.setVisibility(8);
                if (status) {
                    return;
                }
                if (ResourceFragment.this.f77001w.getSubResource() == null || ResourceFragment.this.f77001w.getSubResource().isEmpty()) {
                    C6518a.m23606k(ResourceFragment.this.getContext(), message).m23623s();
                    ResourceFragment.this.f76989k.setOnClickListener(new a());
                }
            }
        }

        @Override // com.chaoxing.mobile.resource.C21586v.a0
        /* renamed from: b */
        public void mo82846b() {
            ResourceFragment.this.f76989k.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceFragment$i */
    public class C20975i implements InterfaceC37626h {
        public C20975i() {
        }

        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public void mo23860a(C37624f swipeLeftMenu, C37624f swipeRightMenu, int position) {
            try {
                int itemViewType = ResourceFragment.this.f76991m.getItemViewType(position);
                if (itemViewType == 29) {
                    ResourceFragment resourceFragment = ResourceFragment.this;
                    swipeRightMenu.m154641a(resourceFragment.m82801fa(resourceFragment.getString(C8207R.string.common_stick), ResourceFragment.this.getResources().getColor(C8207R.color.public_swipe_menu_gray)));
                    ResourceFragment resourceFragment2 = ResourceFragment.this;
                    swipeRightMenu.m154641a(resourceFragment2.m82801fa(resourceFragment2.getString(C8207R.string.common_move), ResourceFragment.this.getResources().getColor(C8207R.color.public_swipe_menu_blue)));
                    ResourceFragment resourceFragment3 = ResourceFragment.this;
                    swipeRightMenu.m154641a(resourceFragment3.m82801fa(resourceFragment3.getString(C8207R.string.common_modify), ResourceFragment.this.getResources().getColor(C8207R.color.public_swipe_menu_orange)));
                    ResourceFragment resourceFragment4 = ResourceFragment.this;
                    swipeRightMenu.m154641a(resourceFragment4.m82801fa(resourceFragment4.getString(C25727R.string.common_delete), ResourceFragment.this.getResources().getColor(C8207R.color.public_swipe_menu_red)));
                    return;
                }
                if (itemViewType == 30) {
                    ResourceFragment resourceFragment5 = ResourceFragment.this;
                    swipeRightMenu.m154641a(resourceFragment5.m82801fa(resourceFragment5.getString(C8207R.string.common_cancel_stick), ResourceFragment.this.getResources().getColor(C8207R.color.public_swipe_menu_gray)));
                    ResourceFragment resourceFragment6 = ResourceFragment.this;
                    swipeRightMenu.m154641a(resourceFragment6.m82801fa(resourceFragment6.getString(C8207R.string.common_move), ResourceFragment.this.getResources().getColor(C8207R.color.public_swipe_menu_blue)));
                    ResourceFragment resourceFragment7 = ResourceFragment.this;
                    swipeRightMenu.m154641a(resourceFragment7.m82801fa(resourceFragment7.getString(C8207R.string.common_modify), ResourceFragment.this.getResources().getColor(C8207R.color.public_swipe_menu_orange)));
                    ResourceFragment resourceFragment8 = ResourceFragment.this;
                    swipeRightMenu.m154641a(resourceFragment8.m82801fa(resourceFragment8.getString(C25727R.string.common_delete), ResourceFragment.this.getResources().getColor(C8207R.color.public_swipe_menu_red)));
                    return;
                }
                if (itemViewType == 416) {
                    ResourceFragment resourceFragment9 = ResourceFragment.this;
                    swipeRightMenu.m154641a(resourceFragment9.m82801fa(resourceFragment9.getString(C8207R.string.common_stick), ResourceFragment.this.getResources().getColor(C8207R.color.public_swipe_menu_gray)));
                    ResourceFragment resourceFragment10 = ResourceFragment.this;
                    swipeRightMenu.m154641a(resourceFragment10.m82801fa(resourceFragment10.getString(C8207R.string.common_move), ResourceFragment.this.getResources().getColor(C8207R.color.public_swipe_menu_blue)));
                    ResourceFragment resourceFragment11 = ResourceFragment.this;
                    swipeRightMenu.m154641a(resourceFragment11.m82801fa(resourceFragment11.getString(C25727R.string.delete), ResourceFragment.this.getResources().getColor(C8207R.color.public_swipe_menu_red)));
                    return;
                }
                if (itemViewType == 672) {
                    ResourceFragment resourceFragment12 = ResourceFragment.this;
                    swipeRightMenu.m154641a(resourceFragment12.m82801fa(resourceFragment12.getString(C8207R.string.common_stick), ResourceFragment.this.getResources().getColor(C8207R.color.public_swipe_menu_gray)));
                    ResourceFragment resourceFragment13 = ResourceFragment.this;
                    swipeRightMenu.m154641a(resourceFragment13.m82801fa(resourceFragment13.getString(C8207R.string.common_move), ResourceFragment.this.getResources().getColor(C8207R.color.public_swipe_menu_blue)));
                    ResourceFragment resourceFragment14 = ResourceFragment.this;
                    swipeRightMenu.m154641a(resourceFragment14.m82801fa(resourceFragment14.getString(C8207R.string.delete_resource), ResourceFragment.this.getResources().getColor(C8207R.color.public_swipe_menu_red)));
                    return;
                }
                if (itemViewType == 448) {
                    ResourceFragment resourceFragment15 = ResourceFragment.this;
                    swipeRightMenu.m154641a(resourceFragment15.m82801fa(resourceFragment15.getString(C8207R.string.common_cancel_stick), ResourceFragment.this.getResources().getColor(C8207R.color.public_swipe_menu_gray)));
                    ResourceFragment resourceFragment16 = ResourceFragment.this;
                    swipeRightMenu.m154641a(resourceFragment16.m82801fa(resourceFragment16.getString(C8207R.string.common_move), ResourceFragment.this.getResources().getColor(C8207R.color.public_swipe_menu_blue)));
                    ResourceFragment resourceFragment17 = ResourceFragment.this;
                    swipeRightMenu.m154641a(resourceFragment17.m82801fa(resourceFragment17.getString(C25727R.string.delete), ResourceFragment.this.getResources().getColor(C8207R.color.public_swipe_menu_red)));
                    return;
                }
                if (itemViewType == 704) {
                    ResourceFragment resourceFragment18 = ResourceFragment.this;
                    swipeRightMenu.m154641a(resourceFragment18.m82801fa(resourceFragment18.getString(C8207R.string.common_cancel_stick), ResourceFragment.this.getResources().getColor(C8207R.color.public_swipe_menu_gray)));
                    ResourceFragment resourceFragment19 = ResourceFragment.this;
                    swipeRightMenu.m154641a(resourceFragment19.m82801fa(resourceFragment19.getString(C8207R.string.common_move), ResourceFragment.this.getResources().getColor(C8207R.color.public_swipe_menu_blue)));
                    ResourceFragment resourceFragment20 = ResourceFragment.this;
                    swipeRightMenu.m154641a(resourceFragment20.m82801fa(resourceFragment20.getString(C8207R.string.delete_resource), ResourceFragment.this.getResources().getColor(C8207R.color.public_swipe_menu_red)));
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceFragment$j */
    public class C20976j implements InterfaceC37621c {
        public C20976j() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View itemView, int position) {
            if (!CommonUtils.isFastClick()) {
                int itemViewType = ResourceFragment.this.f76991m.getItemViewType(position);
                if (itemViewType != 29 && itemViewType != 30 && itemViewType != 416 && itemViewType != 448 && itemViewType != 672 && itemViewType != 704 && itemViewType != 2048) {
                    if (itemViewType != 4096) {
                        if (itemViewType == 8192) {
                            ResourceFragment.this.m82826Aa((TalentData) ResourceFragment.this.f76991m.getItem(position));
                            return;
                        }
                        return;
                    }
                    ResourceFragment.this.m82843za((SharedData) ResourceFragment.this.f76991m.getItem(position));
                    return;
                }
                Resource resource = (Resource) ResourceFragment.this.f76991m.getItem(position);
                if (C26117w.m106852d(resource.getCataid(), "100000017")) {
                    if (ResourceFragment.this.m82802ga()) {
                        ResourceFragment.this.m82841xa(resource.getKey());
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putString("folderKey", resource.getKey());
                    ((HubFragment) ResourceFragment.this.getParentFragment()).m22179j9(ResourceFragment.m82807ka(bundle));
                    MobclickAgent.onEvent(ResourceFragment.this.getContext(), "openFolder");
                    return;
                }
                Object contents = resource.getContents();
                if (contents instanceof YunPan) {
                    YunPan yunPan = (YunPan) contents;
                    if (C10355f0.m39467Z(yunPan)) {
                        ResourceFragment.this.m82839ua(yunPan);
                        return;
                    } else {
                        ResourceFragment.this.f77003y.m83857i(ResourceFragment.this.getContext(), ResourceFragment.this, resource);
                        return;
                    }
                }
                ResourceFragment.this.f77003y.m83857i(ResourceFragment.this.getContext(), ResourceFragment.this, resource);
                if (contents instanceof ResNote) {
                    C39121a.m159276a();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceFragment$k */
    public class C20977k extends RecyclerView.OnScrollListener {
        public C20977k() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            super.onScrollStateChanged(recyclerView, newState);
            ResourceFragment.this.m82809la();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceFragment$l */
    public class C20978l implements InterfaceC24110v {

        /* renamed from: a */
        public final /* synthetic */ SharedData f77024a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.ResourceFragment$l$a */
        public class a implements InterfaceC24110v {
            public a() {
            }

            @Override // com.chaoxing.study.account.InterfaceC24110v
            /* renamed from: a */
            public void mo30046a() {
                Bundle bundle = new Bundle();
                bundle.putInt("type", 6);
                bundle.putString(C41948a.a.f152335q, C20978l.this.f77024a.getInterfdetailurl());
                Intent intent = new Intent(ResourceFragment.this.getContext(), (Class<?>) BookDetailActivity.class);
                intent.putExtras(bundle);
                ResourceFragment.this.startActivity(intent);
            }
        }

        public C20978l(final SharedData val$data) {
            this.f77024a = val$data;
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            if (AccountManager.m97946E().m98011b0()) {
                if (AccountManager.m97946E().m98014e0(1)) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("type", 6);
                    bundle.putString(C41948a.a.f152335q, this.f77024a.getInterfdetailurl());
                    Intent intent = new Intent(ResourceFragment.this.getContext(), (Class<?>) BookDetailActivity.class);
                    intent.putExtras(bundle);
                    ResourceFragment.this.startActivity(intent);
                    return;
                }
                AccountManager.m97946E().m98038u0(1, ResourceFragment.this, new a());
                return;
            }
            AccountManager.m97946E().m98033s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceFragment$m */
    public class C20979m implements InterfaceC37623e {
        public C20979m() {
        }

        @Override // m30.InterfaceC37623e
        /* renamed from: a7 */
        public void mo23861a7(C37625g menuBridge, int position) {
            if (!CommonUtils.isFastClick()) {
                int itemViewType = ResourceFragment.this.f76991m.getItemViewType(position);
                int iM154651c = menuBridge.m154651c();
                if (itemViewType == 29) {
                    Resource resource = (Resource) ResourceFragment.this.f76991m.getItem(position);
                    if (iM154651c == 0) {
                        ResourceFragment.this.m82837sa(resource);
                        menuBridge.m154649a();
                        return;
                    }
                    if (iM154651c == 1) {
                        ResourceFragment.this.m82835qa(resource);
                        menuBridge.m154649a();
                        return;
                    } else if (iM154651c == 2) {
                        ResourceFragment.this.m82814pa(resource);
                        menuBridge.m154649a();
                        return;
                    } else {
                        if (iM154651c == 3) {
                            ResourceFragment.this.m82834oa(menuBridge, resource);
                            return;
                        }
                        return;
                    }
                }
                if (itemViewType == 30) {
                    Resource resource2 = (Resource) ResourceFragment.this.f76991m.getItem(position);
                    if (iM154651c == 0) {
                        ResourceFragment.this.m82837sa(resource2);
                        menuBridge.m154649a();
                        return;
                    }
                    if (iM154651c == 1) {
                        ResourceFragment.this.m82835qa(resource2);
                        menuBridge.m154649a();
                        return;
                    } else if (iM154651c == 2) {
                        ResourceFragment.this.m82814pa(resource2);
                        menuBridge.m154649a();
                        return;
                    } else {
                        if (iM154651c == 3) {
                            ResourceFragment.this.m82834oa(menuBridge, resource2);
                            return;
                        }
                        return;
                    }
                }
                if (itemViewType != 416 && itemViewType != 672) {
                    if (itemViewType == 448 || itemViewType == 704) {
                        Resource resource3 = (Resource) ResourceFragment.this.f76991m.getItem(position);
                        if (iM154651c == 0) {
                            ResourceFragment.this.m82837sa(resource3);
                            menuBridge.m154649a();
                            return;
                        } else if (iM154651c == 1) {
                            ResourceFragment.this.m82835qa(resource3);
                            menuBridge.m154649a();
                            return;
                        } else {
                            if (iM154651c == 2) {
                                ResourceFragment.this.m82834oa(menuBridge, resource3);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                Resource resource4 = (Resource) ResourceFragment.this.f76991m.getItem(position);
                if (iM154651c == 0) {
                    ResourceFragment.this.m82837sa(resource4);
                    menuBridge.m154649a();
                } else if (iM154651c == 1) {
                    ResourceFragment.this.m82835qa(resource4);
                    menuBridge.m154649a();
                } else if (iM154651c == 2) {
                    ResourceFragment.this.m82834oa(menuBridge, resource4);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceFragment$n */
    public class C20980n implements ResourceAdapter.InterfaceC20933m {
        public C20980n() {
        }

        @Override // com.chaoxing.mobile.resource.ResourceAdapter.InterfaceC20933m
        /* renamed from: a */
        public void mo82639a(Resource resource) {
            ResourceFragment.this.m82832ma(resource);
        }

        @Override // com.chaoxing.mobile.resource.ResourceAdapter.InterfaceC20933m
        /* renamed from: c */
        public void mo82641c(Resource resource) {
            ResourceFragment.this.m82833na(resource);
        }

        @Override // com.chaoxing.mobile.resource.ResourceAdapter.InterfaceC20933m
        /* renamed from: d */
        public int mo82642d(TalentData studyRoom) {
            for (SubscribePublicCnt subscribePublicCnt : ResourceFragment.this.f76998t) {
                if (C26117w.m106852d(studyRoom.getPuid(), subscribePublicCnt.getPuid())) {
                    return subscribePublicCnt.getCnt();
                }
            }
            return 0;
        }

        @Override // com.chaoxing.mobile.resource.ResourceAdapter.InterfaceC20933m
        /* renamed from: e */
        public void mo82643e(Resource resource) {
            ResourceFragment.this.m82841xa(resource.getKey());
        }

        @Override // com.chaoxing.mobile.resource.ResourceAdapter.InterfaceC20933m
        /* renamed from: f */
        public void mo82644f(Resource resource) {
            ResourceFragment.this.m82798aa();
        }

        @Override // com.chaoxing.mobile.resource.ResourceAdapter.InterfaceC20933m
        /* renamed from: g */
        public int mo82645g(Resource resource) {
            for (RecommendSubscripData recommendSubscripData : ResourceFragment.this.f76997s) {
                if (C26117w.m106852d(resource.getKey(), recommendSubscripData.getMooc_courseId())) {
                    return recommendSubscripData.getSubCount();
                }
            }
            return 0;
        }

        @Override // com.chaoxing.mobile.resource.ResourceAdapter.InterfaceC20933m
        /* renamed from: i */
        public void mo82647i() {
            ResourceFragment.this.m82771Ca();
        }

        @Override // com.chaoxing.mobile.resource.ResourceAdapter.InterfaceC20933m
        /* renamed from: b */
        public void mo82640b(Resource resource) {
            String channel;
            if (C26117w.m106865q(resource.getKey())) {
                return;
            }
            String key = resource.getKey();
            if (resource.getContents() instanceof AppInfo) {
                AppInfo appInfo = (AppInfo) resource.getContents();
                if (C26117w.m106852d(appInfo.getCataId(), "100000001") && appInfo.getCataId().length() > 5) {
                    key = key.substring(5);
                }
                channel = appInfo.getName();
            } else if (resource.getContents() instanceof RssChannelInfo) {
                channel = ((RssChannelInfo) resource.getContents()).getChannel();
            } else {
                channel = "";
            }
            String str = String.format("https://yz4.chaoxing.com/circlemarket/relative?resourceId=%s&cataid=%s", key, resource.getCataid());
            Intent intent = new Intent(ResourceFragment.this.getContext(), (Class<?>) WebAppCommonViewer.class);
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUseClientTool(2);
            webViewerParams.setUrl(str);
            if (!C26117w.m106865q(channel)) {
                webViewerParams.setTitle(channel);
            }
            intent.putExtra("webViewerParams", webViewerParams);
            ResourceFragment.this.startActivity(intent);
        }

        @Override // com.chaoxing.mobile.resource.ResourceAdapter.InterfaceC20933m
        /* renamed from: h */
        public void mo82646h() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceFragment$o */
    public class C20981o implements C21268u.c {
        public C20981o() {
        }

        @Override // com.chaoxing.mobile.resource.C21268u.c
        /* renamed from: b */
        public void mo82848b(boolean status, String message, String uid, Resource resource, int topSign) {
            if (ResourceFragment.this.isAdded() && !status) {
                C6518a.m23606k(ResourceFragment.this.getContext(), message).m23623s();
            }
        }

        @Override // com.chaoxing.mobile.resource.C21268u.c
        /* renamed from: a */
        public void mo82847a(String uid, Resource resource, int topSign) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceFragment$p */
    public class C20982p implements C21248r.a {

        /* renamed from: a */
        public final /* synthetic */ Resource f77030a;

        public C20982p(final Resource val$resource) {
            this.f77030a = val$resource;
        }

        @Override // com.chaoxing.mobile.resource.C21248r.a
        /* renamed from: a */
        public void mo51407a(Resource folder) {
            ResourceFragment.this.m82831ia(this.f77030a, folder);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceFragment$q */
    public class C20983q implements C21586v.b0 {
        public C20983q() {
        }

        @Override // com.chaoxing.mobile.resource.C21586v.b0
        /* renamed from: a */
        public void mo82849a(Result result) {
            if (ResourceFragment.this.isAdded()) {
                C6518a.m23606k(ResourceFragment.this.getContext(), result.getMessage()).m23623s();
            }
        }

        @Override // com.chaoxing.mobile.resource.C21586v.b0
        public void onStart() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceFragment$r */
    public class DialogInterfaceOnClickListenerC20984r implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ C37625g f77033a;

        public DialogInterfaceOnClickListenerC20984r(final C37625g val$menuBridge) {
            this.f77033a = val$menuBridge;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            C37625g c37625g = this.f77033a;
            if (c37625g != null) {
                c37625g.m154649a();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceFragment$s */
    public class DialogInterfaceOnClickListenerC20985s implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ C37625g f77035a;

        /* renamed from: b */
        public final /* synthetic */ Resource f77036b;

        public DialogInterfaceOnClickListenerC20985s(final C37625g val$menuBridge, final Resource val$resource) {
            this.f77035a = val$menuBridge;
            this.f77036b = val$resource;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C37625g c37625g = this.f77035a;
            if (c37625g != null) {
                c37625g.m154649a();
            }
            ResourceFragment.this.m82799ba(this.f77036b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceFragment$t */
    public class C20986t implements C21593y.m {
        public C20986t() {
        }

        @Override // com.chaoxing.mobile.resource.C21593y.m
        /* renamed from: a */
        public void mo44122a(Result result) {
            if (ResourceFragment.this.isAdded()) {
                if (result.getStatus() == 1) {
                    C6518a.m23606k(ResourceFragment.this.getContext(), "操作成功").m23623s();
                } else {
                    C6518a.m23606k(ResourceFragment.this.getContext(), result.getMessage()).m23623s();
                }
            }
        }

        @Override // com.chaoxing.mobile.resource.C21593y.m
        public void onStart() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceFragment$u */
    public class DialogInterfaceOnClickListenerC20987u implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f77039a;

        /* renamed from: b */
        public final /* synthetic */ C37625g f77040b;

        public DialogInterfaceOnClickListenerC20987u(final CustomerDialog val$cd, final C37625g val$menuBridge) {
            this.f77039a = val$cd;
            this.f77040b = val$menuBridge;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f77039a.dismiss();
            C37625g c37625g = this.f77040b;
            if (c37625g != null) {
                c37625g.m154649a();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceFragment$v */
    public class C20988v implements SwipeBackLayout.InterfaceC26159c {
        public C20988v() {
        }

        @Override // com.fanzhou.widget.SwipeBackLayout.InterfaceC26159c
        /* renamed from: a */
        public void mo31730a() {
            ResourceFragment.this.getActivity().onBackPressed();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceFragment$w */
    public class DialogInterfaceOnClickListenerC20989w implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ C37625g f77043a;

        /* renamed from: b */
        public final /* synthetic */ Resource f77044b;

        public DialogInterfaceOnClickListenerC20989w(final C37625g val$menuBridge, final Resource val$folder) {
            this.f77043a = val$menuBridge;
            this.f77044b = val$folder;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C37625g c37625g = this.f77043a;
            if (c37625g != null) {
                c37625g.m154649a();
            }
            ResourceFragment.this.m82799ba(this.f77044b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceFragment$x */
    public class C20990x implements C21593y.m {
        public C20990x() {
        }

        @Override // com.chaoxing.mobile.resource.C21593y.m
        /* renamed from: a */
        public void mo44122a(Result result) {
            if (ResourceFragment.this.isAdded()) {
                C6518a.m23606k(ResourceFragment.this.getActivity(), result.getMessage()).m23623s();
            }
        }

        @Override // com.chaoxing.mobile.resource.C21593y.m
        public void onStart() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceFragment$y */
    public class C20991y implements CToolbar.InterfaceC8173c {
        public C20991y() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == ResourceFragment.this.f76984f.getLeftAction()) {
                ResourceFragment.this.getActivity().onBackPressed();
                return;
            }
            if (view == ResourceFragment.this.f76984f.getRightAction()) {
                ResourceFragment.this.m82773Da(view);
            } else if (view == ResourceFragment.this.f76984f.getRightAction2()) {
                if (ResourceFragment.this.m82803ha()) {
                    ResourceFragment.this.m82773Da(view);
                } else {
                    ResourceFragment.this.m82800ca();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ResourceFragment$z */
    public class ViewOnClickListenerC20992z implements View.OnClickListener {
        public ViewOnClickListenerC20992z() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ResourceFragment.this.m82827Ba();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: na */
    public final void m82833na(Resource resource) {
        m82834oa(null, resource);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ca */
    public void m82771Ca() {
        Intent intent = new Intent(getContext(), (Class<?>) WebAppViewerActivity.class);
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUseClientTool(1);
        webViewerParams.setTitle(getString(C8207R.string.subscrip_res_center));
        webViewerParams.setUrl(C21883s.m86618B7("专题市场", AccountManager.m97946E().m97969F().getFid()));
        webViewerParams.setShowCloseBtnOnForwardPage(0);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Da */
    public void m82773Da(View actionView) {
        this.f76987i.m131421s();
        String string = getString(C8207R.string.public_new_folder);
        String string2 = getString(C8207R.string.common_batch_edit);
        String string3 = getString(C8207R.string.create_folder_subject);
        ArrayList arrayList = new ArrayList();
        arrayList.add(string);
        arrayList.add(string2);
        if (!m82803ha() && !C39327a.f143039q) {
            arrayList.add(string3);
        }
        this.f76984f.m31338d(actionView, arrayList, new C20962a(string, string2, string3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ea */
    public void m82775Ea() {
        this.f77002x.clear();
        Resource resourceM85253H = C21586v.m85231G(getContext()).m85253H();
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(resourceM85253H);
        while (arrayDeque.size() != 0) {
            Resource resource = (Resource) arrayDeque.poll();
            if (resource.getSubResource() != null) {
                for (Resource resource2 : resource.getSubResource()) {
                    this.f77002x.add(resource2);
                    if (C26117w.m106852d(resource2.getCataid(), "100000017")) {
                        arrayDeque.add(resource2);
                    }
                }
            }
        }
    }

    /* renamed from: Y9 */
    private void m82796Y9() {
        LoadMoreFooter loadMoreFooter = new LoadMoreFooter(getContext());
        this.f76986h = loadMoreFooter;
        this.f76987i.m131409b(loadMoreFooter);
        this.f76987i.setLoadMoreView(this.f76986h);
        this.f76987i.setAutoLoadMore(true);
        this.f76986h.mo31679a(this.f76971C);
        this.f76987i.setLoadMoreListener(this.f76971C);
    }

    /* renamed from: Z9 */
    private void m82797Z9() {
        StiffSearchBar stiffSearchBar = new StiffSearchBar(getContext());
        this.f76985g = stiffSearchBar;
        stiffSearchBar.setOnClickListener(this.f76972D);
        this.f76987i.m131410c(this.f76985g);
        if (m82803ha()) {
            LabelHeader labelHeader = new LabelHeader(getContext());
            labelHeader.setIcon(C8207R.drawable.ic_resource_bookmark);
            labelHeader.m41456c();
            labelHeader.setLabel(getString(C8207R.string.group_unit_portal));
            labelHeader.setLabelTextColor(-16737793);
            labelHeader.setOnClickListener(new ViewOnClickListenerC20992z());
            if (!AccountManager.m97946E().m98012c0() && !C39327a.f143039q) {
                this.f76987i.m131410c(m82830ea());
            }
            this.f76987i.m131410c(m82829da());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: aa */
    public void m82798aa() {
        if (this.f77001w == null) {
            return;
        }
        AccountManager.m97946E().m98008Y0(this, new C20966c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ca */
    public void m82800ca() {
        Resource resource = new Resource();
        resource.setCataid(this.f77001w.getCataid());
        resource.setKey(this.f77001w.getKey());
        resource.setContent(this.f77001w.getContent());
        resource.setCataName(this.f77001w.getCataName());
        resource.setTopsign(this.f77001w.getTopsign());
        resource.setOwner(this.f77001w.getOwner());
        resource.setUnitId(this.f77001w.getUnitId());
        resource.setCfid(this.f77001w.getCfid());
        resource.setId(this.f77001w.getId());
        resource.setOrder(this.f77001w.getOrder());
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(11);
        sourceData.setResource(resource);
        Account account = new Account();
        account.setUid(resource.getOwner());
        if (!C26117w.m106865q(account.getUid())) {
            sourceData.setUser(account);
        }
        C13449m.m51823M(getContext(), sourceData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: fa */
    public C37627i m82801fa(String menu, int backgroundColor) {
        this.f76979K.setTextSize(C6514d.m23595d(getContext(), 16.0f));
        return new C37627i(getContext()).m154664m(backgroundColor).m154670s(menu).m154672u(-1).m154674w(16).m154677z((int) (((int) this.f76979K.measureText(menu)) + C6514d.m23592a(getContext(), 24.0f))).m154666o(-1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ga */
    public boolean m82802ga() {
        return this.f76999u == 1;
    }

    /* renamed from: ka */
    public static ResourceFragment m82807ka(Bundle args) {
        ResourceFragment resourceFragment = new ResourceFragment();
        resourceFragment.setArguments(args);
        return resourceFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: la */
    public void m82809la() {
        if (this.f76986h.m31680b()) {
            return;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f76987i.getLayoutManager();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        if (this.f76987i.getAdapter().getItemCount() - 1 <= iFindLastVisibleItemPosition - linearLayoutManager.findFirstVisibleItemPosition() || iFindLastVisibleItemPosition == -1) {
            this.f76986h.m31681c();
        } else {
            this.f76986h.m31683e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: wa */
    public void m82822wa(Resource resource) {
        if (resource != null) {
            this.f77001w = C21586v.m85231G(getContext()).m85251D(resource.getCataid(), resource.getKey());
        }
        if (this.f77001w == null) {
            this.f77001w = C21586v.m85231G(getContext()).m85253H();
        }
        m82777Fa();
        if (this.f77001w.getSubResource() == null) {
            this.f77001w.setSubResource(new ArrayList());
        }
        this.f76992n.clear();
        this.f76992n.addAll(this.f77001w.getSubResource());
        Collections.sort(this.f76992n, this.f76975G);
        this.f76991m.notifyDataSetChanged();
        if (m82803ha() || !this.f76992n.isEmpty()) {
            this.f76990l.setVisibility(8);
        } else {
            this.f76990l.setText(C8207R.string.folder_empty_tip);
            this.f76990l.setVisibility(0);
        }
    }

    /* renamed from: Aa */
    public final void m82826Aa(TalentData data) {
        Intent intent = new Intent(getContext(), (Class<?>) ContainerFragmentActivity.class);
        intent.putExtra("class", HisSubscripeDataFragment.class.getName());
        Bundle bundle = new Bundle();
        bundle.putString("name", data.getName());
        bundle.putParcelable("talentData", data);
        bundle.putString("puid", data.getPuid());
        bundle.putString("uid", data.getTid());
        intent.putExtra("data", bundle);
        startActivity(intent);
    }

    /* renamed from: Ba */
    public final void m82827Ba() {
        Intent intent = new Intent(getContext(), (Class<?>) WebAppViewerActivity.class);
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUseClientTool(1);
        webViewerParams.setTitle(getString(C8207R.string.group_unit_portal));
        webViewerParams.setUrl(C21883s.m87338y7());
        webViewerParams.setShowCloseBtnOnForwardPage(0);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: ia */
    public final void m82831ia(Resource resource, Resource folder) {
        this.f77004z.m84004d(getActivity(), resource, folder, new C20983q());
    }

    /* renamed from: qa */
    public final void m82835qa(final Resource resource) {
        Resource resource2 = new Resource();
        resource2.setCataid(resource.getCataid());
        resource2.setKey(resource.getKey());
        ArrayList arrayList = new ArrayList();
        arrayList.add(resource2);
        String key = this.f77001w.getKey();
        if (resource.getParent() != null) {
            key = resource.getParent().getKey();
        }
        C21248r.m83931b(getActivity(), key, arrayList, new C20982p(resource));
    }

    /* renamed from: ra */
    public void m82836ra(String keyword) {
        if (keyword == null) {
            keyword = "";
        }
        this.f76973E = keyword;
        if (this.f76974F) {
            return;
        }
        this.f76974F = true;
        if (C26117w.m106865q(keyword)) {
            this.f76992n.clear();
            this.f76991m.notifyDataSetChanged();
            this.f76974F = false;
        } else {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.f77002x);
            new Thread(new RunnableC20970e(arrayList)).start();
        }
    }

    /* renamed from: sa */
    public final void m82837sa(Resource resource) {
        this.f77004z.m84005e(getContext(), resource.getOwner(), resource, resource.getTopsign() == 0 ? 1 : 0, new C20981o());
    }

    /* renamed from: ua */
    public final void m82839ua(YunPan yunPan) {
        ArrayList arrayList = new ArrayList();
        TopicImage topicImage = new TopicImage();
        PreviewConfig previewConfig = new PreviewConfig();
        ImageObject imageObject = new ImageObject();
        previewConfig.setEdit(1);
        imageObject.setNeedLoadUrl(1);
        imageObject.setPreviewName(yunPan.getName());
        imageObject.setObjectId(yunPan.getObjectId());
        imageObject.setResId(yunPan.getResid());
        topicImage.setImageObject(imageObject);
        previewConfig.setShowOpt(1);
        previewConfig.setJustShowOriginImg(1);
        topicImage.setConfig(previewConfig);
        arrayList.add(topicImage);
        TopicImageViewerActivity.m60135G5(getContext(), arrayList, 0, true);
    }

    /* renamed from: xa */
    public final void m82841xa(String key) {
        Intent intent = new Intent(getContext(), (Class<?>) ResourceActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("folderKey", key);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    /* renamed from: za */
    public final void m82843za(SharedData data) {
        if (!C26117w.m106852d(data.getType() + "", "100000001")) {
            if (!C26117w.m106852d(data.getType() + "", "100000006")) {
                if (C26117w.m106852d(data.getType() + "", "100000004")) {
                    int source = data.getSource();
                    if (source == 0 || source == 2) {
                        AccountManager.m97946E().m98008Y0(this, new C20978l(data));
                        return;
                    } else {
                        if (Book.isFromShuCheng(source)) {
                            Intent intent = new Intent(getContext(), (Class<?>) OpdsBookDetailActivity.class);
                            intent.putExtra(OpdsBookDetailActivity.f98531f, data.getBookuid());
                            startActivity(intent);
                            return;
                        }
                        return;
                    }
                }
                return;
            }
        }
        Intent intent2 = new Intent(getContext(), (Class<?>) WebAppViewerActivity.class);
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUseClientTool(2);
        webViewerParams.setUrl(data.getInterfdetailurl());
        webViewerParams.setTitle(data.getTitle());
        intent2.putExtra("webViewerParams", webViewerParams);
        startActivity(intent2);
    }

    /* renamed from: Fa */
    private void m82777Fa() {
        if (m82803ha()) {
            this.f76984f.setTitle(C8207R.string.common_schoolroom);
            this.f76984f.getRightAction2().setActionIcon(this.f76984f.getIconPlus());
            this.f76984f.getRightAction().setVisibility(8);
        } else {
            this.f76984f.setTitle(((FolderInfo) this.f77001w.getContents()).getFolderName());
            this.f76984f.getRightAction().setActionIcon(this.f76984f.getIconMore());
            this.f76984f.getRightAction2().setActionIcon(C8207R.mipmap.public_ic_share_blue_24dp);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ba */
    public void m82799ba(final Resource resource) {
        C21593y.m85393s(getActivity(), resource, new C20986t());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ha */
    public boolean m82803ha() {
        if (!m82802ga()) {
            Resource resource = this.f77001w;
            if (resource == null || ((FolderInfo) resource.getContents()).getCfid() == -1) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ja */
    public void m82805ja() {
        AccountManager.m97946E().m98008Y0(this, new C20964b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: pa */
    public void m82814pa(Resource resource) {
        if (C26117w.m106852d(resource.getCataid(), "100000017")) {
            ResourceFolderEditorActivity.m82756j5(getContext(), resource.getKey());
        }
    }

    /* renamed from: Ga */
    public void m82828Ga(final C37625g menuBridge, final Resource folder) {
        int iM85249s = C21586v.m85249s(folder);
        if (iM85249s > 0) {
            CustomerDialog customerDialog = new CustomerDialog(getContext());
            customerDialog.m24858C("该文件夹有" + iM85249s + "个收藏，是否全部删除？");
            customerDialog.m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC20987u(customerDialog, menuBridge));
            customerDialog.m24869N(getString(C8207R.string.comment_ok), new DialogInterfaceOnClickListenerC20989w(menuBridge, folder));
            customerDialog.show();
            return;
        }
        if (menuBridge != null) {
            menuBridge.m154649a();
        }
        m82799ba(folder);
    }

    /* renamed from: da */
    public final View m82829da() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C8207R.layout.item_resource_adapter_header_folder, (ViewGroup) null);
        ((ImageView) viewInflate.findViewById(C8207R.id.iv_icon)).setImageResource(C8207R.drawable.ic_resource_download);
        TextView textView = (TextView) viewInflate.findViewById(C8207R.id.tv_label);
        textView.setText(C8207R.string.mine_header_download);
        textView.setTextColor(getResources().getColor(C25727R.color.public_list_title));
        viewInflate.setOnClickListener(new ViewOnClickListenerC20965b0());
        return viewInflate;
    }

    /* renamed from: ea */
    public final View m82830ea() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C8207R.layout.item_resource_adapter_header_folder, (ViewGroup) null);
        ((ImageView) viewInflate.findViewById(C8207R.id.iv_icon)).setImageResource(C25727R.drawable.ic_folder_private);
        TextView textView = (TextView) viewInflate.findViewById(C8207R.id.tv_label);
        textView.setText(C8207R.string.bookCollections_mySubjects);
        textView.setTextColor(getResources().getColor(C25727R.color.public_list_title));
        viewInflate.setOnClickListener(new ViewOnClickListenerC20963a0());
        return viewInflate;
    }

    /* renamed from: ma */
    public final void m82832ma(final Resource resource) {
        C21593y.m85389o(getContext(), resource, new C20990x());
    }

    /* renamed from: oa */
    public final void m82834oa(final C37625g menuBridge, final Resource resource) {
        if (C26117w.m106852d(resource.getCataid(), "100000017")) {
            m82828Ga(menuBridge, resource);
            return;
        }
        CustomerDialog customerDialog = new CustomerDialog(getContext());
        String string = getString(C8207R.string.something_delete_resource);
        if (C26117w.m106852d(resource.getCataid(), "100000001") && C26117w.m106852d(ResourceClassBridge.m82686e(resource.getContent()), AccountManager.m97946E().m97969F().getPuid())) {
            string = getString(C8207R.string.something_xuexitong_isdeleteclloction, "(>﹏<)");
        }
        customerDialog.m24858C(string);
        customerDialog.m24864I(getString(C8207R.string.something_xuexitong_cancle), new DialogInterfaceOnClickListenerC20984r(menuBridge));
        customerDialog.m24869N(getString(C25727R.string.delete), new DialogInterfaceOnClickListenerC20985s(menuBridge, resource));
        customerDialog.show();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        if (m82802ga()) {
            this.f76987i.m131417o(false, false);
            m82809la();
            m82775Ea();
            return;
        }
        if (m82803ha()) {
            m82777Fa();
            if (!AccountManager.m97946E().m98012c0()) {
                this.f76983e.setEnableGesture(false);
                Resource resource = this.f77001w;
                if (resource != null && resource.getSubResource() != null && !this.f77001w.getSubResource().isEmpty()) {
                    m82822wa(this.f77001w);
                } else {
                    C21586v.m85231G(getContext()).m85259N(getContext());
                }
                if (!C21586v.m85231G(getContext()).m85258M()) {
                    C21586v.m85231G(getContext()).m85283l0(getContext(), this.f76977I);
                }
                this.f76987i.m131417o(false, false);
                m82809la();
                return;
            }
            this.f76987i.m131417o(false, false);
            m82809la();
            return;
        }
        this.f76987i.m131417o(false, false);
        m82809la();
        m82822wa(this.f77001w);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        this.f76969A = (ResourceViewModel) new ViewModelProvider(this).get(ResourceViewModel.class);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f76999u = arguments.getInt("from");
            this.f77000v = arguments.getString("folderKey");
        }
        if (C26117w.m106865q(this.f77000v)) {
            this.f77001w = C21586v.m85231G(getContext()).m85253H();
        } else {
            Resource resourceM85251D = C21586v.m85231G(getContext()).m85251D("100000017", this.f77000v);
            this.f77001w = resourceM85251D;
            if (resourceM85251D == null) {
                this.f77001w = C21586v.m85231G(getContext()).m85253H();
            }
        }
        C21586v.m85231G(getContext()).m85288q(this.f76976H);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_resource, container, false);
        this.f76984f = (CToolbar) viewInflate.findViewById(C8207R.id.toolbar);
        if (m82802ga()) {
            this.f76984f.setVisibility(8);
        }
        this.f76984f.setOnActionClickListener(this.f76970B);
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) viewInflate.findViewById(C8207R.id.rv_resource);
        this.f76987i = swipeRecyclerView;
        swipeRecyclerView.addOnScrollListener(new C20977k());
        View viewFindViewById = viewInflate.findViewById(C8207R.id.loading_transparent);
        this.f76988j = viewFindViewById;
        viewFindViewById.setVisibility(8);
        View viewFindViewById2 = viewInflate.findViewById(C8207R.id.reload);
        this.f76989k = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        TextView textView = (TextView) viewInflate.findViewById(C8207R.id.tv_message);
        this.f76990l = textView;
        textView.setVisibility(8);
        this.f76987i.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f76987i.setSwipeMenuCreator(this.f76978J);
        this.f76987i.setOnItemClickListener(this.f76980L);
        this.f76987i.setOnItemMenuClickListener(this.f76981M);
        if (this.f76999u != 1) {
            m82797Z9();
        }
        m82796Y9();
        ResourceAdapter resourceAdapter = new ResourceAdapter(getContext(), this.f76992n, this.f76993o, this.f76994p, this.f76995q, this.f76996r);
        this.f76991m = resourceAdapter;
        resourceAdapter.m82613A(this.f76999u);
        this.f76991m.m82617E(this.f76982N);
        this.f76987i.setAdapter(this.f76991m);
        SwipeBackLayout swipeBackLayout = new SwipeBackLayout(getContext());
        this.f76983e = swipeBackLayout;
        swipeBackLayout.m107196u();
        this.f76983e.setOnSwipeBackListener(new C20988v());
        View viewM107188m = this.f76983e.m107188m(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewM107188m;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        C21586v.m85231G(getContext()).m85273b0(this.f76976H);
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
    public final void m82838ta() {
        AccountManager.m97946E().m98008Y0(this, new C20968d());
    }

    /* renamed from: va */
    public final void m82840va() {
        BookshelfActivity.m23811T4(getActivity(), null);
    }

    /* renamed from: ya */
    public final void m82842ya() {
        AccountManager.m97946E().m98008Y0(this, new C20967c0());
    }
}
