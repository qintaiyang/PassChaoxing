package com.chaoxing.reminder.activity;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.chaoxing.mobile.attachment.bean.AttImage;
import com.chaoxing.reminder.C23932R;
import com.chaoxing.reminder.view.ImageViewPager;
import com.chaoxing.reminder.view.TouchImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import nr.C38001f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ImgEditGalleryActivity extends Activity {

    /* renamed from: a */
    public ImageViewPager f90178a;

    /* renamed from: b */
    public TextView f90179b;

    /* renamed from: c */
    public Button f90180c;

    /* renamed from: d */
    public C23942c f90181d;

    /* renamed from: e */
    public ArrayList<AttImage> f90182e;

    /* renamed from: f */
    public int f90183f;

    /* renamed from: g */
    public ViewPager.OnPageChangeListener f90184g = new C23940a();

    /* renamed from: h */
    public View.OnClickListener f90185h = new ViewOnClickListenerC23941b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reminder.activity.ImgEditGalleryActivity$a */
    public class C23940a implements ViewPager.OnPageChangeListener {
        public C23940a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i11) {
            ImgEditGalleryActivity.this.f90183f = i11;
            ImgEditGalleryActivity.this.m97680e(i11);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i11) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i11, float f11, int i12) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reminder.activity.ImgEditGalleryActivity$b */
    public class ViewOnClickListenerC23941b implements View.OnClickListener {
        public ViewOnClickListenerC23941b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Resources.NotFoundException {
            NBSActionInstrumentation.onClickEventEnter(view);
            ImgEditGalleryActivity.this.m97678c();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reminder.activity.ImgEditGalleryActivity$c */
    public class C23942c extends PagerAdapter {

        /* renamed from: a */
        public ArrayList<AttImage> f90188a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.reminder.activity.ImgEditGalleryActivity$c$a */
        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                ImgEditGalleryActivity.this.onBackPressed();
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getItemPosition(Object obj) {
            return -2;
        }

        public C23942c(ArrayList<AttImage> arrayList) {
            this.f90188a = arrayList;
        }

        /* renamed from: c */
        public void m97681c(ArrayList<AttImage> arrayList) {
            this.f90188a = arrayList;
            notifyDataSetChanged();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup viewGroup, int i11, Object obj) {
            ((ViewPager) viewGroup).removeView((View) obj);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return this.f90188a.size();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(ViewGroup viewGroup, int i11) {
            View viewInflate = ImgEditGalleryActivity.this.getLayoutInflater().inflate(C23932R.layout.item_vp_img, (ViewGroup) null);
            TouchImageView touchImageView = (TouchImageView) viewInflate.findViewById(C23932R.id.item_vp_img);
            C38001f.m156516a(touchImageView.getContext(), touchImageView, this.f90188a.get(i11).getLocalUrl());
            ((ViewPager) viewGroup).addView(viewInflate);
            touchImageView.setOnClickListener(new a());
            return viewInflate;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(View view, Object obj) {
            return view == obj;
        }
    }

    /* renamed from: c */
    public void m97678c() throws Resources.NotFoundException {
        ArrayList<AttImage> arrayList = this.f90182e;
        if (arrayList == null || arrayList.size() <= 1) {
            this.f90182e.remove(this.f90183f);
            this.f90181d.m97681c(this.f90182e);
        } else {
            this.f90182e.remove(this.f90183f);
            this.f90181d.m97681c(this.f90182e);
            this.f90178a.setCurrentItem(this.f90182e.size() - 1);
        }
        m97680e(this.f90182e.size() - 1);
    }

    /* renamed from: d */
    public final void m97679d() {
        this.f90179b = (TextView) findViewById(C23932R.id.edit_gallery_imgcount);
        this.f90178a = (ImageViewPager) findViewById(C23932R.id.edit_vpGallery);
        this.f90180c = (Button) findViewById(C23932R.id.edit_gallery_del);
        this.f90178a.setOnPageChangeListener(this.f90184g);
        this.f90180c.setOnClickListener(this.f90185h);
    }

    /* renamed from: e */
    public final void m97680e(int i11) {
        this.f90179b.setText("" + (i11 + 1) + "/" + this.f90182e.size());
    }

    @Override // android.app.Activity
    @SuppressLint({"MissingSuperCall"})
    public void onBackPressed() {
        Intent intent = new Intent();
        intent.putParcelableArrayListExtra("imgDatasBack", this.f90182e);
        setResult(-1, intent);
        finish();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(bundle);
        setContentView(C23932R.layout.activity_img_edit_gallery);
        this.f90182e = getIntent().getParcelableArrayListExtra("imgDatas");
        this.f90183f = getIntent().getIntExtra("curPosition", 0);
        m97679d();
        C23942c c23942c = new C23942c(this.f90182e);
        this.f90181d = c23942c;
        this.f90178a.setAdapter(c23942c);
        this.f90178a.setCurrentItem(this.f90183f);
        m97680e(this.f90183f);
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
