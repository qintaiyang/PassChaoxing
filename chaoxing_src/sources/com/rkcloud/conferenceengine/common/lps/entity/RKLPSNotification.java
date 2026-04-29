package com.rkcloud.conferenceengine.common.lps.entity;

import android.text.TextUtils;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.util.ArrayList;
import java.util.List;
import l00.InterfaceC37290b;
import l10.C37298f;
import org.json.JSONArray;
import org.json.JSONObject;
import p00.C38853a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RKLPSNotification {

    /* renamed from: a */
    public JSONObject f113473a;

    /* renamed from: b */
    public NotificationType f113474b;

    /* renamed from: c */
    public String f113475c;

    /* renamed from: d */
    public String f113476d;

    /* renamed from: e */
    public String f113477e;

    /* renamed from: f */
    public String f113478f;

    /* renamed from: h */
    public int f113480h;

    /* renamed from: i */
    public String f113481i;

    /* renamed from: j */
    public String f113482j;

    /* renamed from: k */
    public final InterfaceC37290b f113483k;

    /* renamed from: g */
    public boolean f113479g = false;

    /* renamed from: l */
    public final List f113484l = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum NotificationType {
        DEFAULT(0),
        MUTE_AUDIO(1),
        UNMUTE_AUDIO(2),
        BEMUTE_AUDIO(3),
        BEUNMUTE_AUDIO(4),
        MUTE_VIDEO(5),
        UNMUTE_VIDEO(6),
        BEMUTE_VIDEO(7),
        BEUNMUTE_VIDEO(8),
        BEKICKOUT(9),
        MUTE_ROOM(10),
        UNMUTE_ROOM(11),
        CLOSE_ROOM(12),
        REPEAT_LOGIN(13),
        NETWORK_QUALITY(20);

        private final int value;

        public int getValue() {
            return this.value;
        }

        @Override // java.lang.Enum
        public String toString() {
            return String.format("NotificationType{value=%d}", Integer.valueOf(this.value));
        }

        NotificationType(int i11) {
            this.value = i11;
        }

        public static NotificationType parse(int i11) {
            for (NotificationType notificationType : values()) {
                if (notificationType.getValue() == i11) {
                    return notificationType;
                }
            }
            return null;
        }
    }

    /* renamed from: b */
    public String m121120b() {
        return this.f113478f;
    }

    /* renamed from: c */
    public void m121121c(String str) {
        this.f113476d = str;
    }

    /* renamed from: d */
    public final void m121122d(boolean z11) {
        if (1 == this.f113480h) {
            if (this.f113477e.equals(this.f113478f)) {
                this.f113474b = z11 ? NotificationType.MUTE_AUDIO : NotificationType.MUTE_VIDEO;
                this.f113481i = z11 ? "audioMute" : "videoMute";
                return;
            } else {
                this.f113474b = z11 ? NotificationType.BEMUTE_AUDIO : NotificationType.BEMUTE_VIDEO;
                this.f113481i = z11 ? "audioBeMute" : "videoBeMute";
                return;
            }
        }
        if (this.f113477e.equals(this.f113478f)) {
            this.f113474b = z11 ? NotificationType.UNMUTE_AUDIO : NotificationType.UNMUTE_VIDEO;
            this.f113481i = z11 ? "audioUnMute" : "videoUnMute";
        } else {
            this.f113474b = z11 ? NotificationType.BEUNMUTE_AUDIO : NotificationType.BEUNMUTE_VIDEO;
            this.f113481i = z11 ? "audioBeUnMute" : "videoBeUnMute";
        }
    }

    /* renamed from: e */
    public List m121123e() {
        return this.f113484l;
    }

    /* renamed from: f */
    public NotificationType m121124f() {
        return this.f113474b;
    }

    /* renamed from: g */
    public String m121125g() {
        return this.f113477e;
    }

    /* renamed from: h */
    public String m121126h() {
        return this.f113482j;
    }

    /* renamed from: i */
    public String m121127i() {
        return this.f113476d;
    }

    /* renamed from: j */
    public boolean m121128j() {
        return this.f113479g;
    }

    public String toString() {
        return "RKLPSNotification{notificationType=" + this.f113474b + ", notificationName='" + this.f113475c + "', roomId='" + this.f113476d + "', optUid='" + this.f113477e + "', beOptUid='" + this.f113478f + "', isRoomStateNotification=" + this.f113479g + ", status=" + this.f113480h + ", strType='" + this.f113481i + "', receiver='" + this.f113482j + "', networkList=" + this.f113484l + '}';
    }

    public RKLPSNotification(InterfaceC37290b interfaceC37290b) {
        this.f113483k = interfaceC37290b;
    }

    /* renamed from: a */
    public RKLPSNotification m121119a(String str, JSONObject jSONObject) {
        RKLPSNotification rKLPSNotification = new RKLPSNotification(this.f113483k);
        rKLPSNotification.f113473a = jSONObject;
        rKLPSNotification.f113482j = str;
        try {
            String strOptString = jSONObject.optString("event", "");
            if (TextUtils.isEmpty(strOptString)) {
                this.f113483k.mo153256b("RKLPSNotification", "parseMsgData--msgdata format error, it doesn't contains event field or event value is empty. ");
                return null;
            }
            rKLPSNotification.f113475c = strOptString;
            if (jSONObject.has("roomID")) {
                rKLPSNotification.f113476d = jSONObject.getString("roomID");
            }
            if (jSONObject.has("opt")) {
                rKLPSNotification.f113477e = jSONObject.getString("opt");
            }
            if (jSONObject.has("uid")) {
                rKLPSNotification.f113478f = jSONObject.getString("uid");
            }
            if (jSONObject.has("status")) {
                rKLPSNotification.f113480h = jSONObject.getInt("status");
            }
            if (strOptString.equalsIgnoreCase("networkQuality")) {
                rKLPSNotification.f113474b = NotificationType.NETWORK_QUALITY;
                if (jSONObject.has("users")) {
                    JSONArray jSONArray = jSONObject.getJSONArray("users");
                    for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i11);
                        rKLPSNotification.f113484l.add(new C38853a(jSONObject2.getString("uid"), jSONObject2.getInt(MapBundleKey.MapObjKey.OBJ_TEXT), jSONObject2.getInt("rx")));
                    }
                }
            } else {
                if (strOptString.equalsIgnoreCase("RepeatLogin")) {
                    rKLPSNotification.f113474b = NotificationType.REPEAT_LOGIN;
                    rKLPSNotification.f113481i = C37298f.f137682p;
                    return rKLPSNotification;
                }
                if (strOptString.equalsIgnoreCase("MuteAudio")) {
                    rKLPSNotification.m121122d(true);
                    return rKLPSNotification;
                }
                if (strOptString.equalsIgnoreCase("MuteVideo")) {
                    rKLPSNotification.m121122d(false);
                    return rKLPSNotification;
                }
                if (strOptString.equalsIgnoreCase("MuteRoom")) {
                    rKLPSNotification.f113479g = true;
                    if (1 == rKLPSNotification.f113480h) {
                        rKLPSNotification.f113474b = NotificationType.MUTE_ROOM;
                        rKLPSNotification.f113481i = "roomMute";
                        return rKLPSNotification;
                    }
                    rKLPSNotification.f113474b = NotificationType.UNMUTE_ROOM;
                    rKLPSNotification.f113481i = "roomUnMute";
                    return rKLPSNotification;
                }
                if (strOptString.equalsIgnoreCase("CloseRoom")) {
                    rKLPSNotification.f113474b = NotificationType.CLOSE_ROOM;
                    rKLPSNotification.f113481i = "roomClose";
                    rKLPSNotification.f113479g = true;
                    return rKLPSNotification;
                }
                if (strOptString.equalsIgnoreCase("KickOut")) {
                    rKLPSNotification.f113474b = NotificationType.BEKICKOUT;
                    rKLPSNotification.f113481i = "kickout";
                }
            }
            return rKLPSNotification;
        } catch (Exception e11) {
            this.f113483k.mo153257b("RKLPSNotification", "parseMsgData--parse data exception. ", e11);
            return null;
        }
    }
}
