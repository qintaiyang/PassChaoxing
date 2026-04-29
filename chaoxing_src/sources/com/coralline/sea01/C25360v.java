package com.coralline.sea01;

import android.os.Process;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25360v {

    /* renamed from: a */
    public static final String[] f96521a = {"magisk", "zygisk", "/data/adb/modules", "shamiko", "KSU", "KernalSU"};

    /* renamed from: a */
    public static int m103659a(int i11) throws IOException {
        while (i11 <= Process.myPid()) {
            File file = new File("/proc/" + i11 + "/mountinfo");
            if (file.exists()) {
                try {
                    BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line != null) {
                                for (String str : f96521a) {
                                    if (line.contains(str)) {
                                        bufferedReader.close();
                                        return 1;
                                    }
                                }
                            } else {
                                bufferedReader.close();
                                break;
                            }
                        } finally {
                        }
                    }
                } catch (Exception e11) {
                    C25291a.m103473a("checkMountInfo Exception:").append(e11.getMessage());
                }
            }
            i11++;
        }
        return 0;
    }
}
