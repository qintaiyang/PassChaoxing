package com.chaoxing.mobile.main.p235ui;

import android.content.ComponentName;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.Color;
import android.os.Bundle;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.main.Model.ClearCacheData;
import com.chaoxing.mobile.main.Model.ClearCacheItem;
import com.chaoxing.mobile.main.p235ui.C17115c;
import com.chaoxing.mobile.settings.ClearCacheService;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ClearDownloadActivity extends BaseActivity {

    /* renamed from: a */
    public CToolbar f60677a;

    /* renamed from: b */
    public ListView f60678b;

    /* renamed from: c */
    public View f60679c;

    /* renamed from: d */
    public TextView f60680d;

    /* renamed from: e */
    public TextView f60681e;

    /* renamed from: f */
    public ClearCacheData f60682f;

    /* renamed from: i */
    public C17115c f60685i;

    /* renamed from: j */
    public ClearCacheService.BinderC21915f f60686j;

    /* renamed from: k */
    public CustomerDialog f60687k;

    /* renamed from: g */
    public List<ClearCacheItem> f60683g = new ArrayList();

    /* renamed from: h */
    public List<ClearCacheItem> f60684h = new ArrayList();

    /* renamed from: l */
    public boolean f60688l = false;

    /* renamed from: m */
    public boolean f60689m = false;

    /* renamed from: n */
    public C17115c.c f60690n = new C17023b();

    /* renamed from: o */
    public ServiceConnection f60691o = new ServiceConnectionC17026e();

    /* renamed from: p */
    public ClearCacheService.InterfaceC21916g f60692p = new C17027f();

    /* renamed from: q */
    public ClearCacheService.InterfaceC21912c f60693q = new C17028g();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.ClearDownloadActivity$a */
    public class C17022a implements CToolbar.InterfaceC8173c {
        public C17022a() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar cToolbar, View view) {
            if (view == cToolbar.getLeftAction()) {
                ClearDownloadActivity.this.onBackPressed();
            } else if (view == cToolbar.getRightAction()) {
                ClearDownloadActivity.this.m65986q5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.ClearDownloadActivity$b */
    public class C17023b implements C17115c.c {
        public C17023b() {
        }

        @Override // com.chaoxing.mobile.main.p235ui.C17115c.c
        /* renamed from: a */
        public void mo65988a(ClearCacheItem item, boolean isChecked) {
            ClearCacheItem clearCacheItem;
            Iterator it = ClearDownloadActivity.this.f60684h.iterator();
            while (true) {
                if (!it.hasNext()) {
                    clearCacheItem = null;
                    break;
                }
                clearCacheItem = (ClearCacheItem) it.next();
                if (clearCacheItem.getItemType() == item.getItemType() && C26117w.m106852d(clearCacheItem.getItemId(), item.getItemId())) {
                    break;
                }
            }
            if (isChecked) {
                if (clearCacheItem == null) {
                    ClearDownloadActivity.this.f60684h.add(item);
                }
            } else if (clearCacheItem != null) {
                ClearDownloadActivity.this.f60684h.remove(clearCacheItem);
            }
            ClearDownloadActivity.this.m65987n5();
        }

        @Override // com.chaoxing.mobile.main.p235ui.C17115c.c
        /* renamed from: b */
        public boolean mo65989b(ClearCacheItem item) {
            for (ClearCacheItem clearCacheItem : ClearDownloadActivity.this.f60684h) {
                if (clearCacheItem.getItemType() == item.getItemType() && C26117w.m106852d(clearCacheItem.getItemId(), item.getItemId())) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.chaoxing.mobile.main.p235ui.C17115c.c
        /* renamed from: c */
        public void mo65990c(ClearCacheItem item) {
            if (item.getItemType() == 40960) {
                String itemPath = item.getItemPath();
                C10355f0.m39441D0(ClearDownloadActivity.this, itemPath, itemPath.substring(itemPath.lastIndexOf(C3734b.f7400h) + 1));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.ClearDownloadActivity$c */
    public class DialogInterfaceOnClickListenerC17024c implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC17024c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ClearDownloadActivity.this.f60687k.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.ClearDownloadActivity$d */
    public class DialogInterfaceOnClickListenerC17025d implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC17025d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            if (ClearDownloadActivity.this.f60686j != null) {
                ClearDownloadActivity.this.f60686j.m87531e(ClearDownloadActivity.this.f60684h);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.ClearDownloadActivity$e */
    public class ServiceConnectionC17026e implements ServiceConnection {
        public ServiceConnectionC17026e() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName name, IBinder service) {
            ClearDownloadActivity.this.f60686j = (ClearCacheService.BinderC21915f) service;
            ClearDownloadActivity.this.f60686j.m87533g(ClearDownloadActivity.this.f60692p);
            ClearDownloadActivity.this.f60686j.m87527a(ClearDownloadActivity.this.f60693q);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName name) {
            ClearDownloadActivity.this.f60686j.m87532f(ClearDownloadActivity.this.f60693q);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.ClearDownloadActivity$f */
    public class C17027f implements ClearCacheService.InterfaceC21916g {
        public C17027f() {
        }

        @Override // com.chaoxing.mobile.settings.ClearCacheService.InterfaceC21916g
        /* renamed from: a */
        public void mo65966a() {
            ClearDownloadActivity.this.f60679c.setVisibility(0);
        }

        @Override // com.chaoxing.mobile.settings.ClearCacheService.InterfaceC21916g
        /* renamed from: b */
        public void mo65967b() {
            if (ClearDownloadActivity.this.isFinishing()) {
                return;
            }
            for (ClearCacheItem clearCacheItem : ClearDownloadActivity.this.f60684h) {
                Iterator it = ClearDownloadActivity.this.f60683g.iterator();
                while (true) {
                    if (it.hasNext()) {
                        ClearCacheItem clearCacheItem2 = (ClearCacheItem) it.next();
                        if (clearCacheItem.getItemType() == clearCacheItem2.getItemType() && C26117w.m106852d(clearCacheItem.getItemId(), clearCacheItem2.getItemId())) {
                            ClearDownloadActivity.this.f60683g.remove(clearCacheItem2);
                            break;
                        }
                    }
                }
            }
            ClearDownloadActivity.this.f60685i.notifyDataSetChanged();
            ClearDownloadActivity.this.f60679c.setVisibility(8);
            ClearDownloadActivity clearDownloadActivity = ClearDownloadActivity.this;
            C6518a.m23606k(clearDownloadActivity, clearDownloadActivity.getString(C8207R.string.persioninfo_clearfinish)).m23623s();
            ClearDownloadActivity.this.f60684h.clear();
            ClearDownloadActivity.this.m65987n5();
            if (ClearDownloadActivity.this.f60683g.isEmpty()) {
                ClearDownloadActivity.this.f60681e.setVisibility(0);
            }
            ClearDownloadActivity.this.f60688l = true;
        }

        @Override // com.chaoxing.mobile.settings.ClearCacheService.InterfaceC21916g
        /* renamed from: c */
        public void mo65968c(int progress) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.ClearDownloadActivity$g */
    public class C17028g implements ClearCacheService.InterfaceC21912c {
        public C17028g() {
        }

        @Override // com.chaoxing.mobile.settings.ClearCacheService.InterfaceC21912c
        /* renamed from: b */
        public void mo65970b(ClearCacheData clearData) {
            ClearDownloadActivity.this.f60679c.setVisibility(8);
            ClearDownloadActivity.this.f60682f = clearData;
        }

        @Override // com.chaoxing.mobile.settings.ClearCacheService.InterfaceC21912c
        /* renamed from: c */
        public void mo65971c() {
            ClearDownloadActivity.this.f60679c.setVisibility(0);
        }

        @Override // com.chaoxing.mobile.settings.ClearCacheService.InterfaceC21912c
        /* renamed from: a */
        public void mo65969a() {
        }
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.topBar);
        this.f60677a = cToolbar;
        cToolbar.setTitle(C8207R.string.clean_download);
        this.f60678b = (ListView) findViewById(C8207R.id.lvClean);
        this.f60679c = findViewById(C8207R.id.pbWait);
        this.f60680d = (TextView) findViewById(C8207R.id.tvTip);
        this.f60681e = (TextView) findViewById(C8207R.id.tvNoDataTip);
        C17115c c17115c = new C17115c(this, this.f60683g);
        this.f60685i = c17115c;
        c17115c.m66316c(this.f60690n);
        this.f60678b.setAdapter((ListAdapter) this.f60685i);
        this.f60677a.setOnActionClickListener(new C17022a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q5 */
    public void m65986q5() {
        if (this.f60687k == null) {
            CustomerDialog customerDialog = new CustomerDialog(this);
            this.f60687k = customerDialog;
            customerDialog.m24883z(C8207R.string.clear_cache_tip).m24867L(C8207R.string.btn_ok, new DialogInterfaceOnClickListenerC17025d()).m24862G(C8207R.string.btn_no, new DialogInterfaceOnClickListenerC17024c());
        }
        CustomerDialog customerDialog2 = this.f60687k;
        if (customerDialog2 == null || customerDialog2.isShowing()) {
            return;
        }
        this.f60687k.show();
    }

    @Override // com.chaoxing.library.app.BaseActivity, android.app.Activity
    public void finish() {
        ClearCacheService.BinderC21915f binderC21915f = this.f60686j;
        if (binderC21915f != null) {
            binderC21915f.m87532f(this.f60693q);
            if (this.f60689m) {
                unbindService(this.f60691o);
                this.f60689m = false;
            }
        }
        super.finish();
    }

    /* renamed from: n5 */
    public final void m65987n5() {
        if (this.f60684h.isEmpty()) {
            this.f60677a.getRightAction().setTextColor(Color.parseColor("#999999"));
            this.f60677a.getRightAction().setActionText(C8207R.string.clean_btn);
            this.f60677a.getRightAction().setClickable(false);
            return;
        }
        this.f60677a.getRightAction().setTextColor(Color.parseColor("#0099ff"));
        this.f60677a.getRightAction().setActionText(getString(C8207R.string.clean_btn) + "(" + this.f60684h.size() + ")");
        this.f60677a.getRightAction().setClickable(true);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f60688l) {
            setResult(-1);
        } else {
            setResult(0);
        }
        finish();
    }

    private void initData() {
        Bundle bundleExtra = getIntent().getBundleExtra("args");
        if (bundleExtra != null) {
            ClearCacheData clearCacheData = (ClearCacheData) bundleExtra.getParcelable("cacheData");
            this.f60682f = clearCacheData;
            if (clearCacheData != null) {
                if (clearCacheData.getCourseCache() != null && !this.f60682f.getCourseCache().getChildItem().isEmpty()) {
                    this.f60683g.addAll(this.f60682f.getCourseCache().getChildItem());
                }
                if (this.f60682f.getSubjectCache() != null && !this.f60682f.getSubjectCache().getChildItem().isEmpty()) {
                    this.f60683g.addAll(this.f60682f.getSubjectCache().getChildItem());
                }
                if (this.f60682f.getShelfCache() != null && !this.f60682f.getShelfCache().getChildItem().isEmpty()) {
                    this.f60683g.addAll(this.f60682f.getShelfCache().getChildItem());
                }
            }
        }
        this.f60685i.notifyDataSetChanged();
        this.f60679c.setVisibility(8);
        this.f60680d.setVisibility(8);
        if (this.f60683g.isEmpty()) {
            this.f60681e.setVisibility(0);
        }
        m65987n5();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_clean_download);
        this.f60689m = bindService(new Intent(this, (Class<?>) ClearCacheService.class), this.f60691o, 1);
        initView();
        initData();
        NBSAppInstrumentation.activityCreateEndIns();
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
