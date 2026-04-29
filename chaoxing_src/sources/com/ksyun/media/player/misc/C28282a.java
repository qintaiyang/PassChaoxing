package com.ksyun.media.player.misc;

import android.annotation.TargetApi;
import android.media.MediaFormat;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.ksyun.media.player.misc.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28282a implements InterfaceC28284c {

    /* renamed from: d */
    private final MediaFormat f106731d;

    @Override // com.ksyun.media.player.misc.InterfaceC28284c
    @TargetApi(16)
    public int getInteger(String str) {
        MediaFormat mediaFormat = this.f106731d;
        if (mediaFormat == null) {
            return 0;
        }
        return mediaFormat.getInteger(str);
    }

    @Override // com.ksyun.media.player.misc.InterfaceC28284c
    @TargetApi(16)
    public String getString(String str) {
        MediaFormat mediaFormat = this.f106731d;
        if (mediaFormat == null) {
            return null;
        }
        return mediaFormat.getString(str);
    }

    @TargetApi(16)
    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append(getClass().getName());
        sb2.append('{');
        MediaFormat mediaFormat = this.f106731d;
        if (mediaFormat != null) {
            sb2.append(mediaFormat.toString());
        } else {
            sb2.append("null");
        }
        sb2.append('}');
        return sb2.toString();
    }

    public C28282a(MediaFormat mediaFormat) {
        this.f106731d = mediaFormat;
    }
}
