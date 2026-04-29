package com.chaoxing.mobile.group;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.DefaultFragmentActivity;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.p230ui.C15950y1;
import com.chaoxing.mobile.group.p230ui.ResourceFolderCreatorActivity;
import com.chaoxing.mobile.notify.p239ui.NoticeSettingsActivity;
import com.chaoxing.mobile.resource.C21081a0;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.util.C26117w;
import com.mobeta.android.dslv.DragSortListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupResourceSelectActivity extends DefaultFragmentActivity implements View.OnClickListener {

    /* renamed from: q */
    public static final String f46506q = "group";

    /* renamed from: r */
    public static final int f46507r = 4112;

    /* renamed from: s */
    public static final int f46508s = 38915;

    /* renamed from: t */
    public static final int f46509t = 38916;

    /* renamed from: a */
    public Button f46510a;

    /* renamed from: b */
    public Button f46511b;

    /* renamed from: c */
    public TextView f46512c;

    /* renamed from: d */
    public Button f46513d;

    /* renamed from: e */
    public DragSortListView f46514e;

    /* renamed from: f */
    public Group f46515f;

    /* renamed from: g */
    public Resource f46516g;

    /* renamed from: i */
    public C15950y1 f46518i;

    /* renamed from: j */
    public View f46519j;

    /* renamed from: k */
    public Resource f46520k;

    /* renamed from: l */
    public Button f46521l;

    /* renamed from: m */
    public TextView f46522m;

    /* renamed from: n */
    public Resource f46523n;

    /* renamed from: h */
    public List<Resource> f46517h = new ArrayList();

    /* renamed from: o */
    public AdapterView.OnItemClickListener f46524o = new C13532c();

    /* renamed from: p */
    public DataLoader.OnCompleteListener f46525p = new C13533d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.GroupResourceSelectActivity$a */
    public class C13530a implements C15950y1.c {
        public C13530a() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15950y1.c
        /* renamed from: q */
        public void mo52142q(Resource resource) {
            GroupResourceSelectActivity.this.m52139s5(resource);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.GroupResourceSelectActivity$b */
    public class ViewOnClickListenerC13531b implements View.OnClickListener {
        public ViewOnClickListenerC13531b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupResourceSelectActivity groupResourceSelectActivity = GroupResourceSelectActivity.this;
            groupResourceSelectActivity.m52141u5(groupResourceSelectActivity.m52135i5());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.GroupResourceSelectActivity$c */
    public class C13532c implements AdapterView.OnItemClickListener {
        public C13532c() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            GroupResourceSelectActivity.this.m52141u5(GroupResourceSelectActivity.this.f46516g.getSubResource().get(position - GroupResourceSelectActivity.this.f46514e.getHeaderViewsCount()));
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.GroupResourceSelectActivity$d */
    public class C13533d implements DataLoader.OnCompleteListener {
        public C13533d() {
        }

        @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
        public void onCompleteInBackground(Context context, int loaderId, Result result) {
            switch (loaderId) {
                case 38915:
                    GroupResourceSelectActivity.this.m52140t5(context, result);
                    break;
                case 38916:
                    DataParser.parseResultStatus(GroupResourceSelectActivity.this, result);
                    break;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.GroupResourceSelectActivity$e */
    public class C13534e implements LoaderManager.LoaderCallbacks<Result> {

        /* renamed from: a */
        public HashMap<String, String> f46530a;

        public C13534e() {
        }

        public C13534e(HashMap<String, String> fields) {
            this.f46530a = fields;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result result) {
            GroupResourceSelectActivity.this.getSupportLoaderManager().destroyLoader(loader.getId());
            GroupResourceSelectActivity.this.f46519j.setVisibility(8);
            switch (loader.getId()) {
                case 38915:
                    GroupResourceSelectActivity.this.m52136j5(result);
                    break;
                case 38916:
                    GroupResourceSelectActivity.this.m52137l5(result);
                    break;
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            switch (id2) {
                case 38915:
                    DataLoader dataLoader = new DataLoader(GroupResourceSelectActivity.this, args);
                    dataLoader.setOnCompleteListener(GroupResourceSelectActivity.this.f46525p);
                    return dataLoader;
                case 38916:
                    args.putSerializable("fieldsMap", this.f46530a);
                    DataLoader dataLoader2 = new DataLoader(GroupResourceSelectActivity.this, args);
                    dataLoader2.setOnCompleteListener(GroupResourceSelectActivity.this.f46525p);
                    return dataLoader2;
                default:
                    return null;
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* renamed from: h5 */
    private void m52132h5() {
        Intent intent = new Intent(this, (Class<?>) ResourceFolderCreatorActivity.class);
        intent.putExtra("operation", ResourceFolderCreatorActivity.OperationType.CREATE);
        intent.putExtra("group", this.f46515f);
        intent.putExtra("folder", this.f46516g);
        startActivityForResult(intent, 4112);
    }

    private void initView() {
        Button button = (Button) findViewById(C8207R.id.btnLeft);
        this.f46510a = button;
        button.setOnClickListener(this);
        Button button2 = (Button) findViewById(C8207R.id.btnLeft2);
        this.f46511b = button2;
        button2.setOnClickListener(this);
        Button button3 = (Button) findViewById(C8207R.id.btnRight);
        this.f46521l = button3;
        button3.setVisibility(0);
        this.f46521l.setBackgroundResource(C8207R.drawable.note_create_folder);
        this.f46521l.setOnClickListener(this);
        TextView textView = (TextView) findViewById(C8207R.id.tvTitle);
        this.f46512c = textView;
        textView.setText("添加到");
        this.f46519j = findViewById(C8207R.id.loading_transparent);
        Button button4 = (Button) findViewById(C8207R.id.btnRight);
        this.f46513d = button4;
        button4.setOnClickListener(this);
        this.f46514e = (DragSortListView) findViewById(C8207R.id.lv_resource);
        m52133n5();
        this.f46518i = new C15950y1(this, this.f46517h);
        this.f46514e.setOnItemClickListener(this.f46524o);
        this.f46518i.m61590e(new C13530a());
        this.f46514e.setAdapter((ListAdapter) this.f46518i);
        this.f46522m = (TextView) findViewById(C8207R.id.tvShowError);
    }

    /* renamed from: i5 */
    public final Resource m52135i5() {
        Resource resource = new Resource();
        resource.setCfid(-1L);
        resource.setCataid("100000017");
        FolderInfo folderInfo = new FolderInfo();
        folderInfo.setFolderName(getString(C8207R.string.comment_root_folder));
        folderInfo.setCfid(-1L);
        resource.setContent(C41243d.m166798a().m107913D(folderInfo));
        return resource;
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Resource resource = this.f46516g;
        if (resource == null) {
            setResult(0);
            finish();
            return;
        }
        Resource parent = resource.getParent();
        if (parent != null) {
            m52139s5(parent);
        } else {
            setResult(0);
            finish();
        }
    }

    /* renamed from: q5 */
    public final void m52138q5() {
        this.f46519j.setVisibility(0);
        getSupportLoaderManager().destroyLoader(38915);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", C21883s.m86625C(1, this.f46515f.getId()));
        getSupportLoaderManager().initLoader(38915, bundle, new C13534e());
    }

    /* renamed from: s5 */
    public final void m52139s5(Resource folder) {
        this.f46516g = folder;
        this.f46517h.clear();
        for (Resource resource : folder.getSubResource()) {
            if (C26117w.m106852d(resource.getCataid(), "100000017")) {
                this.f46517h.add(resource);
            }
        }
        this.f46518i.notifyDataSetChanged();
    }

    /* renamed from: t5 */
    public final void m52140t5(Context context, Result result) {
        DataParser.parseList3(context, result, Resource.class);
    }

    /* renamed from: u5 */
    public final void m52141u5(Resource resourceFolder) {
        if (this.f46523n == null || resourceFolder == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f46523n);
        try {
            HashMap map = new HashMap();
            map.put("ownertype", String.valueOf(1));
            map.put("ownerId", this.f46515f.getId());
            if (!C26117w.m106865q(AccountManager.m97946E().m97969F().getPuid())) {
                map.put(NoticeSettingsActivity.f70939V0, AccountManager.m97946E().m97969F().getPuid());
            }
            map.put("cfid", String.valueOf(((FolderInfo) resourceFolder.getContents()).getCfid()));
            map.put("atTop", String.valueOf(0));
            map.put("data", C41243d.m166798a().m107913D(arrayList));
            Bundle bundle = new Bundle();
            String strM87148lc = C21883s.m87148lc();
            this.f46519j.setVisibility(0);
            bundle.putString("apiUrl", strM87148lc);
            getSupportLoaderManager().destroyLoader(38916);
            getSupportLoaderManager().initLoader(38916, bundle, new C13534e(map));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: n5 */
    private void m52133n5() {
        View viewInflate = LayoutInflater.from(this).inflate(C8207R.layout.headerview_selectr_header, (ViewGroup) null);
        viewInflate.setOnClickListener(new ViewOnClickListenerC13531b());
        this.f46514e.addHeaderView(viewInflate);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: g5 */
    public final void m52134g5(Resource parent, List<Resource> folderList) {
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
            m52134g5(it.next(), folderList);
        }
    }

    /* renamed from: j5 */
    public final void m52136j5(Result result) {
        if (result.getStatus() == 1) {
            List<Resource> list = (List) result.getData();
            if (this.f46520k.getSubResource() != null) {
                this.f46520k.getSubResource().clear();
            }
            m52134g5(this.f46520k, list);
            if (this.f46520k.getSubResource() == null) {
                this.f46520k.setSubResource(new ArrayList());
            }
            m52139s5(this.f46520k);
            return;
        }
        this.f46522m.setVisibility(0);
        C6518a.m23606k(this, result.getMessage()).m23623s();
    }

    /* renamed from: l5 */
    public final void m52137l5(Result result) {
        if (result.getStatus() == 1) {
            C6518a.m23606k(this, result.getMessage()).m23623s();
            setResult(-1);
            finish();
            return;
        }
        C6518a.m23606k(this, result.getMessage()).m23623s();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Resource resource;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 4112 && resultCode == -1 && data != null && (resource = (Resource) data.getParcelableExtra("resourceFolder")) != null) {
            resource.setParent(this.f46516g);
            this.f46516g.getSubResource().add(resource);
            this.f46517h.add(resource);
            this.f46518i.notifyDataSetChanged();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.btnLeft) {
            onBackPressed();
        } else if (id2 != C8207R.id.btnLeft2 && id2 == C8207R.id.btnRight) {
            m52132h5();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_group_resource_select);
        Bundle extras = getIntent().getExtras();
        this.f46520k = m52135i5();
        if (extras == null) {
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        this.f46515f = (Group) extras.getParcelable("group");
        this.f46523n = (Resource) extras.getParcelable("resource");
        if (this.f46515f == null) {
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        initView();
        m52138q5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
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

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
