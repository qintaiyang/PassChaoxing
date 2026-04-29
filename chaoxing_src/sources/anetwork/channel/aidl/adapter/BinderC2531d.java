package anetwork.channel.aidl.adapter;

import android.os.RemoteException;
import anet.channel.bytes.ByteArray;
import anetwork.channel.aidl.InterfaceC2543f;
import anetwork.channel.entity.C2568k;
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
public class BinderC2531d extends InterfaceC2543f.a {

    /* renamed from: r */
    public static final String f1763r = "anet.ParcelableInputStreamImpl";

    /* renamed from: s */
    public static final ByteArray f1764s = ByteArray.create(0);

    /* renamed from: k */
    public int f1767k;

    /* renamed from: l */
    public int f1768l;

    /* renamed from: m */
    public int f1769m;

    /* renamed from: p */
    public final ReentrantLock f1772p;

    /* renamed from: q */
    public final Condition f1773q;

    /* renamed from: i */
    public final AtomicBoolean f1765i = new AtomicBoolean(false);

    /* renamed from: j */
    public LinkedList<ByteArray> f1766j = new LinkedList<>();

    /* renamed from: n */
    public int f1770n = 10000;

    /* renamed from: o */
    public String f1771o = "";

    @Override // anetwork.channel.aidl.InterfaceC2543f
    public int read(byte[] bArr) throws RemoteException {
        return mo1744l(bArr, 0, bArr.length);
    }

    @Override // anetwork.channel.aidl.InterfaceC2543f
    public int available() throws RemoteException {
        if (this.f1765i.get()) {
            throw new RuntimeException("Stream is closed");
        }
        this.f1772p.lock();
        try {
            int dataLength = 0;
            if (this.f1767k != this.f1766j.size()) {
                ListIterator<ByteArray> listIterator = this.f1766j.listIterator(this.f1767k);
                while (listIterator.hasNext()) {
                    dataLength += listIterator.next().getDataLength();
                }
                dataLength -= this.f1768l;
            }
            this.f1772p.unlock();
            return dataLength;
        } catch (Throwable th) {
            this.f1772p.unlock();
            throw th;
        }
    }

    @Override // anetwork.channel.aidl.InterfaceC2543f
    public void close() throws RemoteException {
        if (this.f1765i.compareAndSet(false, true)) {
            this.f1772p.lock();
            try {
                Iterator<ByteArray> it = this.f1766j.iterator();
                while (it.hasNext()) {
                    ByteArray next = it.next();
                    if (next != f1764s) {
                        next.recycle();
                    }
                }
                this.f1766j.clear();
                this.f1766j = null;
                this.f1767k = -1;
                this.f1768l = -1;
                this.f1769m = 0;
                this.f1772p.unlock();
            } catch (Throwable th) {
                this.f1772p.unlock();
                throw th;
            }
        }
    }

    /* renamed from: k */
    public void m1743k(C2568k c2568k, int i9) {
        this.f1769m = i9;
        this.f1771o = c2568k.f1915i;
        this.f1770n = c2568k.f1914h;
    }

    /* JADX WARN: Finally extract failed */
    @Override // anetwork.channel.aidl.InterfaceC2543f
    /* renamed from: l */
    public int mo1744l(byte[] bArr, int i9, int i10) throws RemoteException {
        int i11;
        if (this.f1765i.get()) {
            throw new RuntimeException("Stream is closed");
        }
        bArr.getClass();
        if (i9 < 0 || i10 < 0 || (i11 = i10 + i9) > bArr.length) {
            throw new ArrayIndexOutOfBoundsException();
        }
        this.f1772p.lock();
        int i12 = i9;
        while (i12 < i11) {
            try {
                try {
                    if (this.f1767k == this.f1766j.size() && !this.f1773q.await(this.f1770n, TimeUnit.MILLISECONDS)) {
                        close();
                        throw new RuntimeException("await timeout.");
                    }
                    ByteArray byteArray = this.f1766j.get(this.f1767k);
                    if (byteArray == f1764s) {
                        break;
                    }
                    int dataLength = byteArray.getDataLength() - this.f1768l;
                    int i13 = i11 - i12;
                    if (dataLength < i13) {
                        System.arraycopy(byteArray.getBuffer(), this.f1768l, bArr, i12, dataLength);
                        i12 += dataLength;
                        m1745n();
                        this.f1767k++;
                        this.f1768l = 0;
                    } else {
                        System.arraycopy(byteArray.getBuffer(), this.f1768l, bArr, i12, i13);
                        this.f1768l += i13;
                        i12 += i13;
                    }
                } catch (InterruptedException unused) {
                    close();
                    throw new RuntimeException("await interrupt");
                }
            } catch (Throwable th) {
                this.f1772p.unlock();
                throw th;
            }
        }
        this.f1772p.unlock();
        int i14 = i12 - i9;
        if (i14 > 0) {
            return i14;
        }
        return -1;
    }

    @Override // anetwork.channel.aidl.InterfaceC2543f
    public int length() throws RemoteException {
        return this.f1769m;
    }

    /* renamed from: n */
    public final void m1745n() {
        this.f1772p.lock();
        try {
            this.f1766j.set(this.f1767k, f1764s).recycle();
        } finally {
            this.f1772p.unlock();
        }
    }

    /* renamed from: r */
    public void m1746r(ByteArray byteArray) {
        if (this.f1765i.get()) {
            return;
        }
        this.f1772p.lock();
        try {
            this.f1766j.add(byteArray);
            this.f1773q.signal();
        } finally {
            this.f1772p.unlock();
        }
    }

    @Override // anetwork.channel.aidl.InterfaceC2543f
    public int readByte() throws RemoteException {
        byte b2;
        if (this.f1765i.get()) {
            throw new RuntimeException("Stream is closed");
        }
        this.f1772p.lock();
        while (true) {
            try {
                try {
                    if (this.f1767k == this.f1766j.size() && !this.f1773q.await(this.f1770n, TimeUnit.MILLISECONDS)) {
                        close();
                        throw new RuntimeException("await timeout.");
                    }
                    ByteArray byteArray = this.f1766j.get(this.f1767k);
                    if (byteArray == f1764s) {
                        b2 = -1;
                        break;
                    }
                    if (this.f1768l < byteArray.getDataLength()) {
                        byte[] buffer = byteArray.getBuffer();
                        int i9 = this.f1768l;
                        b2 = buffer[i9];
                        this.f1768l = i9 + 1;
                        break;
                    }
                    m1745n();
                    this.f1767k++;
                    this.f1768l = 0;
                } catch (InterruptedException unused) {
                    close();
                    throw new RuntimeException("await interrupt");
                }
            } finally {
                this.f1772p.unlock();
            }
        }
        return b2;
    }

    /* renamed from: s */
    public void m1747s() {
        m1746r(f1764s);
    }

    /* JADX WARN: Finally extract failed */
    @Override // anetwork.channel.aidl.InterfaceC2543f
    public long skip(int i9) throws RemoteException {
        ByteArray byteArray;
        this.f1772p.lock();
        int i10 = 0;
        while (i10 < i9) {
            try {
                if (this.f1767k != this.f1766j.size() && (byteArray = this.f1766j.get(this.f1767k)) != f1764s) {
                    int dataLength = byteArray.getDataLength();
                    int i11 = this.f1768l;
                    int i12 = i9 - i10;
                    if (dataLength - i11 < i12) {
                        i10 += dataLength - i11;
                        m1745n();
                        this.f1767k++;
                        this.f1768l = 0;
                    } else {
                        this.f1768l = i11 + i12;
                        i10 = i9;
                    }
                }
            } catch (Throwable th) {
                this.f1772p.unlock();
                throw th;
            }
        }
        this.f1772p.unlock();
        return i10;
    }

    public BinderC2531d() {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f1772p = reentrantLock;
        this.f1773q = reentrantLock.newCondition();
    }
}
