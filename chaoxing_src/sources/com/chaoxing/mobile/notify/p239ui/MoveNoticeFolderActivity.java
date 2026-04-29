package com.chaoxing.mobile.notify.p239ui;

import android.content.Intent;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.notify.NoticeInfo;
import com.chaoxing.mobile.notify.bean.Folders;
import com.chaoxing.mobile.notify.p239ui.MoveNoticeFolderAdapter;
import com.chaoxing.mobile.util.C22765e0;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import hk.C33655d;
import hk.C33659h;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import p658ik.C33979a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MoveNoticeFolderActivity extends BaseActivity implements View.OnClickListener, MoveNoticeFolderAdapter.InterfaceC19206b {

    /* renamed from: h */
    public static final int f70257h = 10;

    /* renamed from: a */
    public View f70258a;

    /* renamed from: b */
    public MoveNoticeFolderAdapter f70259b;

    /* renamed from: c */
    public List<Folders> f70260c = new ArrayList();

    /* renamed from: d */
    public NoticeInfo f70261d;

    /* renamed from: e */
    public int f70262e;

    /* renamed from: f */
    public C33655d f70263f;

    /* renamed from: g */
    public C33659h f70264g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.MoveNoticeFolderActivity$a */
    public class ViewOnClickListenerC19204a implements View.OnClickListener {
        public ViewOnClickListenerC19204a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CommonUtils.isFastClick(300L)) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            if ((MoveNoticeFolderActivity.this.f70261d == null || MoveNoticeFolderActivity.this.f70261d.getFolderId() != 0) && MoveNoticeFolderActivity.this.f70262e != 0) {
                MoveNoticeFolderActivity.this.m75656c5();
            } else {
                C6518a.m23606k(MoveNoticeFolderActivity.this, "同一目录下不能移动").m23623s();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: X4 */
    public final void m75654X4(List<Folders> mNoticeFolderList) {
        for (int i11 = 0; i11 < mNoticeFolderList.size(); i11++) {
            Folders folders = mNoticeFolderList.get(i11);
            if (this.f70262e != 0 && folders.getId() == this.f70262e) {
                this.f70259b.m75659p(folders);
            } else if (this.f70261d != null && folders.getId() == this.f70261d.getFolderId()) {
                this.f70259b.m75660q(this.f70261d);
            }
        }
    }

    /* renamed from: a5 */
    private void m75652a5() {
        RecyclerView recyclerView = (RecyclerView) findViewById(C8207R.id.recyclerView);
        this.f70258a = findViewById(C8207R.id.vLoading);
        ((TextView) findViewById(C8207R.id.tvLoading)).setText("正在保存，请稍后...");
        ImageView imageView = (ImageView) findViewById(C8207R.id.ivCreateFolder);
        imageView.setVisibility(0);
        imageView.setOnClickListener(this);
        findViewById(C8207R.id.btnLeft).setOnClickListener(this);
        TextView textView = (TextView) findViewById(C8207R.id.tv_root);
        NoticeInfo noticeInfo = this.f70261d;
        if ((noticeInfo == null || noticeInfo.getFolderId() != 0) && this.f70262e != 0) {
            textView.setTextColor(getResources().getColor(C8207R.color.color_333333));
        } else {
            textView.setTextColor(getResources().getColor(C8207R.color.color_808080));
        }
        ((LinearLayout) findViewById(C8207R.id.ll_root)).setOnClickListener(new ViewOnClickListenerC19204a());
        this.f70259b = new MoveNoticeFolderAdapter(this, this.f70260c);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(this.f70259b);
        this.f70259b.m75658o(this);
    }

    @Override // com.chaoxing.mobile.notify.p239ui.MoveNoticeFolderAdapter.InterfaceC19206b
    /* renamed from: M1 */
    public void mo75653M1(Folders folders) {
        if (CommonUtils.isFastClick(300L)) {
            return;
        }
        Intent intent = new Intent();
        if (this.f70261d != null) {
            C12265d.m47318b().m47322e("noticeInfo", C22765e0.m91329a(this.f70261d));
        }
        intent.putExtra("folder", folders);
        setResult(-1, intent);
        finish();
    }

    /* renamed from: b5 */
    public final void m75655b5() throws SQLiteException {
        List<Folders> listM136034l = this.f70263f.m136034l();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Folders folders : listM136034l) {
            folders.setNoticeCount(this.f70264g.m136091C(folders));
            folders.setNoReadCount(this.f70264g.m136138p0(folders));
            if (folders.getSendFolder() == 0) {
                if (folders.getTop() == 1) {
                    arrayList.add(folders);
                } else {
                    arrayList2.add(folders);
                }
            }
            this.f70263f.m136038q(folders);
        }
        this.f70260c.clear();
        this.f70260c.addAll(arrayList);
        this.f70260c.addAll(arrayList2);
        m75654X4(this.f70260c);
        this.f70259b.notifyDataSetChanged();
    }

    /* renamed from: c5 */
    public final void m75656c5() {
        Intent intent = new Intent();
        if (this.f70261d != null) {
            C12265d.m47318b().m47322e("noticeInfo", C22765e0.m91329a(this.f70261d));
        }
        setResult(-1, intent);
        finish();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) throws SQLiteException {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 10 && resultCode == -1) {
            Folders folders = (Folders) data.getParcelableExtra("folders");
            m75655b5();
            EventBus.getDefault().post(new C33979a(folders));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (CommonUtils.isFastClick(300L)) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        if (v11.getId() == C8207R.id.btnLeft) {
            onBackPressed();
        } else if (v11.getId() == C8207R.id.ivCreateFolder) {
            startActivityForResult(new Intent(this, (Class<?>) NoticeListFolderActivity.class), 10);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) throws SQLiteException {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_move_noticefolder);
        this.f70263f = C33655d.m136028m(this);
        this.f70264g = C33659h.m136085t(this);
        Intent intent = getIntent();
        if (intent != null) {
            NoticeInfo noticeInfo = (NoticeInfo) C12265d.m47318b().m47321d("noticeInfo");
            this.f70261d = noticeInfo;
            if (noticeInfo != null) {
                C12265d.m47318b().m47320c("noticeInfo");
            }
            this.f70262e = intent.getIntExtra("folderId", 0);
        }
        m75652a5();
        m75655b5();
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
