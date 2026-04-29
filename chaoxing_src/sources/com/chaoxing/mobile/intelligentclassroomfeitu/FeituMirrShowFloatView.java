package com.chaoxing.mobile.intelligentclassroomfeitu;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Point;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.mobile.C8207R;
import ie.C33960f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class FeituMirrShowFloatView extends RelativeLayout {

    /* renamed from: a */
    public WindowManager f57853a;

    /* renamed from: b */
    public C16188b f57854b;

    /* renamed from: c */
    public WindowManager.LayoutParams f57855c;

    /* renamed from: d */
    public InterfaceC16189c f57856d;

    /* renamed from: e */
    public float f57857e;

    /* renamed from: f */
    public float f57858f;

    /* renamed from: g */
    public float f57859g;

    /* renamed from: h */
    public float f57860h;

    /* renamed from: i */
    public float f57861i;

    /* renamed from: j */
    public float f57862j;

    /* renamed from: k */
    public float f57863k;

    /* renamed from: l */
    public float f57864l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.FeituMirrShowFloatView$b */
    public class C16188b extends BroadcastReceiver {
        public C16188b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (!"android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction()) || C33960f.m137136l(context)) {
                return;
            }
            FeituMirrShowFloatView.this.getContext().startActivity(new Intent(FeituMirrShowFloatView.this.getContext(), (Class<?>) StudentShowNetActivity.class));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.FeituMirrShowFloatView$c */
    public interface InterfaceC16189c {
        /* renamed from: a */
        void mo62586a();
    }

    /* renamed from: a */
    public void m62584a() {
        WindowManager.LayoutParams layoutParams = this.f57855c;
        layoutParams.type = 2038;
        if (Build.VERSION.SDK_INT < 26) {
            layoutParams.type = 2002;
        }
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.flags = 40;
        layoutParams.gravity = 8388659;
        layoutParams.format = 1;
        layoutParams.x = (int) (C6515e.m23597b(C6515e.m23600e(getContext())).getWidth() - C6514d.m23592a(getContext(), 35.0f));
        this.f57855c.y = (int) C6514d.m23592a(getContext(), 380.0f);
        this.f57853a.addView(this, this.f57855c);
    }

    public void setOnFeituMirrFloatViewListener(InterfaceC16189c onFeituMirrFloatViewListener) {
        this.f57856d = onFeituMirrFloatViewListener;
    }

    public FeituMirrShowFloatView(Context context) {
        super(context);
        m62585b();
    }

    /* renamed from: b */
    public final void m62585b() {
        this.f57853a = (WindowManager) getContext().getSystemService("window");
        this.f57855c = new WindowManager.LayoutParams();
        LayoutInflater.from(getContext()).inflate(C8207R.layout.view_feitu_float_show, this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f57854b == null) {
            this.f57854b = new C16188b();
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.wifi.STATE_CHANGE");
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        getContext().registerReceiver(this.f57854b, intentFilter);
        setKeepScreenOn(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f57854b != null) {
            getContext().unregisterReceiver(this.f57854b);
            this.f57854b = null;
        }
        setKeepScreenOn(false);
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent event) {
        InterfaceC16189c interfaceC16189c;
        this.f57861i = event.getRawX();
        this.f57862j = event.getRawY();
        int action = event.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    float f11 = this.f57861i - this.f57857e;
                    float f12 = this.f57862j - this.f57858f;
                    if (f11 < 0.0f) {
                        f11 = 0.0f;
                    }
                    float f13 = this.f57863k;
                    if (f11 > f13) {
                        f11 = f13;
                    }
                    if (f12 < 0.0f) {
                        f12 = 0.0f;
                    }
                    float f14 = this.f57864l;
                    if (f12 > f14) {
                        f12 = f14;
                    }
                    WindowManager.LayoutParams layoutParams = this.f57855c;
                    layoutParams.x = (int) f11;
                    layoutParams.y = (int) f12;
                    this.f57853a.updateViewLayout(this, layoutParams);
                }
            } else if (Math.abs(this.f57861i - this.f57859g) < 4.0f && Math.abs(this.f57862j - this.f57860h) < 4.0f && (interfaceC16189c = this.f57856d) != null) {
                interfaceC16189c.mo62586a();
            }
        } else {
            this.f57857e = event.getX();
            this.f57858f = event.getY();
            this.f57859g = event.getRawX();
            this.f57860h = event.getRawY();
            this.f57853a.getDefaultDisplay().getRealSize(new Point());
            this.f57863k = r0.x - getWidth();
            this.f57864l = r0.y - getHeight();
        }
        this.f57861i = event.getRawX();
        this.f57862j = event.getRawY();
        return true;
    }
}
