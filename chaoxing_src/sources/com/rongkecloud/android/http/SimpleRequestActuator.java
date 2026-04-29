package com.rongkecloud.android.http;

import android.content.Context;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class SimpleRequestActuator {
    private static final int DEFAULT_CORE_POOL_SIZE = 4;
    private static final String TAG = "SimpleRequestActuator";
    private Context context;
    private final ThreadPoolExecutor mNewCachedThreadPool;
    private ConcurrentHashMap<String, RequestTask> requestList;

    public SimpleRequestActuator() {
        this(null, 4);
    }

    public SimpleRequestActuator(Context context) {
        this(context, 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addRequest(String str, RequestTask requestTask) {
        if (str == null || requestTask == null) {
            return;
        }
        this.requestList.put(str, requestTask);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeRequest(String str) {
        if (str != null) {
            this.requestList.remove(str);
        }
    }

    public boolean cancelRequest(String str) {
        Iterator<Runnable> it = this.mNewCachedThreadPool.getQueue().iterator();
        while (it.hasNext()) {
            Runnable next = it.next();
            if (next.getClass() == RequestTask.class) {
                RequestTask requestTask = (RequestTask) next;
                if (requestTask.getRequest().requesterId.equals(str)) {
                    requestTask.getRequest().setCalcel(true);
                    it.remove();
                    return true;
                }
            }
        }
        RequestTask requestTaskRemove = this.requestList.remove(str);
        if (requestTaskRemove == null) {
            return false;
        }
        requestTaskRemove.getRequest().setCalcel(true);
        return true;
    }

    public void execute(Request request) {
        this.mNewCachedThreadPool.execute(new RequestTask(request));
    }

    public void interuptAllRequest() {
        while (true) {
            Runnable runnablePoll = this.mNewCachedThreadPool.getQueue().poll();
            if (runnablePoll == null) {
                break;
            } else if (runnablePoll.getClass() == RequestTask.class) {
                ((RequestTask) runnablePoll).getRequest().setCalcel(true);
            }
        }
        Iterator<Map.Entry<String, RequestTask>> it = this.requestList.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().getRequest().setCalcel(true);
            it.remove();
        }
    }

    public SimpleRequestActuator(Context context, int i11) {
        this.requestList = new ConcurrentHashMap<>();
        this.mNewCachedThreadPool = new ThreadPoolExecutor(i11, i11, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()) { // from class: com.rongkecloud.android.http.SimpleRequestActuator.1
            @Override // java.util.concurrent.ThreadPoolExecutor
            public void afterExecute(Runnable runnable, Throwable th2) {
                super.afterExecute(runnable, th2);
                if (runnable.getClass() == RequestTask.class) {
                    SimpleRequestActuator.this.removeRequest(((RequestTask) runnable).getRequest().requesterId);
                }
            }

            @Override // java.util.concurrent.ThreadPoolExecutor
            public void beforeExecute(Thread thread, Runnable runnable) {
                super.beforeExecute(thread, runnable);
                if (runnable.getClass() == RequestTask.class) {
                    RequestTask requestTask = (RequestTask) runnable;
                    SimpleRequestActuator.this.addRequest(requestTask.getRequest().requesterId, requestTask);
                }
            }
        };
        this.context = context;
    }

    public SimpleRequestActuator(int i11) {
        this(null, i11);
    }
}
