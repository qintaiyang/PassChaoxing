package com.chaoxing.mobile.login.p231ui;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.PopupMenu;
import androidx.core.view.GravityCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.ActionView;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.login.p231ui.UnitListActivity;
import com.chaoxing.mobile.login.personalInfo.UnitAccountData;
import com.chaoxing.mobile.login.personalInfo.UnitItem;
import com.chaoxing.mobile.login.viewmodel.PersonViewModel;
import com.chaoxing.mobile.main.branch.model.ResponseResult;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.jsprotocal.web.C23252g;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import de.C32518b;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import jm.C35166f;
import m30.C37624f;
import m30.C37625g;
import m30.C37627i;
import m30.InterfaceC37622d;
import m30.InterfaceC37623e;
import m30.InterfaceC37626h;
import org.json.JSONObject;
import p807oa.C38122a;
import p807oa.C38123b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class UnitListActivity extends BaseActivity {

    /* renamed from: o */
    public static final int f59929o = 39312;

    /* renamed from: a */
    public CToolbar f59930a;

    /* renamed from: b */
    public TextView f59931b;

    /* renamed from: c */
    public SwipeRecyclerView f59932c;

    /* renamed from: d */
    public TextView f59933d;

    /* renamed from: e */
    public TextView f59934e;

    /* renamed from: g */
    public UnitListAdapter f59936g;

    /* renamed from: h */
    public PersonViewModel f59937h;

    /* renamed from: f */
    public final MutableLiveData<List<UnitItem>> f59935f = new MutableLiveData<>(new ArrayList());

    /* renamed from: i */
    public boolean f59938i = false;

    /* renamed from: j */
    public boolean f59939j = false;

    /* renamed from: k */
    public boolean f59940k = false;

    /* renamed from: l */
    public InterfaceC37626h f59941l = new C16852f();

    /* renamed from: m */
    public InterfaceC37623e f59942m = new C16853g();

    /* renamed from: n */
    public final InterfaceC37622d f59943n = new C16854h();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.ui.UnitListActivity$a */
    public class C16847a implements Observer<ResponseResult> {

        /* renamed from: a */
        public final /* synthetic */ UnitItem f59944a;

        public C16847a(final UnitItem val$item) {
            this.f59944a = val$item;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ResponseResult result) {
            if (result == null || result.getResult() != 1) {
                return;
            }
            List list = (List) UnitListActivity.this.f59935f.getValue();
            list.remove(this.f59944a);
            UnitListActivity.this.f59935f.setValue(list);
            UnitListActivity.this.f59936g.notifyDataSetChanged();
            UnitListActivity.this.f59938i = true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.ui.UnitListActivity$b */
    public class C16848b implements Observer<C32518b<ResponseResult>> {

        /* renamed from: a */
        public final /* synthetic */ UnitItem f59946a;

        public C16848b(final UnitItem val$unit) {
            this.f59946a = val$unit;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<ResponseResult> response) {
            if (response.m132376g()) {
                ResponseResult responseResult = response.f125855c;
                if (responseResult != null && responseResult.getResult() == 1) {
                    AccountManager.m97946E().m97980K0("https://sso.chaoxing.com/apis/login/userLogin4Uname.do", 3);
                    List list = (List) UnitListActivity.this.f59935f.getValue();
                    if (list.contains(this.f59946a)) {
                        list.remove(this.f59946a);
                        list.add(0, this.f59946a);
                        UnitListActivity.this.f59936g.notifyDataSetChanged();
                        UnitListActivity.this.f59935f.setValue(list);
                    }
                    UnitListActivity.this.f59940k = true;
                    return;
                }
                return;
            }
            response.m132373d();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.ui.UnitListActivity$c */
    public class C16849c implements CToolbar.InterfaceC8173c {
        public C16849c() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar cToolbar, View view) {
            if (cToolbar.getLeftAction() == view) {
                UnitListActivity.this.finish();
            } else if (cToolbar.getRightAction() == view) {
                UnitListActivity.this.m65253q5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.login.ui.UnitListActivity$d */
    public class ViewOnClickListenerC16850d implements View.OnClickListener {
        public ViewOnClickListenerC16850d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            UnitListActivity.this.m65250j5();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.login.ui.UnitListActivity$e */
    public class C16851e extends ClickableSpan {
        public C16851e() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            UnitListActivity.this.m65250j5();
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NonNull TextPaint ds2) {
            super.updateDrawState(ds2);
            ds2.setColor(-16737793);
            ds2.setUnderlineText(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.ui.UnitListActivity$f */
    public class C16852f implements InterfaceC37626h {

        /* renamed from: a */
        public Paint f59951a = new Paint();

        public C16852f() {
        }

        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public void mo23860a(C37624f leftMenu, C37624f rightMenu, int position) {
            if (UnitListActivity.this.f59936g.getItemCount() == 1) {
                return;
            }
            if (position > 0) {
                rightMenu.m154641a(m65259b(UnitListActivity.this.getString(C8207R.string.personinfo_unit_default), UnitListActivity.this.getResources().getColor(C8207R.color.common_stick)));
            }
            rightMenu.m154641a(m65259b(UnitListActivity.this.getString(C8207R.string.common_menu_delete), UnitListActivity.this.getResources().getColor(C8207R.color.common_delete)));
        }

        /* renamed from: b */
        public final C37627i m65259b(String menu, int backgroundColor) {
            this.f59951a.setTextSize(C6514d.m23595d(UnitListActivity.this.getApplicationContext(), 14.0f));
            return new C37627i(UnitListActivity.this.getApplicationContext()).m154664m(backgroundColor).m154670s(menu).m154672u(-1).m154674w(16).m154677z((int) (((int) this.f59951a.measureText(menu)) + C6514d.m23592a(UnitListActivity.this.getApplicationContext(), 24.0f))).m154666o(-1);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.ui.UnitListActivity$g */
    public class C16853g implements InterfaceC37623e {
        public C16853g() {
        }

        @Override // m30.InterfaceC37623e
        /* renamed from: a7 */
        public void mo23861a7(C37625g menuBridge, int adapterPosition) {
            Object item;
            if (CommonUtils.isFastClick() || (item = UnitListActivity.this.f59936g.getItem(adapterPosition)) == null) {
                return;
            }
            UnitItem unitItem = (UnitItem) item;
            if (adapterPosition == 0) {
                if (item instanceof UnitItem) {
                    UnitListActivity.this.m65256u5(unitItem);
                }
            } else if (menuBridge.m154651c() == 0) {
                UnitListActivity.this.m65254s5(unitItem);
            } else if (menuBridge.m154651c() == 1) {
                UnitListActivity.this.m65256u5(unitItem);
            }
            menuBridge.m154649a();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.ui.UnitListActivity$h */
    public class C16854h implements InterfaceC37622d {
        public C16854h() {
        }

        @Override // m30.InterfaceC37622d
        /* renamed from: m */
        public void mo23858m(View view, int adapterPosition) {
            final UnitItem unitItem;
            if (UnitListActivity.this.f59936g.getItemCount() == 1 || (unitItem = (UnitItem) UnitListActivity.this.f59936g.getItem(adapterPosition)) == null) {
                return;
            }
            PopupMenu popupMenu = new PopupMenu(UnitListActivity.this, view);
            if (adapterPosition > 0) {
                popupMenu.getMenu().add(C8207R.string.personinfo_unit_default);
            }
            popupMenu.getMenu().add(C8207R.string.common_menu_delete);
            popupMenu.setGravity(GravityCompat.END);
            popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() { // from class: mj.i
                @Override // androidx.appcompat.widget.PopupMenu.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem menuItem) {
                    return UnitListActivity.C16854h.m65260a(this.f139325a, unitItem, menuItem);
                }
            });
            popupMenu.show();
        }

        /* renamed from: a */
        public static /* synthetic */ boolean m65260a(C16854h c16854h, UnitItem unitItem, MenuItem menuItem) {
            c16854h.getClass();
            if (Objects.equals(menuItem.getTitle(), UnitListActivity.this.getString(C8207R.string.personinfo_unit_default))) {
                UnitListActivity.this.m65254s5(unitItem);
                return true;
            }
            if (Objects.equals(menuItem.getTitle(), UnitListActivity.this.getString(C8207R.string.common_menu_delete))) {
                UnitListActivity.this.m65256u5(unitItem);
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.ui.UnitListActivity$i */
    public class C16855i implements Observer<ResponseResult> {
        public C16855i() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(ResponseResult result) {
            int i11;
            if (result.getResult() == 1 && result.getData() != null) {
                List list = (List) result.getData();
                ActionView rightAction = UnitListActivity.this.f59930a.getRightAction();
                if (list != null && !list.isEmpty()) {
                    i11 = 0;
                } else {
                    i11 = 8;
                }
                rightAction.setVisibility(i11);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.ui.UnitListActivity$j */
    public class C16856j implements Observer<ResponseResult<UnitAccountData>> {
        public C16856j() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ResponseResult<UnitAccountData> result) {
            if (result.getResult() == 1 && result.getData() != null) {
                List list = (List) UnitListActivity.this.f59935f.getValue();
                list.clear();
                List<UnitItem> fids = result.getData().getFids();
                if (fids != null) {
                    list.addAll(fids);
                    UnitListActivity.this.f59936g.notifyDataSetChanged();
                }
                UnitListActivity.this.f59935f.setValue(list);
            }
            UnitListActivity.this.m65255t5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.ui.UnitListActivity$k */
    public class DialogInterfaceOnClickListenerC16857k implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ UnitItem f59957a;

        public DialogInterfaceOnClickListenerC16857k(final UnitItem val$item) {
            this.f59957a = val$item;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            UnitListActivity.this.m65251l5(this.f59957a);
        }
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.topBar);
        this.f59930a = cToolbar;
        cToolbar.setTitle(C8207R.string.persioninfo_unit_my);
        this.f59930a.getRightAction().setText(C8207R.string.unit_delete_record);
        this.f59930a.getRightAction().setTextSize(15.0f);
        this.f59930a.getRightAction().setTextColor(Color.parseColor("#999999"));
        this.f59930a.getRightAction().setVisibility(8);
        this.f59930a.setOnActionClickListener(new C16849c());
        this.f59931b = (TextView) findViewById(C8207R.id.tvTips);
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) findViewById(C8207R.id.rvUnit);
        this.f59932c = swipeRecyclerView;
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(getApplication()));
        this.f59932c.setSwipeMenuCreator(this.f59941l);
        this.f59932c.setOnItemMenuClickListener(this.f59942m);
        this.f59932c.setOnItemLongClickListener(this.f59943n);
        UnitListAdapter unitListAdapter = new UnitListAdapter(this, this.f59935f.getValue());
        this.f59936g = unitListAdapter;
        this.f59932c.setAdapter(unitListAdapter);
        TextView textView = (TextView) findViewById(C8207R.id.tvAddUnit);
        this.f59933d = textView;
        textView.setOnClickListener(new ViewOnClickListenerC16850d());
        TextView textView2 = (TextView) findViewById(C8207R.id.tvTipsUnboundUnits);
        this.f59934e = textView2;
        textView2.setVisibility(8);
    }

    @Override // com.chaoxing.library.app.BaseActivity, android.app.Activity
    public void finish() {
        if (this.f59938i || this.f59939j || this.f59940k) {
            Intent intent = new Intent();
            Bundle bundle = new Bundle();
            bundle.putBoolean("isRefresh", true);
            intent.putExtras(bundle);
            setResult(-1, intent);
        }
        super.finish();
    }

    /* renamed from: l5 */
    public final void m65251l5(UnitItem item) {
        this.f59937h.m65276b(this, item).observe(this, new C16847a(item));
    }

    /* renamed from: n5 */
    public final void m65252n5() {
        this.f59937h.m65279e().observe(this, new C16856j());
    }

    @Override // com.chaoxing.library.app.BaseActivity, com.chaoxing.library.app.InterfaceC8100a
    public boolean onReceiveMessage(int what, Bundle message) {
        if (what == 14720 && message != null) {
            try {
                String string = message.getString("value");
                if (!C26117w.m106867s(string) && C26117w.m106852d(C23252g.f85762o, new JSONObject(string).optString("typeflag"))) {
                    m65252n5();
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return true;
    }

    /* renamed from: q5 */
    public final void m65253q5() {
        startActivityForResult(new Intent(this, (Class<?>) DelUnitsActivity.class), f59929o);
    }

    /* renamed from: s5 */
    public final void m65254s5(UnitItem unit) {
        this.f59937h.m65281g(unit).observe(this, new C16848b(unit));
    }

    /* renamed from: u5 */
    public final void m65256u5(UnitItem item) {
        new CustomerDialog(this).m24883z(C8207R.string.person_delUnit_tip).m24867L(C8207R.string.comment_delete, new DialogInterfaceOnClickListenerC16857k(item)).m24862G(C8207R.string.cancel, null).show();
    }

    private void initData() {
        ArrayList parcelableArrayList;
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            parcelableArrayList = extras.getParcelableArrayList("unitList");
        } else {
            parcelableArrayList = null;
        }
        if (parcelableArrayList != null && !parcelableArrayList.isEmpty()) {
            List<UnitItem> value = this.f59935f.getValue();
            value.addAll(parcelableArrayList);
            this.f59935f.setValue(value);
            this.f59936g.notifyDataSetChanged();
            m65255t5();
        } else {
            m65252n5();
        }
        this.f59937h.m65277c(this).observe(this, new C16855i());
        this.f59935f.observe(this, new Observer() { // from class: mj.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f139324a.f59931b.setVisibility(((List) obj).size() > 1 ? 0 : 8);
            }
        });
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: j5 */
    public final void m65250j5() {
        C35166f.m139693b();
        String strM87229r3 = C21883s.m87229r3();
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(strM87229r3);
        webViewerParams.setUseClientTool(1);
        webViewerParams.setScalability(false);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Bundle extras;
        ArrayList parcelableArrayList;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 39312 && resultCode == -1 && (extras = data.getExtras()) != null && (parcelableArrayList = extras.getParcelableArrayList("recoverdUnits")) != null && !parcelableArrayList.isEmpty()) {
            List<UnitItem> value = this.f59935f.getValue();
            value.addAll(parcelableArrayList);
            this.f59935f.setValue(value);
            this.f59936g.notifyDataSetChanged();
            this.f59939j = true;
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.layout_my_unit);
        initView();
        this.f59937h = (PersonViewModel) new ViewModelProvider(this).get(PersonViewModel.class);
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

    /* renamed from: t5 */
    public final void m65255t5() {
        this.f59934e.setText(C38122a.m156914g().m156915a(getString(C8207R.string.person_unbound_units)).m156916b(C38123b.m156923c(getString(C8207R.string.person_unbound_units_add_unit)).m156927b(new C16851e(), 33).m156928c()).m156917c());
        this.f59934e.setMovementMethod(LinkMovementMethod.getInstance());
        int i11 = 0;
        this.f59934e.setHighlightColor(0);
        TextView textView = this.f59934e;
        if (!this.f59935f.getValue().isEmpty()) {
            i11 = 8;
        }
        textView.setVisibility(i11);
    }
}
