package com.umeng.message.proguard;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.umeng.message.push.C31318R;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.q2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class DialogC31211q2 extends Dialog {

    /* renamed from: a */
    public final C31214q5 f120161a;

    /* renamed from: b */
    public final ImageView f120162b;

    /* renamed from: c */
    public final C31107g8 f120163c;

    /* renamed from: d */
    public final LinearLayout f120164d;

    /* renamed from: e */
    public int f120165e;

    /* renamed from: f */
    public Bitmap f120166f;

    /* renamed from: g */
    public ViewOnClickListenerC31206p8 f120167g;

    public DialogC31211q2(Activity activity, C31107g8 c31107g8) {
        View viewMo126737b;
        boolean z11;
        super(activity);
        boolean z12 = true;
        requestWindowFeature(1);
        Window window = getWindow();
        if (window != null) {
            window.addFlags(Integer.MIN_VALUE);
            window.clearFlags(67108864);
            window.setStatusBarColor(0);
            window.getDecorView().setSystemUiVisibility(1280);
        }
        C31214q5 c31214q5 = new C31214q5(activity);
        this.f120161a = c31214q5;
        setContentView(c31214q5);
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        this.f120163c = c31107g8;
        View.inflate(activity, C31318R.layout.umeng_p_interstitial_layout, c31214q5);
        LinearLayout linearLayout = (LinearLayout) findViewById(C31318R.id.um_interstitial_content);
        this.f120164d = linearLayout;
        ViewGroup viewGroup = (ViewGroup) findViewById(C31318R.id.um_interstitial_frame);
        AbstractC31110h0 abstractC31110h0 = c31107g8.f119926b;
        if (abstractC31110h0 != null) {
            viewMo126737b = abstractC31110h0.mo126737b();
        } else {
            viewMo126737b = null;
        }
        viewGroup.addView(viewMo126737b, 0);
        C31119h9 c31119h9 = c31107g8.f119925a;
        ImageView imageView = (ImageView) findViewById(C31318R.id.um_interstitial_iv_logo);
        if (imageView != null) {
            imageView.setVisibility(8);
            String strOptString = c31119h9.f119945b.optString("icon");
            if (!TextUtils.isEmpty(strOptString)) {
                AbstractC31172m7.m126776b(new RunnableC31215q6(activity.getApplicationContext(), strOptString, new WeakReference(new C31210q1(this, imageView))));
            }
        }
        TextView textView = (TextView) findViewById(C31318R.id.um_interstitial_tv_title);
        if (textView != null) {
            String strOptString2 = c31119h9.f119945b.optString("title");
            if (TextUtils.isEmpty(strOptString2)) {
                textView.setVisibility(8);
                z11 = false;
            } else {
                textView.setVisibility(0);
                textView.setText(strOptString2);
                z11 = true;
            }
        } else {
            z11 = false;
        }
        TextView textView2 = (TextView) findViewById(C31318R.id.um_interstitial_tv_content);
        if (textView2 != null) {
            String strOptString3 = c31119h9.f119945b.optString("content");
            if (TextUtils.isEmpty(strOptString3)) {
                textView2.setVisibility(8);
                z12 = z11;
            } else {
                textView2.setVisibility(0);
                textView2.setText(strOptString3);
            }
        } else {
            z12 = z11;
        }
        findViewById(C31318R.id.um_interstitial_bottom).setVisibility(z12 ? 0 : 8);
        this.f120162b = (ImageView) findViewById(C31318R.id.um_interstitial_iv_close);
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -1;
            attributes.alpha = 1.0f;
            attributes.dimAmount = 0.6f;
            window.setAttributes(attributes);
        }
        this.f120165e = activity.getResources().getConfiguration().orientation;
        AbstractC31110h0 abstractC31110h02 = c31107g8.f119926b;
        if (abstractC31110h02 != null) {
            abstractC31110h02.mo126740f();
        }
        AbstractC31110h0 abstractC31110h03 = c31107g8.f119926b;
        linearLayout.getLayoutParams().width = (abstractC31110h03 != null ? abstractC31110h03.mo126737b() : null).getLayoutParams().width;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        try {
            super.dismiss();
        } catch (Throwable th2) {
            C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("Interstitial"), AbstractC31242t0.m126822a(Log.getStackTraceString(th2)));
        }
        try {
            Bitmap bitmap = this.f120166f;
            if (bitmap != null && !bitmap.isRecycled()) {
                this.f120166f.recycle();
            }
        } catch (Throwable unused) {
        }
        this.f120166f = null;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z11) {
        super.onWindowFocusChanged(z11);
        C31157l3 c31157l3 = C31157l3.f120051d;
        Activity ownerActivity = getOwnerActivity();
        if (z11) {
            c31157l3.mo126691c(ownerActivity);
        } else {
            c31157l3.mo126690b(ownerActivity);
        }
    }

    @Override // android.app.Dialog
    public final void show() {
        try {
            super.show();
        } catch (Throwable th2) {
            C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("Interstitial"), AbstractC31242t0.m126822a(Log.getStackTraceString(th2)));
        }
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
    }
}
