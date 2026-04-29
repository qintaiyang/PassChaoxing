package com.rkcloud.conferenceengine.entity;

import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class LocalConfig {
    private boolean autoPublishAudio;
    private boolean autoPublishVideo;
    private boolean clientAction;
    private boolean enableSubscriberAudio;
    private boolean enableSubscriberVideo;
    private String lpsUrl;
    private String meetingId;
    private boolean reportProtocolTime;
    private boolean reportSocketClose;
    private String rtcEngineUrl;

    /* renamed from: ss */
    private String f113514ss;

    public LocalConfig() {
        this(null, false, false, false, null, null, false, false, false, false, null, 2047, null);
    }

    public LocalConfig(String ss2, boolean z11, boolean z12, boolean z13, String str, String str2, boolean z14, boolean z15, boolean z16, boolean z17, String meetingId) {
        C35645f0.m144276p(ss2, "ss");
        C35645f0.m144276p(meetingId, "meetingId");
        this.f113514ss = ss2;
        this.reportProtocolTime = z11;
        this.reportSocketClose = z12;
        this.clientAction = z13;
        this.lpsUrl = str;
        this.rtcEngineUrl = str2;
        this.autoPublishAudio = z14;
        this.autoPublishVideo = z15;
        this.enableSubscriberAudio = z16;
        this.enableSubscriberVideo = z17;
        this.meetingId = meetingId;
    }

    public final boolean getAutoPublishAudio$RKCloudConferenceEngine_release() {
        return this.autoPublishAudio;
    }

    public final boolean getAutoPublishVideo$RKCloudConferenceEngine_release() {
        return this.autoPublishVideo;
    }

    public final boolean getClientAction$RKCloudConferenceEngine_release() {
        return this.clientAction;
    }

    public final boolean getEnableSubscriberAudio$RKCloudConferenceEngine_release() {
        return this.enableSubscriberAudio;
    }

    public final boolean getEnableSubscriberVideo$RKCloudConferenceEngine_release() {
        return this.enableSubscriberVideo;
    }

    public final String getLpsUrl$RKCloudConferenceEngine_release() {
        return this.lpsUrl;
    }

    public final String getMeetingId$RKCloudConferenceEngine_release() {
        return this.meetingId;
    }

    public final boolean getReportProtocolTime$RKCloudConferenceEngine_release() {
        return this.reportProtocolTime;
    }

    public final boolean getReportSocketClose$RKCloudConferenceEngine_release() {
        return this.reportSocketClose;
    }

    public final String getRtcEngineUrl$RKCloudConferenceEngine_release() {
        return this.rtcEngineUrl;
    }

    public final String getSs$RKCloudConferenceEngine_release() {
        return this.f113514ss;
    }

    public final void setAutoPublishAudio$RKCloudConferenceEngine_release(boolean z11) {
        this.autoPublishAudio = z11;
    }

    public final void setAutoPublishVideo$RKCloudConferenceEngine_release(boolean z11) {
        this.autoPublishVideo = z11;
    }

    public final void setClientAction$RKCloudConferenceEngine_release(boolean z11) {
        this.clientAction = z11;
    }

    public final void setEnableSubscriberAudio$RKCloudConferenceEngine_release(boolean z11) {
        this.enableSubscriberAudio = z11;
    }

    public final void setEnableSubscriberVideo$RKCloudConferenceEngine_release(boolean z11) {
        this.enableSubscriberVideo = z11;
    }

    public final void setLpsUrl$RKCloudConferenceEngine_release(String str) {
        this.lpsUrl = str;
    }

    public final void setMeetingId$RKCloudConferenceEngine_release(String str) {
        C35645f0.m144276p(str, "<set-?>");
        this.meetingId = str;
    }

    public final void setReportProtocolTime$RKCloudConferenceEngine_release(boolean z11) {
        this.reportProtocolTime = z11;
    }

    public final void setReportSocketClose$RKCloudConferenceEngine_release(boolean z11) {
        this.reportSocketClose = z11;
    }

    public final void setRtcEngineUrl$RKCloudConferenceEngine_release(String str) {
        this.rtcEngineUrl = str;
    }

    public final void setSs$RKCloudConferenceEngine_release(String str) {
        C35645f0.m144276p(str, "<set-?>");
        this.f113514ss = str;
    }

    public /* synthetic */ LocalConfig(String str, boolean z11, boolean z12, boolean z13, String str2, String str3, boolean z14, boolean z15, boolean z16, boolean z17, String str4, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? false : z11, (i11 & 4) != 0 ? false : z12, (i11 & 8) != 0 ? false : z13, (i11 & 16) != 0 ? null : str2, (i11 & 32) == 0 ? str3 : null, (i11 & 64) != 0 ? false : z14, (i11 & 128) == 0 ? z15 : false, (i11 & 256) != 0 ? true : z16, (i11 & 512) == 0 ? z17 : true, (i11 & 1024) != 0 ? "" : str4);
    }
}
