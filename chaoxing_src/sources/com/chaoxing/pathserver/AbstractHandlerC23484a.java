package com.chaoxing.pathserver;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import androidx.activity.C0264s;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.util.C6773b;
import com.chaoxing.pathserver.AsynPathRequest;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.IOException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.pathserver.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class AbstractHandlerC23484a extends Handler implements AsynPathRequest.InterfaceC23478b {
    private static final String TAG = "AsyncPathRequestHelper";
    Context context;
    AsynPathRequest pathClient;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
    private boolean alert = true;

    public void onException(int errorCode, PathResponse response) {
    }

    public abstract void processPathResponse(String bookProtocol, PathResponse response);

    @Override // com.chaoxing.pathserver.AsynPathRequest.InterfaceC23478b
    public void callback(String bookProtocol, PathResponse response, AsynPathRequest asynPathRequest, IOException httpException) {
        int i11;
        if (httpException != null) {
            C6335d.m22919d().mo22908e(TAG, "bookProtocol:" + bookProtocol, httpException);
        }
        if ((httpException instanceof SocketTimeoutException) || (httpException instanceof SocketException) || (httpException instanceof UnknownHostException)) {
            if (this.alert) {
                sendEmptyMessage(900);
            }
            i11 = 900;
        } else if (C0264s.m968a(httpException)) {
            i11 = 500;
        } else if (response == null) {
            if (this.alert) {
                sendEmptyMessage(400);
            }
            i11 = 400;
        } else {
            i11 = 0;
        }
        if (httpException == null) {
            processPathResponse(bookProtocol, response);
        } else {
            onException(i11, httpException, response);
        }
    }

    public void onException(int errorCode, Exception exception, PathResponse response) {
        onException(errorCode, response);
    }

    public AbstractHandlerC23484a setAlert(boolean alert) {
        this.alert = alert;
        return this;
    }

    public AbstractHandlerC23484a setContext(Context context) {
        this.context = context;
        return this;
    }

    public AbstractHandlerC23484a setPathClient(AsynPathRequest pathClient) {
        this.pathClient = pathClient;
        return this;
    }

    public void blockRequest(String bookProtocol) throws ExecutionException, InterruptedException, NumberFormatException {
        C6335d.m22919d().mo22910v(TAG, "blockRequest");
        this.pathClient.blockRequest(bookProtocol, this);
    }

    public void execute(String bookProtocol) {
        C6335d.m22919d().mo22910v(TAG, "execute");
        this.pathClient.request(bookProtocol, this);
    }

    @Override // android.os.Handler
    public void handleMessage(Message msg) {
        NBSRunnableInstrumentation.preRunMethod(this);
        int i11 = msg.what;
        if (i11 != 400) {
            if (i11 != 500) {
                if (i11 == 900) {
                    C6773b.m24662a(this.context, C25727R.string.pathserver_error, C25727R.string.pathserver_http_error_connect);
                }
            } else if (msg.arg1 == 1) {
                C6773b.m24662a(this.context, C25727R.string.pathserver_error, C25727R.string.pathserver_book_not_found_500);
            }
        } else {
            C6773b.m24662a(this.context, C25727R.string.pathserver_error, C25727R.string.pathserver_http_error_400);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
