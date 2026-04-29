package anetwork.channel.aidl;

import android.os.Parcel;
import android.os.Parcelable;
import anet.channel.request.Request;
import anet.channel.statist.RequestStatistic;
import anet.channel.util.ErrorConstant;
import anetwork.channel.statist.StatisticData;
import p754m.C37581e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class DefaultFinishEvent implements Parcelable, C37581e.a {
    public static final Parcelable.Creator<DefaultFinishEvent> CREATOR = new C2741i();

    /* renamed from: a */
    Object f2451a;

    /* renamed from: b */
    int f2452b;

    /* renamed from: c */
    String f2453c;

    /* renamed from: d */
    StatisticData f2454d;
    public final Request request;

    /* renamed from: rs */
    public final RequestStatistic f2455rs;

    public DefaultFinishEvent(int i11) {
        this(i11, null, null, null);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DefaultFinishEvent(int i11, String str, RequestStatistic requestStatistic) {
        this(i11, str, null, requestStatistic);
    }

    /* renamed from: a */
    public static DefaultFinishEvent m2667a(Parcel parcel) {
        DefaultFinishEvent defaultFinishEvent = new DefaultFinishEvent(0);
        try {
            defaultFinishEvent.f2452b = parcel.readInt();
            defaultFinishEvent.f2453c = parcel.readString();
            defaultFinishEvent.f2454d = (StatisticData) parcel.readSerializable();
        } catch (Throwable unused) {
        }
        return defaultFinishEvent;
    }

    public Object getContext() {
        return this.f2451a;
    }

    @Override // p754m.C37581e.a
    public String getDesc() {
        return this.f2453c;
    }

    @Override // p754m.C37581e.a
    public int getHttpCode() {
        return this.f2452b;
    }

    @Override // p754m.C37581e.a
    public StatisticData getStatisticData() {
        return this.f2454d;
    }

    public void setContext(Object obj) {
        this.f2451a = obj;
    }

    public String toString() {
        return "DefaultFinishEvent [code=" + this.f2452b + ", desc=" + this.f2453c + ", context=" + this.f2451a + ", statisticData=" + this.f2454d + "]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f2452b);
        parcel.writeString(this.f2453c);
        StatisticData statisticData = this.f2454d;
        if (statisticData != null) {
            parcel.writeSerializable(statisticData);
        }
    }

    public DefaultFinishEvent(int i11, String str, Request request) {
        this(i11, str, request, request != null ? request.f2186a : null);
    }

    private DefaultFinishEvent(int i11, String str, Request request, RequestStatistic requestStatistic) {
        this.f2454d = new StatisticData();
        this.f2452b = i11;
        this.f2453c = str == null ? ErrorConstant.getErrMsg(i11) : str;
        this.request = request;
        this.f2455rs = requestStatistic;
    }
}
