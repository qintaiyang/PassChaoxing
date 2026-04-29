package com.landicorp.robert.comm.link;

import com.landicorp.robert.comm.link.PlayThread;
import com.landicorp.robert.comm.setting.CSetting;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class PlayThreadEfficient extends PlayThread {
    @Override // com.landicorp.robert.comm.link.PlayThread
    public boolean SuspendPlay() {
        synchronized (this.lockObject) {
            try {
                if (!this.bSuspend) {
                    this.bSuspend = true;
                    this.playQueue.clear();
                    interrupt();
                }
                synchronized (this) {
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }

    @Override // com.landicorp.robert.comm.link.PlayThread
    public PlayThread.PlayData getPlayData() {
        return this.playQueue.decrease(0L);
    }

    public PlayThreadEfficient(CSetting cSetting) {
        super(cSetting);
    }

    @Override // com.landicorp.robert.comm.link.PlayThread
    public boolean ResumePlay() {
        return super.ResumePlay();
    }
}
