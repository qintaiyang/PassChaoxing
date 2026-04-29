package com.rkcloud.conferenceengine.constants;

import l10.C37298f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RKConfConstants {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum AudioState {
        OPEN(0),
        MUTE(1),
        BE_MUTED(2),
        NO_DEVICE(3);

        private final int value;

        public int getValue() {
            return this.value;
        }

        @Override // java.lang.Enum
        public String toString() {
            return String.format("AudioState{value=%d}", Integer.valueOf(this.value));
        }

        AudioState(int i11) {
            this.value = i11;
        }

        public static AudioState parse(int i11) {
            for (AudioState audioState : values()) {
                if (audioState.getValue() == i11) {
                    return audioState;
                }
            }
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum MediaChannelState {
        CONNECTED(0),
        DISCONNECTED(1);

        private final int value;

        public int getValue() {
            return this.value;
        }

        MediaChannelState(int i11) {
            this.value = i11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum OsType {
        android("android"),
        ios("ios"),
        webim("webim"),
        windows("windows"),
        mac("mac"),
        ipad("ipad"),
        apad("apad"),
        ohos("ohos");

        private final String value;

        public String getValue() {
            return this.value;
        }

        OsType(String str) {
            this.value = str;
        }

        public static OsType parse(String str) {
            for (OsType osType : values()) {
                if (osType.getValue().equalsIgnoreCase(str)) {
                    return osType;
                }
            }
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum RoomState {
        INIT("INIT", 1),
        STARTING("STARTING", 2),
        STARTED("STARTED", 3),
        INTERRUPTED("INTERRUPTED", 4),
        RESUME("RESUME", 8),
        CLOSE("CLOSE", 5),
        AUDIO_MUTE("AUDIO_MUTE", 6),
        AUDIO_UNMUTE("AUDIO_UNMUTE", 7);

        private final String name;
        private final int value;

        public String getName() {
            return this.name;
        }

        public int getValue() {
            return this.value;
        }

        @Override // java.lang.Enum
        public String toString() {
            return String.format("RoomState{name=%s, value=%d}", this.name, Integer.valueOf(this.value));
        }

        RoomState(String str, int i11) {
            this.name = str;
            this.value = i11;
        }

        public static RoomState parse(String str) {
            for (RoomState roomState : values()) {
                if (roomState.getName().equalsIgnoreCase(str)) {
                    return roomState;
                }
            }
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ShareState {
        OPEN(0),
        CLOSE(1);

        private final int value;

        public int getValue() {
            return this.value;
        }

        @Override // java.lang.Enum
        public String toString() {
            return String.format("ShareState{value=%d}", Integer.valueOf(this.value));
        }

        ShareState(int i11) {
            this.value = i11;
        }

        public static ShareState parse(int i11) {
            for (ShareState shareState : values()) {
                if (shareState.getValue() == i11) {
                    return shareState;
                }
            }
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum UserState {
        JOIN(C37298f.f137674h, 1),
        LEAVE(C37298f.f137675i, 2),
        PUBLISH_AUDIO(C37298f.f137676j, 3),
        UNPUBLISH_AUDIO(C37298f.f137679m, 6),
        PUBLISH_VIDEO_CAMERA(C37298f.f137677k, 4),
        UNPUBLISH_VIDEO_CAMERA(C37298f.f137680n, 7),
        PUBLISH_VIDEO_SHARE(C37298f.f137678l, 5),
        UNPUBLISH_VIDEO_SHARE(C37298f.f137681o, 8),
        AUDIO_MUTE("audioMute", 9),
        AUDIO_UNMUTE("audioUnMute", 10),
        AUDIO_BEMUTE("audioBeMute", 11),
        AUDIO_BEUNMUTE("audioBeUnMute", 12),
        VIDEO_MUTE("videoMute", 13),
        VIDEO_UNMUTE("videoUnMute", 14),
        VIDEO_BEUNMUTE("videoBeUnMute", 16),
        VIDEO_BEMUTE("videoBeMute", 15),
        BEKICKOUT("beKickout", 17);

        private final String name;
        private final int value;

        public String getName() {
            return this.name;
        }

        public int getValue() {
            return this.value;
        }

        @Override // java.lang.Enum
        public String toString() {
            return String.format("UserState{name=%s, value=%d}", this.name, Integer.valueOf(this.value));
        }

        UserState(String str, int i11) {
            this.name = str;
            this.value = i11;
        }

        public static UserState parse(String str) {
            for (UserState userState : values()) {
                if (userState.getName().equalsIgnoreCase(str)) {
                    return userState;
                }
            }
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum VideoState {
        OPEN(0),
        CLOSE(1),
        BE_CLOSED(2),
        NO_DEVICE(3);

        private final int value;

        public int getValue() {
            return this.value;
        }

        @Override // java.lang.Enum
        public String toString() {
            return String.format("VideoState{value=%d}", Integer.valueOf(this.value));
        }

        VideoState(int i11) {
            this.value = i11;
        }

        public static VideoState parse(int i11) {
            for (VideoState videoState : values()) {
                if (videoState.getValue() == i11) {
                    return videoState;
                }
            }
            return null;
        }
    }
}
