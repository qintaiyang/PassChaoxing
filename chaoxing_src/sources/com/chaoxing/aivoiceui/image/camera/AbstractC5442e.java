package com.chaoxing.aivoiceui.image.camera;

import android.content.Context;
import android.util.SparseIntArray;
import android.view.Display;
import android.view.OrientationEventListener;
import p179d1.InterfaceC5687r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aivoiceui.image.camera.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC5442e {

    /* renamed from: d */
    public static final SparseIntArray f15851d;

    /* renamed from: a */
    public final OrientationEventListener f15852a;

    /* renamed from: b */
    public Display f15853b;

    /* renamed from: c */
    public int f15854c = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.image.camera.e$a */
    public class a extends OrientationEventListener {

        /* renamed from: a */
        public int f15855a;

        @Override // android.view.OrientationEventListener
        public void onOrientationChanged(int i9) {
            if (i9 != -1) {
                AbstractC5442e abstractC5442e = AbstractC5442e.this;
                if (abstractC5442e.f15853b == null) {
                    return;
                }
                abstractC5442e.m17158c(i9);
                int rotation = AbstractC5442e.this.f15853b.getRotation();
                if (this.f15855a != rotation) {
                    this.f15855a = rotation;
                    AbstractC5442e.this.m17157b(AbstractC5442e.f15851d.get(rotation));
                }
            }
        }

        public a(Context context) {
            super(context);
            this.f15855a = -1;
        }
    }

    /* renamed from: f */
    public abstract void mo17089f(int i9);

    /* renamed from: g */
    public abstract void mo17090g(int i9);

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f15851d = sparseIntArray;
        sparseIntArray.put(0, 0);
        sparseIntArray.put(1, 90);
        sparseIntArray.put(2, InterfaceC5687r.f17547g1);
        sparseIntArray.put(3, InterfaceC5441d.f15850j);
    }

    /* renamed from: a */
    public void m17156a() {
        this.f15852a.disable();
        this.f15853b = null;
    }

    /* renamed from: b */
    public void m17157b(int i9) {
        this.f15854c = i9;
        mo17089f(i9);
    }

    /* renamed from: c */
    public void m17158c(int i9) {
        if (i9 > 315 || i9 < 45) {
            mo17090g(0);
            return;
        }
        if (i9 < 135) {
            mo17090g(90);
        } else if (i9 < 225) {
            mo17090g(InterfaceC5687r.f17547g1);
        } else if (i9 < 315) {
            mo17090g(InterfaceC5441d.f15850j);
        }
    }

    /* renamed from: d */
    public void m17159d(Display display) {
        this.f15853b = display;
        this.f15852a.enable();
        m17157b(f15851d.get(display.getRotation()));
    }

    /* renamed from: e */
    public int m17160e() {
        return this.f15854c;
    }

    public AbstractC5442e(Context context) {
        this.f15852a = new a(context);
    }
}
