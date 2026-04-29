package com.fanzhou.scholarship.p293ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.dao.InterfaceC6831d;
import com.chaoxing.document.Book;
import com.chaoxing.pathserver.LoadingActivity;
import com.chaoxing.pathserver.PathResponse;
import com.fanzhou.scholarship.document.JournalDetailInfo;
import com.fort.andjni.JniLib;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import cw.C32308d;
import java.util.ArrayList;
import p1161zl.C41948a;
import p501d1.InterfaceC32369r;
import p556ew.C32910b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LoadingJournalActivity extends LoadingActivity {

    /* renamed from: g */
    public static final int f99378g = 1026561;

    /* renamed from: h */
    public static final int f99379h = 0;

    /* renamed from: i */
    public static final int f99380i = 1;

    /* renamed from: e */
    public InterfaceC6831d f99383e;

    /* renamed from: c */
    public String f99381c = C32308d.f124768B;

    /* renamed from: d */
    public boolean f99382d = false;

    /* renamed from: f */
    public Handler f99384f = new HandlerC25954a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.scholarship.ui.LoadingJournalActivity$a */
    public class HandlerC25954a extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC25954a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            int i11 = msg.what;
            if (i11 != 0) {
                if (i11 == 1) {
                    C6518a.m23606k(LoadingJournalActivity.this, "解析页码失败，暂不支持该页类型").m23623s();
                    LoadingJournalActivity.this.finish();
                }
            } else {
                C6518a.m23606k(LoadingJournalActivity.this, "获取文件失败").m23623s();
                LoadingJournalActivity.this.finish();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @Override // com.chaoxing.pathserver.LoadingActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        this.f99382d = true;
        finish();
    }

    @Override // com.chaoxing.pathserver.LoadingActivity, com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        JniLib.m107279cV(LoadingJournalActivity.class, this, savedInstanceState, Integer.valueOf(InterfaceC32369r.f125179X0));
    }

    /* renamed from: W4 */
    public final void m106009W4(String dxid) {
        JournalDetailInfo journalDetailInfoM133821u = C32910b.m133821u(String.format(this.f99381c, dxid));
        if (this.f99382d) {
            return;
        }
        if (journalDetailInfoM133821u == null || journalDetailInfoM133821u.getPage() == null || journalDetailInfoM133821u.getPage().equals("")) {
            this.f99384f.obtainMessage(0).sendToTarget();
            return;
        }
        try {
            try {
                ArrayList<Integer> pageNums = journalDetailInfoM133821u.getPageNums();
                if (pageNums == null) {
                    this.f99384f.obtainMessage(1).sendToTarget();
                    return;
                }
                PathResponse pathResponse = new PathResponse();
                pathResponse.setSSId(journalDetailInfoM133821u.getSsnum());
                int iIntValue = (pageNums.get(pageNums.size() - 1).intValue() - pageNums.get(0).intValue()) + 1;
                pathResponse.setPages(iIntValue);
                for (int i11 = 1; i11 <= 9; i11++) {
                    pathResponse.pageInfo.put(Integer.valueOf(i11), 0);
                }
                pathResponse.pageInfo.put(6, Integer.valueOf(iIntValue));
                Book book = new Book();
                String sSId = pathResponse.getSSId();
                book.ssid = sSId;
                if (!this.f99383e.exist(sSId)) {
                    book.title = journalDetailInfoM133821u.getKname();
                    book.author = journalDetailInfoM133821u.getAuthor();
                    book.publisher = journalDetailInfoM133821u.getAuthorUnit();
                    book.publishdate = journalDetailInfoM133821u.getPublishDate();
                    book.pageNum = pathResponse.getPages();
                    this.f99383e.insertIfNotExist(book);
                }
                book.fromType = 3;
                Intent intent = new Intent();
                intent.setFlags(1073741824);
                Bundle bundle = new Bundle();
                bundle.putString("title", journalDetailInfoM133821u.getKname());
                bundle.putSerializable("pageNums", pageNums);
                bundle.putInt("fromType", 3);
                bundle.putSerializable("resdata", pathResponse);
                bundle.putInt("startPage", pageNums.get(0).intValue());
                intent.putExtra("bookInfo", book);
                intent.putExtras(bundle);
                if (this.f99382d) {
                    return;
                }
                startActivity(intent);
                setResult(-1, intent);
            } catch (NumberFormatException e11) {
                e11.printStackTrace();
                this.f99384f.obtainMessage(1).sendToTarget();
            }
        } catch (Throwable unused) {
            this.f99384f.obtainMessage(1).sendToTarget();
        }
    }

    @Override // com.chaoxing.pathserver.LoadingActivity
    /* renamed from: U4 */
    public int mo65939U4(Intent response) {
        m106009W4(getIntent().getStringExtra(C41948a.c.f152355i));
        return 0;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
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

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
        this.f99382d = true;
    }
}
