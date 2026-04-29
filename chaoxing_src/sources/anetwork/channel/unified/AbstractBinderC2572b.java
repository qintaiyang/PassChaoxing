package anetwork.channel.unified;

import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import anet.channel.bytes.ByteArray;
import anet.channel.bytes.C2413a;
import anet.channel.util.ALog;
import anet.channel.util.ErrorConstant;
import anet.channel.util.StringUtils;
import anetwork.channel.aidl.InterfaceC2526a;
import anetwork.channel.aidl.InterfaceC2541e;
import anetwork.channel.aidl.InterfaceC2542f;
import anetwork.channel.aidl.InterfaceC2543g;
import anetwork.channel.aidl.InterfaceC2544h;
import anetwork.channel.aidl.NetworkResponse;
import anetwork.channel.aidl.ParcelableRequest;
import anetwork.channel.aidl.adapter.BinderC2527a;
import anetwork.channel.aidl.adapter.BinderC2529c;
import anetwork.channel.aidl.adapter.BinderC2531e;
import anetwork.channel.entity.C2563g;
import anetwork.channel.entity.C2567k;
import anetwork.channel.http.NetworkSdkSetting;
import java.io.ByteArrayOutputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.unified.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class AbstractBinderC2572b extends InterfaceC2544h.a {

    /* renamed from: f */
    public static final int f1922f = 0;

    /* renamed from: g */
    public static final int f1923g = 1;

    /* renamed from: h */
    public static final String f1924h = "anet.UnifiedNetworkDelegate";

    /* renamed from: e */
    public int f1925e = 1;

    @Override // anetwork.channel.aidl.InterfaceC2544h
    /* renamed from: c */
    public InterfaceC2541e mo1774c(ParcelableRequest parcelableRequest, InterfaceC2543g interfaceC2543g) throws RemoteException {
        try {
            return m1891k(new C2567k(parcelableRequest, this.f1925e, false), interfaceC2543g);
        } catch (Exception e2) {
            ALog.m1717e(f1924h, "asyncSend failed", parcelableRequest.seqNo, e2, new Object[0]);
            throw new RemoteException(e2.getMessage());
        }
    }

    @Override // anetwork.channel.aidl.InterfaceC2544h
    /* renamed from: e */
    public InterfaceC2526a mo1775e(ParcelableRequest parcelableRequest) throws RemoteException {
        try {
            C2567k c2567k = new C2567k(parcelableRequest, this.f1925e, true);
            BinderC2527a binderC2527a = new BinderC2527a(c2567k);
            binderC2527a.m1740t(m1891k(c2567k, new BinderC2531e(binderC2527a, null, null)));
            return binderC2527a;
        } catch (Exception e2) {
            ALog.m1717e(f1924h, "asyncSend failed", parcelableRequest.seqNo, e2, new Object[0]);
            throw new RemoteException(e2.getMessage());
        }
    }

    /* renamed from: k */
    public final InterfaceC2541e m1891k(C2567k c2567k, InterfaceC2543g interfaceC2543g) throws RemoteException {
        return new BinderC2529c(new C2583m(c2567k, new C2563g(interfaceC2543g, c2567k)).m1915a());
    }

    /* renamed from: n */
    public final NetworkResponse m1892n(ParcelableRequest parcelableRequest) {
        NetworkResponse networkResponse = new NetworkResponse();
        try {
            BinderC2527a binderC2527a = (BinderC2527a) mo1775e(parcelableRequest);
            InterfaceC2542f inputStream = binderC2527a.getInputStream();
            if (inputStream != null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(inputStream.length() > 0 ? inputStream.length() : 1024);
                ByteArray byteArrayM1449a = C2413a.a.f1305a.m1449a(2048);
                while (true) {
                    int i2 = inputStream.read(byteArrayM1449a.getBuffer());
                    if (i2 == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(byteArrayM1449a.getBuffer(), 0, i2);
                }
                networkResponse.setBytedata(byteArrayOutputStream.toByteArray());
            }
            int statusCode = binderC2527a.getStatusCode();
            if (statusCode < 0) {
                networkResponse.setBytedata(null);
            } else {
                networkResponse.setConnHeadFields(binderC2527a.getConnHeadFields());
            }
            networkResponse.setStatusCode(statusCode);
            networkResponse.setStatisticData(binderC2527a.getStatisticData());
            return networkResponse;
        } catch (RemoteException e2) {
            networkResponse.setStatusCode(-103);
            String message = e2.getMessage();
            if (!TextUtils.isEmpty(message)) {
                networkResponse.setDesc(StringUtils.concatString(networkResponse.getDesc(), "|", message));
            }
            return networkResponse;
        } catch (Exception unused) {
            networkResponse.setStatusCode(ErrorConstant.ERROR_REQUEST_FAIL);
            return networkResponse;
        }
    }

    public AbstractBinderC2572b(Context context) {
        NetworkSdkSetting.init(context);
    }

    @Override // anetwork.channel.aidl.InterfaceC2544h
    /* renamed from: p */
    public NetworkResponse mo1776p(ParcelableRequest parcelableRequest) throws RemoteException {
        return m1892n(parcelableRequest);
    }
}
