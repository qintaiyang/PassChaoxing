package com.chaoxing.mobile.study.home.mainpage2.microread.channel;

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
import androidx.lifecycle.ViewModelProvider;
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
import com.chaoxing.mobile.study.home.mainpage.bean.ChannelItem;
import com.chaoxing.mobile.study.home.mainpage2.microread.channel.MicroReadChannelSortActivity;
import com.chaoxing.mobile.study.home.mainpage2.microread.channel.adapter.MicroReadChannelSortAdapter;
import com.chaoxing.mobile.study.home.mainpage2.microread.channel.viewmodel.MicroReadChannelSortViewModel;
import com.chaoxing.mobile.study.home.mainpage2.sort.CommonSortAdapter;
import com.chaoxing.mobile.study.home.mainpage2.sort.CommonSortItemTouchHelperCallback;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.List;
import kn.C35321a;
import org.greenrobot.eventbus.EventBus;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MicroReadChannelSortActivity extends BaseActivity {

    /* renamed from: j */
    public static List<ChannelItem> f82777j;

    /* renamed from: a */
    public CToolbar f82778a;

    /* renamed from: b */
    public View f82779b;

    /* renamed from: c */
    public SwipeRecyclerView f82780c;

    /* renamed from: d */
    public MicroReadChannelSortAdapter f82781d;

    /* renamed from: e */
    public ItemTouchHelper f82782e;

    /* renamed from: f */
    public MicroReadChannelSortViewModel f82783f;

    /* renamed from: g */
    public final Observer<DataModel<String>> f82784g = new C22452a();

    /* renamed from: h */
    public final CToolbar.InterfaceC8173c f82785h = new CToolbar.InterfaceC8173c() { // from class: hn.a
        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public final void onActionClick(CToolbar cToolbar, View view) {
            MicroReadChannelSortActivity.m89564T4(this.f128755a, cToolbar, view);
        }
    };

    /* renamed from: i */
    public final CommonSortAdapter.InterfaceC22493a f82786i = new C22453b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.microread.channel.MicroReadChannelSortActivity$a */
    public class C22452a implements Observer<DataModel<String>> {
        public C22452a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable DataModel<String> dataModel) {
            MicroReadChannelSortActivity.this.m89569e5();
            if (dataModel == null) {
                C6518a.m23606k(MicroReadChannelSortActivity.this, "排序失败").m23623s();
            } else if (dataModel.getResult() != 1) {
                C6518a.m23606k(MicroReadChannelSortActivity.this, dataModel.getErrorMsg()).m23623s();
            } else {
                EventBus.getDefault().post(new C35321a(MicroReadChannelSortActivity.this.f82781d.m89585q()));
                MicroReadChannelSortActivity.this.onBackPressed();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.microread.channel.MicroReadChannelSortActivity$b */
    public class C22453b implements CommonSortAdapter.InterfaceC22493a {
        public C22453b() {
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.sort.CommonSortAdapter.InterfaceC22493a
        /* renamed from: a */
        public void mo89577a(RecyclerView.ViewHolder holder) {
            if (MicroReadChannelSortActivity.this.f82782e != null) {
                MicroReadChannelSortActivity.this.f82782e.startDrag(holder);
            }
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.sort.CommonSortAdapter.InterfaceC22493a
        /* renamed from: i */
        public void mo89578i() {
            MicroReadChannelSortActivity.this.f82778a.getRightAction().setVisibility(0);
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        f82777j = null;
        super.onDestroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e5 */
    public void m89569e5() {
        this.f82779b.setVisibility(8);
    }

    /* renamed from: f5 */
    private void m89570f5() {
        this.f82780c.setLayoutManager(new LinearLayoutManager(this));
        this.f82780c.m131410c(m89574c5());
        MicroReadChannelSortAdapter microReadChannelSortAdapter = new MicroReadChannelSortAdapter();
        this.f82781d = microReadChannelSortAdapter;
        microReadChannelSortAdapter.m89800n(this.f82786i);
        this.f82780c.setAdapter(this.f82781d);
        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(new CommonSortItemTouchHelperCallback(this.f82781d, 1));
        this.f82782e = itemTouchHelper;
        itemTouchHelper.attachToRecyclerView(this.f82780c);
    }

    /* renamed from: h5 */
    private void m89571h5() {
        this.f82779b.setVisibility(0);
    }

    /* renamed from: i5 */
    public static void m89572i5(Context context, List<ChannelItem> channelList) {
        f82777j = channelList;
        context.startActivity(new Intent(context, (Class<?>) MicroReadChannelSortActivity.class));
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.toolbar);
        this.f82778a = cToolbar;
        cToolbar.setOnActionClickListener(this.f82785h);
        this.f82779b = findViewById(C8207R.id.view_loading);
        this.f82780c = (SwipeRecyclerView) findViewById(C8207R.id.rv_sort);
    }

    /* renamed from: c5 */
    public final View m89574c5() {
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
        return textView;
    }

    /* renamed from: g5 */
    public final void m89575g5() {
        this.f82778a.setTitle("分类排序");
        this.f82778a.getRightAction().setText(C7649b.f24733I);
        this.f82778a.getRightAction().setVisibility(8);
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m89564T4(MicroReadChannelSortActivity microReadChannelSortActivity, CToolbar cToolbar, View view) {
        microReadChannelSortActivity.getClass();
        if (view == cToolbar.getLeftAction()) {
            microReadChannelSortActivity.onBackPressed();
        } else if (view == cToolbar.getRightAction()) {
            microReadChannelSortActivity.m89573b5();
        }
    }

    private void init() {
        m89575g5();
        m89570f5();
        this.f82783f.m89588b().observe(this, this.f82784g);
        this.f82781d.m89586r(f82777j);
    }

    /* renamed from: b5 */
    public final void m89573b5() {
        m89571h5();
        this.f82783f.m89589c(this.f82781d.m89584p());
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
        setContentView(C8207R.layout.activity_micro_read_sort);
        this.f82783f = (MicroReadChannelSortViewModel) new ViewModelProvider(this).get(MicroReadChannelSortViewModel.class);
        initView();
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
