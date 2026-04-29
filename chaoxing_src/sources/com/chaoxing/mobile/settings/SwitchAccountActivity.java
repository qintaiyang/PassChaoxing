package com.chaoxing.mobile.settings;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.library.app.swipeback.InterfaceC8122d;
import com.chaoxing.library.widget.ActionView;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.common.view.BottomItem;
import com.chaoxing.mobile.settings.AccountListAdapter;
import com.chaoxing.mobile.settings.account.LocalAccount;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.C24062c0;
import com.chaoxing.study.account.C24066e0;
import com.chaoxing.study.account.InterfaceC24057a;
import com.chaoxing.study.account.InterfaceC24103s;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import p915ra.AbstractC39494a;
import p915ra.C39495b;
import tf.C40279a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class SwitchAccountActivity extends BaseActivity {

    /* renamed from: a */
    public CToolbar f81085a;

    /* renamed from: b */
    public TextView f81086b;

    /* renamed from: c */
    public TextView f81087c;

    /* renamed from: d */
    public RecyclerView f81088d;

    /* renamed from: e */
    public C21953j f81089e;

    /* renamed from: f */
    public AccountListAdapter f81090f;

    /* renamed from: g */
    public SwitchAccountViewModel f81091g;

    /* renamed from: h */
    public InterfaceC8122d f81092h = new C21945b();

    /* renamed from: i */
    public CToolbar.InterfaceC8173c f81093i = new C21946c();

    /* renamed from: j */
    public AccountListAdapter.InterfaceC21907e f81094j = new C21947d();

    /* renamed from: k */
    public InterfaceC24057a f81095k = new C21951h();

    /* renamed from: l */
    public InterfaceC24103s f81096l = new C21952i();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.SwitchAccountActivity$a */
    public class ViewOnApplyWindowInsetsListenerC21944a implements View.OnApplyWindowInsetsListener {

        /* renamed from: a */
        public final /* synthetic */ View f81097a;

        /* renamed from: b */
        public final /* synthetic */ int f81098b;

        /* renamed from: c */
        public final /* synthetic */ int f81099c;

        public ViewOnApplyWindowInsetsListenerC21944a(final View val$main, final int val$paddingTop, final int val$paddingBottom) {
            this.f81097a = val$main;
            this.f81098b = val$paddingTop;
            this.f81099c = val$paddingBottom;
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        public WindowInsets onApplyWindowInsets(View v11, WindowInsets insets) {
            int systemWindowInsetTop = insets.getSystemWindowInsetTop();
            int systemWindowInsetBottom = insets.getSystemWindowInsetBottom();
            View view = this.f81097a;
            if (view != null) {
                view.setPadding(view.getPaddingLeft(), this.f81098b + systemWindowInsetTop, this.f81097a.getPaddingRight(), this.f81099c + systemWindowInsetBottom);
            }
            return insets;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.SwitchAccountActivity$b */
    public class C21945b implements InterfaceC8122d {
        public C21945b() {
        }

        @Override // com.chaoxing.library.app.swipeback.InterfaceC8122d
        /* renamed from: S1 */
        public boolean mo31115S1() {
            return SwitchAccountActivity.this.f81085a.getLeftAction().getVisibility() != 0;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.SwitchAccountActivity$c */
    public class C21946c implements CToolbar.InterfaceC8173c {
        public C21946c() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (!C33960f.m137133i()) {
                if (view == toolbar.getLeftAction()) {
                    SwitchAccountActivity.this.onBackPressed();
                } else if (view == toolbar.getRightAction()) {
                    SwitchAccountActivity.this.m87620j5(view);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.SwitchAccountActivity$d */
    public class C21947d implements AccountListAdapter.InterfaceC21907e {
        public C21947d() {
        }

        @Override // com.chaoxing.mobile.settings.AccountListAdapter.InterfaceC21907e
        /* renamed from: a */
        public void mo87465a(LocalAccount account) {
            SwitchAccountActivity.this.f81085a.getLeftAction().setVisibility(8);
            SwitchAccountViewModel switchAccountViewModel = SwitchAccountActivity.this.f81091g;
            SwitchAccountActivity switchAccountActivity = SwitchAccountActivity.this;
            switchAccountViewModel.m87637o(switchAccountActivity, account, switchAccountActivity.f81096l);
            SwitchAccountActivity.this.f81090f.notifyDataSetChanged();
        }

        @Override // com.chaoxing.mobile.settings.AccountListAdapter.InterfaceC21907e
        /* renamed from: b */
        public boolean mo87466b(@Nullable LocalAccount account) {
            return SwitchAccountActivity.this.f81091g.m87634l(account);
        }

        @Override // com.chaoxing.mobile.settings.AccountListAdapter.InterfaceC21907e
        /* renamed from: c */
        public String mo87467c(LocalAccount account) {
            return SwitchAccountActivity.this.f81091g.m87630h(account);
        }

        @Override // com.chaoxing.mobile.settings.AccountListAdapter.InterfaceC21907e
        /* renamed from: d */
        public boolean mo87468d(@Nullable LocalAccount account) {
            return SwitchAccountActivity.this.f81091g.m87633k(account);
        }

        @Override // com.chaoxing.mobile.settings.AccountListAdapter.InterfaceC21907e
        /* renamed from: e */
        public boolean mo87469e() {
            return SwitchAccountActivity.this.f81091g.m87632j();
        }

        @Override // com.chaoxing.mobile.settings.AccountListAdapter.InterfaceC21907e
        /* renamed from: f */
        public void mo87470f(RecyclerView.ViewHolder viewHolder) {
            SwitchAccountActivity.this.m87616f5((LocalAccount) SwitchAccountActivity.this.f81089e.mo80456a(viewHolder.getAdapterPosition()));
        }

        @Override // com.chaoxing.mobile.settings.AccountListAdapter.InterfaceC21907e
        /* renamed from: g */
        public boolean mo87471g(LocalAccount account) {
            return SwitchAccountActivity.this.f81091g.m87631i(account);
        }

        @Override // com.chaoxing.mobile.settings.AccountListAdapter.InterfaceC21907e
        /* renamed from: h */
        public void mo87472h() {
            SwitchAccountActivity.this.f81085a.getLeftAction().setVisibility(8);
            SwitchAccountActivity.this.f81091g.m87636n(SwitchAccountActivity.this);
            SwitchAccountActivity.this.f81090f.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.SwitchAccountActivity$e */
    public class C21948e implements Observer<List<LocalAccount>> {
        public C21948e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<LocalAccount> accountList) {
            SwitchAccountActivity.this.f81090f.notifyDataSetChanged();
            SwitchAccountActivity.this.f81091g.m87626d();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.SwitchAccountActivity$f */
    public class C21949f implements Observer<Boolean> {
        public C21949f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean edit) {
            SwitchAccountActivity.this.m87619i5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.SwitchAccountActivity$g */
    public class C21950g implements C40279a.h {

        /* renamed from: a */
        public final /* synthetic */ String f81106a;

        /* renamed from: b */
        public final /* synthetic */ LocalAccount f81107b;

        public C21950g(final String val$optionTitle, final LocalAccount val$account) {
            this.f81106a = val$optionTitle;
            this.f81107b = val$account;
        }

        @Override // tf.C40279a.h
        /* renamed from: a */
        public void mo26404a(String item) {
            if (Objects.equals(item, this.f81106a) && SwitchAccountActivity.this.f81091g.m87627e(this.f81107b)) {
                SwitchAccountActivity.this.f81091g.m87635m();
            }
        }

        @Override // tf.C40279a.h
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.SwitchAccountActivity$h */
    public class C21951h extends C24062c0 {
        public C21951h() {
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: a */
        public void mo25592a() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            C8717g0.m33312u0(SwitchAccountActivity.this).m33336L1(false);
            SwitchAccountActivity.this.f81091g.m87641s(false);
            SwitchAccountActivity.this.f81091g.m87635m();
            SwitchAccountActivity.this.f81091g.m87639q(SwitchAccountActivity.this);
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: b */
        public void mo25593b() {
            SwitchAccountActivity.this.f81091g.m87642t(false);
            SwitchAccountActivity.this.f81091g.m87635m();
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: c */
        public void mo25594c() {
            SwitchAccountActivity.this.f81085a.getLeftAction().setVisibility(8);
            SwitchAccountActivity.this.f81091g.m87642t(true);
            SwitchAccountActivity.this.f81090f.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.SwitchAccountActivity$i */
    public class C21952i extends C24066e0 {
        public C21952i() {
        }

        @Override // com.chaoxing.study.account.C24066e0, com.chaoxing.study.account.InterfaceC24103s
        /* renamed from: c */
        public void mo31515c(String message) {
            C6518a.m23606k(SwitchAccountActivity.this, message).m23623s();
            SwitchAccountActivity.this.f81091g.m87641s(false);
            SwitchAccountActivity.this.f81090f.notifyDataSetChanged();
            SwitchAccountActivity.this.f81091g.m87638p(SwitchAccountActivity.this);
        }

        @Override // com.chaoxing.study.account.C24066e0, com.chaoxing.study.account.InterfaceC24103s
        /* renamed from: d */
        public void mo66600d() {
            SwitchAccountActivity.this.f81091g.m87641s(true);
            SwitchAccountActivity.this.f81090f.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.SwitchAccountActivity$j */
    public class C21953j extends AbstractC39494a {

        /* renamed from: a */
        public C39495b f81111a = new C39495b(-3, null);

        @Override // p915ra.AbstractC39494a
        /* renamed from: c */
        public int mo80458c(int i11) {
            if (i11 == -3) {
                return !SwitchAccountActivity.this.f81091g.m87632j() ? 1 : 0;
            }
            return 0;
        }

        public C21953j() {
        }

        @Override // p915ra.AbstractC39494a
        @NonNull
        /* renamed from: a */
        public <T> T mo80456a(int i11) {
            List<LocalAccount> value = SwitchAccountActivity.this.f81091g.m87628f().getValue();
            return i11 < (value != null ? value.size() : 0) ? (T) value.get(i11) : (T) this.f81111a;
        }

        @Override // p915ra.AbstractC39494a
        /* renamed from: b */
        public int mo80457b() {
            List<LocalAccount> value = SwitchAccountActivity.this.f81091g.m87628f().getValue();
            return (value != null ? value.size() : 0) + mo80458c(-3);
        }

        @Override // p915ra.AbstractC39494a
        /* renamed from: d */
        public int mo80459d(int position) {
            List<LocalAccount> value = SwitchAccountActivity.this.f81091g.m87628f().getValue();
            return position < (value != null ? value.size() : 0) ? -1 : -3;
        }
    }

    private void init() {
        this.f81091g = (SwitchAccountViewModel) new ViewModelProvider(this).get(SwitchAccountViewModel.class);
        m87617g5();
        m87618h5();
        this.f81091g.m87635m();
        AccountManager.m97946E().m98021l(this, this.f81095k);
    }

    /* renamed from: l5 */
    private void m87614l5() {
        if (this.f81091g.m87632j()) {
            this.f81086b.setText(C8207R.string.settings_clear_login_state);
            this.f81087c.setText(C8207R.string.settings_clear_login_state_tips);
            this.f81087c.setVisibility(0);
        } else {
            this.f81086b.setText(C8207R.string.settings_title_switch_account);
            this.f81087c.setText((CharSequence) null);
            this.f81087c.setVisibility(4);
        }
    }

    /* renamed from: n5 */
    private void m87615n5() {
        boolean zM87632j = this.f81091g.m87632j();
        if (zM87632j || AccountManager.m97946E().m98012c0()) {
            this.f81085a.getLeftAction().setVisibility(8);
        } else {
            this.f81085a.getLeftAction().setVisibility(0);
        }
        if (zM87632j) {
            C8121c.m31110c(this).m31129n(false);
            ActionView rightAction = this.f81085a.getRightAction();
            rightAction.setText(C8207R.string.done);
            rightAction.setTextColor(-16737793);
            rightAction.setVisibility(0);
            return;
        }
        C8121c.m31110c(this).m31129n(true);
        ActionView rightAction2 = this.f81085a.getRightAction();
        rightAction2.setText(C8207R.string.settings_manage);
        rightAction2.setTextColor(-16737793);
        rightAction2.setVisibility(0);
    }

    /* renamed from: f5 */
    public final void m87616f5(LocalAccount account) {
        String string = getString(C8207R.string.settings_delete_account_window_title);
        BottomItem bottomItem = new BottomItem();
        String string2 = getString(C8207R.string.settings_delete_account_option);
        bottomItem.setTitle(string2);
        bottomItem.setTextColor(-50384);
        ArrayList arrayList = new ArrayList();
        arrayList.add(bottomItem);
        C40279a c40279a = new C40279a();
        c40279a.m163557B(this, arrayList, string, true);
        c40279a.m163574x(new C21950g(string2, account));
        c40279a.m163576z(getWindow().getDecorView());
    }

    /* renamed from: g5 */
    public final void m87617g5() {
        this.f81091g.m87628f().observe(this, new C21948e());
    }

    /* renamed from: h5 */
    public final void m87618h5() {
        this.f81091g.m87629g().observe(this, new C21949f());
    }

    public void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.toolbar);
        this.f81085a = cToolbar;
        cToolbar.getBottomLine().setVisibility(8);
        this.f81085a.setOnActionClickListener(this.f81093i);
        TextView textView = (TextView) findViewById(C8207R.id.tv_title);
        this.f81086b = textView;
        textView.setText(C8207R.string.settings_title_switch_account);
        TextView textView2 = (TextView) findViewById(C8207R.id.tv_tips);
        this.f81087c = textView2;
        textView2.setText((CharSequence) null);
        this.f81087c.setVisibility(4);
        this.f81088d = (RecyclerView) findViewById(C8207R.id.rv_accounts);
        this.f81088d.setLayoutManager(new LinearLayoutManager(this));
        DividerItemDecoration dividerItemDecoration = new DividerItemDecoration(this, 1);
        dividerItemDecoration.setDrawable(getDrawable(C8207R.drawable.sp_ss_transparent_h8dp));
        this.f81088d.addItemDecoration(dividerItemDecoration);
        C21953j c21953j = new C21953j();
        this.f81089e = c21953j;
        AccountListAdapter accountListAdapter = new AccountListAdapter(c21953j);
        this.f81090f = accountListAdapter;
        accountListAdapter.m87463q(this.f81094j);
        this.f81088d.setAdapter(this.f81090f);
    }

    /* renamed from: j5 */
    public final void m87620j5(View view) {
        this.f81091g.m87640r(!r2.m87632j());
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f81085a.getLeftAction().getVisibility() != 0) {
            return;
        }
        super.onBackPressed();
    }

    private void setSystemUI() {
        int paddingTop;
        Window window = getWindow();
        window.addFlags(Integer.MIN_VALUE);
        window.clearFlags(67108864);
        int paddingBottom = 0;
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        window.getDecorView().setSystemUiVisibility(10000);
        View viewFindViewById = findViewById(C8207R.id.main);
        if (viewFindViewById != null) {
            paddingTop = viewFindViewById.getPaddingTop();
        } else {
            paddingTop = 0;
        }
        if (viewFindViewById != null) {
            paddingBottom = viewFindViewById.getPaddingBottom();
        }
        getWindow().getDecorView().setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC21944a(viewFindViewById, paddingTop, paddingBottom));
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: i5 */
    public final void m87619i5() {
        m87615n5();
        m87614l5();
        this.f81090f.notifyDataSetChanged();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_switch_account);
        C8121c.m31110c(this).m31127l(this.f81092h);
        initView();
        setSystemUI();
        init();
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
