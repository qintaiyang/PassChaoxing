package com.ksyun.media.player.misc;

import android.text.TextUtils;
import com.ksyun.media.player.KSYMediaMeta;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class KSYTrackInfo implements ITrackInfo {
    private KSYMediaMeta.KSYStreamMeta mStreamMeta;
    private int mTrackType = 0;
    private int mTrackIndex = -1;

    @Override // com.ksyun.media.player.misc.ITrackInfo
    public InterfaceC28284c getFormat() {
        return new KSYMediaFormat(this.mStreamMeta);
    }

    @Override // com.ksyun.media.player.misc.ITrackInfo
    public String getInfoInline() {
        StringBuilder sb2 = new StringBuilder();
        int i11 = this.mTrackType;
        if (i11 == 1) {
            sb2.append("VIDEO");
            sb2.append(", ");
            sb2.append(this.mStreamMeta.getCodecShortNameInline());
            sb2.append(", ");
            sb2.append(this.mStreamMeta.getBitrateInline());
            sb2.append(", ");
            sb2.append(this.mStreamMeta.getResolutionInline());
        } else if (i11 == 2) {
            sb2.append("AUDIO");
            sb2.append(", ");
            sb2.append(this.mStreamMeta.getCodecShortNameInline());
            sb2.append(", ");
            sb2.append(this.mStreamMeta.getBitrateInline());
            sb2.append(", ");
            sb2.append(this.mStreamMeta.getSampleRateInline());
        } else if (i11 == 3) {
            sb2.append("TIMEDTEXT");
            sb2.append(", ");
            sb2.append(this.mStreamMeta.getCodecShortNameInline());
            sb2.append(",");
            sb2.append(this.mStreamMeta.mLanguage);
        } else if (i11 == 4) {
            sb2.append("SUBTITLE");
        } else if (i11 != 100) {
            sb2.append("UNKNOWN");
        } else {
            sb2.append("EXTERNAL_TIMEDTEXT");
            sb2.append(", ");
            sb2.append(this.mStreamMeta.getCodecShortNameInline());
            sb2.append(",");
            sb2.append(this.mStreamMeta.mLanguage);
        }
        return sb2.toString();
    }

    @Override // com.ksyun.media.player.misc.ITrackInfo
    public String getLanguage() {
        KSYMediaMeta.KSYStreamMeta kSYStreamMeta = this.mStreamMeta;
        return (kSYStreamMeta == null || TextUtils.isEmpty(kSYStreamMeta.mLanguage)) ? "und" : this.mStreamMeta.mLanguage;
    }

    @Override // com.ksyun.media.player.misc.ITrackInfo
    public int getTrackIndex() {
        return this.mTrackIndex;
    }

    @Override // com.ksyun.media.player.misc.ITrackInfo
    public int getTrackType() {
        return this.mTrackType;
    }

    public void setMediaMeta(KSYMediaMeta.KSYStreamMeta kSYStreamMeta) {
        this.mStreamMeta = kSYStreamMeta;
    }

    public void setTrackIndex(int i11) {
        this.mTrackIndex = i11;
    }

    public void setTrackType(int i11) {
        this.mTrackType = i11;
    }

    public String toString() {
        return getClass().getSimpleName() + '{' + getInfoInline() + C37850f.f139769d;
    }

    public KSYTrackInfo(KSYMediaMeta.KSYStreamMeta kSYStreamMeta) {
        this.mStreamMeta = kSYStreamMeta;
    }
}
