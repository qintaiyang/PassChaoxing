package com.chaoxing.mobile.conferencesw.bean;

import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import io.agora.rtc2.Constants;
import io.agora.rtc2.IRtcEngineEventHandler;
import io.agora.rtm.RtmChannelAttribute;
import io.agora.rtm.RtmChannelListener;
import io.agora.rtm.RtmChannelMember;
import io.agora.rtm.RtmClientListener;
import io.agora.rtm.RtmFileMessage;
import io.agora.rtm.RtmImageMessage;
import io.agora.rtm.RtmMediaOperationProgress;
import io.agora.rtm.RtmMessage;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.conferencesw.bean.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11277c extends IRtcEngineEventHandler implements RtmClientListener, RtmChannelListener {

    /* renamed from: a */
    public int f38106a;

    /* renamed from: b */
    public String f38107b;

    public C11277c(int type) {
        this.f38106a = type;
    }

    public void onMessageReceived(RtmMessage rtmMessage, RtmChannelMember rtmChannelMember) {
    }

    public void onMessageReceived(RtmMessage rtmMessage, String s11) {
    }

    public C11277c(int type, String channel) {
        this.f38106a = type;
        this.f38107b = channel;
    }

    public C11277c() {
    }

    /* renamed from: d */
    public void mo42301d(CloudDiskFile1 cloudDiskFile1) {
    }

    /* renamed from: g */
    public void mo42304g(LessonOnlineManager.AudioRoute audioRoute) {
    }

    /* renamed from: j */
    public void mo42307j(int errorcode) {
    }

    @Override // io.agora.rtm.RtmChannelListener
    public void onAttributesUpdated(List<RtmChannelAttribute> list) {
    }

    public void onMemberCountUpdated(int i11) {
    }

    @Override // io.agora.rtm.RtmChannelListener
    public void onMemberJoined(RtmChannelMember rtmChannelMember) {
    }

    @Override // io.agora.rtm.RtmChannelListener
    public void onMemberLeft(RtmChannelMember rtmChannelMember) {
    }

    @Override // io.agora.rtm.RtmClientListener
    public void onPeersOnlineStatusChanged(Map<String, Integer> map) {
    }

    /* renamed from: x */
    public void mo42319x(TokenInfo tokenInfo) {
    }

    /* renamed from: a */
    public void mo42299a() {
    }

    /* renamed from: b */
    public void mo42300b() {
    }

    /* renamed from: c */
    public void m43075c() {
    }

    /* renamed from: f */
    public void mo42303f() {
    }

    /* renamed from: i */
    public void mo42306i() {
    }

    /* renamed from: l */
    public void mo42309l() {
    }

    /* renamed from: m */
    public void mo42310m() {
    }

    /* renamed from: n */
    public void mo42311n() {
    }

    /* renamed from: o */
    public void mo42312o() {
    }

    @Override // io.agora.rtm.RtmClientListener
    public void onTokenExpired() {
    }

    /* renamed from: r */
    public void m43076r() {
    }

    /* renamed from: e */
    public void mo42302e(int upload, int total) {
    }

    /* renamed from: k */
    public void mo42308k(int errorcode, String msg) {
    }

    @Override // io.agora.rtm.RtmChannelListener
    public void onFileMessageReceived(RtmFileMessage rtmFileMessage, RtmChannelMember rtmChannelMember) {
    }

    @Override // io.agora.rtm.RtmClientListener
    public void onFileMessageReceivedFromPeer(RtmFileMessage rtmFileMessage, String s11) {
    }

    @Override // io.agora.rtm.RtmChannelListener
    public void onImageMessageReceived(RtmImageMessage rtmImageMessage, RtmChannelMember rtmChannelMember) {
    }

    @Override // io.agora.rtm.RtmClientListener
    public void onImageMessageReceivedFromPeer(RtmImageMessage rtmImageMessage, String s11) {
    }

    @Override // io.agora.rtm.RtmClientListener
    public void onMediaDownloadingProgress(RtmMediaOperationProgress rtmMediaOperationProgress, long l11) {
    }

    @Override // io.agora.rtm.RtmClientListener
    public void onMediaUploadingProgress(RtmMediaOperationProgress rtmMediaOperationProgress, long l11) {
    }

    /* renamed from: p */
    public void mo42313p(RtmChannelMember rtmChannelMember, String channel) {
    }

    /* renamed from: q */
    public void mo42314q(RtmChannelMember rtmChannelMember, String channel) {
    }

    /* renamed from: u */
    public void m43077u(String viewMaxUid, String viewMaxState) {
    }

    /* renamed from: h */
    public void mo42305h(IRtcEngineEventHandler.AudioVolumeInfo[] speakers, int totalVolume, String channel) {
    }

    /* renamed from: v */
    public void mo42317v(String channel, int uid, boolean enabled) {
    }

    /* renamed from: w */
    public void mo42318w(int uid, int elapsed, String channel) {
    }

    @Override // io.agora.rtc2.IRtcEngineEventHandler
    public void onVideoSizeChanged(Constants.VideoSourceType source, int uid, int width, int height, int rotation) {
    }

    /* renamed from: s */
    public void mo42315s(int uid, int state, int reason, int elapsed, int screenShare) {
    }

    /* renamed from: t */
    public void mo42316t(String channel, int uid, String filePath, int width, int height, int errCode) {
    }
}
