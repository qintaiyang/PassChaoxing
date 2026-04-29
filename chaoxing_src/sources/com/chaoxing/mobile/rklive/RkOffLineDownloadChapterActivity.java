package com.chaoxing.mobile.rklive;

import android.graphics.Paint;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.webkit.layer.StorageUnit;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26099e;
import com.liulishuo.okdownload.StatusUtil;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import m30.C37624f;
import m30.C37625g;
import m30.C37627i;
import m30.InterfaceC37621c;
import m30.InterfaceC37623e;
import m30.InterfaceC37626h;
import p010a9.C0114d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RkOffLineDownloadChapterActivity extends BaseActivity {

    /* renamed from: a */
    public int f80018a;

    /* renamed from: b */
    public CToolbar f80019b;

    /* renamed from: c */
    public TextView f80020c;

    /* renamed from: d */
    public TextView f80021d;

    /* renamed from: e */
    public SwipeRecyclerView f80022e;

    /* renamed from: f */
    public C21742p1 f80023f;

    /* renamed from: g */
    public final List<RkChapterEntity> f80024g = new ArrayList();

    /* renamed from: h */
    public final Paint f80025h = new Paint();

    /* renamed from: i */
    public InterfaceC37623e f80026i = new C21671c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.RkOffLineDownloadChapterActivity$a */
    public class C21669a implements InterfaceC37626h {
        public C21669a() {
        }

        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public void mo23860a(C37624f swipeLeftMenu, C37624f swipeRightMenu, int viewType) {
            RkOffLineDownloadChapterActivity rkOffLineDownloadChapterActivity = RkOffLineDownloadChapterActivity.this;
            swipeRightMenu.m154641a(rkOffLineDownloadChapterActivity.m85856e5(rkOffLineDownloadChapterActivity.getString(C25727R.string.common_delete), RkOffLineDownloadChapterActivity.this.getResources().getColor(C8207R.color.common_delete)));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.RkOffLineDownloadChapterActivity$b */
    public class C21670b implements InterfaceC37621c {
        public C21670b() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View itemView, int position) {
            if (CommonUtils.isFastClick(C23470c.f86893b)) {
                return;
            }
            RkChapterEntity rkChapterEntity = (RkChapterEntity) RkOffLineDownloadChapterActivity.this.f80024g.get(position);
            if (rkChapterEntity.getDownloadStatus() != StatusUtil.Status.COMPLETED.ordinal()) {
                C6518a.m23605j(RkOffLineDownloadChapterActivity.this, C8207R.string.cc_download_undone).m23623s();
                return;
            }
            Rk46LocalParams rk46LocalParams = new Rk46LocalParams();
            rk46LocalParams.setCourseId(RkOffLineDownloadChapterActivity.this.f80018a + "");
            rk46LocalParams.setChapterId(rkChapterEntity.getId() + "");
            rk46LocalParams.setFilePath(rkChapterEntity.getFilePath());
            rk46LocalParams.setCourseName(rkChapterEntity.getCourseName());
            rk46LocalParams.setSubRoomId(rkChapterEntity.getSubRoomId());
            C21727k1.m86035k(RkOffLineDownloadChapterActivity.this, rk46LocalParams);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.RkOffLineDownloadChapterActivity$c */
    public class C21671c implements InterfaceC37623e {
        public C21671c() {
        }

        @Override // m30.InterfaceC37623e
        /* renamed from: a7 */
        public void mo23861a7(C37625g menuBridge, int position) throws InterruptedException {
            RkChapterEntity rkChapterEntity = (RkChapterEntity) RkOffLineDownloadChapterActivity.this.f80024g.get(position);
            int courseId = rkChapterEntity.getCourseId();
            RkOffLineDownloadChapterActivity.this.f80024g.remove(rkChapterEntity);
            RkOffLineDownloadChapterActivity.this.f80023f.notifyDataSetChanged();
            RkOffLineDownloadChapterActivity.this.m85858g5();
            if (!TextUtils.isEmpty(rkChapterEntity.getFilePath())) {
                C26099e.m106604b(new File(rkChapterEntity.getFilePath() + ".zip"));
                C26099e.m106604b(new File(rkChapterEntity.getFilePath()));
            }
            C21704d.m85979l(RkOffLineDownloadChapterActivity.this).m85983j(AccountManager.m97946E().m97969F().getPuid(), rkChapterEntity.getCourseId() + "", rkChapterEntity.getId() + "");
            List<RkChapterEntity> listM85985m = C21704d.m85979l(RkOffLineDownloadChapterActivity.this).m85985m("puid=" + AccountManager.m97946E().m97969F().getPuid() + " and " + C21760v1.f80264f + "=" + courseId);
            if (listM85985m == null || listM85985m.isEmpty()) {
                C21710f.m85989l(RkOffLineDownloadChapterActivity.this).m85993j(AccountManager.m97946E().m97969F().getPuid(), String.valueOf(courseId));
            }
            menuBridge.m154649a();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.RkOffLineDownloadChapterActivity$d */
    public class C21672d implements CToolbar.InterfaceC8173c {
        public C21672d() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == RkOffLineDownloadChapterActivity.this.f80019b.getLeftAction()) {
                RkOffLineDownloadChapterActivity.this.finish();
            }
        }
    }

    /* renamed from: c5 */
    private void m85855c5() {
        this.f80020c.setText(getResources().getString(C8207R.string.cc_current_space) + StorageUnit.BYTES.toGigabytesF(C0114d.m576a(this)) + "G");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e5 */
    public C37627i m85856e5(String menu, int backgroundColor) {
        this.f80025h.setTextSize(C6514d.m23595d(this, 16.0f));
        return new C37627i(this).m154664m(backgroundColor).m154670s(menu).m154672u(-1).m154674w(16).m154677z((int) (((int) this.f80025h.measureText(menu)) + C6514d.m23592a(this, 24.0f))).m154666o(-1);
    }

    /* renamed from: f5 */
    private void m85857f5() {
        this.f80019b.setOnActionClickListener(new C21672d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g5 */
    public void m85858g5() {
        if (this.f80024g.isEmpty()) {
            this.f80021d.setVisibility(0);
            this.f80022e.setVisibility(8);
        } else {
            this.f80021d.setVisibility(8);
            this.f80022e.setVisibility(0);
        }
        m85855c5();
    }

    private void initData() throws Throwable {
        List<RkChapterEntity> listM85986n = C21704d.m85979l(this).m85986n("puid=" + AccountManager.m97946E().m97969F().getPuid() + " and " + C21760v1.f80264f + "=" + this.f80018a + " and " + C21760v1.f80272n + "=2 and " + C21760v1.f80284z + "=1", C21760v1.f80273o);
        this.f80024g.clear();
        this.f80024g.addAll(listM85986n);
        this.f80023f.notifyDataSetChanged();
        m85858g5();
    }

    private void init() {
        initView();
        m85857f5();
    }

    private void initView() {
        this.f80018a = getIntent().getIntExtra("courseId", 0);
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.title_bar);
        this.f80019b = cToolbar;
        cToolbar.setTitle(C8207R.string.cc_download_course);
        this.f80020c = (TextView) findViewById(C8207R.id.remaining_space);
        m85855c5();
        TextView textView = (TextView) findViewById(C8207R.id.empty_view);
        this.f80021d = textView;
        textView.setVisibility(8);
        this.f80022e = (SwipeRecyclerView) findViewById(C8207R.id.chapter_list);
        this.f80022e.setLayoutManager(new LinearLayoutManager(this));
        this.f80022e.setSwipeMenuCreator(new C21669a());
        this.f80022e.setOnItemClickListener(new C21670b());
        this.f80022e.setOnItemMenuClickListener(this.f80026i);
        C21742p1 c21742p1 = new C21742p1(this.f80024g);
        this.f80023f = c21742p1;
        this.f80022e.setAdapter(c21742p1);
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
        setContentView(C8207R.layout.activity_rk_download_course);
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
    public void onResume() throws Throwable {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        initData();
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
