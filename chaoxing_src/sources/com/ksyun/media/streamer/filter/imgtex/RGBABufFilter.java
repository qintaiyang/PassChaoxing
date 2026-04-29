package com.ksyun.media.streamer.filter.imgtex;

import com.ksyun.media.streamer.util.gles.GLRender;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class RGBABufFilter extends ImgTexBufFilter {

    /* renamed from: a */
    private static final String f107832a = "RGBABufFilter";

    public RGBABufFilter(GLRender gLRender) {
        super(gLRender, 5);
    }

    public abstract ByteBuffer doFilter(ByteBuffer byteBuffer, int i11, int i12, int i13);

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgTexBufFilter
    public ByteBuffer doFilter(ByteBuffer byteBuffer, int[] iArr, int i11, int i12) {
        return doFilter(byteBuffer, iArr[0], i11, i12);
    }

    public abstract void onSizeChanged(int i11, int i12, int i13);

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgTexBufFilter
    public void onSizeChanged(int[] iArr, int i11, int i12) {
        onSizeChanged(iArr[0], i11, i12);
    }
}
