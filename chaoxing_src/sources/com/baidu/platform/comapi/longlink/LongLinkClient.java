package com.baidu.platform.comapi.longlink;

import com.baidu.platform.comapi.exception.ComInitException;
import com.baidu.platform.comapi.exception.InvalidComException;
import com.baidu.platform.comjni.base.longlink.NALongLink;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LongLinkClient {

    /* renamed from: a */
    private int f14737a;

    /* renamed from: b */
    private long f14738b;

    /* renamed from: c */
    private int f14739c;

    private LongLinkClient(long j11, int i11) {
        this.f14738b = j11;
        this.f14737a = i11;
    }

    public static LongLinkClient create() throws ComInitException {
        long jCreate = NALongLink.create();
        if (jCreate != 0) {
            return new LongLinkClient(jCreate);
        }
        throw new ComInitException("LongLink Component created failed!");
    }

    public synchronized int getRequestId() {
        return this.f14739c;
    }

    public synchronized boolean register(LongLinkDataCallback longLinkDataCallback) throws InvalidComException {
        if (!isValid()) {
            throw new InvalidComException();
        }
        return NALongLink.register(this.f14738b, this.f14737a, longLinkDataCallback);
    }

    public synchronized ELongLinkStatus sendData(byte[] bArr) throws InvalidComException {
        ELongLinkStatus eLongLinkStatus;
        if (!isValid()) {
            throw new InvalidComException();
        }
        this.f14739c++;
        eLongLinkStatus = ELongLinkStatus.values()[NALongLink.sendData(this.f14738b, this.f14737a, this.f14739c, bArr)];
        eLongLinkStatus.setRequestId(this.f14739c);
        return eLongLinkStatus;
    }

    public synchronized ELongLinkStatus sendFileData(String str, ArrayList<LongLinkFileData> arrayList) throws InvalidComException {
        ELongLinkStatus eLongLinkStatus;
        if (!isValid()) {
            throw new InvalidComException();
        }
        this.f14739c++;
        eLongLinkStatus = ELongLinkStatus.values()[NALongLink.sendFileData(this.f14738b, this.f14737a, this.f14739c, str, arrayList)];
        eLongLinkStatus.setRequestId(this.f14739c);
        return eLongLinkStatus;
    }

    public synchronized boolean unRegister(LongLinkDataCallback longLinkDataCallback) throws InvalidComException {
        if (!isValid()) {
            throw new InvalidComException();
        }
        return NALongLink.unRegister(this.f14738b, this.f14737a, longLinkDataCallback);
    }

    public boolean isValid() {
        return this.f14738b != 0;
    }

    public void setModuleId(int i11) {
        this.f14737a = i11;
    }

    public boolean init(String str, String str2) throws InvalidComException {
        if (isValid()) {
            return NALongLink.init(this.f14738b, str, str2);
        }
        throw new InvalidComException();
    }

    public int release() {
        if (isValid() && NALongLink.release(this.f14738b) <= 0) {
            this.f14738b = 0L;
            return -1;
        }
        return -1;
    }

    public boolean start() throws InvalidComException {
        if (isValid()) {
            return NALongLink.start(this.f14738b);
        }
        throw new InvalidComException();
    }

    public void stop() throws InvalidComException {
        if (isValid()) {
            NALongLink.stop(this.f14738b);
            return;
        }
        throw new InvalidComException();
    }

    private LongLinkClient(long j11) {
        this.f14738b = j11;
    }

    public static LongLinkClient create(int i11) throws ComInitException {
        long jCreate = NALongLink.create();
        if (jCreate != 0) {
            return new LongLinkClient(jCreate, i11);
        }
        throw new ComInitException("LongLink Component created failed!");
    }
}
