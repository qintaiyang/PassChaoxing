package anetwork.channel.unified;

import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import anet.channel.bytes.ByteArray;
import anet.channel.bytes.C2609a;
import anet.channel.util.ALog;
import anet.channel.util.ErrorConstant;
import anet.channel.util.StringUtils;
import anetwork.channel.aidl.InterfaceC2722a;
import anetwork.channel.aidl.InterfaceC2737e;
import anetwork.channel.aidl.InterfaceC2738f;
import anetwork.channel.aidl.InterfaceC2739g;
import anetwork.channel.aidl.InterfaceC2740h;
import anetwork.channel.aidl.NetworkResponse;
import anetwork.channel.aidl.ParcelableRequest;
import anetwork.channel.aidl.adapter.BinderC2723a;
import anetwork.channel.aidl.adapter.BinderC2725c;
import anetwork.channel.aidl.adapter.BinderC2727e;
import anetwork.channel.entity.C2759g;
import anetwork.channel.entity.C2763k;
import anetwork.channel.http.NetworkSdkSetting;
import java.io.ByteArrayOutputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.unified.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class AbstractBinderC2768b extends InterfaceC2740h.a {

    /* renamed from: f */
    public static final int f2652f = 0;

    /* renamed from: g */
    public static final int f2653g = 1;

    /* renamed from: h */
    public static final String f2654h = "anet.UnifiedNetworkDelegate";

    /* renamed from: e */
    public int f2655e = 1;

    @Override // anetwork.channel.aidl.InterfaceC2740h
    /* renamed from: c */
    public InterfaceC2737e mo2710c(ParcelableRequest parcelableRequest, InterfaceC2739g interfaceC2739g) throws RemoteException {
        try {
            return m2827k(new C2763k(parcelableRequest, this.f2655e, false), interfaceC2739g);
        } catch (Exception e11) {
            ALog.m2653e(f2654h, "asyncSend failed", parcelableRequest.seqNo, e11, new Object[0]);
            throw new RemoteException(e11.getMessage());
        }
    }

    @Override // anetwork.channel.aidl.InterfaceC2740h
    /* renamed from: e */
    public InterfaceC2722a mo2711e(ParcelableRequest parcelableRequest) throws RemoteException {
        try {
            C2763k c2763k = new C2763k(parcelableRequest, this.f2655e, true);
            BinderC2723a binderC2723a = new BinderC2723a(c2763k);
            binderC2723a.m2676t(m2827k(c2763k, new BinderC2727e(binderC2723a, null, null)));
            return binderC2723a;
        } catch (Exception e11) {
            ALog.m2653e(f2654h, "asyncSend failed", parcelableRequest.seqNo, e11, new Object[0]);
            throw new RemoteException(e11.getMessage());
        }
    }

    /* renamed from: k */
    public final InterfaceC2737e m2827k(C2763k c2763k, InterfaceC2739g interfaceC2739g) throws RemoteException {
        return new BinderC2725c(new C2779m(c2763k, new C2759g(interfaceC2739g, c2763k)).m2851a());
    }

    /* renamed from: n */
    public final NetworkResponse m2828n(ParcelableRequest parcelableRequest) {
        NetworkResponse networkResponse = new NetworkResponse();
        try {
            BinderC2723a binderC2723a = (BinderC2723a) mo2711e(parcelableRequest);
            InterfaceC2738f inputStream = binderC2723a.getInputStream();
            if (inputStream != null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(inputStream.length() > 0 ? inputStream.length() : 1024);
                ByteArray byteArrayM2385a = C2609a.a.f2035a.m2385a(2048);
                while (true) {
                    int i11 = inputStream.read(byteArrayM2385a.getBuffer());
                    if (i11 == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(byteArrayM2385a.getBuffer(), 0, i11);
                }
                networkResponse.setBytedata(byteArrayOutputStream.toByteArray());
            }
            int statusCode = binderC2723a.getStatusCode();
            if (statusCode < 0) {
                networkResponse.setBytedata(null);
            } else {
                networkResponse.setConnHeadFields(binderC2723a.getConnHeadFields());
            }
            networkResponse.setStatusCode(statusCode);
            networkResponse.setStatisticData(binderC2723a.getStatisticData());
            return networkResponse;
        } catch (RemoteException e11) {
            networkResponse.setStatusCode(-103);
            String message = e11.getMessage();
            if (!TextUtils.isEmpty(message)) {
                networkResponse.setDesc(StringUtils.concatString(networkResponse.getDesc(), "|", message));
            }
            return networkResponse;
        } catch (Exception unused) {
            networkResponse.setStatusCode(ErrorConstant.ERROR_REQUEST_FAIL);
            return networkResponse;
        }
    }

    public AbstractBinderC2768b(Context context) {
        NetworkSdkSetting.init(context);
    }

    @Override // anetwork.channel.aidl.InterfaceC2740h
    /* renamed from: p */
    public NetworkResponse mo2712p(ParcelableRequest parcelableRequest) throws RemoteException {
        return m2828n(parcelableRequest);
    }
}
