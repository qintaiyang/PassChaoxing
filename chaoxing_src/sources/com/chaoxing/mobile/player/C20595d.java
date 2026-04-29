package com.chaoxing.mobile.player;

import android.content.ContentValues;
import android.graphics.Bitmap;
import android.provider.MediaStore;
import androidx.fragment.app.FragmentActivity;
import bw.C3029b;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C19747o;
import com.chaoxing.mobile.C8207R;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import p20.C38876c;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.player.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20595d {
    /* renamed from: b */
    public static void m81541b(final FragmentActivity activity, final Bitmap bitmap) {
        new C38876c(activity).m158743q("android.permission.WRITE_EXTERNAL_STORAGE").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.player.c
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) throws IOException {
                C20595d.m81540a(bitmap, activity, (Boolean) obj);
            }
        });
    }

    /* renamed from: a */
    public static /* synthetic */ void m81540a(Bitmap bitmap, FragmentActivity fragmentActivity, Boolean bool) throws IOException {
        if (bool.booleanValue()) {
            try {
                File fileM4686e = C3029b.m4691j().m4686e("images");
                if (!fileM4686e.exists()) {
                    fileM4686e.mkdirs();
                }
                File file = new File(fileM4686e, System.currentTimeMillis() + C19747o.f72588d);
                if (!file.exists()) {
                    file.createNewFile();
                }
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
                bitmap.compress(Bitmap.CompressFormat.JPEG, 80, bufferedOutputStream);
                bufferedOutputStream.flush();
                bufferedOutputStream.close();
                ContentValues contentValues = new ContentValues();
                contentValues.put("datetaken", Long.valueOf(System.currentTimeMillis()));
                contentValues.put("mime_type", "image/jpeg");
                contentValues.put("_data", file.getAbsolutePath());
                fragmentActivity.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
                C6518a.m23606k(fragmentActivity.getApplicationContext(), fragmentActivity.getString(C8207R.string.shot_image_save)).m23623s();
                return;
            } catch (IOException e11) {
                e11.printStackTrace();
                return;
            }
        }
        C6518a.m23606k(fragmentActivity.getApplicationContext(), fragmentActivity.getString(C8207R.string.public_permission_external_storage_failed)).m23623s();
    }
}
