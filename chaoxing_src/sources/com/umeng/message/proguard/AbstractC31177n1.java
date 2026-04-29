package com.umeng.message.proguard;

import android.text.TextUtils;
import java.io.File;
import java.util.LinkedList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.n1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC31177n1 {
    /* renamed from: a */
    public static void m126790a(String str, C31310z2 c31310z2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        File file = new File(str);
        if (file.exists()) {
            if (file.isDirectory()) {
                LinkedList linkedList = new LinkedList();
                linkedList.push(file);
                while (!linkedList.isEmpty()) {
                    file = (File) linkedList.pop();
                    if (file.isDirectory()) {
                        if (file.isDirectory()) {
                            File[] fileArrListFiles = file.listFiles();
                            if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                                for (File file2 : fileArrListFiles) {
                                    if (file2.isDirectory()) {
                                        linkedList.push(file2);
                                    } else if (c31310z2 == null || c31310z2.accept(file2)) {
                                        file2.delete();
                                    }
                                }
                            } else if (c31310z2 == null || c31310z2.accept(file)) {
                                file.delete();
                            }
                        }
                    } else if (c31310z2 == null || c31310z2.accept(file)) {
                        file.delete();
                    }
                }
            }
            file.delete();
        }
    }

    /* renamed from: a */
    public static long m126789a(File file) {
        long length = 0;
        if (!file.exists()) {
            return 0L;
        }
        if (!file.isDirectory()) {
            return file.length();
        }
        LinkedList linkedList = new LinkedList();
        linkedList.push(file);
        while (!linkedList.isEmpty()) {
            File[] fileArrListFiles = ((File) linkedList.pop()).listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    if (file2.isDirectory()) {
                        linkedList.push(file2);
                    } else {
                        length += file2.length();
                    }
                }
            }
        }
        return length;
    }
}
