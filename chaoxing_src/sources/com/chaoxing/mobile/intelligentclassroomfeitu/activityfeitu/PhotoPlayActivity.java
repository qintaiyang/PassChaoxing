package com.chaoxing.mobile.intelligentclassroomfeitu.activityfeitu;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.intelligentclassroomfeitu.common.BaseFeituActivity;
import com.chaoxing.mobile.intelligentclassroomfeitu.component.TouchImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.nostra13.universalimageloader.core.DisplayImageOptions;
import com.nostra13.universalimageloader.core.ImageLoader;
import com.nostra13.universalimageloader.core.ImageLoaderConfiguration;
import com.toofifi.mobile.base.C30496d;
import com.toofifi.mobile.base.HandlerC30494b;
import java.io.IOException;
import p886qi.C39289a;
import u20.C40421a;
import u20.C40423c;
import u20.C40425e;
import y20.C41515b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class PhotoPlayActivity extends BaseFeituActivity implements TouchImageView.InterfaceC16240f {

    /* renamed from: p */
    public static final String f58019p = "PhotoPlayActivity";

    /* renamed from: a */
    public TouchImageView f58020a;

    /* renamed from: b */
    public ImageView f58021b;

    /* renamed from: c */
    public ViewPager f58022c;

    /* renamed from: d */
    public TextView f58023d;

    /* renamed from: e */
    public String f58024e = null;

    /* renamed from: f */
    public String f58025f = null;

    /* renamed from: g */
    public String f58026g = null;

    /* renamed from: h */
    public int f58027h = 0;

    /* renamed from: i */
    public int f58028i = 0;

    /* renamed from: j */
    public int f58029j = 0;

    /* renamed from: k */
    public int f58030k = 0;

    /* renamed from: l */
    public long f58031l = 0;

    /* renamed from: m */
    public final int f58032m = 100;

    /* renamed from: n */
    public HandlerC30494b f58033n = new HandlerC16212a(this);

    /* renamed from: o */
    public Handler f58034o = new HandlerC16215d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.activityfeitu.PhotoPlayActivity$a */
    public class HandlerC16212a extends HandlerC30494b {
        public HandlerC16212a(Activity arg0) {
            super(arg0);
        }

        @Override // com.toofifi.mobile.base.HandlerC30494b, com.toofifi.mobile.base.AbstractHandlerC30493a
        public void handleMessage(Message msg, int what) {
            super.handleMessage(msg, what);
            if (what != 4098) {
                if (what != 4108) {
                    if (what == 4301) {
                        PhotoPlayActivity.this.m62804Q4("文件名字超出128个汉字或者256字符");
                        return;
                    }
                    if (what != 4297) {
                        if (what == 4298) {
                            Log.e("photo_debug", PhotoPlayActivity.f58019p + " handleMessages() case What.STOP_MOVIE");
                            PhotoPlayActivity.this.finish();
                            synchronized (C40423c.m164300a()) {
                                Log.e(PhotoPlayActivity.f58019p, PhotoPlayActivity.f58019p + " handleMessages() case What.STOP_MOVIE");
                                C40423c.m164300a().m164301b(1);
                                C40423c.m164300a().notify();
                            }
                            return;
                        }
                        return;
                    }
                    Log.e("photo_debug", PhotoPlayActivity.f58019p + " handleMessages() case What.START_MOVIE, prePosition=" + PhotoPlayActivity.this.f58028i + "; tempPosition=" + PhotoPlayActivity.this.f58029j);
                    synchronized (C40421a.m164298a()) {
                        Log.e(PhotoPlayActivity.f58019p, PhotoPlayActivity.f58019p + " handleMessages() case What.START_MOVIE");
                        C40421a.m164298a().m164299b(1);
                        C40421a.m164298a().notify();
                    }
                    return;
                }
                float[] fArr = (float[]) msg.obj;
                if (PhotoPlayActivity.this.f58020a != null) {
                    PhotoPlayActivity.this.f58020a.m62849S(fArr[2], fArr[0], fArr[1]);
                    return;
                }
                return;
            }
            Log.e("photo_debug", PhotoPlayActivity.f58019p + " handleMessages() case What.REQUEST_TIMEOUT");
            PhotoPlayActivity.this.m62804Q4("接收端未响应");
            int iM167970h = C41515b.m167933g().m167970h();
            if (iM167970h == 4 || iM167970h == 10) {
                C41515b.m167933g().m167956W();
            }
            PhotoPlayActivity.this.finish();
            synchronized (C40425e.m164302a()) {
                Log.e(PhotoPlayActivity.f58019p, PhotoPlayActivity.f58019p + " handleMessages() case What.REQUEST_TIMEOUT");
                C40425e.m164302a().m164303b(1);
                C40425e.m164302a().notify();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.activityfeitu.PhotoPlayActivity$b */
    public class ViewOnClickListenerC16213b implements View.OnClickListener {
        public ViewOnClickListenerC16213b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C41515b.m167933g().m167956W();
            PhotoPlayActivity.this.finish();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.activityfeitu.PhotoPlayActivity$c */
    public class C16214c extends PagerAdapter {

        /* renamed from: a */
        public final /* synthetic */ DisplayImageOptions f58036a;

        public C16214c(final DisplayImageOptions val$thumbOptions) {
            this.f58036a = val$thumbOptions;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup container, int position, Object object) {
            TouchImageView touchImageView = (TouchImageView) object;
            if (touchImageView != null) {
                touchImageView.m62843M();
            }
            container.removeView(touchImageView);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return C39289a.f142836g.size();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(ViewGroup container, int position) {
            TouchImageView touchImageView = new TouchImageView(PhotoPlayActivity.this);
            PhotoPlayActivity photoPlayActivity = PhotoPlayActivity.this;
            photoPlayActivity.m62746l5(photoPlayActivity.getApplicationContext()).displayImage("file://" + C39289a.f142836g.get(position).m159004d(), touchImageView, this.f58036a);
            container.addView(touchImageView);
            return touchImageView;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(View view, Object o11) {
            return view == o11;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void setPrimaryItem(ViewGroup container, int position, Object object) {
            PhotoPlayActivity.this.f58028i = position;
            PhotoPlayActivity.this.f58020a = (TouchImageView) object;
            PhotoPlayActivity photoPlayActivity = PhotoPlayActivity.this;
            photoPlayActivity.m62747n5(photoPlayActivity.f58020a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.activityfeitu.PhotoPlayActivity$d */
    public class HandlerC16215d extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC16215d() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            super.handleMessage(msg);
            if (msg.what == 100) {
                Log.e("photo_debug", "deal WHAT_READY_TO_PLAY, postion=" + msg.arg1);
                PhotoPlayActivity.this.m62749t5(msg.arg1);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.activityfeitu.PhotoPlayActivity$e */
    public class C16216e implements ViewPager.OnPageChangeListener {
        public C16216e() {
        }

        public /* synthetic */ C16216e(PhotoPlayActivity photoPlayActivity, HandlerC16212a handlerC16212a) {
            this();
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int position) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - PhotoPlayActivity.this.f58031l >= 200) {
                PhotoPlayActivity.this.f58031l = jCurrentTimeMillis;
            } else {
                Log.e("photo_debug", "滑动太快了, (tempPlayTime - lastPlayTime)=" + (jCurrentTimeMillis - PhotoPlayActivity.this.f58031l));
                C6518a.m23605j(PhotoPlayActivity.this, C8207R.string.slide_too_fast).m23623s();
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = 100;
            messageObtain.arg1 = position;
            PhotoPlayActivity.this.f58034o.removeMessages(100);
            PhotoPlayActivity.this.f58034o.sendMessageDelayed(messageObtain, 200L);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int state) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
        }
    }

    private void initView() {
        this.f58023d = (TextView) findViewById(C8207R.id.photo_name);
        this.f58022c = (ViewPager) findViewById(C8207R.id.pager);
        ImageView imageView = (ImageView) findViewById(C8207R.id.iv_back);
        this.f58021b = imageView;
        imageView.setOnClickListener(new ViewOnClickListenerC16213b());
        this.f58023d.setText(this.f58025f);
    }

    @Override // com.chaoxing.mobile.intelligentclassroomfeitu.component.TouchImageView.InterfaceC16240f
    /* renamed from: Z */
    public void mo62745Z() {
        TouchImageView touchImageView = this.f58020a;
        if (touchImageView != null) {
            float currentZoom = touchImageView.getCurrentZoom();
            C41515b.m167933g().m167986x(this.f58020a.getScrollPosition().x, this.f58020a.getScrollPosition().y, currentZoom);
        }
    }

    /* renamed from: n5 */
    public final void m62747n5(TouchImageView touchImageView) {
        if (touchImageView != null) {
            touchImageView.m62843M();
            touchImageView.setEnableSuperMin(true);
            touchImageView.setOnTouchImageViewListener(this);
        }
    }

    /* renamed from: s5 */
    public final void m62748s5(ViewPager pager, int photo_index) throws Resources.NotFoundException {
        DisplayImageOptions displayImageOptionsBuild = new DisplayImageOptions.Builder().resetViewBeforeLoading(true).cacheInMemory(true).build();
        new DisplayImageOptions.Builder().build();
        pager.setAdapter(new C16214c(displayImageOptionsBuild));
        pager.setCurrentItem(photo_index);
        pager.setOnPageChangeListener(new C16216e(this, null));
    }

    /* renamed from: t5 */
    public final void m62749t5(int position) {
        Log.e("photo_debug", "onPageSelected() position=" + position);
        this.f58029j = position;
        this.f58030k = 0;
        Log.e("photo_debug", "onPageSelected() ok position=" + position);
        String strM159004d = C39289a.f142836g.get(position).m159004d();
        if (strM159004d == null) {
            m62803O4(C8207R.string.photo_illegal);
            return;
        }
        C41515b.m167933g().m167949P(3, strM159004d);
        this.f58023d.setText(C39289a.f142836g.get(position).m159003c());
        this.f58028i = position;
    }

    /* renamed from: q5 */
    private void m62744q5() {
        Intent intent = getIntent();
        if (intent == null) {
            return;
        }
        this.f58024e = intent.getStringExtra("devIp");
        this.f58025f = intent.getStringExtra("name");
        this.f58026g = intent.getStringExtra("path");
        this.f58027h = intent.getIntExtra("clicked_position", 0);
        Log.e(f58019p, "initIntentValue() clicked_position=" + this.f58027h + "; devIp=" + this.f58024e + "; name=" + this.f58025f + "; path=" + this.f58026g);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: l5 */
    public final ImageLoader m62746l5(Context context) {
        ImageLoader imageLoader = ImageLoader.getInstance();
        if (!imageLoader.isInited()) {
            imageLoader.init(ImageLoaderConfiguration.createDefault(context));
        }
        return imageLoader;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        this.f58034o.removeMessages(100);
        Log.e("photo_debug", "onBackPressed() call stopTffMovie()");
        C39289a.f142833d = true;
        C41515b.m167933g().m167956W();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        if (getResources().getConfiguration().orientation != 2) {
            int i11 = getResources().getConfiguration().orientation;
        }
        super.onConfigurationChanged(newConfig);
    }

    @Override // com.chaoxing.mobile.intelligentclassroomfeitu.common.BaseFeituActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) throws Resources.NotFoundException, IOException {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_feitu_photo_play);
        m62744q5();
        initView();
        m62748s5(this.f58022c, this.f58027h);
        if (this.f58026g != null) {
            C41515b.m167933g().m167949P(3, this.f58026g);
        }
        C30496d.m123640d().m123641a(C30496d.m123640d().m123642b(2), this.f58033n);
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.mobile.intelligentclassroomfeitu.common.BaseFeituActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() throws IOException {
        super.onDestroy();
        C30496d.m123640d().m123644e(this.f58033n);
        Log.e(f58019p, "onDestroy");
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.chaoxing.mobile.intelligentclassroomfeitu.common.BaseFeituActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        Log.e(f58019p, "onPause");
        C39289a.f142833d = true;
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
        C39289a.f142833d = false;
        String str = f58019p;
        Log.e(str, "PhotoPlayActivity.onResume() enter.");
        super.onResume();
        synchronized (C40421a.m164298a()) {
            try {
                Log.e(str, "PhotoPlayActivity.onResume() release PlayLockObject");
                C40421a.m164298a().m164299b(1);
                C40421a.m164298a().notify();
            } catch (Throwable th2) {
                NBSAppInstrumentation.activityResumeEndIns();
                throw th2;
            }
        }
        Log.e(str, "PhotoPlayActivity.onResume() exit.");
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
        Log.e(f58019p, "onStop");
        super.onStop();
    }
}
