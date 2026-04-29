package com.chaoxing.mobile.exam.view;

import android.content.Context;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ExamLiveFloatView extends FrameLayout {

    /* renamed from: a */
    public WindowManager f42067a;

    /* renamed from: b */
    public WindowManager.LayoutParams f42068b;

    /* renamed from: c */
    public int f42069c;

    /* renamed from: d */
    public int f42070d;

    /* renamed from: e */
    public TextureView f42071e;

    /* renamed from: f */
    public View f42072f;

    /* renamed from: g */
    public float f42073g;

    /* renamed from: h */
    public float f42074h;

    public ExamLiveFloatView(@NonNull Context context) {
        super(context);
        this.f42073g = 0.0f;
        this.f42074h = 0.0f;
        m47195c();
    }

    /* renamed from: a */
    public static /* synthetic */ void m47193a(ExamLiveFloatView examLiveFloatView) {
        int width = examLiveFloatView.f42071e.getWidth();
        int height = examLiveFloatView.f42071e.getHeight();
        WindowManager.LayoutParams layoutParams = examLiveFloatView.f42068b;
        layoutParams.width = width;
        layoutParams.height = height;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        examLiveFloatView.f42067a.getDefaultDisplay().getRealMetrics(displayMetrics);
        int i11 = displayMetrics.widthPixels;
        int i12 = displayMetrics.heightPixels;
        int i13 = i11 - width;
        examLiveFloatView.f42069c = i13;
        examLiveFloatView.f42070d = i12 - height;
        if (C12222b.m47204f()) {
            examLiveFloatView.f42068b.x = C12222b.m47200b();
            examLiveFloatView.f42068b.y = C12222b.m47201c();
        } else {
            int iM23592a = (int) (i13 - C6514d.m23592a(examLiveFloatView.getContext(), 10.0f));
            int iM23592a2 = (int) C6514d.m23592a(examLiveFloatView.getContext(), 85.0f);
            WindowManager.LayoutParams layoutParams2 = examLiveFloatView.f42068b;
            layoutParams2.x = iM23592a;
            layoutParams2.y = iM23592a2;
            C12222b.m47202d(iM23592a);
            C12222b.m47203e(iM23592a2);
        }
        examLiveFloatView.f42067a.updateViewLayout(examLiveFloatView, examLiveFloatView.f42068b);
    }

    /* renamed from: b */
    public void m47194b() {
        try {
            this.f42068b = (WindowManager.LayoutParams) this.f42072f.getLayoutParams();
            this.f42072f.setVisibility(8);
            if (isAttachedToWindow()) {
                this.f42067a.removeView(this);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: f */
    public TextureView m47198f() {
        return this.f42071e;
    }

    /* renamed from: c */
    public final void m47195c() {
        m47196d();
        this.f42072f = View.inflate(getContext(), C8207R.layout.view_streamer_exam, this);
        TextureView textureView = (TextureView) findViewById(C8207R.id.sv_previewer);
        this.f42071e = textureView;
        textureView.setOpaque(true);
    }

    /* renamed from: d */
    public final void m47196d() {
        this.f42067a = (WindowManager) getContext().getSystemService("window");
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f42068b = layoutParams;
        layoutParams.type = 1000;
        layoutParams.flags = 40;
        layoutParams.gravity = 8388659;
    }

    /* renamed from: e */
    public void m47197e() {
        try {
            if (!isAttachedToWindow()) {
                this.f42067a.addView(this, this.f42068b);
            }
            this.f42072f.setVisibility(0);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        post(new Runnable() { // from class: com.chaoxing.mobile.exam.view.a
            @Override // java.lang.Runnable
            public final void run() {
                ExamLiveFloatView.m47193a(this.f42075a);
            }
        });
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        int action = event.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    float rawX = event.getRawX() - this.f42073g;
                    float rawY = event.getRawY() - this.f42074h;
                    WindowManager.LayoutParams layoutParams = this.f42068b;
                    int i11 = layoutParams.x + ((int) rawX);
                    int i12 = layoutParams.y + ((int) rawY);
                    if (i11 < 0) {
                        i11 = 0;
                    }
                    if (i12 < 0) {
                        i12 = 0;
                    }
                    int i13 = this.f42069c;
                    if (i11 > i13) {
                        i11 = i13;
                    }
                    int i14 = this.f42070d;
                    if (i12 > i14) {
                        i12 = i14;
                    }
                    C12222b.m47202d(i11);
                    C12222b.m47203e(i12);
                    WindowManager.LayoutParams layoutParams2 = this.f42068b;
                    layoutParams2.x = i11;
                    layoutParams2.y = i12;
                    this.f42067a.updateViewLayout(this, layoutParams2);
                    this.f42073g = event.getRawX();
                    this.f42074h = event.getRawY();
                }
            } else {
                performClick();
            }
        } else {
            this.f42073g = event.getRawX();
            this.f42074h = event.getRawY();
        }
        return true;
    }

    @Override // android.view.View
    public boolean performClick() {
        return super.performClick();
    }

    public ExamLiveFloatView(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        this.f42073g = 0.0f;
        this.f42074h = 0.0f;
        m47195c();
    }

    public ExamLiveFloatView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f42073g = 0.0f;
        this.f42074h = 0.0f;
        m47195c();
    }
}
