package com.chaoxing.mobile.login.p231ui;

import android.content.Intent;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.login.personalInfo.UnitItem;
import com.chaoxing.mobile.login.viewmodel.PersonViewModel;
import com.chaoxing.mobile.main.branch.model.ResponseResult;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.List;
import m30.C37624f;
import m30.C37625g;
import m30.C37627i;
import m30.InterfaceC37623e;
import m30.InterfaceC37626h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DelUnitsActivity extends BaseActivity {

    /* renamed from: a */
    public CToolbar f59860a;

    /* renamed from: b */
    public SwipeRecyclerView f59861b;

    /* renamed from: e */
    public DelUnitAdapter f59864e;

    /* renamed from: f */
    public PersonViewModel f59865f;

    /* renamed from: c */
    public List<UnitItem> f59862c = new ArrayList();

    /* renamed from: d */
    public ArrayList<UnitItem> f59863d = new ArrayList<>();

    /* renamed from: g */
    public InterfaceC37626h f59866g = new C16829b();

    /* renamed from: h */
    public Paint f59867h = new Paint();

    /* renamed from: i */
    public InterfaceC37623e f59868i = new C16830c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.ui.DelUnitsActivity$a */
    public class C16828a implements CToolbar.InterfaceC8173c {
        public C16828a() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar cToolbar, View view) {
            DelUnitsActivity.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.ui.DelUnitsActivity$b */
    public class C16829b implements InterfaceC37626h {
        public C16829b() {
        }

        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public void mo23860a(C37624f leftMenu, C37624f rightMenu, int position) {
            DelUnitsActivity delUnitsActivity = DelUnitsActivity.this;
            rightMenu.m154641a(delUnitsActivity.m65182b5(delUnitsActivity.getString(C8207R.string.recover), DelUnitsActivity.this.getResources().getColor(C8207R.color.public_swipe_menu_red)));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.ui.DelUnitsActivity$c */
    public class C16830c implements InterfaceC37623e {
        public C16830c() {
        }

        @Override // m30.InterfaceC37623e
        /* renamed from: a7 */
        public void mo23861a7(C37625g menuBridge, int position) {
            int iM154651c = menuBridge.m154651c();
            UnitItem unitItem = (UnitItem) DelUnitsActivity.this.f59864e.getItem(position);
            if (iM154651c == 0) {
                DelUnitsActivity.this.m65184e5(unitItem);
            }
            menuBridge.m154649a();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.ui.DelUnitsActivity$d */
    public class C16831d implements Observer<ResponseResult> {
        public C16831d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ResponseResult result) {
            if (result.getResult() == 1 && result.getData() != null) {
                DelUnitsActivity.this.f59862c.clear();
                List list = (List) result.getData();
                if (list != null) {
                    DelUnitsActivity.this.f59862c.addAll(list);
                    DelUnitsActivity.this.f59864e.notifyDataSetChanged();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.ui.DelUnitsActivity$e */
    public class C16832e implements Observer<ResponseResult> {

        /* renamed from: a */
        public final /* synthetic */ UnitItem f59873a;

        public C16832e(final UnitItem val$item) {
            this.f59873a = val$item;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ResponseResult result) {
            if (result.getResult() == 1) {
                DelUnitsActivity.this.f59862c.remove(this.f59873a);
                DelUnitsActivity.this.f59864e.notifyDataSetChanged();
                DelUnitsActivity.this.f59863d.add(this.f59873a);
                if (DelUnitsActivity.this.f59862c.isEmpty()) {
                    DelUnitsActivity.this.finish();
                    return;
                }
                return;
            }
            C6518a.m23606k(DelUnitsActivity.this, result.getMsg()).m23623s();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b5 */
    public C37627i m65182b5(String menu, int backgroundColor) {
        this.f59867h.setTextSize(C6514d.m23595d(this, 16.0f));
        return new C37627i(this).m154664m(backgroundColor).m154670s(menu).m154672u(-1).m154674w(16).m154677z((int) (((int) this.f59867h.measureText(menu)) + C6514d.m23592a(this, 24.0f))).m154666o(-1);
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.topBar);
        this.f59860a = cToolbar;
        cToolbar.setTitle(C8207R.string.persioninfo_del_unit);
        this.f59860a.setOnActionClickListener(new C16828a());
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) findViewById(C8207R.id.rvUnit);
        this.f59861b = swipeRecyclerView;
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(getApplication()));
        this.f59861b.setSwipeMenuCreator(this.f59866g);
        this.f59861b.setOnItemMenuClickListener(this.f59868i);
        DelUnitAdapter delUnitAdapter = new DelUnitAdapter(getApplication(), this.f59862c);
        this.f59864e = delUnitAdapter;
        this.f59861b.setAdapter(delUnitAdapter);
    }

    /* renamed from: c5 */
    public final void m65183c5() {
        this.f59865f.m65277c(this).observe(this, new C16831d());
    }

    /* renamed from: e5 */
    public final void m65184e5(UnitItem item) {
        this.f59865f.m65280f(this, item.getRecoverId() + "").observe(this, new C16832e(item));
    }

    @Override // com.chaoxing.library.app.BaseActivity, android.app.Activity
    public void finish() {
        if (!this.f59863d.isEmpty()) {
            Intent intent = new Intent();
            Bundle bundle = new Bundle();
            bundle.putBoolean("isRecoverdAllUnit", this.f59862c.isEmpty());
            bundle.putParcelableArrayList("recoverdUnits", this.f59863d);
            intent.putExtras(bundle);
            setResult(-1, intent);
        }
        super.finish();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.layout_delete_unit);
        initView();
        this.f59865f = (PersonViewModel) new ViewModelProvider(this).get(PersonViewModel.class);
        m65183c5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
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
