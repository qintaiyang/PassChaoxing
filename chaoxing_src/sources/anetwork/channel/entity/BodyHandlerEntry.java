package anetwork.channel.entity;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import anet.channel.bytes.ByteArray;
import anet.channel.bytes.C2609a;
import anet.channel.request.BodyEntry;
import anetwork.channel.aidl.InterfaceC2736d;
import anetwork.channel.aidl.adapter.BinderC2724b;
import java.io.IOException;
import java.io.OutputStream;
import p754m.InterfaceC37578b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class BodyHandlerEntry implements BodyEntry {
    public static final Parcelable.Creator<BodyHandlerEntry> CREATOR = new C2754b();
    InterfaceC2736d bodyHandler;

    public /* synthetic */ BodyHandlerEntry(C2754b c2754b) {
        this();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // anet.channel.request.BodyEntry
    public String getContentType() {
        return null;
    }

    public BodyHandlerEntry(InterfaceC37578b interfaceC37578b) {
        this.bodyHandler = null;
        this.bodyHandler = new BinderC2724b(interfaceC37578b);
    }

    @Override // anet.channel.request.BodyEntry
    public int writeTo(OutputStream outputStream) throws IOException {
        try {
            ByteArray byteArrayM2385a = C2609a.a.f2035a.m2385a(2048);
            int i11 = 0;
            while (!this.bodyHandler.isCompleted()) {
                int i12 = this.bodyHandler.read(byteArrayM2385a.getBuffer());
                outputStream.write(byteArrayM2385a.getBuffer(), 0, i12);
                i11 += i12;
            }
            byteArrayM2385a.recycle();
            return i11;
        } catch (RemoteException e11) {
            throw new IOException("RemoteException", e11);
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeStrongInterface(this.bodyHandler);
    }

    private BodyHandlerEntry() {
        this.bodyHandler = null;
    }
}
