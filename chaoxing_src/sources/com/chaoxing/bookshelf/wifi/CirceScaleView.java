package com.chaoxing.bookshelf.wifi;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.fanzhou.C25727R;
import java.util.Timer;
import java.util.TimerTask;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CirceScaleView extends LinearLayout {

    /* renamed from: d */
    public static final int f20774d = -1;

    /* renamed from: a */
    public LinearLayout f20775a;

    /* renamed from: b */
    public Timer f20776b;

    /* renamed from: c */
    public TimerTask f20777c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.wifi.CirceScaleView$a */
    public class C6672a extends TimerTask {
        public C6672a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            CirceScaleView.this.m24353d();
        }
    }

    public CirceScaleView(Context context, AttributeSet attrs) {
        super(context, attrs);
        m24351b();
    }

    /* renamed from: b */
    public final void m24351b() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.f20775a = linearLayout;
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f20775a.setOrientation(0);
        addView(this.f20775a);
        for (int i11 = 0; i11 < 8; i11++) {
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
            layoutParams.weight = 1.0f;
            linearLayout2.setLayoutParams(layoutParams);
            linearLayout2.setGravity(17);
            ImageView imageView = new ImageView(getContext());
            imageView.setLayoutParams(new LinearLayout.LayoutParams(2, 2));
            imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            imageView.setImageResource(C25727R.drawable.circe);
            linearLayout2.addView(imageView);
            this.f20775a.addView(linearLayout2, i11);
        }
    }

    /* renamed from: d */
    public final void m24353d() {
        if (this.f20775a.getChildCount() == 8) {
            for (int i11 = 0; i11 < 8; i11++) {
                m24354e((ImageView) ((LinearLayout) this.f20775a.getChildAt(i11)).getChildAt(0), i11 * 125);
            }
        }
    }

    /* renamed from: f */
    public void m24355f() {
        Timer timer = this.f20776b;
        if (timer != null) {
            timer.cancel();
        }
        if (this.f20775a.getChildCount() == 8) {
            for (int i11 = 0; i11 < 8; i11++) {
                ((ImageView) ((LinearLayout) this.f20775a.getChildAt(i11)).getChildAt(0)).clearAnimation();
            }
        }
    }

    public CirceScaleView(Context context) {
        this(context, null);
    }

    /* renamed from: c */
    public void m24352c() {
        m24353d();
        this.f20776b = new Timer();
        C6672a c6672a = new C6672a();
        this.f20777c = c6672a;
        this.f20776b.schedule(c6672a, 1000L, 1000L);
    }

    /* renamed from: e */
    public final void m24354e(final ImageView iv2, long mills) {
    }
}
