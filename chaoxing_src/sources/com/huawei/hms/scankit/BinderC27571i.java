package com.huawei.hms.scankit;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Log;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.huawei.hms.feature.DynamicModuleInitializer;
import com.huawei.hms.feature.dynamic.IObjectWrapper;
import com.huawei.hms.feature.dynamic.ObjectWrapper;
import com.huawei.hms.scankit.p319p.C27662i8;
import com.huawei.hms.scankit.p319p.C27718o4;
import com.huawei.hms.scankit.p319p.C27795w7;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class BinderC27571i extends BinderC27567e {

    /* renamed from: A */
    protected ViewfinderView f103838A;

    /* renamed from: B */
    protected ImageView f103839B;

    /* renamed from: C */
    private ImageView f103840C;

    /* renamed from: D */
    private TextView f103841D;

    /* renamed from: E */
    private IObjectWrapper f103842E;

    /* renamed from: F */
    private RelativeLayout f103843F;

    /* renamed from: G */
    private int f103844G;

    /* renamed from: H */
    private int f103845H;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.i$a */
    public class a implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a */
        final /* synthetic */ RelativeLayout f103846a;

        public a(RelativeLayout relativeLayout) {
            this.f103846a = relativeLayout;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (BinderC27571i.this.f103844G == this.f103846a.getHeight() || BinderC27571i.this.f103845H == this.f103846a.getWidth()) {
                return;
            }
            BinderC27571i.this.f103844G = this.f103846a.getHeight();
            BinderC27571i.this.f103845H = this.f103846a.getWidth();
            BinderC27571i.this.m110987p();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.huawei.hms.scankit.i$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            View.OnClickListener onClickListener = BinderC27571i.this.f103792i;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.huawei.hms.scankit.i$c */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (view.isSelected()) {
                BinderC27571i.this.m110957f();
                BinderC27571i.this.m110986o();
                BinderC27571i.this.f103840C.setContentDescription(BinderC27571i.this.f103840C.getResources().getString(C27555R.string.scankit_light));
            } else {
                BinderC27571i.this.m110958g();
                view.setSelected(true);
                BinderC27571i.this.f103841D.setText(C27555R.string.scankit_light_off);
                BinderC27571i.this.f103840C.setContentDescription(BinderC27571i.this.f103840C.getResources().getString(C27555R.string.scankit_light_off));
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public BinderC27571i(Context context, int i11, IObjectWrapper iObjectWrapper, boolean z11, boolean z12) {
        super(context, i11, null, iObjectWrapper, z11, false, z12);
        this.f103844G = 0;
        this.f103845H = 0;
        this.f103842E = iObjectWrapper;
        this.f103786c = context;
        this.f103785b = i11;
        this.f103799p = z11;
        this.f103797n = new Rect(-1, -1, -1, -1);
        this.f103802s = z12;
    }

    /* renamed from: n */
    private boolean m110985n() {
        return this.f103786c.getResources().getDisplayMetrics().widthPixels > 1990 && this.f103786c.getResources().getDisplayMetrics().widthPixels < 2300 && this.f103786c.getResources().getDisplayMetrics().heightPixels > 2190 && this.f103786c.getResources().getDisplayMetrics().heightPixels < 2600;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public void m110986o() {
        ImageView imageView = this.f103840C;
        if (imageView != null) {
            imageView.setSelected(false);
        }
        TextView textView = this.f103841D;
        if (textView != null) {
            textView.setText(C27555R.string.scankit_light);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public void m110987p() {
        if ((C27795w7.m112324f(this.f103786c) && C27795w7.m112314b((Activity) this.f103786c)) || this.f103843F == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.f103843F.getLayoutParams().width, this.f103843F.getLayoutParams().height);
        layoutParams.setMargins(0, m110991m(), 0, 0);
        this.f103843F.setLayoutParams(layoutParams);
    }

    @Override // com.huawei.hms.scankit.BinderC27567e
    /* renamed from: c */
    public void mo110954c() {
        super.mo110954c();
        C27718o4.m111794d("Scankit", "initlight mIsContains " + this.f103793j);
        if (!this.f103793j && this.f103803t && C27795w7.m112301a(this.f103786c)) {
            C27718o4.m111794d("Scankit", "initlight open");
            this.f103806w.setVisibility(0);
        }
    }

    @Override // com.huawei.hms.scankit.BinderC27567e
    /* renamed from: d */
    public ProviderRemoteView mo110955d() {
        return new ProviderRemoteView(DynamicModuleInitializer.getContext() == null ? this.f103786c : DynamicModuleInitializer.getContext(), false);
    }

    @Override // com.huawei.hms.scankit.BinderC27567e
    /* renamed from: e */
    public void mo110956e() {
        ProviderRemoteView providerRemoteViewMo110955d = mo110955d();
        this.f103787d = providerRemoteViewMo110955d;
        this.f103843F = (RelativeLayout) providerRemoteViewMo110955d.findViewById(C27555R.id.scan_title);
        m110987p();
        RelativeLayout relativeLayout = (RelativeLayout) this.f103787d.findViewById(C27555R.id.scan_parent_view);
        if (relativeLayout != null) {
            relativeLayout.getViewTreeObserver().addOnGlobalLayoutListener(new a(relativeLayout));
        }
        this.f103788e = (TextureView) this.f103787d.findViewById(C27555R.id.surfaceView);
        this.f103838A = (ViewfinderView) this.f103787d.findViewById(C27555R.id.viewfinderView);
        C27561b c27561b = new C27561b(this.f103786c, this.f103788e, this.f103838A, this.f103797n, this.f103785b, this.f103842E, this.f103799p, "DefaultView", false);
        this.f103789f = c27561b;
        c27561b.m110887b(this.f103802s);
        ImageView imageView = (ImageView) this.f103787d.findViewById(C27555R.id.img_btn);
        this.f103839B = imageView;
        imageView.setOnClickListener(new b());
        this.f103806w = (LinearLayout) this.f103787d.findViewById(C27555R.id.flash_light_ll);
        this.f103840C = (ImageView) this.f103787d.findViewById(C27555R.id.ivFlash);
        mo110954c();
        this.f103840C.setOnClickListener(new c());
        this.f103841D = (TextView) this.f103787d.findViewById(C27555R.id.flash_light_text);
        m110949a((Point) null, true);
        mo110976j();
        m110989k();
    }

    @Override // com.huawei.hms.scankit.BinderC27567e, com.huawei.hms.hmsscankit.api.IRemoteViewDelegate
    public IObjectWrapper getView() {
        return ObjectWrapper.wrap(this.f103787d);
    }

    /* renamed from: i */
    public void m110988i() {
        RelativeLayout relativeLayout = (RelativeLayout) this.f103787d.findViewById(C27555R.id.scan_parent_view);
        this.f103806w = new LinearLayout(this.f103786c);
        C27718o4.m111794d("Scankit", "initlight adJustLightLayout open");
        this.f103806w.setVisibility(0);
        this.f103806w.setOrientation(1);
        ViewGroup viewGroup = (ViewGroup) this.f103840C.getParent();
        viewGroup.removeView(this.f103840C);
        viewGroup.removeView(this.f103841D);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = C27662i8.m111503a(this.f103786c, 6);
        this.f103806w.setGravity(16);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(C27662i8.m111503a(this.f103786c, 214), -1);
        layoutParams2.addRule(11);
        layoutParams2.addRule(15);
        LinearLayout linearLayout = new LinearLayout(this.f103786c);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.setMargins(C27662i8.m111503a(this.f103786c, 24), 0, C27662i8.m111503a(this.f103786c, 24), 0);
        linearLayout.setLayoutParams(layoutParams3);
        linearLayout.setGravity(16);
        linearLayout.setOrientation(1);
        ((LinearLayout.LayoutParams) this.f103840C.getLayoutParams()).setMargins(0, 0, 0, 0);
        linearLayout.addView(this.f103840C);
        linearLayout.addView(this.f103841D, layoutParams);
        this.f103806w.addView(linearLayout);
        relativeLayout.addView(this.f103806w, layoutParams2);
    }

    /* renamed from: k */
    public void m110989k() {
        ViewGroup.LayoutParams layoutParams = this.f103806w.getLayoutParams();
        Context context = this.f103786c;
        if (context == null || context.getResources() == null || this.f103786c.getResources().getDisplayMetrics() == null || !m110985n() || !(layoutParams instanceof FrameLayout.LayoutParams)) {
            return;
        }
        ((FrameLayout.LayoutParams) layoutParams).bottomMargin = 150;
        this.f103806w.setLayoutParams(layoutParams);
    }

    /* renamed from: m */
    public int m110991m() {
        int identifier;
        Context context = this.f103786c;
        if (context == null || context.getResources() == null || (identifier = this.f103786c.getResources().getIdentifier("status_bar_height", "dimen", "android")) <= 0) {
            return 0;
        }
        return this.f103786c.getResources().getDimensionPixelSize(identifier);
    }

    @Override // com.huawei.hms.scankit.BinderC27567e, com.huawei.hms.hmsscankit.api.IRemoteViewDelegate
    public void onResume() {
        C27561b c27561b = this.f103789f;
        if (c27561b.f103703i == null) {
            c27561b.f103703i = this.f103788e;
        }
        c27561b.m110894f();
        m110986o();
        SensorManager sensorManager = this.f103791h;
        sensorManager.registerListener(this, sensorManager.getDefaultSensor(5), 2);
    }

    /* renamed from: j */
    public void mo110976j() {
        if (Locale.getDefault() != null && C27795w7.m112320d()) {
            TextView textView = (TextView) this.f103787d.findViewById(C27555R.id.title_scan);
            ImageView imageView = (ImageView) this.f103787d.findViewById(C27555R.id.back_img_in);
            if (imageView != null) {
                imageView.setRotation(180.0f);
            }
            if (textView != null) {
                ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
                if (layoutParams instanceof RelativeLayout.LayoutParams) {
                    RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                    layoutParams2.addRule(1, C27555R.id.img_btn);
                    layoutParams2.rightMargin = 200;
                    textView.setLayoutParams(layoutParams);
                }
            }
            m110989k();
        }
    }

    /* renamed from: l */
    public int m110990l() {
        int iM110991m = m110991m();
        Context context = this.f103786c;
        if (context != null && context.getResources() != null) {
            try {
                int identifier = this.f103786c.getResources().getIdentifier("hw_multiwindow_height_of_drag_bar", "dimen", "androidhwext");
                if (identifier > 0) {
                    return this.f103786c.getResources().getDimensionPixelSize(identifier);
                }
            } catch (Exception e11) {
                Log.e("IRemoteViewDelegateImpl", "getMultiWindowDragBarHeight exception: " + e11.getMessage());
            }
        }
        return iM110991m;
    }

    @Override // com.huawei.hms.scankit.BinderC27567e, com.huawei.hms.hmsscankit.api.IRemoteViewDelegate
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.huawei.hms.scankit.BinderC27567e, com.huawei.hms.hmsscankit.api.IRemoteViewDelegate
    public void setOnClickListener(IObjectWrapper iObjectWrapper) {
        this.f103792i = (View.OnClickListener) ObjectWrapper.unwrap(iObjectWrapper);
    }

    @Override // com.huawei.hms.scankit.BinderC27567e, com.huawei.hms.hmsscankit.api.IRemoteViewDelegate
    public void turnOffLight() throws RemoteException {
    }

    @Override // com.huawei.hms.scankit.BinderC27567e, com.huawei.hms.hmsscankit.api.IRemoteViewDelegate
    public void turnOnLight() throws RemoteException {
    }

    @Override // com.huawei.hms.scankit.BinderC27567e, android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i11) {
    }
}
