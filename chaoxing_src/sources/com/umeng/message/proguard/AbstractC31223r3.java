package com.umeng.message.proguard;

import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.LinkedList;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.r3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC31223r3 {

    /* renamed from: a */
    public static File f120198a;

    /* JADX WARN: Removed duplicated region for block: B:32:0x0087 A[Catch: all -> 0x0063, TRY_LEAVE, TryCatch #3 {all -> 0x0063, blocks: (B:4:0x0003, B:15:0x005c, B:30:0x0082, B:32:0x0087, B:34:0x008c, B:26:0x0072, B:27:0x0078, B:29:0x007b), top: B:45:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized void m126808a(LinkedList linkedList, File file) {
        ObjectOutputStream objectOutputStream;
        File file2;
        boolean z11;
        FileOutputStream fileOutputStream;
        try {
            System.currentTimeMillis();
            FileOutputStream fileOutputStream2 = null;
            try {
                try {
                    String str = "u_push_" + UUID.randomUUID().toString().replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "");
                    if (f120198a == null) {
                        f120198a = AbstractC31313z5.m126914a().getCacheDir();
                    }
                    file2 = new File(f120198a, str);
                    try {
                        file2.createNewFile();
                        z11 = true;
                        file2.setReadable(true);
                        fileOutputStream = new FileOutputStream(file2);
                        try {
                            objectOutputStream = new ObjectOutputStream(new BufferedOutputStream(fileOutputStream));
                        } catch (Exception unused) {
                            objectOutputStream = null;
                        } catch (Throwable th2) {
                            th = th2;
                            objectOutputStream = null;
                        }
                    } catch (Exception unused2) {
                        objectOutputStream = null;
                    }
                } catch (Exception unused3) {
                    file2 = null;
                    objectOutputStream = null;
                }
            } catch (Throwable th3) {
                th = th3;
                objectOutputStream = null;
            }
            try {
                objectOutputStream.writeObject(linkedList);
                objectOutputStream.flush();
                AbstractC31273v9.m126865a(objectOutputStream);
                AbstractC31273v9.m126865a(fileOutputStream);
            } catch (Exception unused4) {
                fileOutputStream2 = fileOutputStream;
                AbstractC31273v9.m126865a(objectOutputStream);
                AbstractC31273v9.m126865a(fileOutputStream2);
                z11 = false;
                System.currentTimeMillis();
                if (z11) {
                }
                if (file2 != null) {
                }
            } catch (Throwable th4) {
                th = th4;
                fileOutputStream2 = fileOutputStream;
                AbstractC31273v9.m126865a(objectOutputStream);
                AbstractC31273v9.m126865a(fileOutputStream2);
                throw th;
            }
            System.currentTimeMillis();
            if (z11) {
                file2.renameTo(file);
            }
            if (file2 != null) {
                try {
                    file2.delete();
                } catch (Exception unused5) {
                }
            }
        } finally {
        }
    }

    /* renamed from: a */
    public static synchronized Object m126807a(File file) {
        ObjectInputStream objectInputStream;
        FileInputStream fileInputStream;
        try {
            if (!file.exists()) {
                AtomicInteger atomicInteger = AbstractC31273v9.f120306a;
                return null;
            }
            System.currentTimeMillis();
            fileInputStream = new FileInputStream(file);
            try {
                objectInputStream = new ObjectInputStream(new BufferedInputStream(fileInputStream));
                try {
                    Object object = objectInputStream.readObject();
                    AbstractC31273v9.m126865a(objectInputStream);
                    AbstractC31273v9.m126865a(fileInputStream);
                    return object;
                } catch (Throwable unused) {
                    AbstractC31273v9.m126865a(objectInputStream);
                    AbstractC31273v9.m126865a(fileInputStream);
                    return null;
                }
            } catch (Throwable unused2) {
                objectInputStream = null;
            }
        } catch (Throwable unused3) {
            objectInputStream = null;
            fileInputStream = null;
        }
    }
}
