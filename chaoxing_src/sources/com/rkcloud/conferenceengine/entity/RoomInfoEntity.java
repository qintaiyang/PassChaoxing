package com.rkcloud.conferenceengine.entity;

import com.rkcloud.conferenceengine.constants.RKConfConstants;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.collections.C35391k1;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RoomInfoEntity {
    private RKConfConstants.AudioState audioState;
    private RKConfConstants.MediaChannelState mediaChannelState;
    private RKConfConstants.RoomState meetingStatus;
    private final ConcurrentHashMap<String, ConfUserEntity> members;
    private final CopyOnWriteArraySet<String> openAudioUsers;
    private final CopyOnWriteArraySet<String> openShareUsers;
    private final CopyOnWriteArraySet<String> openVideoUsers;
    private String roomId;
    private RKConfConstants.ShareState shareState;
    private RKConfConstants.VideoState videoState;

    public RoomInfoEntity() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RoomInfoEntity)) {
            return false;
        }
        RoomInfoEntity roomInfoEntity = (RoomInfoEntity) obj;
        return C35645f0.m144267g(this.roomId, roomInfoEntity.roomId) && this.meetingStatus == roomInfoEntity.meetingStatus && this.audioState == roomInfoEntity.audioState && this.videoState == roomInfoEntity.videoState && this.shareState == roomInfoEntity.shareState && this.mediaChannelState == roomInfoEntity.mediaChannelState && C35645f0.m144267g(this.members, roomInfoEntity.members) && C35645f0.m144267g(this.openAudioUsers, roomInfoEntity.openAudioUsers) && C35645f0.m144267g(this.openVideoUsers, roomInfoEntity.openVideoUsers) && C35645f0.m144267g(this.openShareUsers, roomInfoEntity.openShareUsers);
    }

    public RoomInfoEntity(String roomId, RKConfConstants.RoomState roomState, RKConfConstants.AudioState audioState, RKConfConstants.VideoState videoState, RKConfConstants.ShareState shareState, RKConfConstants.MediaChannelState mediaChannelState, ConcurrentHashMap<String, ConfUserEntity> members, CopyOnWriteArraySet<String> openAudioUsers, CopyOnWriteArraySet<String> openVideoUsers, CopyOnWriteArraySet<String> openShareUsers) {
        C35645f0.m144276p(roomId, "roomId");
        C35645f0.m144276p(members, "members");
        C35645f0.m144276p(openAudioUsers, "openAudioUsers");
        C35645f0.m144276p(openVideoUsers, "openVideoUsers");
        C35645f0.m144276p(openShareUsers, "openShareUsers");
        this.roomId = roomId;
        this.meetingStatus = roomState;
        this.audioState = audioState;
        this.videoState = videoState;
        this.shareState = shareState;
        this.mediaChannelState = mediaChannelState;
        this.members = members;
        this.openAudioUsers = openAudioUsers;
        this.openVideoUsers = openVideoUsers;
        this.openShareUsers = openShareUsers;
    }

    public static /* synthetic */ RoomInfoEntity copy$default(RoomInfoEntity roomInfoEntity, String str, RKConfConstants.RoomState roomState, RKConfConstants.AudioState audioState, RKConfConstants.VideoState videoState, RKConfConstants.ShareState shareState, RKConfConstants.MediaChannelState mediaChannelState, ConcurrentHashMap concurrentHashMap, CopyOnWriteArraySet copyOnWriteArraySet, CopyOnWriteArraySet copyOnWriteArraySet2, CopyOnWriteArraySet copyOnWriteArraySet3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = roomInfoEntity.roomId;
        }
        if ((i11 & 2) != 0) {
            roomState = roomInfoEntity.meetingStatus;
        }
        if ((i11 & 4) != 0) {
            audioState = roomInfoEntity.audioState;
        }
        if ((i11 & 8) != 0) {
            videoState = roomInfoEntity.videoState;
        }
        if ((i11 & 16) != 0) {
            shareState = roomInfoEntity.shareState;
        }
        if ((i11 & 32) != 0) {
            mediaChannelState = roomInfoEntity.mediaChannelState;
        }
        if ((i11 & 64) != 0) {
            concurrentHashMap = roomInfoEntity.members;
        }
        if ((i11 & 128) != 0) {
            copyOnWriteArraySet = roomInfoEntity.openAudioUsers;
        }
        if ((i11 & 256) != 0) {
            copyOnWriteArraySet2 = roomInfoEntity.openVideoUsers;
        }
        if ((i11 & 512) != 0) {
            copyOnWriteArraySet3 = roomInfoEntity.openShareUsers;
        }
        CopyOnWriteArraySet copyOnWriteArraySet4 = copyOnWriteArraySet2;
        CopyOnWriteArraySet copyOnWriteArraySet5 = copyOnWriteArraySet3;
        ConcurrentHashMap concurrentHashMap2 = concurrentHashMap;
        CopyOnWriteArraySet copyOnWriteArraySet6 = copyOnWriteArraySet;
        RKConfConstants.ShareState shareState2 = shareState;
        RKConfConstants.MediaChannelState mediaChannelState2 = mediaChannelState;
        return roomInfoEntity.copy(str, roomState, audioState, videoState, shareState2, mediaChannelState2, concurrentHashMap2, copyOnWriteArraySet6, copyOnWriteArraySet4, copyOnWriteArraySet5);
    }

    public final void clear$RKCloudConferenceEngine_release() {
        this.meetingStatus = RKConfConstants.RoomState.INIT;
        this.audioState = RKConfConstants.AudioState.MUTE;
        this.videoState = RKConfConstants.VideoState.CLOSE;
        this.shareState = RKConfConstants.ShareState.CLOSE;
        this.mediaChannelState = RKConfConstants.MediaChannelState.DISCONNECTED;
        this.members.clear();
        this.openAudioUsers.clear();
        this.openVideoUsers.clear();
        this.openShareUsers.clear();
    }

    public final String component1$RKCloudConferenceEngine_release() {
        return this.roomId;
    }

    public final CopyOnWriteArraySet<String> component10$RKCloudConferenceEngine_release() {
        return this.openShareUsers;
    }

    public final RKConfConstants.RoomState component2$RKCloudConferenceEngine_release() {
        return this.meetingStatus;
    }

    public final RKConfConstants.AudioState component3$RKCloudConferenceEngine_release() {
        return this.audioState;
    }

    public final RKConfConstants.VideoState component4$RKCloudConferenceEngine_release() {
        return this.videoState;
    }

    public final RKConfConstants.ShareState component5$RKCloudConferenceEngine_release() {
        return this.shareState;
    }

    public final RKConfConstants.MediaChannelState component6$RKCloudConferenceEngine_release() {
        return this.mediaChannelState;
    }

    public final ConcurrentHashMap<String, ConfUserEntity> component7$RKCloudConferenceEngine_release() {
        return this.members;
    }

    public final CopyOnWriteArraySet<String> component8$RKCloudConferenceEngine_release() {
        return this.openAudioUsers;
    }

    public final CopyOnWriteArraySet<String> component9$RKCloudConferenceEngine_release() {
        return this.openVideoUsers;
    }

    public final RoomInfoEntity copy(String roomId, RKConfConstants.RoomState roomState, RKConfConstants.AudioState audioState, RKConfConstants.VideoState videoState, RKConfConstants.ShareState shareState, RKConfConstants.MediaChannelState mediaChannelState, ConcurrentHashMap<String, ConfUserEntity> members, CopyOnWriteArraySet<String> openAudioUsers, CopyOnWriteArraySet<String> openVideoUsers, CopyOnWriteArraySet<String> openShareUsers) {
        C35645f0.m144276p(roomId, "roomId");
        C35645f0.m144276p(members, "members");
        C35645f0.m144276p(openAudioUsers, "openAudioUsers");
        C35645f0.m144276p(openVideoUsers, "openVideoUsers");
        C35645f0.m144276p(openShareUsers, "openShareUsers");
        return new RoomInfoEntity(roomId, roomState, audioState, videoState, shareState, mediaChannelState, members, openAudioUsers, openVideoUsers, openShareUsers);
    }

    public final void copyData$RKCloudConferenceEngine_release(RoomInfoEntity data) {
        C35645f0.m144276p(data, "data");
        this.roomId = data.roomId;
        this.meetingStatus = data.meetingStatus;
        this.audioState = data.audioState;
        this.videoState = data.videoState;
        this.shareState = data.shareState;
        this.mediaChannelState = data.mediaChannelState;
        this.members.putAll(data.members);
        this.openAudioUsers.addAll(data.openAudioUsers);
        this.openVideoUsers.addAll(data.openVideoUsers);
        this.openShareUsers.addAll(data.openShareUsers);
    }

    public final Set<String> getAudioConsumers() {
        return C35411r0.m143313f6(this.openAudioUsers);
    }

    public final RKConfConstants.AudioState getAudioState() {
        return this.audioState;
    }

    public final RKConfConstants.AudioState getAudioState$RKCloudConferenceEngine_release() {
        return this.audioState;
    }

    public final RKConfConstants.MediaChannelState getMediaChannelState() {
        return this.mediaChannelState;
    }

    public final RKConfConstants.MediaChannelState getMediaChannelState$RKCloudConferenceEngine_release() {
        return this.mediaChannelState;
    }

    public final RKConfConstants.RoomState getMeetingStatus$RKCloudConferenceEngine_release() {
        return this.meetingStatus;
    }

    public final List<ConfUserEntity> getMemberList() {
        Collection<ConfUserEntity> collectionValues = this.members.values();
        C35645f0.m144275o(collectionValues, "<get-values>(...)");
        return C35411r0.m143288a6(collectionValues);
    }

    public final Map<String, ConfUserEntity> getMemberMap() {
        return C35391k1.m142605D0(this.members);
    }

    public final ConcurrentHashMap<String, ConfUserEntity> getMembers$RKCloudConferenceEngine_release() {
        return this.members;
    }

    public final CopyOnWriteArraySet<String> getOpenAudioUsers$RKCloudConferenceEngine_release() {
        return this.openAudioUsers;
    }

    public final CopyOnWriteArraySet<String> getOpenShareUsers$RKCloudConferenceEngine_release() {
        return this.openShareUsers;
    }

    public final CopyOnWriteArraySet<String> getOpenVideoUsers$RKCloudConferenceEngine_release() {
        return this.openVideoUsers;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final String getRoomId$RKCloudConferenceEngine_release() {
        return this.roomId;
    }

    public final RKConfConstants.RoomState getRoomState() {
        return this.meetingStatus;
    }

    public final Set<String> getShareConsumers() {
        return C35411r0.m143313f6(this.openShareUsers);
    }

    public final RKConfConstants.ShareState getShareState() {
        return this.shareState;
    }

    public final RKConfConstants.ShareState getShareState$RKCloudConferenceEngine_release() {
        return this.shareState;
    }

    public final Set<String> getVideoConsumers() {
        return C35411r0.m143313f6(this.openVideoUsers);
    }

    public final RKConfConstants.VideoState getVideoState() {
        return this.videoState;
    }

    public final RKConfConstants.VideoState getVideoState$RKCloudConferenceEngine_release() {
        return this.videoState;
    }

    public int hashCode() {
        int iHashCode = this.roomId.hashCode() * 31;
        RKConfConstants.RoomState roomState = this.meetingStatus;
        int iHashCode2 = (iHashCode + (roomState == null ? 0 : roomState.hashCode())) * 31;
        RKConfConstants.AudioState audioState = this.audioState;
        int iHashCode3 = (iHashCode2 + (audioState == null ? 0 : audioState.hashCode())) * 31;
        RKConfConstants.VideoState videoState = this.videoState;
        int iHashCode4 = (iHashCode3 + (videoState == null ? 0 : videoState.hashCode())) * 31;
        RKConfConstants.ShareState shareState = this.shareState;
        int iHashCode5 = (iHashCode4 + (shareState == null ? 0 : shareState.hashCode())) * 31;
        RKConfConstants.MediaChannelState mediaChannelState = this.mediaChannelState;
        return ((((((((iHashCode5 + (mediaChannelState != null ? mediaChannelState.hashCode() : 0)) * 31) + this.members.hashCode()) * 31) + this.openAudioUsers.hashCode()) * 31) + this.openVideoUsers.hashCode()) * 31) + this.openShareUsers.hashCode();
    }

    public final void setAudioState$RKCloudConferenceEngine_release(RKConfConstants.AudioState audioState) {
        this.audioState = audioState;
    }

    public final void setMediaChannelState$RKCloudConferenceEngine_release(RKConfConstants.MediaChannelState mediaChannelState) {
        this.mediaChannelState = mediaChannelState;
    }

    public final void setMeetingStatus$RKCloudConferenceEngine_release(RKConfConstants.RoomState roomState) {
        this.meetingStatus = roomState;
    }

    public final void setRoomId$RKCloudConferenceEngine_release(String str) {
        C35645f0.m144276p(str, "<set-?>");
        this.roomId = str;
    }

    public final void setShareState$RKCloudConferenceEngine_release(RKConfConstants.ShareState shareState) {
        this.shareState = shareState;
    }

    public final void setVideoState$RKCloudConferenceEngine_release(RKConfConstants.VideoState videoState) {
        this.videoState = videoState;
    }

    public String toString() {
        return "RoomInfoEntity(roomId=" + this.roomId + ", meetingStatus=" + this.meetingStatus + ", audioState=" + this.audioState + ", videoState=" + this.videoState + ", shareState=" + this.shareState + ", mediaChannelState=" + this.mediaChannelState + ", members=" + this.members + ", openAudioUsers=" + this.openAudioUsers + ", openVideoUsers=" + this.openVideoUsers + ", openShareUsers=" + this.openShareUsers + ")";
    }

    public final void addMember$RKCloudConferenceEngine_release(ConfUserEntity user) {
        C35645f0.m144276p(user, "user");
        this.members.put(user.getUserId(), user);
    }

    public final ConfUserEntity getUserById(String userId) {
        C35645f0.m144276p(userId, "userId");
        return this.members.get(userId);
    }

    public final ConfUserEntity removeMember$RKCloudConferenceEngine_release(String userId) {
        C35645f0.m144276p(userId, "userId");
        return this.members.remove(userId);
    }

    public /* synthetic */ RoomInfoEntity(String str, RKConfConstants.RoomState roomState, RKConfConstants.AudioState audioState, RKConfConstants.VideoState videoState, RKConfConstants.ShareState shareState, RKConfConstants.MediaChannelState mediaChannelState, ConcurrentHashMap concurrentHashMap, CopyOnWriteArraySet copyOnWriteArraySet, CopyOnWriteArraySet copyOnWriteArraySet2, CopyOnWriteArraySet copyOnWriteArraySet3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? RKConfConstants.RoomState.INIT : roomState, (i11 & 4) != 0 ? RKConfConstants.AudioState.MUTE : audioState, (i11 & 8) != 0 ? RKConfConstants.VideoState.CLOSE : videoState, (i11 & 16) != 0 ? RKConfConstants.ShareState.CLOSE : shareState, (i11 & 32) != 0 ? RKConfConstants.MediaChannelState.DISCONNECTED : mediaChannelState, (i11 & 64) != 0 ? new ConcurrentHashMap() : concurrentHashMap, (i11 & 128) != 0 ? new CopyOnWriteArraySet() : copyOnWriteArraySet, (i11 & 256) != 0 ? new CopyOnWriteArraySet() : copyOnWriteArraySet2, (i11 & 512) != 0 ? new CopyOnWriteArraySet() : copyOnWriteArraySet3);
    }
}
