package com.huawei.hms.scankit.p319p;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import androidx.annotation.NonNull;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.y5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27811y5 {

    /* renamed from: a */
    private long f104949a = 0;

    /* renamed from: b */
    private long f104950b = 0;

    /* renamed from: c */
    private int f104951c;

    /* renamed from: d */
    private int f104952d;

    /* renamed from: e */
    private int f104953e;

    /* renamed from: f */
    private float f104954f;

    /* renamed from: g */
    private Rect f104955g;

    /* renamed from: h */
    private C27590b6 f104956h;

    /* renamed from: a */
    private void m112426a() {
        C27590b6 c27590b6 = this.f104956h;
        if (c27590b6 != null) {
            c27590b6.m111103a();
        }
    }

    /* renamed from: b */
    private int m112428b() {
        float fM111751a = C27710n6.m111751a(1.0f);
        int iRed = Color.red(this.f104951c);
        int iBlue = Color.blue(this.f104951c);
        return Color.rgb((int) (iRed + ((Color.red(this.f104952d) - iRed) * fM111751a) + 0.5f), (int) (Color.green(this.f104951c) + ((Color.green(this.f104952d) - r3) * fM111751a) + 0.5f), (int) (iBlue + ((Color.blue(this.f104952d) - iBlue) * fM111751a) + 0.5f));
    }

    public C27811y5(@NonNull C27590b6 c27590b6, Rect rect, int i11, float f11, int[] iArr) {
        this.f104951c = 0;
        this.f104952d = 0;
        this.f104956h = c27590b6;
        this.f104955g = rect;
        this.f104953e = i11;
        if (iArr != null && iArr.length >= 2) {
            this.f104951c = iArr[0];
            this.f104952d = iArr[1];
        }
        this.f104954f = f11;
        m112429c();
    }

    /* renamed from: c */
    private void m112429c() {
        Rect rect;
        m112426a();
        this.f104950b = 0L;
        this.f104949a = System.currentTimeMillis();
        C27590b6 c27590b6 = this.f104956h;
        if (c27590b6 != null && (rect = this.f104955g) != null) {
            c27590b6.m111104a(rect, this.f104953e);
        }
    }

    /* renamed from: a */
    public void m112430a(@NonNull Canvas canvas, @NonNull Rect rect) {
        if (this.f104956h == null || canvas == null || rect == null) {
            return;
        }
        long jCurrentTimeMillis = this.f104950b + (System.currentTimeMillis() - this.f104949a);
        this.f104950b = jCurrentTimeMillis;
        this.f104956h.m111106b(jCurrentTimeMillis);
        List<C27793w5> listM111107c = this.f104956h.m111107c();
        if (listM111107c == null || listM111107c.isEmpty()) {
            return;
        }
        m112427a(canvas, rect, listM111107c);
        this.f104949a = System.currentTimeMillis();
    }

    /* renamed from: a */
    private void m112427a(Canvas canvas, Rect rect, List<C27793w5> list) {
        for (C27793w5 c27793w5 : list) {
            Paint paint = new Paint();
            if (c27793w5.m112280b() == 0) {
                c27793w5.m112282b(m112428b());
            }
            paint.setColor(c27793w5.m112280b());
            boolean z11 = c27793w5.m112284d() > ((float) Math.max(rect.top, rect.bottom)) || c27793w5.m112284d() < ((float) Math.min(rect.top, rect.bottom));
            float fM112284d = 0.0f;
            if (rect.height() != 0 && rect.width() != 0 && !z11) {
                fM112284d = (rect.bottom - c27793w5.m112284d()) / rect.height();
            }
            int iM112275a = (int) (c27793w5.m112275a() * Math.abs(fM112284d));
            if (iM112275a > 0) {
                paint.setAlpha(iM112275a);
                canvas.drawCircle(c27793w5.m112283c(), c27793w5.m112284d(), c27793w5.m112286f() * this.f104954f, paint);
            }
        }
    }
}
