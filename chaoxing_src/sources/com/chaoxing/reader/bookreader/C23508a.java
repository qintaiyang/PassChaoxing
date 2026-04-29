package com.chaoxing.reader.bookreader;

import android.graphics.Bitmap;
import android.graphics.RectF;
import com.chaoxing.reader.document.BitmapInfo;
import com.chaoxing.reader.document.PageInfo;
import com.chaoxing.reader.document.PageOutDataInfo;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.bookreader.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23508a {

    /* renamed from: a */
    public long f87320a = 0;

    /* renamed from: b */
    public PageOutDataInfo f87321b;

    /* renamed from: c */
    public BitmapInfo f87322c;

    /* renamed from: d */
    public Bitmap f87323d;

    /* renamed from: e */
    public PageInfo f87324e;

    /* renamed from: f */
    public RectF f87325f;

    /* renamed from: g */
    public boolean f87326g;

    /* renamed from: h */
    public boolean f87327h;

    /* renamed from: i */
    public boolean f87328i;

    /* renamed from: g */
    public void m94592g() {
        this.f87325f = null;
        Bitmap bitmap = this.f87323d;
        if (bitmap != null) {
            bitmap.recycle();
            this.f87323d = null;
        }
    }

    /* renamed from: a */
    public PageOutDataInfo m94586a() {
        if (this.f87321b == null) {
            this.f87321b = new PageOutDataInfo();
        }
        return this.f87321b;
    }

    /* renamed from: b */
    public void m94587b() {
        if (this.f87323d == null) {
            int i11 = this.f87322c.getBookReaderInfo() != null ? this.f87322c.getBookReaderInfo().f87410h : -1;
            if (i11 == -1 || i11 == 5 || i11 == 101 || i11 == 102) {
                this.f87323d = this.f87322c.getBitmapAndDrawHeaderFooter();
            } else {
                this.f87323d = this.f87322c.getBitmap();
            }
        }
    }

    /* renamed from: c */
    public boolean m94588c() {
        return this.f87328i;
    }

    /* renamed from: d */
    public boolean m94589d() {
        return this.f87326g;
    }

    /* renamed from: e */
    public boolean m94590e() {
        return this.f87327h;
    }

    /* renamed from: f */
    public boolean m94591f(float x11, float y11) {
        RectF rectF = this.f87322c.mPageNoRectF;
        if (rectF == null) {
            return false;
        }
        return rectF.contains(x11, y11);
    }

    /* renamed from: h */
    public void m94593h(long version) {
        if (version > this.f87320a) {
            m94592g();
        }
    }

    /* renamed from: i */
    public void m94594i(boolean clean) {
        this.f87328i = clean;
    }

    /* renamed from: j */
    public void m94595j(boolean discarded) {
        this.f87326g = discarded;
    }

    /* renamed from: k */
    public void m94596k(boolean drawing) {
        this.f87327h = drawing;
    }

    public String toString() {
        return "BookPageInfo [mBitmapInfo=" + this.f87322c + ", mPageOutData=" + this.f87321b + ", mPageInfo=" + this.f87324e + ", mPageRectF=" + this.f87325f + "]";
    }
}
