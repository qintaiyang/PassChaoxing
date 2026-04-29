package com.fanzhou.scholarship.p293ui;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import bw.C3030c;
import com.bumptech.glide.disklrucache.C5406b;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.bookshelf.C6606a;
import com.chaoxing.bookshelf.dao.C6619i;
import com.chaoxing.core.DefaultActivity;
import com.chaoxing.core.util.C6773b;
import com.chaoxing.core.util.C6782k;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.dao.InterfaceC6834g;
import com.chaoxing.pathserver.AbstractHandlerC23484a;
import com.chaoxing.pathserver.PathRequestActivity;
import com.chaoxing.pathserver.PathResponse;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.video.document.VideoSeriesInfo;
import com.chaoxing.video.player.SsvideoPlayerActivity;
import com.fanzhou.C25727R;
import com.fanzhou.document.SearchResultInfo;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.image.loader.LoadingException;
import com.fanzhou.p295ui.SpeechActivity;
import com.fanzhou.scholarship.document.BookInfo;
import com.fanzhou.scholarship.document.C25893a;
import com.fanzhou.scholarship.document.JourCategoryInfo;
import com.fanzhou.scholarship.widget.SelectBar;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26109o;
import com.fanzhou.util.C26112r;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.util.GestureDetectorOnGestureListenerC26105k;
import com.fanzhou.widget.GestureRelativeLayout;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import cw.C32306b;
import cw.C32307c;
import cw.C32308d;
import java.io.File;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import lt.C37562f;
import mm.C37784b;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1100xv.C41488a;
import p1135yv.InterfaceC41779f;
import p1161zl.C41948a;
import p556ew.C32910b;
import wf.C41199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ResourceChannelActivity extends DefaultActivity implements View.OnClickListener, TextView.OnEditorActionListener, AdapterView.OnItemClickListener, AbsListView.OnScrollListener {

    /* renamed from: R */
    public static final int f99466R;

    /* renamed from: S */
    public static final int f99467S;

    /* renamed from: T */
    public static final int f99468T;

    /* renamed from: U */
    public static final int f99469U;

    /* renamed from: V */
    public static final int f99470V;

    /* renamed from: W */
    public static final int f99471W;

    /* renamed from: X */
    public static final int f99472X = 100;

    /* renamed from: Y */
    public static final int f99473Y = 10;

    /* renamed from: Z */
    public static final int f99474Z = 2;

    /* renamed from: a0 */
    public static final int f99475a0 = 3;

    /* renamed from: b0 */
    public static String f99476b0;

    /* renamed from: A */
    public RelativeLayout f99477A;

    /* renamed from: D */
    public Map<String, ArrayList<Map<String, Object>>> f99480D;

    /* renamed from: E */
    public ImageView f99481E;

    /* renamed from: F */
    public C25836a f99482F;

    /* renamed from: G */
    public AbstractHandlerC23484a f99483G;

    /* renamed from: H */
    public InterfaceC6834g f99484H;

    /* renamed from: J */
    public String f99486J;

    /* renamed from: K */
    public boolean f99487K;

    /* renamed from: L */
    public C26023n f99488L;

    /* renamed from: M */
    public ProgressDialog f99489M;

    /* renamed from: N */
    public int f99490N;

    /* renamed from: O */
    public String f99491O;

    /* renamed from: Q */
    public String f99493Q;

    /* renamed from: d */
    public C26020k f99497d;

    /* renamed from: e */
    public C26024o f99498e;

    /* renamed from: f */
    public C26022m f99499f;

    /* renamed from: g */
    public ArrayList<Map<String, Object>> f99500g;

    /* renamed from: h */
    public ArrayList<Map<String, Object>> f99501h;

    /* renamed from: i */
    public ArrayList<Map<String, Object>> f99502i;

    /* renamed from: j */
    public GestureRelativeLayout f99503j;

    /* renamed from: k */
    public EditText f99504k;

    /* renamed from: l */
    public ImageView f99505l;

    /* renamed from: m */
    public ImageView f99506m;

    /* renamed from: n */
    public LinearLayout f99507n;

    /* renamed from: o */
    public LinearLayout f99508o;

    /* renamed from: p */
    public SelectBar f99509p;

    /* renamed from: q */
    public ListView f99510q;

    /* renamed from: r */
    public View f99511r;

    /* renamed from: s */
    public Button f99512s;

    /* renamed from: t */
    public String f99513t;

    /* renamed from: u */
    public Intent f99514u;

    /* renamed from: v */
    public HandlerC25982j f99515v;

    /* renamed from: w */
    public C25983k f99516w;

    /* renamed from: z */
    public GestureDetector f99519z;

    /* renamed from: a */
    public String f99494a = ResourceChannelActivity.class.getSimpleName();

    /* renamed from: b */
    public int f99495b = f99466R;

    /* renamed from: c */
    public boolean f99496c = false;

    /* renamed from: x */
    public int f99517x = 0;

    /* renamed from: y */
    public boolean f99518y = false;

    /* renamed from: B */
    public int f99478B = 0;

    /* renamed from: C */
    public int f99479C = 1;

    /* renamed from: I */
    public String f99485I = C37784b.m155439e();

    /* renamed from: P */
    public SelectBar.InterfaceC26041c f99492P = new C25978f();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.ResourceChannelActivity$a */
    public class HandlerC25973a extends AbstractHandlerC23484a {
        public HandlerC25973a() {
        }

        @Override // com.chaoxing.pathserver.AbstractHandlerC23484a
        public void processPathResponse(String bookProtocol, PathResponse response) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.scholarship.ui.ResourceChannelActivity$b */
    public class RunnableC25974b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$channel;

        public RunnableC25974b(final int val$channel) {
            this.val$channel = val$channel;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ResourceChannelActivity.this.f99495b = this.val$channel;
            ResourceChannelActivity.this.f99509p.m106338i(ResourceChannelActivity.this.m106109O5());
            ResourceChannelActivity.this.m106115W5();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.scholarship.ui.ResourceChannelActivity$c */
    public class RunnableC25975c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC25975c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ResourceChannelActivity.this.f99509p.fullScroll(17);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.scholarship.ui.ResourceChannelActivity$d */
    public class RunnableC25976d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$direction;

        public RunnableC25976d(final int val$direction) {
            this.val$direction = val$direction;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ResourceChannelActivity.this.f99509p.fullScroll(this.val$direction);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.ResourceChannelActivity$e */
    public class C25977e extends GestureDetectorOnGestureListenerC26105k {
        public C25977e(Context context) {
            super(context);
        }

        @Override // com.fanzhou.util.GestureDetectorOnGestureListenerC26105k
        /* renamed from: d */
        public boolean mo106128d() {
            if (!m106129k(ResourceChannelActivity.m106078U4(ResourceChannelActivity.this))) {
                ResourceChannelActivity.m106081a5(ResourceChannelActivity.this);
            }
            return super.mo106128d();
        }

        @Override // com.fanzhou.util.GestureDetectorOnGestureListenerC26105k
        /* renamed from: g */
        public void mo43977g() {
            if (m106129k(ResourceChannelActivity.m106079W4(ResourceChannelActivity.this))) {
                return;
            }
            ResourceChannelActivity.m106080X4(ResourceChannelActivity.this);
            ResourceChannelActivity.this.finish();
        }

        /* renamed from: k */
        public final boolean m106129k(int selectedPostion) {
            if (ResourceChannelActivity.this.f99509p == null || ResourceChannelActivity.this.f99509p.getChildCount() == 0) {
                C6335d.m22919d().mo22907e(ResourceChannelActivity.this.f99494a, "select bar is null or size == 0 ! error!");
                return false;
            }
            ViewGroup viewGroup = (ViewGroup) ResourceChannelActivity.this.f99509p.getChildAt(0);
            if (selectedPostion > C32306b.f124756b - 1 || selectedPostion < ResourceChannelActivity.f99466R || viewGroup.getChildAt(selectedPostion) == null) {
                return false;
            }
            viewGroup.getChildAt(selectedPostion).performClick();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.ResourceChannelActivity$f */
    public class C25978f implements SelectBar.InterfaceC26041c {
        public C25978f() {
        }

        /* renamed from: b */
        public final void m106131b() {
            C25983k c25983k = ResourceChannelActivity.this.f99516w;
            if (c25983k != null) {
                c25983k.setFinished(true);
            }
            ResourceChannelActivity.this.f99511r.setVisibility(8);
            ResourceChannelActivity.this.f99500g.clear();
            ResourceChannelActivity.this.f99501h.clear();
            ListAdapter adapter = ResourceChannelActivity.this.f99510q.getAdapter();
            ResourceChannelActivity resourceChannelActivity = ResourceChannelActivity.this;
            C26020k c26020k = resourceChannelActivity.f99497d;
            if (adapter == c26020k) {
                c26020k.notifyDataSetChanged();
            } else {
                resourceChannelActivity.f99498e.notifyDataSetChanged();
            }
        }

        @Override // com.fanzhou.scholarship.widget.SelectBar.InterfaceC26041c
        /* renamed from: a */
        public void mo106130a(View view) {
            if (view.getId() == C25727R.id.llChapter) {
                ResourceChannelActivity.this.f99495b = ResourceChannelActivity.f99467S;
            } else if (view.getId() == C25727R.id.llBook) {
                ResourceChannelActivity.this.f99495b = ResourceChannelActivity.f99466R;
            } else if (view.getId() == C25727R.id.llJournal) {
                ResourceChannelActivity.this.f99495b = ResourceChannelActivity.f99468T;
            } else if (view.getId() == C25727R.id.llVideo) {
                ResourceChannelActivity.this.f99495b = ResourceChannelActivity.f99470V;
            } else if (view.getId() == C25727R.id.llThesis) {
                ResourceChannelActivity.this.f99495b = ResourceChannelActivity.f99471W;
            }
            ResourceChannelActivity.this.m106115W5();
        }

        @Override // com.fanzhou.scholarship.widget.SelectBar.InterfaceC26041c
        public void moveAnimationOver() {
            int iM131666j = C32307c.m131657h().m131666j();
            int i11 = ResourceChannelActivity.this.f99495b;
            int i12 = ResourceChannelActivity.f99467S;
            if (i11 != i12) {
                int i13 = ResourceChannelActivity.this.f99495b;
                int i14 = ResourceChannelActivity.f99471W;
                if (i13 != i14) {
                    int i15 = ResourceChannelActivity.this.f99495b;
                    int i16 = ResourceChannelActivity.f99466R;
                    if (i15 != i16) {
                        int i17 = ResourceChannelActivity.this.f99495b;
                        int i18 = ResourceChannelActivity.f99468T;
                        if (i17 != i18) {
                            int i19 = ResourceChannelActivity.this.f99495b;
                            int i21 = ResourceChannelActivity.f99470V;
                            if (i19 == i21) {
                                ResourceChannelActivity.this.m106124g6(i21, "");
                                return;
                            }
                            return;
                        }
                        ResourceChannelActivity.this.m106124g6(i18, String.format(C32308d.f124766A, Integer.valueOf(iM131666j)));
                        return;
                    }
                    ResourceChannelActivity.this.m106124g6(i16, C32308d.f124829r);
                    return;
                }
                ResourceChannelActivity.this.m106124g6(i14, C32308d.f124835u);
                return;
            }
            ResourceChannelActivity.this.m106124g6(i12, C32308d.f124833t);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.ResourceChannelActivity$g */
    public class C25979g implements InterfaceC41779f {

        /* renamed from: a */
        public final /* synthetic */ String f99522a;

        /* renamed from: b */
        public final /* synthetic */ int f99523b;

        public C25979g(final String val$dxid, final int val$channel) {
            this.f99522a = val$dxid;
            this.f99523b = val$channel;
        }

        @Override // p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View view, Bitmap loadedImage) throws Throwable {
            if (loadedImage == null) {
                return;
            }
            String strM4701j = C3030c.m4701j(this.f99522a);
            if (C26117w.m106865q(strM4701j)) {
                return;
            }
            C26119y.m106937n0(loadedImage, strM4701j, 100);
            if (this.f99523b != ResourceChannelActivity.f99470V) {
                ResourceChannelActivity.this.f99497d.notifyDataSetChanged();
            } else {
                ResourceChannelActivity.this.f99498e.notifyDataSetChanged();
            }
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
    /* renamed from: com.fanzhou.scholarship.ui.ResourceChannelActivity$h */
    public class DialogInterfaceOnClickListenerC25980h implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EditText f99525a;

        public DialogInterfaceOnClickListenerC25980h(final EditText val$etEmail) {
            this.f99525a = val$etEmail;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            String strM106265b = ResourceChannelActivity.this.f99488L.m106265b();
            String string = this.f99525a.getText().toString();
            if (!C26109o.m106681a(string)) {
                C6518a.m23605j(ResourceChannelActivity.this, C25727R.string.please_input_your_email_correctly).m23623s();
            } else if (TextUtils.isEmpty(strM106265b)) {
                C6518a.m23606k(ResourceChannelActivity.this, "请输入验证码").m23623s();
            } else {
                ResourceChannelActivity.this.m106126m6(string, strM106265b);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.ResourceChannelActivity$i */
    public class C25981i extends Thread {
        final /* synthetic */ String val$email;
        final /* synthetic */ String val$verifyCode;

        public C25981i(final String val$email, final String val$verifyCode) {
            this.val$email = val$email;
            this.val$verifyCode = val$verifyCode;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            ResourceChannelActivity resourceChannelActivity = ResourceChannelActivity.this;
            resourceChannelActivity.m106127n6(resourceChannelActivity.f99486J, this.val$email, ResourceChannelActivity.this.f99491O, this.val$verifyCode);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.scholarship.ui.ResourceChannelActivity$j */
    public class HandlerC25982j extends Handler {
        private static final int COVER_READY = 2;
        private static final int DATA_READY = 1;
        protected static final int DATA_RESET = 0;
        public static final int NO_RESOURCE_ERROR = 8;
        public static final int TRANSMIT_ERRORS = 7;
        public static final int TRANSMIT_OK = 5;
        public static final int VIDEO_MORE = 9;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC25982j() {
        }

        private void addContentList(ArrayList<Map<String, Object>> tempList, int channel) {
            if (tempList != null) {
                if (channel == ResourceChannelActivity.f99470V) {
                    ResourceChannelActivity.this.f99501h.addAll(tempList);
                } else if (channel == ResourceChannelActivity.f99467S || channel == ResourceChannelActivity.f99471W) {
                    ResourceChannelActivity.this.f99502i.addAll(tempList);
                } else {
                    ResourceChannelActivity.this.f99500g.addAll(tempList);
                }
                if (ResourceChannelActivity.this.f99480D.containsKey(channel + "")) {
                    return;
                }
                ResourceChannelActivity.this.f99480D.put(channel + "", tempList);
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            int i11 = msg.what;
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 == 2) {
                        ResourceChannelActivity.this.m106121c6();
                    } else if (i11 != 5) {
                        if (i11 != 7) {
                            if (i11 != 8) {
                                if (i11 == 9 && ResourceChannelActivity.this.f99478B > ResourceChannelActivity.this.f99479C) {
                                    ResourceChannelActivity.m106085e5(ResourceChannelActivity.this);
                                    ResourceChannelActivity.this.m106104G5(ResourceChannelActivity.f99470V, true, C32308d.f124789U);
                                }
                            } else {
                                ProgressDialog progressDialog = ResourceChannelActivity.this.f99489M;
                                if (progressDialog != null && progressDialog.isShowing()) {
                                    ResourceChannelActivity.this.f99489M.dismiss();
                                }
                                C6518a.m23606k(ResourceChannelActivity.this, "抱歉，没有找到相关资源").m23623s();
                            }
                        } else {
                            ProgressDialog progressDialog2 = ResourceChannelActivity.this.f99489M;
                            if (progressDialog2 != null && progressDialog2.isShowing()) {
                                ResourceChannelActivity.this.f99489M.dismiss();
                            }
                            ResourceChannelActivity.this.m106090i6((String) msg.obj);
                        }
                    } else {
                        ProgressDialog progressDialog3 = ResourceChannelActivity.this.f99489M;
                        if (progressDialog3 != null && progressDialog3.isShowing()) {
                            ResourceChannelActivity.this.f99489M.dismiss();
                        }
                        ResourceChannelActivity.this.m106090i6((String) msg.obj);
                    }
                } else {
                    ResourceChannelActivity.this.f99511r.setVisibility(8);
                    addContentList((ArrayList) msg.obj, msg.arg1);
                    ResourceChannelActivity.this.m106121c6();
                    int i12 = msg.arg1;
                    if (i12 == ResourceChannelActivity.f99470V) {
                        ResourceChannelActivity resourceChannelActivity = ResourceChannelActivity.this;
                        resourceChannelActivity.m106108K5(resourceChannelActivity.f99501h, msg.arg1);
                        ResourceChannelActivity.this.f99518y = false;
                    } else if (i12 != ResourceChannelActivity.f99467S && i12 != ResourceChannelActivity.f99471W) {
                        ResourceChannelActivity resourceChannelActivity2 = ResourceChannelActivity.this;
                        resourceChannelActivity2.m106108K5(resourceChannelActivity2.f99500g, i12);
                    }
                }
            } else {
                ResourceChannelActivity.this.f99511r.setVisibility(0);
                ResourceChannelActivity.this.f99500g.clear();
                ResourceChannelActivity.this.f99501h.clear();
                ResourceChannelActivity.this.f99502i.clear();
                ResourceChannelActivity.this.f99497d.notifyDataSetChanged();
                ResourceChannelActivity.this.f99498e.notifyDataSetChanged();
                ResourceChannelActivity.this.f99499f.notifyDataSetChanged();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.ResourceChannelActivity$k */
    public class C25983k extends Thread {
        private int channel;
        private boolean finished = false;
        private boolean more;
        private String url;

        public C25983k(int type, boolean more, String url) {
            this.more = more;
            this.channel = type;
            this.url = url;
        }

        public boolean isFinished() {
            return this.finished;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            if (!this.more) {
                ResourceChannelActivity.this.f99515v.obtainMessage(0).sendToTarget();
            }
            List arrayList = new ArrayList();
            int i11 = this.channel;
            if (i11 == ResourceChannelActivity.f99470V) {
                new ArrayList();
                ArrayList arrayListM106112T5 = ResourceChannelActivity.this.m106112T5(C32308d.f124789U + "&cpage=" + ResourceChannelActivity.this.f99479C);
                if (arrayListM106112T5 != null && arrayListM106112T5.size() > 0) {
                    for (int i12 = 0; i12 < arrayListM106112T5.size(); i12++) {
                        new VideoSeriesInfo();
                        HashMap map = new HashMap();
                        map.put("videoInfo", (VideoSeriesInfo) arrayListM106112T5.get(i12));
                        arrayList.add(map);
                    }
                }
            } else if (i11 == ResourceChannelActivity.f99466R) {
                try {
                    arrayList = C32910b.m133784A(C32308d.f124829r);
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            } else if (i11 == ResourceChannelActivity.f99467S || i11 == ResourceChannelActivity.f99471W) {
                arrayList = C32910b.m133808h(this.url);
            } else {
                try {
                    arrayList = C32910b.m133807g(this.url);
                } catch (Exception e12) {
                    e12.printStackTrace();
                }
            }
            if (isFinished()) {
                return;
            }
            ResourceChannelActivity.this.f99515v.obtainMessage(1, this.channel, 0, arrayList).sendToTarget();
        }

        public void setFinished(boolean finished) {
            this.finished = finished;
        }
    }

    /* renamed from: O5 */
    public final int m106109O5() {
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int[] iArr = C32306b.f124758d;
            if (i11 >= iArr.length) {
                return i12;
            }
            if (this.f99495b == iArr[i11]) {
                i12 = i11;
            }
            i11++;
        }
    }

    /* renamed from: R5 */
    public final ArrayList<VideoSeriesInfo> m106111R5(final String url) {
        C37562f c37562f;
        int iM154450f;
        try {
            C6335d.m22919d().mo22905d(this.f99494a, "get-CategoryName");
            c37562f = new C37562f();
            c37562f.m154449e(url);
            iM154450f = c37562f.m154450f();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (iM154450f == 0) {
            ArrayList<VideoSeriesInfo> arrayListM154458n = c37562f.m154458n();
            if (arrayListM154458n != null) {
                int size = arrayListM154458n.size();
                C6335d.m22919d().mo22905d(this.f99494a, "get-CategoryName serListCate length is:" + size);
                return arrayListM154458n;
            }
            return null;
        }
        if (iM154450f == -1) {
            C6335d.m22919d().mo22905d(this.f99494a, "初始化失败！-get-CategoryName" + url);
        } else if (iM154450f == 1) {
            C6335d.m22919d().mo22905d(this.f99494a, "下载失败！-get-CategoryName" + url);
        } else if (iM154450f == 2) {
            C6335d.m22919d().mo22905d(this.f99494a, "数据长度为0-get-CategoryName" + url);
        } else {
            C6335d.m22919d().mo22905d(this.f99494a, "解析失败！-get-CategoryName" + url);
        }
        return null;
    }

    /* renamed from: X5 */
    public final boolean m106116X5(String url) throws NumberFormatException {
        try {
            Uri uri = Uri.parse(url);
            String queryParameter = uri.getQueryParameter("ssid");
            int i11 = Integer.parseInt(uri.getQueryParameter("usestyle"));
            if (TextUtils.isEmpty(queryParameter)) {
                return false;
            }
            if (i11 == 2 && this.f99484H.isExist(queryParameter)) {
                Activity parent = getParent();
                if (parent == null) {
                    parent = this;
                }
                C6773b.m24663b(parent, "这本书已经存在!");
                return false;
            }
            try {
                Intent intent = new Intent();
                intent.setFlags(1073741824);
                intent.setClass(this, PathRequestActivity.class);
                intent.putExtra("bookProtocal", url);
                intent.putExtra(C41199a.f149530c, C32307c.m131657h().m131669m());
                intent.putExtra("uniqueId", this.f99485I);
                startActivityForResult(intent, 10);
                return true;
            } catch (ActivityNotFoundException unused) {
                return true;
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* renamed from: Y5 */
    public final boolean m106117Y5(String url, int pageNo) throws NumberFormatException {
        try {
            Uri uri = Uri.parse(url);
            String queryParameter = uri.getQueryParameter("ssid");
            int i11 = Integer.parseInt(uri.getQueryParameter("usestyle"));
            if (C6782k.m24737l(queryParameter)) {
                return false;
            }
            if (i11 == 2 && this.f99484H.isExist(queryParameter)) {
                Activity parent = getParent();
                if (parent == null) {
                    parent = this;
                }
                C6773b.m24663b(parent, "这本书已经存在!");
                return false;
            }
            try {
                Intent intent = new Intent();
                intent.setFlags(1073741824);
                intent.setClass(this, PathRequestActivity.class);
                intent.putExtra("bookProtocal", url);
                String strM131669m = C32307c.m131657h().m131669m();
                intent.putExtra(C41199a.f149530c, strM131669m);
                intent.putExtra("uniqueId", this.f99485I);
                intent.putExtra("page_type", 6);
                intent.putExtra("readChapter", true);
                intent.putExtra("page_no", pageNo);
                intent.putExtra("extra_user_name", strM131669m);
                intent.putExtra("extra_cloud_svr", "https://cloud.chaoxing.com/chaoxing_cloud");
                startActivityForResult(intent, 10);
            } catch (ActivityNotFoundException unused) {
            }
            return true;
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) throws UnsupportedEncodingException {
        if (actionId == 3 || actionId == 6 || actionId == 5 || (event != null && event.getAction() == 1 && event.getKeyCode() == 66)) {
            m106114V5();
        }
        return true;
    }

    static {
        int[] iArr = C32306b.f124757c;
        f99466R = iArr[0];
        f99467S = iArr[1];
        f99468T = iArr[2];
        int i11 = iArr[3];
        f99469U = i11;
        f99470V = i11;
        f99471W = iArr[4];
        f99476b0 = "fbf.email";
    }

    /* renamed from: L5 */
    private String m106075L5(String url) {
        return C41488a.m167905e(url, f99476b0, "");
    }

    /* renamed from: U4 */
    public static /* synthetic */ int m106078U4(ResourceChannelActivity resourceChannelActivity) {
        int i11 = resourceChannelActivity.f99495b + 1;
        resourceChannelActivity.f99495b = i11;
        return i11;
    }

    /* renamed from: W4 */
    public static /* synthetic */ int m106079W4(ResourceChannelActivity resourceChannelActivity) {
        int i11 = resourceChannelActivity.f99495b - 1;
        resourceChannelActivity.f99495b = i11;
        return i11;
    }

    /* renamed from: X4 */
    public static /* synthetic */ int m106080X4(ResourceChannelActivity resourceChannelActivity) {
        int i11 = resourceChannelActivity.f99495b;
        resourceChannelActivity.f99495b = i11 + 1;
        return i11;
    }

    /* renamed from: a5 */
    public static /* synthetic */ int m106081a5(ResourceChannelActivity resourceChannelActivity) {
        int i11 = resourceChannelActivity.f99495b;
        resourceChannelActivity.f99495b = i11 - 1;
        return i11;
    }

    /* renamed from: d */
    private void m106084d(String keyWord) {
        int i11 = this.f99495b;
        if (i11 == f99467S) {
            this.f99514u = new Intent(this, (Class<?>) SearchChapterActivity.class);
            String str = String.format(C32308d.f124784P, keyWord);
            this.f99513t = str;
            m106092k6(this.f99514u, str);
            C26112r.m106782s0(this);
            return;
        }
        if (i11 == f99466R) {
            Intent intent = new Intent(this, (Class<?>) SearchBookActivity.class);
            this.f99514u = intent;
            m106092k6(intent, keyWord);
            C26112r.m106780r0(this);
            return;
        }
        if (i11 == f99468T) {
            Intent intent2 = new Intent(this, (Class<?>) SearchJournalActivity.class);
            this.f99514u = intent2;
            intent2.putExtra("searchPath", keyWord);
            this.f99514u.putExtra("type", 0);
            startActivity(this.f99514u);
            C26112r.m106786u0(this);
            return;
        }
        if (i11 == f99471W) {
            this.f99514u = new Intent(this, (Class<?>) SearchThesisActivity.class);
            String str2 = String.format(C32308d.f124798b0, keyWord);
            this.f99513t = str2;
            m106092k6(this.f99514u, str2);
            C26112r.m106784t0(this);
            return;
        }
        if (i11 == f99470V) {
            Intent intent3 = new Intent(this, (Class<?>) SearchVideoActivity.class);
            this.f99514u = intent3;
            intent3.putExtra("keywords", keyWord);
            startActivity(this.f99514u);
            C26112r.m106792x0(this);
        }
    }

    /* renamed from: e5 */
    public static /* synthetic */ int m106085e5(ResourceChannelActivity resourceChannelActivity) {
        int i11 = resourceChannelActivity.f99479C;
        resourceChannelActivity.f99479C = i11 + 1;
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i6 */
    public void m106090i6(String msg) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C(msg);
        customerDialog.m24867L(C25727R.string.ok_button, null);
        customerDialog.show();
    }

    private void initView() {
        this.f99477A = (RelativeLayout) findViewById(C25727R.id.rlSearch);
        this.f99481E = (ImageView) findViewById(C25727R.id.ivSpeak);
        this.f99503j = (GestureRelativeLayout) findViewById(C25727R.id.grlContainer);
        this.f99504k = (EditText) findViewById(C25727R.id.etSearch);
        this.f99506m = (ImageView) findViewById(C25727R.id.ivDelete);
        this.f99505l = (ImageView) findViewById(C25727R.id.ivSearch);
        this.f99507n = (LinearLayout) findViewById(C25727R.id.llSearch);
        this.f99508o = (LinearLayout) findViewById(C25727R.id.llNavigation);
        this.f99509p = (SelectBar) findViewById(C25727R.id.selectBar);
        ListView listView = (ListView) findViewById(C25727R.id.lvContent);
        this.f99510q = listView;
        listView.setVisibility(0);
        this.f99511r = findViewById(C25727R.id.pbWait);
        Button button = (Button) findViewById(C25727R.id.btnBack);
        this.f99512s = button;
        button.setVisibility(0);
        ((TextView) findViewById(C25727R.id.tvLoading)).setText(C25727R.string.loading_resource_please_wait);
    }

    /* renamed from: k6 */
    private void m106092k6(Intent intent, String searchPath) {
        intent.putExtra("searchPath", searchPath);
        startActivity(intent);
    }

    /* renamed from: G5 */
    public void m106104G5(int type, boolean more, String url) {
        C25983k c25983k = this.f99516w;
        if (c25983k != null) {
            c25983k.setFinished(true);
        }
        C25983k c25983k2 = new C25983k(type, more, url);
        this.f99516w = c25983k2;
        c25983k2.start();
    }

    /* renamed from: J5 */
    public final void m106107J5(String coverUrl, final String dxid, final int channel) {
        this.f99482F.m105607l(coverUrl, new C25979g(dxid, channel));
    }

    /* renamed from: K5 */
    public final void m106108K5(List<Map<String, Object>> list, int channel) {
        BookInfo bookInfo;
        VideoSeriesInfo videoSeriesInfo;
        if (list == null || list.size() == 0) {
            return;
        }
        if (channel == f99470V) {
            Iterator<Map<String, Object>> it = list.iterator();
            while (it.hasNext() && (videoSeriesInfo = (VideoSeriesInfo) it.next().get("videoInfo")) != null) {
                String strM4701j = C3030c.m4701j(videoSeriesInfo.getSerid());
                if (!C26117w.m106865q(strM4701j)) {
                    File file = new File(strM4701j);
                    if (!file.exists() || this.f99482F.m105608m(Uri.fromFile(file).toString()) == null) {
                        m106107J5(videoSeriesInfo.getCover(), videoSeriesInfo.getSerid(), channel);
                    }
                }
            }
            return;
        }
        Iterator<Map<String, Object>> it2 = list.iterator();
        while (it2.hasNext() && (bookInfo = (BookInfo) it2.next().get("hotBook")) != null) {
            String dxid = channel == f99466R ? bookInfo.getDxid() : channel == f99468T ? bookInfo.getMagid() : null;
            String strM4701j2 = C3030c.m4701j(dxid);
            if (!C26117w.m106865q(strM4701j2)) {
                File file2 = new File(strM4701j2);
                if (!file2.exists() || this.f99482F.m105608m(Uri.fromFile(file2).toString()) == null) {
                    m106107J5(bookInfo.getImgLink(), dxid, channel);
                }
            }
        }
    }

    /* renamed from: P5 */
    public final int m106110P5() {
        int i11 = this.f99495b;
        if (i11 == f99467S) {
            return C25727R.string.please_input_chapter_keyword;
        }
        if (i11 == f99466R) {
            return C25727R.string.please_input_book_keyword;
        }
        if (i11 == f99468T) {
            return C25727R.string.please_input_journal_keyword;
        }
        if (i11 == f99470V) {
            return C25727R.string.please_input_video_keyword;
        }
        if (i11 == f99471W) {
            return C25727R.string.please_input_thesis_keyword;
        }
        return 0;
    }

    /* renamed from: T5 */
    public final ArrayList<VideoSeriesInfo> m106112T5(final String url) {
        ArrayList<VideoSeriesInfo> arrayList = new ArrayList<>();
        try {
            String strM106675h = C26107m.m106675h(url);
            if (strM106675h != null) {
                JSONObject jSONObject = new JSONObject(new JSONObject(strM106675h).optString("data"));
                JSONArray jSONArray = jSONObject.getJSONArray("seriesVideoList");
                this.f99478B = jSONObject.optInt("totalPage");
                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i11);
                    if (jSONObjectOptJSONObject != null) {
                        VideoSeriesInfo videoSeriesInfo = new VideoSeriesInfo();
                        JSONArray jSONArray2 = new JSONArray(jSONObjectOptJSONObject.optString("teachers"));
                        String strOptString = "";
                        for (int i12 = 0; i12 < jSONArray2.length(); i12++) {
                            JSONObject jSONObjectOptJSONObject2 = jSONArray2.optJSONObject(i12);
                            strOptString = i12 == 0 ? jSONObjectOptJSONObject2.optString("tname") : strOptString + "," + jSONObjectOptJSONObject2.optString("tname");
                        }
                        videoSeriesInfo.setKeySpeaker(strOptString);
                        videoSeriesInfo.setSpeakerPosition(jSONArray2.optJSONObject(0).optString("tduty"));
                        videoSeriesInfo.setSpeakerIntroduction(jSONObjectOptJSONObject.optString("intro"));
                        videoSeriesInfo.setTitle(jSONObjectOptJSONObject.optString("rsname"));
                        videoSeriesInfo.setSerid(jSONObjectOptJSONObject.optString("sid"));
                        videoSeriesInfo.setCover(jSONObjectOptJSONObject.optString("videoCover"));
                        arrayList.add(videoSeriesInfo);
                    }
                }
            }
            return arrayList;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return arrayList;
        }
    }

    /* renamed from: U5 */
    public final void m106113U5() {
        Intent intent = new Intent(this, (Class<?>) SearchChannelActivity.class);
        intent.putExtra("channel", this.f99495b);
        startActivity(intent);
    }

    /* renamed from: V5 */
    public void m106114V5() throws UnsupportedEncodingException {
        String strEncode;
        String string = this.f99504k.getText().toString();
        if (string == null || string.equals("")) {
            C6518a.m23606k(this, "请输入搜索内容").m23623s();
            return;
        }
        this.f99493Q = string;
        try {
            strEncode = URLEncoder.encode(string, "GBK");
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
            strEncode = null;
        }
        m106084d(strEncode);
    }

    /* renamed from: Z5 */
    public final void m106118Z5(String url) throws NumberFormatException {
        if (!url.startsWith(C32308d.f124808g0)) {
            if (url.contains(C32308d.f124816k0)) {
                String strM167905e = C41488a.m167905e(url, C41948a.c.f152355i, "");
                Intent intent = new Intent(this, (Class<?>) LoadingJournalActivity.class);
                intent.putExtra(C41948a.c.f152355i, strM167905e);
                startActivityForResult(intent, 3);
                return;
            }
            return;
        }
        int iIndexOf = url.indexOf("book://");
        if (iIndexOf > -1) {
            m106116X5(url.substring(iIndexOf));
            return;
        }
        String strSubstring = url.substring(url.indexOf("readurl=") + 8);
        Intent intent2 = new Intent(this, (Class<?>) ReadOnlinePdf.class);
        intent2.putExtra("url", strSubstring);
        startActivityForResult(intent2, 2);
    }

    /* renamed from: a6 */
    public final void m106119a6() {
        int i11 = this.f99495b;
        if (i11 == f99466R || i11 == f99468T || i11 == f99470V || i11 == f99469U) {
            this.f99508o.setVisibility(0);
        } else {
            this.f99508o.setVisibility(8);
        }
    }

    /* renamed from: b6 */
    public final void m106120b6(final int direction) {
        this.f99509p.post(new RunnableC25976d(direction));
    }

    /* renamed from: c6 */
    public final void m106121c6() {
        int i11 = this.f99495b;
        if (i11 == f99470V) {
            ListAdapter adapter = this.f99510q.getAdapter();
            C26024o c26024o = this.f99498e;
            if (adapter != c26024o) {
                this.f99510q.setAdapter((ListAdapter) c26024o);
                return;
            } else {
                c26024o.notifyDataSetChanged();
                return;
            }
        }
        if (i11 == f99467S || i11 == f99471W) {
            ListAdapter adapter2 = this.f99510q.getAdapter();
            C26022m c26022m = this.f99499f;
            if (adapter2 != c26022m) {
                this.f99510q.setAdapter((ListAdapter) c26022m);
                return;
            } else {
                c26022m.notifyDataSetChanged();
                return;
            }
        }
        ListAdapter adapter3 = this.f99510q.getAdapter();
        C26020k c26020k = this.f99497d;
        if (adapter3 != c26020k) {
            this.f99510q.setAdapter((ListAdapter) c26020k);
        } else {
            c26020k.notifyDataSetChanged();
        }
    }

    /* renamed from: d6 */
    public void m106122d6() {
        setContentView(C25727R.layout.resource_channel_new);
    }

    /* renamed from: e6 */
    public final void m106123e6() {
        GestureDetector gestureDetector = new GestureDetector(this, new C25977e(this));
        this.f99519z = gestureDetector;
        this.f99503j.setGestureDetector(gestureDetector);
    }

    /* renamed from: g6 */
    public final void m106124g6(int channel, String url) {
        if (f99470V != channel) {
            if (f99467S == channel) {
                this.f99499f.m106261k(0);
            } else if (f99471W == channel) {
                this.f99499f.m106261k(5);
            } else {
                this.f99497d.m106246e(channel);
            }
        }
        if (!this.f99480D.containsKey(channel + "")) {
            m106104G5(channel, false, url);
            return;
        }
        C25983k c25983k = this.f99516w;
        if (c25983k != null) {
            c25983k.setFinished(true);
        }
        this.f99515v.obtainMessage(0).sendToTarget();
        this.f99515v.obtainMessage(1, channel, 0, this.f99480D.get(channel + "")).sendToTarget();
    }

    /* renamed from: j6 */
    public final void m106125j6() {
        CustomerDialog customerDialog = new CustomerDialog(this);
        View viewInflate = LayoutInflater.from(this).inflate(C25727R.layout.document_transfer, (ViewGroup) null);
        EditText editText = (EditText) viewInflate.findViewById(C25727R.id.etEmail);
        EditText editText2 = (EditText) viewInflate.findViewById(C25727R.id.etVerifyCode);
        C26023n c26023n = new C26023n();
        this.f99488L = c26023n;
        c26023n.m106269f(viewInflate);
        String email = AccountManager.m97946E().m97969F().getEmail();
        if ((email == null || email.trim().length() == 0) && !C6782k.m24737l(this.f99486J)) {
            email = m106075L5(this.f99486J);
        }
        boolean zIsEmpty = TextUtils.isEmpty(email);
        this.f99487K = !zIsEmpty;
        if (zIsEmpty) {
            editText.setText("");
        } else {
            editText.setText(email);
        }
        customerDialog.m24870i(viewInflate);
        customerDialog.m24867L(C25727R.string.submit, new DialogInterfaceOnClickListenerC25980h(editText)).m24862G(C25727R.string.cancel, null);
        customerDialog.show();
        this.f99488L.m106266c();
        if (editText.length() == 0) {
            editText.requestFocus();
        } else {
            editText2.requestFocus();
        }
    }

    /* renamed from: m6 */
    public final void m106126m6(final String email, final String verifyCode) {
        this.f99489M.setMessage(getString(C25727R.string.transmiting));
        this.f99489M.show();
        new C25981i(email, verifyCode).start();
    }

    /* renamed from: n6 */
    public void m106127n6(String transferUrl, String email, String url, String verifyCode) {
        if (!this.f99487K) {
            C25893a c25893aM131659b = C32307c.m131657h().m131659b(email);
            if (c25893aM131659b.m105746a() == 0) {
                this.f99515v.obtainMessage(7, c25893aM131659b.m105747b()).sendToTarget();
                return;
            }
        }
        if (!this.f99487K || C6782k.m24737l(transferUrl)) {
            transferUrl = C32910b.m133812l(url);
            if (C6782k.m24737l(transferUrl)) {
                this.f99515v.obtainMessage(8).sendToTarget();
                return;
            }
        }
        if (!transferUrl.contains(C32308d.f124826p0)) {
            transferUrl = C32308d.f124826p0 + (transferUrl.substring(transferUrl.indexOf("&") + 1) + "&mf.verifycode=" + verifyCode);
        }
        C25893a c25893aM133802b = C32910b.m133802b(transferUrl);
        int iM105746a = c25893aM133802b.m105746a();
        if (iM105746a == 0 || iM105746a == 1) {
            this.f99515v.obtainMessage(5, c25893aM133802b.m105747b()).sendToTarget();
        } else {
            this.f99515v.obtainMessage(7, c25893aM133802b.m105747b()).sendToTarget();
        }
        if (C6782k.m24737l(transferUrl)) {
            return;
        }
        ((SearchResultInfo) this.f99502i.get(this.f99490N).get("resultInfo")).setFirsturl(transferUrl);
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        if (this.f99495b != f99470V || totalItemCount <= 3 || totalItemCount != firstVisibleItem + visibleItemCount || this.f99518y) {
            return;
        }
        this.f99518y = true;
        this.f99515v.obtainMessage(9).sendToTarget();
    }

    @Override // android.app.Activity
    public boolean onTouchEvent(MotionEvent event) {
        this.f99519z.onTouchEvent(event);
        return super.onTouchEvent(event);
    }

    /* renamed from: H5 */
    public final void m106105H5() {
        getIntent().getStringExtra(AbstractSearchChannelActivity.f99039u);
    }

    /* renamed from: I5 */
    public final void m106106I5() {
        int intExtra = getIntent().getIntExtra("channel", 0);
        if (intExtra != 0) {
            this.f99509p.post(new RunnableC25974b(intExtra));
        } else {
            m106120b6(66);
            this.f99509p.postDelayed(new RunnableC25975c(), 1000L);
        }
        this.f99509p.setSmoothScrollingEnabled(true);
    }

    /* renamed from: W5 */
    public final void m106115W5() {
        if (m106109O5() <= 3) {
            m106120b6(17);
        } else {
            m106120b6(66);
        }
        m106119a6();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 10) {
            if (resultCode != -1) {
                this.f99483G.sendEmptyMessage(resultCode);
                return;
            }
            return;
        }
        if (requestCode == 100) {
            if (resultCode == -1 && data != null) {
                this.f99493Q = data.getStringExtra("result");
                m106113U5();
                return;
            }
            return;
        }
        if (requestCode == 2) {
            if (resultCode == -1 && data != null) {
                HashMap map = new HashMap();
                map.put("title", data.getStringExtra("title"));
                C26112r.m106762i0(this, C41488a.m167902b(map));
                return;
            }
            return;
        }
        if (requestCode == 3 && resultCode == -1 && data != null) {
            HashMap map2 = new HashMap();
            map2.put("title", data.getStringExtra("title"));
            C26112r.m106762i0(this, C41488a.m167902b(map2));
        }
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) throws UnsupportedEncodingException {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C25727R.id.ivSearch) {
            m106114V5();
        } else if (id2 == C25727R.id.ivDelete) {
            this.f99504k.setText("");
        } else if (id2 == C25727R.id.ivSpeak) {
            startActivityForResult(new Intent(this, (Class<?>) SpeechActivity.class), 100);
        } else if (id2 != C25727R.id.rlSearch && id2 != C25727R.id.etSearch) {
            if (id2 == C25727R.id.llSearch) {
                m106114V5();
            } else if (id2 == C25727R.id.llNavigation) {
                Intent intent = new Intent(this, (Class<?>) CategoryActivity.class);
                int i11 = this.f99495b;
                if (i11 == f99466R) {
                    intent.putExtra("title", "图书分类");
                    intent.putExtra("channel", C6606a.f20459a);
                    intent.putExtra("cateUrl", C32308d.f124839w);
                    C26112r.m106781s(this);
                } else if (i11 == f99468T) {
                    intent.putExtra("title", "期刊分类");
                    intent.putExtra("channel", C5406b.f15673o);
                    intent.putExtra("cateUrl", C32308d.f124773E);
                    C26112r.m106736R(this);
                } else if (i11 == f99470V) {
                    intent.putExtra("title", "视频分类");
                    intent.putExtra("channel", "video");
                    intent.putExtra("cateUrl", C32308d.f124787S);
                    C26112r.m106728L0(this);
                } else if (i11 == f99469U) {
                    intent.putExtra("title", "报纸分类");
                    intent.putExtra("channel", "newspaper");
                    intent.putExtra("cateUrl", C32308d.f124792X);
                    C26112r.m106738T(this);
                }
                startActivity(intent);
            } else if (id2 == C25727R.id.btnBack) {
                finish();
            }
        } else {
            m106113U5();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        m106122d6();
        this.f99484H = new C6619i(this);
        this.f99482F = C25836a.m105597h();
        initView();
        this.f99481E.setOnClickListener(this);
        m106106I5();
        m106105H5();
        this.f99500g = new ArrayList<>();
        this.f99501h = new ArrayList<>();
        this.f99502i = new ArrayList<>();
        this.f99480D = new HashMap();
        this.f99515v = new HandlerC25982j();
        this.f99497d = new C26020k(getApplicationContext(), this.f99500g);
        this.f99498e = new C26024o(this, this.f99501h);
        this.f99499f = new C26022m(this, this.f99502i, C25727R.layout.search_results_journal_list_item);
        this.f99510q.setAdapter((ListAdapter) this.f99497d);
        this.f99510q.setOnItemClickListener(this);
        this.f99510q.setOnScrollListener(this);
        this.f99505l.setOnClickListener(this);
        this.f99504k.setOnEditorActionListener(this);
        this.f99506m.setOnClickListener(this);
        this.f99507n.setOnClickListener(this);
        this.f99508o.setOnClickListener(this);
        this.f99509p.setSelectedViewOnClickListener(this.f99492P);
        this.f99504k.setOnClickListener(this);
        this.f99477A.setOnClickListener(this);
        m106123e6();
        this.f99512s.setOnClickListener(this);
        this.f99483G = new HandlerC25973a().setContext(this);
        ProgressDialog progressDialog = new ProgressDialog(this);
        this.f99489M = progressDialog;
        progressDialog.setCancelable(true);
        m106124g6(f99466R, C32308d.f124829r);
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> arg0, View arg1, int arg2, long arg3) throws NumberFormatException {
        NBSActionInstrumentation.onItemClickEnter(arg1, arg2);
        int i11 = this.f99495b;
        int i12 = f99470V;
        if (i11 == i12) {
            ArrayList<Map<String, Object>> arrayList = this.f99501h;
            if (arrayList != null && arrayList.size() > arg2) {
                Serializable serializable = (VideoSeriesInfo) this.f99501h.get(arg2).get("videoInfo");
                Intent intent = new Intent(this, (Class<?>) SsvideoPlayerActivity.class);
                Bundle bundle = new Bundle();
                bundle.putSerializable("SeriesInfo", serializable);
                bundle.putInt("videoType", 1);
                bundle.putInt("moduleId", 4);
                intent.putExtras(bundle);
                startActivity(intent);
            } else {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
        } else {
            int i13 = 0;
            String strM167905e = "";
            if (i11 == f99467S) {
                SearchResultInfo searchResultInfo = (SearchResultInfo) this.f99502i.get(arg2).get("resultInfo");
                String url = searchResultInfo.getUrl();
                if (searchResultInfo.getPagenum() != null && !searchResultInfo.getPagenum().equals("")) {
                    i13 = Integer.parseInt(searchResultInfo.getPagenum());
                }
                if (!TextUtils.isEmpty(url)) {
                    m106117Y5(url + "&usestyle=1", i13);
                    HashMap map = new HashMap();
                    map.put("title", searchResultInfo.getTitle());
                    map.put("author", searchResultInfo.getAuthor());
                    map.put("subject", searchResultInfo.getContent());
                    C26112r.m106760h0(this, C41488a.m167902b(map));
                } else {
                    C6518a.m23606k(this, "获取阅读地址出错").m23623s();
                }
            } else if (i11 == f99471W) {
                SearchResultInfo searchResultInfo2 = (SearchResultInfo) this.f99502i.get(arg2).get("resultInfo");
                String readerUrl = searchResultInfo2.getReaderUrl();
                this.f99486J = searchResultInfo2.getFirsturl();
                this.f99491O = searchResultInfo2.getDetailUrl();
                if (readerUrl != null && !readerUrl.equals("")) {
                    m106118Z5(readerUrl);
                } else if (TextUtils.isEmpty(this.f99486J) && !searchResultInfo2.isHasFirst()) {
                    this.f99515v.obtainMessage(8).sendToTarget();
                } else {
                    this.f99490N = arg2;
                    m106125j6();
                }
            } else {
                ArrayList<Map<String, Object>> arrayList2 = this.f99500g;
                if (arrayList2 != null && arrayList2.size() > arg2) {
                    Map<String, Object> map2 = this.f99500g.get(arg2);
                    BookInfo bookInfo = (BookInfo) map2.get("hotBook");
                    int i14 = this.f99495b;
                    if (i14 == f99466R) {
                        SearchResultInfo searchResultInfo3 = new SearchResultInfo();
                        searchResultInfo3.setTitle(bookInfo.getTitle());
                        searchResultInfo3.setAuthor(bookInfo.getAuthor());
                        searchResultInfo3.setIsbn(bookInfo.getIsbn());
                        searchResultInfo3.setCoverUrl(bookInfo.getImgLink());
                        searchResultInfo3.setSsnum(bookInfo.getSsnum());
                        searchResultInfo3.setDxid(bookInfo.getDxid());
                        String dxid = bookInfo.getDxid();
                        String href = bookInfo.getHref();
                        if (!C6782k.m24737l(href)) {
                            if (C6782k.m24737l(dxid)) {
                                dxid = C41488a.m167905e(href, "dxNumber", "");
                            }
                            strM167905e = C41488a.m167905e(href, "d", "");
                        }
                        Intent intent2 = new Intent(this, (Class<?>) BookDetailActivity.class);
                        intent2.putExtra("type", 0);
                        intent2.putExtra("searchResultInfo", searchResultInfo3);
                        intent2.putExtra("dxNumberUrl", dxid);
                        intent2.putExtra("d", strM167905e);
                        startActivity(intent2);
                    } else if (i14 == f99468T) {
                        JourCategoryInfo jourCategoryInfo = new JourCategoryInfo();
                        jourCategoryInfo.setMagid(bookInfo.getMagid());
                        jourCategoryInfo.setIssn(bookInfo.getIssn());
                        jourCategoryInfo.setPeriod(bookInfo.getPeriod());
                        jourCategoryInfo.setMagname(bookInfo.getTitle());
                        jourCategoryInfo.setImgLink(bookInfo.getImgLink());
                        Intent intent3 = new Intent(this, (Class<?>) JourOneCategoryInfoActivity.class);
                        intent3.putExtra("jourCateInfo", jourCategoryInfo);
                        startActivity(intent3);
                    } else if (i14 == i12) {
                        Serializable serializable2 = (VideoSeriesInfo) map2.get("videoInfo");
                        Intent intent4 = new Intent(this, (Class<?>) SsvideoPlayerActivity.class);
                        Bundle bundle2 = new Bundle();
                        bundle2.putSerializable("SeriesInfo", serializable2);
                        bundle2.putInt("videoType", 1);
                        bundle2.putInt("moduleId", 4);
                        intent4.putExtras(bundle2);
                        startActivity(intent4);
                    }
                } else {
                    NBSActionInstrumentation.onItemClickExit();
                    return;
                }
            }
        }
        NBSActionInstrumentation.onItemClickExit();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        C26112r.m106754e0(this);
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
        C26112r.m106774o0(this);
        String str = this.f99493Q;
        if (str != null) {
            str.equals("");
        }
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

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView view, int scrollState) {
    }
}
