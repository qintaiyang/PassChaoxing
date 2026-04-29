package com.networkbench.agent.impl.instrumentation;

import android.annotation.TargetApi;
import android.os.Looper;
import com.networkbench.agent.impl.data.type.EnumC29308q;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.util.C29682ag;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentSkipListSet;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSUnit {

    /* renamed from: b */
    protected static final InterfaceC29242e f111238b = C29243f.m117462a();

    /* renamed from: a */
    protected volatile Set<UUID> f111239a;
    public UUID myUUID;
    public long threadId;
    public String threadName;
    public EnumC29308q unitType;
    public long entryTimestamp = 0;
    public long exitTimestamp = 0;
    public boolean isComplete = false;
    public boolean isRootUnit = false;
    public boolean shouldPushPop = false;
    public UUID parentUUID = null;
    public String metricName = "";

    @TargetApi(9)
    private void initChildren() {
        if (this.f111239a == null) {
            synchronized (this) {
                try {
                    if (this.f111239a == null) {
                        this.f111239a = new ConcurrentSkipListSet();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public void addChild(NBSUnit nBSUnit) {
        this.f111239a.add(nBSUnit.myUUID);
    }

    public long calcDurationWithEndStamp(NBSUnit nBSUnit) {
        return Math.abs(this.exitTimestamp - nBSUnit.exitTimestamp);
    }

    public Set<UUID> getChildren() {
        return this.f111239a;
    }

    public long getDuration() {
        long j11 = this.exitTimestamp - this.entryTimestamp;
        if (j11 > 0) {
            return j11;
        }
        return 0L;
    }

    public boolean isComplete() {
        return this.isComplete;
    }

    public String toString() {
        return "NBSUnit{hashCode =" + hashCode() + "entryTimestamp=" + this.entryTimestamp + ", exitTimestamp=" + this.exitTimestamp + ", metricName='" + this.metricName + "', children=" + this.f111239a + ", isComplete=" + this.isComplete + ", parentUUID=" + this.parentUUID + ", myUUID=" + this.myUUID + ", threadId=" + this.threadId + ", threadName='" + this.threadName + "'}";
    }

    public NBSUnit() {
        this.threadId = 0L;
        this.threadName = "main";
        initChildren();
        this.myUUID = new UUID(C29682ag.m119599a().nextLong(), C29682ag.m119599a().nextLong());
        this.threadId = Thread.currentThread().getId();
        this.threadName = Thread.currentThread().getName();
        this.unitType = EnumC29308q.OTHER_UNIT;
    }

    public void complete() {
        this.exitTimestamp = System.currentTimeMillis();
        this.isComplete = true;
    }

    public void setUnitThreadWithUIThread() {
        try {
            this.threadId = Looper.getMainLooper().getThread().getId();
            this.threadName = Looper.getMainLooper().getThread().getName();
        } catch (Throwable th2) {
            f111238b.mo117460d("unit get thread error: " + th2.getMessage());
        }
    }
}
