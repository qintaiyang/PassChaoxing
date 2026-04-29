package com.chaoxing.imageeditlibrary.editimage.task;

import android.annotation.TargetApi;
import android.app.Dialog;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PaintFlagsDrawFilter;
import android.os.AsyncTask;
import com.chaoxing.imageeditlibrary.BaseEditActivity;
import com.chaoxing.imageeditlibrary.C7489R;
import com.chaoxing.imageeditlibrary.editimage.EditImageActivity;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import mc.InterfaceC37730e;
import tc.C40273d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.imageeditlibrary.editimage.task.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class AbstractAsyncTaskC7553a extends AsyncTask<Bitmap, Void, Bitmap> {
    private Dialog dialog;
    private final InterfaceC37730e inte;
    private int mColorConfig;
    protected EditImageActivity mContext;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.task.a$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (AbstractAsyncTaskC7553a.this.inte != null) {
                AbstractAsyncTaskC7553a.this.inte.mo28149a();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ Bitmap doInBackground(Bitmap[] bitmapArr) {
        NBSRunnableInstrumentation.preRunMethod(this);
        Bitmap bitmapDoInBackground2 = doInBackground2(bitmapArr);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return bitmapDoInBackground2;
    }

    public abstract void handleImage(Canvas canvas, Matrix matrix);

    public abstract void onPostResult(Bitmap bitmap);

    public AbstractAsyncTaskC7553a(EditImageActivity editImageActivity, InterfaceC37730e interfaceC37730e, int i11) {
        this.mContext = editImageActivity;
        this.inte = interfaceC37730e;
        this.mColorConfig = i11;
    }

    /* renamed from: doInBackground, reason: avoid collision after fix types in other method */
    public Bitmap doInBackground2(Bitmap... bitmapArr) {
        NBSRunnableInstrumentation.preRunMethod(this);
        Matrix matrixM28340v = this.mContext.f23978a.m28340v(null);
        Bitmap.Config config = Bitmap.Config.RGB_565;
        if (this.mColorConfig == 1) {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap bitmap = bitmapArr[0];
        if (bitmap == null || bitmap.isRecycled()) {
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
        try {
            Bitmap bitmapCopy = Bitmap.createBitmap(bitmapArr[0]).copy(config, true);
            Canvas canvas = new Canvas(bitmapCopy);
            canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
            float[] fArr = new float[9];
            matrixM28340v.getValues(fArr);
            C40273d c40273dM163528c = new C40273d(fArr).m163528c();
            Matrix matrix = new Matrix();
            matrix.setValues(c40273dM163528c.m163527b());
            handleImage(canvas, matrix);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bitmapCopy;
        } catch (Exception e11) {
            e11.printStackTrace();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public void onCancelled() {
        super.onCancelled();
        Dialog dialog = this.dialog;
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(Bitmap bitmap) {
        super.onPostExecute((AbstractAsyncTaskC7553a) bitmap);
        onPostResult(bitmap);
        this.mContext.runOnUiThread(new a());
        Dialog dialog = this.dialog;
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    @Override // android.os.AsyncTask
    public void onPreExecute() {
        super.onPreExecute();
        if (this.mContext.isFinishing()) {
            return;
        }
        this.dialog = BaseEditActivity.m27855T4(this.mContext, C7489R.string.image_edit_saving_image, false);
    }

    @Override // android.os.AsyncTask
    @TargetApi(11)
    public void onCancelled(Bitmap bitmap) {
        super.onCancelled((AbstractAsyncTaskC7553a) bitmap);
        Dialog dialog = this.dialog;
        if (dialog != null) {
            dialog.dismiss();
        }
    }
}
