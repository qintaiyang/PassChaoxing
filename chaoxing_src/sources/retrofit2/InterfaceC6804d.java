package retrofit2;

import java.io.IOException;
import okhttp3.Request;
import okio.i1;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: retrofit2.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public interface InterfaceC6804d<T> extends Cloneable {
    void cancel();

    /* renamed from: clone */
    InterfaceC6804d<T> mo27010clone();

    C6807e0<T> execute() throws IOException;

    /* renamed from: i */
    void mo22261i(InterfaceC6808f<T> interfaceC6808f);

    boolean isCanceled();

    boolean isExecuted();

    Request request();

    i1 timeout();
}
