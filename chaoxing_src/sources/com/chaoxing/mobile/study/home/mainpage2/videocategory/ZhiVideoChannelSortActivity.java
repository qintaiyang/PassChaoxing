package com.chaoxing.mobile.study.home.mainpage2.videocategory;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.lib_calculator.C7649b;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.home.mainpage2.sort.CommonSortAdapter;
import com.chaoxing.mobile.study.home.mainpage2.sort.CommonSortItemTouchHelperCallback;
import com.chaoxing.mobile.study.home.mainpage2.video.MainZhiVideoFragment;
import com.chaoxing.mobile.study.home.mainpage2.video.bean.VideoLabel;
import com.chaoxing.mobile.study.home.mainpage2.video.repository.C22514a;
import com.chaoxing.mobile.study.home.mainpage2.videocategory.ZhiVideoChannelSortActivity;
import com.chaoxing.mobile.study.home.mainpage2.videocategory.adapter.ZhiVideoChannelSortAdapter;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import de.C32518b;
import java.util.List;
import m30.InterfaceC37621c;
import org.greenrobot.eventbus.EventBus;
import p1119yd.C41628a;
import sn.C40075a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ZhiVideoChannelSortActivity extends BaseActivity implements InterfaceC37621c, CToolbar.InterfaceC8173c {

    /* renamed from: g */
    public static List<VideoLabel> f83087g;

    /* renamed from: a */
    public CToolbar f83088a;

    /* renamed from: b */
    public View f83089b;

    /* renamed from: c */
    public SwipeRecyclerView f83090c;

    /* renamed from: d */
    public ZhiVideoChannelSortAdapter f83091d;

    /* renamed from: e */
    public ItemTouchHelper f83092e;

    /* renamed from: f */
    public final CommonSortAdapter.InterfaceC22493a f83093f = new C22522a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.videocategory.ZhiVideoChannelSortActivity$a */
    public class C22522a implements CommonSortAdapter.InterfaceC22493a {
        public C22522a() {
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.sort.CommonSortAdapter.InterfaceC22493a
        /* renamed from: a */
        public void mo89577a(RecyclerView.ViewHolder holder) {
            if (ZhiVideoChannelSortActivity.this.f83092e != null) {
                ZhiVideoChannelSortActivity.this.f83092e.startDrag(holder);
            }
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.sort.CommonSortAdapter.InterfaceC22493a
        /* renamed from: i */
        public void mo89578i() {
            ZhiVideoChannelSortActivity.this.f83088a.getRightAction().setVisibility(0);
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        f83087g = null;
        super.onDestroy();
    }

    /* renamed from: X4 */
    private void m89946X4() {
        TextView textView = new TextView(this);
        textView.setTextSize(2, 14.0f);
        textView.setTextColor(Color.parseColor("#B3B3B3"));
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(17);
        textView.setText("点击右侧三横拖动排序");
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -2);
        layoutParams.height = (int) C6514d.m23592a(this, 36.0f);
        textView.setLayoutParams(layoutParams);
        this.f83090c.m131410c(textView);
    }

    /* renamed from: b5 */
    private void m89947b5() {
        this.f83089b.setVisibility(8);
    }

    /* renamed from: c5 */
    private void m89948c5() {
        this.f83088a.setOnActionClickListener(this);
        this.f83091d.m89800n(this.f83093f);
    }

    /* renamed from: e5 */
    private void m89949e5() {
        this.f83089b.setVisibility(0);
    }

    /* renamed from: f5 */
    public static void m89950f5(Context context, List<VideoLabel> labelList) {
        f83087g = labelList;
        context.startActivity(new Intent(context, (Class<?>) ZhiVideoChannelSortActivity.class));
    }

    private void initData() {
        this.f83091d.m89962r(f83087g);
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.toolbar);
        this.f83088a = cToolbar;
        cToolbar.setTitle("分类排序");
        this.f83088a.getRightAction().setText(C7649b.f24733I);
        this.f83088a.getRightAction().setVisibility(8);
        this.f83089b = findViewById(C8207R.id.view_loading);
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) findViewById(C8207R.id.rv_sort);
        this.f83090c = swipeRecyclerView;
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.f83090c.setOnItemClickListener(this);
        m89946X4();
        ZhiVideoChannelSortAdapter zhiVideoChannelSortAdapter = new ZhiVideoChannelSortAdapter(this);
        this.f83091d = zhiVideoChannelSortAdapter;
        this.f83090c.setAdapter(zhiVideoChannelSortAdapter);
        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(new CommonSortItemTouchHelperCallback(this.f83091d, 1));
        this.f83092e = itemTouchHelper;
        itemTouchHelper.attachToRecyclerView(this.f83090c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: T4 */
    public static /* synthetic */ void m89943T4(ZhiVideoChannelSortActivity zhiVideoChannelSortActivity, C32518b c32518b) {
        T t11;
        zhiVideoChannelSortActivity.getClass();
        if (c32518b.m132375f()) {
            zhiVideoChannelSortActivity.m89949e5();
            return;
        }
        zhiVideoChannelSortActivity.m89947b5();
        if (c32518b.m132373d()) {
            C6518a.m23606k(zhiVideoChannelSortActivity, C41628a.m168537a(c32518b.f125856d)).m23623s();
            return;
        }
        if (c32518b.m132376g() && (t11 = c32518b.f125855c) != 0) {
            if (((DataModel) t11).getResult() == 1) {
                EventBus.getDefault().post(new C40075a(zhiVideoChannelSortActivity.f83091d.m89960p()));
                zhiVideoChannelSortActivity.onBackPressed();
            } else {
                C6518a.m23606k(zhiVideoChannelSortActivity, ((DataModel) c32518b.f125855c).getErrorMsg()).m23623s();
            }
        }
    }

    /* renamed from: a5 */
    public final void m89951a5() {
        m89949e5();
        Account accountM97969F = AccountManager.m97946E().m97969F();
        C22514a.m89906d().m89916m(accountM97969F.getPuid(), MainZhiVideoFragment.f82983s, this.f83091d.m89961q()).observe(this, new Observer() { // from class: sn.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ZhiVideoChannelSortActivity.m89943T4(this.f146073a, (C32518b) obj);
            }
        });
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
    public void onActionClick(CToolbar cToolbar, View view) {
        if (view == cToolbar.getLeftAction()) {
            onBackPressed();
        } else if (view == cToolbar.getRightAction()) {
            m89951a5();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_main_video_channel_sort);
        initView();
        m89948c5();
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

    @Override // m30.InterfaceC37621c
    /* renamed from: a */
    public void mo20919a(View view, int adapterPosition) {
    }
}
