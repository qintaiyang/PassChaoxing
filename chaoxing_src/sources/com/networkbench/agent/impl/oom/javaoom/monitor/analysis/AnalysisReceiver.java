package com.networkbench.agent.impl.oom.javaoom.monitor.analysis;

import android.os.Bundle;
import android.os.ResultReceiver;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class AnalysisReceiver extends ResultReceiver {

    @NotNull
    public static final Companion Companion = new Companion(null);
    public static final int RESULT_CODE_FAIL = 1002;
    public static final int RESULT_CODE_OK = 1001;
    private ResultCallBack mResultCallBack;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface ResultCallBack {
        void onError();

        void onSuccess();
    }

    public AnalysisReceiver() {
        super(null);
    }

    public final void setResultCallBack(@Nullable ResultCallBack resultCallBack) {
        this.mResultCallBack = resultCallBack;
    }

    @Override // android.os.ResultReceiver
    public void onReceiveResult(int i11, @Nullable Bundle bundle) {
        super.onReceiveResult(i11, bundle);
        ResultCallBack resultCallBack = this.mResultCallBack;
        if (resultCallBack != null) {
            if (i11 == 1001) {
                C35645f0.m144273m(resultCallBack);
                resultCallBack.onSuccess();
            } else {
                C35645f0.m144273m(resultCallBack);
                resultCallBack.onError();
            }
        }
    }
}
