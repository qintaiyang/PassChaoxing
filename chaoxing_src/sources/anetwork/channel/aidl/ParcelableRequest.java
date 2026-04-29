package anetwork.channel.aidl;

import android.os.Parcel;
import android.os.Parcelable;
import anet.channel.request.BodyEntry;
import anet.channel.util.ALog;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p754m.InterfaceC37577a;
import p754m.InterfaceC37583g;
import p754m.InterfaceC37584h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class ParcelableRequest implements Parcelable {
    public static final Parcelable.Creator<ParcelableRequest> CREATOR = new C2745m();
    public boolean allowRedirect;
    public String bizId;
    public BodyEntry bodyEntry;
    public String charset;
    public int connectTimeout;
    public Map<String, String> extProperties;
    public Map<String, String> headers;
    public String method;
    public Map<String, String> params;
    public int readTimeout;
    public InterfaceC37584h request;
    public int retryTime;
    public String seqNo;
    public String url;

    public ParcelableRequest(InterfaceC37584h interfaceC37584h) {
        this.headers = null;
        this.params = null;
        this.request = interfaceC37584h;
        if (interfaceC37584h != null) {
            this.url = interfaceC37584h.mo2774f();
            this.retryTime = interfaceC37584h.mo2771c();
            this.charset = interfaceC37584h.getCharset();
            this.allowRedirect = interfaceC37584h.getFollowRedirects();
            this.method = interfaceC37584h.getMethod();
            List<InterfaceC37577a> listMo2769a = interfaceC37584h.mo2769a();
            if (listMo2769a != null) {
                this.headers = new HashMap();
                for (InterfaceC37577a interfaceC37577a : listMo2769a) {
                    this.headers.put(interfaceC37577a.getName(), interfaceC37577a.getValue());
                }
            }
            List<InterfaceC37583g> params = interfaceC37584h.getParams();
            if (params != null) {
                this.params = new HashMap();
                for (InterfaceC37583g interfaceC37583g : params) {
                    this.params.put(interfaceC37583g.getKey(), interfaceC37583g.getValue());
                }
            }
            this.bodyEntry = interfaceC37584h.mo2778j();
            this.connectTimeout = interfaceC37584h.mo2782n();
            this.readTimeout = interfaceC37584h.getReadTimeout();
            this.bizId = interfaceC37584h.mo2773e();
            this.seqNo = interfaceC37584h.mo2779k();
            this.extProperties = interfaceC37584h.mo2789u();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static ParcelableRequest readFromParcel(Parcel parcel) {
        ParcelableRequest parcelableRequest = new ParcelableRequest();
        try {
            parcelableRequest.retryTime = parcel.readInt();
            parcelableRequest.url = parcel.readString();
            parcelableRequest.charset = parcel.readString();
            boolean z11 = true;
            if (parcel.readInt() != 1) {
                z11 = false;
            }
            parcelableRequest.allowRedirect = z11;
            parcelableRequest.method = parcel.readString();
            if (parcel.readInt() != 0) {
                parcelableRequest.headers = parcel.readHashMap(ParcelableRequest.class.getClassLoader());
            }
            if (parcel.readInt() != 0) {
                parcelableRequest.params = parcel.readHashMap(ParcelableRequest.class.getClassLoader());
            }
            parcelableRequest.bodyEntry = (BodyEntry) parcel.readParcelable(ParcelableRequest.class.getClassLoader());
            parcelableRequest.connectTimeout = parcel.readInt();
            parcelableRequest.readTimeout = parcel.readInt();
            parcelableRequest.bizId = parcel.readString();
            parcelableRequest.seqNo = parcel.readString();
            if (parcel.readInt() != 0) {
                parcelableRequest.extProperties = parcel.readHashMap(ParcelableRequest.class.getClassLoader());
            }
            return parcelableRequest;
        } catch (Throwable th2) {
            ALog.m2656w("anet.ParcelableRequest", "[readFromParcel]", null, th2, new Object[0]);
            return parcelableRequest;
        }
    }

    public String getExtProperty(String str) {
        Map<String, String> map = this.extProperties;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        InterfaceC37584h interfaceC37584h = this.request;
        if (interfaceC37584h == null) {
            return;
        }
        try {
            parcel.writeInt(interfaceC37584h.mo2771c());
            parcel.writeString(this.url);
            parcel.writeString(this.request.getCharset());
            parcel.writeInt(this.request.getFollowRedirects() ? 1 : 0);
            parcel.writeString(this.request.getMethod());
            parcel.writeInt(this.headers == null ? 0 : 1);
            Map<String, String> map = this.headers;
            if (map != null) {
                parcel.writeMap(map);
            }
            parcel.writeInt(this.params == null ? 0 : 1);
            Map<String, String> map2 = this.params;
            if (map2 != null) {
                parcel.writeMap(map2);
            }
            parcel.writeParcelable(this.bodyEntry, 0);
            parcel.writeInt(this.request.mo2782n());
            parcel.writeInt(this.request.getReadTimeout());
            parcel.writeString(this.request.mo2773e());
            parcel.writeString(this.request.mo2779k());
            Map<String, String> mapMo2789u = this.request.mo2789u();
            parcel.writeInt(mapMo2789u == null ? 0 : 1);
            if (mapMo2789u != null) {
                parcel.writeMap(mapMo2789u);
            }
        } catch (Throwable th2) {
            ALog.m2656w("anet.ParcelableRequest", "[writeToParcel]", null, th2, new Object[0]);
        }
    }

    public ParcelableRequest() {
        this.headers = null;
        this.params = null;
    }
}
