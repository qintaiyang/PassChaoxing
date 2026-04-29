package com.huawei.hms.scankit;

import android.app.Activity;
import android.app.UiModeManager;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.huawei.hms.feature.DynamicModuleInitializer;
import com.huawei.hms.feature.dynamic.IObjectWrapper;
import com.huawei.hms.scankit.drawable.ScanDrawable;
import com.huawei.hms.scankit.p319p.C27662i8;
import com.huawei.hms.scankit.p319p.C27795w7;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.huawei.hms.scankit.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ViewOnClickListenerC27570h extends BinderC27571i implements View.OnClickListener {

    /* renamed from: I */
    private ScanDrawable f103816I;

    /* renamed from: J */
    private ImageView f103817J;

    /* renamed from: K */
    private ImageView f103818K;

    /* renamed from: L */
    private ImageView f103819L;

    /* renamed from: M */
    private ImageView f103820M;

    /* renamed from: N */
    private ImageView f103821N;

    /* renamed from: O */
    private RelativeLayout f103822O;

    /* renamed from: P */
    private LinearLayout f103823P;

    /* renamed from: Q */
    private LinearLayout f103824Q;

    /* renamed from: R */
    private LinearLayout f103825R;

    /* renamed from: S */
    private LinearLayout f103826S;

    /* renamed from: T */
    private int f103827T;

    /* renamed from: U */
    private int f103828U;

    /* renamed from: V */
    private LinearLayout f103829V;

    /* renamed from: W */
    private TextView f103830W;

    /* renamed from: X */
    private TextView f103831X;

    /* renamed from: Y */
    private TextView f103832Y;

    /* renamed from: Z */
    private TextView f103833Z;

    /* renamed from: a0 */
    private LinearLayout f103834a0;

    /* renamed from: b0 */
    private boolean f103835b0;

    /* renamed from: c0 */
    private boolean f103836c0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.h$a */
    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            Rect rect = new Rect();
            Context context = ViewOnClickListenerC27570h.this.f103786c;
            if (context == null) {
                return;
            }
            ((Activity) context).getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
            if (C27795w7.m112317c((Activity) ViewOnClickListenerC27570h.this.f103786c)) {
                return;
            }
            int width = ((Activity) ViewOnClickListenerC27570h.this.f103786c).getWindow().getDecorView().getRootView().getWidth() - rect.right;
            if (!C27795w7.m112320d()) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) ViewOnClickListenerC27570h.this.f103826S.getLayoutParams();
                if (width != 0) {
                    if (layoutParams.getMarginEnd() != C27662i8.m111503a(ViewOnClickListenerC27570h.this.f103786c, r2.f103827T - 12)) {
                        layoutParams.setMarginEnd(C27662i8.m111503a(ViewOnClickListenerC27570h.this.f103786c, r1.f103827T - 12));
                        return;
                    }
                    return;
                }
                if (layoutParams.getMarginEnd() != C27662i8.m111503a(ViewOnClickListenerC27570h.this.f103786c, r2.f103827T - 12) + C27662i8.m111502a(ViewOnClickListenerC27570h.this.f103786c)) {
                    layoutParams.setMarginEnd(C27662i8.m111503a(ViewOnClickListenerC27570h.this.f103786c, r1.f103827T - 12) + C27662i8.m111502a(ViewOnClickListenerC27570h.this.f103786c));
                    return;
                }
                return;
            }
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) ViewOnClickListenerC27570h.this.f103822O.getLayoutParams();
            RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) ViewOnClickListenerC27570h.this.f103834a0.getLayoutParams();
            if (width != 0) {
                if (layoutParams2.getMarginStart() != C27662i8.m111503a(ViewOnClickListenerC27570h.this.f103786c, r3.f103827T - 12)) {
                    layoutParams2.setMarginStart(C27662i8.m111503a(ViewOnClickListenerC27570h.this.f103786c, r1.f103827T - 12));
                }
                if (layoutParams3.getMarginStart() != C27662i8.m111503a(ViewOnClickListenerC27570h.this.f103786c, r1.f103827T - 12)) {
                    layoutParams3.setMarginStart(C27662i8.m111503a(ViewOnClickListenerC27570h.this.f103786c, r0.f103827T - 12));
                    return;
                }
                return;
            }
            if (layoutParams2.getMarginStart() != C27662i8.m111503a(ViewOnClickListenerC27570h.this.f103786c, r3.f103827T - 12) + C27662i8.m111502a(ViewOnClickListenerC27570h.this.f103786c)) {
                layoutParams2.setMarginStart(C27662i8.m111503a(ViewOnClickListenerC27570h.this.f103786c, r1.f103827T - 12) + C27662i8.m111502a(ViewOnClickListenerC27570h.this.f103786c));
            }
            if (layoutParams3.getMarginStart() != C27662i8.m111503a(ViewOnClickListenerC27570h.this.f103786c, r1.f103827T - 12) + C27662i8.m111502a(ViewOnClickListenerC27570h.this.f103786c)) {
                layoutParams3.setMarginStart(C27662i8.m111503a(ViewOnClickListenerC27570h.this.f103786c, r0.f103827T - 12) + C27662i8.m111502a(ViewOnClickListenerC27570h.this.f103786c));
            }
        }
    }

    /* renamed from: q */
    private void m110970q() {
        ((RelativeLayout.LayoutParams) this.f103823P.getLayoutParams()).setMarginStart(C27662i8.m111503a(this.f103786c, this.f103827T - 12));
        ((RelativeLayout.LayoutParams) this.f103824Q.getLayoutParams()).setMarginEnd(C27662i8.m111503a(this.f103786c, this.f103827T - 12));
        ((RelativeLayout.LayoutParams) this.f103825R.getLayoutParams()).setMarginStart(C27662i8.m111503a(this.f103786c, this.f103827T - 12));
        ((RelativeLayout.LayoutParams) this.f103826S.getLayoutParams()).setMarginEnd(C27662i8.m111503a(this.f103786c, this.f103827T - 12));
    }

    /* renamed from: r */
    private void m110971r() {
        Context context = this.f103786c;
        if (context instanceof Activity) {
            ((Activity) context).finish();
        }
    }

    /* renamed from: s */
    private void m110972s() {
        this.f103787d.findViewById(C27555R.id.scan_title_landscape).setVisibility(8);
        this.f103787d.findViewById(C27555R.id.scan_title).setVisibility(0);
    }

    /* renamed from: t */
    private void m110973t() {
        int currentModeType = ((UiModeManager) ((Activity) this.f103786c).getSystemService("uimode")).getCurrentModeType();
        if (currentModeType == 3) {
            this.f103827T = 32;
            return;
        }
        if (currentModeType == 4) {
            this.f103827T = 48;
        } else if (currentModeType != 6) {
            this.f103827T = 24;
        } else {
            this.f103827T = 26;
        }
    }

    /* renamed from: u */
    private void m110974u() {
        if (Build.VERSION.SDK_INT >= 24) {
            Context context = this.f103786c;
            Display defaultDisplay = (context instanceof Activity ? ((Activity) context).getWindowManager() : (WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            if (defaultDisplay.getWidth() < (C27795w7.m112317c((Activity) this.f103786c) ? point.x : point.y)) {
                m110972s();
            } else {
                m110975v();
            }
        }
    }

    /* renamed from: v */
    private void m110975v() {
        this.f103829V.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f103822O.getLayoutParams();
        layoutParams.setMargins(0, m110990l(), 0, 0);
        this.f103822O.setLayoutParams(layoutParams);
        this.f103787d.findViewById(C27555R.id.scan_title_landscape).setVisibility(0);
        this.f103787d.findViewById(C27555R.id.scan_title).setVisibility(8);
    }

    @Override // com.huawei.hms.scankit.BinderC27571i, com.huawei.hms.scankit.BinderC27567e
    /* renamed from: d */
    public ProviderRemoteView mo110955d() {
        return new ProviderRemoteView(DynamicModuleInitializer.getContext() == null ? this.f103786c : DynamicModuleInitializer.getContext(), false, false);
    }

    @Override // com.huawei.hms.scankit.BinderC27571i, com.huawei.hms.scankit.BinderC27567e
    /* renamed from: e */
    public void mo110956e() {
        super.mo110956e();
        this.f103789f.m110891c(this.f103836c0);
        this.f103817J = (ImageView) this.f103787d.findViewById(C27555R.id.ivScan);
        this.f103818K = (ImageView) this.f103787d.findViewById(C27555R.id.back_img_in);
        this.f103819L = (ImageView) this.f103787d.findViewById(C27555R.id.img_btn);
        this.f103820M = (ImageView) this.f103787d.findViewById(C27555R.id.scankit_back_img_in_land);
        this.f103821N = (ImageView) this.f103787d.findViewById(C27555R.id.scankit_img_btn_in_land);
        this.f103822O = (RelativeLayout) this.f103787d.findViewById(C27555R.id.scan_title_landscape);
        this.f103823P = (LinearLayout) this.f103787d.findViewById(C27555R.id.back_layout);
        this.f103824Q = (LinearLayout) this.f103787d.findViewById(C27555R.id.gallery_Layout);
        this.f103825R = (LinearLayout) this.f103787d.findViewById(C27555R.id.back_layout_landscape);
        this.f103826S = (LinearLayout) this.f103787d.findViewById(C27555R.id.gallery_Layout_landscape);
        this.f103829V = (LinearLayout) this.f103787d.findViewById(C27555R.id.scan_title_layout);
        this.f103830W = (TextView) this.f103787d.findViewById(C27555R.id.title_scan);
        this.f103831X = (TextView) this.f103787d.findViewById(C27555R.id.title_scan_level_two);
        this.f103832Y = (TextView) this.f103787d.findViewById(C27555R.id.scankit_title_scan_land);
        this.f103833Z = (TextView) this.f103787d.findViewById(C27555R.id.scankit_title_scan_land_level_two);
        this.f103834a0 = (LinearLayout) this.f103787d.findViewById(C27555R.id.scanLayout);
        this.f103823P.setOnClickListener(this);
        this.f103824Q.setOnClickListener(this);
        this.f103818K.setOnClickListener(this);
        this.f103819L.setOnClickListener(this);
        this.f103820M.setOnClickListener(this);
        this.f103821N.setOnClickListener(this);
        this.f103825R.setOnClickListener(this);
        this.f103826S.setOnClickListener(this);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f103829V.getLayoutParams();
        layoutParams.setMargins(0, C27662i8.m111503a(this.f103786c, 80) + C27795w7.m112319d(this.f103786c), 0, 0);
        layoutParams.addRule(6);
        this.f103829V.setLayoutParams(layoutParams);
        this.f103829V.bringToFront();
        this.f103829V.setVisibility(0);
        m110973t();
        m110970q();
        if (this.f103828U == 0) {
            this.f103830W.setText(C27555R.string.scankit_title_all);
            TextView textView = this.f103830W;
            textView.setContentDescription(textView.getResources().getString(C27555R.string.scankit_title_all));
            this.f103831X.setText(C27555R.string.scankit_title_all_level_two);
            this.f103832Y.setText(C27555R.string.scankit_title_all);
            TextView textView2 = this.f103832Y;
            textView2.setContentDescription(textView2.getResources().getString(C27555R.string.scankit_title_all));
            this.f103833Z.setText(C27555R.string.scankit_title_all_level_two);
        } else {
            this.f103830W.setText(C27555R.string.scankit_title_qr);
            TextView textView3 = this.f103830W;
            textView3.setContentDescription(textView3.getResources().getString(C27555R.string.scankit_title_qr));
            this.f103831X.setText(C27555R.string.scankit_title_qr_level_two);
            this.f103832Y.setText(C27555R.string.scankit_title_qr);
            TextView textView4 = this.f103832Y;
            textView4.setContentDescription(textView4.getResources().getString(C27555R.string.scankit_title_qr));
            this.f103833Z.setText(C27555R.string.scankit_title_qr_level_two);
        }
        this.f103833Z.bringToFront();
        try {
            ImageView imageView = this.f103817J;
            if (imageView != null) {
                ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                if (C27662i8.m111504b(this.f103786c).x > C27662i8.m111503a(this.f103786c, 520)) {
                    layoutParams2.width = C27662i8.m111504b(this.f103786c).x / 2;
                } else {
                    layoutParams2.width = C27662i8.m111504b(this.f103786c).x;
                }
                this.f103817J.setLayoutParams(layoutParams2);
                ScanDrawable scanDrawable = new ScanDrawable(this.f103786c.getResources());
                this.f103816I = scanDrawable;
                this.f103817J.setImageDrawable(scanDrawable);
            }
            if (!C27795w7.m112328j(this.f103786c)) {
                if (C27795w7.m112317c((Activity) this.f103786c)) {
                    m110972s();
                } else {
                    m110974u();
                }
                if (C27795w7.m112324f(this.f103786c) && !C27795w7.m112314b((Activity) this.f103786c) && !C27795w7.m112326h(this.f103786c)) {
                    if (C27795w7.m112323f()) {
                        m110974u();
                    } else {
                        m110975v();
                    }
                }
            }
            if (C27795w7.m112324f(this.f103786c)) {
                LinearLayout linearLayout = (LinearLayout) this.f103787d.findViewById(C27555R.id.scan_title_layout);
                RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) linearLayout.getLayoutParams();
                if (C27795w7.m112314b((Activity) this.f103786c)) {
                    layoutParams3.setMargins(0, C27662i8.m111503a(this.f103786c, 80), 0, 0);
                    layoutParams3.addRule(10);
                } else if (!C27795w7.m112326h(this.f103786c)) {
                    if (C27795w7.m112323f()) {
                        layoutParams3.setMargins(0, C27662i8.m111503a(this.f103786c, 80), 0, 0);
                        layoutParams3.addRule(10);
                    } else {
                        layoutParams3.setMargins(0, C27662i8.m111503a(this.f103786c, 0), 0, 0);
                        layoutParams3.addRule(12);
                    }
                }
                linearLayout.setLayoutParams(layoutParams3);
                linearLayout.bringToFront();
            }
            if (!C27795w7.m112317c((Activity) this.f103786c) && C27795w7.m112329k(this.f103786c) && !C27795w7.m112328j(this.f103786c) && !C27795w7.m112324f(this.f103786c)) {
                if (Locale.getDefault() == null || !C27795w7.m112320d()) {
                    ((RelativeLayout.LayoutParams) this.f103826S.getLayoutParams()).setMarginEnd(C27662i8.m111503a(this.f103786c, this.f103827T - 12) + C27662i8.m111502a(this.f103786c));
                } else {
                    RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) this.f103822O.getLayoutParams();
                    layoutParams4.setMarginEnd(C27662i8.m111503a(this.f103786c, 0));
                    layoutParams4.setMarginStart(C27662i8.m111503a(this.f103786c, this.f103827T - 12) + C27662i8.m111502a(this.f103786c));
                    RelativeLayout.LayoutParams layoutParams5 = (RelativeLayout.LayoutParams) this.f103834a0.getLayoutParams();
                    layoutParams5.setMarginEnd(C27662i8.m111503a(this.f103786c, 0));
                    layoutParams5.setMarginStart(C27662i8.m111503a(this.f103786c, this.f103827T - 12) + C27662i8.m111502a(this.f103786c));
                }
            }
            if (!C27795w7.m112317c((Activity) this.f103786c) && C27795w7.m112327i(this.f103786c) && this.f103803t && this.f103835b0) {
                m110988i();
            }
        } catch (NullPointerException unused) {
            Log.e("scankitSDk", "initView: NullPoint");
        } catch (RuntimeException unused2) {
            Log.e("scankitSDk", "initView: Exception");
        }
        ((RelativeLayout) this.f103787d.findViewById(C27555R.id.scan_parent_view)).getViewTreeObserver().addOnGlobalLayoutListener(new a());
        if (this.f103835b0) {
            return;
        }
        this.f103817J.setVisibility(8);
    }

    public ViewOnClickListenerC27570h(Context context, int i11, IObjectWrapper iObjectWrapper, boolean z11, boolean z12, int i12, boolean z13, boolean z14) {
        super(context, i11, iObjectWrapper, z11, z12);
        this.f103827T = 24;
        this.f103828U = i12;
        this.f103835b0 = z13;
        this.f103836c0 = z14;
    }

    @Override // com.huawei.hms.scankit.BinderC27571i
    /* renamed from: j */
    public void mo110976j() {
        if (Locale.getDefault() != null && C27795w7.m112320d()) {
            this.f103818K = (ImageView) this.f103787d.findViewById(C27555R.id.back_img_in);
            this.f103820M = (ImageView) this.f103787d.findViewById(C27555R.id.scankit_back_img_in_land);
            ImageView imageView = this.f103818K;
            if (imageView != null) {
                imageView.setImageResource(C27555R.drawable.scankit_ic_back_mirroring);
                this.f103820M.setImageResource(C27555R.drawable.scankit_ic_back_mirroring);
            }
            m110989k();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view.getId() == C27555R.id.back_layout) {
            m110971r();
        }
        if (view.getId() == C27555R.id.back_layout_landscape) {
            m110971r();
        }
        if (view.getId() == C27555R.id.back_img_in) {
            m110971r();
        }
        if (view.getId() == C27555R.id.scankit_back_img_in_land) {
            m110971r();
        }
        if (view.getId() == C27555R.id.gallery_Layout) {
            this.f103792i.onClick(view);
        }
        if (view.getId() == C27555R.id.gallery_Layout_landscape) {
            this.f103792i.onClick(view);
        }
        if (view.getId() == C27555R.id.scankit_img_btn_in_land) {
            this.f103792i.onClick(view);
        }
        if (view.getId() == C27555R.id.img_btn) {
            this.f103792i.onClick(view);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.huawei.hms.scankit.BinderC27567e, com.huawei.hms.hmsscankit.api.IRemoteViewDelegate
    public void onStart() {
        super.onStart();
        if (this.f103835b0) {
            ScanDrawable scanDrawable = this.f103816I;
            if (scanDrawable == null) {
                ScanDrawable scanDrawable2 = new ScanDrawable(this.f103786c.getResources());
                this.f103816I = scanDrawable2;
                this.f103817J.setImageDrawable(scanDrawable2);
                this.f103816I.start();
                return;
            }
            if (!scanDrawable.isRunning()) {
                this.f103816I.start();
            }
        }
    }

    @Override // com.huawei.hms.scankit.BinderC27567e, com.huawei.hms.hmsscankit.api.IRemoteViewDelegate
    public void onStop() {
        ScanDrawable scanDrawable;
        super.onStop();
        if (this.f103835b0 && (scanDrawable = this.f103816I) != null && scanDrawable.isRunning()) {
            this.f103816I.stop();
        }
    }
}
