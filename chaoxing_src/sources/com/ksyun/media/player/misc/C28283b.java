package com.ksyun.media.player.misc;

import android.annotation.TargetApi;
import android.media.MediaFormat;
import android.media.MediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.ksyun.media.player.misc.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28283b implements ITrackInfo {

    /* renamed from: a */
    private final MediaPlayer.TrackInfo f106732a;

    /* renamed from: a */
    public static C28283b[] m113679a(MediaPlayer mediaPlayer) {
        return m113680a(mediaPlayer.getTrackInfo());
    }

    @Override // com.ksyun.media.player.misc.ITrackInfo
    public int getTrackIndex() {
        return 0;
    }

    /* renamed from: a */
    private static C28283b[] m113680a(MediaPlayer.TrackInfo[] trackInfoArr) {
        if (trackInfoArr == null) {
            return null;
        }
        C28283b[] c28283bArr = new C28283b[trackInfoArr.length];
        for (int i11 = 0; i11 < trackInfoArr.length; i11++) {
            c28283bArr[i11] = new C28283b(trackInfoArr[i11]);
        }
        return c28283bArr;
    }

    @Override // com.ksyun.media.player.misc.ITrackInfo
    @TargetApi(19)
    public InterfaceC28284c getFormat() {
        MediaFormat format;
        MediaPlayer.TrackInfo trackInfo = this.f106732a;
        if (trackInfo == null || (format = trackInfo.getFormat()) == null) {
            return null;
        }
        return new C28282a(format);
    }

    @Override // com.ksyun.media.player.misc.ITrackInfo
    @TargetApi(16)
    public String getInfoInline() {
        MediaPlayer.TrackInfo trackInfo = this.f106732a;
        return trackInfo != null ? trackInfo.toString() : "null";
    }

    @Override // com.ksyun.media.player.misc.ITrackInfo
    @TargetApi(16)
    public String getLanguage() {
        MediaPlayer.TrackInfo trackInfo = this.f106732a;
        return trackInfo == null ? "und" : trackInfo.getLanguage();
    }

    @Override // com.ksyun.media.player.misc.ITrackInfo
    @TargetApi(16)
    public int getTrackType() {
        MediaPlayer.TrackInfo trackInfo = this.f106732a;
        if (trackInfo == null) {
            return 0;
        }
        return trackInfo.getTrackType();
    }

    @TargetApi(16)
    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append(getClass().getSimpleName());
        sb2.append('{');
        MediaPlayer.TrackInfo trackInfo = this.f106732a;
        if (trackInfo != null) {
            sb2.append(trackInfo.toString());
        } else {
            sb2.append("null");
        }
        sb2.append('}');
        return sb2.toString();
    }

    private C28283b(MediaPlayer.TrackInfo trackInfo) {
        this.f106732a = trackInfo;
    }
}
