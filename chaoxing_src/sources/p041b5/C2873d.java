package p041b5;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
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
import p850p4.C38902a;
import p850p4.InterfaceC38904c;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: b5.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C2873d {
    /* renamed from: a */
    public static /* synthetic */ List m3208a(List list, AiPlatform aiPlatform, Context context) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Uri uri = (Uri) it.next();
            try {
                AiAnalysisFile aiAnalysisFileM3212e = aiPlatform == AiPlatform.coze ? m3212e(context, uri) : m3213f(context, uri);
                if (aiAnalysisFileM3212e != null) {
                    arrayList.add(aiAnalysisFileM3212e);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    public static LiveData<List<AiAnalysisFile>> m3210c(Context context, final List<Uri> srcList, final AiPlatform platform) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        if (srcList.isEmpty()) {
            mutableLiveData.postValue(new ArrayList());
            return mutableLiveData;
        }
        final Context applicationContext = context.getApplicationContext();
        return Transformations.map(C38902a.m158854c(new InterfaceC38904c() { // from class: b5.b
            @Override // p850p4.InterfaceC38904c
            public final Object doInBackground() {
                return C2873d.m3208a(srcList, platform, applicationContext);
            }
        }).execute(), new InterfaceC39210l() { // from class: b5.c
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C2873d.m3209b((AiCallData) obj);
            }
        });
    }

    /* renamed from: d */
    public static void m3211d(InputStream inputStream, OutputStream outputStream) throws Exception {
        byte[] bArr = new byte[524288];
        while (true) {
            int i11 = inputStream.read(bArr);
            if (i11 == -1) {
                return;
            } else {
                outputStream.write(bArr, 0, i11);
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
    public static AiAnalysisFile m3213f(Context context, Uri uri) throws Throwable {
        BitmapFactory.Options options;
        File file;
        FileOutputStream fileOutputStream;
        AiAnalysisFile aiAnalysisFile = new AiAnalysisFile(AiUriFile.factory().mo18760a(context, uri), AnalysisFileType.image);
        AiAgentImage aiAgentImageM18930d = aiAnalysisFile.m18930d();
        FileOutputStream fileOutputStream2 = null;
        try {
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = context;
        }
        try {
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
                try {
                    options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    NBSBitmapFactoryInstrumentation.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), null, options);
                    aiAgentImageM18930d.setWidth(options.outWidth);
                    aiAgentImageM18930d.setHeight(options.outHeight);
                    file = new File(C2870a.m3206c(context), C2870a.m3205b(uri.toString()));
                    fileOutputStream = new FileOutputStream(file);
                } catch (Throwable th3) {
                    th = th3;
                }
                try {
                    if (TextUtils.equals(options.outMimeType, "image/jpeg")) {
                        m3211d(new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()), fileOutputStream);
                    } else {
                        Bitmap bitmapDecodeFileDescriptor = NBSBitmapFactoryInstrumentation.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                        bitmapDecodeFileDescriptor.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                        bitmapDecodeFileDescriptor.recycle();
                    }
                    aiAgentImageM18930d.setMimeType("image/jpeg");
                    aiAgentImageM18930d.setLocalUri(Uri.fromFile(file).toString());
                    parcelFileDescriptorOpenFileDescriptor.close();
                    try {
                        fileOutputStream.close();
                    } catch (IOException unused) {
                    }
                    return aiAnalysisFile;
                } catch (Throwable th4) {
                    th = th4;
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        try {
                            parcelFileDescriptorOpenFileDescriptor.close();
                        } catch (Throwable th5) {
                            th.addSuppressed(th5);
                        }
                    }
                    throw th;
                }
            } catch (Exception e11) {
                e = e11;
                e.printStackTrace();
                if (context != 0) {
                    try {
                        context.close();
                    } catch (IOException unused2) {
                    }
                }
                return null;
            }
        } catch (Exception e12) {
            e = e12;
            context = 0;
            e.printStackTrace();
            if (context != 0) {
            }
            return null;
        } catch (Throwable th6) {
            th = th6;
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
    public static /* synthetic */ List m3209b(AiCallData aiCallData) {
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
    public static AiAnalysisFile m3212e(Context context, Uri uri) throws Throwable {
        AiAnalysisFile aiAnalysisFile = new AiAnalysisFile(AiUriFile.factory().mo18760a(context, uri), AnalysisFileType.image);
        AiAgentImage aiAgentImageM18930d = aiAnalysisFile.m18930d();
        FileOutputStream fileOutputStream = null;
        try {
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream = context;
        }
        try {
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    NBSBitmapFactoryInstrumentation.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), null, options);
                    aiAgentImageM18930d.setWidth(options.outWidth);
                    aiAgentImageM18930d.setHeight(options.outHeight);
                    File file = new File(C2870a.m3206c(context), C2870a.m3205b(uri.toString()));
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                    try {
                        m3211d(new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()), fileOutputStream2);
                        aiAgentImageM18930d.setLocalUri(Uri.fromFile(file).toString());
                        parcelFileDescriptorOpenFileDescriptor.close();
                        try {
                            fileOutputStream2.close();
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
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (Exception e11) {
                e = e11;
                e.printStackTrace();
                if (context != 0) {
                    try {
                        context.close();
                    } catch (IOException unused2) {
                    }
                }
                return null;
            }
        } catch (Exception e12) {
            e = e12;
            context = 0;
            e.printStackTrace();
            if (context != 0) {
            }
            return null;
        } catch (Throwable th6) {
            th = th6;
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
