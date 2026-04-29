package com.chaoxing.reader.pdz.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import androidx.exifinterface.media.ExifInterface;
import com.davemorrissey.labs.subscaleview.BookSubsamplingScaleImageView;
import com.davemorrissey.labs.subscaleview.ImageSource;
import com.davemorrissey.labs.subscaleview.ImageViewState;
import p929rq.C39597e;
import p929rq.C39601i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PageScaleImageView extends BookSubsamplingScaleImageView {

    /* renamed from: a */
    public float f89458a;

    /* renamed from: b */
    public float f89459b;

    /* renamed from: c */
    public int f89460c;

    /* renamed from: d */
    public String f89461d;

    /* renamed from: e */
    public float f89462e;

    public PageScaleImageView(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public void m96743a(float scale, int position) {
        setZoomEnabled(false);
        if (m96746d(position).equals((String) getTag())) {
            setScaleAndCenter(scale, new PointF(0.0f, 0.0f));
            return;
        }
        ColorDrawable colorDrawable = new ColorDrawable(Color.parseColor("#FFFFFF"));
        int iM160759e = C39601i.m160753b().m160759e();
        int iM160758d = C39601i.m160753b().m160758d();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iM160759e, iM160758d, Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        colorDrawable.setBounds(0, 0, iM160759e, iM160758d);
        colorDrawable.draw(canvas);
        setImage(ImageSource.bitmap(bitmapCreateBitmap), new ImageViewState(scale, new PointF(0.0f, 0.0f), 0));
        setTag(m96746d(position));
    }

    /* renamed from: b */
    public void m96744b(C39597e pageInfo, int position) {
        setZoomEnabled(true);
        Bitmap bitmapM160669b = pageInfo.m160669b();
        if (bitmapM160669b != null && !bitmapM160669b.isRecycled()) {
            float fM160757c = C39601i.m160753b().m160757c() / ((bitmapM160669b.getWidth() * 1.0f) / pageInfo.m160671d().x);
            float fM160762h = this.f89460c == 1 ? pageInfo.m160671d().x : C39601i.m160753b().m160762h() - C39601i.m160753b().m160760f();
            float width = (this.f89458a * fM160762h) / bitmapM160669b.getWidth();
            float width2 = (fM160762h * this.f89459b) / bitmapM160669b.getWidth();
            setMinScale(width);
            setMaxScale(width2);
            PointF pointF = new PointF();
            PointF center = getCenter();
            if (center != null) {
                pointF.x = (center.x / fM160757c) * getScale();
                pointF.y = (center.y / fM160757c) * getScale();
            }
            setImage(ImageSource.bitmap(bitmapM160669b), null, new ImageViewState(fM160757c, pointF, 0));
        }
        setTag(m96745c(position));
    }

    public void setRotateOrientation(int orientation) {
        this.f89461d = orientation == 1 ? "P" : "L";
        this.f89460c = orientation;
        this.f89458a = 1.0f;
        this.f89459b = 2.0f;
        if (orientation == 0) {
            this.f89462e = ((C39601i.m160753b().m160762h() - C39601i.m160753b().m160760f()) * 1.0f) / C39601i.m160753b().m160763j();
        } else {
            this.f89462e = 1.0f;
        }
        setMinScale(this.f89458a);
        setMaxScale(this.f89459b);
    }

    public PageScaleImageView(Context context, AttributeSet attr) {
        super(context, attr);
        this.f89460c = 1;
        this.f89462e = 1.0f;
        setClickable(true);
    }

    /* renamed from: c */
    public final String m96745c(int tag) {
        return this.f89461d + tag;
    }

    /* renamed from: d */
    public final String m96746d(int tag) {
        return this.f89461d + ExifInterface.LONGITUDE_EAST + tag;
    }

    /* renamed from: e */
    public PointF m96747e(PointF center) {
        if (center == null) {
            return null;
        }
        PointF pointF = new PointF();
        float scale = getScale();
        float fM160757c = C39601i.m160753b().m160757c();
        pointF.x = (center.x / fM160757c) * scale;
        pointF.y = (center.y / fM160757c) * scale;
        return pointF;
    }

    /* renamed from: f */
    public float m96748f(float scale) {
        return ((this.f89462e * this.f89459b) * scale) / getMaxScale();
    }
}
