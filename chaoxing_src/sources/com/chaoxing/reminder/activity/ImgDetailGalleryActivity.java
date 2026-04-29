package com.chaoxing.reminder.activity;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.resource.p246ui.ResourceSelectorFragment;
import com.chaoxing.reminder.C23932R;
import com.chaoxing.reminder.view.C23984a;
import com.chaoxing.reminder.view.ImageViewPager;
import com.chaoxing.reminder.view.TouchImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import mr.C37805b;
import nr.C38001f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ImgDetailGalleryActivity extends Activity {

    /* renamed from: a */
    public ImageViewPager f90165a;

    /* renamed from: b */
    public TextView f90166b;

    /* renamed from: d */
    public int f90168d;

    /* renamed from: f */
    public C23984a f90170f;

    /* renamed from: g */
    public View[] f90171g;

    /* renamed from: c */
    public List<String> f90167c = new ArrayList();

    /* renamed from: e */
    public ViewPager.OnPageChangeListener f90169e = new C23938a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reminder.activity.ImgDetailGalleryActivity$a */
    public class C23938a implements ViewPager.OnPageChangeListener {
        public C23938a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i11) {
            ImgDetailGalleryActivity.this.f90168d = i11;
            ImgDetailGalleryActivity.this.m97674j(i11);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i11) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i11, float f11, int i12) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reminder.activity.ImgDetailGalleryActivity$b */
    public class C23939b extends PagerAdapter {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.reminder.activity.ImgDetailGalleryActivity$b$a */
        public class a implements View.OnLongClickListener {

            /* renamed from: a */
            public final /* synthetic */ int f90174a;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @NBSInstrumented
            /* renamed from: com.chaoxing.reminder.activity.ImgDetailGalleryActivity$b$a$a, reason: collision with other inner class name */
            public class ViewOnClickListenerC42172a implements View.OnClickListener {
                public ViewOnClickListenerC42172a() {
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) throws FileNotFoundException {
                    NBSActionInstrumentation.onClickEventEnter(view);
                    int id2 = view.getId();
                    if (id2 == C23932R.id.btn_up) {
                        a aVar = a.this;
                        ImgDetailGalleryActivity.this.m97673i(aVar.f90174a);
                    } else if (id2 == C23932R.id.btn_down) {
                        a aVar2 = a.this;
                        ImgDetailGalleryActivity.this.m97675k(aVar2.f90174a);
                    }
                    if (ImgDetailGalleryActivity.this.f90170f != null) {
                        ImgDetailGalleryActivity.this.f90170f.dismiss();
                    }
                    NBSActionInstrumentation.onClickEventExit();
                }
            }

            public a(int i11) {
                this.f90174a = i11;
            }

            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                NBSActionInstrumentation.onLongClickEventEnter(view);
                ImgDetailGalleryActivity.this.f90170f = new C23984a(ImgDetailGalleryActivity.this, new ViewOnClickListenerC42172a(), ResourceSelectorFragment.f79085W0, "保存到相册");
                ImgDetailGalleryActivity.this.f90170f.showAtLocation(view, 80, 0, 0);
                NBSActionInstrumentation.onLongClickEventExit();
                return false;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.reminder.activity.ImgDetailGalleryActivity$b$b */
        public class b implements View.OnClickListener {
            public b() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                ImgDetailGalleryActivity.this.finish();
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C23939b(List<String> list) {
            if (list == null || list.size() <= 0) {
                return;
            }
            ImgDetailGalleryActivity.this.f90171g = new View[list.size()];
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup viewGroup, int i11, Object obj) {
            viewGroup.removeView(ImgDetailGalleryActivity.this.f90171g[i11]);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return ImgDetailGalleryActivity.this.f90171g.length;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(ViewGroup viewGroup, int i11) {
            View viewInflate = ImgDetailGalleryActivity.this.getLayoutInflater().inflate(C23932R.layout.item_vp_img, (ViewGroup) null);
            TouchImageView touchImageView = (TouchImageView) viewInflate.findViewById(C23932R.id.item_vp_img);
            C38001f.m156516a(touchImageView.getContext(), touchImageView, (String) ImgDetailGalleryActivity.this.f90167c.get(i11));
            ImgDetailGalleryActivity.this.f90171g[i11] = viewInflate;
            ((ViewPager) viewGroup).addView(viewInflate);
            touchImageView.setOnLongClickListener(new a(i11));
            touchImageView.setOnClickListener(new b());
            return viewInflate;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(View view, Object obj) {
            return view == obj;
        }
    }

    /* renamed from: h */
    public final void m97672h() {
        this.f90166b = (TextView) findViewById(C23932R.id.gallery_imgcount);
        ImageViewPager imageViewPager = (ImageViewPager) findViewById(C23932R.id.vpGallery);
        this.f90165a = imageViewPager;
        imageViewPager.setOnPageChangeListener(this.f90169e);
    }

    /* renamed from: j */
    public final void m97674j(int i11) {
        this.f90166b.setText("" + (i11 + 1) + "/" + this.f90167c.size());
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: i */
    public void m97673i(int i11) throws FileNotFoundException {
        try {
            MediaStore.Images.Media.insertImage(getContentResolver(), this.f90167c.get(i11), "title", "description");
            C6518a.m23606k(this, "保存成功").m23623s();
        } catch (FileNotFoundException unused) {
            C6518a.m23606k(this, "保存失败").m23623s();
        }
        sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.fromFile(new File("/sdcard/Boohee/image.jpg"))));
    }

    /* renamed from: k */
    public void m97675k(int i11) {
        C37805b.m155475a().m155479e(this, this.f90167c.get(i11));
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(bundle);
        setContentView(C23932R.layout.activity_img_detail_gallery);
        this.f90167c = getIntent().getStringArrayListExtra("imgUrls");
        this.f90168d = getIntent().getIntExtra("curPosition", 0);
        m97672h();
        this.f90165a.setAdapter(new C23939b(this.f90167c));
        this.f90165a.setCurrentItem(this.f90168d);
        m97674j(this.f90168d);
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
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

    @Override // android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
