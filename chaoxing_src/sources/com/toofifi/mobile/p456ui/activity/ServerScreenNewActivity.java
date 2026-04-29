package com.toofifi.mobile.p456ui.activity;

import a30.ApplicationC0064a;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Point;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.internal.view.SupportMenu;
import anet.channel.util.ErrorConstant;
import com.chaoxing.mobile.clouddisk.p219ui.CategoryDocumentsListActivity;
import com.hyphenate.util.ImageUtils;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.toofifi.mobile.C30454R;
import com.toofifi.mobile.base.BaseActivity;
import com.toofifi.mobile.base.C30496d;
import com.toofifi.mobile.base.DialogManager;
import com.toofifi.mobile.bean.AppDataInfo;
import com.toofifi.mobile.bean.DeviceInfo;
import com.toofifi.mobile.common.AppStatusManager;
import com.toofifi.mobile.component.mark.Paintview;
import com.toofifi.mobile.component.net.C30539l;
import com.toofifi.mobile.component.net.UdpService;
import com.toofifi.mobile.component.photo.TouchRemoteImageView;
import com.toofifi.mobile.p456ui.adapter.utils.ImageLoader;
import com.toofifi.mobile.utils.C30685a;
import com.toofifi.mobile.utils.C30688d;
import com.toofifi.mobile.utils.C30690f;
import com.toofifi.mobile.utils.C30692h;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.DatagramSocket;
import java.net.Socket;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import t20.C40135f;
import t20.C40137h;
import t20.C40141l;
import u20.C40421a;
import u20.C40423c;
import u20.C40425e;
import u20.C40428h;
import u20.InterfaceC40426f;
import v20.DialogC40619c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ServerScreenNewActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: T1 */
    public static String[] f117095T1 = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};

    /* renamed from: U1 */
    public static ArrayList<AppDataInfo> f117096U1;

    /* renamed from: C0 */
    public int[] f117102C0;

    /* renamed from: F */
    public boolean f117108F;

    /* renamed from: G1 */
    public RelativeLayout.LayoutParams f117111G1;

    /* renamed from: H */
    public ImageButton f117112H;

    /* renamed from: H1 */
    public RelativeLayout.LayoutParams f117113H1;

    /* renamed from: I */
    public ImageButton f117114I;

    /* renamed from: I1 */
    public DatagramSocket f117115I1;

    /* renamed from: J */
    public ImageButton f117116J;

    /* renamed from: K */
    public ImageButton f117118K;

    /* renamed from: K1 */
    public PopupWindow f117119K1;

    /* renamed from: L */
    public ImageButton f117120L;

    /* renamed from: M */
    public ImageButton f117122M;

    /* renamed from: N */
    public ImageButton f117124N;

    /* renamed from: N1 */
    public int f117125N1;

    /* renamed from: O */
    public ImageButton f117126O;

    /* renamed from: O1 */
    public C30638j f117127O1;

    /* renamed from: P */
    public ImageButton f117128P;

    /* renamed from: P1 */
    public String f117130P1;

    /* renamed from: Q */
    public ImageButton f117131Q;

    /* renamed from: R */
    public ImageButton f117133R;

    /* renamed from: S */
    public LinearLayout f117135S;

    /* renamed from: S1 */
    public DialogC40619c f117136S1;

    /* renamed from: T */
    public LinearLayout f117137T;

    /* renamed from: U */
    public ImageButton f117138U;

    /* renamed from: V */
    public ImageButton f117139V;

    /* renamed from: V0 */
    public RelativeLayout f117140V0;

    /* renamed from: W */
    public ImageButton f117141W;

    /* renamed from: W0 */
    public TextView f117142W0;

    /* renamed from: X */
    public ImageView f117143X;

    /* renamed from: X0 */
    public TextView f117144X0;

    /* renamed from: Y */
    public ImageView f117145Y;

    /* renamed from: Y0 */
    public TextView f117146Y0;

    /* renamed from: Z */
    public ImageView f117147Z;

    /* renamed from: Z0 */
    public TextView f117148Z0;

    /* renamed from: a0 */
    public ImageView f117149a0;

    /* renamed from: a1 */
    public TextView f117150a1;

    /* renamed from: b0 */
    public ImageView f117151b0;

    /* renamed from: b1 */
    public ListView f117152b1;

    /* renamed from: c0 */
    public ImageView f117153c0;

    /* renamed from: c1 */
    public ViewGroup f117154c1;

    /* renamed from: d1 */
    public C30636h f117155d1;

    /* renamed from: e1 */
    public List<View> f117156e1;

    /* renamed from: k1 */
    public Map<String, List<C40135f>> f117162k1;

    /* renamed from: o */
    public TouchRemoteImageView f117166o;

    /* renamed from: s */
    public Paintview f117174s;

    /* renamed from: t1 */
    public Animation f117177t1;

    /* renamed from: u1 */
    public Animation f117179u1;

    /* renamed from: v1 */
    public Animation f117181v1;

    /* renamed from: w1 */
    public Animation f117183w1;

    /* renamed from: x1 */
    public Animation f117185x1;

    /* renamed from: y1 */
    public Animation f117187y1;

    /* renamed from: p */
    public boolean f117168p = false;

    /* renamed from: q */
    public int f117170q = ImageUtils.SCALE_IMAGE_HEIGHT;

    /* renamed from: r */
    public int f117172r = 540;

    /* renamed from: t */
    public boolean f117176t = false;

    /* renamed from: u */
    public int f117178u = 1920;

    /* renamed from: v */
    public int f117180v = 1920;

    /* renamed from: w */
    public int f117182w = 1080;

    /* renamed from: x */
    public int f117184x = 1920;

    /* renamed from: y */
    public int f117186y = 1080;

    /* renamed from: z */
    public int f117188z = 0;

    /* renamed from: A */
    public int f117097A = 3;

    /* renamed from: B */
    public int f117099B = SupportMenu.CATEGORY_MASK;

    /* renamed from: C */
    public int f117101C = 0;

    /* renamed from: D */
    public byte[] f117104D = new byte[72];

    /* renamed from: E */
    public Lock f117106E = new ReentrantLock();

    /* renamed from: G */
    public boolean f117110G = false;

    /* renamed from: P0 */
    public int f117129P0 = 0;

    /* renamed from: f1 */
    public int f117157f1 = 0;

    /* renamed from: g1 */
    public int f117158g1 = 0;

    /* renamed from: h1 */
    public int f117159h1 = 0;

    /* renamed from: i1 */
    public int f117160i1 = 0;

    /* renamed from: j1 */
    public int f117161j1 = 0;

    /* renamed from: l1 */
    public int f117163l1 = 1280;

    /* renamed from: m1 */
    public int f117164m1 = 720;

    /* renamed from: n1 */
    public long f117165n1 = 0;

    /* renamed from: o1 */
    public long f117167o1 = 0;

    /* renamed from: p1 */
    public long f117169p1 = 0;

    /* renamed from: q1 */
    public LinkedHashMap<String, C40137h> f117171q1 = new LinkedHashMap<>();

    /* renamed from: r1 */
    public int f117173r1 = -1;

    /* renamed from: s1 */
    public Handler f117175s1 = new Handler();

    /* renamed from: z1 */
    public boolean f117189z1 = false;

    /* renamed from: A1 */
    public boolean f117098A1 = false;

    /* renamed from: B1 */
    public boolean f117100B1 = true;

    /* renamed from: C1 */
    public float f117103C1 = 0.0f;

    /* renamed from: D1 */
    public float f117105D1 = 0.0f;

    /* renamed from: E1 */
    public float f117107E1 = 0.0f;

    /* renamed from: F1 */
    public float f117109F1 = 0.0f;

    /* renamed from: J1 */
    public int f117117J1 = 0;

    /* renamed from: L1 */
    public boolean f117121L1 = false;

    /* renamed from: M1 */
    public int f117123M1 = 0;

    /* renamed from: Q1 */
    public long f117132Q1 = 0;

    /* renamed from: R1 */
    public long f117134R1 = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.ui.activity.ServerScreenNewActivity$a */
    public class C30629a implements AbsListView.OnScrollListener {
        public C30629a() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i11) {
            if (i11 == 0) {
                int firstVisiblePosition = ServerScreenNewActivity.this.f117152b1.getFirstVisiblePosition();
                int i12 = ServerScreenNewActivity.this.f117173r1;
                if (i12 == 0) {
                    ServerScreenNewActivity.this.f117157f1 = firstVisiblePosition;
                    return;
                }
                if (i12 == 1) {
                    ServerScreenNewActivity.this.f117158g1 = firstVisiblePosition;
                    return;
                }
                if (i12 == 2) {
                    ServerScreenNewActivity.this.f117159h1 = firstVisiblePosition;
                } else if (i12 == 3) {
                    ServerScreenNewActivity.this.f117160i1 = firstVisiblePosition;
                } else {
                    if (i12 != 4) {
                        return;
                    }
                    ServerScreenNewActivity.this.f117161j1 = firstVisiblePosition;
                }
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i11, int i12, int i13) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.ui.activity.ServerScreenNewActivity$b */
    public class C30630b implements PopupWindow.OnDismissListener {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.toofifi.mobile.ui.activity.ServerScreenNewActivity$b$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                PopupWindow popupWindow = ServerScreenNewActivity.this.f117119K1;
                if (popupWindow != null && !popupWindow.isShowing()) {
                    ServerScreenNewActivity.this.f117121L1 = false;
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C30630b() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            ServerScreenNewActivity.this.f117175s1.postDelayed(new a(), 200L);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.ui.activity.ServerScreenNewActivity$c */
    public class RunnableC30631c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC30631c() {
        }

        @Override // java.lang.Runnable
        public void run() throws IOException {
            NBSRunnableInstrumentation.preRunMethod(this);
            ServerScreenNewActivity.this.f117123M1 = C40428h.m164320e();
            C30685a.m124438h("after f_permission=" + ServerScreenNewActivity.this.f117123M1, new Object[0]);
            ServerScreenNewActivity serverScreenNewActivity = ServerScreenNewActivity.this;
            if (serverScreenNewActivity.f117123M1 == 0) {
                serverScreenNewActivity.m124371N6(serverScreenNewActivity.f117125N1);
            } else {
                C30496d.m123640d().m123646g(4110);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.ui.activity.ServerScreenNewActivity$d */
    public class RunnableC30632d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC30632d() {
        }

        @Override // java.lang.Runnable
        public void run() throws IOException {
            NBSRunnableInstrumentation.preRunMethod(this);
            ServerScreenNewActivity.this.m124358k6(false);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.ui.activity.ServerScreenNewActivity$e */
    public class RunnableC30633e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC30633e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ServerScreenNewActivity.this.f117108F = false;
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.ui.activity.ServerScreenNewActivity$f */
    public class ViewOnClickListenerC30634f implements View.OnClickListener {
        public ViewOnClickListenerC30634f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws IOException {
            List list;
            int i11;
            ServerScreenNewActivity serverScreenNewActivity;
            TextView textView;
            NBSActionInstrumentation.onClickEventEnter(view);
            if (ServerScreenNewActivity.this.f117098A1) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            if (SystemClock.uptimeMillis() - ServerScreenNewActivity.this.f117169p1 >= 1500) {
                ServerScreenNewActivity.this.f117169p1 = SystemClock.uptimeMillis();
                int id2 = view.getId();
                if (id2 == C30454R.id.btn_file_photo) {
                    if (ServerScreenNewActivity.this.f117173r1 != 0) {
                        ServerScreenNewActivity.this.f117173r1 = 0;
                        ServerScreenNewActivity serverScreenNewActivity2 = ServerScreenNewActivity.this;
                        ServerScreenNewActivity.m124354c6(serverScreenNewActivity2, serverScreenNewActivity2.f117142W0);
                        ServerScreenNewActivity.this.m124377v6(0);
                    } else {
                        NBSActionInstrumentation.onClickEventExit();
                        return;
                    }
                } else {
                    if (id2 == C30454R.id.btn_file_video) {
                        i11 = 1;
                        if (ServerScreenNewActivity.this.f117173r1 != 1) {
                            ServerScreenNewActivity.this.f117173r1 = 1;
                            serverScreenNewActivity = ServerScreenNewActivity.this;
                            textView = serverScreenNewActivity.f117144X0;
                        } else {
                            NBSActionInstrumentation.onClickEventExit();
                            return;
                        }
                    } else if (id2 == C30454R.id.btn_file_music) {
                        i11 = 2;
                        if (ServerScreenNewActivity.this.f117173r1 != 2) {
                            ServerScreenNewActivity.this.f117173r1 = 2;
                            serverScreenNewActivity = ServerScreenNewActivity.this;
                            textView = serverScreenNewActivity.f117146Y0;
                        } else {
                            NBSActionInstrumentation.onClickEventExit();
                            return;
                        }
                    } else if (id2 == C30454R.id.btn_file_doc) {
                        i11 = 3;
                        if (ServerScreenNewActivity.this.f117173r1 != 3) {
                            ServerScreenNewActivity.this.f117173r1 = 3;
                            serverScreenNewActivity = ServerScreenNewActivity.this;
                            textView = serverScreenNewActivity.f117148Z0;
                        } else {
                            NBSActionInstrumentation.onClickEventExit();
                            return;
                        }
                    } else if (id2 == C30454R.id.btn_apps) {
                        if (ServerScreenNewActivity.this.f117173r1 != 4) {
                            ServerScreenNewActivity.this.f117173r1 = 4;
                            ServerScreenNewActivity serverScreenNewActivity3 = ServerScreenNewActivity.this;
                            ServerScreenNewActivity.m124354c6(serverScreenNewActivity3, serverScreenNewActivity3.f117150a1);
                            if (ServerScreenNewActivity.this.f117162k1 != null && ServerScreenNewActivity.this.f117162k1.containsKey("app") && (list = (List) ServerScreenNewActivity.this.f117162k1.get("app")) != null && list.size() > 0) {
                                ServerScreenNewActivity.this.m124374i6(list);
                                NBSActionInstrumentation.onClickEventExit();
                                return;
                            } else {
                                ServerScreenNewActivity.this.f117154c1.setVisibility(0);
                                ApplicationC0064a.m247b().f216a.m123789g0(C40428h.f147602n);
                            }
                        } else {
                            NBSActionInstrumentation.onClickEventExit();
                            return;
                        }
                    }
                    ServerScreenNewActivity.m124354c6(serverScreenNewActivity, textView);
                    ServerScreenNewActivity.this.m124377v6(i11);
                }
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.ui.activity.ServerScreenNewActivity$g */
    public class C30635g implements AdapterView.OnItemClickListener {
        public C30635g() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i11, long j11) throws IOException {
            NBSActionInstrumentation.onItemClickEnter(view, i11);
            if (ServerScreenNewActivity.this.f117155d1 != null) {
                ServerScreenNewActivity.this.m124370E6(i11);
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.ui.activity.ServerScreenNewActivity$h */
    public class C30636h extends ArrayAdapter<C40135f> {

        /* renamed from: a */
        public Context f117198a;

        public C30636h(@NonNull Context context) {
            super(context, 0);
            this.f117198a = context;
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x00ac, code lost:
        
            if (r0 == 5) goto L34;
         */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0060  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x00ae  */
        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        @NonNull
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public View getView(int i11, @Nullable View view, @NonNull ViewGroup viewGroup) {
            C30639k c30639k;
            ImageView imageView;
            int i12;
            if (view == null) {
                view = ((LayoutInflater) this.f117198a.getSystemService("layout_inflater")).inflate(C30454R.layout.item_file_and_app_list, (ViewGroup) null);
                c30639k = new C30639k(ServerScreenNewActivity.this);
                c30639k.f117207b = (ImageView) view.findViewById(C30454R.id.img_icon);
                c30639k.f117206a = (TextView) view.findViewById(C30454R.id.text_name);
                view.setTag(c30639k);
            } else {
                c30639k = (C30639k) view.getTag();
            }
            C40135f item = getItem(i11);
            c30639k.f117207b.setImageResource(C30454R.drawable.pictures_no);
            int i13 = item.f146273a;
            if (i13 != 0) {
                if (i13 != 1) {
                    if (i13 != 3) {
                        if (i13 == 2) {
                            imageView = c30639k.f117207b;
                            i12 = C30454R.drawable.icon_audio;
                        } else if (i13 == 4) {
                            int i14 = item.f146274b;
                            if (i14 == 0) {
                                imageView = c30639k.f117207b;
                                i12 = C30454R.drawable.pictures_no;
                            } else if (i14 == 1) {
                                imageView = c30639k.f117207b;
                                i12 = C30454R.drawable.icon_word;
                            } else if (i14 == 2) {
                                imageView = c30639k.f117207b;
                                i12 = C30454R.drawable.icon_excel;
                            } else if (i14 == 3) {
                                imageView = c30639k.f117207b;
                                i12 = C30454R.drawable.icon_ppt;
                            } else if (i14 == 4) {
                                imageView = c30639k.f117207b;
                                i12 = C30454R.drawable.icon_pdf;
                            }
                        } else if (i13 == 5) {
                            ImageView imageView2 = c30639k.f117207b;
                            byte[] bArr = item.f146285m;
                            imageView2.setImageBitmap(NBSBitmapFactoryInstrumentation.decodeByteArray(bArr, 0, bArr.length));
                        }
                        imageView.setImageResource(i12);
                    } else if (new File(item.f146276d).exists()) {
                        ImageLoader.m124400f(3, ImageLoader.Type.LIFO).m124408m(item.f146276d, c30639k.f117207b);
                    } else {
                        ImageLoader.m124400f(3, ImageLoader.Type.LIFO).m124409o(item.f146277e, c30639k.f117207b);
                    }
                }
            }
            c30639k.f117206a.setText(getItem(i11).f146275c);
            return view;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.ui.activity.ServerScreenNewActivity$i */
    public class C30637i extends Thread {

        /* renamed from: a */
        int f117200a = 0;

        public C30637i() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws IOException {
            C30685a.m124438h("ServerScreenNewActivity", "OpenConnectThread() before call openSocket(),segId=" + this.f117200a);
            ApplicationC0064a.m247b().f216a.m123796k().m124062e(C40428h.f147602n, ServerScreenNewActivity.this.f117188z, this.f117200a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.ui.activity.ServerScreenNewActivity$j */
    public class C30638j extends Thread {

        /* renamed from: a */
        Socket f117205a = null;

        /* renamed from: a */
        InputStream f117204a = null;

        /* renamed from: a */
        int f117202a = 0;

        public C30638j() {
        }

        /* renamed from: a */
        public void m124379a(byte[] bArr) {
            ArrayList unused = ServerScreenNewActivity.f117096U1 = new ArrayList();
            int iM124463b = C30688d.m124463b(bArr, 0);
            int i11 = 4;
            while (i11 < iM124463b) {
                AppDataInfo appDataInfo = new AppDataInfo();
                int iM124463b2 = C30688d.m124463b(bArr, i11);
                int i12 = i11 + 4;
                byte[] bArr2 = new byte[iM124463b2];
                System.arraycopy(bArr, i12, bArr2, 0, iM124463b2);
                int i13 = i12 + iM124463b2;
                appDataInfo.appName = new String(bArr2);
                int iM124463b3 = C30688d.m124463b(bArr, i13);
                int i14 = i13 + 4;
                byte[] bArr3 = new byte[iM124463b3];
                System.arraycopy(bArr, i14, bArr3, 0, iM124463b3);
                int i15 = i14 + iM124463b3;
                appDataInfo.pkgName = new String(bArr3);
                int iM124463b4 = C30688d.m124463b(bArr, i15);
                int i16 = i15 + 4;
                byte[] bArr4 = new byte[iM124463b4];
                System.arraycopy(bArr, i16, bArr4, 0, iM124463b4);
                int i17 = i16 + iM124463b4;
                appDataInfo.versionName = new String(bArr4);
                int iM124463b5 = C30688d.m124463b(bArr, i17);
                int i18 = i17 + 4;
                int iM124463b6 = C30688d.m124463b(bArr, i18);
                int i19 = i18 + iM124463b5;
                appDataInfo.versionCode = iM124463b6;
                int iM124463b7 = C30688d.m124463b(bArr, i19);
                int i21 = i19 + 4;
                byte[] bArr5 = new byte[iM124463b7];
                System.arraycopy(bArr, i21, bArr5, 0, iM124463b7);
                i11 = i21 + iM124463b7;
                appDataInfo.iconBytes = bArr5;
                ServerScreenNewActivity.f117096U1.add(appDataInfo);
            }
            ServerScreenNewActivity.this.f117175s1.sendEmptyMessageAtTime(200, 0L);
            Thread.interrupted();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws IOException {
            try {
                Socket socket = new Socket(C40428h.f147602n, 10013);
                this.f117205a = socket;
                this.f117204a = socket.getInputStream();
            } catch (IOException e11) {
                e11.printStackTrace();
            }
            this.f117202a++;
            Log.d("ServerScreenNewActivity", "start  get apps ,  count = " + this.f117202a);
            byte[] bArr = new byte[1024];
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            while (true) {
                try {
                    int i11 = this.f117204a.read(bArr);
                    if (i11 == -1) {
                        Log.d("ServerScreenNewActivity", "read finish ---- ");
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        Log.d("ServerScreenNewActivity", "get apps , length = " + byteArray.length);
                        m124379a(byteArray);
                        this.f117204a.close();
                        return;
                    }
                    byteArrayOutputStream.write(bArr, 0, i11);
                } catch (Exception e12) {
                    e12.printStackTrace();
                    Log.d("ServerScreenNewActivity", "get apps , ERROR!!!= ");
                    ServerScreenNewActivity.this.f117175s1.sendEmptyMessageAtTime(300, 0L);
                    return;
                }
            }
        }
    }

    /* renamed from: D6 */
    private void m124321D6() {
        this.f117176t = false;
        this.f117174s.m123679a();
        this.f117174s.setVisibility(0);
        this.f117126O.setEnabled(true);
        this.f117166o.setOnTouchListener(null);
        this.f117166o.m123958O();
        this.f117124N.setActivated(false);
    }

    @Override // com.toofifi.mobile.base.BaseActivity, android.app.Activity
    public void finish() throws IOException {
        C30685a.m124438h("ServerScreenNewActivity", "finish self !");
        if (AppStatusManager.m123668l() || AppStatusManager.m123667k()) {
            Log.e("ServerScreenNewActivity", "ServerScrenNewActivity finish() before call udpService.sendMovieStop() cause AppStatusManager.isAVPlaying() || AppStatusManager.isAVPlayed()");
            ApplicationC0064a.m247b().f216a.m123777X0();
        }
        ApplicationC0064a.m247b().f216a.m123796k().m124070u();
        this.f117110G = false;
        Paintview paintview = this.f117174s;
        if (paintview != null) {
            paintview.m123679a();
        }
        PopupWindow popupWindow = this.f117119K1;
        if (popupWindow != null) {
            popupWindow.dismiss();
            this.f117119K1 = null;
        }
        super.finish();
    }

    @Override // com.toofifi.mobile.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() throws IOException {
        C40428h.f147613y = true;
        ApplicationC0064a.m247b().f216a.m123790g1();
        this.f117100B1 = true;
        super.onResume();
        ApplicationC0064a.m247b().f216a.m123790g1();
        C40428h.f147574U = 1;
        String str = C40428h.f147602n;
        AppStatusManager.f116089c.lock();
        C40428h.f147575V = str;
        AppStatusManager.f116089c.unlock();
        C30685a.m124438h("ServerScreenNewActivity", "onResume()");
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.ui.activity.ServerScreenNewActivity$k */
    public class C30639k {

        /* renamed from: a */
        public TextView f117206a;

        /* renamed from: b */
        public ImageView f117207b;

        public C30639k(ServerScreenNewActivity serverScreenNewActivity) {
        }
    }

    /* renamed from: X5 */
    private void m124349X5() {
        if (this.f117119K1 == null) {
            View viewInflate = View.inflate(this, C30454R.layout.layout_all_file, null);
            this.f117142W0 = (TextView) viewInflate.findViewById(C30454R.id.btn_file_photo);
            this.f117144X0 = (TextView) viewInflate.findViewById(C30454R.id.btn_file_video);
            this.f117146Y0 = (TextView) viewInflate.findViewById(C30454R.id.btn_file_music);
            this.f117148Z0 = (TextView) viewInflate.findViewById(C30454R.id.btn_file_doc);
            this.f117150a1 = (TextView) viewInflate.findViewById(C30454R.id.btn_apps);
            this.f117152b1 = (ListView) viewInflate.findViewById(C30454R.id.list_view);
            this.f117154c1 = (ViewGroup) viewInflate.findViewById(C30454R.id.layout_waiting);
            ArrayList arrayList = new ArrayList();
            this.f117156e1 = arrayList;
            arrayList.add(this.f117142W0);
            this.f117156e1.add(this.f117144X0);
            this.f117156e1.add(this.f117146Y0);
            this.f117156e1.add(this.f117148Z0);
            this.f117156e1.add(this.f117150a1);
            this.f117154c1.setVisibility(8);
            ViewOnClickListenerC30634f viewOnClickListenerC30634f = new ViewOnClickListenerC30634f();
            this.f117142W0.setOnClickListener(viewOnClickListenerC30634f);
            this.f117144X0.setOnClickListener(viewOnClickListenerC30634f);
            this.f117146Y0.setOnClickListener(viewOnClickListenerC30634f);
            this.f117148Z0.setOnClickListener(viewOnClickListenerC30634f);
            this.f117150a1.setOnClickListener(viewOnClickListenerC30634f);
            this.f117152b1.setOnItemClickListener(new C30635g());
            this.f117152b1.setOnScrollListener(new C30629a());
            PopupWindow popupWindow = new PopupWindow(viewInflate, (int) (this.f117163l1 * 0.6d), this.f117164m1, false);
            this.f117119K1 = popupWindow;
            popupWindow.setOutsideTouchable(true);
            this.f117119K1.setTouchable(true);
            this.f117119K1.setOnDismissListener(new C30630b());
            this.f117142W0.performClick();
        }
        this.f117119K1.showAtLocation(this.f117140V0, 51, (int) (this.f117163l1 * 0.2d), 0);
        this.f117121L1 = true;
    }

    /* renamed from: Y5 */
    private void m124350Y5(int i11) {
        if (this.f117152b1.getCount() > i11) {
            this.f117152b1.setSelection(i11);
        }
    }

    /* renamed from: c6 */
    public static void m124354c6(ServerScreenNewActivity serverScreenNewActivity, View view) {
        List<View> list = serverScreenNewActivity.f117156e1;
        if (list == null || list.size() <= 0) {
            return;
        }
        for (int i11 = 0; i11 < serverScreenNewActivity.f117156e1.size(); i11++) {
            if (view.getId() == serverScreenNewActivity.f117156e1.get(i11).getId()) {
                view.setActivated(true);
            } else {
                serverScreenNewActivity.f117156e1.get(i11).setActivated(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k6 */
    public void m124358k6(boolean z11) throws IOException {
        if (z11) {
            ApplicationC0064a.m247b().f216a.m123785d1(C40428h.f147602n);
        }
        finish();
    }

    /* renamed from: E6 */
    public void m124370E6(int i11) throws IOException {
        this.f117125N1 = i11;
        int iM164320e = C40428h.m164320e();
        this.f117123M1 = iM164320e;
        if (iM164320e == 0) {
            m124371N6(i11);
        } else {
            m124376u6();
            Toast.makeText(this, C30454R.string.haveno_float_permission, 0).show();
        }
    }

    /* renamed from: U6 */
    public final void m124373U6(int i11) {
        if (i11 < 0 || i11 > this.f117102C0.length) {
            return;
        }
        int i12 = 0;
        while (true) {
            int[] iArr = this.f117102C0;
            if (i12 >= iArr.length) {
                return;
            }
            if (i12 == this.f117129P0) {
                findViewById(iArr[i12]).setBackgroundColor(Color.parseColor("#ffcccccc"));
            } else {
                findViewById(iArr[i12]).setBackgroundColor(0);
            }
            i12++;
        }
    }

    /* renamed from: i6 */
    public final void m124374i6(List<C40135f> list) {
        int i11;
        if (this.f117155d1 == null) {
            this.f117155d1 = new C30636h(this);
        }
        this.f117155d1.clear();
        this.f117155d1.addAll(list);
        this.f117152b1.setAdapter((ListAdapter) this.f117155d1);
        int i12 = this.f117173r1;
        if (i12 == 0) {
            i11 = this.f117157f1;
        } else if (i12 == 1) {
            i11 = this.f117158g1;
        } else if (i12 == 2) {
            i11 = this.f117159h1;
        } else if (i12 == 3) {
            i11 = this.f117160i1;
        } else if (i12 != 4) {
            return;
        } else {
            i11 = this.f117161j1;
        }
        m124350Y5(i11);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() throws IOException {
        if (!this.f117110G) {
            C30685a.m124438h("ServerScreenNewActivity", "onBackPressed() and has not get Screen Data, call stopSelf");
            m124358k6(true);
        } else {
            if (this.f117108F) {
                C30685a.m124438h("ServerScreenNewActivity", "onBackPressed() twice , stopself");
                m124358k6(true);
                return;
            }
            m123591x5(C30454R.string.exit_screen_reverse_press_agian);
            this.f117108F = true;
            Handler handler = this.f117175s1;
            if (handler != null) {
                handler.postDelayed(new RunnableC30633e(), 3000L);
            }
        }
    }

    /* renamed from: u6 */
    public void m124376u6() {
        Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
        intent.setData(Uri.parse("package:" + getPackageName()));
        startActivityForResult(intent, 1001);
    }

    /* renamed from: v6 */
    public void m124377v6(int i11) throws IOException {
        List<C40135f> list;
        List<C40135f> list2;
        List<C40135f> list3;
        List<C40135f> list4;
        if (ContextCompat.checkSelfPermission(this, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            C30685a.m124438h("We don't have permission so prompt the user", new Object[0]);
            ActivityCompat.requestPermissions(this, f117095T1, 1);
            m123591x5(C30454R.string.no_sdcard_permission);
            return;
        }
        C30685a.m124438h("We have permission so try again", new Object[0]);
        if (i11 == 0) {
            Map<String, List<C40135f>> map = this.f117162k1;
            if (map == null || !map.containsKey("picture") || (list = this.f117162k1.get("picture")) == null || list.size() <= 0) {
                C30692h.m124489h(this, this.f117171q1);
                return;
            } else {
                m124374i6(list);
                return;
            }
        }
        if (i11 == 1) {
            Map<String, List<C40135f>> map2 = this.f117162k1;
            if (map2 == null || !map2.containsKey("video") || (list2 = this.f117162k1.get("video")) == null || list2.size() <= 0) {
                C30692h.m124491j(this, this.f117171q1);
                return;
            } else {
                m124374i6(list2);
                return;
            }
        }
        if (i11 == 2) {
            Map<String, List<C40135f>> map3 = this.f117162k1;
            if (map3 != null && map3.containsKey("audio") && (list3 = this.f117162k1.get("audio")) != null && list3.size() > 0) {
                m124374i6(list3);
                return;
            } else {
                this.f117154c1.setVisibility(0);
                C30692h.m124488g(this, this.f117171q1);
                return;
            }
        }
        if (i11 != 3) {
            return;
        }
        Map<String, List<C40135f>> map4 = this.f117162k1;
        if (map4 != null && map4.containsKey(CategoryDocumentsListActivity.f35263u) && (list4 = this.f117162k1.get(CategoryDocumentsListActivity.f35263u)) != null && list4.size() > 0) {
            m124374i6(list4);
            return;
        }
        this.f117154c1.setVisibility(0);
        if (Environment.getExternalStorageState().equals("mounted")) {
            this.f117154c1.setVisibility(0);
            new C30670x(this, this).start();
        }
    }

    /* renamed from: x6 */
    public final void m124378x6(C40135f c40135f) throws IOException {
        this.f117132Q1 = this.f117134R1;
        String str = c40135f.f146277e;
        this.f117130P1 = str;
        boolean zM123863e = C30539l.m123859a().m123863e(str);
        if (!zM123863e) {
            C30685a.m124438h("serverStartedSuccess=" + zM123863e, new Object[0]);
            return;
        }
        C30685a.m124438h("serverStartedSuccess=" + zM123863e, new Object[0]);
        if (C40428h.m164331p() <= 0) {
            m123591x5(C30454R.string.device_unsearched);
            return;
        }
        DeviceInfo deviceInfoM164321f = C40428h.m164321f(C40428h.f147602n);
        if (deviceInfoM164321f == null) {
            return;
        }
        if (!this.f117189z1 && !C40428h.m164329n(deviceInfoM164321f)) {
            if (deviceInfoM164321f.isUsePinCode == 1) {
                this.f117189z1 = false;
                C30496d.m123640d().m123646g(4105);
                return;
            }
            return;
        }
        m123587t5();
        UdpService udpService = ApplicationC0064a.m247b().f216a;
        String str2 = C40428h.f147602n;
        String str3 = c40135f.f146277e;
        udpService.m123756K(str2, str3.substring(str3.lastIndexOf(47) + 1), false);
    }

    /* renamed from: M6 */
    private void m124335M6() throws IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f117134R1 = jCurrentTimeMillis;
        if (jCurrentTimeMillis - this.f117132Q1 >= 1000) {
            this.f117132Q1 = jCurrentTimeMillis;
            C40141l c40141l = C40428h.f147603o;
            String str = c40141l.f146330c;
            int i11 = c40141l.f146335h;
            String str2 = c40141l.f146329b;
            boolean zM123863e = C30539l.m123859a().m123863e(str);
            if (!zM123863e) {
                C30685a.m124438h("serverStartedSuccess=" + zM123863e, new Object[0]);
                return;
            }
            C30685a.m124438h("videoStart --- serverStartedSuccess=" + zM123863e, new Object[0]);
            if (C40428h.m164331p() > 0) {
                if (C40428h.m164321f(C40428h.f147602n) != null) {
                    C30685a.m124438h("videoStart --- sendMoviePlay  display_name =" + str2, new Object[0]);
                    if (i11 == UdpService.EnumMovieType.video.value) {
                        m123587t5();
                        ApplicationC0064a.m247b().f216a.m123774U0(C40428h.f147602n, str2);
                        return;
                    } else {
                        if (i11 == UdpService.EnumMovieType.music.value) {
                            m123587t5();
                            ApplicationC0064a.m247b().f216a.m123753I0(C40428h.f147602n, str2);
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            m123591x5(C30454R.string.device_unsearched);
        }
    }

    /* renamed from: Z5 */
    public static void m124351Z5(ServerScreenNewActivity serverScreenNewActivity) throws IOException {
        serverScreenNewActivity.getClass();
        DeviceInfo deviceInfoM164321f = C40428h.m164321f(C40428h.f147602n);
        if (deviceInfoM164321f == null) {
            return;
        }
        C30685a.m124438h(" deviceInfo =  " + deviceInfoM164321f.toString(), new Object[0]);
        if (C40428h.m164329n(deviceInfoM164321f)) {
            ApplicationC0064a.m247b().f216a.m123778Y0(C40428h.f147602n);
        } else if (deviceInfoM164321f.isUsePinCode == 1) {
            Log.e("pincode", "deviceInfo.isUsePinCode == 1,todo sendEmptyMessage(),What.DIALOG_INPUT_PINCODE=4105");
            C30496d.m123640d().m123646g(4105);
        }
        C40428h.m164330o();
    }

    /* renamed from: b6 */
    public static void m124353b6(ServerScreenNewActivity serverScreenNewActivity, MotionEvent motionEvent) {
        int i11;
        float f11;
        int i12;
        int i13;
        serverScreenNewActivity.getClass();
        int action = motionEvent.getAction();
        int actionMasked = motionEvent.getActionMasked();
        int pointerCount = motionEvent.getPointerCount();
        serverScreenNewActivity.f117098A1 = true;
        if (actionMasked == 1 || actionMasked == 3) {
            serverScreenNewActivity.f117098A1 = false;
        }
        if (action == 2) {
            if (SystemClock.uptimeMillis() - serverScreenNewActivity.f117165n1 > 15) {
                serverScreenNewActivity.f117165n1 = SystemClock.uptimeMillis();
            } else {
                return;
            }
        }
        if (serverScreenNewActivity.f117101C == 0) {
            serverScreenNewActivity.f117174s.m123679a();
        } else {
            serverScreenNewActivity.f117174s.m123681d(motionEvent.getX(), motionEvent.getY(), motionEvent.getAction());
        }
        serverScreenNewActivity.f117106E.lock();
        byte[] bArr = serverScreenNewActivity.f117104D;
        bArr[0] = 2;
        bArr[61] = (byte) pointerCount;
        bArr[62] = (byte) serverScreenNewActivity.f117101C;
        System.arraycopy(C30688d.m124467f(action), 0, serverScreenNewActivity.f117104D, 63, 4);
        System.arraycopy(C30688d.m124467f(serverScreenNewActivity.f117099B), 0, serverScreenNewActivity.f117104D, 67, 4);
        serverScreenNewActivity.f117104D[71] = (byte) serverScreenNewActivity.f117097A;
        for (int i14 = 0; i14 < pointerCount && i14 < 10; i14++) {
            byte[] bArr2 = serverScreenNewActivity.f117104D;
            int i15 = i14 * 6;
            bArr2[i15 + 1] = (byte) actionMasked;
            bArr2[i15 + 2] = (byte) i14;
            float x11 = (int) motionEvent.getX(i14);
            float y11 = (int) motionEvent.getY(i14);
            if (x11 <= 0.0f) {
                x11 = 1.0f;
            }
            int i16 = serverScreenNewActivity.f117163l1;
            if (x11 >= i16) {
                x11 = i16 - 1;
            }
            if (y11 <= 0.0f) {
                y11 = 1.0f;
            }
            int i17 = serverScreenNewActivity.f117164m1;
            if (y11 >= i17) {
                y11 = i17 - 1;
            }
            if (serverScreenNewActivity.f117101C == 0 && (i12 = serverScreenNewActivity.f117184x) != 0 && (i13 = serverScreenNewActivity.f117186y) != 0) {
                i11 = (int) ((i12 * x11) / i16);
                f11 = i13;
            } else {
                i11 = (int) ((serverScreenNewActivity.f117180v * x11) / i16);
                f11 = serverScreenNewActivity.f117182w;
            }
            int i18 = (int) ((f11 * y11) / i17);
            byte[] bArr3 = serverScreenNewActivity.f117104D;
            bArr3[i15 + 3] = (byte) (i11 & 255);
            bArr3[i15 + 4] = (byte) ((i11 >> 8) & 255);
            bArr3[i15 + 5] = (byte) (i18 & 255);
            bArr3[i15 + 6] = (byte) ((i18 >> 8) & 255);
        }
        ApplicationC0064a.m247b().f216a.m123757L(C40428h.f147602n, serverScreenNewActivity.f117104D);
        serverScreenNewActivity.f117106E.unlock();
    }

    /* renamed from: w6 */
    public static void m124367w6(ServerScreenNewActivity serverScreenNewActivity) throws IOException {
        serverScreenNewActivity.getClass();
        C30685a.m124438h("ServerScreenNewActivity", "showMenu --");
        serverScreenNewActivity.f117116J.startAnimation(serverScreenNewActivity.f117187y1);
        serverScreenNewActivity.f117187y1.setFillAfter(false);
        serverScreenNewActivity.f117187y1.setAnimationListener(new AnimationAnimationListenerC30672z(serverScreenNewActivity));
    }

    /* renamed from: N6 */
    public final void m124371N6(int i11) throws IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f117134R1 = jCurrentTimeMillis;
        if (jCurrentTimeMillis - this.f117132Q1 >= 1000) {
            if (C40428h.m164331p() <= 0) {
                m123591x5(C30454R.string.device_unsearched);
                return;
            }
            C40135f item = this.f117155d1.getItem(i11);
            int i12 = this.f117173r1;
            if (i12 != 0) {
                if (i12 != 1) {
                    if (i12 != 2) {
                        if (i12 != 3) {
                            if (i12 == 4) {
                                ApplicationC0064a.m247b().f216a.m123765P0(C40428h.f147602n, item.f146284l);
                                PopupWindow popupWindow = this.f117119K1;
                                if (popupWindow != null) {
                                    popupWindow.dismiss();
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (item != null) {
                            ApplicationC0064a.m247b();
                            if (!ApplicationC0064a.f215f) {
                                m124375j6(item);
                                return;
                            }
                            if (this.f117136S1 == null) {
                                DialogC40619c dialogC40619c = new DialogC40619c(this, C30454R.style.dialogTheme);
                                this.f117136S1 = dialogC40619c;
                                dialogC40619c.m165273e(new ViewOnClickListenerC30643a0(this, item));
                            }
                            if (!this.f117136S1.isShowing()) {
                                this.f117136S1.show();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    m123572U4();
                    if (!C30690f.m124480h(item.f146277e)) {
                        m123591x5(C30454R.string.unsupport_mp3);
                        return;
                    }
                    if (C40428h.m164331p() <= 0) {
                        m123591x5(C30454R.string.device_unsearched);
                        return;
                    }
                    DeviceInfo deviceInfoM164321f = C40428h.m164321f(C40428h.f147602n);
                    if (deviceInfoM164321f != null) {
                        C30685a.m124438h("isPinCodeInputFinish = " + this.f117189z1 + "deviceInfo =  " + deviceInfoM164321f.toString(), new Object[0]);
                        if (!this.f117189z1 && !C40428h.m164329n(deviceInfoM164321f)) {
                            if (deviceInfoM164321f.isUsePinCode == 1) {
                                this.f117189z1 = false;
                                C30685a.m124438h("videoStart need PINCODE!!!", new Object[0]);
                                C30496d.m123640d().m123646g(4105);
                                return;
                            }
                            return;
                        }
                        if (ApplicationC0064a.m247b().f216a != null) {
                            boolean zEquals = item.f146277e.equals(C40428h.f147603o.f146330c);
                            boolean z11 = !zEquals;
                            if (!zEquals) {
                                C40428h.f147603o.f146331d = 0;
                            }
                            C40428h.f147603o.f146328a = getText(C30454R.string.media_audio_title);
                            C40141l c40141l = C40428h.f147603o;
                            c40141l.f146329b = item.f146275c;
                            c40141l.f146330c = item.f146277e;
                            c40141l.f146332e = item.f146280h;
                            c40141l.f146333f = z11;
                            c40141l.f146334g = C30454R.string.audio_playing_tips;
                            c40141l.f146335h = UdpService.EnumMovieType.music.value;
                            C40141l c40141l2 = C40428h.f147603o;
                            c40141l2.f146336i = item.f146281i;
                            c40141l2.f146337j = item.f146282j;
                            c40141l2.f146338k = item.f146283k;
                            C30685a.m124438h("isSelfGrab=" + z11 + ", AppStatusManager.isFree() = " + AppStatusManager.m123663g(), new Object[0]);
                            if (!zEquals || AppStatusManager.m123663g()) {
                                int iM164320e = C40428h.m164320e();
                                this.f117123M1 = iM164320e;
                                if (iM164320e == 0) {
                                    m124335M6();
                                    return;
                                } else {
                                    m124376u6();
                                    Toast.makeText(this, C30454R.string.haveno_float_permission, 0).show();
                                    return;
                                }
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                m123572U4();
                if (!C30690f.m124480h(item.f146277e)) {
                    m123591x5(C30454R.string.unsupport_mv);
                    return;
                }
                if (C40428h.m164331p() <= 0) {
                    m123591x5(C30454R.string.device_unsearched);
                    return;
                }
                DeviceInfo deviceInfoM164321f2 = C40428h.m164321f(C40428h.f147602n);
                if (deviceInfoM164321f2 != null) {
                    C30685a.m124438h("isPinCodeInputFinish = " + this.f117189z1 + " , deviceInfo =  " + deviceInfoM164321f2.toString(), new Object[0]);
                    if (!this.f117189z1 && !C40428h.m164329n(deviceInfoM164321f2)) {
                        if (deviceInfoM164321f2.isUsePinCode == 1) {
                            this.f117189z1 = false;
                            C30685a.m124438h("videoStart need PINCODE!!!", new Object[0]);
                            C30496d.m123640d().m123646g(4105);
                            return;
                        }
                        return;
                    }
                    if (ApplicationC0064a.m247b().f216a != null) {
                        boolean zEquals2 = item.f146277e.equals(C40428h.f147603o.f146330c);
                        boolean z12 = !zEquals2;
                        if (!zEquals2) {
                            C40428h.f147603o.f146331d = 0;
                        }
                        C40428h.f147603o.f146328a = getText(C30454R.string.media_video_title);
                        C40141l c40141l3 = C40428h.f147603o;
                        c40141l3.f146329b = item.f146275c;
                        c40141l3.f146330c = item.f146277e;
                        c40141l3.f146332e = item.f146280h;
                        c40141l3.f146333f = z12;
                        c40141l3.f146334g = C30454R.string.video_playing_tips;
                        c40141l3.f146335h = UdpService.EnumMovieType.video.value;
                        C30685a.m124438h("isSelfGrab=" + z12 + ", AppStatusManager.isFree() = " + AppStatusManager.m123663g(), new Object[0]);
                        if (!zEquals2 || AppStatusManager.m123663g()) {
                            int iM164320e2 = C40428h.m164320e();
                            this.f117123M1 = iM164320e2;
                            if (iM164320e2 == 0) {
                                m124335M6();
                                return;
                            } else {
                                m124376u6();
                                Toast.makeText(this, C30454R.string.haveno_float_permission, 0).show();
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            m124378x6(item);
        }
    }

    /* renamed from: S6 */
    public final void m124372S6(int i11) {
        ApplicationC0064a.m247b().f216a.m123750H(C40428h.f147602n, i11, this.f117097A, this.f117099B);
        C40428h.m164330o();
    }

    @Override // com.toofifi.mobile.base.BaseActivity
    /* renamed from: a5 */
    public void mo123575a5(Message message, int i11) throws Resources.NotFoundException, IOException {
        int i12;
        Map<String, List<C40135f>> map;
        int i13;
        List<C40135f> list;
        TouchRemoteImageView touchRemoteImageView;
        super.mo123575a5(message, i11);
        int i14 = 0;
        if (!this.f116034f && i11 != 4248) {
            C30685a.m124438h("ServerScreenNewActivity", "deal handleMessages(what) failed, isInFront=" + this.f116034f);
            return;
        }
        switch (i11) {
            case 200:
                this.f117154c1.setVisibility(8);
                ArrayList<AppDataInfo> arrayList = f117096U1;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = new ArrayList();
                    while (i14 < f117096U1.size()) {
                        C40135f c40135f = new C40135f();
                        c40135f.f146275c = f117096U1.get(i14).appName;
                        c40135f.f146284l = f117096U1.get(i14).pkgName;
                        c40135f.f146285m = f117096U1.get(i14).iconBytes;
                        c40135f.f146273a = 5;
                        arrayList2.add(c40135f);
                        i14++;
                    }
                    if (this.f117162k1 == null) {
                        this.f117162k1 = new HashMap();
                    }
                    this.f117162k1.put("app", arrayList2);
                    m124374i6(arrayList2);
                    return;
                }
                return;
            case 4098:
                m123571T4();
                C30539l.m123859a().m123861c("ServerScreenNewActivity case What.REQUEST_TIMEOUT");
                m123591x5(C30454R.string.request_timeout);
                synchronized (C40425e.m164302a()) {
                    C40425e.m164302a().m164303b(1);
                    C40425e.m164302a().notify();
                }
                return;
            case 4108:
                float[] fArr = (float[]) message.obj;
                if (fArr.length == 4) {
                    i12 = (int) fArr[3];
                } else {
                    i12 = -1;
                }
                Log.d("ServerScreenNewActivity", " -- UPDATE_PHOTOSCALE -- preOrNext = " + i12);
                if (i12 != -1 && (map = this.f117162k1) != null && map.containsKey("picture")) {
                    if (i12 == 0 && (i13 = this.f117125N1) > 0) {
                        this.f117125N1 = i13 - 1;
                        m124378x6(this.f117162k1.get("picture").get(this.f117125N1));
                        return;
                    } else {
                        if (i12 == 1 && this.f117125N1 < this.f117162k1.get("picture").size() - 1) {
                            this.f117125N1++;
                            m124378x6(this.f117162k1.get("picture").get(this.f117125N1));
                            return;
                        }
                        return;
                    }
                }
                return;
            case 4210:
                Log.e("ServerScreenNewActivity", "handleMessage PIN_CODE_INPUT_OK , isInFront = " + this.f116034f);
                if (this.f116034f) {
                    this.f117189z1 = true;
                    ApplicationC0064a.m247b().f216a.m123778Y0(C40428h.f147602n);
                    return;
                }
                return;
            case InterfaceC40426f.f147457M /* 4211 */:
                Log.e("ServerScreenNewActivity", "handleMessage PIN_CODE_INPUT_ERROR , ready to finish");
                m123591x5(C30454R.string.pincode_input_error);
                m124358k6(false);
                return;
            case InterfaceC40426f.f147488b0 /* 4214 */:
                Bundle data = message.getData();
                if (data == null) {
                    m123591x5(C30454R.string.data_abnormal);
                    C30685a.m124438h("ServerScreenNewActivity", "handleMessages() SERVER_SCREEN_READY , get msg.data is null, stopself");
                    m124358k6(true);
                    return;
                }
                this.f117188z = data.getInt("server_port", 0);
                this.f117180v = data.getInt("screen_width", 0);
                this.f117182w = data.getInt("screen_height", 0);
                this.f117184x = data.getInt("remote_width", 0);
                this.f117186y = data.getInt("remote_height", 0);
                if (this.f117188z == 0) {
                    m123591x5(C30454R.string.data_abnormal);
                    C30685a.m124438h("ServerScreenNewActivity", "handleMessages() SERVER_SCREEN_READY , get server_screen_listen_port, stopself");
                    m124358k6(true);
                    return;
                }
                C30637i c30637i = new C30637i();
                int iM164335t = C40428h.m164335t();
                this.f117117J1 = iM164335t;
                c30637i.f117200a = iM164335t;
                C30685a.m124438h("ServerScreenNewActivity", "handleMessages() SERVER_SCREEN_READY,segId=" + this.f117117J1);
                c30637i.start();
                return;
            case 4215:
                m123571T4();
                PopupWindow popupWindow = this.f117119K1;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                    return;
                }
                return;
            case 4216:
                m123571T4();
                m123591x5(C30454R.string.document_play_no_wps);
                finish();
                return;
            case InterfaceC40426f.f147496f0 /* 4218 */:
                C30638j c30638j = this.f117127O1;
                if (c30638j == null || !c30638j.isAlive()) {
                    C30638j c30638j2 = new C30638j();
                    this.f117127O1 = c30638j2;
                    c30638j2.start();
                    return;
                }
                return;
            case InterfaceC40426f.f147500h0 /* 4220 */:
                this.f117154c1.setVisibility(8);
                Map<String, List<C40135f>> map2 = this.f117162k1;
                if (map2 != null && map2.containsKey(CategoryDocumentsListActivity.f35263u) && (list = this.f117162k1.get(CategoryDocumentsListActivity.f35263u)) != null && list.size() > 0) {
                    m124374i6(list);
                    return;
                } else {
                    m123591x5(C30454R.string.image_nodocument);
                    return;
                }
            case 4222:
                Paintview paintview = this.f117174s;
                if (paintview != null) {
                    paintview.m123679a();
                    return;
                }
                return;
            case InterfaceC40426f.f147504j0 /* 4223 */:
                Log.e("ServerScreenNewActivity", "handleMessage PIN_CODE_INPUT_CANCEL , ready to finish");
                m124358k6(false);
                return;
            case 4224:
                C30685a.m124438h("ServerScreenNewActivity", "handleMessages() SERVER_SCREEN_STOP, call stopSelf");
                m124358k6(false);
                return;
            case 4226:
                Log.e("ServerScreenNewActivity", "handleMessage SERVER_NOT_ALLOW , ready to finish");
                Toast toastMakeText = Toast.makeText(this, C30454R.string.beyond_max_thread, 1);
                toastMakeText.setGravity(17, 0, 0);
                toastMakeText.show();
                m123586s5(new RunnableC30632d(), 3000L);
                return;
            case InterfaceC40426f.f147518q0 /* 4229 */:
                m123592y5(getString(C30454R.string.lockmode_playing));
                C30685a.m124438h("ServerScreenNewActivity", "handleMessages() REFUSE_PLAY_BY_LOCK_MODE, call stopSelf");
                m124358k6(false);
                return;
            case InterfaceC40426f.f147520r0 /* 4230 */:
                m123592y5(getString(C30454R.string.masterpapa_playing));
                C30685a.m124438h("ServerScreenNewActivity", "handleMessages() REFUSE_PLAY_BY_MASTER_PAPA_MODE, call stopSelf");
                m124358k6(false);
                return;
            case InterfaceC40426f.f147526u0 /* 4233 */:
                m123591x5(C30454R.string.document_play_create_error);
                return;
            case InterfaceC40426f.f147528v0 /* 4234 */:
                Bitmap bitmap = C40428h.f147578Y;
                if (bitmap != null && (touchRemoteImageView = this.f117166o) != null) {
                    this.f117110G = true;
                    touchRemoteImageView.setImageBitmap(bitmap);
                    if (!this.f117168p) {
                        this.f117170q = C40428h.f147578Y.getWidth();
                        int height = C40428h.f147578Y.getHeight();
                        this.f117172r = height;
                        this.f117168p = true;
                        this.f117166o.m123967x(this.f117170q, height);
                        this.f117166o.m123956J(this.f117180v, this.f117182w);
                        return;
                    }
                    return;
                }
                return;
            case InterfaceC40426f.f147530w0 /* 4235 */:
                C30685a.m124438h("ServerScreenNewActivity", "handleMessages() accept MSG_OPEN_SOCKET_FAILED,this.segId=" + this.f117117J1 + ", received msg.arg1(segId) = " + message.arg1);
                if (this.f117117J1 == message.arg1) {
                    C30685a.m124438h("ServerScreenNewActivity", "handleMessages() accept MSG_OPEN_SOCKET_FAILED,this.before call finish().");
                    m124358k6(true);
                    return;
                }
                return;
            case 4248:
                C30685a.m124438h("ServerScreenNewActivity", "have no permission to use this SERVER_SCREEN function!");
                m124358k6(true);
                return;
            case InterfaceC40426f.f147472T0 /* 4256 */:
                m123571T4();
                m123592y5(message.obj + "");
                finish();
                return;
            case InterfaceC40426f.f147465Q /* 4297 */:
                PopupWindow popupWindow2 = this.f117119K1;
                if (popupWindow2 != null) {
                    popupWindow2.dismiss();
                }
                m123571T4();
                synchronized (C40421a.m164298a()) {
                    C40421a.m164298a().m164299b(1);
                    C40421a.m164298a().notify();
                }
                return;
            case InterfaceC40426f.f147467R /* 4298 */:
                Log.e("ServerScreenNewActivity", "handleMessage STOP_MOVIE ");
                m123571T4();
                synchronized (C40423c.m164300a()) {
                    C40423c.m164300a().m164301b(1);
                    C40423c.m164300a().notify();
                }
                return;
            case InterfaceC40426f.f147477W /* 4303 */:
                m123592y5(getString(C30454R.string.heart_bit_timeout));
                Log.e("ServerScreenNewActivity", "---STOP_HEARTBIT_TIMEOUT---");
                m124358k6(true);
                return;
            case InterfaceC40426f.f147481Y /* 4397 */:
                m123588u5(C30454R.string.doc_scanning);
                return;
            case InterfaceC40426f.f147483Z /* 4398 */:
                m123571T4();
                C30685a.m124438h("ServerScreenNewActivity", "data2View()  currentType = " + this.f117173r1);
                int i15 = this.f117173r1;
                if (i15 != 0) {
                    if (i15 != 1) {
                        if (i15 == 2) {
                            String string = getText(C30454R.string.audio_all).toString();
                            ArrayList arrayList3 = new ArrayList();
                            int i16 = this.f117171q1.get(string).f146295f;
                            while (i14 < i16) {
                                C40137h.a aVar = this.f117171q1.get(string).f146294e.get(i14);
                                C40135f c40135f2 = new C40135f();
                                c40135f2.f146275c = aVar.f146297b;
                                String str = aVar.f146299d;
                                c40135f2.f146276d = str;
                                c40135f2.f146277e = aVar.f146296a;
                                c40135f2.f146280h = aVar.f146301f;
                                c40135f2.f146281i = aVar.f146298c;
                                c40135f2.f146282j = str;
                                c40135f2.f146283k = aVar.f146300e;
                                c40135f2.f146273a = 2;
                                arrayList3.add(c40135f2);
                                i14++;
                            }
                            this.f117154c1.setVisibility(8);
                            if (arrayList3.size() > 0) {
                                if (this.f117162k1 == null) {
                                    this.f117162k1 = new HashMap();
                                }
                                this.f117162k1.put("audio", arrayList3);
                                m124374i6(arrayList3);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    String string2 = getText(C30454R.string.video_all).toString();
                    ArrayList arrayList4 = new ArrayList();
                    int i17 = this.f117171q1.get(string2).f146295f;
                    while (i14 < i17) {
                        C40137h.c cVar = this.f117171q1.get(string2).f146293d.get(i14);
                        C40135f c40135f3 = new C40135f();
                        c40135f3.f146275c = cVar.f146309c;
                        c40135f3.f146276d = cVar.f146307a;
                        c40135f3.f146277e = cVar.f146308b;
                        c40135f3.f146280h = cVar.f146310d;
                        c40135f3.f146273a = 3;
                        arrayList4.add(c40135f3);
                        i14++;
                    }
                    this.f117154c1.setVisibility(8);
                    if (arrayList4.size() > 0) {
                        if (this.f117162k1 == null) {
                            this.f117162k1 = new HashMap();
                        }
                        this.f117162k1.put("video", arrayList4);
                        m124374i6(arrayList4);
                        return;
                    }
                    return;
                }
                String string3 = getText(C30454R.string.pic_all).toString();
                ArrayList arrayList5 = new ArrayList();
                int i18 = this.f117171q1.get(string3).f146295f;
                while (i14 < i18) {
                    C40137h.b bVar = this.f117171q1.get(string3).f146292c.get(i14);
                    C40135f c40135f4 = new C40135f();
                    c40135f4.f146275c = bVar.f146304c;
                    c40135f4.f146276d = bVar.f146302a;
                    c40135f4.f146277e = bVar.f146303b;
                    c40135f4.f146273a = 1;
                    arrayList5.add(c40135f4);
                    i14++;
                }
                this.f117154c1.setVisibility(8);
                if (arrayList5.size() > 0) {
                    if (this.f117162k1 == null) {
                        this.f117162k1 = new HashMap();
                    }
                    this.f117162k1.put("picture", arrayList5);
                    m124374i6(arrayList5);
                    return;
                }
                return;
            case InterfaceC40426f.f147486a0 /* 4399 */:
                m123591x5(C30454R.string.haveno_permission);
                m123571T4();
                return;
            default:
                return;
        }
    }

    @Override // com.toofifi.mobile.base.BaseActivity
    /* renamed from: b5 */
    public void mo123576b5() {
        this.f117175s1 = m123573W4();
    }

    /* renamed from: j6 */
    public final void m124375j6(C40135f c40135f) throws IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f117134R1 = jCurrentTimeMillis;
        if (jCurrentTimeMillis - this.f117132Q1 >= 1000) {
            this.f117132Q1 = jCurrentTimeMillis;
            this.f117130P1 = c40135f.f146277e;
            boolean zM123863e = C30539l.m123859a().m123863e(this.f117130P1);
            C30685a.m124438h("serverStarted  path = " + this.f117130P1, new Object[0]);
            if (!zM123863e) {
                C30685a.m124438h("serverStartedSuccess=" + zM123863e, new Object[0]);
                return;
            }
            C30685a.m124438h("serverStartedSuccess=" + zM123863e, new Object[0]);
            if (C40428h.m164331p() > 0) {
                DeviceInfo deviceInfoM164321f = C40428h.m164321f(C40428h.f147602n);
                if (deviceInfoM164321f != null) {
                    C30685a.m124438h("isPinCodeInputFinish = " + this.f117189z1 + "deviceInfo =  " + deviceInfoM164321f.toString(), new Object[0]);
                    if (!this.f117189z1 && !C40428h.m164329n(deviceInfoM164321f)) {
                        if (deviceInfoM164321f.isUsePinCode == 1) {
                            this.f117189z1 = false;
                            C30496d.m123640d().m123646g(4105);
                            return;
                        }
                        return;
                    }
                    m123587t5();
                    UdpService udpService = ApplicationC0064a.m247b().f216a;
                    String str = C40428h.f147602n;
                    String str2 = this.f117130P1;
                    udpService.m123754J(str, str2.substring(str2.lastIndexOf(47) + 1), c40135f.f146278f, c40135f.f146279g);
                    return;
                }
                return;
            }
            m123591x5(C30454R.string.device_unsearched);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i11, int i12, Intent intent) throws IOException {
        long j11;
        super.onActivityResult(i11, i12, intent);
        C30685a.m124434d("mRequestCode=" + i11 + ", resultCode=" + i12 + ", data=" + intent);
        if (1001 == i11) {
            this.f117123M1 = C40428h.m164320e();
            C30685a.m124438h("before f_permission=" + this.f117123M1, new Object[0]);
            Handler handler = this.f117175s1;
            if (handler != null) {
                RunnableC30631c runnableC30631c = new RunnableC30631c();
                if (this.f117123M1 != 0) {
                    j11 = 500;
                } else {
                    j11 = 0;
                }
                handler.postDelayed(runnableC30631c, j11);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws IOException {
        NBSActionInstrumentation.onClickEventEnter(view);
        int id2 = view.getId();
        if (!this.f117110G) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        if (this.f117098A1) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        if (SystemClock.uptimeMillis() - this.f117167o1 < 500) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        this.f117167o1 = SystemClock.uptimeMillis();
        if (id2 == C30454R.id.btn_magnify_remote) {
            if (this.f117176t) {
                m124321D6();
                this.f117101C = 0;
                this.f117174s.m123679a();
                m124372S6(3);
                this.f117122M.setActivated(true);
                this.f117126O.setActivated(false);
            } else {
                this.f117176t = true;
                this.f117101C = 0;
                this.f117174s.m123679a();
                this.f117174s.setVisibility(8);
                m124372S6(3);
                this.f117126O.setActivated(false);
                this.f117126O.setEnabled(false);
                this.f117122M.setActivated(false);
                this.f117166o.m123960S();
                this.f117124N.setActivated(true);
            }
        } else if (id2 == C30454R.id.btn_hide_menu) {
            C30685a.m124438h("ServerScreenNewActivity", "hideMenu --");
            this.f117135S.startAnimation(this.f117179u1);
            this.f117179u1.setAnimationListener(new AnimationAnimationListenerC30671y(this));
        } else if (id2 == C30454R.id.btn_key_home) {
            m124372S6(1);
        } else if (id2 == C30454R.id.btn_key_back) {
            m124372S6(2);
        } else if (id2 == C30454R.id.btn_touch_remote) {
            if (this.f117176t) {
                m124321D6();
            }
            this.f117101C = 0;
            this.f117174s.m123679a();
            m124372S6(3);
            this.f117122M.setActivated(true);
            this.f117126O.setActivated(false);
        } else if (id2 == C30454R.id.btn_mark) {
            if (this.f117176t) {
                m124321D6();
            }
            if (this.f117101C == 1) {
                if (this.f117137T.isShown()) {
                    this.f117137T.setVisibility(8);
                    this.f117137T.startAnimation(this.f117183w1);
                } else {
                    this.f117137T.setVisibility(0);
                    this.f117137T.startAnimation(this.f117181v1);
                }
            }
            this.f117101C = 1;
            m124372S6(4);
            this.f117122M.setActivated(false);
            this.f117126O.setActivated(true);
            this.f117174s.setPenColor(this.f117099B);
            this.f117174s.setPenWidth((this.f117097A * this.f117178u) / this.f117163l1);
        } else if (id2 == C30454R.id.btn_mark_clean) {
            this.f117174s.m123679a();
            m124372S6(5);
        } else if (id2 == C30454R.id.btn_doc_cast) {
            if (this.f117176t) {
                m124321D6();
            }
            this.f117100B1 = false;
            this.f117101C = 0;
            this.f117174s.m123679a();
            m124372S6(3);
            this.f117122M.setActivated(true);
            this.f117126O.setActivated(false);
            if (!this.f117121L1) {
                if (ContextCompat.checkSelfPermission(this, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                    C30685a.m124438h("We don't have permission so prompt the user", new Object[0]);
                    ActivityCompat.requestPermissions(this, f117095T1, 1);
                } else {
                    C30685a.m124438h("We have permission so try again", new Object[0]);
                    m124349X5();
                }
            }
        } else if (id2 == C30454R.id.btn_camera) {
            if (this.f117176t) {
                m124321D6();
            }
            this.f117101C = 0;
            this.f117174s.m123679a();
            m124372S6(3);
            this.f117122M.setActivated(true);
            this.f117126O.setActivated(false);
            this.f117100B1 = false;
        } else {
            if (id2 == C30454R.id.btn_little_width) {
                this.f117097A = 3;
                this.f117174s.setPenWidth((3 * this.f117178u) / this.f117163l1);
                m124372S6(6);
                this.f117138U.setActivated(true);
                this.f117139V.setActivated(false);
            } else if (id2 == C30454R.id.btn_middle_width) {
                this.f117097A = 6;
                this.f117174s.setPenWidth((6 * this.f117178u) / this.f117163l1);
                m124372S6(6);
                this.f117138U.setActivated(false);
                this.f117139V.setActivated(true);
            } else if (id2 == C30454R.id.btn_large_width) {
                this.f117097A = 9;
                this.f117174s.setPenWidth((9 * this.f117178u) / this.f117163l1);
                m124372S6(6);
                this.f117138U.setActivated(false);
                this.f117139V.setActivated(false);
                this.f117141W.setActivated(true);
            } else {
                if (id2 == C30454R.id.btn_color_red) {
                    this.f117099B = SupportMenu.CATEGORY_MASK;
                    this.f117174s.setPenColor(SupportMenu.CATEGORY_MASK);
                    this.f117129P0 = 0;
                } else if (id2 == C30454R.id.btn_color_green) {
                    this.f117099B = -16711936;
                    this.f117174s.setPenColor(-16711936);
                    this.f117129P0 = 1;
                } else if (id2 == C30454R.id.btn_color_blue) {
                    this.f117099B = -16776961;
                    this.f117174s.setPenColor(-16776961);
                    this.f117129P0 = 2;
                } else if (id2 == C30454R.id.btn_color_black) {
                    this.f117099B = -16777216;
                    this.f117174s.setPenColor(-16777216);
                    this.f117129P0 = 3;
                } else if (id2 == C30454R.id.btn_color_white) {
                    this.f117099B = -1;
                    this.f117174s.setPenColor(-1);
                    this.f117129P0 = 4;
                } else if (id2 == C30454R.id.btn_color_yellow) {
                    this.f117099B = -256;
                    this.f117174s.setPenColor(-256);
                    this.f117129P0 = 5;
                }
                m124372S6(6);
            }
            this.f117141W.setActivated(false);
        }
        m124373U6(this.f117129P0);
        if (view.getId() != C30454R.id.btn_mark && this.f117137T.isShown()) {
            this.f117137T.setVisibility(8);
            this.f117137T.startAnimation(this.f117183w1);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.toofifi.mobile.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws IOException {
        super.onCreate(bundle);
        requestWindowFeature(1);
        getWindow().setFlags(1024, 1024);
        setContentView(C30454R.layout.activity_server_screen_new);
        if (this.f117177t1 == null || this.f117179u1 == null) {
            this.f117177t1 = AnimationUtils.loadAnimation(this, C30454R.anim.top_in);
            this.f117179u1 = AnimationUtils.loadAnimation(this, C30454R.anim.top_out);
        }
        if (this.f117185x1 == null || this.f117187y1 == null) {
            this.f117185x1 = AnimationUtils.loadAnimation(this, C30454R.anim.fadein);
            this.f117187y1 = AnimationUtils.loadAnimation(this, C30454R.anim.fadeout);
        }
        if (this.f117181v1 == null || this.f117183w1 == null) {
            this.f117181v1 = AnimationUtils.loadAnimation(this, C30454R.anim.right_in);
            this.f117183w1 = AnimationUtils.loadAnimation(this, C30454R.anim.right_out);
        }
        this.f117140V0 = (RelativeLayout) findViewById(C30454R.id.root_view);
        this.f117166o = (TouchRemoteImageView) findViewById(C30454R.id.image_server_screen);
        this.f117174s = (Paintview) findViewById(C30454R.id.my_paint_view);
        this.f117112H = (ImageButton) findViewById(C30454R.id.btn_close);
        this.f117135S = (LinearLayout) findViewById(C30454R.id.layout_menu);
        this.f117114I = (ImageButton) findViewById(C30454R.id.btn_hide_menu);
        this.f117116J = (ImageButton) findViewById(C30454R.id.btn_show_menu);
        this.f117118K = (ImageButton) findViewById(C30454R.id.btn_key_home);
        this.f117120L = (ImageButton) findViewById(C30454R.id.btn_key_back);
        this.f117122M = (ImageButton) findViewById(C30454R.id.btn_touch_remote);
        this.f117124N = (ImageButton) findViewById(C30454R.id.btn_magnify_remote);
        this.f117126O = (ImageButton) findViewById(C30454R.id.btn_mark);
        this.f117128P = (ImageButton) findViewById(C30454R.id.btn_mark_clean);
        this.f117131Q = (ImageButton) findViewById(C30454R.id.btn_doc_cast);
        this.f117133R = (ImageButton) findViewById(C30454R.id.btn_camera);
        LinearLayout linearLayout = (LinearLayout) findViewById(C30454R.id.layout_mark_setting);
        this.f117137T = linearLayout;
        this.f117138U = (ImageButton) linearLayout.findViewById(C30454R.id.btn_little_width);
        this.f117139V = (ImageButton) this.f117137T.findViewById(C30454R.id.btn_middle_width);
        this.f117141W = (ImageButton) this.f117137T.findViewById(C30454R.id.btn_large_width);
        this.f117143X = (ImageView) this.f117137T.findViewById(C30454R.id.btn_color_red);
        this.f117145Y = (ImageView) this.f117137T.findViewById(C30454R.id.btn_color_green);
        this.f117147Z = (ImageView) this.f117137T.findViewById(C30454R.id.btn_color_blue);
        this.f117149a0 = (ImageView) this.f117137T.findViewById(C30454R.id.btn_color_black);
        this.f117151b0 = (ImageView) this.f117137T.findViewById(C30454R.id.btn_color_white);
        this.f117153c0 = (ImageView) this.f117137T.findViewById(C30454R.id.btn_color_yellow);
        this.f117102C0 = new int[]{C30454R.id.btn_color_red, C30454R.id.btn_color_green, C30454R.id.btn_color_blue, C30454R.id.btn_color_black, C30454R.id.btn_color_white, C30454R.id.btn_color_yellow};
        m124373U6(this.f117129P0);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f117116J.getLayoutParams();
        this.f117111G1 = layoutParams;
        layoutParams.leftMargin = this.f117163l1 + ErrorConstant.ERROR_NO_NETWORK;
        this.f117116J.setLayoutParams(layoutParams);
        this.f117137T.setVisibility(8);
        this.f117112H.setOnClickListener(this);
        this.f117138U.setOnClickListener(this);
        this.f117139V.setOnClickListener(this);
        this.f117141W.setOnClickListener(this);
        this.f117143X.setOnClickListener(this);
        this.f117145Y.setOnClickListener(this);
        this.f117147Z.setOnClickListener(this);
        this.f117149a0.setOnClickListener(this);
        this.f117151b0.setOnClickListener(this);
        this.f117153c0.setOnClickListener(this);
        this.f117114I.setOnClickListener(this);
        this.f117116J.setOnClickListener(this);
        this.f117118K.setOnClickListener(this);
        this.f117120L.setOnClickListener(this);
        this.f117122M.setOnClickListener(this);
        this.f117124N.setOnClickListener(this);
        this.f117126O.setOnClickListener(this);
        this.f117128P.setOnClickListener(this);
        this.f117131Q.setOnClickListener(this);
        this.f117133R.setOnClickListener(this);
        this.f117138U.setActivated(true);
        this.f117122M.setActivated(true);
        this.f117116J.setOnTouchListener(new ViewOnTouchListenerC30647c0(this));
        this.f117112H.setOnTouchListener(new ViewOnTouchListenerC30649d0(this));
        this.f117174s.setOnTouchListener(new ViewOnTouchListenerC30651e0(this));
        this.f117175s1.postDelayed(new RunnableC30648d(this), 600L);
        WindowManager windowManager = (WindowManager) getSystemService("window");
        Point point = new Point();
        windowManager.getDefaultDisplay().getRealSize(point);
        this.f117163l1 = point.x;
        this.f117164m1 = point.y;
        this.f117140V0.post(new RunnableC30645b0(this));
        C30685a.m124438h("ServerScreenNewActivity", "screenWidth = " + this.f117163l1 + " , screenHeight = " + this.f117164m1);
        int i11 = this.f117163l1;
        int i12 = this.f117164m1;
        if (i11 < i12) {
            this.f117164m1 = i11;
            this.f117163l1 = i12;
            C30685a.m124438h("ServerScreenNewActivity", "after switch : screenWidth = " + this.f117163l1 + " , screenHeight = " + this.f117164m1);
        }
        Intent intent = getIntent();
        if (intent != null) {
            this.f117188z = intent.getIntExtra("server_port", 0);
            this.f117180v = intent.getIntExtra("screen_width", 0);
            this.f117182w = intent.getIntExtra("screen_height", 0);
        }
        try {
            DatagramSocket datagramSocket = new DatagramSocket();
            this.f117115I1 = datagramSocket;
            datagramSocket.setSendBufferSize(1024);
        } catch (SocketException e11) {
            e11.printStackTrace();
        }
        C30685a.m124438h("ServerScreenNewActivity", "onCreate() server_screen_listen_port = " + this.f117188z + " ,server_screen_width = " + this.f117180v + " , server_screen_height = " + this.f117182w);
    }

    @Override // com.toofifi.mobile.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() throws IOException {
        super.onDestroy();
        C40428h.f147613y = false;
        C30685a.m124438h("ServerScreenNewActivity", "onDestroy()");
    }

    @Override // com.toofifi.mobile.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() throws IOException {
        super.onPause();
        C30685a.m124438h("ServerScreenNewActivity", "onPause()");
        DialogManager.m123623k();
        if (this.f117100B1 && !C40428h.f147614z) {
            C40428h.f147574U = 0;
            C30685a.m124438h("ServerScreenNewActivity", "activity onPause, call stopSelf");
            m124358k6(true);
        }
        C40428h.f147614z = false;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i11, @NonNull String[] strArr, @NonNull int[] iArr) throws IOException {
        super.onRequestPermissionsResult(i11, strArr, iArr);
        C30685a.m124434d("mRequestCode=" + i11 + ", permissions=" + strArr + ", grantResults=" + iArr);
        if (i11 != 1) {
            return;
        }
        if (iArr.length > 0 && iArr[0] == 0) {
            C30685a.m124438h("获得权限，继续对应的操作", new Object[0]);
            m124349X5();
        } else {
            C30685a.m124438h("未能获得权限，取消该操作但不要让应用退出", new Object[0]);
            m123580h5(InterfaceC40426f.f147486a0);
        }
    }

    @Override // android.app.Activity
    public void onRestart() throws IOException {
        super.onRestart();
        C30685a.m124438h("ServerScreenNewActivity", "onRestart()");
    }

    @Override // com.toofifi.mobile.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() throws IOException {
        super.onStart();
        C30685a.m124438h("ServerScreenNewActivity", "onStart()");
    }

    @Override // com.toofifi.mobile.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() throws IOException {
        super.onStop();
        C30685a.m124438h("ServerScreenNewActivity", "onStop()");
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onUserLeaveHint() throws IOException {
        super.onUserLeaveHint();
        C30685a.m124438h("ServerScreenNewActivity", "onUserLeaveHint()");
    }
}
