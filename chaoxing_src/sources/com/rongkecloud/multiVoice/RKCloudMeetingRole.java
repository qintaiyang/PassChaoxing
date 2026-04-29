package com.rongkecloud.multiVoice;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public enum RKCloudMeetingRole {
    RKMEETING_ROLE_GUEST(0),
    RKMEETING_ROLE_HOST(1);

    private int roleType;

    public int getMeetingRoleType() {
        return this.roleType;
    }

    RKCloudMeetingRole(int i11) {
        this.roleType = i11;
    }
}
