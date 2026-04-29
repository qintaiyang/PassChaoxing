package com.chaoxing.mobile.rklive;

import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Paint;
import android.os.Bundle;
import android.os.Handler;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.webkit.layer.StorageUnit;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26099e;
import com.liulishuo.okdownload.StatusUtil;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import de.C32518b;
import de.C32535s;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import m30.C37624f;
import m30.C37625g;
import m30.C37627i;
import m30.InterfaceC37621c;
import m30.InterfaceC37623e;
import m30.InterfaceC37626h;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;
import p010a9.C0114d;
import p603gj.InterfaceC33361a;
import p925rl.C39583a;
import p925rl.C39584b;
import p925rl.C39586d;
import p925rl.C39587e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RkOffLineDownloadActivity extends BaseActivity {

    /* renamed from: a */
    public CToolbar f79997a;

    /* renamed from: b */
    public TextView f79998b;

    /* renamed from: c */
    public SwipeRecyclerView f79999c;

    /* renamed from: d */
    public C21739o1 f80000d;

    /* renamed from: e */
    public RkNoOffLineDownloadLayout f80001e;

    /* renamed from: f */
    public RkOffLineDownloadingLayout f80002f;

    /* renamed from: g */
    public View f80003g;

    /* renamed from: n */
    public boolean f80010n;

    /* renamed from: h */
    public final List<RkCourseInfoEntity> f80004h = new ArrayList();

    /* renamed from: i */
    public final Set<String> f80005i = new HashSet();

    /* renamed from: j */
    public final Handler f80006j = new Handler();

    /* renamed from: k */
    public final Paint f80007k = new Paint();

    /* renamed from: l */
    public InterfaceC37623e f80008l = new C21662c();

    /* renamed from: m */
    public String f80009m = "";

    /* renamed from: o */
    public boolean f80011o = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.RkOffLineDownloadActivity$a */
    public class C21660a implements InterfaceC37626h {
        public C21660a() {
        }

        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public void mo23860a(C37624f swipeLeftMenu, C37624f swipeRightMenu, int viewType) {
            RkOffLineDownloadActivity rkOffLineDownloadActivity = RkOffLineDownloadActivity.this;
            swipeRightMenu.m154641a(rkOffLineDownloadActivity.m85837w5(rkOffLineDownloadActivity.getString(C25727R.string.common_delete), C8207R.drawable.bg_cc_course_delete));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.RkOffLineDownloadActivity$b */
    public class C21661b implements InterfaceC37621c {
        public C21661b() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View itemView, int position) {
            RkCourseInfoEntity rkCourseInfoEntity = (RkCourseInfoEntity) RkOffLineDownloadActivity.this.f80004h.get(position);
            if (C21739o1.f80213c.equals(rkCourseInfoEntity.getRemainingTime()) || "0".equals(rkCourseInfoEntity.getRemainingTime())) {
                return;
            }
            Intent intent = new Intent(RkOffLineDownloadActivity.this, (Class<?>) RkOffLineDownloadChapterActivity.class);
            intent.putExtra("courseId", rkCourseInfoEntity.getId());
            RkOffLineDownloadActivity.this.startActivity(intent);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.RkOffLineDownloadActivity$c */
    public class C21662c implements InterfaceC37623e {
        public C21662c() {
        }

        @Override // m30.InterfaceC37623e
        /* renamed from: a7 */
        public void mo23861a7(C37625g menuBridge, int position) throws Throwable {
            RkCourseInfoEntity rkCourseInfoEntity = (RkCourseInfoEntity) RkOffLineDownloadActivity.this.f80004h.get(position);
            if (RkOffLineDownloadActivity.this.m85843t5(rkCourseInfoEntity)) {
                C6518a.m23605j(RkOffLineDownloadActivity.this.getApplicationContext(), C8207R.string.ys_unziping).m23623s();
                menuBridge.m154649a();
            }
            int id2 = rkCourseInfoEntity.getId();
            RkOffLineDownloadActivity.this.f80004h.remove(rkCourseInfoEntity);
            RkOffLineDownloadActivity.this.f80000d.notifyDataSetChanged();
            RkOffLineDownloadActivity.this.m85820H5();
            List listM85846x5 = RkOffLineDownloadActivity.this.m85846x5(id2);
            if (listM85846x5 == null || listM85846x5.isEmpty()) {
                RkOffLineDownloadActivity.this.m85844u5(id2);
                RkOffLineDownloadActivity.this.m85820H5();
                RkOffLineDownloadActivity.this.m85847y5();
            } else {
                Iterator it = listM85846x5.iterator();
                while (it.hasNext()) {
                    EventBus.getDefault().post(new C39583a((String) it.next(), true));
                }
            }
            menuBridge.m154649a();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.rklive.RkOffLineDownloadActivity$d */
    public class RunnableC21663d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ C39584b val$event;

        public RunnableC21663d(final C39584b val$event) {
            this.val$event = val$event;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            RkOffLineDownloadActivity.this.m85844u5(Integer.valueOf(this.val$event.m160569a().split("_")[0]).intValue());
            RkOffLineDownloadActivity.this.m85820H5();
            RkOffLineDownloadActivity.this.m85847y5();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.RkOffLineDownloadActivity$e */
    public class C21664e implements CToolbar.InterfaceC8173c {
        public C21664e() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == RkOffLineDownloadActivity.this.f79997a.getLeftAction()) {
                RkOffLineDownloadActivity.this.finish();
            } else if (view == RkOffLineDownloadActivity.this.f79997a.getRightAction()) {
                RkOffLineDownloadActivity.this.startActivity(new Intent(RkOffLineDownloadActivity.this, (Class<?>) RkDownloadManagerActivity.class));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.rklive.RkOffLineDownloadActivity$f */
    public class ViewOnClickListenerC21665f implements View.OnClickListener {
        public ViewOnClickListenerC21665f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            RkOffLineDownloadActivity.this.startActivity(new Intent(RkOffLineDownloadActivity.this, (Class<?>) RkDownloadManagerActivity.class));
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.RkOffLineDownloadActivity$g */
    public class C21666g implements Observer<C32518b<String>> {
        public C21666g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> stringApiResponse) throws Throwable {
            if (stringApiResponse.m132376g()) {
                RkOffLineDownloadActivity.this.m85839C5();
                String str = stringApiResponse.f125855c;
                if (!TextUtils.isEmpty(str)) {
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        RkOffLineDownloadActivity.this.f80009m = jSONObject.optString("timestamp");
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                    }
                }
                RkOffLineDownloadActivity.this.initData();
                RkOffLineDownloadActivity.this.f80010n = false;
                return;
            }
            if (stringApiResponse.m132373d()) {
                RkOffLineDownloadActivity.this.m85839C5();
                RkOffLineDownloadActivity.this.initData();
                RkOffLineDownloadActivity.this.f80010n = false;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.rklive.RkOffLineDownloadActivity$h */
    public class RunnableC21667h implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC21667h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            RkOffLineDownloadActivity.this.f80003g.setVisibility(8);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.rklive.RkOffLineDownloadActivity$i */
    public class RunnableC21668i implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC21668i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            RkOffLineDownloadActivity.this.f80002f.setVisibility(8);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: s5 */
    public final void m85842s5() {
        this.f80010n = true;
        this.f80003g.setVisibility(0);
        ((InterfaceC33361a) C32535s.m132429a().m135171f(3000L).m135168c("https://ke.chaoxing.com/").m160426g(InterfaceC33361a.class)).m135213j().observe(this, new C21666g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H5 */
    public void m85820H5() {
        if (this.f80004h.isEmpty()) {
            this.f80001e.setVisibility(0);
            this.f79999c.setVisibility(8);
        } else {
            this.f80001e.setVisibility(8);
            this.f79999c.setVisibility(0);
        }
        m85836q5();
    }

    private void initView() throws Resources.NotFoundException {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.title_bar);
        this.f79997a = cToolbar;
        cToolbar.setTitle(C8207R.string.offline_download);
        this.f79997a.setVisibility(0);
        this.f79997a.getRightAction().setActionText(C8207R.string.cc_download_manager);
        this.f79997a.getRightAction().setTextColor(getResources().getColor(C8207R.color.color_333333));
        this.f79998b = (TextView) findViewById(C8207R.id.remaining_space);
        m85836q5();
        this.f80001e = (RkNoOffLineDownloadLayout) findViewById(C8207R.id.no_offline_download_layout);
        String string = getResources().getString(C8207R.string.cc_not_has_download_chapter1);
        String string2 = getResources().getString(C8207R.string.cc_not_has_download_chapter2);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string + string2 + getResources().getString(C8207R.string.cc_not_has_download_chapter3));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(getResources().getColor(C8207R.color.color_cc_publisher)), string.length(), string.length() + string2.length(), 17);
        this.f80001e.m85817c(spannableStringBuilder);
        this.f80001e.setVisibility(8);
        RkOffLineDownloadingLayout rkOffLineDownloadingLayout = (RkOffLineDownloadingLayout) findViewById(C8207R.id.offline_downloading);
        this.f80002f = rkOffLineDownloadingLayout;
        rkOffLineDownloadingLayout.setVisibility(8);
        View viewFindViewById = findViewById(C8207R.id.viewLoading);
        this.f80003g = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f79999c = (SwipeRecyclerView) findViewById(C8207R.id.downloaded_course_list);
        this.f79999c.setLayoutManager(new LinearLayoutManager(this));
        this.f79999c.setSwipeMenuCreator(new C21660a());
        this.f79999c.setOnItemClickListener(new C21661b());
        this.f79999c.setOnItemMenuClickListener(this.f80008l);
        C21739o1 c21739o1 = new C21739o1(this, this.f80004h);
        this.f80000d = c21739o1;
        this.f79999c.setAdapter(c21739o1);
    }

    /* renamed from: q5 */
    private void m85836q5() {
        this.f79998b.setText(getResources().getString(C8207R.string.cc_current_space) + StorageUnit.BYTES.toGigabytesF(C0114d.m576a(this)) + "G");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w5 */
    public C37627i m85837w5(String menu, int bgResId) {
        this.f80007k.setTextSize(C6514d.m23595d(this, 16.0f));
        return new C37627i(this).m154662k(bgResId).m154670s(menu).m154672u(-1).m154674w(16).m154677z((int) (((int) this.f80007k.measureText(menu)) + C6514d.m23592a(this, 24.0f))).m154666o(-1);
    }

    /* renamed from: z5 */
    private void m85838z5() {
        this.f79997a.setOnActionClickListener(new C21664e());
        this.f80002f.setOnClickListener(new ViewOnClickListenerC21665f());
    }

    /* renamed from: C5 */
    public final void m85839C5() {
        this.f80006j.post(new RunnableC21667h());
    }

    /* renamed from: G5 */
    public final void m85841G5() throws Resources.NotFoundException {
        if (this.f80005i.size() == 0) {
            this.f80006j.postDelayed(new RunnableC21668i(), 500L);
            return;
        }
        this.f80002f.setVisibility(0);
        String string = getResources().getString(C8207R.string.cc_has);
        String string2 = getResources().getString(C8207R.string.cc_downloading_chapter_suffix);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string + this.f80005i.size() + string2);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(getResources().getColor(C8207R.color.color_cc_publisher)), string.length(), spannableStringBuilder.length() - string2.length(), 17);
        this.f80002f.m85861c(spannableStringBuilder);
    }

    @Subscribe
    public void cancelDownloadResult(C39584b event) {
        if (this.f80011o) {
            return;
        }
        this.f80006j.postDelayed(new RunnableC21663d(event), 500L);
    }

    /* renamed from: t5 */
    public final boolean m85843t5(RkCourseInfoEntity entity) {
        Iterator<RkChapterEntity> it = C21704d.m85979l(this).m85985m("puid=" + AccountManager.m97946E().m97969F().getPuid() + " and " + C21760v1.f80264f + "=" + entity.getId()).iterator();
        while (it.hasNext()) {
            if (C21757u1.m86091e(it.next().getTag())) {
                return true;
            }
        }
        return false;
    }

    @Subscribe
    public void unZipError(C39586d event) throws Throwable {
        if (this.f80011o) {
            return;
        }
        this.f80005i.remove(event.m160573a());
        initData();
    }

    @Subscribe
    public void unZipFinished(C39587e event) throws Throwable {
        if (this.f80011o) {
            return;
        }
        this.f80005i.remove(event.m160574a());
        initData();
    }

    /* renamed from: v5 */
    public final String m85845v5() {
        StringBuilder sb2 = new StringBuilder();
        List<RkChapterEntity> listM85985m = C21704d.m85979l(this).m85985m("puid=" + AccountManager.m97946E().m97969F().getPuid() + " and " + C21760v1.f80272n + "=2 and " + C21760v1.f80284z + "=1");
        HashSet hashSet = new HashSet();
        if (listM85985m != null && listM85985m.size() > 0) {
            Iterator<RkChapterEntity> it = listM85985m.iterator();
            while (it.hasNext()) {
                hashSet.add(Integer.valueOf(it.next().getCourseId()));
            }
        }
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            sb2.append("id");
            sb2.append("=");
            sb2.append(it2.next());
            sb2.append(" or ");
        }
        return sb2.length() > 0 ? sb2.substring(0, sb2.length() - 4) : sb2.toString();
    }

    /* renamed from: x5 */
    public final List<String> m85846x5(int courseId) {
        ArrayList arrayList = new ArrayList();
        List<RkChapterEntity> listM85985m = C21704d.m85979l(this).m85985m("puid=" + AccountManager.m97946E().m97969F().getPuid() + " and " + C21760v1.f80264f + "=" + courseId);
        if (listM85985m != null && !listM85985m.isEmpty()) {
            for (RkChapterEntity rkChapterEntity : listM85985m) {
                if (rkChapterEntity.getDownloadStatus() == StatusUtil.Status.PENDING.ordinal() || rkChapterEntity.getDownloadStatus() == StatusUtil.Status.RUNNING.ordinal()) {
                    Iterator<RkChapterEntity> it = listM85985m.iterator();
                    while (it.hasNext()) {
                        arrayList.add(it.next().getTag());
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: y5 */
    public final void m85847y5() throws Throwable {
        List<RkChapterEntity> listM85986n = C21704d.m85979l(this).m85986n("puid=" + AccountManager.m97946E().m97969F().getPuid() + " and (" + C21760v1.f80272n + " !=2 or ( " + C21760v1.f80272n + "=2 and " + C21760v1.f80284z + "=0))", "course_id,id");
        this.f80005i.clear();
        if (listM85986n == null) {
            return;
        }
        Iterator<RkChapterEntity> it = listM85986n.iterator();
        while (it.hasNext()) {
            this.f80005i.add(it.next().getTag());
        }
        m85841G5();
    }

    /* renamed from: A5 */
    private void m85818A5() {
        EventBus.getDefault().register(this);
    }

    /* renamed from: E5 */
    private void m85819E5() {
        EventBus.getDefault().unregister(this);
    }

    private void init() throws Resources.NotFoundException {
        initView();
        m85838z5();
        m85818A5();
        m85842s5();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initData() throws Throwable {
        List<RkCourseInfoEntity> listM85840F5 = m85840F5();
        this.f80004h.clear();
        this.f80004h.addAll(listM85840F5);
        this.f80000d.notifyDataSetChanged();
        m85820H5();
        m85847y5();
    }

    /* renamed from: F5 */
    public final List<RkCourseInfoEntity> m85840F5() throws Throwable {
        String strM85845v5 = m85845v5();
        if (TextUtils.isEmpty(strM85845v5)) {
            return new ArrayList();
        }
        String str = "puid=" + AccountManager.m97946E().m97969F().getPuid() + " and (" + strM85845v5 + ")";
        List<RkCourseInfoEntity> listM85996n = C21710f.m85989l(this).m85996n(str, "id");
        boolean z11 = false;
        for (RkCourseInfoEntity rkCourseInfoEntity : listM85996n) {
            if (!TextUtils.isEmpty(this.f80009m) && !this.f80009m.equals(rkCourseInfoEntity.getTimeStamp())) {
                rkCourseInfoEntity.setTimeStamp(this.f80009m);
                C21710f.m85989l(this).m85992i(rkCourseInfoEntity);
                z11 = true;
            }
        }
        if (z11) {
            return C21710f.m85989l(this).m85996n(str, "id");
        }
        return listM85996n;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) throws Resources.NotFoundException {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_rk_offline_download);
        init();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m85819E5();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f80011o = true;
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
        this.f80011o = false;
        if (!this.f80010n) {
            initData();
        }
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

    /* renamed from: u5 */
    public final void m85844u5(int courseId) throws InterruptedException {
        C21710f.m85989l(this).m85993j(AccountManager.m97946E().m97969F().getPuid(), String.valueOf(courseId));
        for (RkChapterEntity rkChapterEntity : C21704d.m85979l(this).m85985m("puid=" + AccountManager.m97946E().m97969F().getPuid() + " and " + C21760v1.f80264f + "=" + courseId)) {
            if (!TextUtils.isEmpty(rkChapterEntity.getFilePath())) {
                C26099e.m106604b(new File(rkChapterEntity.getFilePath() + ".zip"));
                C26099e.m106604b(new File(rkChapterEntity.getFilePath()));
            }
            C21704d.m85979l(this).m85983j(AccountManager.m97946E().m97969F().getPuid(), rkChapterEntity.getCourseId() + "", rkChapterEntity.getId() + "");
        }
    }
}
