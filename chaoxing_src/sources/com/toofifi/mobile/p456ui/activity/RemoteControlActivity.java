package com.toofifi.mobile.p456ui.activity;

import a30.ApplicationC0064a;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.os.Vibrator;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ArrayAdapter;
import android.widget.GridView;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.toofifi.mobile.C30454R;
import com.toofifi.mobile.base.BaseActivity;
import com.toofifi.mobile.base.C30496d;
import com.toofifi.mobile.bean.AppDataInfo;
import com.toofifi.mobile.bean.DeviceInfo;
import com.toofifi.mobile.utils.C30685a;
import com.toofifi.mobile.utils.C30686b;
import com.toofifi.mobile.utils.C30688d;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import u20.C40428h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RemoteControlActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: j1 */
    public static ArrayList<AppDataInfo> f117025j1;

    /* renamed from: A */
    public ImageButton f117026A;

    /* renamed from: B */
    public ImageButton f117027B;

    /* renamed from: C */
    public ImageButton f117028C;

    /* renamed from: D */
    public TextView f117030D;

    /* renamed from: E */
    public TextView f117031E;

    /* renamed from: F */
    public TextView f117032F;

    /* renamed from: G */
    public TextView f117033G;

    /* renamed from: I */
    public TextView f117035I;

    /* renamed from: J */
    public TextView f117036J;

    /* renamed from: K */
    public TextView f117037K;

    /* renamed from: L */
    public TextView f117038L;

    /* renamed from: M */
    public List<View> f117039M;

    /* renamed from: N */
    public ViewFlipper f117040N;

    /* renamed from: O */
    public LinearLayout f117041O;

    /* renamed from: P */
    public RelativeLayout f117042P;

    /* renamed from: P0 */
    public Vibrator f117043P0;

    /* renamed from: Q */
    public RelativeLayout f117044Q;

    /* renamed from: R */
    public ViewGroup f117045R;

    /* renamed from: S */
    public GridView f117046S;

    /* renamed from: T */
    public C30625a f117047T;

    /* renamed from: c1 */
    public float f117064c1;

    /* renamed from: d1 */
    public float f117065d1;

    /* renamed from: e1 */
    public PopupWindow f117066e1;

    /* renamed from: f1 */
    public GridView f117067f1;

    /* renamed from: g1 */
    public ViewGroup f117068g1;

    /* renamed from: i1 */
    public C30626b f117070i1;

    /* renamed from: p */
    public LinearLayout f117072p;

    /* renamed from: q */
    public ImageButton f117073q;

    /* renamed from: r */
    public ImageButton f117074r;

    /* renamed from: s */
    public ImageButton f117075s;

    /* renamed from: t */
    public ImageButton f117076t;

    /* renamed from: u */
    public ImageButton f117077u;

    /* renamed from: v */
    public ProgressBar f117078v;

    /* renamed from: w */
    public TextView f117079w;

    /* renamed from: x */
    public TextView f117080x;

    /* renamed from: y */
    public ImageButton f117081y;

    /* renamed from: z */
    public ImageButton f117082z;

    /* renamed from: o */
    public String f117071o = "RemoteControlActivity";

    /* renamed from: H */
    public int f117034H = 0;

    /* renamed from: U */
    public int f117048U = 10;

    /* renamed from: V */
    public int f117049V = 0;

    /* renamed from: W */
    public int f117051W = 1920;

    /* renamed from: X */
    public int f117053X = 1280;

    /* renamed from: Y */
    public int f117055Y = 720;

    /* renamed from: Z */
    public int f117057Z = 1280;

    /* renamed from: a0 */
    public int f117059a0 = 720;

    /* renamed from: b0 */
    public int f117061b0 = 1280;

    /* renamed from: c0 */
    public int f117063c0 = 2;

    /* renamed from: C0 */
    public boolean f117029C0 = false;

    /* renamed from: V0 */
    public float f117050V0 = 0.0f;

    /* renamed from: W0 */
    public float f117052W0 = 0.0f;

    /* renamed from: X0 */
    public long f117054X0 = 0;

    /* renamed from: Y0 */
    public byte[] f117056Y0 = new byte[72];

    /* renamed from: Z0 */
    public Lock f117058Z0 = new ReentrantLock();

    /* renamed from: a1 */
    public long f117060a1 = 0;

    /* renamed from: b1 */
    public boolean f117062b1 = false;

    /* renamed from: h1 */
    public Handler f117069h1 = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.ui.activity.RemoteControlActivity$a */
    public class C30625a extends ArrayAdapter<AppDataInfo> {

        /* renamed from: a */
        public Context f117083a;

        public C30625a(@NonNull Context context) {
            super(context, 0);
            this.f117083a = context;
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        @NonNull
        public View getView(int i11, @Nullable View view, @NonNull ViewGroup viewGroup) {
            C30628d c30628d;
            if (view == null) {
                view = ((LayoutInflater) this.f117083a.getSystemService("layout_inflater")).inflate(C30454R.layout.item_app_grid, (ViewGroup) null);
                c30628d = new C30628d(RemoteControlActivity.this);
                c30628d.f117094b = (ImageView) view.findViewById(C30454R.id.app_icon);
                c30628d.f117093a = (TextView) view.findViewById(C30454R.id.app_name);
                view.setTag(c30628d);
            } else {
                c30628d = (C30628d) view.getTag();
            }
            c30628d.f117094b.setImageBitmap(NBSBitmapFactoryInstrumentation.decodeByteArray(getItem(i11).iconBytes, 0, getItem(i11).iconBytes.length));
            c30628d.f117093a.setText(getItem(i11).appName);
            return view;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.ui.activity.RemoteControlActivity$b */
    public class C30626b extends Thread {

        /* renamed from: a */
        Socket f117088a = null;

        /* renamed from: a */
        InputStream f117087a = null;

        /* renamed from: a */
        int f117085a = 0;

        public C30626b() {
        }

        /* renamed from: a */
        public void m124313a(byte[] bArr) {
            ArrayList unused = RemoteControlActivity.f117025j1 = new ArrayList();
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
                RemoteControlActivity.f117025j1.add(appDataInfo);
            }
            RemoteControlActivity.this.f117069h1.sendEmptyMessageAtTime(200, 0L);
            Thread.interrupted();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws IOException {
            try {
                Socket socket = new Socket(C40428h.f147602n, 10013);
                this.f117088a = socket;
                this.f117087a = socket.getInputStream();
            } catch (IOException e11) {
                e11.printStackTrace();
            }
            this.f117085a++;
            Log.d(RemoteControlActivity.this.f117071o, "start  get apps ,  count = " + this.f117085a);
            byte[] bArr = new byte[1024];
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            while (true) {
                try {
                    int i11 = this.f117087a.read(bArr);
                    if (i11 == -1) {
                        Log.d(RemoteControlActivity.this.f117071o, "read finish ---- ");
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        Log.d(RemoteControlActivity.this.f117071o, "get apps , length = " + byteArray.length);
                        m124313a(byteArray);
                        this.f117087a.close();
                        return;
                    }
                    byteArrayOutputStream.write(bArr, 0, i11);
                } catch (Exception e12) {
                    e12.printStackTrace();
                    Log.d(RemoteControlActivity.this.f117071o, "get apps , ERROR!!!= ");
                    RemoteControlActivity.this.f117069h1.sendEmptyMessageAtTime(300, 0L);
                    return;
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.ui.activity.RemoteControlActivity$c */
    public class AnimationAnimationListenerC30627c implements Animation.AnimationListener {

        /* renamed from: a */
        public final ImageView f117089a;

        /* renamed from: b */
        public ViewGroup f117090b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.toofifi.mobile.ui.activity.RemoteControlActivity$c$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    AnimationAnimationListenerC30627c.this.f117090b.removeView(AnimationAnimationListenerC30627c.this.f117089a);
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public AnimationAnimationListenerC30627c(ViewGroup viewGroup, ImageView imageView) {
            this.f117089a = imageView;
            this.f117090b = viewGroup;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.f117089a.setVisibility(8);
            this.f117089a.clearAnimation();
            RemoteControlActivity.this.f117069h1.post(new a());
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* renamed from: V5 */
    private void m124303V5(int i11) {
        for (int i12 = 0; i12 < this.f117039M.size(); i12++) {
            View view = this.f117039M.get(i12);
            if (i12 == i11) {
                view.setActivated(true);
            } else {
                view.setActivated(false);
            }
        }
    }

    /* renamed from: Z5 */
    private void m124307Z5(int i11) {
        if (i11 == 0) {
            this.f117063c0 = 2;
        } else if (i11 == 1) {
            this.f117063c0 = 0;
        }
        if (this.f117040N.getDisplayedChild() == i11) {
            return;
        }
        this.f117040N.setDisplayedChild(i11);
        m124303V5(i11);
        if (i11 != 2) {
            if (i11 != 3) {
                return;
            }
            ApplicationC0064a.m247b().f216a.m123789g0(C40428h.f147602n);
            return;
        }
        if (this.f117041O == null) {
            LinearLayout linearLayout = (LinearLayout) findViewById(C30454R.id.key_pad);
            this.f117041O = linearLayout;
            LinearLayout linearLayout2 = (LinearLayout) linearLayout.findViewById(C30454R.id.layout_key_pad);
            this.f117081y = (ImageButton) this.f117041O.findViewById(C30454R.id.keycode_dpad_left);
            this.f117082z = (ImageButton) this.f117041O.findViewById(C30454R.id.keycode_dpad_right);
            this.f117026A = (ImageButton) this.f117041O.findViewById(C30454R.id.keycode_dpad_up);
            this.f117027B = (ImageButton) this.f117041O.findViewById(C30454R.id.keycode_dpad_down);
            this.f117028C = (ImageButton) this.f117041O.findViewById(C30454R.id.keycode_dpad_center);
            this.f117030D = (TextView) this.f117041O.findViewById(C30454R.id.keycode_dpad_custom1);
            this.f117031E = (TextView) this.f117041O.findViewById(C30454R.id.keycode_dpad_custom2);
            this.f117032F = (TextView) this.f117041O.findViewById(C30454R.id.keycode_dpad_page_up);
            this.f117033G = (TextView) this.f117041O.findViewById(C30454R.id.keycode_dpad_page_down);
            this.f117081y.setOnClickListener(this);
            this.f117082z.setOnClickListener(this);
            this.f117026A.setOnClickListener(this);
            this.f117027B.setOnClickListener(this);
            this.f117028C.setOnClickListener(this);
            this.f117030D.setOnClickListener(this);
            this.f117031E.setOnClickListener(this);
            this.f117032F.setOnClickListener(this);
            this.f117033G.setOnClickListener(this);
            m124296K5();
            ViewOnLongClickListenerC30666t viewOnLongClickListenerC30666t = new ViewOnLongClickListenerC30666t(this);
            this.f117030D.setOnLongClickListener(viewOnLongClickListenerC30666t);
            this.f117031E.setOnLongClickListener(viewOnLongClickListenerC30666t);
            ViewGroup.LayoutParams layoutParams = linearLayout2.getLayoutParams();
            int i12 = this.f117055Y - 40;
            layoutParams.width = i12;
            layoutParams.height = i12;
            linearLayout2.setLayoutParams(layoutParams);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.ui.activity.RemoteControlActivity$d */
    public class C30628d {

        /* renamed from: a */
        public TextView f117093a;

        /* renamed from: b */
        public ImageView f117094b;

        public C30628d(RemoteControlActivity remoteControlActivity) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K5 */
    public void m124296K5() {
        AppDataInfo appDataInfoM124312G5;
        AppDataInfo appDataInfoM124312G52;
        String str = (String) C30686b.m124455d("custom_btn1", "");
        String str2 = (String) C30686b.m124455d("custom_btn2", "");
        if (TextUtils.isEmpty(str) || (appDataInfoM124312G52 = m124312G5(str)) == null) {
            this.f117030D.setText("");
            this.f117030D.setTag(null);
        } else {
            this.f117030D.setText(appDataInfoM124312G52.appName);
            this.f117030D.setTag(appDataInfoM124312G52);
        }
        if (TextUtils.isEmpty(str2) || (appDataInfoM124312G5 = m124312G5(str2)) == null) {
            this.f117031E.setText("");
            this.f117031E.setTag(null);
        } else {
            this.f117031E.setText(appDataInfoM124312G5.appName);
            this.f117031E.setTag(appDataInfoM124312G5);
        }
    }

    /* renamed from: O5 */
    public static void m124298O5(RemoteControlActivity remoteControlActivity) {
        if (remoteControlActivity.f117066e1 == null) {
            View viewInflate = View.inflate(remoteControlActivity, C30454R.layout.layout_select_app, null);
            remoteControlActivity.f117067f1 = (GridView) viewInflate.findViewById(C30454R.id.app_grid);
            remoteControlActivity.f117068g1 = (ViewGroup) viewInflate.findViewById(C30454R.id.layout_waiting);
            viewInflate.findViewById(C30454R.id.btn_exit).setOnClickListener(new ViewOnClickListenerC30667u(remoteControlActivity));
            viewInflate.findViewById(C30454R.id.btn_reset).setOnClickListener(new ViewOnClickListenerC30668v(remoteControlActivity));
            PopupWindow popupWindow = new PopupWindow(viewInflate, remoteControlActivity.f117055Y - 40, remoteControlActivity.f117057Z - 180, false);
            remoteControlActivity.f117066e1 = popupWindow;
            popupWindow.setOutsideTouchable(true);
            remoteControlActivity.f117066e1.setTouchable(true);
        }
        remoteControlActivity.f117066e1.showAtLocation(remoteControlActivity.f117072p, 51, 20, 90);
        remoteControlActivity.f117068g1.setVisibility(0);
        C30626b c30626b = remoteControlActivity.f117070i1;
        if (c30626b == null || !c30626b.isAlive()) {
            C30626b c30626b2 = remoteControlActivity.new C30626b();
            remoteControlActivity.f117070i1 = c30626b2;
            c30626b2.start();
        }
    }

    /* renamed from: G5 */
    public final AppDataInfo m124312G5(String str) {
        AppDataInfo appDataInfo = new AppDataInfo();
        String[] strArrSplit = str.split("\\|");
        if (strArrSplit.length < 2) {
            return null;
        }
        appDataInfo.appName = strArrSplit[0];
        appDataInfo.pkgName = strArrSplit[1];
        return appDataInfo;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        PopupWindow popupWindow = this.f117066e1;
        if (popupWindow == null || !popupWindow.isShowing()) {
            super.onBackPressed();
        } else {
            this.f117066e1.dismiss();
        }
    }

    /* renamed from: L5 */
    private void m124297L5(int i11) {
        ApplicationC0064a.m247b().f216a.m123750H(C40428h.f147602n, i11, 0, 0);
        C40428h.m164330o();
    }

    /* renamed from: P5 */
    public static void m124299P5(RemoteControlActivity remoteControlActivity, MotionEvent motionEvent) throws Resources.NotFoundException {
        int i11;
        remoteControlActivity.getClass();
        if (motionEvent.getAction() == 0) {
            remoteControlActivity.f117050V0 = motionEvent.getY();
        }
        if (motionEvent.getY() < remoteControlActivity.f117050V0) {
            i11 = -1;
        } else {
            i11 = 1;
        }
        int width = remoteControlActivity.f117042P.getWidth();
        int height = remoteControlActivity.f117042P.getHeight();
        remoteControlActivity.f117042P.getLocationOnScreen(new int[2]);
        float f11 = remoteControlActivity.f117050V0;
        if (i11 > 0) {
            if (f11 <= motionEvent.getY()) {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(width, -2);
                int i12 = (((int) (f11 + 5.0f)) / 10) * 10;
                layoutParams.topMargin = i12;
                if (i12 < height - 10) {
                    ImageView imageView = new ImageView(remoteControlActivity);
                    imageView.setImageResource(C30454R.drawable.image_border_portrait_pressed);
                    imageView.setLayoutParams(layoutParams);
                    remoteControlActivity.f117042P.addView(imageView);
                    Animation animationLoadAnimation = AnimationUtils.loadAnimation(remoteControlActivity, C30454R.anim.alpha_out);
                    imageView.startAnimation(animationLoadAnimation);
                    animationLoadAnimation.setAnimationListener(remoteControlActivity.new AnimationAnimationListenerC30627c(remoteControlActivity.f117042P, imageView));
                    f11 += i11 * 10;
                } else {
                    return;
                }
            } else {
                return;
            }
        }
        motionEvent.getY();
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(width, -2);
        int i13 = (((int) (f11 + 5.0f)) / 10) * 10;
        layoutParams2.topMargin = i13;
        if (i13 < height - 10) {
            ImageView imageView2 = new ImageView(remoteControlActivity);
            imageView2.setImageResource(C30454R.drawable.image_border_portrait_pressed);
            imageView2.setLayoutParams(layoutParams2);
            remoteControlActivity.f117042P.addView(imageView2);
            Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(remoteControlActivity, C30454R.anim.alpha_out);
            imageView2.startAnimation(animationLoadAnimation2);
            animationLoadAnimation2.setAnimationListener(remoteControlActivity.new AnimationAnimationListenerC30627c(remoteControlActivity.f117042P, imageView2));
            remoteControlActivity.f117050V0 = motionEvent.getY();
        }
    }

    /* renamed from: X5 */
    public static void m124305X5(RemoteControlActivity remoteControlActivity, MotionEvent motionEvent) throws IOException {
        remoteControlActivity.getClass();
        int action = motionEvent.getAction();
        int actionMasked = motionEvent.getActionMasked();
        int pointerCount = motionEvent.getPointerCount();
        if (action == 2) {
            remoteControlActivity.f117062b1 = false;
            if (SystemClock.uptimeMillis() - remoteControlActivity.f117054X0 > 40) {
                remoteControlActivity.f117054X0 = SystemClock.uptimeMillis();
            } else {
                return;
            }
        } else if (action == 0) {
            remoteControlActivity.f117060a1 = SystemClock.uptimeMillis();
            remoteControlActivity.f117064c1 = motionEvent.getX(0);
            remoteControlActivity.f117065d1 = motionEvent.getY(0);
            remoteControlActivity.f117062b1 = false;
        } else if (action == 1 && remoteControlActivity.f117063c0 == 2 && SystemClock.uptimeMillis() - remoteControlActivity.f117060a1 <= 400 && Math.abs(motionEvent.getX(0) - remoteControlActivity.f117064c1) < 10.0f && Math.abs(motionEvent.getY(0) - remoteControlActivity.f117065d1) < 10.0f) {
            remoteControlActivity.f117062b1 = true;
        }
        remoteControlActivity.f117058Z0.lock();
        if (remoteControlActivity.f117063c0 == 2) {
            byte[] bArr = remoteControlActivity.f117056Y0;
            bArr[0] = 1;
            if (remoteControlActivity.f117062b1) {
                bArr[61] = 0;
                C30685a.m124438h(remoteControlActivity.f117071o, "procTouchEvent()  mouse click!!! ");
            } else {
                bArr[61] = (byte) pointerCount;
            }
        } else {
            byte[] bArr2 = remoteControlActivity.f117056Y0;
            bArr2[0] = 2;
            bArr2[61] = (byte) pointerCount;
        }
        remoteControlActivity.f117056Y0[62] = (byte) remoteControlActivity.f117063c0;
        byte[] bArrM124467f = C30688d.m124467f(action);
        System.arraycopy(bArrM124467f, 0, remoteControlActivity.f117056Y0, 63, 4);
        System.arraycopy(bArrM124467f, 0, remoteControlActivity.f117056Y0, 67, 4);
        remoteControlActivity.f117056Y0[71] = (byte) remoteControlActivity.f117063c0;
        for (int i11 = 0; i11 <= pointerCount - 1 && i11 < 10; i11++) {
            byte[] bArr3 = remoteControlActivity.f117056Y0;
            int i12 = i11 * 6;
            bArr3[i12 + 1] = (byte) actionMasked;
            bArr3[i12 + 2] = (byte) i11;
            int x11 = (int) motionEvent.getX(i11);
            int y11 = (int) motionEvent.getY(i11);
            int i13 = (remoteControlActivity.f117051W * x11) / remoteControlActivity.f117059a0;
            int i14 = remoteControlActivity.f117063c0;
            if (i14 == 2) {
                byte[] bArr4 = remoteControlActivity.f117056Y0;
                bArr4[i12 + 3] = (byte) (x11 & 255);
                bArr4[i12 + 4] = (byte) ((x11 >> 8) & 255);
            } else {
                byte[] bArr5 = remoteControlActivity.f117056Y0;
                bArr5[i12 + 3] = (byte) (i13 & 255);
                bArr5[i12 + 4] = (byte) ((i13 >> 8) & 255);
            }
            int i15 = (remoteControlActivity.f117053X * y11) / remoteControlActivity.f117061b0;
            if (i14 == 2) {
                byte[] bArr6 = remoteControlActivity.f117056Y0;
                bArr6[i12 + 5] = (byte) (y11 & 255);
                bArr6[i12 + 6] = (byte) ((y11 >> 8) & 255);
            } else {
                byte[] bArr7 = remoteControlActivity.f117056Y0;
                bArr7[i12 + 5] = (byte) (i15 & 255);
                bArr7[i12 + 6] = (byte) ((i15 >> 8) & 255);
            }
        }
        ApplicationC0064a.m247b().f216a.m123757L(C40428h.f147602n, remoteControlActivity.f117056Y0);
        remoteControlActivity.f117058Z0.unlock();
    }

    /* renamed from: a6 */
    public static void m124308a6(RemoteControlActivity remoteControlActivity) {
        remoteControlActivity.getClass();
        DeviceInfo deviceInfoM164321f = C40428h.m164321f(C40428h.f147602n);
        if (deviceInfoM164321f != null) {
            if (C40428h.m164329n(deviceInfoM164321f)) {
                ApplicationC0064a.m247b().f216a.m123751H0(C40428h.f147602n, 0);
            } else if (deviceInfoM164321f.isUsePinCode == 1) {
                Log.e("pincode", "deviceInfo.isUsePinCode == 1,todo sendEmptyMessage(),What.DIALOG_INPUT_PINCODE=4105");
                C30496d.m123640d().m123646g(4105);
            }
        }
    }

    /* renamed from: b6 */
    public static void m124309b6(RemoteControlActivity remoteControlActivity, MotionEvent motionEvent) throws Resources.NotFoundException {
        int i11;
        remoteControlActivity.getClass();
        if (motionEvent.getAction() == 0) {
            remoteControlActivity.f117052W0 = motionEvent.getX();
        }
        float x11 = motionEvent.getX();
        float f11 = remoteControlActivity.f117052W0;
        if (x11 < f11) {
            i11 = -1;
        } else {
            i11 = 1;
        }
        remoteControlActivity.f117044Q.getLocationOnScreen(new int[2]);
        if (i11 > 0) {
            if (f11 <= motionEvent.getX()) {
                int width = remoteControlActivity.f117044Q.getWidth();
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, remoteControlActivity.f117044Q.getHeight());
                int i12 = (((int) (f11 + 5.0f)) / 10) * 10;
                layoutParams.leftMargin = i12;
                if (i12 < width) {
                    ImageView imageView = new ImageView(remoteControlActivity);
                    imageView.setImageResource(C30454R.drawable.image_border_landscape_pressed);
                    imageView.setLayoutParams(layoutParams);
                    remoteControlActivity.f117044Q.addView(imageView);
                    Animation animationLoadAnimation = AnimationUtils.loadAnimation(remoteControlActivity, C30454R.anim.alpha_out);
                    animationLoadAnimation.setAnimationListener(remoteControlActivity.new AnimationAnimationListenerC30627c(remoteControlActivity.f117044Q, imageView));
                    imageView.startAnimation(animationLoadAnimation);
                    f11 += i11 * 10;
                } else {
                    return;
                }
            } else {
                return;
            }
        }
        motionEvent.getX();
        int width2 = remoteControlActivity.f117044Q.getWidth();
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, remoteControlActivity.f117044Q.getHeight());
        int i13 = (((int) (f11 + 5.0f)) / 10) * 10;
        layoutParams2.leftMargin = i13;
        if (i13 < width2) {
            ImageView imageView2 = new ImageView(remoteControlActivity);
            imageView2.setImageResource(C30454R.drawable.image_border_landscape_pressed);
            imageView2.setLayoutParams(layoutParams2);
            remoteControlActivity.f117044Q.addView(imageView2);
            Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(remoteControlActivity, C30454R.anim.alpha_out);
            animationLoadAnimation2.setAnimationListener(remoteControlActivity.new AnimationAnimationListenerC30627c(remoteControlActivity.f117044Q, imageView2));
            imageView2.startAnimation(animationLoadAnimation2);
            remoteControlActivity.f117052W0 = motionEvent.getX();
        }
    }

    @Override // com.toofifi.mobile.base.BaseActivity
    /* renamed from: a5 */
    public void mo123575a5(Message message, int i11) throws IOException {
        PopupWindow popupWindow;
        super.mo123575a5(message, i11);
        if (i11 != 200) {
            if (i11 != 300) {
                if (i11 != 4223) {
                    if (i11 != 4248) {
                        if (i11 != 4256) {
                            if (i11 != 4210) {
                                if (i11 != 4211) {
                                    if (i11 != 4218) {
                                        if (i11 != 4219) {
                                            if (i11 != 4229) {
                                                if (i11 == 4230) {
                                                    m123592y5(getString(C30454R.string.masterpapa_playing));
                                                    finish();
                                                    return;
                                                }
                                                return;
                                            }
                                            m123592y5(getString(C30454R.string.lockmode_playing));
                                            finish();
                                            return;
                                        }
                                        Bundle data = message.getData();
                                        if (data == null) {
                                            m123591x5(C30454R.string.data_abnormal);
                                            finish();
                                            return;
                                        }
                                        this.f117048U = data.getInt("max_vol_value", 10);
                                        this.f117049V = data.getInt("cur_vol_value", 0);
                                        this.f117051W = data.getInt("screen_width", 0);
                                        this.f117053X = data.getInt("screen_height", 0);
                                        C30685a.m124438h(this.f117071o, "server_screen_width = " + this.f117051W + " , server_screen_height = " + this.f117053X);
                                        int i12 = this.f117048U;
                                        if (i12 == 0) {
                                            m123591x5(C30454R.string.data_abnormal);
                                            finish();
                                            return;
                                        } else {
                                            this.f117078v.setMax(i12);
                                            this.f117078v.setProgress(this.f117049V);
                                            return;
                                        }
                                    }
                                    C30626b c30626b = this.f117070i1;
                                    if (c30626b == null || !c30626b.isAlive()) {
                                        C30626b c30626b2 = new C30626b();
                                        this.f117070i1 = c30626b2;
                                        c30626b2.start();
                                        return;
                                    }
                                    return;
                                }
                                Log.e(this.f117071o, "handleMessage PIN_CODE_INPUT_ERROR , ready to finish");
                                m123591x5(C30454R.string.pincode_input_error);
                                finish();
                                return;
                            }
                            Log.e(this.f117071o, "handleMessage PIN_CODE_INPUT_OK , isInFront = " + this.f116034f);
                            if (this.f116034f) {
                                ApplicationC0064a.m247b().f216a.m123751H0(C40428h.f147602n, 0);
                                return;
                            }
                            return;
                        }
                        m123571T4();
                        m123592y5(message.obj + "");
                        finish();
                        return;
                    }
                    C30685a.m124438h(this.f117071o, "have no permission to use this REMOTE_CONTROL function!");
                    finish();
                    return;
                }
                Log.e(this.f117071o, "handleMessage PIN_CODE_INPUT_CANCEL , ready to finish");
                finish();
                return;
            }
            m123591x5(C30454R.string.get_app_failed);
            return;
        }
        this.f117045R.setVisibility(8);
        ArrayList<AppDataInfo> arrayList = f117025j1;
        if (arrayList != null && arrayList.size() > 0) {
            if (this.f117047T == null) {
                this.f117047T = new C30625a(this);
            }
            this.f117047T.clear();
            this.f117047T.addAll(f117025j1);
            this.f117046S.setAdapter((ListAdapter) this.f117047T);
        }
        PopupWindow popupWindow2 = this.f117066e1;
        if (popupWindow2 != null && popupWindow2.isShowing() && (popupWindow = this.f117066e1) != null && popupWindow.isShowing()) {
            this.f117068g1.setVisibility(8);
            ArrayList<AppDataInfo> arrayList2 = f117025j1;
            if (arrayList2 != null && arrayList2.size() > 0) {
                if (this.f117047T == null) {
                    this.f117047T = new C30625a(this);
                }
                this.f117047T.clear();
                this.f117047T.addAll(f117025j1);
                this.f117067f1.setAdapter((ListAdapter) this.f117047T);
                this.f117067f1.setOnItemClickListener(new C30669w(this));
            }
        }
    }

    @Override // com.toofifi.mobile.base.BaseActivity
    /* renamed from: b5 */
    public void mo123576b5() {
        this.f117069h1 = m123573W4();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i11;
        NBSActionInstrumentation.onClickEventEnter(view);
        int id2 = view.getId();
        if (this.f117029C0) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        this.f117043P0.vibrate(100L);
        if (id2 == C30454R.id.btn_close) {
            finish();
        } else if (id2 == C30454R.id.btn_key_home) {
            m124297L5(1);
        } else if (id2 == C30454R.id.btn_key_back) {
            m124297L5(2);
        } else if (id2 != C30454R.id.btn_keyboard) {
            if (id2 == C30454R.id.btn_sensitivity) {
                i11 = 8;
            } else if (id2 == C30454R.id.btn_mouse_mode) {
                m124307Z5(0);
            } else if (id2 == C30454R.id.btn_touch_mode) {
                m124307Z5(1);
            } else if (id2 == C30454R.id.btn_key_mode) {
                m124307Z5(2);
            } else if (id2 == C30454R.id.btn_get_apps) {
                m124307Z5(3);
            } else {
                if (id2 == C30454R.id.btn_vol_down) {
                    m124297L5(16);
                    int i12 = this.f117049V - 1;
                    this.f117049V = i12;
                    if (i12 <= 0) {
                        this.f117049V = 0;
                    }
                } else if (id2 == C30454R.id.btn_vol_up) {
                    m124297L5(15);
                    int i13 = this.f117049V + 1;
                    this.f117049V = i13;
                    int i14 = this.f117048U;
                    if (i13 >= i14) {
                        this.f117049V = i14;
                    }
                } else if (id2 == C30454R.id.keycode_dpad_left) {
                    i11 = 10;
                } else if (id2 == C30454R.id.keycode_dpad_right) {
                    i11 = 11;
                } else if (id2 == C30454R.id.keycode_dpad_up) {
                    i11 = 12;
                } else if (id2 == C30454R.id.keycode_dpad_down) {
                    i11 = 13;
                } else if (id2 == C30454R.id.keycode_dpad_center) {
                    i11 = 14;
                } else if (id2 != C30454R.id.keycode_dpad_custom1 && id2 != C30454R.id.keycode_dpad_custom2) {
                    if (id2 == C30454R.id.keycode_dpad_page_down) {
                        i11 = 18;
                    } else if (id2 == C30454R.id.keycode_dpad_page_up) {
                        i11 = 17;
                    }
                } else {
                    AppDataInfo appDataInfo = (AppDataInfo) view.getTag();
                    if (appDataInfo != null && !TextUtils.isEmpty(appDataInfo.pkgName)) {
                        ApplicationC0064a.m247b().f216a.m123765P0(C40428h.f147602n, appDataInfo.pkgName);
                    }
                }
                this.f117078v.setProgress(this.f117049V);
            }
            m124297L5(i11);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.toofifi.mobile.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws IOException {
        super.onCreate(bundle);
        setContentView(C30454R.layout.activity_remote);
        WindowManager windowManager = (WindowManager) getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        this.f117055Y = displayMetrics.widthPixels;
        this.f117057Z = displayMetrics.heightPixels;
        C30685a.m124438h(this.f117071o, "screenWidth = " + this.f117055Y + " , screenHeight = " + this.f117057Z);
        this.f117059a0 = this.f117055Y;
        this.f117061b0 = (int) ((((float) this.f117057Z) * 2.0f) / 3.0f);
        this.f117043P0 = (Vibrator) getSystemService("vibrator");
        this.f117072p = (LinearLayout) findViewById(C30454R.id.root_view);
        ProgressBar progressBar = (ProgressBar) findViewById(C30454R.id.progressbar_vol);
        this.f117078v = progressBar;
        progressBar.setMax(this.f117048U);
        this.f117078v.setProgress(this.f117049V);
        this.f117077u = (ImageButton) findViewById(C30454R.id.btn_close);
        this.f117079w = (TextView) findViewById(C30454R.id.btn_vol_down);
        this.f117080x = (TextView) findViewById(C30454R.id.btn_vol_up);
        this.f117073q = (ImageButton) findViewById(C30454R.id.btn_key_home);
        this.f117074r = (ImageButton) findViewById(C30454R.id.btn_key_back);
        this.f117075s = (ImageButton) findViewById(C30454R.id.btn_keyboard);
        this.f117076t = (ImageButton) findViewById(C30454R.id.btn_sensitivity);
        this.f117035I = (TextView) findViewById(C30454R.id.btn_mouse_mode);
        this.f117036J = (TextView) findViewById(C30454R.id.btn_touch_mode);
        this.f117037K = (TextView) findViewById(C30454R.id.btn_key_mode);
        this.f117038L = (TextView) findViewById(C30454R.id.btn_get_apps);
        this.f117040N = (ViewFlipper) findViewById(C30454R.id.view_flipper);
        this.f117042P = (RelativeLayout) findViewById(C30454R.id.right_panel);
        this.f117044Q = (RelativeLayout) findViewById(C30454R.id.bottom_panel);
        this.f117045R = (ViewGroup) findViewById(C30454R.id.layout_waiting);
        this.f117046S = (GridView) findViewById(C30454R.id.app_grid);
        ArrayList arrayList = new ArrayList();
        this.f117039M = arrayList;
        arrayList.add(this.f117035I);
        this.f117039M.add(this.f117036J);
        this.f117039M.add(this.f117037K);
        this.f117039M.add(this.f117038L);
        this.f117077u.setOnClickListener(this);
        this.f117035I.setOnClickListener(this);
        this.f117036J.setOnClickListener(this);
        this.f117037K.setOnClickListener(this);
        this.f117038L.setOnClickListener(this);
        this.f117073q.setOnClickListener(this);
        this.f117074r.setOnClickListener(this);
        this.f117075s.setOnClickListener(this);
        this.f117076t.setOnClickListener(this);
        this.f117079w.setOnClickListener(this);
        this.f117080x.setOnClickListener(this);
        this.f117038L.setOnClickListener(this);
        this.f117046S.setOnItemClickListener(new C30662p(this));
        this.f117040N.setDisplayedChild(0);
        m124303V5(0);
        this.f117042P.setOnTouchListener(new ViewOnTouchListenerC30663q(this));
        this.f117044Q.setOnTouchListener(new ViewOnTouchListenerC30664r(this));
        this.f117069h1.postDelayed(new RunnableC30665s(this), 300L);
    }

    @Override // com.toofifi.mobile.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.toofifi.mobile.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() throws IOException {
        super.onPause();
        C30626b c30626b = this.f117070i1;
        if (c30626b != null) {
            c30626b.interrupt();
            this.f117070i1 = null;
        }
    }

    @Override // com.toofifi.mobile.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // com.toofifi.mobile.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z11) {
        super.onWindowFocusChanged(z11);
    }
}
