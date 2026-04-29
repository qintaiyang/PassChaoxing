package anetwork.channel.aidl.adapter;

import android.os.RemoteException;
import anet.channel.bytes.ByteArray;
import anetwork.channel.aidl.InterfaceC2738f;
import anetwork.channel.entity.C2763k;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.aidl.adapter.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class BinderC2726d extends InterfaceC2738f.a {

    /* renamed from: r */
    public static final String f2493r = "anet.ParcelableInputStreamImpl";

    /* renamed from: s */
    public static final ByteArray f2494s = ByteArray.create(0);

    /* renamed from: k */
    public int f2497k;

    /* renamed from: l */
    public int f2498l;

    /* renamed from: m */
    public int f2499m;

    /* renamed from: p */
    public final ReentrantLock f2502p;

    /* renamed from: q */
    public final Condition f2503q;

    /* renamed from: i */
    public final AtomicBoolean f2495i = new AtomicBoolean(false);

    /* renamed from: j */
    public LinkedList<ByteArray> f2496j = new LinkedList<>();

    /* renamed from: n */
    public int f2500n = 10000;

    /* renamed from: o */
    public String f2501o = "";

    @Override // anetwork.channel.aidl.InterfaceC2738f
    public int read(byte[] bArr) throws RemoteException {
        return mo2680l(bArr, 0, bArr.length);
    }

    @Override // anetwork.channel.aidl.InterfaceC2738f
    public int available() throws RemoteException {
        if (this.f2495i.get()) {
            throw new RuntimeException("Stream is closed");
        }
        this.f2502p.lock();
        try {
            int dataLength = 0;
            if (this.f2497k != this.f2496j.size()) {
                ListIterator<ByteArray> listIterator = this.f2496j.listIterator(this.f2497k);
                while (listIterator.hasNext()) {
                    dataLength += listIterator.next().getDataLength();
                }
                dataLength -= this.f2498l;
            }
            this.f2502p.unlock();
            return dataLength;
        } catch (Throwable th2) {
            this.f2502p.unlock();
            throw th2;
        }
    }

    @Override // anetwork.channel.aidl.InterfaceC2738f
    public void close() throws RemoteException {
        if (this.f2495i.compareAndSet(false, true)) {
            this.f2502p.lock();
            try {
                Iterator<ByteArray> it = this.f2496j.iterator();
                while (it.hasNext()) {
                    ByteArray next = it.next();
                    if (next != f2494s) {
                        next.recycle();
                    }
                }
                this.f2496j.clear();
                this.f2496j = null;
                this.f2497k = -1;
                this.f2498l = -1;
                this.f2499m = 0;
                this.f2502p.unlock();
            } catch (Throwable th2) {
                this.f2502p.unlock();
                throw th2;
            }
        }
    }

    /* renamed from: k */
    public void m2679k(C2763k c2763k, int i11) {
        this.f2499m = i11;
        this.f2501o = c2763k.f2645i;
        this.f2500n = c2763k.f2644h;
    }

    /* JADX WARN: Finally extract failed */
    @Override // anetwork.channel.aidl.InterfaceC2738f
    /* renamed from: l */
    public int mo2680l(byte[] bArr, int i11, int i12) throws RemoteException {
        int i13;
        if (this.f2495i.get()) {
            throw new RuntimeException("Stream is closed");
        }
        bArr.getClass();
        if (i11 < 0 || i12 < 0 || (i13 = i12 + i11) > bArr.length) {
            throw new ArrayIndexOutOfBoundsException();
        }
        this.f2502p.lock();
        int i14 = i11;
        while (i14 < i13) {
            try {
                try {
                    if (this.f2497k == this.f2496j.size() && !this.f2503q.await(this.f2500n, TimeUnit.MILLISECONDS)) {
                        close();
                        throw new RuntimeException("await timeout.");
                    }
                    ByteArray byteArray = this.f2496j.get(this.f2497k);
                    if (byteArray == f2494s) {
                        break;
                    }
                    int dataLength = byteArray.getDataLength() - this.f2498l;
                    int i15 = i13 - i14;
                    if (dataLength < i15) {
                        System.arraycopy(byteArray.getBuffer(), this.f2498l, bArr, i14, dataLength);
                        i14 += dataLength;
                        m2681n();
                        this.f2497k++;
                        this.f2498l = 0;
                    } else {
                        System.arraycopy(byteArray.getBuffer(), this.f2498l, bArr, i14, i15);
                        this.f2498l += i15;
                        i14 += i15;
                    }
                } catch (InterruptedException unused) {
                    close();
                    throw new RuntimeException("await interrupt");
                }
            } catch (Throwable th2) {
                this.f2502p.unlock();
                throw th2;
            }
        }
        this.f2502p.unlock();
        int i16 = i14 - i11;
        if (i16 > 0) {
            return i16;
        }
        return -1;
    }

    @Override // anetwork.channel.aidl.InterfaceC2738f
    public int length() throws RemoteException {
        return this.f2499m;
    }

    /* renamed from: n */
    public final void m2681n() {
        this.f2502p.lock();
        try {
            this.f2496j.set(this.f2497k, f2494s).recycle();
        } finally {
            this.f2502p.unlock();
        }
    }

    /* renamed from: r */
    public void m2682r(ByteArray byteArray) {
        if (this.f2495i.get()) {
            return;
        }
        this.f2502p.lock();
        try {
            this.f2496j.add(byteArray);
            this.f2503q.signal();
        } finally {
            this.f2502p.unlock();
        }
    }

    @Override // anetwork.channel.aidl.InterfaceC2738f
    public int readByte() throws RemoteException {
        byte b11;
        if (this.f2495i.get()) {
            throw new RuntimeException("Stream is closed");
        }
        this.f2502p.lock();
        while (true) {
            try {
                try {
                    if (this.f2497k == this.f2496j.size() && !this.f2503q.await(this.f2500n, TimeUnit.MILLISECONDS)) {
                        close();
                        throw new RuntimeException("await timeout.");
                    }
                    ByteArray byteArray = this.f2496j.get(this.f2497k);
                    if (byteArray == f2494s) {
                        b11 = -1;
                        break;
                    }
                    if (this.f2498l < byteArray.getDataLength()) {
                        byte[] buffer = byteArray.getBuffer();
                        int i11 = this.f2498l;
                        b11 = buffer[i11];
                        this.f2498l = i11 + 1;
                        break;
                    }
                    m2681n();
                    this.f2497k++;
                    this.f2498l = 0;
                } catch (InterruptedException unused) {
                    close();
                    throw new RuntimeException("await interrupt");
                }
            } finally {
                this.f2502p.unlock();
            }
        }
        return b11;
    }

    /* renamed from: s */
    public void m2683s() {
        m2682r(f2494s);
    }

    /* JADX WARN: Finally extract failed */
    @Override // anetwork.channel.aidl.InterfaceC2738f
    public long skip(int i11) throws RemoteException {
        ByteArray byteArray;
        this.f2502p.lock();
        int i12 = 0;
        while (i12 < i11) {
            try {
                if (this.f2497k != this.f2496j.size() && (byteArray = this.f2496j.get(this.f2497k)) != f2494s) {
                    int dataLength = byteArray.getDataLength();
                    int i13 = this.f2498l;
                    int i14 = i11 - i12;
                    if (dataLength - i13 < i14) {
                        i12 += dataLength - i13;
                        m2681n();
                        this.f2497k++;
                        this.f2498l = 0;
                    } else {
                        this.f2498l = i13 + i14;
                        i12 = i11;
                    }
                }
            } catch (Throwable th2) {
                this.f2502p.unlock();
                throw th2;
            }
        }
        this.f2502p.unlock();
        return i12;
    }

    public BinderC2726d() {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f2502p = reentrantLock;
        this.f2503q = reentrantLock.newCondition();
    }
}
