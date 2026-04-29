package com.chaoxing.aivoiceui.p209ui.chat.selection;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.Size;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.aicommon.utils.C5659d;
import com.chaoxing.aicommon.utils.C5660e;
import com.chaoxing.aivoiceui.C5947R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p005a4.InterfaceC0070f;
import p1144z3.AbstractC41852e;
import p1147z6.C41879b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.aivoiceui.ui.chat.selection.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6073b {

    /* renamed from: a */
    public PopupWindow f18327a;

    /* renamed from: b */
    public View f18328b;

    /* renamed from: c */
    public ImageView f18329c;

    /* renamed from: d */
    public TextView f18330d;

    /* renamed from: e */
    public ImageView f18331e;

    /* renamed from: f */
    public final int f18332f;

    /* renamed from: g */
    public final int f18333g;

    /* renamed from: h */
    public final int f18334h;

    /* renamed from: i */
    public final String f18335i;

    /* renamed from: j */
    public final String f18336j;

    /* renamed from: k */
    public final String f18337k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.selection.b$a */
    public class a extends AbstractC41852e<Bitmap> {
        public a() {
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo5112b(@NonNull Bitmap bitmap, @Nullable InterfaceC0070f<? super Bitmap> interfaceC0070f) {
            if (bitmap.getHeight() >= 20 && bitmap.getWidth() >= 20) {
                C6073b.this.f18331e.setImageBitmap(bitmap);
            } else {
                C6073b.this.f18331e.setImageResource(C5947R.drawable.cxai_icon_default_from);
            }
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: f */
        public void mo17499f(@Nullable Drawable drawable) {
        }
    }

    /* renamed from: g */
    public void m21423g(View view, int i11, int i12) {
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int i13 = i11 + iArr[0];
        int[] iArrM21419c = m21419c(view, i12 + iArr[1]);
        this.f18329c.measure(0, 0);
        int measuredWidth = this.f18329c.getMeasuredWidth();
        ((ViewGroup.MarginLayoutParams) this.f18329c.getLayoutParams()).leftMargin = (i13 - iArrM21419c[0]) - (measuredWidth / 2);
        this.f18329c.setVisibility(0);
        this.f18327a.showAtLocation(view, 0, iArrM21419c[0], iArrM21419c[1]);
    }

    /* renamed from: c */
    public final int[] m21419c(View view, int i11) {
        this.f18328b.measure(0, 0);
        return new int[]{(C5660e.m18815b(C5660e.m18818e(view.getContext())).getWidth() - this.f18328b.getMeasuredWidth()) / 2, (i11 - this.f18328b.getMeasuredHeight()) - this.f18334h};
    }

    /* renamed from: d */
    public void m21420d() {
        PopupWindow popupWindow = this.f18327a;
        if (popupWindow == null || !popupWindow.isShowing()) {
            return;
        }
        this.f18327a.dismiss();
    }

    /* renamed from: f */
    public final void m21422f(Context context) {
        PopupWindow popupWindow = new PopupWindow(context);
        this.f18327a = popupWindow;
        popupWindow.setContentView(this.f18328b);
        this.f18327a.setBackgroundDrawable(new ColorDrawable(Color.parseColor("#00000000")));
        this.f18327a.setFocusable(false);
        this.f18327a.setOutsideTouchable(true);
        this.f18327a.setWidth(-2);
        this.f18327a.setHeight(-2);
    }

    public C6073b(Context context, String str, String str2, String str3) {
        Size sizeM18815b = C5660e.m18815b(C5660e.m18818e(context));
        int iM18810a = (int) C5659d.m18810a(context, 5.0f);
        this.f18332f = iM18810a;
        this.f18333g = sizeM18815b.getWidth() - iM18810a;
        this.f18334h = (int) C5659d.m18810a(context, 10.0f);
        this.f18337k = str;
        this.f18335i = str2;
        this.f18336j = str3;
        m21421e(context);
        m21422f(context);
    }

    /* renamed from: a */
    public static /* synthetic */ void m21417a(C6073b c6073b, Context context, View view) {
        c6073b.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        C41879b.m169325b().mo91651w(context, "", c6073b.f18337k);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: e */
    public final void m21421e(final Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C5947R.layout.cx_from_pop_window, (ViewGroup) null);
        this.f18328b = viewInflate;
        this.f18329c = (ImageView) viewInflate.findViewById(C5947R.id.iv_arrow_bottom);
        TextView textView = (TextView) this.f18328b.findViewById(C5947R.id.tv_from_title);
        this.f18330d = textView;
        textView.setText(this.f18335i);
        this.f18330d.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.aivoiceui.ui.chat.selection.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C6073b.m21417a(this.f18325a, context, view);
            }
        });
        ImageView imageView = (ImageView) this.f18328b.findViewById(C5947R.id.iv_from_icon);
        this.f18331e = imageView;
        imageView.setImageResource(C5947R.drawable.cxai_icon_default_from);
        ComponentCallbacks2C5403c.m17354E(context).mo17592t().mo17509k(Uri.parse(this.f18336j)).mo18336x0(C5947R.drawable.cxai_icon_default_from).m17544j1(new a());
    }
}
