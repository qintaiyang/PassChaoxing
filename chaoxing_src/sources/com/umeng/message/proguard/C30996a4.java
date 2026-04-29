package com.umeng.message.proguard;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.commonsdk.utils.UMUtils;
import com.umeng.message.api.UPushInAppMessageHandler;
import com.umeng.message.common.UPLog;
import com.umeng.message.entity.UMessage;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.a4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C30996a4 {

    /* renamed from: a */
    public final C31252u f119684a;

    /* renamed from: b */
    public final C31241t f119685b;

    /* renamed from: c */
    public final ViewOnClickListenerC30994a2 f119686c;

    /* renamed from: d */
    public final int f119687d;

    /* JADX WARN: Removed duplicated region for block: B:27:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0118 A[Catch: all -> 0x00f9, TRY_ENTER, TryCatch #1 {all -> 0x00f9, blocks: (B:24:0x00df, B:32:0x0105, B:34:0x010f, B:39:0x0118, B:41:0x0122, B:43:0x0134), top: B:63:0x00df }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C30996a4(Activity activity, C31252u c31252u) {
        float f11;
        Bitmap bitmapDecodeResource;
        Bitmap bitmapDecodeResource2;
        int i11;
        int iM126667a;
        this.f119684a = c31252u;
        C31241t c31241t = new C31241t(activity, c31252u);
        this.f119685b = c31241t;
        c31241t.setClipChildren(false);
        c31241t.setClipToPadding(false);
        c31241t.setClickable(true);
        c31241t.setOnClickListener(new ViewOnClickListenerC30993a1(c31252u));
        ViewOnClickListenerC30994a2 viewOnClickListenerC30994a2 = new ViewOnClickListenerC30994a2(c31252u);
        this.f119686c = viewOnClickListenerC30994a2;
        c31241t.setDismissListener(viewOnClickListenerC30994a2);
        int iM126806a = AbstractC31222r2.m126806a(80.0f);
        this.f119687d = iM126806a;
        UPushInAppMessageHandler uPushInAppMessageHandler = AbstractC31283w8.f120324a.f120335k;
        if (uPushInAppMessageHandler != null) {
            try {
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, iM126806a);
                layoutParams.gravity = 17;
                View view = uPushInAppMessageHandler.getView(activity, c31252u.f120253a, layoutParams);
                if (view != null) {
                    if (view.getParent() != null) {
                        ((ViewGroup) view.getParent()).removeView(view);
                    }
                    int i12 = layoutParams.height;
                    if (i12 > 0 && i12 != iM126806a) {
                        this.f119687d = i12;
                    }
                    c31241t.setBackgroundColor(0);
                    c31241t.addView(view, layoutParams);
                    return;
                }
            } catch (Throwable th2) {
                UPLog.m126626e("Pop", "custom view error", th2);
            }
        }
        int iM126806a2 = AbstractC31222r2.m126806a(8.0f);
        float f12 = iM126806a2;
        this.f119685b.setElevation(f12);
        this.f119685b.setTranslationZ(f12);
        this.f119685b.setBackgroundDrawable(new ShapeDrawable(new C30995a3(iM126806a2)));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        linearLayout.setPadding(AbstractC31222r2.m126806a(12.0f), 0, AbstractC31222r2.m126806a(26.0f), 0);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams2.gravity = 16;
        linearLayout.setLayoutParams(layoutParams2);
        this.f119685b.addView(linearLayout);
        UMessage uMessage = c31252u.f120253a;
        try {
            if (uMessage.isLargeIconFromInternet()) {
                String largeIconUrl = uMessage.getLargeIconUrl();
                if (TextUtils.isEmpty(largeIconUrl)) {
                    f11 = 8.0f;
                    bitmapDecodeResource2 = null;
                } else {
                    f11 = 8.0f;
                    try {
                        bitmapDecodeResource2 = AbstractC31273v9.m126861a(new File(AbstractC31273v9.m126862a(activity), UMUtils.MD5(largeIconUrl)), AbstractC31222r2.m126806a(48.0f), AbstractC31222r2.m126806a(48.0f));
                    } catch (Throwable th3) {
                        th = th3;
                        UPLog.m126625e("Pop", th);
                        bitmapDecodeResource = null;
                        if (bitmapDecodeResource != null) {
                            ImageView imageView = new ImageView(activity);
                            int iM126806a3 = AbstractC31222r2.m126806a(48.0f);
                            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(Math.min(iM126806a3 * 2, (bitmapDecodeResource.getWidth() * iM126806a3) / bitmapDecodeResource.getHeight()), iM126806a3);
                            layoutParams3.gravity = 16;
                            layoutParams3.leftMargin = AbstractC31222r2.m126806a(4.0f);
                            linearLayout.addView(imageView, layoutParams3);
                            imageView.setImageDrawable(new C31263v(bitmapDecodeResource, AbstractC31222r2.m126806a(f11)));
                        }
                        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
                        layoutParams4.gravity = 16;
                        if (bitmapDecodeResource != null) {
                        }
                        LinearLayout linearLayout2 = new LinearLayout(activity);
                        linearLayout2.setOrientation(1);
                        linearLayout.addView(linearLayout2, layoutParams4);
                        TextView textView = new TextView(activity);
                        textView.setText(c31252u.f120253a.getTitle());
                        textView.setSingleLine();
                        textView.setMaxLines(1);
                        textView.setTypeface(Typeface.DEFAULT_BOLD);
                        textView.setTextColor(-14341836);
                        textView.setTextSize(2, 16.0f);
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        textView.setEllipsize(truncateAt);
                        linearLayout2.addView(textView);
                        TextView textView2 = new TextView(activity);
                        textView2.setText(c31252u.f120253a.getContent());
                        textView2.setTextColor(-14341836);
                        textView2.setSingleLine();
                        textView2.setMaxLines(1);
                        textView2.setTextSize(2, 14.0f);
                        textView2.setEllipsize(truncateAt);
                        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
                        layoutParams5.topMargin = AbstractC31222r2.m126806a(4.0f);
                        linearLayout2.addView(textView2, layoutParams5);
                        if (C31087f.f119887e.f119891d.f120046f) {
                        }
                    }
                }
                if (bitmapDecodeResource2 == null) {
                    String largeIconDrawableName = uMessage.getLargeIconDrawableName();
                    if (TextUtils.isEmpty(largeIconDrawableName)) {
                        iM126667a = -1;
                        if (iM126667a > 0) {
                        }
                    } else {
                        try {
                            iM126667a = C31034b5.m126667a(largeIconDrawableName);
                        } catch (Exception unused) {
                        }
                        if (iM126667a > 0) {
                            bitmapDecodeResource2 = NBSBitmapFactoryInstrumentation.decodeResource(activity.getResources(), iM126667a);
                        }
                    }
                }
                bitmapDecodeResource = (bitmapDecodeResource2 != null || (i11 = activity.getPackageManager().getPackageInfo(activity.getPackageName(), 0).applicationInfo.icon) <= 0) ? bitmapDecodeResource2 : NBSBitmapFactoryInstrumentation.decodeResource(activity.getResources(), i11);
            }
        } catch (Throwable th4) {
            th = th4;
            f11 = 8.0f;
        }
        if (bitmapDecodeResource != null && bitmapDecodeResource.getWidth() > 0 && bitmapDecodeResource.getHeight() > 0) {
            ImageView imageView2 = new ImageView(activity);
            int iM126806a32 = AbstractC31222r2.m126806a(48.0f);
            LinearLayout.LayoutParams layoutParams32 = new LinearLayout.LayoutParams(Math.min(iM126806a32 * 2, (bitmapDecodeResource.getWidth() * iM126806a32) / bitmapDecodeResource.getHeight()), iM126806a32);
            layoutParams32.gravity = 16;
            layoutParams32.leftMargin = AbstractC31222r2.m126806a(4.0f);
            linearLayout.addView(imageView2, layoutParams32);
            imageView2.setImageDrawable(new C31263v(bitmapDecodeResource, AbstractC31222r2.m126806a(f11)));
        }
        LinearLayout.LayoutParams layoutParams42 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams42.gravity = 16;
        if (bitmapDecodeResource != null) {
            layoutParams42.leftMargin = AbstractC31222r2.m126806a(10.0f);
        }
        LinearLayout linearLayout22 = new LinearLayout(activity);
        linearLayout22.setOrientation(1);
        linearLayout.addView(linearLayout22, layoutParams42);
        TextView textView3 = new TextView(activity);
        textView3.setText(c31252u.f120253a.getTitle());
        textView3.setSingleLine();
        textView3.setMaxLines(1);
        textView3.setTypeface(Typeface.DEFAULT_BOLD);
        textView3.setTextColor(-14341836);
        textView3.setTextSize(2, 16.0f);
        TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
        textView3.setEllipsize(truncateAt2);
        linearLayout22.addView(textView3);
        TextView textView22 = new TextView(activity);
        textView22.setText(c31252u.f120253a.getContent());
        textView22.setTextColor(-14341836);
        textView22.setSingleLine();
        textView22.setMaxLines(1);
        textView22.setTextSize(2, 14.0f);
        textView22.setEllipsize(truncateAt2);
        LinearLayout.LayoutParams layoutParams52 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams52.topMargin = AbstractC31222r2.m126806a(4.0f);
        linearLayout22.addView(textView22, layoutParams52);
        if (C31087f.f119887e.f119891d.f120046f) {
            return;
        }
        int iM126806a4 = AbstractC31222r2.m126806a(24.0f);
        FrameLayout frameLayout = new FrameLayout(activity);
        C31142k c31142k = new C31142k(activity);
        int iM126806a5 = AbstractC31222r2.m126806a(3.0f);
        int iM126806a6 = AbstractC31222r2.m126806a(f11);
        frameLayout.setPadding(iM126806a5, iM126806a6, iM126806a6, iM126806a5);
        frameLayout.addView(c31142k);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(iM126806a4, iM126806a4);
        layoutParams6.gravity = 8388661;
        this.f119685b.addView(frameLayout, layoutParams6);
        frameLayout.setOnClickListener(this.f119686c);
    }
}
