package com.chaoxing.aivoiceui.p176ui.chat.selection;

import a4.f;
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
import com.bumptech.glide.ComponentCallbacks2C4877c;
import com.chaoxing.aicommon.utils.C5133d;
import com.chaoxing.aicommon.utils.C5134e;
import com.chaoxing.aivoiceui.C5421R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p411z3.AbstractC7891e;
import p414z6.C7910b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.aivoiceui.ui.chat.selection.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5547b {

    /* renamed from: a */
    public PopupWindow f16600a;

    /* renamed from: b */
    public View f16601b;

    /* renamed from: c */
    public ImageView f16602c;

    /* renamed from: d */
    public TextView f16603d;

    /* renamed from: e */
    public ImageView f16604e;

    /* renamed from: f */
    public final int f16605f;

    /* renamed from: g */
    public final int f16606g;

    /* renamed from: h */
    public final int f16607h;

    /* renamed from: i */
    public final String f16608i;

    /* renamed from: j */
    public final String f16609j;

    /* renamed from: k */
    public final String f16610k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.selection.b$a */
    public class a extends AbstractC7891e<Bitmap> {
        public a() {
        }

        @Override // p411z3.InterfaceC7902p
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo2181b(@NonNull Bitmap bitmap, @Nullable f<? super Bitmap> fVar) {
            if (bitmap.getHeight() >= 20 && bitmap.getWidth() >= 20) {
                C5547b.this.f16604e.setImageBitmap(bitmap);
            } else {
                C5547b.this.f16604e.setImageResource(C5421R.drawable.cxai_icon_default_from);
            }
        }

        @Override // p411z3.InterfaceC7902p
        /* renamed from: f */
        public void mo14229f(@Nullable Drawable drawable) {
        }
    }

    /* renamed from: g */
    public void m18174g(View view, int i9, int i10) {
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int i11 = i9 + iArr[0];
        int[] iArrM18170c = m18170c(view, i10 + iArr[1]);
        this.f16602c.measure(0, 0);
        int measuredWidth = this.f16602c.getMeasuredWidth();
        ((ViewGroup.MarginLayoutParams) this.f16602c.getLayoutParams()).leftMargin = (i11 - iArrM18170c[0]) - (measuredWidth / 2);
        this.f16602c.setVisibility(0);
        this.f16600a.showAtLocation(view, 0, iArrM18170c[0], iArrM18170c[1]);
    }

    /* renamed from: c */
    public final int[] m18170c(View view, int i9) {
        this.f16601b.measure(0, 0);
        return new int[]{(C5134e.m15545b(C5134e.m15548e(view.getContext())).getWidth() - this.f16601b.getMeasuredWidth()) / 2, (i9 - this.f16601b.getMeasuredHeight()) - this.f16607h};
    }

    /* renamed from: d */
    public void m18171d() {
        PopupWindow popupWindow = this.f16600a;
        if (popupWindow == null || !popupWindow.isShowing()) {
            return;
        }
        this.f16600a.dismiss();
    }

    /* renamed from: f */
    public final void m18173f(Context context) {
        PopupWindow popupWindow = new PopupWindow(context);
        this.f16600a = popupWindow;
        popupWindow.setContentView(this.f16601b);
        this.f16600a.setBackgroundDrawable(new ColorDrawable(Color.parseColor("#00000000")));
        this.f16600a.setFocusable(false);
        this.f16600a.setOutsideTouchable(true);
        this.f16600a.setWidth(-2);
        this.f16600a.setHeight(-2);
    }

    public C5547b(Context context, String str, String str2, String str3) {
        Size sizeM15545b = C5134e.m15545b(C5134e.m15548e(context));
        int iM15540a = (int) C5133d.m15540a(context, 5.0f);
        this.f16605f = iM15540a;
        this.f16606g = sizeM15545b.getWidth() - iM15540a;
        this.f16607h = (int) C5133d.m15540a(context, 10.0f);
        this.f16610k = str;
        this.f16608i = str2;
        this.f16609j = str3;
        m18172e(context);
        m18173f(context);
    }

    /* renamed from: a */
    public static /* synthetic */ void m18168a(C5547b c5547b, Context context, View view) {
        c5547b.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        C7910b.m26178b().mo26173w(context, "", c5547b.f16610k);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: e */
    public final void m18172e(final Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C5421R.layout.cx_from_pop_window, (ViewGroup) null);
        this.f16601b = viewInflate;
        this.f16602c = (ImageView) viewInflate.findViewById(C5421R.id.iv_arrow_bottom);
        TextView textView = (TextView) this.f16601b.findViewById(C5421R.id.tv_from_title);
        this.f16603d = textView;
        textView.setText(this.f16608i);
        this.f16603d.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.aivoiceui.ui.chat.selection.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C5547b.m18168a(this.f16598a, context, view);
            }
        });
        ImageView imageView = (ImageView) this.f16601b.findViewById(C5421R.id.iv_from_icon);
        this.f16604e = imageView;
        imageView.setImageResource(C5421R.drawable.cxai_icon_default_from);
        ComponentCallbacks2C4877c.m14084E(context).m14322t().mo14239k(Uri.parse(this.f16609j)).m15066x0(C5421R.drawable.cxai_icon_default_from).m14274j1(new a());
    }
}
