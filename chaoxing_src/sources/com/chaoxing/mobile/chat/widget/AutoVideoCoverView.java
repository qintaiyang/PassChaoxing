package com.chaoxing.mobile.chat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.chat.manager.C8775r3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@SuppressLint({"AppCompatCustomView"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AutoVideoCoverView extends ImageView implements C8775r3.m {

    /* renamed from: a */
    public C8775r3.n f33617a;

    /* renamed from: b */
    public Paint f33618b;

    /* renamed from: c */
    public Paint f33619c;

    /* renamed from: d */
    public Paint f33620d;

    /* renamed from: e */
    public Paint f33621e;

    /* renamed from: f */
    public long f33622f;

    /* renamed from: g */
    public long f33623g;

    public AutoVideoCoverView(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    private void m38391a() {
        setWillNotDraw(false);
        Paint paint = new Paint();
        this.f33618b = paint;
        paint.setColor(-1);
        this.f33618b.setStrokeWidth(C6514d.m23592a(getContext(), 1.0f));
        this.f33618b.setStyle(Paint.Style.STROKE);
        this.f33618b.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.f33619c = paint2;
        paint2.setColor(587202560);
        this.f33619c.setStyle(Paint.Style.FILL);
        this.f33619c.setAntiAlias(true);
        Paint paint3 = new Paint();
        this.f33620d = paint3;
        paint3.setColor(-1073741825);
        this.f33620d.setAntiAlias(true);
        Paint paint4 = new Paint();
        this.f33621e = paint4;
        paint4.setColor(587202560);
    }

    /* renamed from: b */
    public void m38392b(long curProgress, long totalLength) {
        this.f33617a = null;
        this.f33622f = curProgress;
        this.f33623g = totalLength;
        invalidate();
    }

    public AutoVideoCoverView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        m38391a();
    }

    @Override // com.chaoxing.mobile.chat.manager.C8775r3.m
    /* renamed from: G8 */
    public void mo32722G8(C8775r3.n videoInfo) {
        if (videoInfo == this.f33617a) {
            invalidate();
        }
    }

    @Override // com.chaoxing.mobile.chat.manager.C8775r3.m
    /* renamed from: N5 */
    public void mo32723N5(C8775r3.n videoInfo, String errorMsg) {
        if (videoInfo == this.f33617a) {
            invalidate();
        }
    }

    @Override // com.chaoxing.mobile.chat.manager.C8775r3.m
    /* renamed from: W3 */
    public void mo32724W3(C8775r3.n videoInfo, Attachment attachment) {
        if (videoInfo == this.f33617a) {
            this.f33622f = -1L;
            invalidate();
        }
    }

    @Override // com.chaoxing.mobile.chat.manager.C8775r3.m
    /* renamed from: a9 */
    public void mo32725a9(C8775r3.n videoInfo) {
        if (videoInfo == this.f33617a) {
            invalidate();
        }
    }

    public C8775r3.n getVideoInfo() {
        return this.f33617a;
    }

    public void setVideoInfo(C8775r3.n videoInfo) {
        this.f33617a = videoInfo;
        this.f33622f = 0L;
        this.f33623g = 0L;
        if (videoInfo == null || videoInfo.m33991a() == null) {
            return;
        }
        setImageBitmap(videoInfo.m33991a());
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C8775r3.m33954v(getContext()).m33971m(this);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C8775r3.m33954v(getContext()).m33962H(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00b3  */
    @Override // android.widget.ImageView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onDraw(Canvas canvas) {
        long jM33993c;
        int i11;
        Canvas canvas2;
        super.onDraw(canvas);
        C8775r3.n nVar = this.f33617a;
        if (nVar != null) {
            if (nVar.m33993c() >= 0) {
                if (this.f33617a.m33994d() > 0) {
                    jM33993c = (this.f33617a.m33993c() * 360) / this.f33617a.m33994d();
                } else {
                    i11 = 0;
                    canvas.drawCircle(getWidth() / 2, getHeight() / 2, C6514d.m23592a(getContext(), 18.0f), this.f33619c);
                    canvas.drawCircle(getWidth() / 2, getHeight() / 2, C6514d.m23592a(getContext(), 18.0f), this.f33618b);
                    int iM23592a = (int) C6514d.m23592a(getContext(), 16.0f);
                    RectF rectF = new RectF((getWidth() / 2) - iM23592a, (getHeight() / 2) - iM23592a, (getWidth() / 2) + iM23592a, (getHeight() / 2) + iM23592a);
                    if (i11 <= 0) {
                        canvas2 = canvas;
                        canvas2.drawArc(rectF, 270.0f, i11, true, this.f33620d);
                    } else {
                        canvas2 = canvas;
                    }
                    canvas2.drawArc(rectF, i11 + 270, 360 - i11, true, this.f33621e);
                }
            } else {
                return;
            }
        } else {
            long j11 = this.f33623g;
            if (j11 > 0) {
                jM33993c = (this.f33622f * 360) / j11;
            } else {
                return;
            }
        }
        i11 = (int) jM33993c;
        canvas.drawCircle(getWidth() / 2, getHeight() / 2, C6514d.m23592a(getContext(), 18.0f), this.f33619c);
        canvas.drawCircle(getWidth() / 2, getHeight() / 2, C6514d.m23592a(getContext(), 18.0f), this.f33618b);
        int iM23592a2 = (int) C6514d.m23592a(getContext(), 16.0f);
        RectF rectF2 = new RectF((getWidth() / 2) - iM23592a2, (getHeight() / 2) - iM23592a2, (getWidth() / 2) + iM23592a2, (getHeight() / 2) + iM23592a2);
        if (i11 <= 0) {
        }
        canvas2.drawArc(rectF2, i11 + 270, 360 - i11, true, this.f33621e);
    }
}
