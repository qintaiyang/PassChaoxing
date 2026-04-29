package com.landicorp.robert.comm.adapter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class CommAdapter<T> {
    public static final int RESULT_ADAPTER_FAIL = -1;
    public static final int RESULT_ADAPTER_INTERRUPT = -2;
    public static final int RESULT_ADAPTER_RESOURCE_ERROR = -3;
    public static final int RESULT_ADAPTER_SUCCESS = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface ICommAdapterListener<T> {
        void onComplete(int i11, T t11);

        void onInformation(String str, T t11);

        void onProgress(double d11);
    }

    public abstract boolean registerAdapterListener(ICommAdapterListener<T> iCommAdapterListener);

    public abstract boolean startAdapt();

    public abstract void stopAdapt();
}
