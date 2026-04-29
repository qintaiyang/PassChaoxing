package com.chaoxing.mobile.scan;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.DefaultActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.scan.C21893a;
import com.fanzhou.C25727R;
import com.fanzhou.document.SearchResultInfo;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.image.loader.LoadingException;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p1135yv.InterfaceC41779f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ScannedRecordsActivity extends DefaultActivity implements AdapterView.OnItemClickListener, View.OnClickListener, AdapterView.OnItemLongClickListener {

    /* renamed from: s */
    public static final String f80806s = "ScannedRecordsActivity";

    /* renamed from: a */
    public TextView f80807a;

    /* renamed from: b */
    public ImageView f80808b;

    /* renamed from: c */
    public Button f80809c;

    /* renamed from: d */
    public Button f80810d;

    /* renamed from: e */
    public TextView f80811e;

    /* renamed from: f */
    public RelativeLayout f80812f;

    /* renamed from: g */
    public ListView f80813g;

    /* renamed from: h */
    public View f80814h;

    /* renamed from: i */
    public View f80815i;

    /* renamed from: j */
    public RelativeLayout f80816j;

    /* renamed from: k */
    public GestureDetector f80817k;

    /* renamed from: l */
    public ArrayList<Map<String, Object>> f80818l;

    /* renamed from: m */
    public C21893a f80819m;

    /* renamed from: n */
    public C21891d f80820n;

    /* renamed from: o */
    public HandlerC21892e f80821o;

    /* renamed from: q */
    public int f80823q;

    /* renamed from: p */
    public int f80822p = 1;

    /* renamed from: r */
    public C21893a.b f80824r = new C21889b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.scan.ScannedRecordsActivity$a */
    public class C21888a implements InterfaceC41779f {
        public C21888a() {
        }

        @Override // p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View view, Bitmap loadedImage) {
            ScannedRecordsActivity.this.f80821o.obtainMessage(1).sendToTarget();
        }

        @Override // p1135yv.InterfaceC41779f
        public void onCancelled(String imageUri, View view) {
        }

        @Override // p1135yv.InterfaceC41779f
        public void onStarted(String imageUri, View view) {
        }

        @Override // p1135yv.InterfaceC41779f
        public void onFailed(String imageUri, View view, LoadingException loadingException) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.scan.ScannedRecordsActivity$b */
    public class C21889b implements C21893a.b {
        public C21889b() {
        }

        @Override // com.chaoxing.mobile.scan.C21893a.b
        public void onDelete(int position) {
            ScannedRecordsActivity.this.m87389s5(position);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.scan.ScannedRecordsActivity$c */
    public class C21890c extends Thread {
        final /* synthetic */ int val$position;

        public C21890c(final int val$position) {
            this.val$position = val$position;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            ScannedRecordsActivity.this.f80821o.obtainMessage(5, this.val$position, 0).sendToTarget();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.scan.ScannedRecordsActivity$d */
    public class C21891d extends Thread {
        private boolean finished = false;
        private boolean more;

        public C21891d(boolean more) {
            this.more = more;
        }

        public boolean isFinished() {
            return this.finished;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            if (this.more) {
                return;
            }
            ScannedRecordsActivity.this.f80821o.obtainMessage(2).sendToTarget();
        }

        public void setFinished(boolean finished) {
            this.finished = finished;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.scan.ScannedRecordsActivity$e */
    public class HandlerC21892e extends Handler {
        private static final int COVER_READY = 1;
        private static final int DATA_MORE = 3;
        private static final int DATA_MORE_OK = 4;
        private static final int DATA_READY = 0;
        protected static final int DATA_RESET = 2;
        private static final int DELETE_SUCCEESSED = 5;
        private static final int NO_RECORDS = 6;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC21892e() {
        }

        private void addContentList(ArrayList<Map<String, Object>> tempList) {
            if (tempList != null) {
                ScannedRecordsActivity.this.f80818l.addAll(tempList);
                tempList.clear();
                ScannedRecordsActivity.this.f80813g.setFooterDividersEnabled(true);
            }
        }

        private void updateCount(int num) {
            ScannedRecordsActivity.this.f80811e.setText(String.format("共%d条扫描记录", Integer.valueOf(num)));
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            switch (msg.what) {
                case 0:
                    ScannedRecordsActivity.this.f80814h.setVisibility(8);
                    updateCount(msg.arg1);
                    ScannedRecordsActivity.this.f80812f.setVisibility(0);
                    addContentList((ArrayList) msg.obj);
                    ScannedRecordsActivity.this.f80819m.notifyDataSetChanged();
                    break;
                case 1:
                    ScannedRecordsActivity.this.f80819m.notifyDataSetChanged();
                    break;
                case 2:
                    ScannedRecordsActivity.this.f80814h.setVisibility(0);
                    ScannedRecordsActivity.this.f80818l.clear();
                    ScannedRecordsActivity.this.f80819m.notifyDataSetChanged();
                    break;
                case 3:
                    if (ScannedRecordsActivity.this.f80822p < ScannedRecordsActivity.this.f80823q) {
                        ScannedRecordsActivity.m87381g5(ScannedRecordsActivity.this);
                        ScannedRecordsActivity.this.m87387n5(true);
                        break;
                    }
                    break;
                case 4:
                    ScannedRecordsActivity.this.f80816j.setVisibility(8);
                    addContentList((ArrayList) msg.obj);
                    if (ScannedRecordsActivity.this.f80822p == ScannedRecordsActivity.this.f80823q) {
                        ScannedRecordsActivity.this.f80813g.removeFooterView(ScannedRecordsActivity.this.f80815i);
                    }
                    ScannedRecordsActivity.this.f80819m.notifyDataSetChanged();
                    break;
                case 5:
                    ScannedRecordsActivity.this.f80818l.remove(msg.arg1);
                    ScannedRecordsActivity.this.f80819m.notifyDataSetChanged();
                    updateCount(ScannedRecordsActivity.this.f80818l.size());
                    if (ScannedRecordsActivity.this.f80818l.size() == 0) {
                        ScannedRecordsActivity.this.m87386u5(false);
                        ScannedRecordsActivity.this.m87391v5();
                        ScannedRecordsActivity.this.f80812f.setVisibility(8);
                        ScannedRecordsActivity.this.f80813g.setFooterDividersEnabled(false);
                        break;
                    }
                    break;
                case 6:
                    ScannedRecordsActivity.this.f80814h.setVisibility(8);
                    ScannedRecordsActivity.this.m87391v5();
                    C6518a.m23606k(ScannedRecordsActivity.this, "暂无扫描记录").m23623s();
                    break;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id2) {
        m87386u5(true);
        this.f80819m.m87395d(position);
        return true;
    }

    /* renamed from: g5 */
    public static /* synthetic */ int m87381g5(ScannedRecordsActivity scannedRecordsActivity) {
        int i11 = scannedRecordsActivity.f80822p;
        scannedRecordsActivity.f80822p = i11 + 1;
        return i11;
    }

    private void initView() {
        TextView textView = (TextView) findViewById(C8207R.id.tvTitle);
        this.f80807a = textView;
        textView.setText("扫描历史");
        ImageView imageView = (ImageView) findViewById(C8207R.id.btnDone);
        this.f80808b = imageView;
        imageView.setVisibility(8);
        Button button = (Button) findViewById(C8207R.id.btnLeft);
        this.f80809c = button;
        button.setText("完成");
        Button button2 = (Button) findViewById(C8207R.id.btnRight2);
        this.f80810d = button2;
        button2.setText("删除");
        this.f80813g = (ListView) findViewById(C8207R.id.lvContent);
        this.f80814h = findViewById(C8207R.id.pbWait);
        this.f80811e = (TextView) findViewById(C8207R.id.tvCount);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(C25727R.id.rlCount);
        this.f80812f = relativeLayout;
        relativeLayout.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u5 */
    public void m87386u5(boolean b11) {
        this.f80809c.setVisibility(b11 ? 0 : 8);
        this.f80810d.setVisibility(b11 ? 0 : 8);
        this.f80808b.setVisibility(b11 ? 8 : 0);
        this.f80819m.m87396e(b11);
        this.f80819m.notifyDataSetChanged();
    }

    /* renamed from: n5 */
    public void m87387n5(boolean more) {
        C21891d c21891d = this.f80820n;
        if (c21891d != null) {
            c21891d.setFinished(true);
        }
        C21891d c21891d2 = new C21891d(more);
        this.f80820n = c21891d2;
        c21891d2.start();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f80819m.m87393b()) {
            m87386u5(false);
        } else {
            super.onBackPressed();
        }
    }

    /* renamed from: q5 */
    public final void m87388q5() {
        this.f80819m.m87392a();
    }

    /* renamed from: s5 */
    public final void m87389s5(final int position) {
        new C21890c(position).start();
    }

    /* renamed from: t5 */
    public final void m87390t5(List<Map<String, Object>> list) {
        if (list == null) {
            return;
        }
        Iterator<Map<String, Object>> it = list.iterator();
        while (it.hasNext()) {
            C25836a.m105597h().m105607l(((SearchResultInfo) it.next().get("resultInfo")).getCoverUrl(), new C21888a());
        }
    }

    /* renamed from: v5 */
    public final void m87391v5() {
        View viewFindViewById = findViewById(C8207R.id.view_no_content);
        ((ImageView) viewFindViewById.findViewById(C8207R.id.iv_item)).setImageResource(C8207R.drawable.iv_no_scan);
        ((TextView) viewFindViewById.findViewById(C8207R.id.tvText)).setText(C8207R.string.no_scan_history);
        ((TextView) viewFindViewById.findViewById(C8207R.id.tvTips)).setText(C8207R.string.no_scan_tips);
        viewFindViewById.setVisibility(0);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent ev2) {
        NBSGestureInstrument.dispatchTouchEvent(ev2);
        GestureDetector gestureDetector = this.f80817k;
        if (gestureDetector != null && gestureDetector.onTouchEvent(ev2)) {
            return true;
        }
        return super.dispatchTouchEvent(ev2);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        C6335d.m22919d().mo22909i(f80806s, "v.getId():" + v11.getId());
        int id2 = v11.getId();
        if (id2 == C8207R.id.btnLeft) {
            m87386u5(false);
        } else if (id2 == C8207R.id.btnDone) {
            super.onBackPressed();
        } else if (id2 == C8207R.id.btnRight2) {
            m87388q5();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.scanned_records);
        initView();
        this.f80818l = new ArrayList<>();
        this.f80821o = new HandlerC21892e();
        C21893a c21893a = new C21893a(this, this.f80818l, C8207R.layout.scanned_records_list_item);
        this.f80819m = c21893a;
        c21893a.m87397f(this.f80824r);
        this.f80813g.setAdapter((ListAdapter) this.f80819m);
        this.f80813g.setOnItemClickListener(this);
        this.f80813g.setOnItemLongClickListener(this);
        this.f80808b.setOnClickListener(this);
        this.f80809c.setOnClickListener(this);
        this.f80810d.setOnClickListener(this);
        m87387n5(false);
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        if (position >= this.f80818l.size()) {
            NBSActionInstrumentation.onItemClickExit();
            return;
        }
        if (this.f80819m.m87393b()) {
            this.f80819m.m87395d(position);
            NBSActionInstrumentation.onItemClickExit();
            return;
        }
        SearchResultInfo searchResultInfo = (SearchResultInfo) this.f80818l.get(position).get("resultInfo");
        Intent intent = new Intent(this, (Class<?>) CaptureISBNLoading.class);
        intent.putExtra("CaptureIsbn", searchResultInfo.getIsbn().replaceAll("·", "").replaceAll(Constants.ACCEPT_TIME_SEPARATOR_SERVER, ""));
        startActivity(intent);
        NBSActionInstrumentation.onItemClickExit();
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
    }
}
