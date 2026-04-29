package com.tencent.open.p452c;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.widget.RelativeLayout;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.tencent.open.c.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30398a extends RelativeLayout {

    /* renamed from: a */
    private static final String f115708a = "com.tencent.open.c.a";

    /* renamed from: b */
    private Rect f115709b;

    /* renamed from: c */
    private boolean f115710c;

    /* renamed from: d */
    private a f115711d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.tencent.open.c.a$a */
    public interface a {
        /* renamed from: a */
        void mo123097a();

        /* renamed from: a */
        void mo123098a(int i11);
    }

    /* renamed from: a */
    public void m123096a(a aVar) {
        this.f115711d = aVar;
    }

    public C30398a(Context context) {
        super(context);
        this.f115709b = null;
        this.f115710c = false;
        this.f115711d = null;
        this.f115709b = new Rect();
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i11, int i12) {
        int size = View.MeasureSpec.getSize(i12);
        Activity activity = (Activity) getContext();
        activity.getWindow().getDecorView().getWindowVisibleDisplayFrame(this.f115709b);
        int height = (activity.getWindowManager().getDefaultDisplay().getHeight() - this.f115709b.top) - size;
        a aVar = this.f115711d;
        if (aVar != null && size != 0) {
            if (height > 100) {
                aVar.mo123098a((Math.abs(this.f115709b.height()) - getPaddingBottom()) - getPaddingTop());
            } else {
                aVar.mo123097a();
            }
        }
        super.onMeasure(i11, i12);
    }
}
