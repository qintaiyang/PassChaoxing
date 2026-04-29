package com.chaoxing.record.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.fanzhou.C25727R;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RecordWaveView extends View {

    /* renamed from: r */
    public static final int f90087r = 0;

    /* renamed from: s */
    public static final int f90088s = 1;

    /* renamed from: a */
    public Integer f90089a;

    /* renamed from: b */
    public int f90090b;

    /* renamed from: c */
    public int f90091c;

    /* renamed from: d */
    public int f90092d;

    /* renamed from: e */
    public int f90093e;

    /* renamed from: f */
    public List<Integer> f90094f;

    /* renamed from: g */
    public int f90095g;

    /* renamed from: h */
    public float f90096h;

    /* renamed from: i */
    public double f90097i;

    /* renamed from: j */
    public double f90098j;

    /* renamed from: k */
    public int f90099k;

    /* renamed from: l */
    public boolean f90100l;

    /* renamed from: m */
    public Paint f90101m;

    /* renamed from: n */
    public int f90102n;

    /* renamed from: o */
    public boolean f90103o;

    /* renamed from: p */
    public int f90104p;

    /* renamed from: q */
    public LinkedList<Long> f90105q;

    public RecordWaveView(Context context) {
        this(context, null);
    }

    /* renamed from: b */
    public final void m97635b() {
        this.f90089a = 0;
        this.f90090b = getContext().getResources().getColor(C25727R.color.normal_gray);
        this.f90091c = (int) C6514d.m23592a(getContext(), 1.0f);
        this.f90092d = (int) C6514d.m23592a(getContext(), 1.5f);
        this.f90093e = (int) C6514d.m23592a(getContext(), 2.0f);
        Paint paint = new Paint();
        this.f90101m = paint;
        paint.setStrokeWidth(this.f90091c);
        this.f90101m.setAntiAlias(true);
        this.f90101m.setColor(this.f90090b);
    }

    public RecordWaveView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f90090b = -16711936;
        this.f90091c = 10;
        this.f90092d = 30;
        this.f90093e = 10;
        this.f90095g = 22;
        this.f90096h = 1.0f;
        this.f90097i = 14.0d;
        this.f90098j = 0.0d;
        this.f90102n = 0;
        this.f90103o = false;
        this.f90104p = 0;
        this.f90105q = new LinkedList<>();
        m97635b();
    }

    /* renamed from: a */
    public void m97634a() {
        List<Integer> list = this.f90094f;
        if (list == null) {
            return;
        }
        list.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006f A[PHI: r10
  0x006f: PHI (r10v4 double) = (r10v3 double), (r10v11 double) binds: [B:23:0x005f, B:25:0x006c] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m97636c(double d11) {
        double d12;
        if (d11 > 1.0d) {
            double d13 = 2.0d + d11;
            if (d13 < this.f90097i && this.f90105q.size() > 4 && SystemClock.uptimeMillis() - this.f90105q.getFirst().longValue() < C23470c.f86893b) {
                this.f90097i = d13;
            }
        }
        if (this.f90094f == null) {
            this.f90094f = new ArrayList();
        }
        int i11 = this.f90104p + 1;
        this.f90104p = i11;
        if (i11 > 3) {
            this.f90104p = 0;
        }
        if (d11 > this.f90098j) {
            this.f90098j = d11;
        }
        if (this.f90104p == 0) {
            double d14 = this.f90098j;
            this.f90098j = 0.0d;
            double dRandom = d14 - this.f90097i;
            if (dRandom <= 1.0d) {
                dRandom += Math.random() * 3.0d;
                d12 = dRandom >= 0.0d ? dRandom : 0.0d;
            }
            int i12 = (int) d12;
            int i13 = i12 - 2;
            if (this.f90095g < i13) {
                this.f90095g = i13;
            }
            this.f90094f.add(Integer.valueOf(i12));
            this.f90105q.add(Long.valueOf(SystemClock.uptimeMillis()));
            if (this.f90105q.size() > 5) {
                this.f90105q.remove();
            }
            postInvalidate();
        }
    }

    /* renamed from: d */
    public final void m97637d() {
        this.f90105q.clear();
        this.f90097i = 14.0d;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int size;
        int i11;
        int i12;
        int height;
        int height2;
        int i13;
        int i14;
        this.f90099k = getWidth() / (this.f90092d + this.f90091c);
        if (this.f90094f == null) {
            this.f90094f = new ArrayList();
        }
        int size2 = this.f90094f.size();
        if (size2 < this.f90099k) {
            for (int i15 = 0; i15 < this.f90099k - size2; i15++) {
                this.f90094f.add(0, 0);
            }
        }
        List<Integer> list = this.f90094f;
        if (list != null) {
            if (!this.f90100l || this.f90102n == 0) {
                if (list.size() > this.f90099k * 10) {
                    this.f90094f.remove(0);
                }
                size = this.f90094f.size() > this.f90099k ? this.f90094f.size() - this.f90099k : 0;
                i11 = 0;
            } else {
                int size3 = list.size() > this.f90099k ? this.f90094f.size() - this.f90099k : 0;
                int i16 = this.f90102n;
                int i17 = this.f90091c;
                int i18 = this.f90092d;
                int i19 = i16 / (i17 + i18);
                i11 = i16 % (i17 + i18);
                size = size3 + i19;
                if (size < 0) {
                    this.f90103o = true;
                    i11 = 0;
                } else if (size >= this.f90094f.size()) {
                    size = this.f90094f.size() - 1;
                    this.f90103o = true;
                    i11 = 0;
                } else {
                    this.f90103o = false;
                }
            }
            for (int i21 = size; i21 < this.f90094f.size(); i21++) {
                float fIntValue = (this.f90094f.get(i21).intValue() * this.f90096h) / this.f90095g;
                int height3 = getHeight();
                int i22 = (int) ((fIntValue * (height3 - r8)) + this.f90093e);
                int iIntValue = this.f90089a.intValue();
                if (iIntValue == 0) {
                    int i23 = this.f90092d;
                    int i24 = this.f90091c;
                    i12 = (((i21 - size) * (i23 + i24)) + (i24 / 2)) - i11;
                    height = (getHeight() - i22) / 2;
                    height2 = i22 + ((getHeight() - i22) / 2);
                } else if (iIntValue != 1) {
                    height2 = 0;
                    i12 = 0;
                    i14 = 0;
                    i13 = 0;
                    canvas.drawLine(i12, i13, i14, height2, this.f90101m);
                } else {
                    int i25 = this.f90092d;
                    int i26 = this.f90091c;
                    i12 = (((i21 - size) * (i25 + i26)) + (i26 / 2)) - i11;
                    height = getHeight() - i22;
                    height2 = getHeight();
                }
                i13 = height;
                i14 = i12;
                canvas.drawLine(i12, i13, i14, height2, this.f90101m);
            }
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i11) {
        super.onWindowVisibilityChanged(i11);
        m97637d();
    }

    @Override // android.view.View
    public void setVisibility(int i11) {
        super.setVisibility(i11);
        m97637d();
    }
}
