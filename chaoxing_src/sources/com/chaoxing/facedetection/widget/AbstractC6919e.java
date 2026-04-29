package com.chaoxing.facedetection.widget;

import android.content.Context;
import android.util.SparseIntArray;
import android.view.Display;
import android.view.OrientationEventListener;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.facedetection.widget.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class AbstractC6919e {

    /* renamed from: d */
    public static final SparseIntArray f21788d;

    /* renamed from: a */
    public final OrientationEventListener f21789a;

    /* renamed from: b */
    public Display f21790b;

    /* renamed from: c */
    public int f21791c = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.facedetection.widget.e$a */
    public class a extends OrientationEventListener {

        /* renamed from: a */
        public int f21792a;

        @Override // android.view.OrientationEventListener
        public void onOrientationChanged(int i11) {
            Display display;
            int rotation;
            if (i11 == -1 || (display = AbstractC6919e.this.f21790b) == null || this.f21792a == (rotation = display.getRotation())) {
                return;
            }
            this.f21792a = rotation;
            AbstractC6919e.this.m25554b(AbstractC6919e.f21788d.get(rotation));
        }

        public a(Context context) {
            super(context);
            this.f21792a = -1;
        }
    }

    /* renamed from: e */
    public abstract void mo25493e(int i11);

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f21788d = sparseIntArray;
        sparseIntArray.put(0, 0);
        sparseIntArray.put(1, 90);
        sparseIntArray.put(2, 180);
        sparseIntArray.put(3, 270);
    }

    /* renamed from: a */
    public void m25553a() {
        this.f21789a.disable();
        this.f21790b = null;
    }

    /* renamed from: b */
    public void m25554b(int i11) {
        this.f21791c = i11;
        mo25493e(i11);
    }

    /* renamed from: c */
    public void m25555c(Display display) {
        this.f21790b = display;
        this.f21789a.enable();
        m25554b(f21788d.get(display.getRotation()));
    }

    /* renamed from: d */
    public int m25556d() {
        return this.f21791c;
    }

    public AbstractC6919e(Context context) {
        this.f21789a = new a(context);
    }
}
