package com.chaoxing.mobile.chat.p217ui;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupWindow;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.core.util.C6783l;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.ui.d4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C9874d4 extends PopupWindow {

    /* renamed from: a */
    public ImageView f33024a;

    /* renamed from: b */
    public b f33025b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.d4$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f33026a;

        public a(final String val$imagePath) {
            this.f33026a = val$imagePath;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C9874d4.this.dismiss();
            if (C9874d4.this.f33025b != null) {
                C9874d4.this.f33025b.mo29809a(this.f33026a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.d4$b */
    public interface b {
        /* renamed from: a */
        void mo29809a(String imagePath);
    }

    /* renamed from: d */
    public void m37963d(b popupWindowItemClickListener) {
        this.f33025b = popupWindowItemClickListener;
    }

    public C9874d4(Context context) {
        super(context);
        m37961b(context);
    }

    /* renamed from: b */
    public final void m37961b(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C25727R.layout.popup_recent_image, (ViewGroup) null);
        this.f33024a = (ImageView) C6783l.m24761k(viewInflate, C25727R.id.iv_recent_image);
        setContentView(viewInflate);
        setWidth((int) C6514d.m23592a(context, 78.0f));
        setHeight((int) C6514d.m23592a(context, 124.0f));
        setBackgroundDrawable(new BitmapDrawable());
        setOutsideTouchable(true);
    }

    /* renamed from: c */
    public void m37962c(final String imagePath) {
        getContentView().setOnClickListener(new a(imagePath));
    }
}
