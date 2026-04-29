package com.baidu.platform.comjni.engine;

import android.os.Handler;
import android.os.Message;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class MessageProxy {

    /* renamed from: a */
    private static final SparseArray<List<Handler>> f15265a = new SparseArray<>();

    public static void destroy() {
        int size = f15265a.size();
        for (int i11 = 0; i11 < size; i11++) {
            SparseArray<List<Handler>> sparseArray = f15265a;
            List<Handler> list = sparseArray.get(sparseArray.keyAt(i11));
            if (list != null) {
                list.clear();
            }
        }
        f15265a.clear();
    }

    public static void dispatchMessage(int i11, int i12, int i13, long j11) {
        SparseArray<List<Handler>> sparseArray = f15265a;
        synchronized (sparseArray) {
            try {
                List<Handler> list = sparseArray.get(i11);
                if (list != null && !list.isEmpty()) {
                    for (Handler handler : list) {
                        Message messageObtain = Message.obtain(handler, i11, i12, i13, Long.valueOf(j11));
                        if (i11 == 39 && (i12 == 0 || i12 == 1)) {
                            handler.handleMessage(messageObtain);
                        } else {
                            messageObtain.sendToTarget();
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void registerMessageHandler(int i11, Handler handler) {
        if (handler == null) {
            return;
        }
        SparseArray<List<Handler>> sparseArray = f15265a;
        synchronized (sparseArray) {
            try {
                List<Handler> list = sparseArray.get(i11);
                if (list == null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(handler);
                    sparseArray.put(i11, arrayList);
                } else if (!list.contains(handler)) {
                    list.add(handler);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void unRegisterMessageHandler(int i11, Handler handler) {
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            SparseArray<List<Handler>> sparseArray = f15265a;
            synchronized (sparseArray) {
                try {
                    List<Handler> list = sparseArray.get(i11);
                    if (list != null) {
                        list.remove(handler);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
