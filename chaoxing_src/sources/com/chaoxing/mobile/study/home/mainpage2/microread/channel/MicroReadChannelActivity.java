package com.chaoxing.mobile.study.home.mainpage2.microread.channel;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.study.home.mainpage.bean.ChannelItem;
import com.chaoxing.mobile.study.home.mainpage.p253ui.C22303e;
import com.chaoxing.mobile.study.home.mainpage.p253ui.RecommendFilterActivity;
import com.chaoxing.mobile.study.home.mainpage2.microread.channel.adapter.MainpageChannelsAdapter;
import com.chaoxing.mobile.study.home.mainpage2.microread.channel.viewmodel.MicroReadChannelViewModel;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import kn.C35321a;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MicroReadChannelActivity extends BaseActivity implements MainpageChannelsAdapter.InterfaceC22455b, CToolbar.InterfaceC8173c {

    /* renamed from: a */
    public CToolbar f82765a;

    /* renamed from: b */
    public RecyclerView f82766b;

    /* renamed from: c */
    public View f82767c;

    /* renamed from: d */
    public View f82768d;

    /* renamed from: e */
    public MainpageChannelsAdapter f82769e;

    /* renamed from: f */
    public MicroReadChannelViewModel f82770f;

    /* renamed from: g */
    public final Observer<DataModel<List<ChannelItem>>> f82771g = new C22449a();

    /* renamed from: h */
    public final View.OnClickListener f82772h = new ViewOnClickListenerC22450b();

    /* renamed from: i */
    public final RecyclerView.ItemDecoration f82773i = new C22451c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.microread.channel.MicroReadChannelActivity$a */
    public class C22449a implements Observer<DataModel<List<ChannelItem>>> {
        public C22449a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable DataModel<List<ChannelItem>> dataModel) {
            MicroReadChannelActivity.this.f82767c.setVisibility(8);
            if (dataModel != null) {
                if (dataModel.getResult() == 1) {
                    MicroReadChannelActivity.this.f82769e.m89580o(dataModel.getData());
                } else {
                    MicroReadChannelActivity.this.f82768d.setVisibility(0);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.microread.channel.MicroReadChannelActivity$b */
    public class ViewOnClickListenerC22450b implements View.OnClickListener {
        public ViewOnClickListenerC22450b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            MicroReadChannelActivity.this.m89557a5();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.microread.channel.MicroReadChannelActivity$c */
    public class C22451c extends RecyclerView.ItemDecoration {
        public C22451c() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(@NonNull Rect outRect, @NonNull View view, @NonNull RecyclerView parent, @NonNull RecyclerView.State state) {
            if (parent.getLayoutManager() instanceof GridLayoutManager) {
                int iM23592a = (int) C6514d.m23592a(MicroReadChannelActivity.this, 11.0f);
                outRect.top = 0;
                outRect.bottom = 0;
                outRect.left = iM23592a;
                outRect.right = iM23592a;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a5 */
    public void m89557a5() {
        this.f82768d.setVisibility(8);
        this.f82767c.setVisibility(0);
        this.f82770f.m89592c();
    }

    /* renamed from: f5 */
    private void m89558f5() {
        this.f82765a.setTitle(C8207R.string.string_home_channel_list);
        this.f82765a.getRightAction().setActionText(C8207R.string.string_home_history_label);
        this.f82765a.getRightAction().setTextSize(15.0f);
        this.f82765a.getRightAction().setTextColor(Color.parseColor(WheelView.f45509w));
    }

    private void initView() {
        this.f82765a = (CToolbar) findViewById(C8207R.id.tb_top);
        this.f82766b = (RecyclerView) findViewById(C8207R.id.rv_list);
        this.f82767c = findViewById(C8207R.id.v_loading);
        View viewFindViewById = findViewById(C8207R.id.v_reload);
        this.f82768d = viewFindViewById;
        viewFindViewById.setOnClickListener(this.f82772h);
        this.f82765a.setOnActionClickListener(this);
        EventBus.getDefault().register(this);
    }

    /* renamed from: b5 */
    public final void m89559b5() {
        MicroReadChannelSortActivity.m89572i5(this, this.f82770f.m89593d());
    }

    /* renamed from: c5 */
    public final void m89560c5(ChannelItem selectedChannel, int selectedPosition) {
        Intent intent = new Intent(this, (Class<?>) RecommendFilterActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("channelTypes", this.f82770f.m89595f());
        bundle.putInt("selectedPosition", selectedPosition);
        bundle.putParcelable("selectedChannel", selectedChannel);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    /* renamed from: e5 */
    public final void m89561e5() {
        this.f82766b.setLayoutManager(new GridLayoutManager(this, 3));
        this.f82766b.addItemDecoration(this.f82773i);
        MainpageChannelsAdapter mainpageChannelsAdapter = new MainpageChannelsAdapter();
        this.f82769e = mainpageChannelsAdapter;
        this.f82766b.setAdapter(mainpageChannelsAdapter);
        this.f82769e.m89581p(this);
    }

    @Subscribe
    public void onReceiveChannelChangeEvent(C35321a event) {
        List<ChannelItem> list;
        if (event == null || (list = event.f133356a) == null) {
            return;
        }
        this.f82770f.m89596g(list);
    }

    private void init() {
        m89558f5();
        m89561e5();
        this.f82770f.m89594e().observe(this, this.f82771g);
        m89557a5();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
    public void onActionClick(CToolbar cToolbar, View view) {
        if (view == cToolbar.getLeftAction()) {
            finish();
        } else if (view == cToolbar.getRightAction()) {
            C22303e.m88774c(this);
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.layout_mainpage_channels);
        this.f82770f = (MicroReadChannelViewModel) new ViewModelProvider(this).get(MicroReadChannelViewModel.class);
        initView();
        init();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        EventBus.getDefault().unregister(this);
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

    @Override // com.chaoxing.mobile.study.home.mainpage2.microread.channel.adapter.MainpageChannelsAdapter.InterfaceC22455b
    /* renamed from: x3 */
    public void mo89562x3(ChannelItem item, int position) {
        if (item.getId() == Integer.MAX_VALUE) {
            m89559b5();
        } else {
            m89560c5(item, position);
        }
    }
}
