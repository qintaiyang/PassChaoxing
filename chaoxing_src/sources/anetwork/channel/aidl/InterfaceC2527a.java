package anetwork.channel.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import anetwork.channel.aidl.InterfaceC2543f;
import anetwork.channel.statist.StatisticData;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.aidl.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public interface InterfaceC2527a extends IInterface {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anetwork.channel.aidl.a$a */
    public static abstract class a extends Binder implements InterfaceC2527a {

        /* renamed from: a */
        public static final String f1741a = "anetwork.channel.aidl.Connection";

        /* renamed from: b */
        public static final int f1742b = 1;

        /* renamed from: c */
        public static final int f1743c = 2;

        /* renamed from: d */
        public static final int f1744d = 3;

        /* renamed from: e */
        public static final int f1745e = 4;

        /* renamed from: f */
        public static final int f1746f = 5;

        /* renamed from: g */
        public static final int f1747g = 6;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: anetwork.channel.aidl.a$a$a, reason: collision with other inner class name */
        public static class C7940a implements InterfaceC2527a {

            /* renamed from: a */
            public IBinder f1748a;

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f1748a;
            }

            public C7940a(IBinder iBinder) {
                this.f1748a = iBinder;
            }

            @Override // anetwork.channel.aidl.InterfaceC2527a
            public void cancel() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f1741a);
                    this.f1748a.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // anetwork.channel.aidl.InterfaceC2527a
            public Map getConnHeadFields() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f1741a);
                    this.f1748a.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readHashMap(getClass().getClassLoader());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // anetwork.channel.aidl.InterfaceC2527a
            public String getDesc() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f1741a);
                    this.f1748a.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // anetwork.channel.aidl.InterfaceC2527a
            public InterfaceC2543f getInputStream() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f1741a);
                    this.f1748a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return InterfaceC2543f.a.m1772g(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // anetwork.channel.aidl.InterfaceC2527a
            public StatisticData getStatisticData() throws RemoteException {
                StatisticData statisticData;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f1741a);
                    this.f1748a.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() == 1) {
                        statisticData = (StatisticData) parcelObtain2.readSerializable();
                    } else {
                        statisticData = null;
                    }
                    return statisticData;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // anetwork.channel.aidl.InterfaceC2527a
            public int getStatusCode() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f1741a);
                    this.f1748a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* renamed from: r */
        public static InterfaceC2527a m1735r(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(f1741a);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC2527a)) ? new C7940a(iBinder) : (InterfaceC2527a) iInterfaceQueryLocalInterface;
        }

        public a() {
            attachInterface(this, f1741a);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i9, Parcel parcel, Parcel parcel2, int i10) throws RemoteException {
            IBinder iBinderAsBinder;
            if (i9 != 1598968902) {
                switch (i9) {
                    case 1:
                        parcel.enforceInterface(f1741a);
                        InterfaceC2543f inputStream = getInputStream();
                        parcel2.writeNoException();
                        if (inputStream != null) {
                            iBinderAsBinder = inputStream.asBinder();
                        } else {
                            iBinderAsBinder = null;
                        }
                        parcel2.writeStrongBinder(iBinderAsBinder);
                        return true;
                    case 2:
                        parcel.enforceInterface(f1741a);
                        int statusCode = getStatusCode();
                        parcel2.writeNoException();
                        parcel2.writeInt(statusCode);
                        return true;
                    case 3:
                        parcel.enforceInterface(f1741a);
                        String desc = getDesc();
                        parcel2.writeNoException();
                        parcel2.writeString(desc);
                        return true;
                    case 4:
                        parcel.enforceInterface(f1741a);
                        Map connHeadFields = getConnHeadFields();
                        parcel2.writeNoException();
                        parcel2.writeMap(connHeadFields);
                        return true;
                    case 5:
                        parcel.enforceInterface(f1741a);
                        StatisticData statisticData = getStatisticData();
                        parcel2.writeNoException();
                        if (statisticData != null) {
                            parcel2.writeInt(1);
                            parcel2.writeSerializable(statisticData);
                        } else {
                            parcel2.writeInt(0);
                        }
                        return true;
                    case 6:
                        parcel.enforceInterface(f1741a);
                        cancel();
                        parcel2.writeNoException();
                        return true;
                    default:
                        return super.onTransact(i9, parcel, parcel2, i10);
                }
            }
            parcel2.writeString(f1741a);
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    void cancel() throws RemoteException;

    Map getConnHeadFields() throws RemoteException;

    String getDesc() throws RemoteException;

    InterfaceC2543f getInputStream() throws RemoteException;

    StatisticData getStatisticData() throws RemoteException;

    int getStatusCode() throws RemoteException;
}
