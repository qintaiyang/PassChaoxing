package p018b5;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.chaoxing.aicommon.async2.AiCallData;
import com.chaoxing.aicommon.file.AiUriFile;
import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.analysis.AnalysisFileType;
import com.chaoxing.aicore.data.AiAgentImage;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p311p4.C6610a;
import p311p4.InterfaceC6612c;
import p342s4.C7183e;
import q50.l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: b5.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C2603d {
    /* renamed from: a */
    public static /* synthetic */ List m1943a(List list, AiPlatform aiPlatform, Context context) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Uri uri = (Uri) it.next();
            try {
                AiAnalysisFile aiAnalysisFileM1947e = aiPlatform == AiPlatform.coze ? m1947e(context, uri) : m1948f(context, uri);
                if (aiAnalysisFileM1947e != null) {
                    arrayList.add(aiAnalysisFileM1947e);
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    public static LiveData<List<AiAnalysisFile>> m1945c(Context context, final List<Uri> srcList, final AiPlatform platform) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        if (srcList.isEmpty()) {
            mutableLiveData.postValue(new ArrayList());
            return mutableLiveData;
        }
        final Context applicationContext = context.getApplicationContext();
        return Transformations.map(C6610a.m21747c(new InterfaceC6612c() { // from class: b5.b
            @Override // p311p4.InterfaceC6612c
            public final Object doInBackground() {
                return C2603d.m1943a(srcList, platform, applicationContext);
            }
        }).execute(), new l() { // from class: b5.c
            public final Object invoke(Object obj) {
                return C2603d.m1944b((AiCallData) obj);
            }
        });
    }

    /* renamed from: d */
    public static void m1946d(InputStream inputStream, OutputStream outputStream) throws Exception {
        byte[] bArr = new byte[524288];
        while (true) {
            int i9 = inputStream.read(bArr);
            if (i9 == -1) {
                return;
            } else {
                outputStream.write(bArr, 0, i9);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.io.FileOutputStream] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static AiAnalysisFile m1948f(Context context, Uri uri) throws Throwable {
        BitmapFactory.Options options;
        File file;
        FileOutputStream fileOutputStream;
        AiAnalysisFile aiAnalysisFile = new AiAnalysisFile(AiUriFile.factory().mo15490a(context, uri), AnalysisFileType.image);
        AiAgentImage aiAgentImageM15670d = aiAnalysisFile.m15670d();
        FileOutputStream fileOutputStream2 = null;
        try {
        } catch (Throwable th) {
            th = th;
            fileOutputStream2 = context;
        }
        try {
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
                try {
                    options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    NBSBitmapFactoryInstrumentation.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), (Rect) null, options);
                    aiAgentImageM15670d.setWidth(options.outWidth);
                    aiAgentImageM15670d.setHeight(options.outHeight);
                    file = new File(C2600a.m1941c(context), C2600a.m1940b(uri.toString()));
                    fileOutputStream = new FileOutputStream(file);
                } catch (Throwable th2) {
                    th = th2;
                }
                try {
                    if (TextUtils.equals(options.outMimeType, C7183e.f22580h)) {
                        m1946d(new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()), fileOutputStream);
                    } else {
                        Bitmap bitmapDecodeFileDescriptor = NBSBitmapFactoryInstrumentation.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                        bitmapDecodeFileDescriptor.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                        bitmapDecodeFileDescriptor.recycle();
                    }
                    aiAgentImageM15670d.setMimeType(C7183e.f22580h);
                    aiAgentImageM15670d.setLocalUri(Uri.fromFile(file).toString());
                    parcelFileDescriptorOpenFileDescriptor.close();
                    try {
                        fileOutputStream.close();
                    } catch (IOException unused) {
                    }
                    return aiAnalysisFile;
                } catch (Throwable th3) {
                    th = th3;
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        try {
                            parcelFileDescriptorOpenFileDescriptor.close();
                        } catch (Throwable th4) {
                            th.addSuppressed(th4);
                        }
                    }
                    throw th;
                }
            } catch (Exception e10) {
                e = e10;
                e.printStackTrace();
                if (context != 0) {
                    try {
                        context.close();
                    } catch (IOException unused2) {
                    }
                }
                return null;
            }
        } catch (Exception e11) {
            e = e11;
            context = 0;
            e.printStackTrace();
            if (context != 0) {
            }
            return null;
        } catch (Throwable th5) {
            th = th5;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException unused3) {
                }
            }
            throw th;
        }
    }

    /* renamed from: b */
    public static /* synthetic */ List m1944b(AiCallData aiCallData) {
        if (aiCallData.getData() != null) {
            return (List) aiCallData.getData();
        }
        return new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0089 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.io.FileOutputStream] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static AiAnalysisFile m1947e(Context context, Uri uri) throws Throwable {
        AiAnalysisFile aiAnalysisFile = new AiAnalysisFile(AiUriFile.factory().mo15490a(context, uri), AnalysisFileType.image);
        AiAgentImage aiAgentImageM15670d = aiAnalysisFile.m15670d();
        FileOutputStream fileOutputStream = null;
        try {
        } catch (Throwable th) {
            th = th;
            fileOutputStream = context;
        }
        try {
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    NBSBitmapFactoryInstrumentation.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), (Rect) null, options);
                    aiAgentImageM15670d.setWidth(options.outWidth);
                    aiAgentImageM15670d.setHeight(options.outHeight);
                    File file = new File(C2600a.m1941c(context), C2600a.m1940b(uri.toString()));
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                    try {
                        m1946d(new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()), fileOutputStream2);
                        aiAgentImageM15670d.setLocalUri(Uri.fromFile(file).toString());
                        parcelFileDescriptorOpenFileDescriptor.close();
                        try {
                            fileOutputStream2.close();
                        } catch (IOException unused) {
                        }
                        return aiAnalysisFile;
                    } catch (Throwable th2) {
                        th = th2;
                        if (parcelFileDescriptorOpenFileDescriptor != null) {
                            try {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            } catch (Throwable th3) {
                                th.addSuppressed(th3);
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Exception e10) {
                e = e10;
                e.printStackTrace();
                if (context != 0) {
                    try {
                        context.close();
                    } catch (IOException unused2) {
                    }
                }
                return null;
            }
        } catch (Exception e11) {
            e = e11;
            context = 0;
            e.printStackTrace();
            if (context != 0) {
            }
            return null;
        } catch (Throwable th5) {
            th = th5;
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch (IOException unused3) {
                }
            }
            throw th;
        }
    }
}
