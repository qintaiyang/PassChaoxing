package com.chaoxing.mobile.note.manager;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.ExifInterface;
import android.text.TextUtils;
import com.chaoxing.mobile.note.C17358m;
import com.chaoxing.mobile.note.NoteImage;
import com.chaoxing.mobile.util.C22798v;
import com.chaoxing.mobile.util.C22802x;
import com.chaoxing.mobile.util.InterfaceC22771h0;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p294to.TData;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.io.IOException;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.note.manager.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17372n {

    /* renamed from: d */
    public static final int f62257d = 1920;

    /* renamed from: a */
    public Context f62258a;

    /* renamed from: b */
    public C17358m f62259b;

    /* renamed from: c */
    public int f62260c = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.manager.n$a */
    public class a implements InterfaceC40499d<TData<C17358m>> {
        public a() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<C17358m> noteUploadImageTData) {
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.manager.n$b */
    public class b implements InterfaceC40498c<TData<C17358m>> {
        public b() {
        }

        /* renamed from: a */
        public TData<C17358m> m67567a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (AccountManager.m97946E().m98012c0()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            C17372n c17372n = C17372n.this;
            TData<C17358m> tDataM67565f = c17372n.m67565f(c17372n.f62259b);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataM67565f;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TData<C17358m> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TData<C17358m> tDataM67567a = m67567a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataM67567a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.manager.n$c */
    public class c implements InterfaceC22771h0 {
        public c() {
        }

        @Override // com.chaoxing.mobile.util.InterfaceC22771h0
        /* renamed from: a */
        public void mo67568a(long bytesWritten, long contentLength, boolean done) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.manager.n$d */
    public interface d {
        /* renamed from: a */
        void mo33433a(TData<C17358m> result);

        void onProgress(long upload, long total);

        void onStart();
    }

    public C17372n(Context context) {
        this.f62258a = context;
    }

    /* renamed from: d */
    public static int m67562d(String path) {
        try {
            File file = new File(path);
            if (file.isFile() && file.exists()) {
                int attributeInt = new ExifInterface(path).getAttributeInt(androidx.exifinterface.media.ExifInterface.TAG_ORIENTATION, 1);
                if (attributeInt == 3) {
                    return 180;
                }
                if (attributeInt == 6) {
                    return 90;
                }
                if (attributeInt == 8) {
                    return 270;
                }
            }
            return 0;
        } catch (IOException e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Bitmap m67563c(String path) {
        int i11;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        NBSBitmapFactoryInstrumentation.decodeFile(path, options);
        int i12 = options.outWidth;
        int i13 = options.outHeight;
        if (i13 < i12) {
            i11 = i13 > 1920 ? i13 / 1920 : 1;
        } else if (i12 > 1920) {
            i11 = i12 / 1920;
        }
        options.inJustDecodeBounds = false;
        options.inSampleSize = i11;
        options.inPurgeable = true;
        options.inInputShareable = true;
        return NBSBitmapFactoryInstrumentation.decodeFile(path, options);
    }

    /* renamed from: e */
    public void m67564e(d mUploadFileListener) {
        if (mUploadFileListener != null) {
            mUploadFileListener.onStart();
        }
        C40496a.m164887c().mo31222a(new b()).mo31205b(new a());
    }

    /* renamed from: f */
    public final TData<C17358m> m67565f(C17358m uploadImage) {
        if (uploadImage == null) {
            return null;
        }
        NoteImage noteImageM67446b = uploadImage.m67446b();
        TData<C17358m> tData = new TData<>();
        tData.setData(uploadImage);
        if (TextUtils.isEmpty(noteImageM67446b.getLocalPath())) {
            tData.setResult(0);
            tData.setErrorMsg("图片地址为空");
            return tData;
        }
        try {
            File file = new File(noteImageM67446b.getLocalPath());
            if (!file.exists()) {
                tData.setResult(0);
                tData.setErrorMsg("图片不存在");
                return tData;
            }
            if (!noteImageM67446b.isUploadOriginal() && file.length() > 204800) {
                String strM91543h = C22802x.m91543h(noteImageM67446b.getLocalPath());
                if (TextUtils.isEmpty(strM91543h)) {
                    tData.setResult(0);
                    tData.setErrorMsg("图片不存在");
                    return tData;
                }
                File file2 = new File(strM91543h);
                noteImageM67446b.setLocalPath(strM91543h);
                file = file2;
            }
            this.f62260c = 0;
            if (file.exists()) {
                if (TextUtils.isEmpty(C22798v.m91501r(this.f62258a, noteImageM67446b, new c()))) {
                    tData.setResult(0);
                    return tData;
                }
                tData.setResult(1);
                return tData;
            }
            tData.setResult(0);
            if (!file.isFile()) {
                tData.setErrorMsg("图片不存在");
                return tData;
            }
            tData.setResult(2);
            tData.setErrorMsg("图片过大，请裁剪后上传");
            return tData;
        } catch (Exception e11) {
            tData.setResult(0);
            tData.setErrorMsg(e11.getMessage());
            e11.printStackTrace();
            return tData;
        }
    }

    public C17372n(C17358m uploadImage, Context context) {
        this.f62258a = context;
        this.f62259b = uploadImage;
    }
}
