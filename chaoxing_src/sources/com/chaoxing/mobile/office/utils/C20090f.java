package com.chaoxing.mobile.office.utils;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import androidx.fragment.app.Fragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.group.bean.JCameraConfig;
import com.chaoxing.mobile.group.p230ui.JCameraActivity;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26097c;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import io.agora.rtc2.internal.CommonUtility;
import java.io.File;
import p20.C38876c;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.office.utils.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20090f {

    /* renamed from: c */
    public static final int f73762c = 1000;

    /* renamed from: d */
    public static final int f73763d = 1001;

    /* renamed from: e */
    public static final int f73764e = 1002;

    /* renamed from: f */
    public static final int f73765f = 720;

    /* renamed from: g */
    public static final int f73766g = 1440;

    /* renamed from: a */
    public final Fragment f73767a;

    /* renamed from: b */
    public File f73768b;

    /* renamed from: d */
    public final int m79303d(int srcWidth, int srcHeight) {
        if (srcWidth % 2 == 1) {
            srcWidth++;
        }
        if (srcHeight % 2 == 1) {
            srcHeight++;
        }
        int iMax = Math.max(srcWidth, srcHeight);
        float fMin = Math.min(srcWidth, srcHeight) / iMax;
        if (fMin > 1.0f || fMin <= 0.5625d) {
            double d11 = fMin;
            if (d11 > 0.5625d || d11 <= 0.5d) {
                return (int) Math.ceil(iMax / (1280.0d / d11));
            }
            int i11 = iMax / 1280;
            if (i11 == 0) {
                return 1;
            }
            return i11;
        }
        if (iMax < 1664) {
            return 1;
        }
        if (iMax < 4990) {
            return 2;
        }
        if (iMax <= 4990 || iMax >= 10240) {
            return iMax / 1280;
        }
        return 4;
    }

    /* renamed from: e */
    public void m79304e() {
        if (C20086d1.m79259b(this.f73768b) && this.f73768b.exists()) {
            this.f73768b.delete();
        }
    }

    /* renamed from: f */
    public boolean m79305f() {
        return C20086d1.m79259b(this.f73768b) && this.f73768b.exists();
    }

    /* renamed from: g */
    public File m79306g() {
        return this.f73768b;
    }

    /* renamed from: h */
    public File m79307h(Context context, String imagePath) throws IllegalArgumentException {
        BitmapFactory.Options options;
        Bitmap bitmapDecodeFile;
        int i11;
        int i12;
        if (imagePath.startsWith(CommonUtility.PREFIX_URI)) {
            String[] strArr = {"_data"};
            Cursor cursorQuery = context.getContentResolver().query(Uri.parse(imagePath), strArr, null, null, null);
            if (cursorQuery != null) {
                if (cursorQuery.moveToFirst()) {
                    int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow(strArr[0]);
                    cursorQuery.moveToFirst();
                    imagePath = cursorQuery.getString(columnIndexOrThrow);
                }
                cursorQuery.close();
            }
        } else if (imagePath.startsWith("file://")) {
            imagePath = imagePath.substring(7);
        }
        this.f73768b = new File(imagePath);
        Bitmap bitmapDecodeFile2 = null;
        try {
            options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            bitmapDecodeFile = NBSBitmapFactoryInstrumentation.decodeFile(this.f73768b.getAbsolutePath(), options);
            i11 = options.outWidth;
            i12 = options.outHeight;
            if (i11 > i12) {
                i12 = i11;
                i11 = i12;
            }
        } catch (Throwable th2) {
            try {
                th2.printStackTrace();
                if (C20086d1.m79259b(null) && !bitmapDecodeFile2.isRecycled()) {
                }
            } finally {
            }
        }
        if (i11 <= 720 && i12 <= 1440) {
            File file = this.f73768b;
            if (C20086d1.m79259b(bitmapDecodeFile) && !bitmapDecodeFile.isRecycled()) {
                bitmapDecodeFile.recycle();
            }
            return file;
        }
        options.inSampleSize = 1;
        if (i11 > 720 && i12 > 1440) {
            int iMax = (int) Math.max(Math.max(720, i11) / (Math.min(720, i11) * 1.0d), Math.max(1440, i12) / (Math.min(1440, i12) * 1.0d));
            options.inSampleSize = iMax;
            if (iMax <= 1) {
                options.inSampleSize = 2;
            }
        }
        options.inJustDecodeBounds = false;
        bitmapDecodeFile2 = NBSBitmapFactoryInstrumentation.decodeFile(this.f73768b.getAbsolutePath(), options);
        C26097c.m106587m(this.f73768b.getParentFile(), this.f73768b.getName(), bitmapDecodeFile2);
        if (C20086d1.m79259b(bitmapDecodeFile2) && !bitmapDecodeFile2.isRecycled()) {
            bitmapDecodeFile2.recycle();
        }
        return this.f73768b;
    }

    /* renamed from: i */
    public String m79308i(Context context, String imagePath) throws IllegalArgumentException {
        if (imagePath.startsWith(CommonUtility.PREFIX_URI)) {
            String[] strArr = {"_data"};
            Cursor cursorQuery = context.getContentResolver().query(Uri.parse(imagePath), strArr, null, null, null);
            if (C20086d1.m79259b(cursorQuery)) {
                if (cursorQuery.moveToFirst()) {
                    int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow(strArr[0]);
                    cursorQuery.moveToFirst();
                    imagePath = cursorQuery.getString(columnIndexOrThrow);
                }
                cursorQuery.close();
            }
        } else if (imagePath.startsWith("file://")) {
            imagePath = imagePath.substring(7);
        }
        this.f73768b = new File(imagePath);
        return imagePath;
    }

    /* renamed from: j */
    public final void m79309j() {
        JCameraConfig.C13697b c13697b = new JCameraConfig.C13697b();
        c13697b.m52628c(70);
        c13697b.m52641p(257);
        c13697b.m52627b(1);
        c13697b.m52634i(700);
        c13697b.m52629d(2);
        c13697b.m52636k(0);
        c13697b.m52638m(false);
        JCameraActivity.m58701k6(this.f73767a, c13697b.m52626a(), 1001);
    }

    /* renamed from: k */
    public final void m79310k(boolean haveFace) {
        JCameraConfig.C13697b c13697b = new JCameraConfig.C13697b();
        c13697b.m52628c(70);
        c13697b.m52641p(257);
        c13697b.m52627b(1);
        c13697b.m52634i(700);
        c13697b.m52629d(2);
        c13697b.m52636k(0);
        c13697b.m52638m(false);
        JCameraActivity.m58701k6(this.f73767a, c13697b.m52626a(), haveFace ? 1002 : 1001);
    }

    /* renamed from: l */
    public final void m79311l() {
        JCameraConfig.C13697b c13697b = new JCameraConfig.C13697b();
        c13697b.m52628c(70);
        c13697b.m52641p(257);
        c13697b.m52627b(1);
        c13697b.m52634i(700);
        c13697b.m52636k(0);
        c13697b.m52638m(false);
        c13697b.m52629d(2);
        JCameraActivity.m58701k6(this.f73767a, c13697b.m52626a(), 1000);
    }

    /* renamed from: m */
    public void m79312m() {
        new C38876c(this.f73767a.getActivity()).m158743q("android.permission.CAMERA").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.office.utils.d
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                C20090f.m79302c(this.f73736a, (Boolean) obj);
            }
        });
    }

    /* renamed from: n */
    public void m79313n(final boolean haveFace) {
        new C38876c(this.f73767a.getActivity()).m158743q("android.permission.CAMERA").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.office.utils.e
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                C20090f.m79300a(this.f73739a, haveFace, (Boolean) obj);
            }
        });
    }

    /* renamed from: o */
    public void m79314o() {
        new C38876c(this.f73767a.getActivity()).m158743q("android.permission.CAMERA").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.office.utils.c
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                C20090f.m79301b(this.f73730a, (Boolean) obj);
            }
        });
    }

    public C20090f(Fragment fragment) {
        this.f73767a = fragment;
    }

    /* renamed from: a */
    public static /* synthetic */ void m79300a(C20090f c20090f, boolean z11, Boolean bool) {
        c20090f.getClass();
        if (bool.booleanValue()) {
            c20090f.m79310k(z11);
        } else {
            C6518a.m23605j(c20090f.f73767a.getActivity().getApplicationContext(), C25727R.string.fz_permission_camera).m23623s();
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m79301b(C20090f c20090f, Boolean bool) {
        c20090f.getClass();
        if (bool.booleanValue()) {
            c20090f.m79311l();
        } else {
            C6518a.m23605j(c20090f.f73767a.getActivity().getApplicationContext(), C25727R.string.fz_permission_camera).m23623s();
        }
    }

    /* renamed from: c */
    public static /* synthetic */ void m79302c(C20090f c20090f, Boolean bool) {
        c20090f.getClass();
        if (bool.booleanValue()) {
            c20090f.m79309j();
        } else {
            C6518a.m23605j(c20090f.f73767a.getActivity().getApplicationContext(), C25727R.string.fz_permission_camera).m23623s();
        }
    }
}
