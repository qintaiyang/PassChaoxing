package anetwork.channel.aidl;

import android.os.Parcel;
import android.os.Parcelable;
import anet.channel.util.ALog;
import anet.channel.util.ErrorConstant;
import anetwork.channel.statist.StatisticData;
import java.util.List;
import java.util.Map;
import p754m.InterfaceC37585i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class NetworkResponse implements Parcelable, InterfaceC37585i {
    public static final Parcelable.Creator<NetworkResponse> CREATOR = new C2743k();

    /* renamed from: a */
    int f2461a;

    /* renamed from: b */
    byte[] f2462b;

    /* renamed from: c */
    private String f2463c;

    /* renamed from: d */
    private Map<String, List<String>> f2464d;

    /* renamed from: e */
    private Throwable f2465e;

    /* renamed from: f */
    private StatisticData f2466f;

    public NetworkResponse() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public NetworkResponse(int i11) {
        this.f2461a = i11;
        this.f2463c = ErrorConstant.getErrMsg(i11);
    }

    public static NetworkResponse readFromParcel(Parcel parcel) {
        NetworkResponse networkResponse = new NetworkResponse();
        try {
            networkResponse.f2461a = parcel.readInt();
            networkResponse.f2463c = parcel.readString();
            int i11 = parcel.readInt();
            if (i11 > 0) {
                byte[] bArr = new byte[i11];
                networkResponse.f2462b = bArr;
                parcel.readByteArray(bArr);
            }
            networkResponse.f2464d = parcel.readHashMap(NetworkResponse.class.getClassLoader());
            try {
                networkResponse.f2466f = (StatisticData) parcel.readSerializable();
            } catch (Throwable unused) {
                ALog.m2655i("anet.NetworkResponse", "[readFromParcel] source.readSerializable() error", null, new Object[0]);
            }
        } catch (Exception e11) {
            ALog.m2656w("anet.NetworkResponse", "[readFromParcel]", null, e11, new Object[0]);
        }
        return networkResponse;
    }

    @Override // p754m.InterfaceC37585i
    public byte[] getBytedata() {
        return this.f2462b;
    }

    @Override // p754m.InterfaceC37585i
    public Map<String, List<String>> getConnHeadFields() {
        return this.f2464d;
    }

    @Override // p754m.InterfaceC37585i
    public String getDesc() {
        return this.f2463c;
    }

    @Override // p754m.InterfaceC37585i
    public Throwable getError() {
        return this.f2465e;
    }

    @Override // p754m.InterfaceC37585i
    public StatisticData getStatisticData() {
        return this.f2466f;
    }

    @Override // p754m.InterfaceC37585i
    public int getStatusCode() {
        return this.f2461a;
    }

    public void setBytedata(byte[] bArr) {
        this.f2462b = bArr;
    }

    public void setConnHeadFields(Map<String, List<String>> map) {
        this.f2464d = map;
    }

    public void setDesc(String str) {
        this.f2463c = str;
    }

    public void setError(Throwable th2) {
        this.f2465e = th2;
    }

    public void setStatisticData(StatisticData statisticData) {
        this.f2466f = statisticData;
    }

    public void setStatusCode(int i11) {
        this.f2461a = i11;
        this.f2463c = ErrorConstant.getErrMsg(i11);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("NetworkResponse [");
        sb2.append("statusCode=");
        sb2.append(this.f2461a);
        sb2.append(", desc=");
        sb2.append(this.f2463c);
        sb2.append(", connHeadFields=");
        sb2.append(this.f2464d);
        sb2.append(", bytedata=");
        byte[] bArr = this.f2462b;
        sb2.append(bArr != null ? new String(bArr) : "");
        sb2.append(", error=");
        sb2.append(this.f2465e);
        sb2.append(", statisticData=");
        sb2.append(this.f2466f);
        sb2.append("]");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f2461a);
        parcel.writeString(this.f2463c);
        byte[] bArr = this.f2462b;
        int length = bArr != null ? bArr.length : 0;
        parcel.writeInt(length);
        if (length > 0) {
            parcel.writeByteArray(this.f2462b);
        }
        parcel.writeMap(this.f2464d);
        StatisticData statisticData = this.f2466f;
        if (statisticData != null) {
            parcel.writeSerializable(statisticData);
        }
    }
}
