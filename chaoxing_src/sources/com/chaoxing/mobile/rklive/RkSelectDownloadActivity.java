package com.chaoxing.mobile.rklive;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.rklive.C21713g;
import com.chaoxing.mobile.study.home.mainpage.viewmodel.C22350b;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26104j;
import com.liulishuo.okdownload.C28854g;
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
import ie.C33960f;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONArray;
import org.json.JSONObject;
import p1063wv.C41243d;
import p603gj.InterfaceC33361a;
import p925rl.C39585c;
import p925rl.C39586d;
import p925rl.C39587e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RkSelectDownloadActivity extends BaseActivity implements View.OnClickListener, C21713g.c {

    /* renamed from: a */
    public int f80092a;

    /* renamed from: b */
    public String f80093b;

    /* renamed from: c */
    public String f80094c;

    /* renamed from: d */
    public CToolbar f80095d;

    /* renamed from: e */
    public TextView f80096e;

    /* renamed from: f */
    public TextView f80097f;

    /* renamed from: g */
    public TextView f80098g;

    /* renamed from: h */
    public LinearLayout f80099h;

    /* renamed from: i */
    public View f80100i;

    /* renamed from: j */
    public SwipeRecyclerView f80101j;

    /* renamed from: k */
    public C21713g f80102k;

    /* renamed from: o */
    public String f80106o;

    /* renamed from: p */
    public RkCourseInfoEntity f80107p;

    /* renamed from: l */
    public final List<RkChapterEntity> f80103l = new ArrayList();

    /* renamed from: m */
    public final Handler f80104m = new Handler();

    /* renamed from: n */
    public boolean f80105n = false;

    /* renamed from: q */
    public Set<String> f80108q = new HashSet();

    /* renamed from: r */
    public String f80109r = "";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.RkSelectDownloadActivity$a */
    public class C21684a implements CToolbar.InterfaceC8173c {
        public C21684a() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == RkSelectDownloadActivity.this.f80095d.getLeftAction()) {
                RkSelectDownloadActivity.this.finish();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.RkSelectDownloadActivity$b */
    public class C21685b implements Observer<C32518b<String>> {
        public C21685b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> stringApiResponse) {
            if (stringApiResponse.m132376g()) {
                RkSelectDownloadActivity.this.m85961n5(stringApiResponse.f125855c);
                return;
            }
            if (stringApiResponse.m132373d()) {
                C6518a.m23605j(RkSelectDownloadActivity.this, C8207R.string.cc_offline_chapter_error).m23623s();
                RkSelectDownloadActivity.this.f80100i.setVisibility(8);
                RkSelectDownloadActivity.this.f80098g.setVisibility(0);
                RkSelectDownloadActivity.this.f80101j.setVisibility(8);
                RkSelectDownloadActivity.this.f80099h.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.RkSelectDownloadActivity$c */
    public class C21686c implements Observer<C32518b<String>> {
        public C21686c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> stringApiResponse) {
            if (stringApiResponse.m132376g()) {
                RkSelectDownloadActivity.this.m85962q5(stringApiResponse.f125855c);
            } else if (stringApiResponse.m132373d()) {
                C6518a.m23605j(RkSelectDownloadActivity.this, C8207R.string.cc_download_info_error).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.rklive.RkSelectDownloadActivity$d */
    public class RunnableC21687d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC21687d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            RkSelectDownloadActivity.this.startActivity(new Intent(RkSelectDownloadActivity.this, (Class<?>) RkOffLineDownloadActivity.class));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.RkSelectDownloadActivity$e */
    public class DialogInterfaceOnClickListenerC21688e implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC21688e() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.RkSelectDownloadActivity$f */
    public class DialogInterfaceOnClickListenerC21689f implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC21689f() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) throws NoSuchAlgorithmException {
            dialog.dismiss();
            C6518a.m23605j(RkSelectDownloadActivity.this, C8207R.string.cc_download_enqueue).m23623s();
            RkSelectDownloadActivity.this.m85951j5();
        }
    }

    private void initData() throws NoSuchAlgorithmException {
        this.f80100i.setVisibility(0);
        String fid = AccountManager.m97946E().m97969F().getFid();
        String str = new SimpleDateFormat("yyyyMMddHH").format(new Date());
        ((InterfaceC33361a) C32535s.m132431c("https://ke.chaoxing.com/").m160426g(InterfaceC33361a.class)).m135211h(String.valueOf(this.f80092a), fid, this.f80094c, str, "v2", C26104j.m106658d("courseId=" + this.f80092a + "&fid=" + fid + "&puid=" + this.f80094c + "&time=" + str + "&version=v2" + C22350b.f82408b)).observe(this, new C21685b());
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.title_bar);
        this.f80095d = cToolbar;
        cToolbar.setTitle(C8207R.string.cc_download_title);
        this.f80099h = (LinearLayout) findViewById(C8207R.id.llo_bottom);
        this.f80096e = (TextView) findViewById(C8207R.id.select_all);
        this.f80097f = (TextView) findViewById(C8207R.id.download);
        TextView textView = (TextView) findViewById(C8207R.id.empty_view);
        this.f80098g = textView;
        textView.setVisibility(8);
        this.f80100i = findViewById(C8207R.id.viewLoading);
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) findViewById(C8207R.id.download_listview);
        this.f80101j = swipeRecyclerView;
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        C21713g c21713g = new C21713g(this.f80103l);
        this.f80102k = c21713g;
        this.f80101j.setAdapter(c21713g);
    }

    /* renamed from: t5 */
    private void m85953t5() {
        this.f80095d.setOnActionClickListener(new C21684a());
        this.f80096e.setOnClickListener(this);
        this.f80097f.setOnClickListener(this);
        this.f80102k.m86002q(this);
    }

    @Override // com.chaoxing.mobile.rklive.C21713g.c
    /* renamed from: E3 */
    public void mo85956E3() {
        int size = this.f80103l.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            RkChapterEntity rkChapterEntity = this.f80103l.get(i12);
            if (rkChapterEntity.getDownloadStatus() == -1 && rkChapterEntity.isSelected()) {
                i11++;
            }
        }
        m85957f5(i11);
    }

    /* renamed from: f5 */
    public final void m85957f5(int downloadCount) {
        if (downloadCount == 0) {
            this.f80096e.setText(C8207R.string.cc_select_all);
            this.f80097f.setText(C8207R.string.cc_download);
            return;
        }
        if (downloadCount > 0) {
            this.f80096e.setText(downloadCount == m85960l5() ? getResources().getString(C8207R.string.cc_select_none) : getResources().getString(C8207R.string.cc_select_all));
            TextView textView = this.f80097f;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(getResources().getString(C8207R.string.cc_download));
            sb2.append("(");
            sb2.append(downloadCount);
            sb2.append(")");
            textView.setText(sb2);
        }
    }

    /* renamed from: h5 */
    public final void m85958h5() throws NoSuchAlgorithmException {
        StringBuilder sb2 = new StringBuilder();
        int size = this.f80103l.size();
        for (int i11 = 0; i11 < size; i11++) {
            RkChapterEntity rkChapterEntity = this.f80103l.get(i11);
            if (rkChapterEntity.isSelected()) {
                sb2.append(rkChapterEntity.getId());
                sb2.append(",");
            }
        }
        if (TextUtils.isEmpty(sb2)) {
            C6518a.m23605j(this, C8207R.string.cc_select_download).m23623s();
        } else {
            this.f80109r = sb2.substring(0, sb2.length() - 1);
            m85950g5();
        }
    }

    /* renamed from: l5 */
    public final int m85960l5() {
        Iterator<RkChapterEntity> it = this.f80103l.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            if (it.next().getDownloadStatus() == -1) {
                i11++;
            }
        }
        return i11;
    }

    /* renamed from: n5 */
    public final void m85961n5(String data) {
        RkCourseEntity rkCourseEntity;
        String string;
        this.f80100i.setVisibility(8);
        try {
            JSONObject jSONObject = new JSONObject(data);
            this.f80106o = jSONObject.getString("timestamp");
            string = jSONObject.getString("data");
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e(C21707e.f80136a, (String) null, e11);
            rkCourseEntity = null;
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        rkCourseEntity = (RkCourseEntity) C41243d.m166798a().m107935r(string, RkCourseEntity.class);
        if (rkCourseEntity == null) {
            this.f80098g.setVisibility(0);
            this.f80101j.setVisibility(8);
            this.f80099h.setVisibility(8);
            return;
        }
        this.f80107p = rkCourseEntity.getCourseInfoEntity();
        List<RkChapterEntity> chapterList = rkCourseEntity.getChapterList();
        if (chapterList == null || chapterList.isEmpty()) {
            this.f80098g.setVisibility(0);
            this.f80101j.setVisibility(8);
            this.f80099h.setVisibility(8);
            return;
        }
        this.f80098g.setVisibility(8);
        this.f80101j.setVisibility(0);
        this.f80099h.setVisibility(0);
        for (RkChapterEntity rkChapterEntity : C21704d.m85979l(this).m85985m("puid=" + this.f80094c + " and " + C21760v1.f80264f + "=" + rkCourseEntity.getId())) {
            Iterator<RkChapterEntity> it = chapterList.iterator();
            while (true) {
                if (it.hasNext()) {
                    RkChapterEntity next = it.next();
                    if (rkChapterEntity.equals(next)) {
                        next.setDownloadStatus(rkChapterEntity.getDownloadStatus());
                        next.setUnzipStatus(rkChapterEntity.getUnzipStatus());
                        break;
                    }
                }
            }
        }
        this.f80103l.clear();
        this.f80103l.addAll(chapterList);
        this.f80102k.notifyDataSetChanged();
    }

    /* renamed from: q5 */
    public final void m85962q5(String data) {
        try {
            JSONArray jSONArray = new JSONObject(data).getJSONArray("data");
            int length = jSONArray.length();
            if (length == 0) {
                C6518a.m23605j(this, C8207R.string.cc_no_download_url).m23623s();
                return;
            }
            ArrayList<Rk46LiveParams> arrayList = new ArrayList(length);
            for (int i11 = 0; i11 < length; i11++) {
                arrayList.add((Rk46LiveParams) C41243d.m166798a().m107935r(jSONArray.getString(i11), Rk46LiveParams.class));
            }
            Intent intent = new Intent(this, (Class<?>) RkDownloadService.class);
            intent.putExtra("time_stamp", this.f80106o);
            intent.putExtra(RkDownloadService.f79853g, this.f80107p);
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
            for (RkChapterEntity rkChapterEntity : this.f80103l) {
                if (rkChapterEntity.isSelected()) {
                    arrayList2.add(rkChapterEntity);
                }
            }
            intent.putParcelableArrayListExtra(RkDownloadService.f79854h, arrayList2);
            HashMap map = new HashMap(length);
            HashMap map2 = new HashMap(length);
            for (Rk46LiveParams rk46LiveParams : arrayList) {
                String offlineUrl = rk46LiveParams.getOfflineUrl();
                if (TextUtils.isEmpty(offlineUrl)) {
                    offlineUrl = "";
                }
                map2.put(rk46LiveParams.getTag(), offlineUrl);
                map.put(rk46LiveParams.getTag(), rk46LiveParams.getSub_roomid());
            }
            intent.putExtra(RkDownloadService.f79855i, map2);
            intent.putExtra(RkDownloadService.f79856j, map);
            intent.putExtra(RkDownloadService.f79857k, this.f80093b);
            startService(intent);
            m85963v5(this.f80107p, this.f80106o, this.f80093b, arrayList2, map2, map);
            m85964w5();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Subscribe
    public void unZipError(C39586d event) {
        if (this.f80105n) {
            return;
        }
        m85965y5(event.m160573a(), -1, 0);
    }

    @Subscribe
    public void unZipFinished(C39587e event) {
        if (this.f80105n) {
            return;
        }
        m85965y5(event.m160574a(), StatusUtil.Status.COMPLETED.ordinal(), 1);
    }

    @Subscribe
    public void updateDownloadStatus(C39585c event) {
        if (this.f80105n) {
            return;
        }
        C28854g c28854gM160571b = event.m160571b();
        String string = c28854gM160571b.m115274M().toString();
        if (this.f80108q.contains(string)) {
            return;
        }
        this.f80108q.add(string);
        m85965y5(string, StatusUtil.m114979d(c28854gM160571b).ordinal(), 0);
    }

    /* renamed from: w5 */
    public final void m85964w5() {
        this.f80104m.postDelayed(new RunnableC21687d(), 1000L);
    }

    /* renamed from: y5 */
    public final void m85965y5(String tag, int downloadStatus, int unZipStatus) {
        RkChapterEntity rkChapterEntity;
        int size = this.f80103l.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                rkChapterEntity = null;
                i11 = 0;
                break;
            }
            rkChapterEntity = this.f80103l.get(i11);
            if (tag.equals(rkChapterEntity.getCourseId() + "_" + rkChapterEntity.getId())) {
                break;
            } else {
                i11++;
            }
        }
        if (rkChapterEntity == null) {
            return;
        }
        rkChapterEntity.setDownloadStatus(downloadStatus);
        rkChapterEntity.setUnzipStatus(unZipStatus);
        rkChapterEntity.setSelected(false);
        this.f80102k.notifyItemChanged(i11);
        mo85956E3();
    }

    /* renamed from: g5 */
    private void m85950g5() throws NoSuchAlgorithmException {
        if (C33960f.m137136l(this)) {
            if (C33960f.m137135k(this)) {
                CustomerDialog customerDialog = new CustomerDialog(this);
                customerDialog.m24883z(C8207R.string.cc_download_in_mobile);
                customerDialog.setCancelable(true);
                customerDialog.m24862G(C8207R.string.cancel, new DialogInterfaceOnClickListenerC21688e());
                customerDialog.m24867L(C8207R.string.cc_confirm, new DialogInterfaceOnClickListenerC21689f());
                customerDialog.show();
                return;
            }
            C6518a.m23605j(this, C8207R.string.cc_download_enqueue).m23623s();
            m85951j5();
            return;
        }
        C6518a.m23605j(this, C8207R.string.cc_download_no_network).m23623s();
    }

    private void init() {
        m85952s5();
        initView();
        m85953t5();
        m85954u5();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j5 */
    public void m85951j5() throws NoSuchAlgorithmException {
        String fid = AccountManager.m97946E().m97969F().getFid();
        String str = new SimpleDateFormat("yyyyMMddHH").format(new Date());
        ((InterfaceC33361a) C32535s.m132431c("https://ke.chaoxing.com/").m160426g(InterfaceC33361a.class)).m135219p(this.f80094c, String.valueOf(this.f80092a), this.f80109r, fid, str, "v2", C26104j.m106658d("chapterId=" + this.f80109r + "&courseId=" + this.f80092a + "&fid=" + fid + "&puid=" + this.f80094c + "&time=" + str + "&version=v2" + C22350b.f82408b)).observe(this, new C21686c());
    }

    /* renamed from: s5 */
    private void m85952s5() {
        this.f80092a = getIntent().getIntExtra("courseId", 0);
        this.f80093b = getIntent().getStringExtra("share");
        this.f80094c = AccountManager.m97946E().m97969F().getPuid();
    }

    /* renamed from: u5 */
    private void m85954u5() {
        EventBus.getDefault().register(this);
    }

    /* renamed from: x5 */
    private void m85955x5() {
        EventBus.getDefault().unregister(this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: i5 */
    public final void m85959i5() {
        if (getResources().getString(C8207R.string.cc_select_all).equals(this.f80096e.getText())) {
            m85957f5(m85960l5());
            int size = this.f80103l.size();
            for (int i11 = 0; i11 < size; i11++) {
                RkChapterEntity rkChapterEntity = this.f80103l.get(i11);
                if (rkChapterEntity.getDownloadStatus() == -1) {
                    rkChapterEntity.setSelected(true);
                } else {
                    rkChapterEntity.setSelected(false);
                }
            }
            this.f80102k.notifyDataSetChanged();
            return;
        }
        m85957f5(0);
        int size2 = this.f80103l.size();
        for (int i12 = 0; i12 < size2; i12++) {
            this.f80103l.get(i12).setSelected(false);
        }
        this.f80102k.notifyDataSetChanged();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) throws NoSuchAlgorithmException {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.select_all) {
            m85959i5();
        } else if (id2 == C8207R.id.download) {
            m85958h5();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_rk_download);
        init();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m85955x5();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f80105n = true;
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() throws NoSuchAlgorithmException {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        this.f80105n = false;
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

    /* renamed from: v5 */
    public final void m85963v5(RkCourseInfoEntity courseInfoEntity, String timeStamp, String share, ArrayList<RkChapterEntity> chapterEntities, Map<String, String> downloadInfoMap, Map<String, String> passwordMap) throws NoSuchAlgorithmException {
        courseInfoEntity.setTimeStamp(timeStamp);
        courseInfoEntity.setShare(share);
        courseInfoEntity.setPuid(AccountManager.m97946E().m97969F().getPuid());
        C21710f.m85989l(getApplicationContext()).m85992i(courseInfoEntity);
        Iterator<RkChapterEntity> it = chapterEntities.iterator();
        while (it.hasNext()) {
            RkChapterEntity next = it.next();
            next.setClassify(courseInfoEntity.getClassify());
            next.setDownloadStatus(StatusUtil.Status.RUNNING.ordinal());
            next.setUnzipStatus(0);
            next.setCourseName(courseInfoEntity.getCourseName());
            next.setTimeStamp(timeStamp);
            next.setShare(share);
            next.setExpiryTime(courseInfoEntity.getExpiryTime());
            next.setStartDownload(1);
            next.setDownloadUrl(downloadInfoMap.get(next.getTag()));
            next.setPuid(AccountManager.m97946E().m97969F().getPuid());
            next.setSubRoomId(passwordMap.get(next.getTag()));
            C21704d.m85979l(getApplicationContext()).m85982i(next);
        }
        initData();
    }
}
