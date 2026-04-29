package retrofit2;

import java.io.IOException;
import okhttp3.Request;
import okio.C38204i1;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: retrofit2.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public interface InterfaceC39530d<T> extends Cloneable {
    void cancel();

    /* renamed from: clone */
    InterfaceC39530d<T> mo170671clone();

    C39533e0<T> execute() throws IOException;

    /* renamed from: i */
    void mo160392i(InterfaceC39534f<T> interfaceC39534f);

    boolean isCanceled();

    boolean isExecuted();

    Request request();

    C38204i1 timeout();
}
