package lk;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.pdf.PdfDocument;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.print.PageRange;
import android.print.PrintAttributes;
import android.print.PrintDocumentAdapter;
import android.print.PrintDocumentInfo;
import android.print.pdf.PrintedPdfDocument;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: lk.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C37472a extends PrintDocumentAdapter {

    /* renamed from: a */
    public final Context f138349a;

    /* renamed from: b */
    public String f138350b;

    /* renamed from: c */
    public final List<Bitmap> f138351c;

    /* renamed from: d */
    public File f138352d;

    public C37472a(Context context, String file, List<Bitmap> uris) {
        this.f138349a = context;
        this.f138350b = file;
        this.f138351c = uris;
    }

    @Override // android.print.PrintDocumentAdapter
    public void onLayout(PrintAttributes oldAttributes, PrintAttributes newAttributes, CancellationSignal cancellationSignal, PrintDocumentAdapter.LayoutResultCallback callback, Bundle metadata) {
        if (cancellationSignal.isCanceled()) {
            callback.onLayoutCancelled();
            return;
        }
        if (this.f138350b != null) {
            File file = new File(this.f138350b);
            this.f138352d = file;
            if (!file.exists()) {
                callback.onLayoutFailed("Page count is zero.");
                return;
            }
        }
        callback.onLayoutFinished(new PrintDocumentInfo.Builder("name").setContentType(0).setPageCount(-1).build(), true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0048 A[Catch: IOException -> 0x004d, PHI: r2 r14
  0x0048: PHI (r2v6 ??) = (r2v3 ??), (r2v4 ??), (r2v10 ??) binds: [B:42:0x006d, B:49:0x007a, B:22:0x0045] A[DONT_GENERATE, DONT_INLINE]
  0x0048: PHI (r14v9 ??) = (r14v6 ??), (r14v7 ??), (r14v18 ??) binds: [B:42:0x006d, B:49:0x007a, B:22:0x0045] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #5 {IOException -> 0x004d, blocks: (B:22:0x0045, B:23:0x0048, B:41:0x006a, B:48:0x0077), top: B:74:0x000f }] */
    /* JADX WARN: Type inference failed for: r14v0, types: [android.os.CancellationSignal] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v18, types: [java.io.FileOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r14v20 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10, types: [int] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    @Override // android.print.PrintDocumentAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onWrite(PageRange[] pageRangeArr, ParcelFileDescriptor parcelFileDescriptor, CancellationSignal cancellationSignal, PrintDocumentAdapter.WriteResultCallback writeResultCallback) throws Throwable {
        if (cancellationSignal.isCanceled()) {
            writeResultCallback.onWriteCancelled();
            return;
        }
        ?? r22 = 0;
        r22 = 0;
        r22 = 0;
        r22 = 0;
        try {
            try {
                if (this.f138351c == null) {
                    try {
                        FileInputStream fileInputStream = new FileInputStream(String.valueOf(this.f138350b));
                        try {
                            cancellationSignal = new FileOutputStream(parcelFileDescriptor.getFileDescriptor());
                            try {
                                byte[] bArr = new byte[1024];
                                while (true) {
                                    r22 = fileInputStream.read(bArr);
                                    if (r22 <= 0) {
                                        break;
                                    } else {
                                        cancellationSignal.write(bArr, 0, r22);
                                    }
                                }
                                writeResultCallback.onWriteFinished(new PageRange[]{PageRange.ALL_PAGES});
                                fileInputStream.close();
                            } catch (FileNotFoundException e11) {
                                e = e11;
                                r22 = fileInputStream;
                                cancellationSignal = cancellationSignal;
                                e.printStackTrace();
                                if (r22 != 0) {
                                    r22.close();
                                }
                                if (cancellationSignal != 0) {
                                    cancellationSignal.close();
                                }
                                return;
                            } catch (Exception e12) {
                                e = e12;
                                r22 = fileInputStream;
                                cancellationSignal = cancellationSignal;
                                e.printStackTrace();
                                if (r22 != 0) {
                                    r22.close();
                                }
                                if (cancellationSignal != 0) {
                                }
                                return;
                            } catch (Throwable th2) {
                                th = th2;
                                r22 = fileInputStream;
                                if (r22 != 0) {
                                    try {
                                        r22.close();
                                    } catch (IOException e13) {
                                        e13.printStackTrace();
                                        throw th;
                                    }
                                }
                                if (cancellationSignal != 0) {
                                    cancellationSignal.close();
                                }
                                throw th;
                            }
                        } catch (FileNotFoundException e14) {
                            e = e14;
                            cancellationSignal = 0;
                        } catch (Exception e15) {
                            e = e15;
                            cancellationSignal = 0;
                        } catch (Throwable th3) {
                            th = th3;
                            cancellationSignal = 0;
                        }
                    } catch (FileNotFoundException e16) {
                        e = e16;
                        cancellationSignal = 0;
                    } catch (Exception e17) {
                        e = e17;
                        cancellationSignal = 0;
                    } catch (Throwable th4) {
                        th = th4;
                        cancellationSignal = 0;
                    }
                    cancellationSignal.close();
                    return;
                }
                try {
                    PrintedPdfDocument printedPdfDocument = new PrintedPdfDocument(this.f138349a, new PrintAttributes.Builder().setMediaSize(PrintAttributes.MediaSize.ISO_A4).setResolution(new PrintAttributes.Resolution("RESOLUTION_ID", "Resolution", 300, 300)).setMinMargins(PrintAttributes.Margins.NO_MARGINS).build());
                    PdfDocument.PageInfo pageInfoCreate = new PdfDocument.PageInfo.Builder(800, 1000, this.f138351c.size()).create();
                    for (int i11 = 0; i11 < this.f138351c.size(); i11++) {
                        if (cancellationSignal.isCanceled()) {
                            writeResultCallback.onWriteCancelled();
                            printedPdfDocument.close();
                            return;
                        }
                        PdfDocument.Page pageStartPage = printedPdfDocument.startPage(pageInfoCreate);
                        Canvas canvas = pageStartPage.getCanvas();
                        Bitmap bitmap = this.f138351c.get(i11);
                        Matrix matrix = new Matrix();
                        float width = canvas.getWidth() / bitmap.getWidth();
                        matrix.setScale(width, width);
                        canvas.drawBitmap(bitmap, matrix, null);
                        printedPdfDocument.finishPage(pageStartPage);
                    }
                    printedPdfDocument.writeTo(new FileOutputStream(parcelFileDescriptor.getFileDescriptor()));
                    writeResultCallback.onWriteFinished(new PageRange[]{PageRange.ALL_PAGES});
                    printedPdfDocument.close();
                } catch (IOException e18) {
                    writeResultCallback.onWriteFailed(e18.toString());
                }
            } catch (IOException e19) {
                e19.printStackTrace();
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }
}
