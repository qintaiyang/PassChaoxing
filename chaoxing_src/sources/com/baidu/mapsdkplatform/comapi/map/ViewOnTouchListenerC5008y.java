package com.baidu.mapsdkplatform.comapi.map;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.NinePatch;
import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.baidu.mapapi.common.SysOSUtil;
import com.baidu.mapsdkplatform.comapi.commonutils.C4978a;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mapsdkplatform.comapi.map.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ViewOnTouchListenerC5008y extends LinearLayout implements View.OnTouchListener {

    /* renamed from: a */
    private ImageView f14145a;

    /* renamed from: b */
    private ImageView f14146b;

    /* renamed from: c */
    private Context f14147c;

    /* renamed from: d */
    private Bitmap f14148d;

    /* renamed from: e */
    private Bitmap f14149e;

    /* renamed from: f */
    private Bitmap f14150f;

    /* renamed from: g */
    private Bitmap f14151g;

    /* renamed from: h */
    private Bitmap f14152h;

    /* renamed from: i */
    private Bitmap f14153i;

    /* renamed from: j */
    private Bitmap f14154j;

    /* renamed from: k */
    private Bitmap f14155k;

    /* renamed from: l */
    private int f14156l;

    /* renamed from: m */
    private boolean f14157m;

    /* renamed from: n */
    private boolean f14158n;

    @Deprecated
    public ViewOnTouchListenerC5008y(Context context) throws IOException {
        super(context);
        this.f14157m = false;
        this.f14158n = false;
        this.f14147c = context;
        m15122a();
        if (this.f14148d == null || this.f14149e == null || this.f14150f == null || this.f14151g == null) {
            return;
        }
        this.f14145a = new ImageView(this.f14147c);
        this.f14146b = new ImageView(this.f14147c);
        this.f14145a.setImageBitmap(this.f14148d);
        this.f14146b.setImageBitmap(this.f14150f);
        this.f14156l = m15120a(this.f14150f.getHeight() / 6);
        m15123a(this.f14145a, "main_topbtn_up.9.png");
        m15123a(this.f14146b, "main_bottombtn_up.9.png");
        this.f14145a.setId(0);
        this.f14146b.setId(1);
        this.f14145a.setClickable(true);
        this.f14146b.setClickable(true);
        this.f14145a.setOnTouchListener(this);
        this.f14146b.setOnTouchListener(this);
        setOrientation(1);
        setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        addView(this.f14145a);
        addView(this.f14146b);
        this.f14158n = true;
    }

    /* renamed from: a */
    private void m15122a() {
        this.f14148d = m15121a("main_icon_zoomin.png");
        this.f14149e = m15121a("main_icon_zoomin_dis.png");
        this.f14150f = m15121a("main_icon_zoomout.png");
        this.f14151g = m15121a("main_icon_zoomout_dis.png");
    }

    /* renamed from: b */
    private void m15124b() {
        this.f14152h = m15121a("wear_zoom_in.png");
        this.f14153i = m15121a("wear_zoom_in_pressed.png");
        this.f14154j = m15121a("wear_zoon_out.png");
        this.f14155k = m15121a("wear_zoom_out_pressed.png");
    }

    /* renamed from: c */
    public boolean m15125c() {
        return this.f14158n;
    }

    /* renamed from: d */
    public void m15126d() {
        Bitmap bitmap = this.f14148d;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f14148d.recycle();
            this.f14148d = null;
        }
        Bitmap bitmap2 = this.f14149e;
        if (bitmap2 != null && !bitmap2.isRecycled()) {
            this.f14149e.recycle();
            this.f14149e = null;
        }
        Bitmap bitmap3 = this.f14150f;
        if (bitmap3 != null && !bitmap3.isRecycled()) {
            this.f14150f.recycle();
            this.f14150f = null;
        }
        Bitmap bitmap4 = this.f14151g;
        if (bitmap4 != null && !bitmap4.isRecycled()) {
            this.f14151g.recycle();
            this.f14151g = null;
        }
        Bitmap bitmap5 = this.f14152h;
        if (bitmap5 != null && !bitmap5.isRecycled()) {
            this.f14152h.recycle();
            this.f14152h = null;
        }
        Bitmap bitmap6 = this.f14153i;
        if (bitmap6 != null && !bitmap6.isRecycled()) {
            this.f14153i.recycle();
            this.f14153i = null;
        }
        Bitmap bitmap7 = this.f14154j;
        if (bitmap7 != null && !bitmap7.isRecycled()) {
            this.f14154j.recycle();
            this.f14154j = null;
        }
        Bitmap bitmap8 = this.f14155k;
        if (bitmap8 == null || bitmap8.isRecycled()) {
            return;
        }
        this.f14155k.recycle();
        this.f14155k = null;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) throws IOException {
        if (!(view instanceof ImageView)) {
            return false;
        }
        int id2 = ((ImageView) view).getId();
        if (id2 == 0) {
            if (motionEvent.getAction() == 0) {
                if (this.f14157m) {
                    this.f14145a.setImageBitmap(this.f14153i);
                    return false;
                }
                m15123a(this.f14145a, "main_topbtn_down.9.png");
                return false;
            }
            if (motionEvent.getAction() != 1) {
                return false;
            }
            if (this.f14157m) {
                this.f14145a.setImageBitmap(this.f14152h);
                return false;
            }
            m15123a(this.f14145a, "main_topbtn_up.9.png");
            return false;
        }
        if (id2 != 1) {
            return false;
        }
        if (motionEvent.getAction() == 0) {
            if (this.f14157m) {
                this.f14146b.setImageBitmap(this.f14155k);
                return false;
            }
            m15123a(this.f14146b, "main_bottombtn_down.9.png");
            return false;
        }
        if (motionEvent.getAction() != 1) {
            return false;
        }
        if (this.f14157m) {
            this.f14146b.setImageBitmap(this.f14154j);
            return false;
        }
        m15123a(this.f14146b, "main_bottombtn_up.9.png");
        return false;
    }

    public void setIsZoomInEnabled(boolean z11) {
        ImageView imageView = this.f14145a;
        if (imageView == null) {
            return;
        }
        imageView.setEnabled(z11);
        if (z11) {
            this.f14145a.setImageBitmap(this.f14148d);
        } else {
            this.f14145a.setImageBitmap(this.f14149e);
        }
    }

    public void setIsZoomOutEnabled(boolean z11) {
        ImageView imageView = this.f14146b;
        if (imageView == null) {
            return;
        }
        imageView.setEnabled(z11);
        if (z11) {
            this.f14146b.setImageBitmap(this.f14150f);
        } else {
            this.f14146b.setImageBitmap(this.f14151g);
        }
    }

    public void setOnZoomInClickListener(View.OnClickListener onClickListener) {
        this.f14145a.setOnClickListener(onClickListener);
    }

    public void setOnZoomOutClickListener(View.OnClickListener onClickListener) {
        this.f14146b.setOnClickListener(onClickListener);
    }

    /* renamed from: a */
    private void m15123a(View view, String str) throws IOException {
        Bitmap bitmapM14851a = C4978a.m14851a(str, this.f14147c);
        byte[] ninePatchChunk = bitmapM14851a.getNinePatchChunk();
        NinePatch.isNinePatchChunk(ninePatchChunk);
        view.setBackgroundDrawable(new NinePatchDrawable(bitmapM14851a, ninePatchChunk, new Rect(), null));
        int i11 = this.f14156l;
        view.setPadding(i11, i11, i11, i11);
    }

    /* renamed from: a */
    private Bitmap m15121a(String str) throws IOException {
        Matrix matrix = new Matrix();
        int densityDpi = SysOSUtil.getDensityDpi();
        if (densityDpi > 480) {
            matrix.postScale(1.8f, 1.8f);
        } else if (densityDpi > 320 && densityDpi <= 480) {
            matrix.postScale(1.5f, 1.5f);
        } else {
            matrix.postScale(1.2f, 1.2f);
        }
        Bitmap bitmapM14851a = C4978a.m14851a(str, this.f14147c);
        if (bitmapM14851a == null) {
            return null;
        }
        return Bitmap.createBitmap(bitmapM14851a, 0, 0, bitmapM14851a.getWidth(), bitmapM14851a.getHeight(), matrix, true);
    }

    /* renamed from: a */
    private int m15120a(int i11) {
        return (int) ((this.f14147c.getResources().getDisplayMetrics().density * i11) + 0.5f);
    }

    public ViewOnTouchListenerC5008y(Context context, boolean z11) throws IOException {
        super(context);
        this.f14158n = false;
        this.f14147c = context;
        this.f14157m = z11;
        this.f14145a = new ImageView(this.f14147c);
        this.f14146b = new ImageView(this.f14147c);
        if (z11) {
            m15124b();
            if (this.f14152h == null || this.f14153i == null || this.f14154j == null || this.f14155k == null) {
                return;
            }
            this.f14145a.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            this.f14146b.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            this.f14145a.setImageBitmap(this.f14152h);
            this.f14146b.setImageBitmap(this.f14154j);
            setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            setOrientation(0);
        } else {
            m15122a();
            Bitmap bitmap = this.f14148d;
            if (bitmap == null || this.f14149e == null || this.f14150f == null || this.f14151g == null) {
                return;
            }
            this.f14145a.setImageBitmap(bitmap);
            this.f14146b.setImageBitmap(this.f14150f);
            this.f14156l = m15120a(this.f14150f.getHeight() / 6);
            m15123a(this.f14145a, "main_topbtn_up.9.png");
            m15123a(this.f14146b, "main_bottombtn_up.9.png");
            setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            setOrientation(1);
        }
        this.f14145a.setId(0);
        this.f14146b.setId(1);
        this.f14145a.setClickable(true);
        this.f14146b.setClickable(true);
        this.f14145a.setOnTouchListener(this);
        this.f14146b.setOnTouchListener(this);
        addView(this.f14145a);
        addView(this.f14146b);
        this.f14158n = true;
    }
}
