package com.chaoxing.mobile.group;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.group.p230ui.C15927s2;
import com.chaoxing.mobile.group.p230ui.GroupResourceAdapter;
import com.chaoxing.mobile.group.p230ui.ResourceFolderCreatorActivity;
import com.chaoxing.mobile.resource.C21081a0;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.mobile.resource.Resource;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.util.C26117w;
import com.mobeta.android.dslv.DragSortListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ResourceListEditorActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: D */
    public static final String f46701D = "operation";

    /* renamed from: E */
    public static final String f46702E = "group";

    /* renamed from: F */
    public static final String f46703F = "edit";

    /* renamed from: G */
    public static final String f46704G = "move";

    /* renamed from: H */
    public static final int f46705H = 4112;

    /* renamed from: I */
    public static final int f46706I = 4113;

    /* renamed from: J */
    public static final int f46707J = 38913;

    /* renamed from: K */
    public static final int f46708K = 38914;

    /* renamed from: L */
    public static final int f46709L = 38915;

    /* renamed from: M */
    public static final int f46710M = 38916;

    /* renamed from: N */
    public static final int f46711N = 38917;

    /* renamed from: B */
    public boolean f46713B;

    /* renamed from: a */
    public Button f46715a;

    /* renamed from: b */
    public Button f46716b;

    /* renamed from: c */
    public TextView f46717c;

    /* renamed from: d */
    public Button f46718d;

    /* renamed from: e */
    public DragSortListView f46719e;

    /* renamed from: f */
    public View f46720f;

    /* renamed from: g */
    public Button f46721g;

    /* renamed from: h */
    public Button f46722h;

    /* renamed from: i */
    public View f46723i;

    /* renamed from: j */
    public TextView f46724j;

    /* renamed from: k */
    public View f46725k;

    /* renamed from: l */
    public TextView f46726l;

    /* renamed from: m */
    public String f46727m;

    /* renamed from: n */
    public Group f46728n;

    /* renamed from: o */
    public Resource f46729o;

    /* renamed from: q */
    public GroupResourceAdapter f46731q;

    /* renamed from: s */
    public Resource f46733s;

    /* renamed from: p */
    public List<Resource> f46730p = new ArrayList();

    /* renamed from: r */
    public List<Resource> f46732r = new ArrayList();

    /* renamed from: t */
    public int f46734t = 0;

    /* renamed from: u */
    public DataLoader.OnCompleteListener f46735u = new C13605a();

    /* renamed from: v */
    public AdapterView.OnItemClickListener f46736v = new C13606b();

    /* renamed from: w */
    public GroupResourceAdapter.InterfaceC15116o f46737w = new C13607c();

    /* renamed from: x */
    public GroupResourceAdapter.InterfaceC15115n f46738x = new C13608d();

    /* renamed from: y */
    public C15927s2.b f46739y = new C13611g();

    /* renamed from: z */
    public int f46740z = -1;

    /* renamed from: A */
    public int f46712A = -1;

    /* renamed from: C */
    public DragSortListView.InterfaceC29071j f46714C = new C13612h();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ResourceListEditorActivity$a */
    public class C13605a implements DataLoader.OnCompleteListener {
        public C13605a() {
        }

        @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
        public void onCompleteInBackground(Context context, int loaderId, Result result) {
            switch (loaderId) {
                case ResourceListEditorActivity.f46707J /* 38913 */:
                    ResourceListEditorActivity.this.m52369m6(context, result);
                    if (result.getStatus() == 1) {
                        Iterator it = ((List) result.getData()).iterator();
                        while (it.hasNext()) {
                            Resource resource = (Resource) it.next();
                            if (C26117w.m106852d(resource.getCataid(), "100000001")) {
                                if (900 < ((AppInfo) resource.getContents()).getLevel()) {
                                    it.remove();
                                }
                                resource.setContents(null);
                            }
                        }
                        break;
                    }
                    break;
                case ResourceListEditorActivity.f46708K /* 38914 */:
                case 38916:
                case ResourceListEditorActivity.f46711N /* 38917 */:
                    DataParser.parseResultStatus(context, result);
                    break;
                case 38915:
                    ResourceListEditorActivity.this.m52369m6(context, result);
                    break;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ResourceListEditorActivity$b */
    public class C13606b implements AdapterView.OnItemClickListener {
        public C13606b() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (ResourceListEditorActivity.this.m52394Z5()) {
                if (!ResourceListEditorActivity.this.f46719e.m116595k0() || position >= 0) {
                    ResourceListEditorActivity.this.f46731q.m58471i(view, position);
                }
            } else if (ResourceListEditorActivity.this.m52395a6()) {
                Resource resource = (Resource) parent.getItemAtPosition(position);
                if (C26117w.m106852d("100000017", resource.getCataid())) {
                    if (ResourceListEditorActivity.this.m52385J5(resource)) {
                        ResourceListEditorActivity.this.m52398g6(resource);
                    } else {
                        C6518a.m23606k(ResourceListEditorActivity.this, "不能移动到此目录").m23623s();
                    }
                }
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ResourceListEditorActivity$c */
    public class C13607c implements GroupResourceAdapter.InterfaceC15116o {
        public C13607c() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.GroupResourceAdapter.InterfaceC15116o
        /* renamed from: a */
        public boolean mo52403a(Resource resource) {
            Iterator it = ResourceListEditorActivity.this.f46732r.iterator();
            while (it.hasNext()) {
                if (C26117w.m106852d(((Resource) it.next()).getKey(), resource.getKey())) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.chaoxing.mobile.group.p230ui.GroupResourceAdapter.InterfaceC15116o
        /* renamed from: b */
        public void mo52404b(boolean selected, Resource resource) {
            if (selected) {
                ResourceListEditorActivity.this.f46732r.add(resource);
            } else {
                Iterator it = ResourceListEditorActivity.this.f46732r.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (C26117w.m106852d(((Resource) it.next()).getKey(), resource.getKey())) {
                        it.remove();
                        break;
                    }
                }
            }
            ResourceListEditorActivity.this.m52372p6();
            ResourceListEditorActivity.this.m52401o6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ResourceListEditorActivity$d */
    public class C13608d implements GroupResourceAdapter.InterfaceC15115n {
        public C13608d() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.GroupResourceAdapter.InterfaceC15115n
        /* renamed from: r */
        public boolean mo52408r(Resource resource) {
            return ResourceListEditorActivity.this.m52386K5(resource);
        }

        @Override // com.chaoxing.mobile.group.p230ui.GroupResourceAdapter.InterfaceC15115n
        /* renamed from: s */
        public boolean mo52409s(Resource folder) {
            return ResourceListEditorActivity.this.m52385J5(folder);
        }

        @Override // com.chaoxing.mobile.group.p230ui.GroupResourceAdapter.InterfaceC15115n
        /* renamed from: q */
        public void mo52407q(Resource resource) {
            if (C26117w.m106852d(resource.getCataid(), "100000017")) {
                ResourceListEditorActivity.this.m52367k6(resource);
            }
        }

        @Override // com.chaoxing.mobile.group.p230ui.GroupResourceAdapter.InterfaceC15115n
        /* renamed from: f */
        public void mo52405f(Resource resource) {
        }

        @Override // com.chaoxing.mobile.group.p230ui.GroupResourceAdapter.InterfaceC15115n
        /* renamed from: p */
        public void mo52406p(Resource resource) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ResourceListEditorActivity$e */
    public class DialogInterfaceOnClickListenerC13609e implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC13609e() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ResourceListEditorActivity$f */
    public class DialogInterfaceOnClickListenerC13610f implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC13610f() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            ResourceListEditorActivity.this.m52388P5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ResourceListEditorActivity$g */
    public class C13611g implements C15927s2.b {
        public C13611g() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15927s2.b
        /* renamed from: a */
        public void mo52410a(Resource parentFolder, Resource newResource) {
            Resource resourceM52390T5 = ResourceListEditorActivity.this.m52390T5();
            if (C26117w.m106852d(resourceM52390T5.getId(), parentFolder.getId())) {
                resourceM52390T5.getSubResource().add(newResource);
                ResourceListEditorActivity resourceListEditorActivity = ResourceListEditorActivity.this;
                resourceListEditorActivity.m52367k6(resourceListEditorActivity.f46729o);
                return;
            }
            ArrayDeque arrayDeque = new ArrayDeque();
            arrayDeque.add(resourceM52390T5);
            while (arrayDeque.size() != 0) {
                List<Resource> subResource = ((Resource) arrayDeque.poll()).getSubResource();
                if (subResource != null) {
                    Iterator<Resource> it = subResource.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Resource next = it.next();
                            if (C26117w.m106852d(next.getCataid(), "100000017")) {
                                if (!C26117w.m106852d(next.getId(), parentFolder.getId())) {
                                    arrayDeque.add(next);
                                } else if (next.getSubResource() != null) {
                                    next.getSubResource().add(newResource);
                                    ResourceListEditorActivity resourceListEditorActivity2 = ResourceListEditorActivity.this;
                                    resourceListEditorActivity2.m52367k6(resourceListEditorActivity2.f46729o);
                                }
                            }
                        }
                    }
                }
            }
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15927s2.b
        /* renamed from: b */
        public List<Resource> mo52411b() {
            return ResourceListEditorActivity.this.f46732r;
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15927s2.b
        /* renamed from: c */
        public Resource mo52412c() {
            return ResourceListEditorActivity.this.f46733s;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ResourceListEditorActivity$h */
    public class C13612h implements DragSortListView.InterfaceC29071j {
        public C13612h() {
        }

        @Override // com.mobeta.android.dslv.DragSortListView.InterfaceC29071j
        /* renamed from: U */
        public void mo27104U(int from, int to2) {
            if (from == to2) {
                return;
            }
            Resource resource = (Resource) ResourceListEditorActivity.this.f46730p.get(from);
            Resource resource2 = (Resource) ResourceListEditorActivity.this.f46730p.get(to2);
            boolean z11 = C26117w.m106852d(resource.getCataid(), "100000017") && C21081a0.m83141a(resource).getCfid() == -1;
            if (C26117w.m106852d(resource2.getCataid(), "100000017") && C21081a0.m83141a(resource2).getCfid() == -1 && Math.abs(from - to2) == 1) {
                z11 = true;
            }
            if (z11) {
                ResourceListEditorActivity.this.f46730p.add(to2, (Resource) ResourceListEditorActivity.this.f46730p.remove(from));
                ResourceListEditorActivity.this.f46731q.notifyDataSetChanged();
                return;
            }
            if (ResourceListEditorActivity.this.f46740z == -1 || ResourceListEditorActivity.this.f46712A == -1) {
                ResourceListEditorActivity.this.f46740z = from;
                ResourceListEditorActivity.this.f46712A = to2;
            }
            ResourceListEditorActivity resourceListEditorActivity = ResourceListEditorActivity.this;
            resourceListEditorActivity.f46740z = Math.min(resourceListEditorActivity.f46740z, from);
            ResourceListEditorActivity resourceListEditorActivity2 = ResourceListEditorActivity.this;
            resourceListEditorActivity2.f46740z = Math.min(resourceListEditorActivity2.f46740z, to2);
            ResourceListEditorActivity resourceListEditorActivity3 = ResourceListEditorActivity.this;
            resourceListEditorActivity3.f46712A = Math.max(resourceListEditorActivity3.f46712A, from);
            ResourceListEditorActivity resourceListEditorActivity4 = ResourceListEditorActivity.this;
            resourceListEditorActivity4.f46712A = Math.max(resourceListEditorActivity4.f46712A, to2);
            ResourceListEditorActivity.this.f46713B = true;
            ResourceListEditorActivity.this.f46730p.add(to2, (Resource) ResourceListEditorActivity.this.f46730p.remove(from));
            ResourceListEditorActivity.this.m52372p6();
            ResourceListEditorActivity.this.f46731q.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ResourceListEditorActivity$i */
    public class C13613i implements LoaderManager.LoaderCallbacks<Result> {

        /* renamed from: a */
        public HashMap<String, String> f46749a;

        /* renamed from: b */
        public Resource f46750b;

        public C13613i() {
        }

        public C13613i(Resource resource) {
            this.f46750b = resource;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result result) {
            ResourceListEditorActivity.this.getSupportLoaderManager().destroyLoader(loader.getId());
            ResourceListEditorActivity.this.f46725k.setVisibility(8);
            switch (loader.getId()) {
                case ResourceListEditorActivity.f46707J /* 38913 */:
                    ResourceListEditorActivity.this.m52393X5(this.f46750b, result);
                    break;
                case ResourceListEditorActivity.f46708K /* 38914 */:
                    ResourceListEditorActivity.this.m52391V5(result);
                    break;
                case 38915:
                    ResourceListEditorActivity.this.m52352U5(result);
                    break;
                case 38916:
                    ResourceListEditorActivity.this.m52392W5(result, this.f46750b);
                    break;
                case ResourceListEditorActivity.f46711N /* 38917 */:
                    ResourceListEditorActivity.this.m52355Y5(result);
                    break;
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            switch (id2) {
                case ResourceListEditorActivity.f46707J /* 38913 */:
                case 38915:
                    DataLoader dataLoader = new DataLoader(ResourceListEditorActivity.this, args);
                    dataLoader.setOnCompleteListener(ResourceListEditorActivity.this.f46735u);
                    return dataLoader;
                case ResourceListEditorActivity.f46708K /* 38914 */:
                case 38916:
                case ResourceListEditorActivity.f46711N /* 38917 */:
                    args.putSerializable("fieldsMap", this.f46749a);
                    DataLoader dataLoader2 = new DataLoader(ResourceListEditorActivity.this, args);
                    dataLoader2.setOnCompleteListener(ResourceListEditorActivity.this.f46735u);
                    return dataLoader2;
                default:
                    return null;
            }
        }

        public C13613i(HashMap<String, String> fields) {
            this.f46749a = fields;
        }

        public C13613i(Resource resource, HashMap<String, String> fields) {
            this.f46750b = resource;
            this.f46749a = fields;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* renamed from: R5 */
    public final int m52389R5() {
        for (int i11 = 0; i11 < this.f46730p.size(); i11++) {
            Resource resource = this.f46730p.get(i11);
            if (C26117w.m106852d(resource.getCataid(), "100000017") && C21081a0.m83141a(resource).getCfid() == -1) {
                return i11;
            }
        }
        return 0;
    }

    /* renamed from: O5 */
    private Resource m52349O5() {
        Resource resource = new Resource();
        resource.setCfid(-1L);
        resource.setCataid("100000017");
        FolderInfo folderInfo = new FolderInfo();
        folderInfo.setFolderName(getString(C8207R.string.comment_root_folder));
        folderInfo.setCfid(-1L);
        resource.setContent(C41243d.m166798a().m107913D(folderInfo));
        return resource;
    }

    /* renamed from: b6 */
    private boolean m52358b6() {
        if (this.f46729o.getSubResource() == null || this.f46729o.getSubResource().isEmpty()) {
            return false;
        }
        for (Resource resource : this.f46729o.getSubResource()) {
            for (Resource resource2 : this.f46732r) {
                if (!C26117w.m106852d(resource.getCataid(), resource2.getCataid()) || !C26117w.m106852d(resource.getId(), resource2.getId())) {
                }
            }
            return false;
        }
        return true;
    }

    /* renamed from: c6 */
    private void m52360c6() {
        this.f46725k.setVisibility(0);
        getSupportLoaderManager().destroyLoader(38915);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", C21883s.m86625C(1, this.f46728n.getId()));
        getSupportLoaderManager().initLoader(38915, bundle, new C13613i());
    }

    private void initView() {
        Button button = (Button) findViewById(C8207R.id.btnLeft);
        this.f46715a = button;
        button.setOnClickListener(this);
        Button button2 = (Button) findViewById(C8207R.id.btnLeft2);
        this.f46716b = button2;
        button2.setOnClickListener(this);
        this.f46717c = (TextView) findViewById(C8207R.id.tvTitle);
        if (m52395a6()) {
            this.f46717c.setText(C8207R.string.sub_moveToFolder);
        } else if (m52394Z5()) {
            this.f46717c.setText(C8207R.string.common_batch_edit);
        } else {
            this.f46717c.setText(getResources().getString(C8207R.string.group_res));
        }
        Button button3 = (Button) findViewById(C8207R.id.btnRight);
        this.f46718d = button3;
        button3.setOnClickListener(this);
        DragSortListView dragSortListView = (DragSortListView) findViewById(C8207R.id.lv_resource);
        this.f46719e = dragSortListView;
        dragSortListView.setOnItemClickListener(this.f46736v);
        this.f46731q = new GroupResourceAdapter(this, this.f46730p);
        if (m52394Z5()) {
            this.f46719e.setDragEnabled(true);
            this.f46719e.setDropListener(this.f46714C);
            this.f46731q.m58476n(GroupResourceAdapter.EditMode.EDIT);
            this.f46731q.m58483u(this.f46737w);
        } else if (m52395a6()) {
            this.f46719e.setDragEnabled(false);
            this.f46731q.m58476n(GroupResourceAdapter.EditMode.MOVE);
            this.f46731q.m58482t(this.f46738x);
        }
        this.f46719e.setAdapter((ListAdapter) this.f46731q);
        View viewFindViewById = findViewById(C8207R.id.operation_toolbar);
        this.f46720f = viewFindViewById;
        Button button4 = (Button) viewFindViewById.findViewById(C8207R.id.btn_move);
        this.f46721g = button4;
        button4.setOnClickListener(this);
        Button button5 = (Button) this.f46720f.findViewById(C8207R.id.btn_delete);
        this.f46722h = button5;
        button5.setOnClickListener(this);
        this.f46723i = this.f46720f.findViewById(C8207R.id.split_line);
        this.f46724j = (TextView) findViewById(C8207R.id.tv_empty_tip);
        if (m52394Z5()) {
            this.f46724j.setText(C8207R.string.topiclist_resourcelist_no_resource);
        } else if (m52395a6()) {
            this.f46724j.setText("");
        }
        this.f46724j.setVisibility(8);
        View viewFindViewById2 = findViewById(C8207R.id.loading_transparent);
        this.f46725k = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        this.f46726l = (TextView) findViewById(C8207R.id.tvLoading);
        m52372p6();
        m52401o6();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m6 */
    public void m52369m6(Context context, Result result) {
        DataParser.parseList3(context, result, Resource.class);
    }

    /* renamed from: n6 */
    private void m52371n6() {
        if (this.f46730p.isEmpty()) {
            return;
        }
        this.f46724j.setVisibility(8);
    }

    /* renamed from: q6 */
    private void m52374q6() {
        if (this.f46729o.getSubResource() == null) {
            return;
        }
        if (m52358b6()) {
            this.f46732r.clear();
        } else {
            this.f46732r.clear();
            this.f46732r.addAll(this.f46729o.getSubResource());
        }
        this.f46731q.notifyDataSetChanged();
        m52372p6();
        m52401o6();
    }

    /* renamed from: s6 */
    private void m52376s6() {
        if (!this.f46713B || this.f46730p.size() <= 1 || this.f46730p.size() - 1 < this.f46740z || this.f46730p.size() - 1 < this.f46712A) {
            onBackPressed();
        } else {
            m52402r6();
        }
    }

    /* renamed from: I5 */
    public final void m52384I5(Resource resource) {
        int iIndexOf;
        if (this.f46740z < 0 || this.f46712A < 0 || (iIndexOf = this.f46730p.indexOf(resource)) == -1) {
            return;
        }
        int i11 = this.f46740z;
        if (iIndexOf <= i11) {
            this.f46740z = i11 - 1;
            this.f46712A--;
        } else {
            int i12 = this.f46712A;
            if (iIndexOf <= i12) {
                this.f46712A = i12 - 1;
            }
        }
        if (this.f46740z < 0) {
            this.f46740z = 0;
        }
        if (this.f46712A < 0) {
            this.f46712A = 0;
        }
    }

    /* renamed from: K5 */
    public final boolean m52386K5(Resource folder) {
        for (Resource resource : this.f46732r) {
            if (C26117w.m106852d(resource.getCataid(), "100000017") && ((FolderInfo) resource.getContents()).getCfid() == ((FolderInfo) folder.getContents()).getCfid()) {
                return false;
            }
        }
        if (folder.getSubResource() != null) {
            Iterator<Resource> it = folder.getSubResource().iterator();
            while (it.hasNext()) {
                if (C26117w.m106852d(it.next().getCataid(), "100000017")) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: L5 */
    public final void m52387L5() {
        Intent intent = new Intent(this, (Class<?>) ResourceFolderCreatorActivity.class);
        intent.putExtra("operation", ResourceFolderCreatorActivity.OperationType.CREATE);
        intent.putExtra("group", this.f46728n);
        intent.putExtra("folder", this.f46729o);
        startActivityForResult(intent, 4113);
    }

    /* renamed from: P5 */
    public final void m52388P5() {
        if (this.f46732r.isEmpty()) {
            return;
        }
        try {
            StringBuilder sb2 = new StringBuilder("");
            StringBuilder sb3 = new StringBuilder("");
            for (int i11 = 0; i11 < this.f46732r.size(); i11++) {
                Resource resource = this.f46732r.get(i11);
                if (C26117w.m106852d("100000017", resource.getCataid())) {
                    sb2.append(resource.getId() + ",");
                } else {
                    sb3.append(resource.getId() + ",");
                }
            }
            String strSubstring = sb2.length() > 0 ? sb2.substring(0, sb2.length() - 1) : "";
            String strSubstring2 = sb3.length() > 0 ? sb3.substring(0, sb3.length() - 1) : "";
            HashMap map = new HashMap();
            map.put("ownertype", "1");
            map.put("ownerId", this.f46728n.getId());
            map.put("folderIds", strSubstring);
            map.put("recIds", strSubstring2);
            map.put("type", "1");
            Bundle bundle = new Bundle();
            bundle.putString("apiUrl", C21883s.m87047f1());
            getSupportLoaderManager().destroyLoader(f46708K);
            this.f46725k.setVisibility(0);
            this.f46726l.setText(C8207R.string.resource_datamanager_delete_hint);
            getSupportLoaderManager().initLoader(f46708K, bundle, new C13613i((HashMap<String, String>) map));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: T5 */
    public final Resource m52390T5() {
        Resource parent = this.f46729o;
        while (parent.getParent() != null) {
            parent = parent.getParent();
        }
        return parent;
    }

    /* renamed from: Z5 */
    public final boolean m52394Z5() {
        return C26117w.m106852d(this.f46727m, "edit");
    }

    /* renamed from: a6 */
    public final boolean m52395a6() {
        return C26117w.m106852d(this.f46727m, "move");
    }

    /* renamed from: d6 */
    public final void m52396d6(Resource folder) {
        this.f46725k.setVisibility(0);
        getSupportLoaderManager().destroyLoader(f46707J);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", C21883s.m86725I9(1, this.f46728n.getId(), C21081a0.m83141a(folder).getCfid()));
        getSupportLoaderManager().initLoader(f46707J, bundle, new C13613i(folder));
    }

    /* renamed from: e6 */
    public final void m52397e6() {
        if (this.f46732r.isEmpty()) {
            return;
        }
        C15927s2.m61494f().m61502i(this.f46739y);
        startActivityForResult(C15927s2.m61494f().m61500g(this, this.f46728n), 4112);
    }

    /* renamed from: g6 */
    public final void m52398g6(Resource folder) {
        try {
            StringBuilder sb2 = new StringBuilder("");
            StringBuilder sb3 = new StringBuilder("");
            for (int i11 = 0; i11 < this.f46732r.size(); i11++) {
                Resource resource = this.f46732r.get(i11);
                if (C26117w.m106852d("100000017", resource.getCataid())) {
                    sb2.append(resource.getId() + ",");
                } else {
                    sb3.append(resource.getId() + ",");
                }
            }
            String strSubstring = sb2.length() > 0 ? sb2.substring(0, sb2.length() - 1) : "";
            String strSubstring2 = sb3.length() > 0 ? sb3.substring(0, sb3.length() - 1) : "";
            HashMap map = new HashMap();
            map.put("ownertype", "1");
            map.put("ownerId", this.f46728n.getId());
            if (!C26117w.m106865q(strSubstring)) {
                map.put("folderIds", strSubstring);
            }
            if (!C26117w.m106865q(strSubstring2)) {
                map.put("recIds", strSubstring2);
            }
            map.put("targetId", C21081a0.m83141a(folder).getCfid() + "");
            map.put("atTop", "0");
            String strM87086ha = C21883s.m87086ha();
            Bundle bundle = new Bundle();
            bundle.putString("apiUrl", strM87086ha);
            getSupportLoaderManager().destroyLoader(38916);
            this.f46725k.setVisibility(0);
            getSupportLoaderManager().initLoader(38916, bundle, new C13613i(folder, map));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: i6 */
    public final void m52399i6() {
        if (this.f46732r.isEmpty()) {
            return;
        }
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C(getString(C8207R.string.something_xuexitong_isdelete));
        customerDialog.m24864I(getString(C8207R.string.something_xuexitong_cancle), new DialogInterfaceOnClickListenerC13609e());
        customerDialog.m24869N(getString(C8207R.string.schedule_delete_text), new DialogInterfaceOnClickListenerC13610f());
        customerDialog.setCancelable(false);
        customerDialog.show();
    }

    /* renamed from: j6 */
    public final void m52400j6() {
        if (this.f46732r.isEmpty()) {
            return;
        }
        m52397e6();
    }

    /* renamed from: r6 */
    public final void m52402r6() {
        if (this.f46740z < 0 || this.f46712A < 0 || this.f46730p.size() < 3) {
            onBackPressed();
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("ownertype", "1");
            map.put("ownerId", this.f46728n.getId());
            JSONArray jSONArray = new JSONArray();
            for (int i11 = this.f46740z; i11 <= this.f46712A; i11++) {
                Resource resource = this.f46730p.get(i11);
                if (!C26117w.m106852d(resource.getCataid(), "100000017") || C21081a0.m83141a(resource).getCfid() != -1) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("cataid", resource.getCataid());
                    jSONObject.put("id", resource.getId());
                    jSONArray.put(jSONObject);
                }
            }
            map.put("data", jSONArray.toString());
            getSupportLoaderManager().destroyLoader(f46711N);
            this.f46725k.setVisibility(0);
            String strM86998bc = C21883s.m86998bc();
            Bundle bundle = new Bundle();
            bundle.putString("apiUrl", strM86998bc);
            getSupportLoaderManager().initLoader(f46711N, bundle, new C13613i((HashMap<String, String>) map));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: H5 */
    private void m52348H5(Resource parent, List<Resource> folderList) {
        long cfid = C21081a0.m83141a(parent).getCfid();
        ArrayList arrayList = new ArrayList();
        for (Resource resource : folderList) {
            if (resource.getCfid() == cfid) {
                resource.setParent(parent);
                arrayList.add(resource);
            }
        }
        parent.setSubResource(arrayList);
        folderList.removeAll(arrayList);
        Iterator<Resource> it = arrayList.iterator();
        while (it.hasNext()) {
            m52348H5(it.next(), folderList);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U5 */
    public void m52352U5(Result result) {
        if (result.getStatus() == 1) {
            List<Resource> list = (List) result.getData();
            if (this.f46733s.getSubResource() != null) {
                this.f46733s.getSubResource().clear();
            }
            m52348H5(this.f46733s, list);
            if (this.f46733s.getSubResource() == null) {
                this.f46733s.setSubResource(new ArrayList());
            }
            this.f46733s.getSubResource().add(0, m52349O5());
            m52367k6(this.f46733s);
            return;
        }
        C6518a.m23606k(this, result.getMessage()).m23623s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y5 */
    public void m52355Y5(Result result) {
        if (result.getStatus() == 1) {
            this.f46729o.getSubResource().clear();
            this.f46729o.getSubResource().addAll(this.f46730p);
            Intent intent = new Intent();
            intent.putExtra("topicIndex", m52389R5());
            setResult(-1, intent);
            finish();
            return;
        }
        C6518a.m23606k(this, result.getMessage()).m23623s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k6 */
    public void m52367k6(Resource folder) {
        if (folder.getSubResource() == null) {
            if (m52395a6()) {
                if (folder.getParent() == null) {
                    m52360c6();
                    return;
                }
                return;
            }
            m52396d6(folder);
            return;
        }
        this.f46729o = folder;
        String folderName = ((FolderInfo) folder.getContents()).getFolderName();
        if (C26117w.m106865q(folderName)) {
            folderName = "";
        }
        if (m52395a6()) {
            this.f46717c.setText(C8207R.string.sub_moveToFolder);
        } else if (m52394Z5()) {
            this.f46717c.setText(C8207R.string.common_batch_edit);
        } else if (C21081a0.m83141a(this.f46729o).getCfid() == -1) {
            this.f46717c.setText(getResources().getString(C8207R.string.group_res));
        } else {
            this.f46717c.setText(folderName);
        }
        this.f46730p.clear();
        if (m52395a6()) {
            for (Resource resource : folder.getSubResource()) {
                if (C26117w.m106852d(resource.getCataid(), "100000017")) {
                    this.f46730p.add(resource);
                }
            }
        } else {
            this.f46730p.addAll(folder.getSubResource());
        }
        this.f46731q.notifyDataSetChanged();
        m52372p6();
        m52371n6();
        m52401o6();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p6 */
    public void m52372p6() {
        if (m52394Z5()) {
            if (m52358b6()) {
                this.f46716b.setText(C8207R.string.grouplist_CancelAll);
            } else {
                this.f46716b.setText(C8207R.string.grouplist_SelectAll);
            }
            this.f46716b.setTextColor(Color.parseColor(WheelView.f45509w));
            this.f46716b.setVisibility(0);
            this.f46718d.setText(C8207R.string.sure);
            this.f46718d.setTextColor(Color.parseColor(WheelView.f45509w));
            if (this.f46713B) {
                this.f46718d.setVisibility(0);
                return;
            }
            return;
        }
        if (m52395a6()) {
            this.f46718d.setBackgroundResource(C8207R.drawable.note_create_folder);
            this.f46718d.setVisibility(0);
            this.f46718d.setOnClickListener(this);
        }
    }

    /* renamed from: J5 */
    public final boolean m52385J5(Resource folder) {
        long cfid = C21081a0.m83141a(folder).getCfid();
        for (Resource resource : this.f46732r) {
            if (resource.getCfid() == cfid) {
                return false;
            }
            if (C26117w.m106852d(resource.getCataid(), "100000017") && C26117w.m106852d(resource.getId(), folder.getId())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: V5 */
    public final void m52391V5(Result result) {
        if (result.getStatus() == 1) {
            C6518a.m23606k(this, getString(C8207R.string.resource_delete_success)).m23623s();
            this.f46734t = 1;
            for (Resource resource : this.f46732r) {
                Iterator<Resource> it = this.f46729o.getSubResource().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Resource next = it.next();
                    if (C26117w.m106852d(next.getId(), resource.getId())) {
                        it.remove();
                        m52384I5(next);
                        break;
                    }
                }
                Iterator<Resource> it2 = this.f46730p.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (C26117w.m106852d(it2.next().getId(), resource.getId())) {
                            it2.remove();
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
            this.f46732r.clear();
            this.f46731q.notifyDataSetChanged();
            m52372p6();
            m52401o6();
            m52371n6();
            return;
        }
        C6518a.m23606k(this, result.getMessage()).m23623s();
    }

    /* renamed from: W5 */
    public final void m52392W5(Result result, Resource folder) {
        if (result.getStatus() == 1) {
            C6518a.m23606k(this, "操作成功").m23623s();
            Intent intent = new Intent();
            intent.putExtra("folderId", folder.getId());
            intent.putExtra("folderCfid", C21081a0.m83141a(folder).getCfid());
            setResult(-1, intent);
            finish();
            return;
        }
        C6518a.m23606k(this, result.getMessage()).m23623s();
    }

    /* renamed from: X5 */
    public final void m52393X5(Resource parent, Result result) {
        if (result.getStatus() == 1) {
            List<Resource> list = (List) result.getData();
            Iterator<Resource> it = list.iterator();
            while (it.hasNext()) {
                it.next().setParent(parent);
            }
            parent.setSubResource(list);
            m52367k6(parent);
            return;
        }
        C6518a.m23606k(this, result.getMessage()).m23623s();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: o6 */
    public final void m52401o6() {
        if (m52394Z5()) {
            if (this.f46732r.isEmpty()) {
                this.f46721g.setTextColor(Color.parseColor("#999999"));
                this.f46721g.setBackgroundColor(0);
                this.f46722h.setTextColor(Color.parseColor("#999999"));
                this.f46722h.setBackgroundColor(0);
                this.f46723i.setBackgroundColor(Color.parseColor("#d9d9d9"));
            } else {
                this.f46721g.setTextColor(-1);
                this.f46721g.setBackgroundColor(Color.parseColor(WheelView.f45509w));
                this.f46722h.setTextColor(-1);
                this.f46722h.setBackgroundColor(getResources().getColor(C8207R.color.common_delete));
                this.f46723i.setBackgroundColor(-1);
            }
            this.f46720f.setVisibility(0);
            return;
        }
        this.f46720f.setVisibility(8);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Resource resource;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 4112) {
            if (resultCode == -1 && data != null) {
                String stringExtra = data.getStringExtra("folderId");
                data.getLongExtra("folderCfid", -1L);
                Resource resourceM52390T5 = m52390T5();
                ArrayDeque arrayDeque = new ArrayDeque();
                arrayDeque.add(resourceM52390T5);
                while (true) {
                    if (arrayDeque.size() == 0) {
                        break;
                    }
                    Resource resource2 = (Resource) arrayDeque.poll();
                    List<Resource> subResource = resource2.getSubResource();
                    if (subResource != null && !subResource.isEmpty()) {
                        long cfid = C21081a0.m83141a(resource2).getCfid();
                        if (C26117w.m106852d(resource2.getCataid(), this.f46729o.getCataid()) && C26117w.m106852d(resource2.getId(), this.f46729o.getId())) {
                            for (Resource resource3 : this.f46732r) {
                                if (resource3.getCfid() == cfid) {
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 < subResource.size()) {
                                            if (C26117w.m106852d(resource3.getId(), subResource.get(i11).getId())) {
                                                subResource.remove(i11);
                                                m52384I5(resource3);
                                                break;
                                            }
                                            i11++;
                                        }
                                    }
                                }
                            }
                            this.f46732r.clear();
                        } else {
                            for (Resource resource4 : subResource) {
                                if (C26117w.m106852d(resource4.getCataid(), "100000017")) {
                                    arrayDeque.add(resource4);
                                }
                            }
                        }
                    }
                }
                arrayDeque.clear();
                arrayDeque.add(resourceM52390T5);
                while (true) {
                    if (arrayDeque.size() == 0) {
                        break;
                    }
                    Resource resource5 = (Resource) arrayDeque.poll();
                    if (C26117w.m106852d(resource5.getId(), stringExtra)) {
                        resource5.setSubResource(null);
                        break;
                    }
                    List<Resource> subResource2 = resource5.getSubResource();
                    if (subResource2 != null && !subResource2.isEmpty()) {
                        for (Resource resource6 : subResource2) {
                            if (C26117w.m106852d(resource6.getCataid(), "100000017")) {
                                arrayDeque.add(resource6);
                            }
                        }
                    }
                }
                arrayDeque.clear();
                this.f46733s.setSubResource(null);
                m52367k6(this.f46729o);
                return;
            }
            return;
        }
        if (requestCode == 4113 && data != null && (resource = (Resource) data.getParcelableExtra("resourceFolder")) != null && this.f46729o.getSubResource() != null) {
            resource.setParent(this.f46729o);
            this.f46729o.getSubResource().add(resource);
            this.f46730p.add(resource);
            this.f46731q.notifyDataSetChanged();
            m52371n6();
            C15927s2.m61494f().m61495a(this.f46729o, resource);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (m52394Z5()) {
            Intent intent = new Intent();
            intent.putExtra("topicIndex", this.f46728n.getTopicIndex());
            intent.putExtra("isShow", this.f46734t);
            setResult(-1, intent);
            finish();
            return;
        }
        if (m52395a6()) {
            Resource parent = this.f46729o.getParent();
            if (parent == null) {
                finish();
                return;
            } else {
                getSupportLoaderManager().destroyLoader(38916);
                m52367k6(parent);
                return;
            }
        }
        super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.btnLeft) {
            onBackPressed();
        } else if (id2 == C8207R.id.btnLeft2) {
            m52374q6();
        } else if (id2 == C8207R.id.btnRight) {
            if (m52394Z5()) {
                m52376s6();
            } else if (m52395a6()) {
                m52387L5();
            }
        } else if (id2 == C8207R.id.btn_move) {
            m52400j6();
        } else if (id2 == C8207R.id.btn_delete) {
            m52399i6();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        this.f46733s = m52349O5();
        setContentView(C8207R.layout.activity_resource_list_editor);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f46727m = extras.getString("operation");
            this.f46728n = (Group) extras.getParcelable("group");
        }
        if (m52394Z5()) {
            this.f46729o = C15927s2.m61494f().m61497c();
        } else if (m52395a6()) {
            this.f46729o = C15927s2.m61494f().m61499e();
            this.f46732r.addAll(C15927s2.m61494f().m61498d());
        } else {
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        if (this.f46729o != null && this.f46728n != null) {
            initView();
            m52367k6(this.f46729o);
            NBSAppInstrumentation.activityCreateEndIns();
        } else {
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        C15927s2.m61494f().m61502i(null);
        this.f46739y = null;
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
}
