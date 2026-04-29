package android.support.v4.os;

import android.os.Bundle;
import android.os.Handler;
import android.support.v4.os.IResultReceiver;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class ResultReceiver$MyResultReceiver extends IResultReceiver.Stub {
    final /* synthetic */ ResultReceiver this$0;

    public ResultReceiver$MyResultReceiver(ResultReceiver resultReceiver) {
        this.this$0 = resultReceiver;
    }

    @Override // android.support.v4.os.IResultReceiver
    public void send(final int i9, final Bundle bundle) {
        final ResultReceiver resultReceiver = this.this$0;
        Handler handler = resultReceiver.mHandler;
        if (handler != null) {
            handler.post(new Runnable(resultReceiver, i9, bundle) { // from class: android.support.v4.os.ResultReceiver$MyRunnable
                final int mResultCode;
                final Bundle mResultData;
                final /* synthetic */ ResultReceiver this$0;

                {
                    this.mResultCode = i9;
                    this.mResultData = bundle;
                }

                @Override // java.lang.Runnable
                public void run() {
                    this.this$0.onReceiveResult(this.mResultCode, this.mResultData);
                }
            });
        } else {
            resultReceiver.onReceiveResult(i9, bundle);
        }
    }
}
