package com.chaoxing.mobile.rss.p248ui;

import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.DefaultFragmentActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fragment.ImagesViewPagerFragment;
import com.fanzhou.C25727R;
import com.fanzhou.image.loader.C25836a;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class RssChannelContentImageActivity extends DefaultFragmentActivity {

    /* renamed from: a */
    public ViewPager f80688a;

    /* renamed from: b */
    public ArrayList<View> f80689b;

    /* renamed from: c */
    public final String f80690c = RssChannelContentImageActivity.class.getSimpleName();

    /* renamed from: d */
    public final int f80691d = 4;

    /* renamed from: e */
    public int f80692e = -1;

    /* renamed from: f */
    public C25836a f80693f = C25836a.m105597h();

    /* renamed from: Q4 */
    private View m86560Q4() {
        View viewInflate = getLayoutInflater().inflate(C8207R.layout.rss_channel_content_image, (ViewGroup) null);
        viewInflate.setTag((ImageView) viewInflate.findViewById(C8207R.id.image));
        return viewInflate;
    }

    /* renamed from: T4 */
    private void m86561T4() {
        this.f80692e = getIntent().getIntExtra(ImagesViewPagerFragment.f46255j, 0);
        String[] stringArrayExtra = getIntent().getStringArrayExtra(ImagesViewPagerFragment.f46256k);
        if (stringArrayExtra != null) {
            int i11 = 0;
            for (int i12 = 0; i12 < stringArrayExtra.length; i12++) {
                String str = stringArrayExtra[i12];
                C6335d.m22919d().mo22909i(this.f80690c, "image path from array extra :" + str);
                Bitmap bitmapM105612q = this.f80693f.m105612q(str);
                if (bitmapM105612q != null) {
                    this.f80689b.add(m86560Q4());
                    m86562U4(bitmapM105612q, i11);
                    i11++;
                } else {
                    int i13 = this.f80692e;
                    if (i13 > i12) {
                        this.f80692e = i13 - 1;
                    }
                }
            }
        }
    }

    /* renamed from: U4 */
    public final void m86562U4(Bitmap bitmap, int imagePosition) {
        int i11;
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        Rect rect = new Rect();
        this.f80688a.getWindowVisibleDisplayFrame(rect);
        int i12 = displayMetrics.widthPixels;
        int i13 = displayMetrics.heightPixels - rect.top;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width < i12 / 4) {
            i11 = height * 4;
        } else {
            i11 = (height * i12) / width;
        }
        ImageView imageView = (ImageView) this.f80689b.get(imagePosition).getTag();
        if (i11 > i13) {
            imageView.setMinimumHeight(i11);
            imageView.setMinimumWidth(i12);
        } else {
            imageView.setMinimumHeight(i13);
            imageView.setMinimumWidth(i12);
        }
        imageView.setImageBitmap(bitmap);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C25727R.layout.activity_fragment_container);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        ImagesViewPagerFragment imagesViewPagerFragment = new ImagesViewPagerFragment();
        Bundle bundle = new Bundle();
        bundle.putInt(ImagesViewPagerFragment.f46255j, getIntent().getIntExtra(ImagesViewPagerFragment.f46255j, 0));
        bundle.putStringArray(ImagesViewPagerFragment.f46256k, getIntent().getStringArrayExtra(ImagesViewPagerFragment.f46256k));
        imagesViewPagerFragment.setArguments(bundle);
        supportFragmentManager.beginTransaction().add(C8207R.id.fl_container, imagesViewPagerFragment).commit();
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
}
