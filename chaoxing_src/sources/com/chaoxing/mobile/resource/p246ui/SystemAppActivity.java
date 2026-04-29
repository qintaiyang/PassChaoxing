package com.chaoxing.mobile.resource.p246ui;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.alibaba.android.arouter.launcher.C3731a;
import com.chaoxing.bookshelf.BookshelfActivity;
import com.chaoxing.core.DefaultFragmentActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.bookmark.BookmarkListFragment;
import com.chaoxing.mobile.clouddisk.bean.CloudParams;
import com.chaoxing.mobile.resource.ResCourseFragment;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.chaoxing.mobile.resource.p246ui.C21585y;
import com.chaoxing.router.clouddisk.services.ICloudDiskService;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.SwipeListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ml.C37770g;
import org.json.JSONException;
import org.json.JSONObject;
import p740le.C37442g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class SystemAppActivity extends DefaultFragmentActivity implements View.OnClickListener, C21585y.b, AdapterView.OnItemClickListener, DataLoader.OnLoadingListener {

    /* renamed from: h */
    public static final int f79238h = 60960;

    /* renamed from: i */
    public static final int f79239i = 65313;

    /* renamed from: j */
    public static final String f79240j = "com.chaoxing.mobile.resource.ui.SystemAppEditActivity";

    /* renamed from: k */
    public static final int f79241k = 65535;

    /* renamed from: l */
    public static final int f79242l = 65534;

    /* renamed from: m */
    public static final int f79243m = 65533;

    /* renamed from: n */
    public static final int f79244n = 65532;

    /* renamed from: a */
    public Button f79245a;

    /* renamed from: b */
    public TextView f79246b;

    /* renamed from: c */
    public SwipeListView f79247c;

    /* renamed from: d */
    public C37770g f79248d;

    /* renamed from: e */
    public List<Resource> f79249e = new ArrayList();

    /* renamed from: f */
    public C21585y f79250f;

    /* renamed from: g */
    public C21556b f79251g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.SystemAppActivity$a */
    public class RunnableC21555a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Resource val$resource;

        public RunnableC21555a(final Resource val$resource) {
            this.val$resource = val$resource;
        }

        @Override // java.lang.Runnable
        public void run() throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            SystemAppActivity.this.f79248d.m155365p(this.val$resource);
            Intent intent = new Intent();
            intent.setAction(SystemAppActivity.f79240j);
            LocalBroadcastManager.getInstance(SystemAppActivity.this).sendBroadcast(intent);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.SystemAppActivity$b */
    public class C21556b extends BroadcastReceiver {
        public C21556b() {
        }

        public /* synthetic */ C21556b(SystemAppActivity systemAppActivity, RunnableC21555a runnableC21555a) {
            this();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (C26117w.m106852d(SystemAppActivity.f79240j, intent.getAction())) {
                SystemAppActivity.this.m85031W4();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.SystemAppActivity$c */
    public class C21557c implements LoaderManager.LoaderCallbacks<Result> {
        public C21557c() {
        }

        public /* synthetic */ C21557c(SystemAppActivity systemAppActivity, RunnableC21555a runnableC21555a) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result result) {
            SystemAppActivity.this.getSupportLoaderManager().destroyLoader(loader.getId());
            SystemAppActivity.this.m85032X4(result);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            DataLoader dataLoader = new DataLoader(SystemAppActivity.this, args);
            dataLoader.setOnLoadingListener(SystemAppActivity.this);
            return dataLoader;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* renamed from: l5 */
    public final void m85043l5() {
        BookshelfActivity.m23811T4(this, null);
    }

    private void initView() {
        TextView textView = (TextView) findViewById(C8207R.id.tvTitle);
        this.f79246b = textView;
        textView.setText(getResources().getString(C8207R.string.system_app));
        Button button = (Button) findViewById(C8207R.id.btnLeft);
        this.f79245a = button;
        button.setOnClickListener(this);
        SwipeListView swipeListView = (SwipeListView) findViewById(C8207R.id.listView);
        this.f79247c = swipeListView;
        swipeListView.m107073x(false);
        this.f79247c.m107217F(SwipeListView.f100641V0);
        this.f79247c.setOnItemClickListener(this);
        C21585y c21585y = new C21585y(this, this.f79249e);
        this.f79250f = c21585y;
        c21585y.m85222b(this);
        this.f79247c.setAdapter((BaseAdapter) this.f79250f);
    }

    /* renamed from: a5 */
    public final Resource m85033a5() {
        Resource resource = new Resource();
        try {
            resource.setCfid(0L);
            resource.setOwner(AccountManager.m97946E().m97969F().getUid());
            resource.setCataid("100000009");
            resource.setCataName(getString(C8207R.string.app));
            resource.setKey(String.valueOf(65535));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("appid", getString(C8207R.string.site_id_res_book_mark));
            jSONObject.put("cataid", "100000009");
            jSONObject.put("appname", getString(C8207R.string.bookCollections_Bookmarks));
            jSONObject.put("isWebapp", 0);
            resource.setContent(jSONObject.toString());
            return resource;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return resource;
        }
    }

    /* renamed from: b5 */
    public final Resource m85034b5() {
        Resource resource = new Resource();
        try {
            resource.setCfid(0L);
            resource.setOwner(AccountManager.m97946E().m97969F().getUid());
            resource.setCataid("100000009");
            resource.setCataName(getString(C8207R.string.app));
            resource.setKey(String.valueOf(65533));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("appid", getString(C8207R.string.site_id_res_cloud));
            jSONObject.put("cataid", "100000009");
            jSONObject.put("appname", getString(C8207R.string.bookCollections_PCSyncCloudDrive));
            jSONObject.put("isWebapp", 0);
            resource.setContent(jSONObject.toString());
            return resource;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return resource;
        }
    }

    /* renamed from: c5 */
    public final Resource m85035c5() {
        Resource resource = new Resource();
        try {
            resource.setCfid(0L);
            resource.setOwner(AccountManager.m97946E().m97969F().getUid());
            resource.setCataid("100000009");
            resource.setCataName(getString(C8207R.string.app));
            resource.setKey(String.valueOf(f79242l));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("appid", getString(C8207R.string.site_id_res_course));
            jSONObject.put("cataid", "100000009");
            jSONObject.put("appname", getString(C8207R.string.bookCollections_myCourse));
            jSONObject.put("isWebapp", 0);
            resource.setContent(jSONObject.toString());
            return resource;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return resource;
        }
    }

    /* renamed from: e5 */
    public final Resource m85036e5() {
        Resource resource = new Resource();
        try {
            resource.setCfid(0L);
            resource.setOwner(AccountManager.m97946E().m97969F().getUid());
            resource.setCataid("100000009");
            resource.setCataName(getString(C8207R.string.app));
            resource.setKey(String.valueOf(f79244n));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("appid", getString(C8207R.string.site_id_res_down));
            jSONObject.put("cataid", "100000009");
            jSONObject.put("appname", getString(C8207R.string.downloadcenter_title));
            jSONObject.put("isWebapp", 0);
            resource.setContent(jSONObject.toString());
            return resource;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return resource;
        }
    }

    /* renamed from: f5 */
    public final List<Resource> m85037f5() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(m85033a5());
        arrayList.add(m85035c5());
        arrayList.add(m85034b5());
        arrayList.add(m85036e5());
        return arrayList;
    }

    /* renamed from: g5 */
    public final void m85038g5(Resource resource) {
        Intent intent = new Intent(this, (Class<?>) SystemAppEditActivity.class);
        intent.putExtra("resource", resource);
        startActivityForResult(intent, 65313);
    }

    /* renamed from: h5 */
    public final void m85039h5() {
        startFragment(new Intent(this, (Class<?>) BookmarkListFragment.class));
    }

    /* renamed from: i5 */
    public final void m85040i5() {
        CloudParams cloudParams = new CloudParams();
        cloudParams.setFolderEnable(1);
        cloudParams.setTitleClickAble(0);
        cloudParams.setCloudType(0);
        ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39759b(this, cloudParams);
    }

    /* renamed from: j5 */
    public final void m85041j5() {
        Intent intent = new Intent(this, (Class<?>) ResCourseFragment.class);
        Bundle bundle = new Bundle();
        bundle.putInt("toolBar", 1);
        bundle.putInt("mode", 26928);
        intent.putExtras(bundle);
        C37442g.m153804b(this, intent);
    }

    @Override // com.chaoxing.mobile.resource.p246ui.C21585y.b
    /* renamed from: k */
    public void mo85042k(Resource resource) {
        this.f79247c.m107220N();
        m85038g5(resource);
    }

    /* renamed from: n5 */
    public final void m85044n5() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(MyAndFriendsSubDataFragment.f78750K1);
        this.f79251g = new C21556b(this, null);
        LocalBroadcastManager.getInstance(this).registerReceiver(this.f79251g, intentFilter);
    }

    @Override // com.fanzhou.loader.support.DataLoader.OnLoadingListener
    public void onLoadingInBackground(DataLoader loader, Result result) throws InterruptedException {
        List<Resource> listM155362k = this.f79248d.m155362k(AccountManager.m97946E().m97969F().getUid());
        if (listM155362k.isEmpty()) {
            this.f79248d.m155359h(m85037f5());
            listM155362k = this.f79248d.m155362k(AccountManager.m97946E().m97969F().getUid());
        } else {
            Iterator<Resource> it = listM155362k.iterator();
            while (it.hasNext()) {
                if (it.next().getCfid() != 0) {
                    it.remove();
                }
            }
        }
        result.setData(listM155362k);
        result.setStatus(1);
    }

    /* renamed from: W4 */
    public final void m85031W4() {
        getSupportLoaderManager().destroyLoader(f79238h);
        getSupportLoaderManager().initLoader(f79238h, null, new C21557c(this, null));
    }

    /* renamed from: X4 */
    public final void m85032X4(Result result) {
        if (result.getStatus() == 1) {
            List list = (List) result.getData();
            this.f79249e.clear();
            this.f79249e.addAll(list);
            this.f79250f.notifyDataSetChanged();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 65313 && resultCode == -1 && data != null) {
            Resource resource = (Resource) data.getBundleExtra("data").getParcelable("resource");
            new Thread(new RunnableC21555a(resource)).start();
            if (resource.getCfid() == -1) {
                Iterator<Resource> it = this.f79249e.iterator();
                while (it.hasNext()) {
                    if (C26117w.m106852d(resource.getKey(), it.next().getKey())) {
                        it.remove();
                    }
                }
                this.f79250f.notifyDataSetChanged();
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.btnLeft) {
            finish();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_system_app);
        this.f79248d = C37770g.m155356m(this);
        m85031W4();
        initView();
        m85044n5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        Object objM82675A = ResourceClassBridge.m82675A(this.f79249e.get(position));
        if (objM82675A instanceof AppInfo) {
            AppInfo appInfo = (AppInfo) objM82675A;
            if (C26117w.m106852d(appInfo.getAppId(), getString(C8207R.string.site_id_res_book_mark))) {
                m85039h5();
            } else if (C26117w.m106852d(appInfo.getAppId(), getString(C8207R.string.site_id_res_course))) {
                m85041j5();
            } else if (C26117w.m106852d(appInfo.getAppId(), getString(C8207R.string.site_id_res_cloud))) {
                m85040i5();
            } else if (C26117w.m106852d(appInfo.getAppId(), getString(C8207R.string.site_id_res_down))) {
                m85043l5();
            }
        }
        NBSActionInstrumentation.onItemClickExit();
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
