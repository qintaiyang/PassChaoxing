package com.chaoxing.reader.epub;

import android.graphics.Bitmap;
import android.os.Environment;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import com.chaoxing.reader.epub.nativeapi.Bookmark;
import com.chaoxing.reader.epub.nativeapi.EpubDocument;
import com.chaoxing.reader.epub.nativeapi.PageInfo;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.epub.y1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23714y1 extends C23609a {

    /* renamed from: c */
    public static final String f88397c = "EPUB_READER";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.y1$a */
    public class a extends AbstractC23652k1<Object[], EpubPage> {
        @Override // com.chaoxing.reader.epub.AbstractC23652k1
        @NonNull
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public C23717z1<EpubPage> mo94836d(Object[] params) {
            C23669p c23669p = (C23669p) params[0];
            EpubPage epubPage = (EpubPage) params[1];
            C23612a2 c23612a2M95578o = c23669p.m95578o();
            Bitmap bitmap = null;
            try {
                PageInfo pageInfo = new PageInfo();
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(c23612a2M95578o.m95361o(), c23612a2M95578o.m95357k(), Bitmap.Config.ARGB_8888);
                long jCurrentTimeMillis = System.currentTimeMillis();
                int iNativeDrawPage = epubPage.m95186f() != -1 ? EpubDocument.get().nativeDrawPage(epubPage.m95182b().m95607a(), epubPage.m95184d(), bitmapCreateBitmap, pageInfo) : 0;
                if (iNativeDrawPage != 0) {
                    bitmapCreateBitmap.recycle();
                    return C23717z1.m95808a(String.format("页面绘制错误(error=%d)", Integer.valueOf(iNativeDrawPage)), epubPage);
                }
                Log.i("EPUB_READER", "draw page time : " + (System.currentTimeMillis() - jCurrentTimeMillis));
                Bookmark bookmark = pageInfo.bookmark;
                if (bookmark != null) {
                    bookmark.fileId = epubPage.m95182b().m95607a();
                    pageInfo.bookmark.pageNumber = epubPage.m95184d();
                }
                epubPage.m95191k(pageInfo);
                Bitmap bitmapM95181a = epubPage.m95181a();
                epubPage.m95189i(bitmapCreateBitmap);
                if (bitmapM95181a != null && !bitmapM95181a.isRecycled()) {
                    bitmapM95181a.recycle();
                }
                return C23717z1.m95811k(epubPage);
            } catch (Throwable th2) {
                th2.printStackTrace();
                if (0 != 0 && !bitmap.isRecycled()) {
                    bitmap.recycle();
                }
                return C23717z1.m95808a(th2.getMessage(), epubPage);
            }
        }

        @Override // com.chaoxing.reader.epub.AbstractC23652k1
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void mo95503e(Object[] params) {
            m95505g(C23717z1.m95810j((EpubPage) params[1]));
        }

        public a() {
        }

        @Override // com.chaoxing.reader.epub.AbstractC23652k1
        /* renamed from: f */
        public void mo95504f() {
            C23714y1.this.m95341e(this);
        }
    }

    /* renamed from: g */
    public final void m95804g(EpubPage page) throws IOException {
        try {
            Bitmap bitmapM95181a = page.m95181a();
            if (bitmapM95181a != null && !bitmapM95181a.isRecycled()) {
                File file = new File(Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + "demo_reader");
                if (!file.exists()) {
                    file.mkdirs();
                }
                FileOutputStream fileOutputStream = new FileOutputStream(new File(file, page.m95182b().m95607a() + "_" + page.m95184d() + "_" + System.currentTimeMillis() + ".png"));
                bitmapM95181a.compress(Bitmap.CompressFormat.PNG, 80, fileOutputStream);
                fileOutputStream.close();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: h */
    public LiveData<C23717z1<EpubPage>> m95805h(C23669p documentBinding, EpubPage newPage) {
        a aVar = new a();
        m95337a(aVar);
        return aVar.m95501b(new Object[]{documentBinding, newPage});
    }
}
