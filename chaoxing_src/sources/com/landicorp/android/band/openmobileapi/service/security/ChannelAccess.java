package com.landicorp.android.band.openmobileapi.service.security;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ChannelAccess {
    protected ACCESS mAccess;
    protected ACCESS mApduAccess;
    protected ApduFilter[] mApduFilter;
    protected int mCallingPid;
    protected ACCESS mNFCEventAccess;
    protected String mReason;
    protected boolean mUseApduFilter;
    protected String CHANNEL_ACCESS_TAG = "ChannelAccess";
    protected String mPackageName = "";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ACCESS {
        ALLOWED,
        DENIED,
        UNDEFINED;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static ACCESS[] valuesCustom() {
            ACCESS[] accessArrValuesCustom = values();
            int length = accessArrValuesCustom.length;
            ACCESS[] accessArr = new ACCESS[length];
            System.arraycopy(accessArrValuesCustom, 0, accessArr, 0, length);
            return accessArr;
        }
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public ChannelAccess m170484clone() {
        ChannelAccess channelAccess = new ChannelAccess();
        channelAccess.setAccess(this.mAccess, this.mReason);
        channelAccess.setPackageName(this.mPackageName);
        channelAccess.setApduAccess(this.mApduAccess);
        channelAccess.setCallingPid(this.mCallingPid);
        channelAccess.setNFCEventAccess(this.mNFCEventAccess);
        channelAccess.setUseApduFilter(this.mUseApduFilter);
        ApduFilter[] apduFilterArr = this.mApduFilter;
        if (apduFilterArr == null) {
            channelAccess.setApduFilter(null);
            return channelAccess;
        }
        ApduFilter[] apduFilterArr2 = new ApduFilter[apduFilterArr.length];
        int length = apduFilterArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            apduFilterArr2[i12] = apduFilterArr[i11].m170483clone();
            i11++;
            i12++;
        }
        channelAccess.setApduFilter(apduFilterArr2);
        return channelAccess;
    }

    public ACCESS getAccess() {
        return this.mAccess;
    }

    public ACCESS getApduAccess() {
        return this.mApduAccess;
    }

    public ApduFilter[] getApduFilter() {
        return this.mApduFilter;
    }

    public int getCallingPid() {
        return this.mCallingPid;
    }

    public ACCESS getNFCEventAccess() {
        return this.mNFCEventAccess;
    }

    public String getPackageName() {
        return this.mPackageName;
    }

    public String getReason() {
        return this.mReason;
    }

    public boolean isUseApduFilter() {
        return this.mUseApduFilter;
    }

    public void setAccess(ACCESS access, String str) {
        this.mAccess = access;
        this.mReason = str;
    }

    public void setApduAccess(ACCESS access) {
        this.mApduAccess = access;
    }

    public void setApduFilter(ApduFilter[] apduFilterArr) {
        this.mApduFilter = apduFilterArr;
    }

    public void setCallingPid(int i11) {
        this.mCallingPid = i11;
    }

    public void setNFCEventAccess(ACCESS access) {
        this.mNFCEventAccess = access;
    }

    public void setPackageName(String str) {
        this.mPackageName = str;
    }

    public void setUseApduFilter(boolean z11) {
        this.mUseApduFilter = z11;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getName());
        sb2.append("\n [mPackageName=");
        sb2.append(this.mPackageName);
        sb2.append(", mAccess=");
        sb2.append(this.mAccess);
        sb2.append(", mApduAccess=");
        sb2.append(this.mApduAccess);
        sb2.append(", mUseApduFilter=");
        sb2.append(this.mUseApduFilter);
        sb2.append(", mApduFilter=");
        ApduFilter[] apduFilterArr = this.mApduFilter;
        if (apduFilterArr != null) {
            for (ApduFilter apduFilter : apduFilterArr) {
                sb2.append(apduFilter.toString());
                sb2.append(" ");
            }
        } else {
            sb2.append("null");
        }
        sb2.append(", mCallingPid=");
        sb2.append(this.mCallingPid);
        sb2.append(", mReason=");
        sb2.append(this.mReason);
        sb2.append(", mNFCEventAllowed=");
        sb2.append(this.mNFCEventAccess);
        sb2.append("]\n");
        return sb2.toString();
    }

    public ChannelAccess() {
        ACCESS access = ACCESS.UNDEFINED;
        this.mAccess = access;
        this.mApduAccess = access;
        this.mUseApduFilter = false;
        this.mCallingPid = 0;
        this.mReason = "no access by default";
        this.mNFCEventAccess = access;
        this.mApduFilter = null;
    }
}
