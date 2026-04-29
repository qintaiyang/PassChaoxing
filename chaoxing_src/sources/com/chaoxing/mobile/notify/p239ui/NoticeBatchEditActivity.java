package com.chaoxing.mobile.notify.p239ui;

import android.app.Activity;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.clouddisk.C10365p;
import com.chaoxing.mobile.clouddisk.C10400s;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.DownCloudData;
import com.chaoxing.mobile.clouddisk.p219ui.CloudDownCenterActivity;
import com.chaoxing.mobile.common.TitleBarView;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.notify.p239ui.NoticeBatchEditAdapter;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import m30.InterfaceC37621c;
import p741lf.C37452a;
import p741lf.C37453b;
import p741lf.InterfaceC37456e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeBatchEditActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: o */
    public static final String f70277o = "NoticeBatchEditActivity";

    /* renamed from: a */
    public Activity f70278a;

    /* renamed from: d */
    public SwipeRecyclerView f70281d;

    /* renamed from: e */
    public NoticeBatchEditAdapter f70282e;

    /* renamed from: f */
    public TitleBarView f70283f;

    /* renamed from: g */
    public TextView f70284g;

    /* renamed from: h */
    public TextView f70285h;

    /* renamed from: i */
    public TextView f70286i;

    /* renamed from: j */
    public View f70287j;

    /* renamed from: k */
    public TextView f70288k;

    /* renamed from: l */
    public LinearLayout f70289l;

    /* renamed from: b */
    public ArrayList<Attachment> f70279b = new ArrayList<>();

    /* renamed from: c */
    public ArrayList<Attachment> f70280c = new ArrayList<>();

    /* renamed from: m */
    public final NoticeBatchEditAdapter.InterfaceC19215a f70290m = new C19207a();

    /* renamed from: n */
    public final InterfaceC37621c f70291n = new C19208b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeBatchEditActivity$a */
    public class C19207a implements NoticeBatchEditAdapter.InterfaceC19215a {
        public C19207a() {
        }

        @Override // com.chaoxing.mobile.notify.p239ui.NoticeBatchEditAdapter.InterfaceC19215a
        /* renamed from: a */
        public void mo75681a(boolean selected, Attachment attachment) {
            if (!selected) {
                NoticeBatchEditActivity.this.f70280c.remove(attachment);
            } else if (!NoticeBatchEditActivity.this.m75678s5(attachment)) {
                NoticeBatchEditActivity.this.f70280c.add(attachment);
            }
            NoticeBatchEditActivity.this.m75680u5();
            NoticeBatchEditActivity.this.f70282e.m75686q(NoticeBatchEditActivity.this.f70280c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeBatchEditActivity$b */
    public class C19208b implements InterfaceC37621c {
        public C19208b() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View view, int position) {
            ((CheckBox) view.findViewById(C8207R.id.cb_selected)).setChecked(!r1.isChecked());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeBatchEditActivity$c */
    public class C19209c implements C10365p.a {
        public C19209c() {
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        /* renamed from: a */
        public void mo34946a(CloudDiskFile1 chooseFolder, CloudDiskFile1 rootFolder) {
            NoticeBatchEditActivity.this.m75679t5(chooseFolder);
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeBatchEditActivity$d */
    public class C19210d implements C10400s.h0 {
        public C19210d() {
        }

        @Override // com.chaoxing.mobile.clouddisk.C10400s.h0
        /* renamed from: a */
        public void mo34947a(int code, String message) {
            if (TextUtils.equals(message, "操作成功")) {
                C6518a.m23606k(NoticeBatchEditActivity.this.f70278a, NoticeBatchEditActivity.this.f70278a.getString(C8207R.string.notice_save_cloud_success)).m23618n(17, 0, 0).m23623s();
            } else {
                C6518a.m23606k(NoticeBatchEditActivity.this.f70278a, message).m23618n(17, 0, 0).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeBatchEditActivity$e */
    public class C19211e implements C10400s.h0 {
        public C19211e() {
        }

        @Override // com.chaoxing.mobile.clouddisk.C10400s.h0
        /* renamed from: a */
        public void mo34947a(int code, String message) {
            if (TextUtils.equals(message, "保存成功")) {
                C6518a.m23606k(NoticeBatchEditActivity.this.f70278a, NoticeBatchEditActivity.this.f70278a.getString(C8207R.string.notice_save_cloud_success)).m23618n(17, 0, 0).m23623s();
            } else {
                C6518a.m23606k(NoticeBatchEditActivity.this.f70278a, message).m23618n(17, 0, 0).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeBatchEditActivity$f */
    public class C19212f implements Observer<List<DownCloudData>> {
        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<DownCloudData> list) {
            if (C33960f.m137141q(list)) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(list);
                NoticeBatchEditActivity.this.m75673v5(arrayList);
            }
        }

        public C19212f() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeBatchEditActivity$g */
    public class C19213g implements InterfaceC37456e {

        /* renamed from: a */
        public final /* synthetic */ ArrayList f70298a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.notify.ui.NoticeBatchEditActivity$g$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                NoticeBatchEditActivity.this.f70287j.setVisibility(8);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C19213g(final ArrayList val$list) {
            this.f70298a = val$list;
        }

        @Override // p741lf.InterfaceC37456e
        /* renamed from: a */
        public void mo39860a() {
            C37453b.m153853k().m153861o(NoticeBatchEditActivity.this.f70278a, this.f70298a);
            NoticeBatchEditActivity.this.f70287j.setVisibility(0);
            NoticeBatchEditActivity.this.getWeakHandler().postDelayed(new a(), C23470c.f86893b);
        }

        @Override // p741lf.InterfaceC37456e
        /* renamed from: b */
        public void mo39861b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeBatchEditActivity$h */
    public class RunnableC19214h implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC19214h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoticeBatchEditActivity.this.f70287j.setVisibility(8);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: f5 */
    private void m75668f5() {
        if (C33960f.m137131g(this.f70280c)) {
            return;
        }
        C10365p.m39541a(this.f70278a, new C19209c());
    }

    /* renamed from: i5 */
    private void m75669i5() {
        NoticeBatchEditAdapter noticeBatchEditAdapter = new NoticeBatchEditAdapter(this.f70278a, this.f70279b);
        this.f70282e = noticeBatchEditAdapter;
        noticeBatchEditAdapter.m75687r(this.f70290m);
        this.f70282e.m75686q(this.f70280c);
        this.f70281d.setAdapter(this.f70282e);
        this.f70282e.notifyDataSetChanged();
    }

    /* renamed from: j5 */
    private void m75670j5() {
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) findViewById(C8207R.id.v_attachment_list);
        this.f70281d = swipeRecyclerView;
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(this.f70278a));
        this.f70281d.setOnItemClickListener(this.f70291n);
    }

    /* renamed from: l5 */
    private void m75671l5() {
        TitleBarView titleBarView = (TitleBarView) findViewById(C8207R.id.v_title_bar);
        this.f70283f = titleBarView;
        titleBarView.f36798c.setText(getString(C8207R.string.common_batch_edit));
        this.f70283f.f36796a.setVisibility(0);
        this.f70283f.f36797b.setVisibility(0);
        this.f70283f.f36797b.setText(getString(C25727R.string.public_select_all));
        this.f70283f.f36797b.setTextColor(-16737793);
        this.f70283f.f36797b.setOnClickListener(this);
    }

    /* renamed from: n5 */
    private void m75672n5() {
        this.f70289l = (LinearLayout) findViewById(C8207R.id.ll_foot_view);
        TextView textView = (TextView) findViewById(C8207R.id.tv_save_to_cloud);
        this.f70284g = textView;
        textView.setOnClickListener(this);
        TextView textView2 = (TextView) findViewById(C8207R.id.tv_forward);
        this.f70285h = textView2;
        textView2.setOnClickListener(this);
        TextView textView3 = (TextView) findViewById(C8207R.id.tv_download);
        this.f70286i = textView3;
        textView3.setOnClickListener(this);
        View viewFindViewById = findViewById(C8207R.id.down_tip_view);
        this.f70287j = viewFindViewById;
        viewFindViewById.setVisibility(8);
        TextView textView4 = (TextView) findViewById(C8207R.id.tv_tip2);
        this.f70288k = textView4;
        textView4.setOnClickListener(this);
    }

    /* renamed from: g5 */
    public final void m75675g5() {
        if (C33960f.m137131g(this.f70280c)) {
            return;
        }
        C37452a.m153829d().m153830a(this.f70278a, this.f70280c).observe(this, new C19212f());
    }

    /* renamed from: h5 */
    public void m75676h5() {
        if (C33960f.m137131g(this.f70280c)) {
            return;
        }
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(9);
        C13449m.m51820J(this, 0, sourceData, this.f70280c);
    }

    /* renamed from: q5 */
    public boolean m75677q5() {
        return (this.f70280c.isEmpty() || this.f70279b.isEmpty() || this.f70280c.size() != this.f70279b.size()) ? false : true;
    }

    /* renamed from: s5 */
    public boolean m75678s5(Attachment attachment) {
        return this.f70280c.contains(attachment);
    }

    /* renamed from: t5 */
    public final void m75679t5(CloudDiskFile1 chooseFolder) {
        if (C33960f.m137131g(this.f70280c)) {
            return;
        }
        if (this.f70280c.size() <= 1) {
            C10400s.m39658n(this.f70278a).m39680s(this.f70278a, this.f70280c.get(0), chooseFolder, chooseFolder, new C19211e());
            return;
        }
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(9);
        C10400s.m39658n(this.f70278a).m39667e(this.f70278a, this.f70280c, sourceData, chooseFolder, chooseFolder, new C19210d());
    }

    /* renamed from: u5 */
    public final void m75680u5() {
        if (C33960f.m137131g(this.f70280c)) {
            C6784m.m24778n(this.f70289l, 8);
        } else {
            C6784m.m24778n(this.f70289l, 0);
        }
    }

    private void init() {
        m75671l5();
        m75672n5();
        m75670j5();
        m75669i5();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v5 */
    public void m75673v5(ArrayList<DownCloudData> list) {
        if (!C37453b.m153853k().m153858l()) {
            C37453b.m153853k().m153854g(this.f70278a, new C19213g(list));
            return;
        }
        C37453b.m153853k().m153861o(this.f70278a, list);
        this.f70287j.setVisibility(0);
        getWeakHandler().postDelayed(new RunnableC19214h(), C23470c.f86893b);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: e5 */
    public void m75674e5() {
        if (m75677q5()) {
            this.f70280c.clear();
            this.f70283f.f36797b.setText(getString(C25727R.string.public_select_all));
        } else {
            this.f70280c.clear();
            this.f70280c.addAll(this.f70279b);
            this.f70283f.f36797b.setText(getString(C25727R.string.public_cancel_select_all));
        }
        m75680u5();
        this.f70282e.m75686q(this.f70280c);
        this.f70282e.notifyDataSetChanged();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f70283f.f36797b) {
            m75674e5();
        } else if (view == this.f70284g) {
            m75668f5();
        } else if (view == this.f70285h) {
            m75676h5();
        } else if (view == this.f70286i) {
            m75675g5();
        } else if (view == this.f70288k) {
            CloudDownCenterActivity.m40207g5(this, "", null);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_notice_batch_edit);
        this.f70278a = this;
        ArrayList arrayList = (ArrayList) C12265d.m47318b().m47321d("NoticeCloudAttachments");
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Parcelable parcelable = (Parcelable) it.next();
                if (parcelable instanceof Attachment) {
                    this.f70279b.add((Attachment) parcelable);
                }
            }
            C12265d.m47318b().m47320c("NoticeCloudAttachments");
        }
        init();
        m75680u5();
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
