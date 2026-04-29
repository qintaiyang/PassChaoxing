package com.chaoxing.mobile.resource.p246ui;

import am.C0163c;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import bm.C2994b;
import ch.C3192b;
import com.android.common.utils.CommonUtils;
import com.baidu.platform.comapi.map.MapController;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.ExcellentCourse;
import com.chaoxing.library.data.DataSelector;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.attachment.model.AttResource;
import com.chaoxing.mobile.attachment.model.Region;
import com.chaoxing.mobile.clouddisk.C10365p;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.downloadspecial.p228ui.SelectSubChapterActivity;
import com.chaoxing.mobile.downloadspecial.p228ui.SelectSubChapterFragment;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.resource.C21081a0;
import com.chaoxing.mobile.resource.C21092c0;
import com.chaoxing.mobile.resource.C21234p;
import com.chaoxing.mobile.resource.C21248r;
import com.chaoxing.mobile.resource.C21267t;
import com.chaoxing.mobile.resource.C21592x;
import com.chaoxing.mobile.resource.C21593y;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.mobile.resource.ResNote;
import com.chaoxing.mobile.resource.ResNotice;
import com.chaoxing.mobile.resource.ResTopic;
import com.chaoxing.mobile.resource.ResVideo;
import com.chaoxing.mobile.resource.ResWeb;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.chaoxing.mobile.resource.YunPan;
import com.chaoxing.mobile.resource.p246ui.ResourceSelectorAdapter;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.C25727R;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.ListFooter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import ml.C37769f;
import ml.C37773j;
import org.json.JSONException;
import org.json.JSONObject;
import p065ce.C3185a;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ResourceSelectorFragment extends BaseFragment implements ResourceSelectorAdapter.InterfaceC21509e, DataLoader.OnCompleteListener {

    /* renamed from: C0 */
    public static final String f79074C0 = "selector_id";

    /* renamed from: P */
    public static final int f79075P = 63737;

    /* renamed from: P0 */
    public static final int f79076P0 = 1;

    /* renamed from: Q */
    public static final int f79077Q = 63738;

    /* renamed from: R */
    public static final int f79078R = 65504;

    /* renamed from: S */
    public static final int f79079S = 65505;

    /* renamed from: T */
    public static final int f79080T = 65507;

    /* renamed from: U */
    public static final String f79081U = "openMode";

    /* renamed from: V */
    public static final String f79082V = "resource";

    /* renamed from: V0 */
    public static final int f79083V0 = -65281;

    /* renamed from: W */
    public static final String f79084W = "supports";

    /* renamed from: W0 */
    public static final String f79085W0 = "转发";

    /* renamed from: X */
    public static final String f79086X = "supportsExpName";

    /* renamed from: X0 */
    public static final String f79087X0 = "全部收藏";

    /* renamed from: Y */
    public static final String f79088Y = "folderSelectable";

    /* renamed from: Z */
    public static final String f79089Z = "maxCount";

    /* renamed from: a0 */
    public static final String f79090a0 = "cleanMode";

    /* renamed from: b0 */
    public static final String f79091b0 = "folderCanSeclectCount";

    /* renamed from: c0 */
    public static final String f79092c0 = "folderCurrentFolderCount";

    /* renamed from: A */
    public ResourceSelectorAdapter f79093A;

    /* renamed from: G */
    public Resource f79099G;

    /* renamed from: H */
    public boolean f79100H;

    /* renamed from: I */
    public boolean f79101I;

    /* renamed from: K */
    public boolean f79103K;

    /* renamed from: N */
    public boolean f79106N;

    /* renamed from: O */
    public InterfaceC21530s f79107O;

    /* renamed from: h */
    public int f79111h;

    /* renamed from: j */
    public DataSelector<Object> f79113j;

    /* renamed from: k */
    public String f79114k;

    /* renamed from: l */
    public boolean f79115l;

    /* renamed from: n */
    public int f79117n;

    /* renamed from: o */
    public int f79118o;

    /* renamed from: p */
    public FragmentActivity f79119p;

    /* renamed from: q */
    public CToolbar f79120q;

    /* renamed from: r */
    public ListView f79121r;

    /* renamed from: s */
    public View f79122s;

    /* renamed from: t */
    public ListFooter f79123t;

    /* renamed from: u */
    public View f79124u;

    /* renamed from: v */
    public AttResource f79125v;

    /* renamed from: w */
    public Resource f79126w;

    /* renamed from: x */
    public FolderInfo f79127x;

    /* renamed from: y */
    public Resource f79128y;

    /* renamed from: e */
    public int f79108e = 20;

    /* renamed from: f */
    public final ArrayList<String> f79109f = new ArrayList<>();

    /* renamed from: g */
    public final ArrayList<String> f79110g = new ArrayList<>();

    /* renamed from: i */
    public boolean f79112i = true;

    /* renamed from: m */
    public int f79116m = -1;

    /* renamed from: z */
    public List<Resource> f79129z = new ArrayList();

    /* renamed from: B */
    public C21234p f79094B = new C21234p();

    /* renamed from: C */
    public List<Resource> f79095C = new ArrayList();

    /* renamed from: D */
    public Handler f79096D = new Handler();

    /* renamed from: E */
    public List<Resource> f79097E = new ArrayList();

    /* renamed from: F */
    public List<Resource> f79098F = new ArrayList();

    /* renamed from: J */
    public C21092c0.l f79102J = new C21524m();

    /* renamed from: L */
    public CToolbar.InterfaceC8173c f79104L = new C21525n();

    /* renamed from: M */
    public String f79105M = "";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum OPEN_MODE {
        LOCAL_PREVIEW,
        LOCAL_SELECT,
        ONLINE_PREVIEW,
        ONLINE_SELECT,
        LOCAL_SELECT_SPECIAL_CHAPTER
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.ResourceSelectorFragment$a */
    public class RunnableC21512a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$appContext;
        final /* synthetic */ List val$resourceList;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.ui.ResourceSelectorFragment$a$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ boolean val$collected;

            public a(final boolean val$collected) {
                this.val$collected = val$collected;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (!this.val$collected) {
                    ResourceSelectorFragment.this.m84901jb();
                } else {
                    C6518a.m23606k(ResourceSelectorFragment.this.f79119p, "你已全部收藏").m23623s();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public RunnableC21512a(final Context val$appContext, final List val$resourceList) {
            this.val$appContext = val$appContext;
            this.val$resourceList = val$resourceList;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                ResourceSelectorFragment.this.m22178i9().post(new a(ResourceSelectorFragment.this.m84935La(this.val$appContext, this.val$resourceList)));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.ResourceSelectorFragment$b */
    public class C21513b implements C21248r.a {

        /* renamed from: a */
        public final /* synthetic */ Context f79130a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.ui.ResourceSelectorFragment$b$a */
        public class a implements C21593y.m {
            public a() {
            }

            @Override // com.chaoxing.mobile.resource.C21593y.m
            /* renamed from: a */
            public void mo44122a(Result result) {
                if (ResourceSelectorFragment.this.isAdded()) {
                    ResourceSelectorFragment.this.f79093A.notifyDataSetChanged();
                    C6518a.m23606k(ResourceSelectorFragment.this.f79119p, result.getMessage()).m23623s();
                    ResourceSelectorFragment.this.f79124u.setVisibility(8);
                    ResourceSelectorFragment.this.f79120q.getRightAction().setEnabled(true);
                }
            }

            @Override // com.chaoxing.mobile.resource.C21593y.m
            public void onStart() {
                ResourceSelectorFragment.this.f79124u.setVisibility(0);
                ResourceSelectorFragment.this.f79120q.getRightAction().setEnabled(false);
            }
        }

        public C21513b(final Context val$appContext) {
            this.f79130a = val$appContext;
        }

        @Override // com.chaoxing.mobile.resource.C21248r.a
        /* renamed from: a */
        public void mo51407a(Resource folder) throws Resources.NotFoundException {
            C21593y.m85385k(this.f79130a, folder, ResourceSelectorFragment.this.f79128y != null ? ((FolderInfo) ResourceSelectorFragment.this.f79128y.getContents()).getFolderName() : "新建文件夹", ResourceSelectorFragment.this.f79129z, new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.ResourceSelectorFragment$c */
    public class RunnableC21514c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC21514c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C2994b c2994bM4529l = C2994b.m4529l(ResourceSelectorFragment.this.f79119p.getApplicationContext());
            C0163c c0163cM4533j = c2994bM4529l.m4533j(14, ResourceSelectorFragment.this.f79105M);
            if (c0163cM4533j != null) {
                c0163cM4533j.m920f(c0163cM4533j.m915a() + 1);
                c0163cM4533j.m923i(System.currentTimeMillis());
                c2994bM4529l.m4538p(c0163cM4533j);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            C0163c c0163c = new C0163c();
            c0163c.m920f(1);
            c0163c.m923i(System.currentTimeMillis());
            c0163c.m921g(ResourceSelectorFragment.this.f79105M);
            c0163c.m924j(14);
            c2994bM4529l.m4536n(c0163c);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.ResourceSelectorFragment$d */
    public class C21515d implements C10365p.a {

        /* renamed from: a */
        public final /* synthetic */ Resource f79133a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.ui.ResourceSelectorFragment$d$a */
        public class a implements C21593y.m {
            public a() {
            }

            @Override // com.chaoxing.mobile.resource.C21593y.m
            /* renamed from: a */
            public void mo44122a(Result result) {
                ResourceSelectorFragment.this.f79093A.notifyDataSetChanged();
                C6518a.m23606k(ResourceSelectorFragment.this.f79119p, result.getMessage()).m23623s();
            }

            @Override // com.chaoxing.mobile.resource.C21593y.m
            public void onStart() {
            }
        }

        public C21515d(final Resource val$resource) {
            this.f79133a = val$resource;
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        /* renamed from: a */
        public void mo34946a(CloudDiskFile1 chooseFolder, CloudDiskFile1 rootFolder) {
            C21593y.m85389o(ResourceSelectorFragment.this.getContext(), this.f79133a, new a());
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.ResourceSelectorFragment$e */
    public class DialogInterfaceOnClickListenerC21516e implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f79136a;

        public DialogInterfaceOnClickListenerC21516e(final CustomerDialog val$cd) {
            this.f79136a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f79136a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.ResourceSelectorFragment$f */
    public class DialogInterfaceOnClickListenerC21517f implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f79138a;

        /* renamed from: b */
        public final /* synthetic */ boolean f79139b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.ui.ResourceSelectorFragment$f$a */
        public class a implements C21593y.m {
            public a() {
            }

            @Override // com.chaoxing.mobile.resource.C21593y.m
            /* renamed from: a */
            public void mo44122a(Result result) {
                if (result.getStatus() == 1) {
                    DialogInterfaceOnClickListenerC21517f dialogInterfaceOnClickListenerC21517f = DialogInterfaceOnClickListenerC21517f.this;
                    if (dialogInterfaceOnClickListenerC21517f.f79139b) {
                        C6518a.m23606k(ResourceSelectorFragment.this.f79119p, ResourceSelectorFragment.this.getString(C8207R.string.resource_delete_success)).m23623s();
                    } else {
                        C6518a.m23606k(ResourceSelectorFragment.this.f79119p, "取消收藏成功").m23623s();
                    }
                }
                ResourceSelectorFragment.this.f79093A.notifyDataSetChanged();
            }

            @Override // com.chaoxing.mobile.resource.C21593y.m
            public void onStart() {
            }
        }

        public DialogInterfaceOnClickListenerC21517f(final Resource val$resource, final boolean val$finalDeleteTag) {
            this.f79138a = val$resource;
            this.f79139b = val$finalDeleteTag;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C21593y.m85393s(ResourceSelectorFragment.this.getContext().getApplicationContext(), this.f79138a, new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.ResourceSelectorFragment$g */
    public class RunnableC21518g implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$keyword;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.ui.ResourceSelectorFragment$g$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (ResourceSelectorFragment.this.isAdded()) {
                    ResourceSelectorFragment.this.m84893fb();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.ui.ResourceSelectorFragment$g$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ List val$results;

            public b(final List val$results) {
                this.val$results = val$results;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ResourceSelectorFragment.this.f79106N = false;
                if (ResourceSelectorFragment.this.isAdded()) {
                    ResourceSelectorFragment.this.f79129z.clear();
                    ResourceSelectorFragment.this.f79129z.addAll(this.val$results);
                    ResourceSelectorFragment.this.f79093A.notifyDataSetChanged();
                    if (!ResourceSelectorFragment.this.f79129z.isEmpty()) {
                        ResourceSelectorFragment.this.f79123t.setLoadEnable(true);
                        ResourceSelectorFragment.this.f79123t.m107019e();
                    }
                    RunnableC21518g runnableC21518g = RunnableC21518g.this;
                    if (!C26117w.m106852d(runnableC21518g.val$keyword, ResourceSelectorFragment.this.f79105M)) {
                        ResourceSelectorFragment.this.m84893fb();
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public RunnableC21518g(final String val$keyword) {
            this.val$keyword = val$keyword;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(ResourceSelectorFragment.this.f79098F);
            arrayList.addAll(ResourceSelectorFragment.this.f79097E);
            List listM84942Ta = ResourceSelectorFragment.this.m84942Ta(this.val$keyword, arrayList);
            if (listM84942Ta == null) {
                ResourceSelectorFragment.this.f79106N = false;
                ResourceSelectorFragment.this.f79096D.post(new a());
            } else {
                if (ResourceSelectorFragment.this.f79126w.getSubResource() == null) {
                    ResourceSelectorFragment.this.f79126w.setSubResource(new ArrayList());
                }
                ResourceSelectorFragment.this.f79126w.getSubResource().clear();
                for (int i11 = 0; i11 < listM84942Ta.size(); i11++) {
                    Resource resource = (Resource) listM84942Ta.get(i11);
                    for (int i12 = 0; i12 < listM84942Ta.size(); i12++) {
                        Resource resource2 = (Resource) listM84942Ta.get(i12);
                        if (i11 != i12 && Objects.equals(resource.getKey(), resource2.getKey())) {
                            listM84942Ta.remove(resource2);
                        }
                    }
                }
                Iterator it = listM84942Ta.iterator();
                while (it.hasNext()) {
                    ((Resource) it.next()).setParent(ResourceSelectorFragment.this.f79126w);
                }
                ResourceSelectorFragment.this.f79126w.getSubResource().addAll(listM84942Ta);
                ResourceSelectorFragment.this.f79096D.post(new b(listM84942Ta));
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.ResourceSelectorFragment$h */
    public class ViewOnClickListenerC21519h implements View.OnClickListener {
        public ViewOnClickListenerC21519h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            try {
                Intent intent = new Intent(ResourceSelectorFragment.this.getActivity(), (Class<?>) ResourceSelectSearcherActivity.class);
                Bundle bundle = new Bundle();
                bundle.putInt(ResourceSelectorFragment.f79081U, ResourceSelectorFragment.this.f79111h);
                bundle.putBoolean(ResourceSelectorFragment.f79088Y, ResourceSelectorFragment.this.f79112i);
                bundle.putStringArrayList(ResourceSelectorFragment.f79084W, ResourceSelectorFragment.this.f79109f);
                bundle.putStringArrayList(ResourceSelectorFragment.f79086X, ResourceSelectorFragment.this.f79110g);
                bundle.putInt("from", 1);
                bundle.putBoolean(ResourceSelectorFragment.f79090a0, ResourceSelectorFragment.this.f79115l);
                bundle.putString(ResourceSelectorFragment.f79074C0, ResourceSelectorFragment.this.f79114k);
                bundle.putInt(ResourceSelectorFragment.f79089Z, ResourceSelectorFragment.this.f79108e);
                if (ResourceSelectorFragment.this.f79116m > 0) {
                    bundle.putInt(ResourceSelectorFragment.f79091b0, ResourceSelectorFragment.this.f79116m);
                    bundle.putInt(ResourceSelectorFragment.f79092c0, ResourceSelectorFragment.this.f79117n);
                }
                Resource resource = new Resource();
                resource.setCfid(-1L);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("cfid", -1);
                jSONObject.put("folderName", ResourceSelectorFragment.this.getString(C8207R.string.common_collection));
                resource.setContent(jSONObject.toString());
                bundle.putParcelable("resource", resource);
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                arrayList.addAll(ResourceSelectorFragment.this.f79095C);
                bundle.putParcelableArrayList("selectedList", arrayList);
                intent.putExtras(bundle);
                ResourceSelectorFragment.this.startActivityForResult(intent, ResourceSelectorFragment.f79075P);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.ResourceSelectorFragment$i */
    public class C21520i implements AdapterView.OnItemClickListener {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.ui.ResourceSelectorFragment$i$a */
        public class a implements DialogInterface.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ View f79144a;

            /* renamed from: b */
            public final /* synthetic */ int f79145b;

            public a(final View val$parent, final int val$position) {
                this.f79144a = val$parent;
                this.f79145b = val$position;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
                ResourceSelectorFragment.this.f79093A.m84822j(this.f79144a, this.f79145b);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.ui.ResourceSelectorFragment$i$b */
        public class b implements DialogInterface.OnClickListener {
            public b() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        }

        public C21520i() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(final AdapterView<?> adapterView, final View parent, final int position, long l11) {
            NBSActionInstrumentation.onItemClickEnter(parent, position);
            try {
                Resource resource = (Resource) adapterView.getItemAtPosition(position);
                if (C26117w.m106852d(resource.getCataid(), "100000017")) {
                    ResourceSelectorFragment.this.m84873Sa(resource);
                } else if (ResourceSelectorFragment.this.m84939Pa() && C26117w.m106852d("100000001", resource.getCataid())) {
                    ResourceSelectorFragment.this.m84882Ya(resource);
                } else if (ResourceSelectorFragment.this.f79093A.m84821i()) {
                    if (ResourceSelectorFragment.this.f79108e == 1) {
                        CustomerDialog customerDialog = new CustomerDialog(ResourceSelectorFragment.this.getActivity());
                        customerDialog.m24879v("提示");
                        customerDialog.m24858C("确定选择该资源吗?");
                        customerDialog.m24867L(C8207R.string.f26861ok, new a(parent, position));
                        customerDialog.m24862G(C8207R.string.cancel, new b());
                        customerDialog.show();
                    } else {
                        ResourceSelectorFragment.this.f79093A.m84822j(parent, position);
                    }
                } else {
                    ResourceSelectorFragment.this.f79094B.m83857i(ResourceSelectorFragment.this.getContext(), ResourceSelectorFragment.this, resource);
                }
                C26119y.m106911a0(ResourceSelectorFragment.this.getActivity(), ResourceSelectorFragment.this.f79121r);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.ResourceSelectorFragment$j */
    public class C21521j implements ResourceSelectorAdapter.InterfaceC21510f {
        @Override // com.chaoxing.mobile.resource.p246ui.ResourceSelectorAdapter.InterfaceC21510f
        /* renamed from: d */
        public int mo84846d(int type) {
            if (type == 1) {
                return ResourceSelectorFragment.this.m84950na();
            }
            if (type != 2) {
                return -1;
            }
            return ResourceSelectorFragment.this.m84949ma();
        }

        public C21521j() {
        }

        @Override // com.chaoxing.mobile.resource.p246ui.ResourceSelectorAdapter.InterfaceC21510f
        /* renamed from: a */
        public boolean mo84843a(Resource resource) {
            return ResourceSelectorFragment.this.m84938Oa(resource);
        }

        @Override // com.chaoxing.mobile.resource.p246ui.ResourceSelectorAdapter.InterfaceC21510f
        /* renamed from: b */
        public void mo84844b(boolean selected, Resource resource) {
            if (selected) {
                ResourceSelectorFragment.this.f79095C.add(resource);
                if (ResourceSelectorFragment.this.f79116m > 0 && C26117w.m106852d(resource.getCataid(), "100000017")) {
                    ResourceSelectorFragment.m84894ga(ResourceSelectorFragment.this);
                }
                ResourceSelectorFragment.this.m84900ja(resource);
                if (ResourceSelectorFragment.this.f79108e == 1) {
                    if (ResourceSelectorFragment.this.f79118o == 1) {
                        ResourceSelectorFragment.this.m84945ab(-1);
                    } else {
                        ResourceSelectorFragment.this.m84898ib();
                    }
                }
                C21592x.m85366d().m85367a(resource);
            } else {
                Iterator it = ResourceSelectorFragment.this.f79095C.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (C26117w.m106852d(((Resource) it.next()).getKey(), resource.getKey())) {
                        it.remove();
                        if (ResourceSelectorFragment.this.f79116m > 0 && C26117w.m106852d(resource.getCataid(), "100000017")) {
                            ResourceSelectorFragment.m84896ha(ResourceSelectorFragment.this);
                        }
                    }
                }
                C21592x.m85366d().m85372g(resource);
                ResourceSelectorFragment.this.m84891eb(resource);
            }
            ResourceSelectorFragment.this.m84947cb();
            ResourceSelectorFragment.this.m84946bb();
            if (ResourceSelectorFragment.this.f79108e == 1 && ResourceSelectorFragment.this.m84937Na()) {
                ResourceSelectorFragment.this.m84898ib();
            }
        }

        @Override // com.chaoxing.mobile.resource.p246ui.ResourceSelectorAdapter.InterfaceC21510f
        /* renamed from: c */
        public int mo84845c() {
            return ResourceSelectorFragment.this.f79116m;
        }

        @Override // com.chaoxing.mobile.resource.p246ui.ResourceSelectorAdapter.InterfaceC21510f
        public int getMaxCount() {
            return ResourceSelectorFragment.this.f79108e;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.ResourceSelectorFragment$k */
    public class C21522k implements AbsListView.OnScrollListener {
        public C21522k() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
            if (ResourceSelectorFragment.this.f79123t.getStatus() == 2) {
                if (totalItemCount <= visibleItemCount) {
                    ResourceSelectorFragment.this.f79123t.setLoadEnable(false);
                } else {
                    ResourceSelectorFragment.this.f79123t.setLoadEnable(true);
                    ResourceSelectorFragment.this.f79123t.m107019e();
                }
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.ResourceSelectorFragment$l */
    public class RunnableC21523l implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$applicationContext;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.ui.ResourceSelectorFragment$l$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Resource val$rootFolder;

            public a(final Resource val$rootFolder) {
                this.val$rootFolder = val$rootFolder;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (!ResourceSelectorFragment.this.isAdded()) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                ResourceSelectorFragment.this.f79099G = this.val$rootFolder;
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public RunnableC21523l(final Context val$applicationContext) {
            this.val$applicationContext = val$applicationContext;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!ResourceSelectorFragment.this.isAdded()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            List<Resource> listM155351n = C37769f.m155342o(this.val$applicationContext).m155351n(AccountManager.m97946E().m97969F().getUid());
            if (listM155351n.isEmpty() && !ResourceSelectorFragment.this.f79101I) {
                ResourceSelectorFragment.this.f79100H = false;
                C21092c0.m83175u().m83198w(ResourceSelectorFragment.this.getActivity());
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            ResourceSelectorFragment.this.f79098F.clear();
            ResourceSelectorFragment.this.f79098F.addAll(listM155351n);
            Iterator<Resource> it = listM155351n.iterator();
            while (it.hasNext()) {
                it.next().setTag(-65281);
            }
            Resource resourceM84930Da = ResourceSelectorFragment.this.m84930Da();
            ((FolderInfo) resourceM84930Da.getContents()).setCfid(-1L);
            resourceM84930Da.setContent(C41243d.m166798a().m107913D(resourceM84930Da.getContents()));
            C21092c0.m83171i(resourceM84930Da, listM155351n);
            resourceM84930Da.setParent(ResourceSelectorFragment.this.f79099G.getParent());
            ((FolderInfo) resourceM84930Da.getContents()).setCfid(-65281L);
            resourceM84930Da.setContent(C41243d.m166798a().m107913D(resourceM84930Da.getContents()));
            ResourceSelectorFragment.this.f79096D.post(new a(resourceM84930Da));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.ResourceSelectorFragment$m */
    public class C21524m implements C21092c0.l {
        public C21524m() {
        }

        @Override // com.chaoxing.mobile.resource.C21092c0.l
        /* renamed from: b */
        public void mo82576b(String message) {
            ResourceSelectorFragment.this.f79100H = false;
        }

        @Override // com.chaoxing.mobile.resource.C21092c0.l
        public void onSuccess(String message) {
            if (ResourceSelectorFragment.this.isAdded()) {
                ResourceSelectorFragment.this.f79100H = false;
                ResourceSelectorFragment.this.f79101I = true;
                ResourceSelectorFragment.this.m84941Ra();
            }
        }

        @Override // com.chaoxing.mobile.resource.C21092c0.l
        public void onStart() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.ResourceSelectorFragment$n */
    public class C21525n implements CToolbar.InterfaceC8173c {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.ui.ResourceSelectorFragment$n$a */
        public class a implements C3185a.c {
            public a() {
            }

            @Override // p065ce.C3185a.c
            /* renamed from: a */
            public void mo5480a(String menu) {
                if (Objects.equals(menu, ResourceSelectorFragment.f79087X0)) {
                    ResourceSelectorFragment.this.m84884Za();
                }
            }
        }

        public C21525n() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (!CommonUtils.isFastClick()) {
                if (view == ResourceSelectorFragment.this.f79120q.getLeftAction()) {
                    ResourceSelectorFragment.this.m84943Va(0);
                    return;
                }
                if (view == ResourceSelectorFragment.this.f79120q.getLeftAction2()) {
                    ResourceSelectorFragment.this.m84895gb();
                    return;
                }
                if (view == ResourceSelectorFragment.this.f79120q.getRightAction()) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(ResourceSelectorFragment.f79087X0);
                    ResourceSelectorFragment.this.f79120q.m31338d(view, arrayList, new a());
                } else if (view == ResourceSelectorFragment.this.f79120q.getRightAction2()) {
                    ResourceSelectorFragment.this.m84898ib();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.ResourceSelectorFragment$o */
    public class C21526o implements Comparator<Object> {
        public C21526o() {
        }

        @Override // java.util.Comparator
        public int compare(Object o12, Object o22) {
            return ((o12 instanceof Resource) && (o22 instanceof Resource) && Objects.equals(((Resource) o12).getKey(), ((Resource) o22).getKey())) ? 0 : 1;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.ResourceSelectorFragment$p */
    public class C21527p implements Comparator<Object> {
        public C21527p() {
        }

        @Override // java.util.Comparator
        public int compare(Object o12, Object o22) {
            return ((o12 instanceof Resource) && (o22 instanceof Resource) && Objects.equals(((Resource) o12).getKey(), ((Resource) o22).getKey())) ? 0 : 1;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.ResourceSelectorFragment$q */
    public final class C21528q implements LoaderManager.LoaderCallbacks<List<Resource>> {
        public C21528q() {
        }

        public /* synthetic */ C21528q(ResourceSelectorFragment resourceSelectorFragment, ViewOnClickListenerC21519h viewOnClickListenerC21519h) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<List<Resource>> loader, List<Resource> data) {
            ResourceSelectorFragment.this.f79124u.setVisibility(8);
            ResourceSelectorFragment.this.getLoaderManager().destroyLoader(loader.getId());
            if (loader.getId() == 65507) {
                ArrayList arrayList = new ArrayList();
                Resource parent = !data.isEmpty() ? data.get(0).getParent() : null;
                if (parent == null) {
                    arrayList.addAll(data);
                } else {
                    ArrayDeque arrayDeque = new ArrayDeque();
                    arrayDeque.add(parent);
                    while (arrayDeque.size() != 0) {
                        Resource resource = (Resource) arrayDeque.poll();
                        if (resource.getSubResource() != null) {
                            for (Resource resource2 : resource.getSubResource()) {
                                if (C26117w.m106852d(resource2.getCataid(), "100000017")) {
                                    arrayDeque.add(resource2);
                                }
                                arrayList.add(resource2);
                            }
                        }
                    }
                }
                data.clear();
                ResourceSelectorFragment.this.f79097E.clear();
                ResourceSelectorFragment.this.f79097E.addAll(arrayList);
                arrayList.clear();
                ResourceSelectorFragment.this.f79103K = false;
                if (C26117w.m106865q(ResourceSelectorFragment.this.f79105M)) {
                    return;
                }
                ResourceSelectorFragment.this.m84893fb();
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<List<Resource>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 65507) {
                return new ResourceLoader(ResourceSelectorFragment.this.f79119p, args);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<List<Resource>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.ResourceSelectorFragment$r */
    public class C21529r implements LoaderManager.LoaderCallbacks<List<Resource>> {

        /* renamed from: a */
        public Resource f79156a;

        public C21529r(Resource resource) {
            this.f79156a = resource;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<List<Resource>> loader, List<Resource> data) {
            ResourceSelectorFragment.this.f79124u.setVisibility(8);
            ResourceSelectorFragment.this.getLoaderManager().destroyLoader(65504);
            ArrayList arrayList = new ArrayList();
            for (Resource resource : data) {
                boolean zM83143c = C21081a0.m83143c(resource.getCataid(), ResourceSelectorFragment.this.f79109f);
                if (ResourceSelectorFragment.this.m84937Na() && C26117w.m106852d(resource.getCataid(), "100000019") && zM83143c) {
                    zM83143c = C21081a0.m83144d(resource, ResourceSelectorFragment.this.f79110g);
                }
                if (zM83143c) {
                    resource.setParent(this.f79156a);
                    arrayList.add(resource);
                }
            }
            data.clear();
            this.f79156a.setSubResource(arrayList);
            ResourceSelectorFragment.this.f79129z.clear();
            ResourceSelectorFragment.this.f79129z.addAll(arrayList);
            if (this.f79156a.getParent() == null && (ResourceSelectorFragment.this.f79111h == OPEN_MODE.LOCAL_SELECT.ordinal() || ResourceSelectorFragment.this.f79111h == OPEN_MODE.LOCAL_SELECT_SPECIAL_CHAPTER.ordinal())) {
                ResourceSelectorFragment.this.f79129z.add(0, ResourceSelectorFragment.this.f79099G);
            }
            ResourceSelectorFragment.this.f79093A.notifyDataSetChanged();
            if (!ResourceSelectorFragment.this.f79093A.isEmpty()) {
                ResourceSelectorFragment.this.f79123t.setLoadEnable(true);
                ResourceSelectorFragment.this.f79123t.m107019e();
            }
            ResourceSelectorFragment.this.m84946bb();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<List<Resource>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 65504) {
                return new ResourceLoader(ResourceSelectorFragment.this.f79119p, args);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<List<Resource>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.ResourceSelectorFragment$s */
    public interface InterfaceC21530s {
        /* renamed from: a */
        void mo84806a(List<Resource> selectedList);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.ResourceSelectorFragment$t */
    public class C21531t implements LoaderManager.LoaderCallbacks<Result> {

        /* renamed from: a */
        public Resource f79158a;

        public C21531t(Resource resource) {
            this.f79158a = resource;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            ResourceSelectorFragment.this.getLoaderManager().destroyLoader(loader.getId());
            ResourceSelectorFragment.this.f79124u.setVisibility(8);
            if (loader.getId() == 65505) {
                ResourceSelectorFragment.this.m84934Ka(this.f79158a, data);
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            if (id2 == 65505) {
                DataLoader dataLoader = new DataLoader(ResourceSelectorFragment.this.f79119p, args);
                dataLoader.setOnCompleteListener(ResourceSelectorFragment.this);
                return dataLoader;
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* renamed from: Aa */
    public static Intent m84848Aa(Context context, int mode, boolean folderSelectable, int maxCount, List<String> supports, String selectId) {
        return m84852Ca(context, mode, folderSelectable, supports, null, maxCount, false, -1, selectId);
    }

    /* renamed from: Ba */
    public static Intent m84850Ba(Context context, int mode, boolean folderSelectable, List<String> supports, List<String> supportsExpName, int maxCount, boolean cleanMode) {
        return m84852Ca(context, mode, folderSelectable, supports, supportsExpName, maxCount, cleanMode, -1, "");
    }

    /* renamed from: Ca */
    public static Intent m84852Ca(Context context, int mode, boolean folderSelectable, List<String> supports, List<String> supportsExpName, int maxCount, boolean cleanMode, int folerCanSelectCount, String selectId) {
        try {
            C21592x.m85366d().m85374i(null);
            Intent intent = new Intent(context, (Class<?>) ResourceSelectorActivity.class);
            Bundle bundle = new Bundle();
            bundle.putInt(f79081U, mode);
            bundle.putBoolean(f79088Y, folderSelectable);
            bundle.putString(f79074C0, selectId);
            Resource resource = new Resource();
            resource.setCfid(-1L);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("cfid", -1);
            jSONObject.put("folderName", context.getString(C8207R.string.maintab_maetag));
            resource.setContent(jSONObject.toString());
            bundle.putParcelable("resource", resource);
            bundle.putInt(f79089Z, maxCount);
            bundle.putBoolean(f79090a0, cleanMode);
            bundle.putInt(f79091b0, folerCanSelectCount);
            ArrayList<String> arrayList = new ArrayList<>();
            if (supports != null) {
                arrayList.addAll(supports);
            }
            bundle.putStringArrayList(f79084W, arrayList);
            ArrayList<String> arrayList2 = new ArrayList<>();
            if (supportsExpName != null) {
                arrayList2.addAll(supportsExpName);
            }
            bundle.putStringArrayList(f79086X, arrayList2);
            intent.putExtra("args", bundle);
            return intent;
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: ra */
    public static Intent m84913ra(Context context, int mode) {
        return m84925xa(context, mode, true);
    }

    /* renamed from: sa */
    public static Intent m84915sa(Context context, int mode, int maxCount) {
        return m84927ya(context, mode, true, maxCount);
    }

    /* renamed from: ta */
    public static Intent m84917ta(Context context, int mode, int maxCount, int folerCanSelectCount) {
        return m84852Ca(context, mode, true, null, null, maxCount, false, folerCanSelectCount, "");
    }

    /* renamed from: ua */
    public static Intent m84919ua(Context context, int mode, int maxCount, List<String> supports) {
        return m84852Ca(context, mode, false, supports, null, maxCount, false, -1, "");
    }

    /* renamed from: va */
    public static Intent m84921va(Context context, int mode, int maxCount, boolean folderSelectable, int folerCanSelectCount) {
        return m84852Ca(context, mode, folderSelectable, null, null, maxCount, false, folerCanSelectCount, "");
    }

    /* renamed from: wa */
    public static Intent m84923wa(Context context, int mode, List<String> supports, int maxCount, int folerCanSelectCount) {
        return m84852Ca(context, mode, true, supports, null, maxCount, false, folerCanSelectCount, "");
    }

    /* renamed from: xa */
    public static Intent m84925xa(Context context, int mode, boolean folderSelectable) {
        return m84852Ca(context, mode, folderSelectable, null, null, 20, false, -1, "");
    }

    /* renamed from: ya */
    public static Intent m84927ya(Context context, int mode, boolean folderSelectable, int maxCount) {
        return m84852Ca(context, mode, folderSelectable, null, null, maxCount, false, -1, "");
    }

    /* renamed from: za */
    public static Intent m84929za(Context context, int mode, boolean folderSelectable, int maxCount, String selectId) {
        return m84852Ca(context, mode, folderSelectable, null, null, maxCount, false, -1, selectId);
    }

    /* renamed from: Qa */
    public final void m84940Qa() {
        this.f79103K = true;
        if (this.f79111h == OPEN_MODE.LOCAL_SELECT.ordinal() || this.f79111h == OPEN_MODE.LOCAL_SELECT_SPECIAL_CHAPTER.ordinal()) {
            this.f79124u.setVisibility(0);
            getLoaderManager().destroyLoader(65507);
            Bundle bundle = new Bundle();
            bundle.putLong("folderId", -2L);
            bundle.putBoolean(f79090a0, this.f79115l);
            bundle.putStringArrayList(f79084W, this.f79109f);
            bundle.putStringArrayList(f79086X, this.f79110g);
            getLoaderManager().initLoader(65507, bundle, new C21528q(this, null));
        }
    }

    /* renamed from: Fa */
    public static List<String> m84856Fa() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("100000001");
        arrayList.add("100000006");
        arrayList.add("100000017");
        arrayList.add("100000019");
        arrayList.add("100000018");
        arrayList.add("100000020");
        arrayList.add("100000021");
        arrayList.add("100000015");
        arrayList.add("100000028");
        arrayList.add("100000022");
        arrayList.add("100000026");
        arrayList.add("100000023");
        return arrayList;
    }

    /* renamed from: Ga */
    public static List<String> m84858Ga() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("100000001");
        arrayList.add("100000006");
        arrayList.add("100000017");
        arrayList.add("100000019");
        arrayList.add("100000018");
        arrayList.add("100000020");
        arrayList.add("100000021");
        arrayList.add("100000015");
        arrayList.add("100000022");
        return arrayList;
    }

    /* renamed from: Ha */
    public static Intent m84860Ha(Context context, AttResource attResource) {
        Intent intent = new Intent(context, (Class<?>) ResourceSelectorActivity.class);
        Bundle bundle = new Bundle();
        bundle.putInt(f79081U, OPEN_MODE.ONLINE_PREVIEW.ordinal());
        Resource resource = new Resource();
        resource.setCfid(-1L);
        resource.setContent(attResource.getContent());
        bundle.putParcelable("resource", resource);
        bundle.putParcelable("attResource", attResource);
        intent.putExtra("args", bundle);
        return intent;
    }

    /* renamed from: Ma */
    private boolean m84866Ma() {
        boolean z11;
        boolean z12;
        if (this.f79129z.isEmpty()) {
            return false;
        }
        Iterator<Resource> it = this.f79129z.iterator();
        int i11 = 0;
        do {
            z11 = true;
            if (!it.hasNext()) {
                return i11 != this.f79129z.size();
            }
            Resource next = it.next();
            Iterator<Resource> it2 = this.f79095C.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z12 = false;
                    break;
                }
                Resource next2 = it2.next();
                if (C26117w.m106852d(next2.getCataid(), next.getCataid()) && C26117w.m106852d(next2.getKey(), next.getKey())) {
                    z12 = true;
                    break;
                }
            }
            if (z12 || this.f79112i || !C26117w.m106852d(next.getCataid(), "100000017")) {
                z11 = z12;
            } else {
                i11++;
            }
        } while (z11);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Sa */
    public void m84873Sa(Resource resource) {
        this.f79124u.setVisibility(8);
        this.f79123t.setLoadEnable(false);
        this.f79128y = resource;
        if (resource.getSubResource() != null) {
            this.f79129z.clear();
            this.f79129z.addAll(resource.getSubResource());
            if (resource.getParent() == null && (this.f79111h == OPEN_MODE.LOCAL_SELECT.ordinal() || this.f79111h == OPEN_MODE.LOCAL_SELECT_SPECIAL_CHAPTER.ordinal())) {
                this.f79129z.add(0, this.f79099G);
            }
            this.f79093A.notifyDataSetChanged();
            if (!this.f79093A.isEmpty()) {
                this.f79123t.setLoadEnable(true);
                this.f79123t.m107019e();
            }
            m84946bb();
            return;
        }
        this.f79129z.clear();
        this.f79093A.notifyDataSetChanged();
        m84946bb();
        this.f79124u.setVisibility(0);
        FolderInfo folderInfoM82692k = ResourceClassBridge.m82692k(resource);
        Bundle bundle = new Bundle();
        if (this.f79111h == OPEN_MODE.LOCAL_PREVIEW.ordinal() || this.f79111h == OPEN_MODE.LOCAL_SELECT.ordinal() || this.f79111h == OPEN_MODE.LOCAL_SELECT_SPECIAL_CHAPTER.ordinal()) {
            bundle.putLong("folderId", folderInfoM82692k.getCfid());
            bundle.putBoolean(f79090a0, this.f79115l);
            bundle.putStringArrayList(f79084W, this.f79109f);
            bundle.putStringArrayList(f79086X, this.f79110g);
            getLoaderManager().initLoader(65504, bundle, new C21529r(resource));
            return;
        }
        if (this.f79111h == OPEN_MODE.ONLINE_PREVIEW.ordinal() || this.f79111h == OPEN_MODE.ONLINE_SELECT.ordinal()) {
            bundle.putString("apiUrl", C21883s.m87026da(folderInfoM82692k.getCfid()));
            getLoaderManager().initLoader(65505, bundle, new C21531t(resource));
        }
    }

    /* renamed from: Ua */
    public static ResourceSelectorFragment m84876Ua(Bundle args) {
        ResourceSelectorFragment resourceSelectorFragment = new ResourceSelectorFragment();
        resourceSelectorFragment.setArguments(args);
        return resourceSelectorFragment;
    }

    /* renamed from: Xa */
    private void m84880Xa(String menu) {
        if (C26117w.m106852d(menu, f79085W0)) {
            m84944Wa();
        } else if (C26117w.m106852d(menu, f79087X0)) {
            m84884Za();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Za */
    public void m84884Za() {
        if (this.f79129z.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f79129z);
        new Thread(new RunnableC21512a(getContext().getApplicationContext(), arrayList)).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: eb */
    public void m84891eb(Resource resource) {
        DataSelector<Object> dataSelector = this.f79113j;
        if (dataSelector != null) {
            dataSelector.m31281s(resource, new C21527p());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: fb */
    public void m84893fb() {
        if (this.f79106N) {
            return;
        }
        this.f79106N = true;
        this.f79123t.setLoadEnable(false);
        String str = this.f79105M;
        if (!C26117w.m106865q(str)) {
            new Thread(new RunnableC21518g(str)).start();
            return;
        }
        this.f79129z.clear();
        this.f79093A.notifyDataSetChanged();
        this.f79106N = false;
    }

    /* renamed from: ga */
    public static /* synthetic */ int m84894ga(ResourceSelectorFragment resourceSelectorFragment) {
        int i11 = resourceSelectorFragment.f79117n;
        resourceSelectorFragment.f79117n = i11 + 1;
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00db  */
    /* renamed from: gb */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m84895gb() {
        boolean z11;
        boolean z12;
        int size = this.f79108e;
        DataSelector<Object> dataSelector = this.f79113j;
        if (dataSelector != null && (size = dataSelector.m31277j().size()) == 0) {
            size = this.f79108e;
        }
        if (m84866Ma()) {
            for (Resource resource : this.f79129z) {
                int i11 = 0;
                while (true) {
                    if (i11 < this.f79095C.size()) {
                        Resource resource2 = this.f79095C.get(i11);
                        if (C26117w.m106852d(resource2.getCataid(), resource.getCataid()) && C26117w.m106852d(resource2.getKey(), resource.getKey())) {
                            this.f79095C.remove(i11);
                            break;
                        }
                        i11++;
                    }
                }
            }
        } else {
            ArrayList arrayList = new ArrayList();
            if (this.f79129z.size() <= size) {
                for (Resource resource3 : this.f79129z) {
                    Iterator<Resource> it = this.f79095C.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z12 = false;
                            break;
                        }
                        Resource next = it.next();
                        if (C26117w.m106852d(next.getCataid(), resource3.getCataid()) && C26117w.m106852d(next.getKey(), resource3.getKey())) {
                            z12 = true;
                            break;
                        }
                    }
                    if (!z12 && !this.f79112i && C26117w.m106852d(resource3.getCataid(), "100000017")) {
                        z12 = true;
                    }
                    if (!z12) {
                        arrayList.add(resource3);
                    }
                }
                boolean z13 = this.f79095C.size() + arrayList.size() <= size;
                if (z13) {
                    for (Resource resource4 : this.f79129z) {
                        Iterator<Resource> it2 = this.f79095C.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                z11 = false;
                                break;
                            }
                            Resource next2 = it2.next();
                            if (C26117w.m106852d(next2.getCataid(), resource4.getCataid()) && C26117w.m106852d(next2.getKey(), resource4.getKey())) {
                                z11 = true;
                                break;
                            }
                        }
                        if (!z11 && !this.f79112i && C26117w.m106852d(resource4.getCataid(), "100000017")) {
                            z11 = true;
                        }
                        if (!z11) {
                            if (this.f79095C.size() < size) {
                                this.f79095C.add(resource4);
                            }
                            if (this.f79095C.size() >= size) {
                                break;
                            }
                        }
                    }
                } else {
                    C6518a.m23606k(getActivity(), "最多只能选" + this.f79108e + "个资源哦！").m23623s();
                }
            }
        }
        m84947cb();
        m84946bb();
    }

    /* renamed from: ha */
    public static /* synthetic */ int m84896ha(ResourceSelectorFragment resourceSelectorFragment) {
        int i11 = resourceSelectorFragment.f79117n;
        resourceSelectorFragment.f79117n = i11 - 1;
        return i11;
    }

    private void initView(View view) {
        CToolbar cToolbar = (CToolbar) view.findViewById(C8207R.id.toolbar);
        this.f79120q = cToolbar;
        cToolbar.setOnActionClickListener(this.f79104L);
        if (this.f79118o == 1) {
            this.f79120q.setVisibility(8);
        }
        this.f79120q.setTitle(this.f79127x.getFolderName());
        m84946bb();
        this.f79121r = (ListView) view.findViewById(C8207R.id.lvResource);
        if ((this.f79111h == OPEN_MODE.LOCAL_SELECT.ordinal() || this.f79111h == OPEN_MODE.LOCAL_SELECT_SPECIAL_CHAPTER.ordinal()) && this.f79118o != 1) {
            View viewInflate = LayoutInflater.from(this.f79119p).inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
            this.f79122s = viewInflate;
            viewInflate.setOnClickListener(new ViewOnClickListenerC21519h());
            this.f79121r.addHeaderView(this.f79122s);
        }
        ListFooter listFooter = new ListFooter(this.f79119p);
        this.f79123t = listFooter;
        listFooter.setLoadEnable(false);
        this.f79121r.addFooterView(this.f79123t);
        this.f79121r.setOnItemClickListener(new C21520i());
        this.f79124u = view.findViewById(C8207R.id.viewLoading);
        this.f79093A = new ResourceSelectorAdapter(this.f79119p, this.f79129z);
        if (m84937Na()) {
            this.f79093A.m84814C(true);
        } else if (this.f79111h != OPEN_MODE.LOCAL_SELECT_SPECIAL_CHAPTER.ordinal()) {
            this.f79093A.m84816E(true);
        }
        this.f79093A.m84833u(new C21521j());
        this.f79093A.m84832t(this);
        this.f79121r.setAdapter((ListAdapter) this.f79093A);
        this.f79121r.setOnScrollListener(new C21522k());
        m84946bb();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ja */
    public void m84900ja(Resource resource) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(resource);
        m84903ka(arrayList);
    }

    /* renamed from: ka */
    private void m84903ka(List<Resource> selectList) {
        if (this.f79113j != null) {
            Iterator<Resource> it = selectList.iterator();
            while (it.hasNext()) {
                this.f79113j.m31270b(it.next(), new C21526o());
            }
        }
    }

    /* renamed from: la */
    private void m84905la() {
        if (C26117w.m106867s(this.f79105M)) {
            return;
        }
        new Thread(new RunnableC21514c()).start();
    }

    /* renamed from: qa */
    public static Intent m84911qa(Context context) {
        ArrayList arrayList = new ArrayList();
        arrayList.add("100000001");
        arrayList.add("100000006");
        arrayList.add("100000017");
        arrayList.add("100000019");
        arrayList.add("100000018");
        arrayList.add("100000020");
        arrayList.add("100000021");
        arrayList.add("100000015");
        arrayList.add("100000028");
        arrayList.add("100000022");
        arrayList.add("100000026");
        arrayList.add("100000023");
        return m84923wa(context, OPEN_MODE.LOCAL_SELECT_SPECIAL_CHAPTER.ordinal(), arrayList, Integer.MAX_VALUE, 20);
    }

    /* renamed from: Da */
    public final Resource m84930Da() {
        FolderInfo folderInfo = new FolderInfo();
        folderInfo.setCfid(-65281L);
        folderInfo.setFolderName(getString(C8207R.string.something_xuexitong_myownsubjects));
        Resource resource = new Resource();
        resource.setCataid("100000017");
        resource.setCfid(-1L);
        resource.setContent(C41243d.m166798a().m107913D(folderInfo));
        return resource;
    }

    /* renamed from: Ea */
    public final Resource m84931Ea(String key, String cataid) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(this.f79126w);
        while (arrayDeque.size() != 0) {
            Resource resource = (Resource) arrayDeque.poll();
            if (resource.getSubResource() != null) {
                for (Resource resource2 : resource.getSubResource()) {
                    if (C26117w.m106852d(resource2.getKey(), key) && C26117w.m106852d(resource2.getCataid(), cataid)) {
                        return resource2;
                    }
                    if (C26117w.m106852d(resource2.getCataid(), "100000017")) {
                        arrayDeque.add(resource2);
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: Ia */
    public int m84932Ia() {
        Iterator<Resource> it = this.f79095C.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            if (C26117w.m106852d(it.next().getCataid(), "100000017")) {
                i11++;
            }
        }
        return i11;
    }

    /* renamed from: Na */
    public final boolean m84937Na() {
        return this.f79111h == OPEN_MODE.LOCAL_SELECT.ordinal() || this.f79111h == OPEN_MODE.ONLINE_SELECT.ordinal() || this.f79111h == OPEN_MODE.LOCAL_SELECT_SPECIAL_CHAPTER.ordinal();
    }

    /* renamed from: Oa */
    public final boolean m84938Oa(Resource resource) {
        DataSelector<Object> dataSelector = this.f79113j;
        if (dataSelector == null) {
            Iterator<Resource> it = this.f79095C.iterator();
            while (it.hasNext()) {
                if (C26117w.m106852d(it.next().getKey(), resource.getKey())) {
                    return true;
                }
            }
            return false;
        }
        for (Object obj : dataSelector.m31277j()) {
            if ((obj instanceof Resource) && C26117w.m106852d(((Resource) obj).getKey(), resource.getKey())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: Pa */
    public final boolean m84939Pa() {
        return this.f79111h == OPEN_MODE.LOCAL_SELECT_SPECIAL_CHAPTER.ordinal();
    }

    /* renamed from: Ra */
    public final void m84941Ra() {
        if (this.f79100H || this.f79099G.getSubResource() != null) {
            return;
        }
        this.f79100H = true;
        new Thread(new RunnableC21523l(getContext().getApplicationContext())).start();
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x018a  */
    /* renamed from: Ta */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<Resource> m84942Ta(String keyword, List<Resource> resourceList) {
        String createrName;
        ArrayList arrayList = new ArrayList();
        for (Resource resource : resourceList) {
            if (!C26117w.m106852d(this.f79105M, keyword)) {
                return null;
            }
            Object objM82675A = ResourceClassBridge.m82675A(resource);
            String name = objM82675A instanceof AppInfo ? ((AppInfo) objM82675A).getName() : objM82675A instanceof Course ? ((Course) objM82675A).name : objM82675A instanceof Clazz ? ((Clazz) objM82675A).course.name : objM82675A instanceof RssChannelInfo ? ((RssChannelInfo) objM82675A).getChannel() : objM82675A instanceof ResVideo ? ((ResVideo) objM82675A).getTitle() : objM82675A instanceof ResWeb ? ((ResWeb) objM82675A).getResTitle() : objM82675A instanceof FolderInfo ? ((FolderInfo) objM82675A).getFolderName() : objM82675A instanceof Region ? ((Region) objM82675A).getName() : objM82675A instanceof ResTopic ? ((ResTopic) objM82675A).getTitle() : objM82675A instanceof ResNote ? ((ResNote) objM82675A).getTitle() : objM82675A instanceof YunPan ? ((YunPan) objM82675A).getName() : objM82675A instanceof ResNotice ? ((ResNotice) objM82675A).getTitle() : objM82675A instanceof ExcellentCourse ? ((ExcellentCourse) objM82675A).getName() : "";
            if (resource.getCataid().equals("100000001")) {
                createrName = ((AppInfo) objM82675A).getAuthor();
            } else if (resource.getCataid().equals("100000002")) {
                createrName = objM82675A instanceof Course ? ((Course) objM82675A).teacherfactor : objM82675A instanceof Clazz ? ((Clazz) objM82675A).course.teacherfactor : "";
            } else if (resource.getCataid().equals("100000011")) {
                createrName = ((RssChannelInfo) objM82675A).getVideoOwner();
            } else if (resource.getCataid().equals("100000016")) {
                createrName = ((ResVideo) objM82675A).getCreator();
            } else if (C26117w.m106852d(resource.getCataid(), "100000018")) {
                createrName = ((Region) objM82675A).getCreatorName();
            } else if (C26117w.m106852d(resource.getCataid(), "100000020")) {
                createrName = ((ResTopic) objM82675A).getCreaterName();
            } else if (C26117w.m106852d(resource.getCataid(), "100000021")) {
                createrName = ((ResNote) objM82675A).getCreaterName();
            } else if (C26117w.m106852d(resource.getCataid(), "100000019")) {
                createrName = ((YunPan) objM82675A).getAuthor();
            } else if (C26117w.m106852d(resource.getCataid(), "100000028")) {
                createrName = ((ResNotice) objM82675A).getCreaterName();
            }
            StringBuilder sb2 = new StringBuilder("");
            if (!C26117w.m106865q(name)) {
                sb2.append(name);
            }
            if (!C26117w.m106865q(createrName)) {
                sb2.append(" " + createrName);
            }
            String string = sb2.toString();
            if (C26117w.m106865q(string)) {
                if (!C26117w.m106852d(this.f79105M, keyword)) {
                    return null;
                }
            } else if (string.toUpperCase().contains(keyword.toUpperCase())) {
                arrayList.add(resource);
            }
        }
        return arrayList;
    }

    /* renamed from: Va */
    public void m84943Va(int result) {
        if (this.f79128y.getParent() == null) {
            m84945ab(result);
        } else {
            m84873Sa(this.f79128y.getParent());
        }
    }

    /* renamed from: Wa */
    public final void m84944Wa() {
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(11);
        sourceData.setResource(this.f79128y);
        Account account = new Account();
        account.setUid(this.f79128y.getOwner());
        if (!C26117w.m106865q(account.getUid())) {
            sourceData.setUser(account);
        }
        C13449m.m51823M(this.f79119p, sourceData);
    }

    /* renamed from: ab */
    public void m84945ab(int status) {
        Intent intent = new Intent();
        if (this.f79111h == OPEN_MODE.LOCAL_SELECT.ordinal() || this.f79111h == OPEN_MODE.ONLINE_SELECT.ordinal() || this.f79111h == OPEN_MODE.LOCAL_SELECT_SPECIAL_CHAPTER.ordinal()) {
            Bundle bundle = new Bundle();
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            arrayList.addAll(this.f79095C);
            Iterator<? extends Parcelable> it = arrayList.iterator();
            while (it.hasNext()) {
                Resource resource = (Resource) it.next();
                resource.setParent(null);
                resource.setSubResource(null);
            }
            bundle.putParcelableArrayList("selectedResource", arrayList);
            if (this.f79116m > 0) {
                bundle.putInt(f79092c0, this.f79117n);
            }
            intent.putExtra("data", bundle);
            if (status == -1 && !arrayList.isEmpty()) {
                m84905la();
            }
        }
        getActivity().setResult(status, intent);
        getActivity().finish();
    }

    @Override // com.chaoxing.mobile.resource.p246ui.ResourceSelectorAdapter.InterfaceC21509e
    /* renamed from: c7 */
    public boolean mo84839c7() {
        return this.f79112i;
    }

    /* renamed from: cb */
    public final void m84947cb() {
        this.f79093A.notifyDataSetChanged();
    }

    /* renamed from: hb */
    public void m84948hb(InterfaceC21530s onSelectedChangedListener) {
        this.f79107O = onSelectedChangedListener;
    }

    /* renamed from: na */
    public int m84950na() {
        if (this.f79095C.size() >= this.f79108e) {
            return 1;
        }
        int i11 = this.f79116m;
        return (i11 <= 0 || this.f79117n < i11) ? 0 : 2;
    }

    /* renamed from: oa */
    public final boolean m84951oa() {
        if (this.f79129z.isEmpty()) {
            return false;
        }
        Iterator<Resource> it = this.f79129z.iterator();
        while (it.hasNext()) {
            if (!C26117w.m106852d(it.next().getCataid(), "100000017")) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        if (this.f79118o != 1) {
            C21092c0.m83175u().m83177B(this.f79102J);
            C21592x.m85366d().m85369c();
        }
        C21592x.m85366d().m85374i(null);
        super.onDestroy();
    }

    @Override // com.chaoxing.mobile.resource.p246ui.ResourceSelectorAdapter.InterfaceC21509e
    /* renamed from: p */
    public void mo84841p(final Resource resource) {
        CustomerDialog customerDialog = new CustomerDialog(this.f79119p);
        boolean z11 = true;
        if (C26117w.m106852d(resource.getCataid(), "100000001") && ResourceClassBridge.m82686e(resource.getContent()) != null && ResourceClassBridge.m82686e(resource.getContent()).equals(AccountManager.m97946E().m97969F().getPuid())) {
            customerDialog.m24858C(getString(C8207R.string.something_xuexitong_isdeleteclloction, "(>﹏<)"));
            customerDialog.m24864I(getString(C8207R.string.something_xuexitong_cancle), new DialogInterfaceOnClickListenerC21516e(customerDialog));
            customerDialog.m24869N(getString(C8207R.string.something_xuexitong_ok), new DialogInterfaceOnClickListenerC21517f(resource, z11));
            customerDialog.show();
        }
        customerDialog.m24858C(getString(C8207R.string.something_xuexitong_isremoveclloction, "(>﹏<)"));
        z11 = false;
        customerDialog.m24864I(getString(C8207R.string.something_xuexitong_cancle), new DialogInterfaceOnClickListenerC21516e(customerDialog));
        customerDialog.m24869N(getString(C8207R.string.something_xuexitong_ok), new DialogInterfaceOnClickListenerC21517f(resource, z11));
        customerDialog.show();
    }

    /* renamed from: pa */
    public boolean m84952pa() {
        return this.f79095C.size() >= this.f79108e;
    }

    @Override // com.chaoxing.mobile.resource.p246ui.ResourceSelectorAdapter.InterfaceC21509e
    /* renamed from: v7 */
    public boolean mo84842v7() {
        return this.f79111h == OPEN_MODE.LOCAL_SELECT.ordinal();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ya */
    public void m84882Ya(Resource item) {
        m84933Ja(item);
    }

    /* renamed from: db */
    private void m84889db(Resource item) {
        Resource resourceM84931Ea = m84931Ea(item.getKey(), item.getCataid());
        if (resourceM84931Ea != null) {
            Iterator<Resource> it = resourceM84931Ea.getParent().getSubResource().iterator();
            while (it.hasNext()) {
                Resource next = it.next();
                if (C26117w.m106852d(next.getKey(), resourceM84931Ea.getKey()) && C26117w.m106852d(next.getCataid(), resourceM84931Ea.getCataid())) {
                    it.remove();
                    m84873Sa(resourceM84931Ea.getParent());
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ib */
    public void m84898ib() {
        if (m84937Na()) {
            for (Resource resource : this.f79095C) {
                resource.setParent(null);
                resource.setSubResource(null);
                resource.setContents(null);
            }
            List<Resource> listM85370e = C21592x.m85366d().m85370e();
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(listM85370e);
            C21592x.m85366d().m85373h(arrayList);
            m84903ka(arrayList);
            getActivity().finish();
            return;
        }
        m84944Wa();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: jb */
    public void m84901jb() {
        C21248r.m83930a(getActivity(), new C21513b(getContext().getApplicationContext()));
    }

    /* renamed from: Ja */
    public final void m84933Ja(Resource item) {
        String strOptString;
        String key = item.getKey();
        String content = item.getContent();
        try {
            strOptString = new JSONObject(content).optString("appname");
        } catch (JSONException e11) {
            e11.printStackTrace();
            strOptString = "";
        }
        if (C26117w.m106867s(content)) {
            strOptString = "选择章节";
        }
        String id2 = item.getId();
        String[] strArrSplit = key.split("_");
        if (strArrSplit.length > 1) {
            id2 = strArrSplit[1];
        }
        Intent intent = new Intent(this.f79119p, (Class<?>) SelectSubChapterActivity.class);
        Bundle bundle = new Bundle();
        bundle.putInt("from", 1);
        bundle.putString(C3192b.f3927f, id2);
        bundle.putString(f79074C0, this.f79114k);
        bundle.putString("title", strOptString);
        bundle.putString(MapController.ITEM_LAYER_TAG, content);
        bundle.putInt(f79089Z, this.f79108e);
        if (this.f79118o == 1) {
            bundle.putBoolean(SelectSubChapterFragment.f41698x, true);
        }
        intent.putExtras(bundle);
        C21592x.m85366d().m85368b(this.f79095C);
        getActivity().startActivityForResult(intent, f79077Q);
    }

    /* renamed from: Ka */
    public final void m84934Ka(Resource parent, Result result) {
        boolean zM83143c;
        if (result.getStatus() == 1) {
            ArrayList arrayList = (ArrayList) result.getData();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Resource resource = (Resource) it.next();
                if (m84937Na()) {
                    zM83143c = C21081a0.m83143c(resource.getCataid(), this.f79109f);
                    if (C26117w.m106852d(resource.getCataid(), "100000019") && zM83143c) {
                        zM83143c = C21081a0.m83144d(resource, this.f79110g);
                    }
                } else {
                    zM83143c = true;
                }
                if (zM83143c) {
                    resource.setParent(parent);
                    arrayList2.add(resource);
                }
            }
            arrayList.clear();
            parent.setSubResource(arrayList2);
            this.f79129z.clear();
            this.f79129z.addAll(arrayList2);
            this.f79093A.notifyDataSetChanged();
            if (!this.f79093A.isEmpty()) {
                this.f79123t.setLoadEnable(true);
                this.f79123t.m107019e();
            }
            m84946bb();
            return;
        }
        C6518a.m23606k(this.f79119p, result.getMessage()).m23623s();
    }

    /* renamed from: La */
    public boolean m84935La(Context context, List<Resource> resourceList) {
        for (Resource resource : resourceList) {
            if (!C26117w.m106852d(resource.getCataid(), "100000017") && !C37773j.m155402w(context).m155416p(AccountManager.m97946E().m97969F().getUid(), resource.getCataid(), resource.getKey())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: N8 */
    public void m84936N8(String kw2) {
        this.f79105M = kw2.trim();
        if (!this.f79103K && isAdded()) {
            m84893fb();
        }
    }

    /* renamed from: bb */
    public final void m84946bb() {
        int size;
        if (m84937Na()) {
            if (this.f79116m <= 0 && this.f79108e != 1) {
                if (m84866Ma()) {
                    this.f79120q.getLeftAction2().setActionText(getString(C25727R.string.public_cancel_select_all));
                } else {
                    this.f79120q.getLeftAction2().setActionText(getString(C25727R.string.public_select_all));
                }
                this.f79120q.getLeftAction2().setTextColor(-16737793);
            } else {
                this.f79120q.getLeftAction2().setVisibility(8);
            }
            List<Resource> listM85370e = C21592x.m85366d().m85370e();
            DataSelector<Object> dataSelector = this.f79113j;
            if (dataSelector == null) {
                size = listM85370e.size();
            } else {
                size = dataSelector.m31277j().size();
            }
            if (size < 1) {
                this.f79120q.getRightAction2().setEnabled(false);
                this.f79120q.getRightAction2().setActionText(getString(C8207R.string.sure));
                this.f79120q.getRightAction2().setTextColor(-6710887);
            } else {
                this.f79120q.getRightAction2().setEnabled(true);
                this.f79120q.getRightAction2().setActionText(getString(C8207R.string.sure) + "(" + size + ")");
                this.f79120q.getRightAction2().setTextColor(-16737793);
            }
            InterfaceC21530s interfaceC21530s = this.f79107O;
            if (interfaceC21530s != null) {
                interfaceC21530s.mo84806a(listM85370e);
            }
        } else {
            this.f79120q.getRightAction2().m31329e();
            this.f79120q.getRightAction2().setActionIcon(C25727R.drawable.group_transfer);
            if (m84951oa()) {
                this.f79120q.getRightAction().setVisibility(8);
            } else {
                this.f79120q.getRightAction().setVisibility(8);
            }
        }
        this.f79120q.setTitle(ResourceClassBridge.m82692k(this.f79128y).getFolderName());
        this.f79120q.getLeftAction2().setVisibility(8);
    }

    @Override // com.chaoxing.mobile.resource.p246ui.ResourceSelectorAdapter.InterfaceC21509e
    /* renamed from: f */
    public void mo84840f(final Resource resource) {
        C10365p.m39541a(getActivity(), new C21515d(resource));
    }

    /* renamed from: ma */
    public int m84949ma() {
        int size;
        List<Resource> listM85370e = C21592x.m85366d().m85370e();
        DataSelector<Object> dataSelector = this.f79113j;
        if (dataSelector != null) {
            size = dataSelector.m31277j().size();
        } else {
            size = listM85370e.size();
        }
        if (size >= this.f79108e) {
            return 1;
        }
        return 0;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Bundle bundleExtra;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 63737) {
            if (data != null && (bundleExtra = data.getBundleExtra("data")) != null) {
                this.f79095C.clear();
                ArrayList parcelableArrayList = bundleExtra.getParcelableArrayList("selectedResource");
                this.f79117n = bundleExtra.getInt(f79092c0, 0);
                if (parcelableArrayList != null) {
                    this.f79095C.addAll(parcelableArrayList);
                }
                m84947cb();
                m84946bb();
            }
            if (resultCode == -1) {
                m84898ib();
                return;
            }
            return;
        }
        if (requestCode == 63738) {
            if (resultCode == 0) {
                m84946bb();
                new ArrayList().addAll(C21592x.m85366d().m85370e());
                return;
            }
            if (resultCode == -1) {
                if (data != null && data.getBooleanExtra(SelectSubChapterFragment.f41698x, false)) {
                    getActivity().setResult(-1);
                    getActivity().finish();
                    return;
                }
                List<Resource> listM85370e = C21592x.m85366d().m85370e();
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(listM85370e);
                C21592x.m85366d().m85373h(arrayList);
                getActivity().finish();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f79119p = getActivity();
        this.f79099G = m84930Da();
    }

    @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
    public void onCompleteInBackground(Context context, int id2, Result result) {
        if (id2 == 65505) {
            try {
                JSONObject jSONObject = new JSONObject(result.getRawData());
                int iOptInt = jSONObject.optInt("result");
                result.setStatus(iOptInt);
                if (iOptInt == 1) {
                    result.setMessage(jSONObject.optString("msg"));
                    ArrayList arrayList = new ArrayList();
                    C21267t.m84000g(result.getRawData(), arrayList, new ArrayList());
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.addAll(arrayList);
                    arrayList.clear();
                    result.setData(arrayList2);
                    return;
                }
                result.setMessage(jSONObject.optString("errorMsg"));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_resource_selector, container, false);
        Bundle arguments = getArguments();
        this.f79111h = arguments.getInt(f79081U, OPEN_MODE.LOCAL_PREVIEW.ordinal());
        this.f79112i = arguments.getBoolean(f79088Y, true);
        String string = arguments.getString(f79074C0);
        this.f79114k = string;
        if (!C26117w.m106867s(string)) {
            this.f79113j = DataSelector.m31253m(this.f79114k, Object.class);
        }
        this.f79126w = (Resource) arguments.getParcelable("resource");
        this.f79125v = (AttResource) arguments.getParcelable("attResource");
        this.f79116m = arguments.getInt(f79091b0, -1);
        if (this.f79126w.getCataid() == null) {
            this.f79126w.setCataid("100000017");
        }
        this.f79127x = ResourceClassBridge.m82692k(this.f79126w);
        this.f79128y = this.f79126w;
        ArrayList<String> stringArrayList = arguments.getStringArrayList(f79084W);
        if (stringArrayList != null && !stringArrayList.isEmpty()) {
            this.f79109f.addAll(stringArrayList);
        } else {
            this.f79109f.addAll(m84858Ga());
        }
        ArrayList<String> stringArrayList2 = arguments.getStringArrayList(f79086X);
        if (stringArrayList2 == null) {
            stringArrayList2 = new ArrayList<>();
        }
        this.f79110g.addAll(stringArrayList2);
        int i11 = arguments.getInt("from");
        this.f79118o = i11;
        if (i11 == 1) {
            ArrayList parcelableArrayList = arguments.getParcelableArrayList("selectedList");
            this.f79117n = arguments.getInt(f79092c0, 0);
            if (parcelableArrayList != null) {
                this.f79095C.addAll(parcelableArrayList);
            }
        }
        this.f79108e = arguments.getInt(f79089Z, this.f79108e);
        this.f79115l = arguments.getBoolean(f79090a0);
        if (this.f79108e == 0) {
            this.f79108e = 20;
        }
        initView(viewInflate);
        if (this.f79111h == OPEN_MODE.LOCAL_SELECT.ordinal() || this.f79111h == OPEN_MODE.LOCAL_SELECT_SPECIAL_CHAPTER.ordinal()) {
            C21092c0.m83175u().m83181F(this.f79102J);
            m84941Ra();
        }
        if (this.f79118o == 1) {
            m84940Qa();
        } else {
            this.f79099G.setParent(this.f79126w);
            m84873Sa(this.f79126w);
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
