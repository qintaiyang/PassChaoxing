package com.chaoxing.aivoiceui.image.camera;

import android.content.Context;
import android.util.SparseIntArray;
import android.view.Display;
import android.view.OrientationEventListener;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aivoiceui.image.camera.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC5968e {

    /* renamed from: d */
    public static final SparseIntArray f17578d;

    /* renamed from: a */
    public final OrientationEventListener f17579a;

    /* renamed from: b */
    public Display f17580b;

    /* renamed from: c */
    public int f17581c = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.image.camera.e$a */
    public class a extends OrientationEventListener {

        /* renamed from: a */
        public int f17582a;

        @Override // android.view.OrientationEventListener
        public void onOrientationChanged(int i11) {
            if (i11 != -1) {
                AbstractC5968e abstractC5968e = AbstractC5968e.this;
                if (abstractC5968e.f17580b == null) {
                    return;
                }
                abstractC5968e.m20417c(i11);
                int rotation = AbstractC5968e.this.f17580b.getRotation();
                if (this.f17582a != rotation) {
                    this.f17582a = rotation;
                    AbstractC5968e.this.m20416b(AbstractC5968e.f17578d.get(rotation));
                }
            }
        }

        public a(Context context) {
            super(context);
            this.f17582a = -1;
        }
    }

    /* renamed from: f */
    public abstract void mo20348f(int i11);

    /* renamed from: g */
    public abstract void mo20349g(int i11);

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f17578d = sparseIntArray;
        sparseIntArray.put(0, 0);
        sparseIntArray.put(1, 90);
        sparseIntArray.put(2, 180);
        sparseIntArray.put(3, 270);
    }

    /* renamed from: a */
    public void m20415a() {
        this.f17579a.disable();
        this.f17580b = null;
    }

    /* renamed from: b */
    public void m20416b(int i11) {
        this.f17581c = i11;
        mo20348f(i11);
    }

    /* renamed from: c */
    public void m20417c(int i11) {
        if (i11 > 315 || i11 < 45) {
            mo20349g(0);
            return;
        }
        if (i11 < 135) {
            mo20349g(90);
        } else if (i11 < 225) {
            mo20349g(180);
        } else if (i11 < 315) {
            mo20349g(270);
        }
    }

    /* renamed from: d */
    public void m20418d(Display display) {
        this.f17580b = display;
        this.f17579a.enable();
        m20416b(f17578d.get(display.getRotation()));
    }

    /* renamed from: e */
    public int m20419e() {
        return this.f17581c;
    }

    public AbstractC5968e(Context context) {
        this.f17579a = new a(context);
    }
}
