package com.chaoxing.mobile.upload;

import android.R;
import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.bookshelf.imports.C6654l;
import com.chaoxing.core.DefaultFragmentActivity;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.C8510b0;
import com.chaoxing.upload.entity.UploadFileInfo;
import com.chaoxing.upload.service.UploadService;
import com.fanzhou.C25727R;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.GestureDetectorOnGestureListenerC26105k;
import com.fanzhou.widget.GestureRelativeLayout;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import et.C32900a;
import ie.C33960f;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import l30.C37317b;
import p694jt.C35200b;
import p751lw.C37566a;
import p878q9.C39258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class FileUploadActivity extends DefaultFragmentActivity implements View.OnClickListener, AbsListView.OnScrollListener {

    /* renamed from: A */
    public Animation f83866A;

    /* renamed from: B */
    public Animation f83867B;

    /* renamed from: C */
    public GestureRelativeLayout f83868C;

    /* renamed from: D */
    public GestureDetector f83869D;

    /* renamed from: E */
    public LayoutInflater f83870E;

    /* renamed from: F */
    public C22720b f83871F;

    /* renamed from: G */
    public C22712h f83872G;

    /* renamed from: c */
    public Button f83877c;

    /* renamed from: d */
    public Button f83878d;

    /* renamed from: e */
    public TextView f83879e;

    /* renamed from: f */
    public LinearLayout f83880f;

    /* renamed from: g */
    public ListView f83881g;

    /* renamed from: h */
    public C22713i f83882h;

    /* renamed from: i */
    public View f83883i;

    /* renamed from: j */
    public View f83884j;

    /* renamed from: k */
    public View f83885k;

    /* renamed from: l */
    public View f83886l;

    /* renamed from: m */
    public View f83887m;

    /* renamed from: n */
    public RelativeLayout f83888n;

    /* renamed from: r */
    public int f83892r;

    /* renamed from: s */
    public int f83893s;

    /* renamed from: w */
    public List<UploadFileInfo> f83897w;

    /* renamed from: x */
    public List<UploadFileInfo> f83898x;

    /* renamed from: y */
    public C32900a f83899y;

    /* renamed from: z */
    public C6654l f83900z;

    /* renamed from: a */
    public TextView f83875a = null;

    /* renamed from: b */
    public ImageView f83876b = null;

    /* renamed from: o */
    public int f83889o = 1;

    /* renamed from: p */
    public int f83890p = 0;

    /* renamed from: q */
    public int f83891q = 10;

    /* renamed from: t */
    public boolean f83894t = false;

    /* renamed from: u */
    public boolean f83895u = false;

    /* renamed from: v */
    public final int f83896v = 0;

    /* renamed from: H */
    public Context f83873H = this;

    /* renamed from: I */
    @SuppressLint({"HandlerLeak"})
    public Handler f83874I = new HandlerC22708d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.upload.FileUploadActivity$a */
    public class C22705a extends GestureDetectorOnGestureListenerC26105k {
        public C22705a(Context context) {
            super(context);
        }

        @Override // com.fanzhou.util.GestureDetectorOnGestureListenerC26105k
        /* renamed from: g */
        public void mo43977g() {
            FileUploadActivity.this.finish();
            FileUploadActivity.this.overridePendingTransition(C25727R.anim.scale_in_left, C25727R.anim.slide_out_right);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.upload.FileUploadActivity$b */
    public class AnimationAnimationListenerC22706b implements Animation.AnimationListener {
        public AnimationAnimationListenerC22706b() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            FileUploadActivity.this.f83886l.setVisibility(0);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.upload.FileUploadActivity$c */
    public class AnimationAnimationListenerC22707c implements Animation.AnimationListener {
        public AnimationAnimationListenerC22707c() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            FileUploadActivity.this.f83886l.setVisibility(8);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.upload.FileUploadActivity$d */
    public class HandlerC22708d extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC22708d() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            C35200b c35200b;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (msg.what == 0 && (c35200b = (C35200b) msg.obj) != null) {
                FileUploadActivity.this.f83889o = c35200b.m139990b();
                FileUploadActivity.this.f83892r = c35200b.m139989a();
                if (FileUploadActivity.this.f83892r % FileUploadActivity.this.f83891q == 0) {
                    FileUploadActivity fileUploadActivity = FileUploadActivity.this;
                    fileUploadActivity.f83890p = fileUploadActivity.f83892r / FileUploadActivity.this.f83891q;
                } else {
                    FileUploadActivity fileUploadActivity2 = FileUploadActivity.this;
                    fileUploadActivity2.f83890p = (fileUploadActivity2.f83892r / FileUploadActivity.this.f83891q) + 1;
                }
                if (FileUploadActivity.this.f83889o < FileUploadActivity.this.f83890p) {
                    FileUploadActivity.this.f83895u = true;
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.upload.FileUploadActivity$e */
    public class C22709e extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ boolean f83904a;

        public C22709e(final boolean val$add) {
            this.f83904a = val$add;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            FileUploadActivity.this.f83874I.obtainMessage(0, obj).sendToTarget();
            FileUploadActivity.this.f83885k.setVisibility(8);
            FileUploadActivity.this.f83888n.setVisibility(8);
            FileUploadActivity.this.f83881g.setFooterDividersEnabled(false);
            if (FileUploadActivity.this.f83897w.size() == 0) {
                FileUploadActivity.this.f83884j.setVisibility(0);
                FileUploadActivity.this.f83883i.setVisibility(8);
            } else {
                FileUploadActivity.this.f83883i.setVisibility(0);
                FileUploadActivity.this.f83884j.setVisibility(8);
            }
            FileUploadActivity.this.f83894t = false;
            FileUploadActivity.this.f83882h.notifyDataSetChanged();
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            if (this.f83904a) {
                FileUploadActivity.this.f83881g.setFooterDividersEnabled(true);
                FileUploadActivity.this.f83888n.setVisibility(0);
            } else {
                FileUploadActivity.this.f83881g.setFooterDividersEnabled(false);
                FileUploadActivity.this.f83885k.setVisibility(0);
                FileUploadActivity.this.f83897w.clear();
            }
            FileUploadActivity.this.f83894t = true;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
            FileUploadActivity.this.f83897w.add((UploadFileInfo) obj);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.upload.FileUploadActivity$f */
    public class C22710f extends C26058b {
        public C22710f() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            FileUploadActivity.this.f83874I.obtainMessage(0, obj).sendToTarget();
            FileUploadActivity.this.f83885k.setVisibility(8);
            FileUploadActivity.this.f83888n.setVisibility(8);
            FileUploadActivity.this.f83881g.setFooterDividersEnabled(false);
            if (FileUploadActivity.this.f83898x.size() > 0) {
                FileUploadActivity.this.f83897w.clear();
                FileUploadActivity.this.f83897w.addAll(FileUploadActivity.this.f83898x);
                FileUploadActivity.this.f83882h.notifyDataSetChanged();
            }
            FileUploadActivity.this.f83894t = false;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            FileUploadActivity.this.f83898x.clear();
            FileUploadActivity.this.f83894t = true;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
            FileUploadActivity.this.f83898x.add((UploadFileInfo) obj);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.upload.FileUploadActivity$g */
    public class C22711g implements PopupWindow.OnDismissListener {
        public C22711g() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            if (FileUploadActivity.this.f83900z != null) {
                FileUploadActivity.this.f83900z.m24200n();
            }
            FileUploadActivity.this.f83886l.startAnimation(FileUploadActivity.this.f83867B);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.upload.FileUploadActivity$h */
    public class C22712h extends BroadcastReceiver {
        public C22712h() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context arg0, Intent arg1) {
            if (arg1.getAction().equals(C37566a.f138572e)) {
                FileUploadActivity.this.m91016F5();
                if (FileUploadActivity.this.f83899y.m133733f(FileUploadActivity.this.f83893s).size() == 0) {
                    FileUploadActivity.this.f83880f.setVisibility(8);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.upload.FileUploadActivity$i */
    public class C22713i extends BaseAdapter {

        /* renamed from: a */
        public List<UploadFileInfo> f83909a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.upload.FileUploadActivity$i$a */
        public class a {

            /* renamed from: a */
            public TextView f83911a;

            /* renamed from: b */
            public TextView f83912b;

            /* renamed from: c */
            public TextView f83913c;

            public a() {
            }

            public /* synthetic */ a(C22713i c22713i, C22705a c22705a) {
                this();
            }
        }

        @Override // android.widget.Adapter
        public long getItemId(int arg0) {
            return arg0;
        }

        public C22713i(Context context, List<UploadFileInfo> uploadList) {
            this.f83909a = uploadList;
        }

        /* renamed from: a */
        public void m91017a(UploadFileInfo uploadfileinfo) {
            this.f83909a.add(r0.size() - 1, uploadfileinfo);
            notifyDataSetChanged();
        }

        @SuppressLint({"SimpleDateFormat"})
        /* renamed from: b */
        public final String m91018b(long time) {
            return new SimpleDateFormat(C37317b.f137893b).format(new Date(time)).toString();
        }

        /* renamed from: c */
        public void m91019c(UploadFileInfo uploadfileinfo) {
            this.f83909a.remove(uploadfileinfo);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.f83909a.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int arg0) {
            return this.f83909a.get(arg0);
        }

        @Override // android.widget.Adapter
        public View getView(int arg0, View arg1, ViewGroup arg2) {
            View viewInflate;
            a aVar;
            if (arg1 == null) {
                aVar = new a(this, null);
                viewInflate = FileUploadActivity.this.f83870E.inflate(C8207R.layout.book_upload_record_item, (ViewGroup) null);
                aVar.f83911a = (TextView) viewInflate.findViewById(C8207R.id.tvBookTitle);
                aVar.f83912b = (TextView) viewInflate.findViewById(C8207R.id.tvAutor);
                aVar.f83913c = (TextView) viewInflate.findViewById(C8207R.id.tvUploadDate);
                viewInflate.setTag(aVar);
            } else {
                viewInflate = arg1;
                aVar = (a) arg1.getTag();
            }
            UploadFileInfo uploadFileInfo = this.f83909a.get(arg0);
            aVar.f83911a.setText(uploadFileInfo.getTitle());
            aVar.f83912b.setText("作者：" + uploadFileInfo.getAutor());
            aVar.f83913c.setText(m91018b(uploadFileInfo.getUploadTime()));
            return viewInflate;
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        if (totalItemCount == firstVisibleItem + visibleItemCount && totalItemCount > 2 && this.f83895u && !this.f83894t && C33960f.m137136l(this.f83873H)) {
            m91015E5();
        }
    }

    /* renamed from: A5 */
    private void m90986A5() {
        View viewFindViewById = findViewById(C8207R.id.llcontent);
        this.f83883i = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f83886l = findViewById(C8207R.id.topView);
        this.f83885k = findViewById(C8207R.id.pbContentWait);
        View viewFindViewById2 = findViewById(C8207R.id.view_no_content);
        this.f83884j = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        this.f83881g = (ListView) findViewById(C8207R.id.lvUploadRecords);
        this.f83876b = (ImageView) findViewById(C8207R.id.btnBack);
        this.f83879e = (TextView) findViewById(C8207R.id.tvTip);
        this.f83878d = (Button) findViewById(C8207R.id.btn_Upload);
        this.f83880f = (LinearLayout) findViewById(C8207R.id.btnUploading);
        Button button = (Button) findViewById(C8207R.id.btnNocontentUpload);
        this.f83877c = button;
        button.setVisibility(0);
        this.f83875a = (TextView) findViewById(C8207R.id.title);
        int intExtra = getIntent().getIntExtra("uploadType", UploadFileInfo.bookType);
        this.f83893s = intExtra;
        if (intExtra == UploadFileInfo.bookType) {
            this.f83875a.setText(C25727R.string.book_upload);
            this.f83879e.setText(C25727R.string.upload_book_tip);
        } else {
            this.f83875a.setText(C25727R.string.audio_upload);
            this.f83879e.setText(C25727R.string.upload_audio_tip);
        }
        this.f83876b.setOnClickListener(this);
        this.f83877c.setOnClickListener(this);
        this.f83878d.setOnClickListener(this);
        this.f83880f.setOnClickListener(this);
        this.f83868C = (GestureRelativeLayout) findViewById(C8207R.id.libContentConter);
        GestureDetector gestureDetector = new GestureDetector(this, new C22705a(this));
        this.f83869D = gestureDetector;
        this.f83868C.setGestureDetector(gestureDetector);
    }

    /* renamed from: C5 */
    private void m90987C5(final boolean add) {
        C22720b c22720b = this.f83871F;
        if (c22720b != null && !c22720b.m106461l()) {
            this.f83871F.m106455d(true);
        }
        C22720b c22720b2 = new C22720b(new C22709e(add));
        this.f83871F = c22720b2;
        c22720b2.m106456f(String.format(C8510b0.f27862C, Integer.valueOf(this.f83893s), Integer.valueOf(this.f83889o)));
    }

    /* renamed from: H5 */
    private void m90989H5() {
        LayoutInflater layoutInflater = (LayoutInflater) this.f83873H.getSystemService("layout_inflater");
        this.f83870E = layoutInflater;
        View viewInflate = layoutInflater.inflate(C25727R.layout.listview_footer_more, (ViewGroup) null);
        this.f83887m = viewInflate;
        RelativeLayout relativeLayout = (RelativeLayout) viewInflate.findViewById(C8207R.id.rlWaitMore);
        this.f83888n = relativeLayout;
        relativeLayout.setVisibility(8);
        this.f83881g.addFooterView(this.f83887m);
        this.f83881g.setFooterDividersEnabled(false);
        this.f83897w = new ArrayList();
        this.f83898x = new ArrayList();
        C22713i c22713i = new C22713i(this.f83873H, this.f83897w);
        this.f83882h = c22713i;
        this.f83881g.setAdapter((ListAdapter) c22713i);
        this.f83881g.setOnScrollListener(this);
        C32900a c32900aM133727h = C32900a.m133727h(this.f83873H);
        this.f83899y = c32900aM133727h;
        if (c32900aM133727h.m133733f(this.f83893s).size() == 0) {
            this.f83880f.setVisibility(8);
        }
    }

    /* renamed from: E5 */
    public final void m91015E5() {
        this.f83889o++;
        m90987C5(true);
    }

    /* renamed from: F5 */
    public final void m91016F5() {
        C22720b c22720b = this.f83871F;
        if (c22720b != null && !c22720b.m106461l()) {
            this.f83871F.m106455d(true);
        }
        C22720b c22720b2 = new C22720b(new C22710f());
        this.f83871F = c22720b2;
        this.f83889o = 1;
        c22720b2.m106456f(String.format(C8510b0.f27862C, Integer.valueOf(this.f83893s), Integer.valueOf(this.f83889o)));
    }

    @Override // android.app.Activity
    public void finish() {
        C6654l c6654l = this.f83900z;
        if (c6654l != null) {
            c6654l.m24200n();
        }
        C22720b c22720b = this.f83871F;
        if (c22720b != null && !c22720b.m106461l()) {
            this.f83871F.m106455d(true);
        }
        super.finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        if (this.f83872G != null) {
            LocalBroadcastManager.getInstance(this).unregisterReceiver(this.f83872G);
        }
        super.onDestroy();
    }

    /* renamed from: G5 */
    private void m90988G5() throws Resources.NotFoundException {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.fade_in);
        this.f83866A = animationLoadAnimation;
        animationLoadAnimation.setAnimationListener(new AnimationAnimationListenerC22706b());
        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.fade_out);
        this.f83867B = animationLoadAnimation2;
        animationLoadAnimation2.setAnimationListener(new AnimationAnimationListenerC22707c());
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 65281 && resultCode == -1) {
            m91016F5();
        }
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
        overridePendingTransition(C25727R.anim.scale_in_left, C25727R.anim.slide_out_right);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View arg0) {
        NBSActionInstrumentation.onClickEventEnter(arg0);
        int id2 = arg0.getId();
        if (id2 == C8207R.id.btnBack) {
            finish();
            overridePendingTransition(C25727R.anim.scale_in_left, C25727R.anim.slide_out_right);
        } else if (id2 == C8207R.id.btnNocontentUpload) {
            if (!C33960f.m137136l(this.f83873H)) {
                C6518a.m23605j(this.f83873H, C25727R.string.no_network).m23623s();
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            this.f83886l.setVisibility(0);
            this.f83886l.startAnimation(this.f83866A);
            C22722d c22722d = new C22722d(this.f83873H, C39258a.m159706h(this).getDirectory().getAbsolutePath(), this.f83893s);
            this.f83900z = c22722d;
            c22722d.setOnDismissListener(new C22711g());
            this.f83900z.showAtLocation(getWindow().getDecorView(), 80, 0, 0);
            C6778g.m24682d().m24684b(this.f83900z);
        } else if (id2 == C8207R.id.btn_Upload) {
            if (!C33960f.m137136l(this.f83873H)) {
                C6518a.m23605j(this.f83873H, C25727R.string.no_network).m23623s();
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            this.f83886l.setVisibility(0);
            this.f83886l.startAnimation(this.f83866A);
            C22722d c22722d2 = new C22722d(this.f83873H, C39258a.m159706h(this).getDirectory().getAbsolutePath(), this.f83893s);
            this.f83900z = c22722d2;
            c22722d2.setOnDismissListener(new C22711g());
            this.f83900z.showAtLocation(getWindow().getDecorView(), 80, 0, 0);
            C6778g.m24682d().m24684b(this.f83900z);
        } else if (id2 == C8207R.id.btnUploading) {
            startActivity(new Intent(this.f83873H, (Class<?>) FileUploadDetailActivity.class));
            overridePendingTransition(C8207R.anim.slide_in_right, C25727R.anim.scale_out_left);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) throws Resources.NotFoundException {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_book_upload);
        m90986A5();
        m90989H5();
        startService(new Intent(this, (Class<?>) UploadService.class));
        C8104e.m30969l().m30972e(UploadService.class);
        m90988G5();
        m90987C5(false);
        this.f83872G = new C22712h();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(C37566a.f138572e);
        LocalBroadcastManager.getInstance(this).registerReceiver(this.f83872G, intentFilter);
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

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        if (this.f83899y.m133733f(this.f83893s).size() == 0) {
            this.f83880f.setVisibility(8);
        } else {
            this.f83880f.setVisibility(0);
        }
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView arg0, int arg1) {
    }
}
