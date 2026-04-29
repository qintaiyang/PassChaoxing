package com.huawei.hms.utils;

import com.huawei.hms.common.HmsCheckedState;
import com.huawei.hms.support.log.HMSLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AgHmsUpdateState {

    /* renamed from: c */
    private static final Object f105095c = new Object();

    /* renamed from: d */
    private static volatile AgHmsUpdateState f105096d;

    /* renamed from: a */
    private HmsCheckedState f105097a = HmsCheckedState.UNCHECKED;

    /* renamed from: b */
    private int f105098b = 0;

    public static AgHmsUpdateState getInstance() {
        if (f105096d == null) {
            synchronized (f105095c) {
                try {
                    if (f105096d == null) {
                        f105096d = new AgHmsUpdateState();
                    }
                } finally {
                }
            }
        }
        return f105096d;
    }

    public HmsCheckedState getCheckedState() {
        return this.f105097a;
    }

    public int getTargetVersionCode() {
        return this.f105098b;
    }

    public void setCheckedState(HmsCheckedState hmsCheckedState) {
        if (hmsCheckedState == null) {
            HMSLog.m112534e("AgHmsUpdateState", "para invalid: checkedState is null");
        } else {
            this.f105097a = hmsCheckedState;
        }
    }

    public void setTargetVersionCode(int i11) {
        this.f105098b = i11;
    }

    private AgHmsUpdateState() {
    }

    public boolean isUpdateHms() {
        if (getCheckedState() == HmsCheckedState.NEED_UPDATE && this.f105098b != 0) {
            return true;
        }
        return false;
    }

    public void resetUpdateState() {
        if (getCheckedState() != HmsCheckedState.NEED_UPDATE) {
            return;
        }
        setCheckedState(HmsCheckedState.NOT_NEED_UPDATE);
        setTargetVersionCode(0);
    }
}
