package com.chaoxing.mobile.chat.widget.gif;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class GifDatas extends ArrayList<C10213a> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.gif.GifDatas$a */
    public static class C10213a {

        /* renamed from: a */
        public BitmapDrawable f34552a;

        /* renamed from: b */
        public int f34553b;

        /* renamed from: a */
        public int m39007a() {
            return this.f34553b;
        }

        /* renamed from: b */
        public BitmapDrawable m39008b() {
            return this.f34552a;
        }

        public C10213a(BitmapDrawable drawable, int delay) {
            this.f34552a = drawable;
            this.f34553b = delay;
        }
    }

    public GifDatas(InputStream source, int size) throws IOException {
        C10216c c10216c = new C10216c();
        c10216c.m39021j(source);
        for (int i11 = 0; i11 < c10216c.m39017f(); i11++) {
            Bitmap bitmapM39016e = c10216c.m39016e(i11);
            if (size > 0) {
                bitmapM39016e = getNewBitmap(bitmapM39016e, size, size);
            }
            BitmapDrawable bitmapDrawable = new BitmapDrawable(bitmapM39016e);
            bitmapDrawable.setBounds(0, 0, bitmapM39016e.getWidth(), bitmapM39016e.getHeight());
            add(new C10213a(bitmapDrawable, c10216c.m39015d(i11)));
        }
    }

    private Bitmap getNewBitmap(Bitmap bm2, int newWidth, int newHeight) {
        int width = bm2.getWidth();
        int height = bm2.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(newWidth / width, newHeight / height);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bm2, 0, 0, width, height, matrix, true);
        bm2.recycle();
        return bitmapCreateBitmap;
    }
}
