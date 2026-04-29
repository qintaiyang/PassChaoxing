package com.chaoxing.mobile.rklive;

import android.graphics.Paint;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.webkit.layer.StorageUnit;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26099e;
import com.liulishuo.okdownload.C28854g;
import com.liulishuo.okdownload.StatusUtil;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import m30.C37624f;
import m30.C37625g;
import m30.C37627i;
import m30.InterfaceC37623e;
import m30.InterfaceC37626h;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p010a9.C0114d;
import p925rl.C39583a;
import p925rl.C39584b;
import p925rl.C39585c;
import p925rl.C39586d;
import p925rl.C39587e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RkDownloadManagerActivity extends BaseActivity {

    /* renamed from: a */
    public CToolbar f79838a;

    /* renamed from: b */
    public TextView f79839b;

    /* renamed from: c */
    public TextView f79840c;

    /* renamed from: d */
    public SwipeRecyclerView f79841d;

    /* renamed from: e */
    public C21716h f79842e;

    /* renamed from: h */
    public RkChapterEntity f79845h;

    /* renamed from: f */
    public final List<RkChapterEntity> f79843f = new ArrayList();

    /* renamed from: g */
    public final Handler f79844g = new Handler();

    /* renamed from: i */
    public InterfaceC37623e f79846i = new C21630c();

    /* renamed from: j */
    public final Paint f79847j = new Paint();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.RkDownloadManagerActivity$a */
    public class C21628a implements InterfaceC37626h {
        public C21628a() {
        }

        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public void mo23860a(C37624f swipeLeftMenu, C37624f swipeRightMenu, int viewType) {
            RkDownloadManagerActivity rkDownloadManagerActivity = RkDownloadManagerActivity.this;
            swipeRightMenu.m154641a(rkDownloadManagerActivity.m85582g5(rkDownloadManagerActivity.getString(C25727R.string.common_delete), RkDownloadManagerActivity.this.getResources().getColor(C8207R.color.common_delete)));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.RkDownloadManagerActivity$b */
    public class C21629b implements CToolbar.InterfaceC8173c {
        public C21629b() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == RkDownloadManagerActivity.this.f79838a.getLeftAction()) {
                RkDownloadManagerActivity.this.finish();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.RkDownloadManagerActivity$c */
    public class C21630c implements InterfaceC37623e {
        public C21630c() {
        }

        @Override // m30.InterfaceC37623e
        /* renamed from: a7 */
        public void mo23861a7(C37625g menuBridge, int position) throws InterruptedException {
            RkDownloadManagerActivity rkDownloadManagerActivity = RkDownloadManagerActivity.this;
            rkDownloadManagerActivity.f79845h = (RkChapterEntity) rkDownloadManagerActivity.f79843f.get(position);
            if (C21757u1.m86091e(RkDownloadManagerActivity.this.f79845h.getTag())) {
                C6518a.m23605j(RkDownloadManagerActivity.this.getApplicationContext(), C8207R.string.ys_unziping).m23623s();
                menuBridge.m154649a();
                return;
            }
            if (RkDownloadManagerActivity.this.f79845h.isStartDownload() == 1) {
                EventBus.getDefault().post(new C39583a(RkDownloadManagerActivity.this.f79845h.getTag(), true));
            } else {
                RkDownloadManagerActivity rkDownloadManagerActivity2 = RkDownloadManagerActivity.this;
                rkDownloadManagerActivity2.m85587e5(rkDownloadManagerActivity2.f79845h);
            }
            menuBridge.m154649a();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.rklive.RkDownloadManagerActivity$d */
    public class RunnableC21631d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ C39584b val$event;

        public RunnableC21631d(final C39584b val$event) {
            this.val$event = val$event;
        }

        @Override // java.lang.Runnable
        public void run() throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (RkDownloadManagerActivity.this.f79845h != null && RkDownloadManagerActivity.this.f79845h.getTag().equals(this.val$event.m160569a())) {
                RkDownloadManagerActivity rkDownloadManagerActivity = RkDownloadManagerActivity.this;
                rkDownloadManagerActivity.m85587e5(rkDownloadManagerActivity.f79845h);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g5 */
    public C37627i m85582g5(String menu, int backgroundColor) {
        this.f79847j.setTextSize(C6514d.m23595d(this, 16.0f));
        return new C37627i(this).m154664m(backgroundColor).m154670s(menu).m154672u(-1).m154674w(16).m154677z((int) (((int) this.f79847j.measureText(menu)) + C6514d.m23592a(this, 24.0f))).m154666o(-1);
    }

    /* renamed from: h5 */
    private void m85583h5() {
        this.f79838a.setOnActionClickListener(new C21629b());
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.title_bar);
        this.f79838a = cToolbar;
        cToolbar.setTitle(C8207R.string.cc_download_manager);
        this.f79839b = (TextView) findViewById(C8207R.id.remaining_space);
        m85586c5();
        TextView textView = (TextView) findViewById(C8207R.id.empty_view);
        this.f79840c = textView;
        textView.setVisibility(8);
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) findViewById(C8207R.id.download_recycleview);
        this.f79841d = swipeRecyclerView;
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.f79841d.setSwipeMenuCreator(new C21628a());
        this.f79841d.setOnItemMenuClickListener(this.f79846i);
        C21716h c21716h = new C21716h(this, this.f79843f);
        this.f79842e = c21716h;
        this.f79841d.setAdapter(c21716h);
    }

    /* renamed from: c5 */
    public final void m85586c5() {
        this.f79839b.setText(getResources().getString(C8207R.string.cc_current_space) + StorageUnit.BYTES.toGigabytesF(C0114d.m576a(this)) + "G");
    }

    @Subscribe
    public void cancelDownloadResult(C39584b event) {
        this.f79844g.postDelayed(new RunnableC21631d(event), 500L);
    }

    /* renamed from: e5 */
    public final void m85587e5(RkChapterEntity entity) throws InterruptedException {
        this.f79843f.remove(entity);
        this.f79842e.notifyDataSetChanged();
        m85589l5();
        int courseId = entity.getCourseId();
        C21704d.m85979l(this).m85983j(AccountManager.m97946E().m97969F().getPuid(), entity.getCourseId() + "", entity.getId() + "");
        if (!TextUtils.isEmpty(entity.getFilePath())) {
            C26099e.m106604b(new File(entity.getFilePath() + ".zip"));
            C26099e.m106604b(new File(entity.getFilePath()));
        }
        List<RkChapterEntity> listM85985m = C21704d.m85979l(this).m85985m("puid=" + AccountManager.m97946E().m97969F().getPuid() + " and " + C21760v1.f80264f + "=" + courseId);
        if (listM85985m == null || listM85985m.isEmpty()) {
            C21710f.m85989l(this).m85993j(AccountManager.m97946E().m97969F().getPuid(), String.valueOf(courseId));
        }
    }

    /* renamed from: f5 */
    public final void m85588f5() throws InterruptedException {
        List<RkChapterEntity> listM85985m = C21704d.m85979l(this).m85985m("puid=" + AccountManager.m97946E().m97969F().getPuid() + " and " + C21760v1.f80272n + " !=2");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        ArrayList<RkChapterEntity> arrayList = new ArrayList();
        for (RkChapterEntity rkChapterEntity : listM85985m) {
            try {
                if (simpleDateFormat.parse(rkChapterEntity.getExpiryTime()).getTime() < System.currentTimeMillis()) {
                    arrayList.add(rkChapterEntity);
                }
            } catch (Exception e11) {
                C6335d.m22919d().mo22908e(C21707e.f80136a, (String) null, e11);
            }
        }
        for (RkChapterEntity rkChapterEntity2 : arrayList) {
            String filePath = rkChapterEntity2.getFilePath();
            if (!TextUtils.isEmpty(filePath)) {
                C26099e.m106604b(new File(filePath + ".zip"));
                C26099e.m106604b(new File(filePath));
            }
            C21704d.m85979l(this).m85983j(AccountManager.m97946E().m97969F().getPuid(), rkChapterEntity2.getCourseId() + "", rkChapterEntity2.getId() + "");
        }
    }

    /* renamed from: l5 */
    public final void m85589l5() {
        if (this.f79843f.isEmpty()) {
            this.f79840c.setVisibility(0);
            this.f79841d.setVisibility(8);
        } else {
            this.f79840c.setVisibility(8);
            this.f79841d.setVisibility(0);
        }
        m85586c5();
    }

    @Subscribe
    public void unZipError(C39586d event) {
        Iterator<RkChapterEntity> it = this.f79843f.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (it.next().getTag().equals(event.m160573a())) {
                it.remove();
                this.f79842e.notifyDataSetChanged();
                break;
            }
        }
        m85589l5();
    }

    @Subscribe
    public void unZipFinished(C39587e event) {
        Iterator<RkChapterEntity> it = this.f79843f.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (it.next().getTag().equals(event.m160574a())) {
                it.remove();
                this.f79842e.notifyDataSetChanged();
                break;
            }
        }
        m85589l5();
    }

    /* renamed from: i5 */
    private void m85584i5() {
        EventBus.getDefault().register(this);
    }

    private void init() throws Throwable {
        initView();
        m85583h5();
        initData();
        m85584i5();
    }

    private void initData() throws Throwable {
        m85588f5();
        List<RkChapterEntity> listM85986n = C21704d.m85979l(this).m85986n("puid=" + AccountManager.m97946E().m97969F().getPuid() + " and (" + C21760v1.f80272n + " !=2 or ( " + C21760v1.f80272n + "=2 and " + C21760v1.f80284z + "=0))", "course_id,id");
        this.f79843f.clear();
        this.f79843f.addAll(listM85986n);
        this.f79842e.notifyDataSetChanged();
        m85589l5();
    }

    /* renamed from: j5 */
    private void m85585j5() {
        EventBus.getDefault().unregister(this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) throws Throwable {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_rk_download_manager);
        init();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m85585j5();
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

    @Subscribe
    public void updateDownloadStatus(C39585c event) {
        boolean z11;
        C28854g c28854gM160571b = event.m160571b();
        long jM160570a = event.m160570a();
        long jM160572c = event.m160572c();
        String string = c28854gM160571b.m115274M().toString();
        for (RkChapterEntity rkChapterEntity : this.f79843f) {
            if (rkChapterEntity.getTag().equals(string)) {
                if (StatusUtil.m114979d(c28854gM160571b) != StatusUtil.Status.COMPLETED) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                rkChapterEntity.setEnable(z11);
                if (jM160570a > 0) {
                    rkChapterEntity.setCurrentSize(jM160570a);
                }
                if (jM160572c > 0) {
                    rkChapterEntity.setTotalSize(jM160572c);
                }
                if (!this.f79842e.m86014q()) {
                    this.f79842e.notifyDataSetChanged();
                }
            }
        }
        m85589l5();
    }
}
