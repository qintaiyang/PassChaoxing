package com.umeng.message.proguard;

import android.app.Application;
import android.graphics.Bitmap;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.g9 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31108g9 extends AbstractC31110h0 {

    /* renamed from: c */
    public ImageView f119927c;

    /* renamed from: d */
    public Bitmap f119928d;

    @Override // com.umeng.message.proguard.AbstractC31110h0
    /* renamed from: a */
    public final void mo126736a(Bitmap bitmap) {
        this.f119928d = bitmap;
    }

    @Override // com.umeng.message.proguard.AbstractC31110h0
    /* renamed from: b */
    public final View mo126737b() {
        return this.f119927c;
    }

    @Override // com.umeng.message.proguard.AbstractC31110h0
    /* renamed from: c */
    public final void mo126738c() {
        ImageView imageView = new ImageView(this.f119929a);
        this.f119927c = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        this.f119927c.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
    }

    @Override // com.umeng.message.proguard.AbstractC31110h0
    /* renamed from: e */
    public final void mo126739e() {
        try {
            Bitmap bitmap = this.f119928d;
            if (bitmap == null || bitmap.isRecycled()) {
                return;
            }
            this.f119928d.recycle();
        } catch (Throwable unused) {
        }
    }

    @Override // com.umeng.message.proguard.AbstractC31110h0
    /* renamed from: f */
    public final void mo126740f() {
        int i11;
        int i12;
        ImageView imageView = this.f119927c;
        if (imageView == null) {
            return;
        }
        imageView.setImageBitmap(this.f119928d);
        if (AbstractC31135j3.m126758a(this.f119930b.f119925a) != EnumC31232s1.f120227b || this.f119928d.getHeight() == 0) {
            return;
        }
        DisplayMetrics displayMetrics = this.f119929a.getResources().getDisplayMetrics();
        boolean z11 = displayMetrics.widthPixels < displayMetrics.heightPixels;
        float width = (this.f119928d.getWidth() * 1.0f) / this.f119928d.getHeight();
        int iM126813a = AbstractC31231s0.m126813a(72.0f);
        int iM126813a2 = AbstractC31231s0.m126813a(144.0f);
        if (z11) {
            i11 = displayMetrics.widthPixels - iM126813a;
            i12 = (int) (i11 / width);
            int i13 = displayMetrics.heightPixels - iM126813a2;
            if (i12 > i13) {
                i11 = (int) (i13 * width);
                i12 = i13;
            }
        } else {
            i11 = displayMetrics.heightPixels - iM126813a2;
            int i14 = (int) (i11 * width);
            int i15 = displayMetrics.widthPixels - iM126813a;
            i12 = i11;
            if (i14 > i15) {
                i11 = i15;
            } else if (i11 < i14) {
                i11 = i14;
            }
        }
        ViewGroup.LayoutParams layoutParams = this.f119927c.getLayoutParams();
        layoutParams.width = i11;
        layoutParams.height = i12;
        this.f119927c.setLayoutParams(layoutParams);
    }

    public C31108g9(Application application, C31107g8 c31107g8) {
        super(application, c31107g8);
    }
}
