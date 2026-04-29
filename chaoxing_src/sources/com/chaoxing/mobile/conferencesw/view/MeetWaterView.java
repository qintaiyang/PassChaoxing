package com.chaoxing.mobile.conferencesw.view;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Point;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Size;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.load.engine.AbstractC5467h;
import com.bumptech.glide.request.C5576h;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p005a4.InterfaceC0070f;
import p1144z3.AbstractC41861n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MeetWaterView extends RelativeLayout {

    /* renamed from: k */
    public static int f38778k = 888;

    /* renamed from: a */
    public String f38779a;

    /* renamed from: b */
    public String f38780b;

    /* renamed from: c */
    public int f38781c;

    /* renamed from: d */
    public int f38782d;

    /* renamed from: e */
    public int f38783e;

    /* renamed from: f */
    public int f38784f;

    /* renamed from: g */
    public WindowManager f38785g;

    /* renamed from: h */
    public int f38786h;

    /* renamed from: i */
    public String f38787i;

    /* renamed from: j */
    public Handler f38788j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.view.MeetWaterView$a */
    public class HandlerC11396a extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC11396a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(@NonNull Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (msg.what == MeetWaterView.f38778k) {
                MeetWaterView.this.invalidate();
            }
            sendEmptyMessageDelayed(MeetWaterView.f38778k, 25L);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.view.MeetWaterView$b */
    public class C11397b extends AbstractC41861n<Bitmap> {

        /* renamed from: d */
        public final /* synthetic */ String f38789d;

        public C11397b(final String val$image_url) {
            this.f38789d = val$image_url;
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo5112b(@NonNull Bitmap resource, @Nullable InterfaceC0070f<? super Bitmap> transition) {
            if (C26119y.m106919e0(MeetWaterView.this.getContext()) || !TextUtils.equals(MeetWaterView.this.f38787i, this.f38789d) || resource == null) {
                return;
            }
            MeetWaterView.this.m43780j(resource, this.f38789d);
        }
    }

    public MeetWaterView(Context context) {
        super(context);
        this.f38779a = "";
        this.f38780b = "";
        this.f38781c = 1;
        this.f38782d = 0;
        this.f38783e = 0;
        this.f38784f = (int) C6514d.m23592a(getContext(), 1.0f);
        this.f38785g = getContext() instanceof Activity ? ((Activity) getContext()).getWindowManager() : (WindowManager) getContext().getSystemService("window");
        this.f38786h = (int) Math.sqrt(Math.pow(C6515e.m23597b(r7).getWidth(), 2.0d) + Math.pow(C6515e.m23597b(this.f38785g).getHeight(), 2.0d));
        this.f38788j = new HandlerC11396a(Looper.getMainLooper());
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev2) {
        return false;
    }

    /* renamed from: h */
    public final void m43778h(String url, int compress_width, int compress_height) {
        this.f38783e = 0;
        removeAllViews();
        if (TextUtils.isEmpty(url) || compress_height <= 1 || compress_width <= 1) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        int iM23592a = (int) (compress_height + (C6514d.m23592a(getContext(), 70.0f) * 2.0f));
        int i11 = this.f38786h / iM23592a;
        int i12 = i11 + 1;
        if (i12 % 2 == 0) {
            i12 = i11 + 2;
        }
        for (int i13 = 0; i13 < i12; i13++) {
            LinearLayout linearLayout = new LinearLayout(getContext());
            linearLayout.setOrientation(0);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.height = iM23592a;
            layoutParams.addRule(14);
            addView(linearLayout, layoutParams);
            if (this.f38781c == 1) {
                if (i13 == i12 / 2) {
                    linearLayout.setVisibility(0);
                } else {
                    linearLayout.setVisibility(4);
                }
            }
            int iM23592a2 = (this.f38786h / ((int) (compress_width + (C6514d.m23592a(getContext(), 70.0f) * 2.0f)))) + 1;
            for (int i14 = 0; i14 < iM23592a2; i14++) {
                m43774d(linearLayout, url, compress_width, compress_height);
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev2) {
        return false;
    }

    /* renamed from: d */
    public final void m43774d(LinearLayout linearLayout, String url, int width, int height) {
        ImageView imageView = new ImageView(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(width, height);
        layoutParams.leftMargin = (int) C6514d.m23592a(getContext(), 70.0f);
        layoutParams.rightMargin = (int) C6514d.m23592a(getContext(), 70.0f);
        layoutParams.gravity = 16;
        linearLayout.addView(imageView, layoutParams);
        ComponentCallbacks2C5403c.m17354E(getContext()).load(url).m17547m1(imageView);
        imageView.setImageAlpha(25);
    }

    /* renamed from: e */
    public final void m43775e(LinearLayout linearLayout) {
        MeetWaterItemView meetWaterItemView = new MeetWaterItemView(getContext());
        meetWaterItemView.m43769b(this.f38779a, this.f38780b);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = (int) C6514d.m23592a(getContext(), 70.0f);
        layoutParams.rightMargin = (int) C6514d.m23592a(getContext(), 70.0f);
        layoutParams.gravity = 16;
        linearLayout.addView(meetWaterItemView, layoutParams);
    }

    /* renamed from: f */
    public Size m43776f(int width, int height, int max) {
        return (max <= 0 || width <= max || height <= max) ? new Size(width, height) : width > height ? new Size(max, (height * max) / width) : new Size((width * max) / height, max);
    }

    /* renamed from: g */
    public final void m43777g() {
        int iM23592a = (int) ((this.f38786h / C6514d.m23592a(getContext(), 194.0f)) + 1.0f);
        this.f38783e = 0;
        removeAllViews();
        if (TextUtils.isEmpty(this.f38779a) && TextUtils.isEmpty(this.f38780b)) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        if (iM23592a % 2 == 0) {
            iM23592a++;
        }
        for (int i11 = 0; i11 < iM23592a; i11++) {
            LinearLayout linearLayout = new LinearLayout(getContext());
            linearLayout.setOrientation(0);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.height = (int) C6514d.m23592a(getContext(), 194.0f);
            layoutParams.addRule(14);
            addView(linearLayout, layoutParams);
            if (this.f38781c == 1) {
                if (i11 == iM23592a / 2) {
                    linearLayout.setVisibility(0);
                } else {
                    linearLayout.setVisibility(4);
                }
            }
            MeetWaterItemView meetWaterItemView = new MeetWaterItemView(getContext());
            meetWaterItemView.m43769b(this.f38779a, this.f38780b);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams2.leftMargin = (int) C6514d.m23592a(getContext(), 70.0f);
            layoutParams2.rightMargin = (int) C6514d.m23592a(getContext(), 70.0f);
            layoutParams2.gravity = 16;
            linearLayout.addView(meetWaterItemView, layoutParams2);
            int needWidth = ((int) (this.f38786h / meetWaterItemView.getNeedWidth())) + 1;
            for (int i12 = 0; i12 < needWidth; i12++) {
                m43775e(linearLayout);
            }
        }
    }

    /* renamed from: i */
    public final void m43779i(String image_url) {
        try {
            ComponentCallbacks2C5403c.m17354E(getContext()).mo17582U(C5576h.m18358Y0(AbstractC5467h.f16001a).mo18336x0(0).mo18257A(0).mo18337y(0)).mo17592t().load(image_url).m17544j1(new C11397b(image_url));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: k */
    public void m43781k(String name, String number, int waterMark, int dynamicWaterMark, String image_url) {
        if (TextUtils.equals(this.f38779a, name) && TextUtils.equals(this.f38780b, number) && this.f38781c == waterMark && this.f38782d == dynamicWaterMark && TextUtils.equals(this.f38787i, image_url)) {
            return;
        }
        if (TextUtils.equals(this.f38779a, name) && TextUtils.equals(this.f38780b, number) && this.f38781c == waterMark && TextUtils.equals(this.f38787i, image_url) && this.f38782d != dynamicWaterMark) {
            this.f38782d = dynamicWaterMark;
            m43782l();
            return;
        }
        this.f38779a = name;
        this.f38780b = number;
        this.f38781c = waterMark;
        this.f38782d = dynamicWaterMark;
        this.f38787i = image_url;
        if (TextUtils.isEmpty(image_url)) {
            m43777g();
            m43782l();
        } else {
            this.f38783e = 0;
            removeAllViews();
            m43779i(image_url);
        }
    }

    /* renamed from: l */
    public final void m43782l() {
        if (this.f38782d == 0 || getVisibility() == 8) {
            this.f38788j.removeMessages(f38778k);
        } else {
            this.f38788j.removeMessages(f38778k);
            this.f38788j.sendEmptyMessage(f38778k);
        }
    }

    /* renamed from: j */
    public final void m43780j(Bitmap bitmap, String image_url) {
        Size sizeM43776f = m43776f(bitmap.getWidth(), bitmap.getHeight(), (int) C6514d.m23592a(getContext(), 200.0f));
        m43778h(ImageUrlBuilder.m98169l(image_url).m98180k(sizeM43776f.getWidth()).m98174e(sizeM43776f.getHeight()).m98171b(), sizeM43776f.getWidth(), sizeM43776f.getHeight());
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (getChildCount() == 0) {
            super.onDraw(canvas);
            return;
        }
        LinearLayout linearLayout = (LinearLayout) getChildAt(0);
        if (this.f38782d == 0) {
            canvas.save();
            canvas.translate(this.f38783e, 0);
            canvas.restore();
            super.onDraw(canvas);
            return;
        }
        int i11 = this.f38783e - this.f38784f;
        this.f38783e = i11;
        float f11 = 0;
        canvas.translate(i11, f11);
        super.onDraw(canvas);
        int measuredWidth = (int) (linearLayout.getChildAt(0).getMeasuredWidth() + (C6514d.m23592a(getContext(), 70.0f) * 2.0f));
        if (Math.abs(this.f38783e) >= linearLayout.getChildAt(0).getMeasuredWidth() + (C6514d.m23592a(getContext(), 70.0f) * 2.0f)) {
            this.f38783e += measuredWidth;
            canvas.save();
            canvas.translate(this.f38783e, f11);
            canvas.restore();
            super.onDraw(canvas);
        }
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l11, int t11, int r11, int b11) {
        if (getChildCount() > 0) {
            Point point = new Point(0, 0);
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                int i12 = point.x;
                childAt.layout(i12, point.y, childAt.getMeasuredWidth() + i12, point.y + childAt.getMeasuredHeight());
                point.y += childAt.getMeasuredHeight();
            }
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        int childCount = getChildCount();
        View.MeasureSpec.makeMeasureSpec(heightMeasureSpec, 1073741824);
        if (childCount >= 1) {
            LinearLayout linearLayout = (LinearLayout) getChildAt(0);
            if (linearLayout.getChildCount() > 0) {
                setMeasuredDimension(View.MeasureSpec.makeMeasureSpec((int) ((linearLayout.getChildAt(0).getMeasuredWidth() + (C6514d.m23592a(getContext(), 70.0f) * 2.0f)) * linearLayout.getChildCount()), 1073741824), View.MeasureSpec.makeMeasureSpec(childCount * linearLayout.getMeasuredHeight(), 1073741824));
            }
        }
    }

    @Override // android.view.View
    public void setVisibility(int visibility) {
        super.setVisibility(visibility);
        m43782l();
    }

    public MeetWaterView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f38779a = "";
        this.f38780b = "";
        this.f38781c = 1;
        this.f38782d = 0;
        this.f38783e = 0;
        this.f38784f = (int) C6514d.m23592a(getContext(), 1.0f);
        this.f38785g = getContext() instanceof Activity ? ((Activity) getContext()).getWindowManager() : (WindowManager) getContext().getSystemService("window");
        this.f38786h = (int) Math.sqrt(Math.pow(C6515e.m23597b(r5).getWidth(), 2.0d) + Math.pow(C6515e.m23597b(this.f38785g).getHeight(), 2.0d));
        this.f38788j = new HandlerC11396a(Looper.getMainLooper());
    }

    public MeetWaterView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f38779a = "";
        this.f38780b = "";
        this.f38781c = 1;
        this.f38782d = 0;
        this.f38783e = 0;
        this.f38784f = (int) C6514d.m23592a(getContext(), 1.0f);
        this.f38785g = getContext() instanceof Activity ? ((Activity) getContext()).getWindowManager() : (WindowManager) getContext().getSystemService("window");
        this.f38786h = (int) Math.sqrt(Math.pow(C6515e.m23597b(r5).getWidth(), 2.0d) + Math.pow(C6515e.m23597b(this.f38785g).getHeight(), 2.0d));
        this.f38788j = new HandlerC11396a(Looper.getMainLooper());
    }
}
