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
import com.baidu.mapsdkplatform.comapi.commonutils.C4452a;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mapsdkplatform.comapi.map.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ViewOnTouchListenerC4482y extends LinearLayout implements View.OnTouchListener {

    /* renamed from: a */
    private ImageView f12418a;

    /* renamed from: b */
    private ImageView f12419b;

    /* renamed from: c */
    private Context f12420c;

    /* renamed from: d */
    private Bitmap f12421d;

    /* renamed from: e */
    private Bitmap f12422e;

    /* renamed from: f */
    private Bitmap f12423f;

    /* renamed from: g */
    private Bitmap f12424g;

    /* renamed from: h */
    private Bitmap f12425h;

    /* renamed from: i */
    private Bitmap f12426i;

    /* renamed from: j */
    private Bitmap f12427j;

    /* renamed from: k */
    private Bitmap f12428k;

    /* renamed from: l */
    private int f12429l;

    /* renamed from: m */
    private boolean f12430m;

    /* renamed from: n */
    private boolean f12431n;

    @Deprecated
    public ViewOnTouchListenerC4482y(Context context) throws IOException {
        super(context);
        this.f12430m = false;
        this.f12431n = false;
        this.f12420c = context;
        m11841a();
        if (this.f12421d == null || this.f12422e == null || this.f12423f == null || this.f12424g == null) {
            return;
        }
        this.f12418a = new ImageView(this.f12420c);
        this.f12419b = new ImageView(this.f12420c);
        this.f12418a.setImageBitmap(this.f12421d);
        this.f12419b.setImageBitmap(this.f12423f);
        this.f12429l = m11839a(this.f12423f.getHeight() / 6);
        m11842a(this.f12418a, "main_topbtn_up.9.png");
        m11842a(this.f12419b, "main_bottombtn_up.9.png");
        this.f12418a.setId(0);
        this.f12419b.setId(1);
        this.f12418a.setClickable(true);
        this.f12419b.setClickable(true);
        this.f12418a.setOnTouchListener(this);
        this.f12419b.setOnTouchListener(this);
        setOrientation(1);
        setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        addView(this.f12418a);
        addView(this.f12419b);
        this.f12431n = true;
    }

    /* renamed from: a */
    private void m11841a() {
        this.f12421d = m11840a("main_icon_zoomin.png");
        this.f12422e = m11840a("main_icon_zoomin_dis.png");
        this.f12423f = m11840a("main_icon_zoomout.png");
        this.f12424g = m11840a("main_icon_zoomout_dis.png");
    }

    /* renamed from: b */
    private void m11843b() {
        this.f12425h = m11840a("wear_zoom_in.png");
        this.f12426i = m11840a("wear_zoom_in_pressed.png");
        this.f12427j = m11840a("wear_zoon_out.png");
        this.f12428k = m11840a("wear_zoom_out_pressed.png");
    }

    /* renamed from: c */
    public boolean m11844c() {
        return this.f12431n;
    }

    /* renamed from: d */
    public void m11845d() {
        Bitmap bitmap = this.f12421d;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f12421d.recycle();
            this.f12421d = null;
        }
        Bitmap bitmap2 = this.f12422e;
        if (bitmap2 != null && !bitmap2.isRecycled()) {
            this.f12422e.recycle();
            this.f12422e = null;
        }
        Bitmap bitmap3 = this.f12423f;
        if (bitmap3 != null && !bitmap3.isRecycled()) {
            this.f12423f.recycle();
            this.f12423f = null;
        }
        Bitmap bitmap4 = this.f12424g;
        if (bitmap4 != null && !bitmap4.isRecycled()) {
            this.f12424g.recycle();
            this.f12424g = null;
        }
        Bitmap bitmap5 = this.f12425h;
        if (bitmap5 != null && !bitmap5.isRecycled()) {
            this.f12425h.recycle();
            this.f12425h = null;
        }
        Bitmap bitmap6 = this.f12426i;
        if (bitmap6 != null && !bitmap6.isRecycled()) {
            this.f12426i.recycle();
            this.f12426i = null;
        }
        Bitmap bitmap7 = this.f12427j;
        if (bitmap7 != null && !bitmap7.isRecycled()) {
            this.f12427j.recycle();
            this.f12427j = null;
        }
        Bitmap bitmap8 = this.f12428k;
        if (bitmap8 == null || bitmap8.isRecycled()) {
            return;
        }
        this.f12428k.recycle();
        this.f12428k = null;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) throws IOException {
        if (!(view instanceof ImageView)) {
            return false;
        }
        int id = ((ImageView) view).getId();
        if (id == 0) {
            if (motionEvent.getAction() == 0) {
                if (this.f12430m) {
                    this.f12418a.setImageBitmap(this.f12426i);
                    return false;
                }
                m11842a(this.f12418a, "main_topbtn_down.9.png");
                return false;
            }
            if (motionEvent.getAction() != 1) {
                return false;
            }
            if (this.f12430m) {
                this.f12418a.setImageBitmap(this.f12425h);
                return false;
            }
            m11842a(this.f12418a, "main_topbtn_up.9.png");
            return false;
        }
        if (id != 1) {
            return false;
        }
        if (motionEvent.getAction() == 0) {
            if (this.f12430m) {
                this.f12419b.setImageBitmap(this.f12428k);
                return false;
            }
            m11842a(this.f12419b, "main_bottombtn_down.9.png");
            return false;
        }
        if (motionEvent.getAction() != 1) {
            return false;
        }
        if (this.f12430m) {
            this.f12419b.setImageBitmap(this.f12427j);
            return false;
        }
        m11842a(this.f12419b, "main_bottombtn_up.9.png");
        return false;
    }

    public void setIsZoomInEnabled(boolean z9) {
        ImageView imageView = this.f12418a;
        if (imageView == null) {
            return;
        }
        imageView.setEnabled(z9);
        if (z9) {
            this.f12418a.setImageBitmap(this.f12421d);
        } else {
            this.f12418a.setImageBitmap(this.f12422e);
        }
    }

    public void setIsZoomOutEnabled(boolean z9) {
        ImageView imageView = this.f12419b;
        if (imageView == null) {
            return;
        }
        imageView.setEnabled(z9);
        if (z9) {
            this.f12419b.setImageBitmap(this.f12423f);
        } else {
            this.f12419b.setImageBitmap(this.f12424g);
        }
    }

    public void setOnZoomInClickListener(View.OnClickListener onClickListener) {
        this.f12418a.setOnClickListener(onClickListener);
    }

    public void setOnZoomOutClickListener(View.OnClickListener onClickListener) {
        this.f12419b.setOnClickListener(onClickListener);
    }

    /* renamed from: a */
    private void m11842a(View view, String str) throws IOException {
        Bitmap bitmapM11570a = C4452a.m11570a(str, this.f12420c);
        byte[] ninePatchChunk = bitmapM11570a.getNinePatchChunk();
        NinePatch.isNinePatchChunk(ninePatchChunk);
        view.setBackgroundDrawable(new NinePatchDrawable(bitmapM11570a, ninePatchChunk, new Rect(), null));
        int i9 = this.f12429l;
        view.setPadding(i9, i9, i9, i9);
    }

    /* renamed from: a */
    private Bitmap m11840a(String str) throws IOException {
        Matrix matrix = new Matrix();
        int densityDpi = SysOSUtil.getDensityDpi();
        if (densityDpi > 480) {
            matrix.postScale(1.8f, 1.8f);
        } else if (densityDpi > 320 && densityDpi <= 480) {
            matrix.postScale(1.5f, 1.5f);
        } else {
            matrix.postScale(1.2f, 1.2f);
        }
        Bitmap bitmapM11570a = C4452a.m11570a(str, this.f12420c);
        if (bitmapM11570a == null) {
            return null;
        }
        return Bitmap.createBitmap(bitmapM11570a, 0, 0, bitmapM11570a.getWidth(), bitmapM11570a.getHeight(), matrix, true);
    }

    /* renamed from: a */
    private int m11839a(int i9) {
        return (int) ((this.f12420c.getResources().getDisplayMetrics().density * i9) + 0.5f);
    }

    public ViewOnTouchListenerC4482y(Context context, boolean z9) throws IOException {
        super(context);
        this.f12431n = false;
        this.f12420c = context;
        this.f12430m = z9;
        this.f12418a = new ImageView(this.f12420c);
        this.f12419b = new ImageView(this.f12420c);
        if (z9) {
            m11843b();
            if (this.f12425h == null || this.f12426i == null || this.f12427j == null || this.f12428k == null) {
                return;
            }
            this.f12418a.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            this.f12419b.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            this.f12418a.setImageBitmap(this.f12425h);
            this.f12419b.setImageBitmap(this.f12427j);
            setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            setOrientation(0);
        } else {
            m11841a();
            Bitmap bitmap = this.f12421d;
            if (bitmap == null || this.f12422e == null || this.f12423f == null || this.f12424g == null) {
                return;
            }
            this.f12418a.setImageBitmap(bitmap);
            this.f12419b.setImageBitmap(this.f12423f);
            this.f12429l = m11839a(this.f12423f.getHeight() / 6);
            m11842a(this.f12418a, "main_topbtn_up.9.png");
            m11842a(this.f12419b, "main_bottombtn_up.9.png");
            setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            setOrientation(1);
        }
        this.f12418a.setId(0);
        this.f12419b.setId(1);
        this.f12418a.setClickable(true);
        this.f12419b.setClickable(true);
        this.f12418a.setOnTouchListener(this);
        this.f12419b.setOnTouchListener(this);
        addView(this.f12418a);
        addView(this.f12419b);
        this.f12431n = true;
    }
}
