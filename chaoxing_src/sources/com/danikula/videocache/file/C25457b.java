package com.danikula.videocache.file;

import com.danikula.videocache.InterfaceC25452c;
import com.danikula.videocache.ProxyCacheException;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.danikula.videocache.file.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25457b implements InterfaceC25452c {

    /* renamed from: d */
    public static final String f97014d = ".download";

    /* renamed from: a */
    public final InterfaceC25456a f97015a;

    /* renamed from: b */
    public File f97016b;

    /* renamed from: c */
    public RandomAccessFile f97017c;

    public C25457b(File file) throws ProxyCacheException {
        this(file, new C25464i());
    }

    @Override // com.danikula.videocache.InterfaceC25452c
    /* renamed from: a */
    public synchronized void mo104107a(byte[] bArr, int i11) throws ProxyCacheException {
        try {
            if (isCompleted()) {
                throw new ProxyCacheException("Error append cache: cache file " + this.f97016b + " is completed!");
            }
            this.f97017c.seek(available());
            this.f97017c.write(bArr, 0, i11);
        } catch (IOException e11) {
            throw new ProxyCacheException(String.format("Error writing %d bytes to %s from buffer with size %d", Integer.valueOf(i11), this.f97017c, Integer.valueOf(bArr.length)), e11);
        }
    }

    @Override // com.danikula.videocache.InterfaceC25452c
    public synchronized long available() throws ProxyCacheException {
        try {
        } catch (IOException e11) {
            throw new ProxyCacheException("Error reading length of file " + this.f97016b, e11);
        }
        return (int) this.f97017c.length();
    }

    @Override // com.danikula.videocache.InterfaceC25452c
    /* renamed from: b */
    public synchronized int mo104108b(byte[] bArr, long j11, int i11) throws ProxyCacheException {
        try {
            this.f97017c.seek(j11);
        } catch (IOException e11) {
            throw new ProxyCacheException(String.format("Error reading %d bytes with offset %d from file[%d bytes] to buffer[%d bytes]", Integer.valueOf(i11), Long.valueOf(j11), Long.valueOf(available()), Integer.valueOf(bArr.length)), e11);
        }
        return this.f97017c.read(bArr, 0, i11);
    }

    @Override // com.danikula.videocache.InterfaceC25452c
    public synchronized void close() throws ProxyCacheException {
        try {
            this.f97017c.close();
            this.f97015a.mo104114a(this.f97016b);
        } catch (IOException e11) {
            throw new ProxyCacheException("Error closing file " + this.f97016b, e11);
        }
    }

    @Override // com.danikula.videocache.InterfaceC25452c
    public synchronized void complete() throws ProxyCacheException {
        if (isCompleted()) {
            return;
        }
        close();
        File file = new File(this.f97016b.getParentFile(), this.f97016b.getName().substring(0, this.f97016b.getName().length() - 9));
        if (!this.f97016b.renameTo(file)) {
            throw new ProxyCacheException("Error renaming file " + this.f97016b + " to " + file + " for completion!");
        }
        this.f97016b = file;
        try {
            this.f97017c = new RandomAccessFile(this.f97016b, "r");
            this.f97015a.mo104114a(this.f97016b);
        } catch (IOException e11) {
            throw new ProxyCacheException("Error opening " + this.f97016b + " as disc cache", e11);
        }
    }

    @Override // com.danikula.videocache.InterfaceC25452c
    public synchronized boolean isCompleted() {
        return !m104116d(this.f97016b);
    }

    public C25457b(File file, InterfaceC25456a interfaceC25456a) throws ProxyCacheException {
        File file2;
        try {
            if (interfaceC25456a == null) {
                throw new NullPointerException();
            }
            this.f97015a = interfaceC25456a;
            C25459d.m104118b(file.getParentFile());
            boolean zExists = file.exists();
            if (zExists) {
                file2 = file;
            } else {
                file2 = new File(file.getParentFile(), file.getName() + f97014d);
            }
            this.f97016b = file2;
            this.f97017c = new RandomAccessFile(this.f97016b, zExists ? "r" : "rw");
        } catch (IOException e11) {
            throw new ProxyCacheException("Error using file " + file + " as disc cache", e11);
        }
    }

    /* renamed from: c */
    public File m104115c() {
        return this.f97016b;
    }

    /* renamed from: d */
    public final boolean m104116d(File file) {
        return file.getName().endsWith(f97014d);
    }
}
