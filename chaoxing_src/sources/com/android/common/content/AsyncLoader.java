package com.android.common.content;

import android.os.Handler;
import android.os.Message;
import com.chaoxing.android.log.C6335d;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AsyncLoader<Param, Progress, Result> {
    private static final int WHAT_POST_EXECUTE = 1;
    private static final int WHAT_UPDATE_PROGRESS = 0;
    private Handler handler = new Handler() { // from class: com.android.common.content.AsyncLoader.1
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            int i11 = msg.what;
            if (i11 == 1) {
                Object obj = msg.obj;
                if (obj != null && (obj instanceof LoaderThread)) {
                    LoaderThread loaderThread = (LoaderThread) obj;
                    if (loaderThread == AsyncLoader.this.loaderThread) {
                        AsyncLoader.this.running = false;
                        AsyncLoader.this.onPostExecute(loaderThread.result);
                    } else {
                        C6335d.m22919d().mo22952m("thread!=loadThread");
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                } else {
                    C6335d.m22919d().mo22952m("obj == null || !(obj instanceof LoaderThread");
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
            } else if (i11 == 0) {
                AsyncLoader.this.onProgressUpdate((Object[]) msg.obj);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    };
    private AsyncLoader<Param, Progress, Result>.LoaderThread loaderThread;
    private boolean running;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class LoaderThread extends Thread {
        private Param[] params;
        private Result result;

        public LoaderThread(Param... params) {
            this.params = params;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            this.result = (Result) AsyncLoader.this.doInBackground(this.params);
            Message message = new Message();
            message.what = 1;
            message.obj = this;
            AsyncLoader.this.handler.sendMessage(message);
        }
    }

    public abstract Result doInBackground(Param... params);

    public abstract void onPostExecute(Result result);

    public abstract boolean onPreExecute();

    public boolean isRunning() {
        return this.running;
    }

    public final void publishProgress(Progress... values) {
        this.handler.obtainMessage(0, values).sendToTarget();
    }

    public final void execute(Param... params) {
        if (onPreExecute()) {
            this.running = true;
            AsyncLoader<Param, Progress, Result>.LoaderThread loaderThread = new LoaderThread(params);
            this.loaderThread = loaderThread;
            loaderThread.start();
        }
    }

    public void onProgressUpdate(Progress... values) {
    }
}
