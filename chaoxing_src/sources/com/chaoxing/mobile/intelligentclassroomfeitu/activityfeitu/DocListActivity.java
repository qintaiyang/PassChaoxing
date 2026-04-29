package com.chaoxing.mobile.intelligentclassroomfeitu.activityfeitu;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Environment;
import android.os.Message;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.intelligentclassroomfeitu.common.BaseFeituActivity;
import com.chaoxing.mobile.intelligentclassroomfeitu.feituutils.C16267d;
import com.chaoxing.mobile.intelligentclassroomfeitu.feituutils.DialogC16266c;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.toofifi.mobile.base.C30496d;
import com.toofifi.mobile.base.HandlerC30494b;
import java.io.IOException;
import java.util.List;
import ni.C37962c;
import p859pi.C38994b;
import p886qi.C39289a;
import u20.C40425e;
import u20.InterfaceC40426f;
import y20.C41515b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class DocListActivity extends BaseFeituActivity implements C37962c.b {

    /* renamed from: s */
    public static final int f57933s = 1;

    /* renamed from: t */
    public static String[] f57934t = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};

    /* renamed from: b */
    public LinearLayout f57936b;

    /* renamed from: c */
    public TextView f57937c;

    /* renamed from: d */
    public LinearLayout f57938d;

    /* renamed from: e */
    public TextView f57939e;

    /* renamed from: f */
    public ListView f57940f;

    /* renamed from: g */
    public C37962c f57941g;

    /* renamed from: h */
    public C38994b f57942h;

    /* renamed from: o */
    public String f57949o;

    /* renamed from: q */
    public boolean f57951q;

    /* renamed from: r */
    public DialogC16266c f57952r;

    /* renamed from: a */
    public String f57935a = "DocumentsListActivity";

    /* renamed from: i */
    public long f57943i = 0;

    /* renamed from: j */
    public long f57944j = 0;

    /* renamed from: k */
    public long f57945k = 0;

    /* renamed from: l */
    public long f57946l = 0;

    /* renamed from: m */
    public long f57947m = 0;

    /* renamed from: n */
    public long f57948n = 0;

    /* renamed from: p */
    public HandlerC30494b f57950p = new HandlerC16204c(this);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.activityfeitu.DocListActivity$a */
    public class ViewOnClickListenerC16202a implements View.OnClickListener {
        public ViewOnClickListenerC16202a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            DocListActivity.this.m62690x5();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.activityfeitu.DocListActivity$b */
    public class ViewOnClickListenerC16203b implements View.OnClickListener {
        public ViewOnClickListenerC16203b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            DocListActivity.this.finish();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.activityfeitu.DocListActivity$c */
    public class HandlerC16204c extends HandlerC30494b {
        public HandlerC16204c(Activity arg0) {
            super(arg0);
        }

        @Override // com.toofifi.mobile.base.HandlerC30494b, com.toofifi.mobile.base.AbstractHandlerC30493a
        public void handleMessage(Message msg, int what) throws Resources.NotFoundException {
            super.handleMessage(msg, what);
            if (what != 4098) {
                if (what != 4256) {
                    if (what == 4301) {
                        DocListActivity.this.m62804Q4("文件名字超出128个汉字或者256字符");
                        return;
                    }
                    if (what != 4215) {
                        if (what != 4216) {
                            if (what != 4232) {
                                if (what == 4233) {
                                    DocListActivity.this.m62804Q4("接收端无法写入文件");
                                    DocListActivity.this.finish();
                                    return;
                                }
                                switch (what) {
                                    case InterfaceC40426f.f147516p0 /* 4228 */:
                                        DocListActivity.this.m62683n5();
                                        DocListActivity.this.m62804Q4("接收端解析文档异常");
                                        DocListActivity.this.finish();
                                        return;
                                    case InterfaceC40426f.f147518q0 /* 4229 */:
                                        DocListActivity.this.m62683n5();
                                        DocListActivity.this.m62804Q4("当前接收端处于锁定模式，不允许抢占");
                                        return;
                                    case InterfaceC40426f.f147520r0 /* 4230 */:
                                        DocListActivity.this.m62683n5();
                                        DocListActivity.this.m62804Q4("当前主投屏器正在投屏，不允许抢占");
                                        return;
                                    default:
                                        switch (what) {
                                            case InterfaceC40426f.f147481Y /* 4397 */:
                                                DocListActivity.this.m62689w5(C8207R.string.doc_scanning);
                                                return;
                                            case InterfaceC40426f.f147483Z /* 4398 */:
                                                DocListActivity.this.m62683n5();
                                                DocListActivity.this.m62684q5();
                                                return;
                                            case InterfaceC40426f.f147486a0 /* 4399 */:
                                                DocListActivity.this.m62804Q4("没有读写权限");
                                                DocListActivity.this.m62683n5();
                                                DocListActivity.this.m62687u5();
                                                return;
                                            default:
                                                return;
                                        }
                                }
                            }
                            DocListActivity.this.m62683n5();
                            DocListActivity.this.m62804Q4("接收端存储空间不足");
                            return;
                        }
                        DocListActivity.this.m62683n5();
                        DocListActivity.this.m62804Q4("接收端未安装WPS");
                        DocListActivity.this.finish();
                        return;
                    }
                    DocListActivity.this.m62683n5();
                    DocListActivity.this.m62804Q4("文档投屏成功！");
                    return;
                }
                DocListActivity.this.m62683n5();
                DocListActivity.this.m62804Q4(msg.obj + "");
                DocListActivity.this.finish();
                return;
            }
            DocListActivity.this.m62683n5();
            DocListActivity.this.m62804Q4("接收端未响应");
            synchronized (C40425e.m164302a()) {
                C40425e.m164302a().m164303b(1);
                C40425e.m164302a().notify();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.activityfeitu.DocListActivity$d */
    public class C16205d extends Thread {
        final /* synthetic */ Context val$cxt;

        public C16205d(final Context val$cxt) {
            this.val$cxt = val$cxt;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            C16267d.m62938c(this.val$cxt);
            DocListActivity.this.f57950p.sendEmptyMessage(InterfaceC40426f.f147483Z);
        }
    }

    @Override // ni.C37962c.b
    /* renamed from: l4 */
    public void mo62682l4(C38994b item) throws Resources.NotFoundException {
        Log.e(this.f57935a, "click touping...,path=" + item.f141987f);
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f57946l = jCurrentTimeMillis;
        if (jCurrentTimeMillis - this.f57945k < 500) {
            return;
        }
        this.f57945k = jCurrentTimeMillis;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        this.f57944j = jCurrentTimeMillis2;
        if (jCurrentTimeMillis2 - this.f57943i >= C23470c.f86893b) {
            this.f57943i = jCurrentTimeMillis2;
            this.f57942h = item;
            m62688v5(item);
        } else {
            Log.e(this.f57935a, "-----你点击过快-----,space_time=" + (this.f57944j - this.f57943i));
        }
    }

    /* renamed from: n5 */
    public void m62683n5() {
        DialogC16266c dialogC16266c = this.f57952r;
        if (dialogC16266c == null || !dialogC16266c.isShowing()) {
            return;
        }
        this.f57952r.m62934d(null);
        this.f57952r.dismiss();
    }

    /* renamed from: s5 */
    public final void m62685s5() {
        this.f57936b = (LinearLayout) findViewById(C8207R.id.document_list_empty_view);
        this.f57938d = (LinearLayout) findViewById(C8207R.id.list_empty_view);
        this.f57937c = (TextView) findViewById(C8207R.id.list_retry);
        this.f57939e = (TextView) findViewById(C8207R.id.empty_file_hint_view);
        this.f57937c.setOnClickListener(new ViewOnClickListenerC16202a());
        ListView listView = (ListView) findViewById(C8207R.id.sticky_listview_document_list);
        this.f57940f = listView;
        listView.setFastScrollAlwaysVisible(false);
        findViewById(C8207R.id.back_imageView).setOnClickListener(new ViewOnClickListenerC16203b());
    }

    /* renamed from: u5 */
    public final boolean m62687u5() {
        if (!this.f57951q) {
            this.f57940f.setVisibility(8);
            this.f57936b.setVisibility(0);
            this.f57937c.setVisibility(0);
            this.f57938d.setVisibility(8);
            return false;
        }
        List<C38994b> list = C39289a.f142839j;
        if (list != null && list.size() > 0) {
            this.f57936b.setVisibility(8);
            return true;
        }
        this.f57940f.setVisibility(8);
        this.f57936b.setVisibility(0);
        this.f57937c.setVisibility(8);
        this.f57938d.setVisibility(0);
        this.f57939e.setText("暂无文档");
        return false;
    }

    /* renamed from: w5 */
    public void m62689w5(int resId) throws Resources.NotFoundException {
        if (this.f57952r == null) {
            this.f57952r = new DialogC16266c(this);
        }
        this.f57952r.m62933c(resId);
        this.f57952r.show();
    }

    /* renamed from: x5 */
    public void m62690x5() {
        if (ContextCompat.checkSelfPermission(this, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            Log.e(this.f57935a, "We don't have permission so prompt the user");
            this.f57951q = false;
            ActivityCompat.requestPermissions(this, f57934t, 1);
        } else {
            Log.e(this.f57935a, "We have permission so try again");
            this.f57951q = true;
            m62686t5(getApplicationContext());
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.mobile.intelligentclassroomfeitu.common.BaseFeituActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) throws IOException {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_feitu_doc_list);
        m62685s5();
        C30496d.m123640d().m123641a(C30496d.m123640d().m123642b(2), this.f57950p);
        m62690x5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode != 1) {
            return;
        }
        if (grantResults.length > 0 && grantResults[0] == 0) {
            Log.e(this.f57935a, "获得权限，继续对应的操作");
            this.f57951q = true;
            m62686t5(getApplicationContext());
        } else {
            Log.e(this.f57935a, "未能获得权限，取消该操作但不要让应用退出");
            this.f57951q = false;
            this.f57950p.sendEmptyMessage(InterfaceC40426f.f147486a0);
        }
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.mobile.intelligentclassroomfeitu.common.BaseFeituActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.mobile.intelligentclassroomfeitu.common.BaseFeituActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    /* renamed from: q5 */
    public final void m62684q5() {
        if (!m62687u5()) {
            return;
        }
        C37962c c37962c = this.f57941g;
        if (c37962c == null) {
            C37962c c37962c2 = new C37962c(this, C39289a.f142839j);
            this.f57941g = c37962c2;
            c37962c2.m156409e(this);
            this.f57940f.setAdapter((ListAdapter) this.f57941g);
            return;
        }
        c37962c.m156408d(C39289a.f142839j);
    }

    /* renamed from: t5 */
    public final void m62686t5(final Context cxt) {
        if (!Environment.getExternalStorageState().equals("mounted")) {
            return;
        }
        C30496d.m123640d().m123646g(InterfaceC40426f.f147481Y);
        new C16205d(cxt).start();
    }

    /* renamed from: v5 */
    public final void m62688v5(C38994b document) throws Resources.NotFoundException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f57948n = jCurrentTimeMillis;
        if (jCurrentTimeMillis - this.f57947m < 1000) {
            return;
        }
        this.f57947m = jCurrentTimeMillis;
        this.f57949o = document.f141987f;
        m62689w5(C8207R.string.loading);
        C41515b.m167933g().m167948O(document.f141987f, document.f141985d, document.f141986e);
    }
}
