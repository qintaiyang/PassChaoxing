package com.toofifi.mobile.component.photo;

import a30.ApplicationC0064a;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import androidx.viewpager.widget.ViewPager;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.nostra13.universalimageloader.core.DisplayImageOptions;
import com.nostra13.universalimageloader.core.ImageLoader;
import com.nostra13.universalimageloader.core.ImageLoaderConfiguration;
import com.nostra13.universalimageloader.core.assist.FailReason;
import com.nostra13.universalimageloader.core.listener.ImageLoadingListener;
import com.toofifi.mobile.C30454R;
import com.toofifi.mobile.base.BaseActivity;
import com.toofifi.mobile.component.net.C30539l;
import com.toofifi.mobile.component.net.UdpService;
import com.toofifi.mobile.component.photo.TouchImageView;
import com.toofifi.mobile.utils.C30685a;
import java.io.IOException;
import u20.C40421a;
import u20.C40423c;
import u20.C40425e;
import u20.C40428h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PagerActivity extends BaseActivity implements TouchImageView.InterfaceC30550f {

    /* renamed from: A */
    public static final String f116334A = "PagerActivity";

    /* renamed from: o */
    public String f116335o;

    /* renamed from: q */
    public TouchImageView f116337q;

    /* renamed from: s */
    public ImageView f116339s;

    /* renamed from: t */
    public ImageView f116340t;

    /* renamed from: p */
    public int f116336p = 0;

    /* renamed from: r */
    public ViewPager f116338r = null;

    /* renamed from: u */
    public Bitmap f116341u = null;

    /* renamed from: v */
    public int f116342v = 0;

    /* renamed from: w */
    public int f116343w = 0;

    /* renamed from: x */
    public long f116344x = 0;

    /* renamed from: y */
    public int f116345y = 0;

    /* renamed from: z */
    public Handler f116346z = new HandlerC30543d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.component.photo.PagerActivity$a */
    public class ViewOnClickListenerC30540a implements View.OnClickListener {
        public ViewOnClickListenerC30540a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (PagerActivity.this.f116337q != null && PagerActivity.this.f116341u != null && PagerActivity.this.f116345y == 1) {
                PagerActivity.this.f116337q.m123911K();
                PagerActivity pagerActivity = PagerActivity.this;
                pagerActivity.f116342v -= 90;
                Matrix matrix = new Matrix();
                matrix.setRotate(PagerActivity.this.f116342v);
                PagerActivity.this.f116337q.setImageBitmap(Bitmap.createBitmap(PagerActivity.this.f116341u, 0, 0, PagerActivity.this.f116341u.getWidth(), PagerActivity.this.f116341u.getHeight(), matrix, true));
                if (PagerActivity.this.f116336p == 0) {
                    Log.e("photo_debug", "mBtnRotateLeft click, rotation=" + PagerActivity.this.f116342v);
                    ApplicationC0064a.m247b().f216a.m123791h0(C40428h.f147602n, PagerActivity.this.f116342v);
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.component.photo.PagerActivity$b */
    public class ViewOnClickListenerC30541b implements View.OnClickListener {
        public ViewOnClickListenerC30541b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (PagerActivity.this.f116337q != null && PagerActivity.this.f116341u != null && PagerActivity.this.f116345y == 1) {
                PagerActivity.this.f116337q.m123911K();
                PagerActivity.this.f116342v += 90;
                Matrix matrix = new Matrix();
                matrix.setRotate(PagerActivity.this.f116342v);
                PagerActivity.this.f116337q.setImageBitmap(Bitmap.createBitmap(PagerActivity.this.f116341u, 0, 0, PagerActivity.this.f116341u.getWidth(), PagerActivity.this.f116341u.getHeight(), matrix, true));
                if (PagerActivity.this.f116336p == 0) {
                    Log.e("photo_debug", "mBtnRotateRight click, rotation=" + PagerActivity.this.f116342v);
                    ApplicationC0064a.m247b().f216a.m123791h0(C40428h.f147602n, PagerActivity.this.f116342v);
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.component.photo.PagerActivity$c */
    public class ViewOnClickListenerC30542c implements View.OnClickListener {
        public ViewOnClickListenerC30542c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (PagerActivity.this.f116336p != 1) {
                PagerActivity.this.m123877U5();
            } else {
                PagerActivity.this.finish();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.component.photo.PagerActivity$d */
    public class HandlerC30543d extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC30543d() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) throws IOException {
            NBSRunnableInstrumentation.preRunMethod(this);
            super.handleMessage(message);
            if (message.what == 100) {
                Log.e(PagerActivity.f116334A, "case MSG_READY_TO_PLAY: msg.arg1=" + message.arg1);
                PagerActivity.m123873O5(PagerActivity.this, message.arg1);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.photo.PagerActivity$e */
    public class C30544e implements ViewPager.OnPageChangeListener {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.toofifi.mobile.component.photo.PagerActivity$e$a */
        public class a implements ImageLoadingListener {
            public a() {
            }

            @Override // com.nostra13.universalimageloader.core.listener.ImageLoadingListener
            public void onLoadingCancelled(String str, View view) {
                PagerActivity.this.f116341u = null;
            }

            @Override // com.nostra13.universalimageloader.core.listener.ImageLoadingListener
            public void onLoadingComplete(String str, View view, Bitmap bitmap) {
                PagerActivity.this.f116341u = bitmap;
            }

            @Override // com.nostra13.universalimageloader.core.listener.ImageLoadingListener
            public void onLoadingFailed(String str, View view, FailReason failReason) {
                PagerActivity.this.f116341u = null;
            }

            @Override // com.nostra13.universalimageloader.core.listener.ImageLoadingListener
            public void onLoadingStarted(String str, View view) {
                PagerActivity.this.f116341u = null;
            }
        }

        public C30544e() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i11) {
            StringBuilder sb2;
            if (i11 == 0) {
                PagerActivity.this.f116345y = 1;
                sb2 = new StringBuilder();
            } else {
                if (i11 != 1 && i11 != 2) {
                    return;
                }
                PagerActivity.this.f116345y = 0;
                sb2 = new StringBuilder();
            }
            sb2.append(" -- onPageScrollStateChanged -- arg0 = ");
            sb2.append(i11);
            Log.i("photo_debug", sb2.toString());
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i11, float f11, int i12) {
            if (f11 == 0.0f && i12 == 0) {
                Log.e("photo_debug", " -- onPageScrolled -- arg0 = " + i11 + " , prePosition = " + PagerActivity.this.f116343w);
                if (i11 != PagerActivity.this.f116343w) {
                    if (PagerActivity.this.f116337q != null && PagerActivity.this.f116341u != null) {
                        PagerActivity.this.f116337q.setImageBitmap(PagerActivity.this.f116341u);
                    }
                    PagerActivity.this.f116342v = 0;
                }
                Context applicationContext = PagerActivity.this.getApplicationContext();
                ImageLoader imageLoader = ImageLoader.getInstance();
                if (!imageLoader.isInited()) {
                    imageLoader.init(ImageLoaderConfiguration.createDefault(applicationContext));
                }
                imageLoader.loadImage(C40428h.f147604p.get(i11), new a());
                PagerActivity.this.f116343w = i11;
                if (PagerActivity.this.f116336p == 0) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - PagerActivity.this.f116344x;
                    Message messageObtain = Message.obtain();
                    messageObtain.what = 100;
                    messageObtain.arg1 = i11;
                    Log.e(PagerActivity.f116334A, "scrolled_play onPageScrolled() arg0=" + i11);
                    if (jCurrentTimeMillis < 200) {
                        PagerActivity.this.f116346z.removeMessages(100);
                        PagerActivity.this.f116346z.sendMessageDelayed(messageObtain, 200 - jCurrentTimeMillis);
                    } else {
                        PagerActivity.this.f116346z.removeMessages(100);
                        PagerActivity.this.f116346z.sendMessageDelayed(messageObtain, 0L);
                    }
                }
            }
        }

        public /* synthetic */ C30544e(PagerActivity pagerActivity, ViewOnClickListenerC30540a viewOnClickListenerC30540a) {
            this();
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i11) {
        }
    }

    /* renamed from: K5 */
    public void m123881K5() {
        if (this.f116337q == null || ApplicationC0064a.m247b().f216a == null) {
            return;
        }
        float currentZoom = this.f116337q.getCurrentZoom();
        float f11 = this.f116337q.getScrollPosition().x;
        float f12 = this.f116337q.getScrollPosition().y;
        if (this.f116336p == 0) {
            ApplicationC0064a.m247b().f216a.m123820w(f11, f12, currentZoom);
        }
    }

    @Override // com.toofifi.mobile.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        String str = f116334A;
        Log.e(str, "PagerActivity.onResume() enter.");
        super.onResume();
        synchronized (C40421a.m164298a()) {
            C30685a.m124438h(str, "PagerActivity.onResume() release PlayLockObject");
            C40421a.m164298a().m164299b(1);
            C40421a.m164298a().notify();
        }
        Log.e(str, "PagerActivity.onResume() exit.");
    }

    /* renamed from: H5 */
    public static ImageLoader m123869H5(Context context) {
        ImageLoader imageLoader = ImageLoader.getInstance();
        if (!imageLoader.isInited()) {
            imageLoader.init(ImageLoaderConfiguration.createDefault(context));
        }
        return imageLoader;
    }

    /* renamed from: O5 */
    public static void m123873O5(PagerActivity pagerActivity, int i11) throws IOException {
        pagerActivity.getClass();
        String str = C40428h.f147604p.get(i11);
        if (str.equals(pagerActivity.f116335o)) {
            Log.e(f116334A, "scrolled_play readyToPlay() return by (file_url=curPlayPath), file_url=" + str);
            return;
        }
        Log.e(f116334A, "scrolled_play readyToPlay() position=" + i11);
        pagerActivity.f116335o = str;
        pagerActivity.f116344x = System.currentTimeMillis();
        String strSubstring = str.substring(7);
        boolean zM123863e = C30539l.m123859a().m123863e(strSubstring);
        boolean z11 = false;
        if (!zM123863e) {
            C30685a.m124438h("serverStartedSuccess=" + zM123863e, new Object[0]);
            return;
        }
        C30685a.m124438h("serverStartedSuccess=" + zM123863e, new Object[0]);
        if (C40428h.m164331p() > 0) {
            UdpService udpService = ApplicationC0064a.m247b().f216a;
            String str2 = C40428h.f147602n;
            String strSubstring2 = strSubstring.substring(strSubstring.lastIndexOf(47) + 1);
            if (C40428h.f147604p.size() == 1) {
                z11 = true;
            }
            udpService.m123756K(str2, strSubstring2, z11);
            return;
        }
        pagerActivity.m123591x5(C30454R.string.device_unsearched);
    }

    /* renamed from: P5 */
    public static void m123874P5(PagerActivity pagerActivity, TouchImageView touchImageView) {
        pagerActivity.getClass();
        if (touchImageView != null) {
            touchImageView.m123911K();
            touchImageView.setEnableSuperMin(true);
            touchImageView.setOnTouchImageViewListener(pagerActivity);
            Log.e("photo_debug", "initImageView, rotation=" + pagerActivity.f116342v);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U5 */
    public void m123877U5() {
        ApplicationC0064a.m247b().f216a.m123777X0();
        finish();
    }

    @Override // com.toofifi.mobile.base.BaseActivity
    /* renamed from: a5 */
    public void mo123575a5(Message message, int i11) throws Resources.NotFoundException {
        int i12;
        Bitmap bitmap;
        Bitmap bitmap2;
        super.mo123575a5(message, i11);
        if (i11 != 4098) {
            if (i11 != 4108) {
                if (i11 != 4301) {
                    if (i11 != 4297) {
                        if (i11 == 4298) {
                            C30539l c30539lM123859a = C30539l.m123859a();
                            StringBuilder sb2 = new StringBuilder();
                            String str = f116334A;
                            sb2.append(str);
                            sb2.append(" case What.STOP_MOVIE");
                            c30539lM123859a.m123861c(sb2.toString());
                            finish();
                            synchronized (C40423c.m164300a()) {
                                C30685a.m124438h(str, str + " handleMessages() case What.STOP_MOVIE");
                                C40423c.m164300a().m164301b(1);
                                C40423c.m164300a().notify();
                            }
                            return;
                        }
                        return;
                    }
                    synchronized (C40421a.m164298a()) {
                        String str2 = f116334A;
                        C30685a.m124438h(str2, str2 + " handleMessages() case What.START_MOVIE");
                        C40421a.m164298a().m164299b(1);
                        C40421a.m164298a().notify();
                    }
                    return;
                }
                C30539l.m123859a().m123861c(f116334A + " case What.VIDEONAME_TOO_LONG");
                m123591x5(C30454R.string.video_name_too_long);
                return;
            }
            float[] fArr = (float[]) message.obj;
            if (fArr.length == 4) {
                i12 = (int) fArr[3];
            } else {
                i12 = -1;
            }
            String str3 = f116334A;
            Log.e(str3, " -- UPDATE_PHOTOSCALE -- preOrNext = " + i12);
            if (i12 != -1 && C40428h.f147610v >= 4) {
                if (this.f116338r == null) {
                    Log.e(str3, " -- UPDATE_PHOTOSCALE -- pager is null !!");
                    return;
                }
                Log.e(str3, " -- UPDATE_PHOTOSCALE -- pager.getCurrentItem() = " + this.f116338r.getCurrentItem());
                if (i12 == 0 && this.f116338r.getCurrentItem() > 0) {
                    TouchImageView touchImageView = this.f116337q;
                    if (touchImageView != null && (bitmap2 = this.f116341u) != null) {
                        touchImageView.setImageBitmap(bitmap2);
                    }
                    this.f116342v = 0;
                    ViewPager viewPager = this.f116338r;
                    viewPager.setCurrentItem(viewPager.getCurrentItem() - 1, true);
                    return;
                }
                if (i12 == 1 && this.f116338r.getCurrentItem() < C40428h.f147604p.size() - 1) {
                    TouchImageView touchImageView2 = this.f116337q;
                    if (touchImageView2 != null && (bitmap = this.f116341u) != null) {
                        touchImageView2.setImageBitmap(bitmap);
                    }
                    this.f116342v = 0;
                    ViewPager viewPager2 = this.f116338r;
                    viewPager2.setCurrentItem(viewPager2.getCurrentItem() + 1, true);
                    return;
                }
                return;
            }
            TouchImageView touchImageView3 = this.f116337q;
            if (touchImageView3 != null) {
                touchImageView3.m123917t(fArr[2], fArr[0], fArr[1]);
                return;
            }
            return;
        }
        C30539l c30539lM123859a2 = C30539l.m123859a();
        StringBuilder sb3 = new StringBuilder();
        String str4 = f116334A;
        sb3.append(str4);
        sb3.append(" case What.REQUEST_TIMEOUT");
        c30539lM123859a2.m123861c(sb3.toString());
        m123591x5(C30454R.string.request_timeout);
        finish();
        synchronized (C40425e.m164302a()) {
            C30685a.m124438h(str4, str4 + " handleMessages() case What.REQUEST_TIMEOUT");
            C40425e.m164302a().m164303b(1);
            C40425e.m164302a().notify();
        }
    }

    @Override // com.toofifi.mobile.base.BaseActivity
    /* renamed from: b5 */
    public void mo123576b5() throws IOException {
        m123573W4();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        if (this.f116336p == 0) {
            m123877U5();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        if (getResources().getConfiguration().orientation != 2) {
            int i11 = getResources().getConfiguration().orientation;
        }
        super.onConfigurationChanged(configuration);
    }

    @Override // com.toofifi.mobile.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        String str = f116334A;
        Log.e(str, "PagerActivity.onCreate() enter.");
        this.f116345y = 1;
        requestWindowFeature(1);
        getWindow().setFlags(1024, 1024);
        setContentView(C30454R.layout.activity_pager);
        this.f116339s = (ImageView) findViewById(C30454R.id.rotate_left);
        this.f116340t = (ImageView) findViewById(C30454R.id.rotate_right);
        if (C40428h.f147610v < 4) {
            this.f116339s.setVisibility(8);
            this.f116340t.setVisibility(8);
        } else {
            this.f116339s.setVisibility(0);
            this.f116340t.setVisibility(0);
        }
        this.f116339s.setOnClickListener(new ViewOnClickListenerC30540a());
        this.f116340t.setOnClickListener(new ViewOnClickListenerC30541b());
        findViewById(C30454R.id.back_imageView).setOnClickListener(new ViewOnClickListenerC30542c());
        this.f116338r = (ViewPager) findViewById(C30454R.id.pager);
        int intExtra = getIntent().getIntExtra("photo_index", 0);
        this.f116335o = C40428h.f147604p.get(intExtra);
        this.f116336p = getIntent().getIntExtra("play_type", 0);
        ViewPager viewPager = this.f116338r;
        DisplayImageOptions displayImageOptionsBuild = new DisplayImageOptions.Builder().resetViewBeforeLoading(true).cacheInMemory(true).build();
        new DisplayImageOptions.Builder().build();
        viewPager.setAdapter(new C30563a(this, viewPager, displayImageOptionsBuild));
        viewPager.setCurrentItem(intExtra);
        viewPager.setOnPageChangeListener(new C30544e(this, null));
        Log.e(str, "PagerActivity.onCreate() exit.");
    }

    @Override // com.toofifi.mobile.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Log.e(f116334A, "PagerActivity.onDestroy() enter.");
    }

    @Override // com.toofifi.mobile.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() throws IOException {
        super.onPause();
        Log.e(f116334A, "PagerActivity.onPause() enter.");
        if (this.f116336p == 0) {
            m123877U5();
        }
    }

    @Override // com.toofifi.mobile.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        Log.e(f116334A, "PagerActivity.onStop() enter.");
    }
}
