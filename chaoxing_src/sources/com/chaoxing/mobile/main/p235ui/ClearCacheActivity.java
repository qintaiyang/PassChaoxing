package com.chaoxing.mobile.main.p235ui;

import android.app.Activity;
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
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.bookshelf.imports.C6649g;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.main.Model.ClearCacheData;
import com.chaoxing.mobile.settings.ClearCacheService;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p20.C38876c;
import p688jk.C35156b;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ClearCacheActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: t */
    public static final int f60650t = 60929;

    /* renamed from: a */
    public CToolbar f60651a;

    /* renamed from: b */
    public View f60652b;

    /* renamed from: c */
    public CheckBox f60653c;

    /* renamed from: d */
    public TextView f60654d;

    /* renamed from: e */
    public TextView f60655e;

    /* renamed from: f */
    public View f60656f;

    /* renamed from: g */
    public CheckBox f60657g;

    /* renamed from: h */
    public TextView f60658h;

    /* renamed from: i */
    public TextView f60659i;

    /* renamed from: j */
    public View f60660j;

    /* renamed from: k */
    public ClearCacheService.BinderC21915f f60661k;

    /* renamed from: l */
    public CustomerDialog f60662l;

    /* renamed from: m */
    public Activity f60663m;

    /* renamed from: n */
    public ClearCacheData f60664n;

    /* renamed from: o */
    public C38876c f60665o;

    /* renamed from: p */
    public CompoundButton.OnCheckedChangeListener f60666p = new C17016b();

    /* renamed from: q */
    public ServiceConnection f60667q = new ServiceConnectionC17019e();

    /* renamed from: r */
    public ClearCacheService.InterfaceC21916g f60668r = new C17020f();

    /* renamed from: s */
    public ClearCacheService.InterfaceC21912c f60669s = new C17021g();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.ClearCacheActivity$a */
    public class C17015a implements CToolbar.InterfaceC8173c {
        public C17015a() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar cToolbar, View view) {
            if (view == cToolbar.getLeftAction()) {
                ClearCacheActivity.this.finish();
            } else if (view == cToolbar.getRightAction()) {
                ClearCacheActivity.this.m65965w5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.ClearCacheActivity$b */
    public class C17016b implements CompoundButton.OnCheckedChangeListener {
        public C17016b() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            ClearCacheActivity.this.m65962t5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.ClearCacheActivity$c */
    public class DialogInterfaceOnClickListenerC17017c implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC17017c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ClearCacheActivity.this.f60662l.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.ClearCacheActivity$d */
    public class DialogInterfaceOnClickListenerC17018d implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC17018d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ClearCacheActivity.this.m65963u5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.ClearCacheActivity$e */
    public class ServiceConnectionC17019e implements ServiceConnection {
        public ServiceConnectionC17019e() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName name, IBinder service) {
            ClearCacheActivity.this.f60661k = (ClearCacheService.BinderC21915f) service;
            ClearCacheActivity.this.f60661k.m87533g(ClearCacheActivity.this.f60668r);
            ClearCacheActivity.this.f60661k.m87527a(ClearCacheActivity.this.f60669s);
            ClearCacheActivity.this.f60661k.m87528b();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName name) {
            ClearCacheActivity.this.f60661k.m87533g(null);
            ClearCacheActivity.this.f60661k.m87532f(ClearCacheActivity.this.f60669s);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.ClearCacheActivity$f */
    public class C17020f implements ClearCacheService.InterfaceC21916g {
        public C17020f() {
        }

        @Override // com.chaoxing.mobile.settings.ClearCacheService.InterfaceC21916g
        /* renamed from: a */
        public void mo65966a() {
            TextView textView = (TextView) ClearCacheActivity.this.f60660j.findViewById(C8207R.id.tvLoading);
            textView.setGravity(17);
            textView.setText(C8207R.string.personcenter_clean);
            ClearCacheActivity.this.f60660j.findViewById(C8207R.id.pbLoading).setVisibility(8);
            ClearCacheActivity.this.f60660j.setVisibility(0);
        }

        @Override // com.chaoxing.mobile.settings.ClearCacheService.InterfaceC21916g
        /* renamed from: b */
        public void mo65967b() {
            if (ClearCacheActivity.this.f60663m.isFinishing()) {
                return;
            }
            ClearCacheActivity.this.f60653c.setOnCheckedChangeListener(null);
            ClearCacheActivity.this.f60657g.setOnCheckedChangeListener(null);
            ClearCacheActivity.this.f60653c.setChecked(false);
            ClearCacheActivity.this.f60657g.setChecked(false);
            ClearCacheActivity.this.f60653c.setOnCheckedChangeListener(ClearCacheActivity.this.f60666p);
            ClearCacheActivity.this.f60657g.setOnCheckedChangeListener(ClearCacheActivity.this.f60666p);
            ClearCacheActivity.this.m65962t5();
            ClearCacheActivity.this.f60660j.setVisibility(8);
            ClearCacheActivity clearCacheActivity = ClearCacheActivity.this;
            C6518a.m23606k(clearCacheActivity, clearCacheActivity.getString(C8207R.string.persioninfo_clearfinish)).m23623s();
        }

        @Override // com.chaoxing.mobile.settings.ClearCacheService.InterfaceC21916g
        /* renamed from: c */
        public void mo65968c(int progress) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.ClearCacheActivity$g */
    public class C17021g implements ClearCacheService.InterfaceC21912c {
        public C17021g() {
        }

        @Override // com.chaoxing.mobile.settings.ClearCacheService.InterfaceC21912c
        /* renamed from: b */
        public void mo65970b(ClearCacheData clearData) {
            ClearCacheActivity.this.f60660j.setClickable(false);
            ClearCacheActivity.this.f60660j.setVisibility(8);
            if (clearData == null) {
                return;
            }
            ClearCacheActivity.this.f60664n = clearData;
            ClearCacheActivity.this.f60655e.setText("" + C6649g.m24127i(clearData.getSystemSize()) + "");
            ClearCacheActivity.this.f60659i.setText("" + C6649g.m24127i(clearData.getDownloadSize()) + "");
        }

        @Override // com.chaoxing.mobile.settings.ClearCacheService.InterfaceC21912c
        /* renamed from: c */
        public void mo65971c() {
            ClearCacheActivity.this.f60660j.setClickable(true);
            ClearCacheActivity.this.f60660j.setVisibility(0);
        }

        @Override // com.chaoxing.mobile.settings.ClearCacheService.InterfaceC21912c
        /* renamed from: a */
        public void mo65969a() {
        }
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.topBar);
        this.f60651a = cToolbar;
        cToolbar.setTitle(C8207R.string.setting_cleanCache);
        this.f60651a.getRightAction().setTextColor(Color.parseColor("#999999"));
        this.f60651a.getRightAction().setActionText(C8207R.string.clean_btn);
        this.f60651a.getRightAction().setClickable(false);
        View viewFindViewById = findViewById(C8207R.id.itemImg);
        this.f60652b = viewFindViewById;
        this.f60653c = (CheckBox) viewFindViewById.findViewById(C8207R.id.cbCheck);
        this.f60654d = (TextView) this.f60652b.findViewById(C8207R.id.tvItemName);
        this.f60655e = (TextView) this.f60652b.findViewById(C8207R.id.tvCleanRight);
        this.f60654d.setText(C8207R.string.clean_system);
        View viewFindViewById2 = findViewById(C8207R.id.itemVoice);
        this.f60656f = viewFindViewById2;
        this.f60657g = (CheckBox) viewFindViewById2.findViewById(C8207R.id.cbCheck);
        this.f60658h = (TextView) this.f60656f.findViewById(C8207R.id.tvItemName);
        TextView textView = (TextView) this.f60656f.findViewById(C8207R.id.tvCleanRight);
        this.f60659i = textView;
        textView.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_right_arrow, 0);
        this.f60658h.setText(C8207R.string.clean_download);
        this.f60660j = findViewById(C8207R.id.pbWait);
        this.f60651a.setOnActionClickListener(new C17015a());
        this.f60656f.setOnClickListener(this);
        this.f60653c.setOnCheckedChangeListener(this.f60666p);
        this.f60657g.setOnCheckedChangeListener(this.f60666p);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [boolean, int] */
    /* renamed from: t5 */
    public final void m65962t5() {
        ?? IsChecked = this.f60653c.isChecked();
        int i11 = IsChecked;
        if (this.f60657g.isChecked()) {
            i11 = IsChecked + 1;
        }
        if (i11 <= 0) {
            this.f60651a.getRightAction().setTextColor(Color.parseColor("#999999"));
            this.f60651a.getRightAction().setText(C8207R.string.clean_btn);
            this.f60651a.getRightAction().setClickable(false);
            return;
        }
        this.f60651a.getRightAction().setTextColor(Color.parseColor("#0099ff"));
        this.f60651a.getRightAction().setText(getString(C8207R.string.clean_btn) + "(" + i11 + ")");
        this.f60651a.getRightAction().setClickable(true);
    }

    /* renamed from: u5 */
    public final void m65963u5() {
        ClearCacheData clearCacheData = new ClearCacheData();
        if (this.f60653c.isChecked()) {
            clearCacheData.setClearSystem(true);
        }
        if (this.f60657g.isChecked()) {
            clearCacheData.setClearDownload(true);
            ClearCacheData clearCacheData2 = this.f60664n;
            if (clearCacheData2 != null) {
                clearCacheData.setSubjectCache(clearCacheData2.getSubjectCache());
                clearCacheData.setShelfCache(this.f60664n.getShelfCache());
            }
        }
        C35156b.m139514a(this.f60663m);
        this.f60661k.m87530d(clearCacheData);
    }

    /* renamed from: v5 */
    public final void m65964v5() {
        Intent intent = new Intent(this, (Class<?>) ClearDownloadActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("cacheData", this.f60664n);
        intent.putExtra("args", bundle);
        startActivityForResult(intent, 60929);
    }

    /* renamed from: w5 */
    public final void m65965w5() {
        if (this.f60662l == null) {
            CustomerDialog customerDialog = new CustomerDialog(this);
            this.f60662l = customerDialog;
            customerDialog.m24883z(C8207R.string.clear_cache_tip).m24867L(C8207R.string.btn_ok, new DialogInterfaceOnClickListenerC17018d()).m24862G(C8207R.string.btn_no, new DialogInterfaceOnClickListenerC17017c());
        }
        CustomerDialog customerDialog2 = this.f60662l;
        if (customerDialog2 == null || customerDialog2.isShowing()) {
            return;
        }
        this.f60662l.show();
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m65945T4(ClearCacheActivity clearCacheActivity, Boolean bool) {
        clearCacheActivity.getClass();
        if (bool.booleanValue()) {
            ClearCacheService.BinderC21915f binderC21915f = clearCacheActivity.f60661k;
            if (binderC21915f != null) {
                binderC21915f.m87528b();
                return;
            }
            return;
        }
        C6518a.m23605j(clearCacheActivity, C25727R.string.fz_permission_write_external_storage).m23623s();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        ClearCacheService.BinderC21915f binderC21915f;
        if (requestCode == 60929 && (binderC21915f = this.f60661k) != null) {
            binderC21915f.m87533g(this.f60668r);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f60656f) {
            m65964v5();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_clean_cache);
        this.f60663m = this;
        this.f60665o = new C38876c(this);
        bindService(new Intent(this, (Class<?>) ClearCacheService.class), this.f60667q, 1);
        initView();
        this.f60665o.m158743q("android.permission.WRITE_EXTERNAL_STORAGE").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.main.ui.b
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                ClearCacheActivity.m65945T4(this.f61066a, (Boolean) obj);
            }
        });
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ClearCacheService.BinderC21915f binderC21915f = this.f60661k;
        if (binderC21915f != null) {
            binderC21915f.m87533g(null);
            this.f60661k.m87532f(this.f60669s);
            this.f60663m.unbindService(this.f60667q);
        }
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
