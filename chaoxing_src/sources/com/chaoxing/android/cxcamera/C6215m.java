package com.chaoxing.android.cxcamera;

import android.content.Context;
import android.graphics.Rect;
import android.hardware.Camera;
import android.util.Size;
import android.util.TypedValue;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import ba.C2934b;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.android.cxcamera.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6215m {

    /* renamed from: e */
    public static final int f19146e = 60;

    /* renamed from: a */
    public final Context f19147a;

    /* renamed from: b */
    public int f19148b;

    /* renamed from: c */
    public C6212j f19149c;

    /* renamed from: d */
    public InterfaceC6221t f19150d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxcamera.m$a */
    public class a implements Camera.AutoFocusCallback {

        /* renamed from: a */
        public final /* synthetic */ String f19151a;

        public a(String str) {
            this.f19151a = str;
        }

        @Override // android.hardware.Camera.AutoFocusCallback
        public void onAutoFocus(boolean z11, Camera camera) {
            if (camera != null) {
                C6215m.this.f19149c.m22475k();
                C6215m.this.f19149c.m22474j0(this.f19151a);
            }
        }
    }

    /* renamed from: b */
    public final int m22516b() {
        int rotation = ((WindowManager) this.f19147a.getSystemService("window")).getDefaultDisplay().getRotation();
        if (rotation == 1) {
            return 90;
        }
        if (rotation == 2) {
            return 180;
        }
        return rotation == 3 ? 270 : 0;
    }

    /* renamed from: c */
    public final boolean m22517c() {
        return this.f19149c.m22493t() != 0 && this.f19149c.m22424C().contains("auto");
    }

    /* renamed from: d */
    public final void m22518d(Camera.Area area) {
        String strM22491s = this.f19149c.m22491s();
        this.f19149c.m22475k();
        this.f19149c.m22461Y(false);
        this.f19149c.m22474j0("auto");
        ArrayList arrayList = new ArrayList();
        arrayList.add(area);
        this.f19149c.m22470h0(arrayList);
        this.f19149c.m22484o0(arrayList);
        try {
            this.f19149c.m22473j(new a(strM22491s));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: e */
    public void m22519e(C6212j c6212j) {
        this.f19149c = c6212j;
    }

    /* renamed from: f */
    public void m22520f(int i11) {
        if (i11 > 0) {
            this.f19148b = i11;
        }
    }

    /* renamed from: g */
    public void m22521g(InterfaceC6221t interfaceC6221t) {
        this.f19150d = interfaceC6221t;
    }

    /* renamed from: h */
    public void m22522h(int i11, int i12, float f11, float f12) {
        float width;
        float height;
        C6212j c6212j = this.f19149c;
        if (c6212j != null && c6212j.m22438J() && m22517c()) {
            int iM22516b = m22516b();
            int i13 = iM22516b - 90;
            Size size = new Size(i11, i12);
            if (i13 == -90) {
                height = size.getWidth() - f11;
                width = f12;
            } else if (i13 == 90 || i13 == 180) {
                width = size.getWidth() - f11;
                height = size.getHeight() - f12;
            } else {
                width = f11;
                height = f12;
            }
            if (iM22516b == 0 || iM22516b == 180) {
                size = new Size(size.getHeight(), size.getWidth());
            }
            int iMax = (this.f19148b * 2000) / Math.max(size.getWidth(), size.getHeight());
            float f13 = iMax / 2.0f;
            int iMax2 = (int) Math.max((((width * 2000.0f) / size.getWidth()) - f13) - 1000.0f, -1000.0f);
            int iMax3 = (int) Math.max((((height * 2000.0f) / size.getHeight()) - f13) - 1000.0f, -1000.0f);
            Rect rect = new Rect(iMax2, iMax3, Math.min(iMax2 + iMax, 1000), Math.min(iMax + iMax3, 1000));
            Camera.Area area = new Camera.Area(new Rect(rect.left, rect.top, rect.right, rect.bottom), 1000);
            int iMax4 = (int) Math.max(f11 - (this.f19148b / 2.0f), 0.0f);
            int iMax5 = (int) Math.max(f12 - (this.f19148b / 2.0f), 0.0f);
            int i14 = this.f19148b;
            Rect rect2 = new Rect(iMax4, iMax5, iMax4 + i14, i14 + iMax5);
            C2934b.m4123g("focus rect: " + rect2.width() + "x" + rect2.height() + "(" + rect2.flattenToString() + ")");
            InterfaceC6221t interfaceC6221t = this.f19150d;
            if (interfaceC6221t != null) {
                interfaceC6221t.mo22316a(rect2);
            }
            m22518d(area);
        }
    }

    public C6215m(@NonNull Context context) {
        this.f19147a = context.getApplicationContext();
        this.f19148b = (int) TypedValue.applyDimension(1, 60.0f, context.getResources().getDisplayMetrics());
    }
}
