package com.rkcloud.conferenceengine;

import a10.C0052a;
import com.rkcloud.conferenceengine.constants.RKConfErrorCode;
import com.rkcloud.conferenceengine.entity.ConfUserEntity;
import com.rkcloud.conferenceengine.entity.RKConfVideoSourceType;
import com.rkcloud.conferenceengine.entity.RKEngineConfig;
import com.rkcloud.conferenceengine.entity.RoomInfoEntity;
import com.rkcloud.conferenceengine.interfaces.RKConfEventCallBack;
import com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack;
import com.rkcloud.data.AudioSpeakModel;
import com.rkcloud.data.CameraCaptureConfig;
import com.rkcloud.data.RKCloudConfVideoStreamType;
import com.rkcloud.data.VideoDisplayConfig;
import com.rkcloud.data.VideoResolution;
import e10.C32685a;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.InterfaceC35700o;
import kotlin.jvm.internal.C35645f0;
import l00.C37291c;
import p50.InterfaceC38930o;
import t00.C40116a;
import w00.C40879p0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface RKCloudConferenceEngine {
    public static final C29933a Companion = C29933a.f113471a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.rkcloud.conferenceengine.RKCloudConferenceEngine$a */
    public static final class C29933a {

        /* renamed from: a */
        public static final /* synthetic */ C29933a f113471a = new C29933a();

        /* renamed from: b */
        public static final ConcurrentHashMap f113472b = new ConcurrentHashMap();

        @InterfaceC38930o
        /* renamed from: b */
        public final void m121113b(int i11) {
            C37291c.m153262d("RKCloudConferenceEngine", "callStateChanged " + i11);
            C32685a.m132891a(i11);
            C40116a.m163092b(i11);
        }

        @InterfaceC38930o
        /* renamed from: d */
        public final RKCloudConferenceEngine m121115d(String channelId, RKConfEventCallBack eventCallback) {
            C35645f0.m144276p(channelId, "channelId");
            C35645f0.m144276p(eventCallback, "eventCallback");
            C37291c.m153262d("RKCloudConferenceEngine", "create " + channelId);
            ConcurrentHashMap concurrentHashMap = f113472b;
            if (concurrentHashMap.containsKey(channelId)) {
                Object obj = concurrentHashMap.get(channelId);
                C35645f0.m144273m(obj);
                return (RKCloudConferenceEngine) obj;
            }
            C40879p0 c40879p0 = new C40879p0(channelId, eventCallback);
            concurrentHashMap.put(channelId, c40879p0);
            return c40879p0;
        }

        @InterfaceC38930o
        /* renamed from: e */
        public final void m121116e() {
            C37291c.m153262d("RKCloudConferenceEngine", "destroy start");
            for (Object obj : f113472b.entrySet()) {
                C35645f0.m144275o(obj, "next(...)");
                Object value = ((Map.Entry) obj).getValue();
                C35645f0.m144275o(value, "<get-value>(...)");
                ((RKCloudConferenceEngine) value).unInit();
            }
            C32685a.m132893c();
            f113472b.clear();
            C37291c.m153262d("RKCloudConferenceEngine", "destroy end");
        }

        @InterfaceC38930o
        /* renamed from: f */
        public final String m121117f() {
            return "2.4.3.6";
        }

        @InterfaceC38930o
        /* renamed from: c */
        public final boolean m121114c(String userId, String roomId) {
            C35645f0.m144276p(userId, "userId");
            C35645f0.m144276p(roomId, "roomId");
            C37291c.m153262d("RKCloudConferenceEngine", "checkJoined userId: " + userId + ", roomId: " + roomId);
            ConcurrentHashMap concurrentHashMap = f113472b;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : concurrentHashMap.entrySet()) {
                RoomInfoEntity roomInfo = ((RKCloudConferenceEngine) entry.getValue()).getRoomInfo();
                if (C35645f0.m144267g(roomInfo.getRoomId$RKCloudConferenceEngine_release(), roomId) && roomInfo.getMembers$RKCloudConferenceEngine_release().containsKey(userId)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            return !linkedHashMap.isEmpty();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.rkcloud.conferenceengine.RKCloudConferenceEngine$b */
    public static final class C29934b {
        /* renamed from: a */
        public static void m121118a(RKCloudConferenceEngine rKCloudConferenceEngine, String channelId) {
            C35645f0.m144276p(channelId, "channelId");
            C29933a.f113472b.remove(channelId);
        }
    }

    void closeRoom(RKConfRequestCallBack rKConfRequestCallBack);

    RKConfErrorCode createDataChannel();

    RKConfErrorCode deleteDataChannel();

    RKConfErrorCode enableAudioVolumeIndication(boolean z11, long j11);

    int enableDualStreamMode(boolean z11);

    boolean enablePublish(boolean z11, boolean z12);

    RKConfErrorCode enablePublishAudioStream(boolean z11);

    RKConfErrorCode enablePublishShareStream(boolean z11, boolean z12);

    RKConfErrorCode enablePublishVideoStream(boolean z11);

    boolean enableSubscribe(boolean z11, boolean z12);

    RKConfErrorCode enableSubscribeAudioStream(String str, boolean z11);

    RKConfErrorCode enableSubscribeShareStream(String str, boolean z11);

    RKConfErrorCode enableSubscribeVideoStream(String str, boolean z11);

    List<AudioSpeakModel> getAudioRoutes();

    AudioSpeakModel getCurrSpeakerMode();

    List<ConfUserEntity> getRoomAttendees();

    RoomInfoEntity getRoomInfo();

    void init(RKEngineConfig rKEngineConfig, RKConfRequestCallBack rKConfRequestCallBack);

    void joinRoom(String str, RKConfRequestCallBack rKConfRequestCallBack);

    void kickOut(String str, RKConfRequestCallBack rKConfRequestCallBack);

    void leaveRoom();

    RKConfErrorCode muteAllRemoteAudioStreams(boolean z11);

    RKConfErrorCode muteAllRemoteVideoStreams(boolean z11);

    void muteAudio(String str, boolean z11, RKConfRequestCallBack rKConfRequestCallBack);

    RKConfErrorCode muteRemoteAudioStreams(String str, boolean z11);

    RKConfErrorCode muteRemoteVideoStreams(String str, boolean z11);

    void muteRoom(boolean z11, RKConfRequestCallBack rKConfRequestCallBack);

    void muteVideo(String str, boolean z11, RKConfRequestCallBack rKConfRequestCallBack);

    void removeEngine(String str);

    void sendCustomMessage(String str, String str2, RKConfRequestCallBack rKConfRequestCallBack);

    RKConfErrorCode setCameraDevice(CameraCaptureConfig cameraCaptureConfig);

    void setMinimumVolumeBoundary(int i11);

    int setRemoteDefaultVideoStreamType(RKCloudConfVideoStreamType rKCloudConfVideoStreamType);

    int setRemoteVideoStreamType(String str, RKCloudConfVideoStreamType rKCloudConfVideoStreamType);

    boolean setSpeaker(AudioSpeakModel audioSpeakModel);

    @InterfaceC35700o(message = "replace set ext in  RKEngineConfig.ext ")
    boolean setUserExt(String str);

    RKConfErrorCode setVideoDisplay(VideoDisplayConfig videoDisplayConfig);

    RKConfErrorCode startScreenCapture(C0052a c0052a);

    RKConfErrorCode stopScreenCapture();

    RKConfErrorCode subscribeData(String str);

    int takeSnapshot(String str, RKConfVideoSourceType rKConfVideoSourceType, String str2);

    void unInit();

    RKConfErrorCode unsubscribeData(String str);

    RKConfErrorCode updateShareFormat(VideoResolution videoResolution, int i11);
}
