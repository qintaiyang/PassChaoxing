package p1120yf;

import android.os.MemoryFile;
import java.io.FileDescriptor;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: yf.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C41631a {

    /* renamed from: a */
    public static final int f151113a = 1;

    /* renamed from: b */
    public static final int f151114b = 2;

    /* renamed from: c */
    public static final int f151115c = 1;

    /* renamed from: d */
    public static final int f151116d = 3;

    /* renamed from: b */
    public static FileDescriptor m168600b(MemoryFile memoryFile) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        Class<?> cls;
        Method method;
        try {
            cls = Class.forName("android.os.MemoryFile");
        } catch (ClassNotFoundException e11) {
            e11.printStackTrace();
            cls = null;
        }
        if (cls == null) {
            return null;
        }
        try {
            method = cls.getMethod("getFileDescriptor", null);
        } catch (NoSuchMethodException e12) {
            e12.printStackTrace();
            method = null;
        }
        if (method == null) {
            return null;
        }
        try {
            return (FileDescriptor) method.invoke(memoryFile, null);
        } catch (IllegalAccessException e13) {
            e13.printStackTrace();
            return null;
        } catch (InvocationTargetException e14) {
            e14.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static MemoryFile m168599a(String name, int length) {
        try {
            return new MemoryFile(name, length);
        } catch (IOException e11) {
            e11.printStackTrace();
            return null;
        }
    }
}
