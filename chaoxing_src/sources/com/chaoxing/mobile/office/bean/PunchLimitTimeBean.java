package com.chaoxing.mobile.office.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.office.utils.C20143w1;
import com.fanzhou.util.C26115u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class PunchLimitTimeBean implements Parcelable {
    public static final Parcelable.Creator<PunchLimitTimeBean> CREATOR = new C19965a();
    private String punchOffEndTime;
    private String punchOffStartTime;
    private String punchOnEndTime;
    private String punchOnStartTime;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.bean.PunchLimitTimeBean$a */
    public class C19965a implements Parcelable.Creator<PunchLimitTimeBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PunchLimitTimeBean createFromParcel(Parcel in2) {
            return new PunchLimitTimeBean(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PunchLimitTimeBean[] newArray(int size) {
            return new PunchLimitTimeBean[size];
        }
    }

    public PunchLimitTimeBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PunchLimitTimeBean(Parcel in2) {
        this.punchOnStartTime = in2.readString();
        this.punchOnEndTime = in2.readString();
        this.punchOffStartTime = in2.readString();
        this.punchOffEndTime = in2.readString();
    }

    public long getPunchOffEndTime() {
        if (C26115u.m106829l(this.punchOffEndTime)) {
            return -1L;
        }
        return C20143w1.m79487d(this.punchOffEndTime);
    }

    public long getPunchOffStartTime() {
        if (C26115u.m106829l(this.punchOffStartTime)) {
            return -1L;
        }
        return C20143w1.m79487d(this.punchOffStartTime);
    }

    public long getPunchOnEndTime() {
        if (C26115u.m106829l(this.punchOnEndTime)) {
            return -1L;
        }
        return C20143w1.m79487d(this.punchOnEndTime);
    }

    public long getPunchOnStartTime() {
        if (C26115u.m106829l(this.punchOnStartTime)) {
            return -1L;
        }
        return C20143w1.m79487d(this.punchOnStartTime);
    }

    public void setPunchOffEndTime(String punchOffEndTime) {
        this.punchOffEndTime = punchOffEndTime;
    }

    public void setPunchOffStartTime(String punchOffStartTime) {
        this.punchOffStartTime = punchOffStartTime;
    }

    public void setPunchOnEndTime(String punchOnEndTime) {
        this.punchOnEndTime = punchOnEndTime;
    }

    public void setPunchOnStartTime(String punchOnStartTime) {
        this.punchOnStartTime = punchOnStartTime;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.punchOnStartTime);
        dest.writeString(this.punchOnEndTime);
        dest.writeString(this.punchOffStartTime);
        dest.writeString(this.punchOffEndTime);
    }

    public boolean isInTimeRangeForPunchOff() {
        long punchOffStartTime = getPunchOffStartTime();
        long punchOffEndTime = getPunchOffEndTime();
        long jM79492i = C20143w1.m79492i(System.currentTimeMillis());
        if (punchOffStartTime == -1 && punchOffEndTime == -1) {
            return true;
        }
        if (punchOffStartTime != -1 && punchOffEndTime != -1) {
            if (jM79492i >= punchOffStartTime && jM79492i <= punchOffEndTime) {
                return true;
            }
            return false;
        }
        if (punchOffStartTime != -1 && punchOffEndTime == -1) {
            if (jM79492i >= punchOffStartTime) {
                return true;
            }
            return false;
        }
        if (punchOffStartTime == -1 && punchOffEndTime != -1 && jM79492i <= punchOffEndTime) {
            return true;
        }
        return false;
    }

    public boolean isInTimeRangeForPunchOn() {
        long punchOnStartTime = getPunchOnStartTime();
        long punchOnEndTime = getPunchOnEndTime();
        long jM79492i = C20143w1.m79492i(System.currentTimeMillis());
        if (punchOnStartTime == -1 && punchOnEndTime == -1) {
            return true;
        }
        if (punchOnStartTime != -1 && punchOnEndTime != -1) {
            if (jM79492i >= punchOnStartTime && jM79492i <= punchOnEndTime) {
                return true;
            }
            return false;
        }
        if (punchOnStartTime != -1 && punchOnEndTime == -1) {
            if (jM79492i >= punchOnStartTime) {
                return true;
            }
            return false;
        }
        if (punchOnStartTime == -1 && punchOnEndTime != -1 && jM79492i <= punchOnEndTime) {
            return true;
        }
        return false;
    }
}
