package io.agora.musiccontentcenter;

import io.agora.base.internal.CalledByNative;
import java.util.Arrays;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class Music {
    public ClimaxSegment[] climaxSegments;
    public int durationS;
    public int[] lyricTypes;
    public MvProperty[] mvProperties;
    public String name;
    public int pitchType;
    public String poster;
    public String releaseTime;
    public String singer;
    public long songCode;
    public int type;

    public Music() {
    }

    @CalledByNative
    public Music(long songCode, String name, String singer, String poster, String releaseTime, int type, int pitchType, int durationS, int[] lyricTypes, MvProperty[] mvProperties, ClimaxSegment[] climaxSegments) {
        this.songCode = songCode;
        this.name = name;
        this.singer = singer;
        this.poster = poster;
        this.releaseTime = releaseTime;
        this.type = type;
        this.pitchType = pitchType;
        this.durationS = durationS;
        this.lyricTypes = lyricTypes;
        this.mvProperties = mvProperties;
        this.climaxSegments = climaxSegments;
    }

    @CalledByNative
    public ClimaxSegment[] getClimaxSegments() {
        return this.climaxSegments;
    }

    @CalledByNative
    public int getDurationS() {
        return this.durationS;
    }

    @CalledByNative
    public int[] getLyricTypes() {
        return this.lyricTypes;
    }

    @CalledByNative
    public MvProperty[] getMvProperties() {
        return this.mvProperties;
    }

    @CalledByNative
    public String getName() {
        return this.name;
    }

    @CalledByNative
    public int getPitchType() {
        return this.pitchType;
    }

    @CalledByNative
    public String getPoster() {
        return this.poster;
    }

    @CalledByNative
    public String getReleaseTime() {
        return this.releaseTime;
    }

    @CalledByNative
    public String getSinger() {
        return this.singer;
    }

    @CalledByNative
    public long getSongCode() {
        return this.songCode;
    }

    @CalledByNative
    public int getType() {
        return this.type;
    }

    public String toString() {
        return "Music{songCode=" + this.songCode + ", name='" + this.name + "', singer='" + this.singer + "', poster='" + this.poster + "', releaseTime='" + this.releaseTime + "', type=" + this.type + ", pitchType=" + this.pitchType + ", durationS=" + this.durationS + ", lyricTypes=" + Arrays.toString(this.lyricTypes) + ", mvProperties=" + Arrays.toString(this.mvProperties) + ", climaxSegments=" + Arrays.toString(this.climaxSegments) + '}';
    }
}
