package anetwork.channel.unified;

import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import anet.channel.bytes.ByteArray;
import anet.channel.bytes.C2414a;
import anet.channel.util.ALog;
import anet.channel.util.ErrorConstant;
import anet.channel.util.StringUtils;
import anetwork.channel.aidl.InterfaceC2527a;
import anetwork.channel.aidl.InterfaceC2542e;
import anetwork.channel.aidl.InterfaceC2543f;
import anetwork.channel.aidl.InterfaceC2544g;
import anetwork.channel.aidl.InterfaceC2545h;
import anetwork.channel.aidl.NetworkResponse;
import anetwork.channel.aidl.ParcelableRequest;
import anetwork.channel.aidl.adapter.BinderC2528a;
import anetwork.channel.aidl.adapter.BinderC2530c;
import anetwork.channel.aidl.adapter.BinderC2532e;
import anetwork.channel.entity.C2564g;
import anetwork.channel.entity.C2568k;
import anetwork.channel.http.NetworkSdkSetting;
import java.io.ByteArrayOutputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.unified.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class AbstractBinderC2573b extends InterfaceC2545h.a {

    /* renamed from: f */
    public static final int f1922f = 0;

    /* renamed from: g */
    public static final int f1923g = 1;

    /* renamed from: h */
    public static final String f1924h = "anet.UnifiedNetworkDelegate";

    /* renamed from: e */
    public int f1925e = 1;

    @Override // anetwork.channel.aidl.InterfaceC2545h
    /* renamed from: c */
    public InterfaceC2542e mo1774c(ParcelableRequest parcelableRequest, InterfaceC2544g interfaceC2544g) throws RemoteException {
        try {
            return m1891k(new C2568k(parcelableRequest, this.f1925e, false), interfaceC2544g);
        } catch (Exception e10) {
            ALog.m1717e(f1924h, "asyncSend failed", parcelableRequest.seqNo, e10, new Object[0]);
            throw new RemoteException(e10.getMessage());
        }
    }

    @Override // anetwork.channel.aidl.InterfaceC2545h
    /* renamed from: e */
    public InterfaceC2527a mo1775e(ParcelableRequest parcelableRequest) throws RemoteException {
        try {
            C2568k c2568k = new C2568k(parcelableRequest, this.f1925e, true);
            BinderC2528a binderC2528a = new BinderC2528a(c2568k);
            binderC2528a.m1740t(m1891k(c2568k, new BinderC2532e(binderC2528a, null, null)));
            return binderC2528a;
        } catch (Exception e10) {
            ALog.m1717e(f1924h, "asyncSend failed", parcelableRequest.seqNo, e10, new Object[0]);
            throw new RemoteException(e10.getMessage());
        }
    }

    /* renamed from: k */
    public final InterfaceC2542e m1891k(C2568k c2568k, InterfaceC2544g interfaceC2544g) throws RemoteException {
        return new BinderC2530c(new C2584m(c2568k, new C2564g(interfaceC2544g, c2568k)).m1915a());
    }

    /* renamed from: n */
    public final NetworkResponse m1892n(ParcelableRequest parcelableRequest) {
        NetworkResponse networkResponse = new NetworkResponse();
        try {
            BinderC2528a binderC2528a = (BinderC2528a) mo1775e(parcelableRequest);
            InterfaceC2543f inputStream = binderC2528a.getInputStream();
            if (inputStream != null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(inputStream.length() > 0 ? inputStream.length() : 1024);
                ByteArray byteArrayM1449a = C2414a.a.f1305a.m1449a(2048);
                while (true) {
                    int i9 = inputStream.read(byteArrayM1449a.getBuffer());
                    if (i9 == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(byteArrayM1449a.getBuffer(), 0, i9);
                }
                networkResponse.setBytedata(byteArrayOutputStream.toByteArray());
            }
            int statusCode = binderC2528a.getStatusCode();
            if (statusCode < 0) {
                networkResponse.setBytedata(null);
            } else {
                networkResponse.setConnHeadFields(binderC2528a.getConnHeadFields());
            }
            networkResponse.setStatusCode(statusCode);
            networkResponse.setStatisticData(binderC2528a.getStatisticData());
            return networkResponse;
        } catch (RemoteException e10) {
            networkResponse.setStatusCode(-103);
            String message = e10.getMessage();
            if (!TextUtils.isEmpty(message)) {
                networkResponse.setDesc(StringUtils.concatString(networkResponse.getDesc(), "|", message));
            }
            return networkResponse;
        } catch (Exception unused) {
            networkResponse.setStatusCode(ErrorConstant.ERROR_REQUEST_FAIL);
            return networkResponse;
        }
    }

    public AbstractBinderC2573b(Context context) {
        NetworkSdkSetting.init(context);
    }

    @Override // anetwork.channel.aidl.InterfaceC2545h
    /* renamed from: p */
    public NetworkResponse mo1776p(ParcelableRequest parcelableRequest) throws RemoteException {
        return m1892n(parcelableRequest);
    }
}
