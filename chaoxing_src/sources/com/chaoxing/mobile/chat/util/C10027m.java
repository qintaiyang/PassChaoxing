package com.chaoxing.mobile.chat.util;

import com.arthenica.ffmpegkit.C4550h;
import com.arthenica.ffmpegkit.C4551i;
import com.arthenica.ffmpegkit.C4564w;
import com.chaoxing.android.log.C6335d;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.util.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10027m {

    /* renamed from: a */
    public static final String f33526a = "FFmpegUtils";

    /* renamed from: a */
    public static ArrayList<byte[]> m38288a(String inputPath) {
        ArrayList<byte[]> arrayList = new ArrayList<>();
        File file = new File(inputPath + ".pcm");
        try {
            try {
                if (file.exists()) {
                    file.delete();
                }
                String str = "-i " + inputPath + " -f s16le -ar 16000 -ac 1 -acodec pcm_s16le " + file.getAbsolutePath();
                C6335d.m22919d().mo22909i(f33526a, "convertAMRtoPCM = " + str);
                C4551i c4551iM12213c = C4550h.m12213c(str);
                if (C4564w.m12316c(c4551iM12213c.mo12162j())) {
                    FileInputStream fileInputStream = new FileInputStream(file);
                    try {
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i11 = fileInputStream.read(bArr);
                            if (i11 == -1) {
                                break;
                            }
                            byte[] bArr2 = new byte[i11];
                            System.arraycopy(bArr, 0, bArr2, 0, i11);
                            arrayList.add(bArr2);
                        }
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                } else {
                    String strMo12169r = c4551iM12213c.mo12169r();
                    C6335d.m22919d().mo22909i(f33526a, "FFmpeg command failed = " + strMo12169r);
                }
                if (file.exists()) {
                    file.delete();
                    return arrayList;
                }
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22903b(f33526a, "convertAMRtoPCMe", e11);
                if (file.exists()) {
                    file.delete();
                }
            }
            return arrayList;
        } catch (Throwable th4) {
            if (file.exists()) {
                file.delete();
            }
            throw th4;
        }
    }
}
