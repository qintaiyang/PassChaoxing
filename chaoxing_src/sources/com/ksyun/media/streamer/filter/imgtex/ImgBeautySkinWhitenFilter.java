package com.ksyun.media.streamer.filter.imgtex;

import android.opengl.GLES20;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.chaoxing.mobile.group.p230ui.OneKeyOperationActivity;
import com.ksyun.media.streamer.framework.ImgTexFormat;
import com.ksyun.media.streamer.util.gles.GLRender;
import com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects.AR_DO;
import com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects.REF_AR_DO;
import java.nio.ByteBuffer;
import org.joda.time.DateTimeConstants;
import p501d1.C32362k;
import p501d1.C32365n;
import p501d1.InterfaceC32369r;
import p732l3.C37313d;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ImgBeautySkinWhitenFilter extends ImgTexFilter {

    /* renamed from: a */
    byte[] f107659a;

    /* renamed from: b */
    int[] f107660b;

    /* renamed from: c */
    int[] f107661c;

    /* renamed from: d */
    private int f107662d;

    /* renamed from: e */
    private int[] f107663e;

    /* renamed from: f */
    private ImgTexFormat f107664f;

    public ImgBeautySkinWhitenFilter(GLRender gLRender) {
        super(gLRender, "uniform mat4 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n    gl_Position = aPosition;\n    vTextureCoord = (uTexMatrix * aTextureCoord).xy;\n}\n", 4);
        this.f107663e = new int[]{-1};
        this.f107659a = new byte[1024];
        this.f107660b = new int[]{95, 95, 96, 97, 97, 98, 99, 99, 100, 101, 101, 102, 103, 104, 104, 105, 106, 106, 107, 108, 108, 109, 110, 111, 111, 112, 113, 113, 114, 115, 115, 116, 117, 117, 118, 119, 120, 120, 121, 122, 122, 123, InterfaceC32369r.f125218l0, InterfaceC32369r.f125218l0, 125, 126, 127, 127, 128, InterfaceC32369r.f125233q0, InterfaceC32369r.f125233q0, 130, 131, 131, InterfaceC32369r.f125242t0, 133, 133, 134, 135, InterfaceC32369r.f125245u0, InterfaceC32369r.f125245u0, 137, 138, 138, InterfaceC32369r.f125248v0, 140, 140, 141, InterfaceC32369r.f125250w0, InterfaceC32369r.f125252x0, InterfaceC32369r.f125252x0, 144, 145, 145, 146, InterfaceC32369r.f125133A0, InterfaceC32369r.f125133A0, 148, InterfaceC32369r.f125137C0, InterfaceC32369r.f125137C0, 150, InterfaceC32369r.f125141E0, 152, 152, 153, InterfaceC32369r.f125147H0, InterfaceC32369r.f125147H0, InterfaceC32369r.f125149I0, InterfaceC32369r.f125151J0, InterfaceC32369r.f125151J0, 157, InterfaceC32369r.f125155L0, InterfaceC32369r.f125157M0, InterfaceC32369r.f125157M0, 160, 161, 161, 162, InterfaceC32369r.f125165Q0, InterfaceC32369r.f125165Q0, InterfaceC32369r.f125167R0, InterfaceC32369r.f125169S0, InterfaceC32369r.f125169S0, InterfaceC32369r.f125171T0, 167, DateTimeConstants.HOURS_PER_WEEK, DateTimeConstants.HOURS_PER_WEEK, InterfaceC32369r.f125175V0, InterfaceC32369r.f125177W0, InterfaceC32369r.f125177W0, InterfaceC32369r.f125179X0, InterfaceC32369r.f125181Y0, InterfaceC32369r.f125181Y0, InterfaceC32369r.f125183Z0, InterfaceC32369r.f125186a1, InterfaceC32369r.f125189b1, InterfaceC32369r.f125189b1, InterfaceC32369r.f125192c1, InterfaceC32369r.f125195d1, InterfaceC32369r.f125195d1, InterfaceC32369r.f125198e1, InterfaceC32369r.f125201f1, InterfaceC32369r.f125201f1, 180, InterfaceC32369r.f125207h1, InterfaceC32369r.f125207h1, InterfaceC32369r.f125210i1, InterfaceC32369r.f125213j1, InterfaceC32369r.f125216k1, InterfaceC32369r.f125216k1, 185, 186, 186, InterfaceC32369r.f125222m1, 188, 188, 189, InterfaceC32369r.f125225n1, InterfaceC32369r.f125228o1, InterfaceC32369r.f125228o1, 192, 193, 193, InterfaceC32369r.f125237r1, InterfaceC32369r.f125240s1, InterfaceC32369r.f125240s1, C32362k.f125020i, 197, 197, 198, InterfaceC32369r.f125246u1, 200, 200, 201, 202, 202, 203, 204, 204, 205, 206, 207, 207, 208, 209, 209, 210, 211, 211, 212, 213, 213, 214, 215, 216, 216, 217, 218, 218, 219, 220, 220, 221, 222, 223, 223, 224, 225, 225, REF_AR_DO._TAG, AR_DO._TAG, AR_DO._TAG, 228, 229, 229, 230, 231, 232, 232, 233, 234, 234, 235, 236, 236, 237, 238, 239, 239, 240, 241, 241, OneKeyOperationActivity.f53343q, 243, 243, IjkMediaMeta.FF_PROFILE_H264_HIGH_444_PREDICTIVE, 245, 245, 246, C32365n.f125065l, C32365n.f125066m, C32365n.f125066m, C37313d.f137844j, 250, 250, C32365n.f125067n, C32365n.f125068o, C32365n.f125068o, 253, 254, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255};
        this.f107661c = new int[]{0, 0, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 5, 5, 5, 6, 6, 6, 7, 7, 8, 8, 8, 9, 9, 10, 10, 10, 11, 11, 11, 12, 12, 13, 13, 13, 14, 14, 14, 15, 15, 16, 16, 16, 17, 17, 17, 18, 18, 18, 19, 19, 20, 20, 20, 21, 21, 21, 22, 22, 23, 23, 23, 24, 24, 24, 25, 25, 25, 25, 26, 26, 27, 27, 28, 28, 28, 28, 29, 29, 30, 29, 31, 31, 31, 31, 32, 32, 33, 33, 34, 34, 34, 34, 35, 35, 36, 36, 37, 37, 37, 38, 38, 39, 39, 39, 40, 40, 40, 41, 42, 42, 43, 43, 44, 44, 45, 45, 45, 46, 47, 47, 48, 48, 49, 50, 51, 51, 52, 52, 53, 53, 54, 55, 55, 56, 57, 57, 58, 59, 60, 60, 61, 62, 63, 63, 64, 65, 66, 67, 68, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 88, 89, 90, 91, 93, 94, 95, 96, 97, 98, 100, 101, 103, 104, 105, 107, 108, 110, 111, 113, 115, 116, 118, 119, 120, 122, 123, 125, 127, 128, 130, InterfaceC32369r.f125242t0, 134, 135, 137, InterfaceC32369r.f125248v0, 141, InterfaceC32369r.f125252x0, 144, 146, 148, 150, 152, InterfaceC32369r.f125147H0, InterfaceC32369r.f125151J0, InterfaceC32369r.f125155L0, 160, InterfaceC32369r.f125165Q0, InterfaceC32369r.f125169S0, 167, InterfaceC32369r.f125175V0, InterfaceC32369r.f125179X0, InterfaceC32369r.f125183Z0, InterfaceC32369r.f125189b1, InterfaceC32369r.f125198e1, 180, InterfaceC32369r.f125210i1, 185, InterfaceC32369r.f125222m1, 189, 192, InterfaceC32369r.f125237r1, 197, InterfaceC32369r.f125246u1, 201, 204, 206, 209, 211, 214, 216, 219, 221, 224, REF_AR_DO._TAG, 229, 232, 234, 236, 239, 241, 245, C32365n.f125065l, 250, C32365n.f125068o, 255};
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgTexFilter
    public void onDrawArraysAfter() {
        if (this.f107663e[0] != -1) {
            GLES20.glActiveTexture(33987);
            GLES20.glBindTexture(3553, 0);
            GLES20.glActiveTexture(33984);
        }
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgTexFilter
    public void onDrawArraysPre() {
        if (this.f107663e[0] != -1) {
            GLES20.glActiveTexture(33987);
            GLES20.glBindTexture(3553, this.f107663e[0]);
            GLES20.glUniform1i(this.f107662d, 3);
        }
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgTexFilter
    public void onFormatChanged(ImgTexFormat imgTexFormat) {
        this.f107664f = imgTexFormat;
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgTexFilter
    public void onInitialized() {
        this.f107662d = getUniformLocation("curve");
        int uniformLocation = getUniformLocation("texelWidthOffset");
        int uniformLocation2 = getUniformLocation("texelHeightOffset");
        if (this.f107662d >= 0) {
            GLES20.glUniform1f(uniformLocation, 1.0f / this.f107664f.width);
            GLES20.glUniform1f(uniformLocation2, 1.0f / this.f107664f.height);
            GLES20.glActiveTexture(33987);
            GLES20.glGenTextures(1, this.f107663e, 0);
            GLES20.glBindTexture(3553, this.f107663e[0]);
            GLES20.glTexParameterf(3553, BmLocated.HALF_RIGHT_BOTTOM, 9729.0f);
            GLES20.glTexParameterf(3553, 10241, 9729.0f);
            GLES20.glTexParameterf(3553, 10242, 33071.0f);
            GLES20.glTexParameterf(3553, 10243, 33071.0f);
            for (int i11 = 0; i11 < 256; i11++) {
                byte[] bArr = this.f107659a;
                int i12 = i11 * 4;
                int i13 = this.f107660b[i11];
                bArr[i12] = (byte) i13;
                bArr[i12 + 1] = (byte) i13;
                bArr[i12 + 2] = (byte) this.f107661c[i11];
                bArr[i12 + 3] = -1;
            }
            GLES20.glTexImage2D(3553, 0, 6408, 256, 1, 0, 6408, 5121, ByteBuffer.wrap(this.f107659a));
        }
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgTexFilter, com.ksyun.media.streamer.filter.imgtex.ImgTexFilterBase
    public void onRelease() {
        super.onRelease();
        GLES20.glDeleteTextures(1, this.f107663e, 0);
        this.f107663e[0] = -1;
    }
}
