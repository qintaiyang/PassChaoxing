package anetwork.channel.aidl;

import android.os.Parcel;
import android.os.Parcelable;
import p754m.C37581e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class DefaultProgressEvent implements Parcelable, C37581e.b {
    public static final Parcelable.Creator<DefaultProgressEvent> CREATOR = new C2742j();

    /* renamed from: a */
    int f2456a;

    /* renamed from: b */
    int f2457b;

    /* renamed from: c */
    int f2458c;

    /* renamed from: d */
    Object f2459d;

    /* renamed from: e */
    byte[] f2460e;

    public DefaultProgressEvent() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DefaultProgressEvent(int i11, int i12, int i13, byte[] bArr) {
        this.f2456a = i11;
        this.f2457b = i12;
        this.f2458c = i13;
        this.f2460e = bArr;
    }

    public static DefaultProgressEvent readFromParcel(Parcel parcel) {
        DefaultProgressEvent defaultProgressEvent = new DefaultProgressEvent();
        try {
            defaultProgressEvent.f2456a = parcel.readInt();
            defaultProgressEvent.f2457b = parcel.readInt();
            defaultProgressEvent.f2458c = parcel.readInt();
            int i11 = parcel.readInt();
            if (i11 > 0) {
                byte[] bArr = new byte[i11];
                parcel.readByteArray(bArr);
                defaultProgressEvent.f2460e = bArr;
            }
        } catch (Exception unused) {
        }
        return defaultProgressEvent;
    }

    @Override // p754m.C37581e.b
    public byte[] getBytedata() {
        return this.f2460e;
    }

    public Object getContext() {
        return this.f2459d;
    }

    @Override // p754m.C37581e.b
    public String getDesc() {
        return "";
    }

    @Override // p754m.C37581e.b
    public int getIndex() {
        return this.f2456a;
    }

    @Override // p754m.C37581e.b
    public int getSize() {
        return this.f2457b;
    }

    @Override // p754m.C37581e.b
    public int getTotal() {
        return this.f2458c;
    }

    public void setContext(Object obj) {
        this.f2459d = obj;
    }

    public String toString() {
        return "DefaultProgressEvent [index=" + this.f2456a + ", size=" + this.f2457b + ", total=" + this.f2458c + "]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f2456a);
        parcel.writeInt(this.f2457b);
        parcel.writeInt(this.f2458c);
        byte[] bArr = this.f2460e;
        parcel.writeInt(bArr != null ? bArr.length : 0);
        parcel.writeByteArray(this.f2460e);
    }
}
