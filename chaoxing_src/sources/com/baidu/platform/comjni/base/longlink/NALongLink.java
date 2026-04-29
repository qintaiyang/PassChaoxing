package com.baidu.platform.comjni.base.longlink;

import android.util.Log;
import com.baidu.platform.comapi.JNIInitializer;
import com.baidu.platform.comapi.longlink.ELongLinkStatus;
import com.baidu.platform.comapi.longlink.LongLinkDataCallback;
import com.baidu.platform.comapi.longlink.LongLinkFileData;
import com.baidu.platform.comjni.JNIBaseApi;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class NALongLink extends JNIBaseApi {

    /* renamed from: a */
    private static Map<Integer, LinkedList<Object>> f15263a = new ConcurrentHashMap();

    /* renamed from: b */
    private static ELongLinkStatus[] f15264b = {ELongLinkStatus.f14734OK, ELongLinkStatus.SendFormatError, ELongLinkStatus.SendUnRegistered, ELongLinkStatus.SendLimited, ELongLinkStatus.SendDataLenLimited, ELongLinkStatus.SendInvalidReqID, ELongLinkStatus.ResultConnectError, ELongLinkStatus.ResultSendError, ELongLinkStatus.ResultTimeout, ELongLinkStatus.ResultServerError, ELongLinkStatus.CloudStop, ELongLinkStatus.CloudRestart};

    private static native long nativeCreate();

    private static native boolean nativeInit(long j11, String str, String str2);

    private static native boolean nativeRegister(long j11, int i11);

    private static native int nativeRelease(long j11);

    private static native int nativeSendData(long j11, int i11, int i12, byte[] bArr);

    private static native int nativeSendFileData(long j11, int i11, int i12, String str, ArrayList<LongLinkFileData> arrayList);

    private static native boolean nativeStart(long j11);

    private static native boolean nativeStop(long j11);

    private static native boolean nativeUnRegister(long j11, int i11);

    public static boolean onJNILongLinkDataCallback(int i11, int i12, int i13, byte[] bArr, boolean z11) throws Exception {
        LinkedList linkedList;
        Log.e("JNILongLink", "onJNILongLinkDataCallback:" + i11 + " status:" + i12 + " reqId:" + i13 + " isPush:" + z11);
        if (i12 < 0 || i12 >= f15264b.length) {
            Log.e("JNILongLink", "invalid status = " + i12);
            if (JNIInitializer.isDebug()) {
                throw new IndexOutOfBoundsException();
            }
            return false;
        }
        if (bArr == null || bArr.length <= 0) {
            bArr = new byte[0];
        }
        synchronized (NALongLink.class) {
            try {
                LinkedList<Object> linkedList2 = f15263a.get(Integer.valueOf(i11));
                linkedList = linkedList2 != null ? new LinkedList(linkedList2) : null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (linkedList == null || linkedList.size() <= 0) {
            return true;
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (next != null) {
                try {
                    if (next instanceof LongLinkDataCallback) {
                        ELongLinkStatus eLongLinkStatus = f15264b[i12];
                        eLongLinkStatus.setRequestId(i13);
                        String name = next.getClass().getName();
                        Log.d("JNILongLink", "className = " + name);
                        ((LongLinkDataCallback) next).onReceiveData(eLongLinkStatus, i13, bArr, z11);
                        Log.d("JNILongLink", "className = " + name + "done");
                    }
                } catch (Exception e11) {
                    Log.e("JNILongLink", "className = " + next.getClass().getName() + ",exception = " + e11.toString());
                    if (JNIInitializer.isDebug()) {
                        throw e11;
                    }
                }
            }
        }
        return true;
    }

    public static boolean register(long j11, int i11, Object obj) {
        boolean z11;
        if (obj != null) {
            Log.e("JNILongLink", "register moduleId = " + i11 + ", callback = " + obj.getClass().getName());
        } else {
            Log.e("JNILongLink", "register moduleId = " + i11 + ", callback = " + obj);
        }
        synchronized (NALongLink.class) {
            try {
                LinkedList<Object> linkedList = f15263a.get(Integer.valueOf(i11));
                if (linkedList == null) {
                    LinkedList<Object> linkedList2 = new LinkedList<>();
                    linkedList2.add(obj);
                    f15263a.put(Integer.valueOf(i11), linkedList2);
                    z11 = true;
                } else {
                    z11 = false;
                    if (!linkedList.contains(obj)) {
                        linkedList.add(obj);
                        f15263a.put(Integer.valueOf(i11), linkedList);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z11) {
            return nativeRegister(j11, i11);
        }
        return true;
    }

    public static boolean unRegister(long j11, int i11, Object obj) {
        LinkedList<Object> linkedList;
        if (obj != null) {
            Log.e("JNILongLink", "unegister moduleId = " + i11 + ", callback = " + obj.getClass().getName());
        } else {
            Log.e("JNILongLink", "unregister moduleId = " + i11 + ", callback = " + obj);
        }
        synchronized (NALongLink.class) {
            try {
                linkedList = f15263a.get(Integer.valueOf(i11));
                if (linkedList != null) {
                    if (obj != null) {
                        linkedList.remove(obj);
                    }
                    if (linkedList.isEmpty()) {
                        f15263a.remove(Integer.valueOf(i11));
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (linkedList == null) {
            return false;
        }
        if (linkedList.isEmpty()) {
            return nativeUnRegister(j11, i11);
        }
        return true;
    }

    public static long create() {
        return nativeCreate();
    }

    public static boolean init(long j11, String str, String str2) {
        return nativeInit(j11, str, str2);
    }

    public static int release(long j11) {
        return nativeRelease(j11);
    }

    public static int sendData(long j11, int i11, int i12, byte[] bArr) {
        return nativeSendData(j11, i11, i12, bArr);
    }

    public static int sendFileData(long j11, int i11, int i12, String str, ArrayList<LongLinkFileData> arrayList) {
        return nativeSendFileData(j11, i11, i12, str, arrayList);
    }

    public static boolean start(long j11) {
        return nativeStart(j11);
    }

    public static boolean stop(long j11) {
        return nativeStop(j11);
    }
}
