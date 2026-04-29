package com.ksyun.media.streamer.filter.imgtex;

import android.opengl.GLES20;
import android.text.TextUtils;
import com.ksyun.media.streamer.framework.ImgTexFormat;
import com.ksyun.media.streamer.framework.ImgTexFrame;
import com.ksyun.media.streamer.framework.SinkPin;
import com.ksyun.media.streamer.util.CredtpWrapper;
import com.ksyun.media.streamer.util.gles.GLRender;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import javax.crypto.NoSuchPaddingException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class ImgEffectFilterBase extends ImgTexFilter {
    public static final int GRADIENT_FACTOR_TYPE_DOWN = 2;
    public static final int GRADIENT_FACTOR_TYPE_UP = 1;
    public static final int GRADIENT_FACTOR_TYPE_UP_DOWN = 3;
    public static final int GRADIENT_TYPE_1 = 1;
    public static final int GRADIENT_TYPE_2 = 2;

    /* renamed from: a */
    private static final String f107697a = "ImgEffectFilterBase";

    /* renamed from: b */
    private static final int f107698b = 20;

    /* renamed from: c */
    private String f107699c;

    /* renamed from: d */
    private String f107700d;

    /* renamed from: e */
    private float f107701e;

    /* renamed from: f */
    private float f107702f;

    /* renamed from: g */
    private int f107703g;

    /* renamed from: h */
    private float f107704h;

    /* renamed from: i */
    private float f107705i;

    /* renamed from: j */
    private float f107706j;

    /* renamed from: k */
    private float f107707k;

    /* renamed from: l */
    private int f107708l;

    /* renamed from: m */
    private int f107709m;

    /* renamed from: n */
    private String f107710n;

    /* renamed from: o */
    private int f107711o;

    /* renamed from: p */
    private Timer f107712p;

    /* renamed from: q */
    private TimerTask f107713q;

    /* renamed from: r */
    private int f107714r;

    /* renamed from: s */
    private boolean f107715s;

    /* renamed from: t */
    private Map<Integer, C28377a> f107716t;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.ksyun.media.streamer.filter.imgtex.ImgEffectFilterBase$a */
    public class C28377a {

        /* renamed from: b */
        String f107720b;

        /* renamed from: a */
        int[] f107719a = {-1};

        /* renamed from: c */
        int f107721c = -1;

        public C28377a(String str) {
            this.f107720b = str;
        }
    }

    public abstract float[] getGradientValue();

    public abstract int getVSinkPinNum();

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgTexFilter, com.ksyun.media.streamer.filter.imgtex.ImgTexFilterBase
    public void onDraw(ImgTexFrame[] imgTexFrameArr) {
        int i11 = 0;
        while (i11 < this.f107716t.size()) {
            int i12 = i11 + 1;
            if (imgTexFrameArr[i12] != null) {
                this.f107716t.get(Integer.valueOf(i11)).f107719a[0] = imgTexFrameArr[i12].textureId;
            }
            i11 = i12;
        }
        super.onDraw(imgTexFrameArr);
    }

    public void setFragment(int i11) throws InvalidKeySpecException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        String strM114501a = CredtpWrapper.m114499a().m114501a(i11);
        this.f107700d = strM114501a;
        init(this.f107699c, strM114501a);
    }

    public void setTimeInfoEffectDuration(long j11) {
        this.f107705i = j11;
        this.f107706j = ((int) j11) / 20;
    }

    /* renamed from: b */
    public static /* synthetic */ int m114267b(ImgEffectFilterBase imgEffectFilterBase) {
        int i11 = imgEffectFilterBase.f107714r;
        imgEffectFilterBase.f107714r = i11 + 1;
        return i11;
    }

    public int getGradientFactorType() {
        return this.f107708l;
    }

    public float getGradientFactorValue() {
        return this.f107707k;
    }

    public float getMAXGradientFactorValue() {
        return this.f107702f;
    }

    public SinkPin<ImgTexFrame> getVSinkPin(int i11) {
        return getSinkPin(i11 + 1);
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgTexFilter
    public void onDrawArraysPre() {
        int i11 = this.f107709m;
        if (i11 >= 0) {
            int i12 = this.f107711o;
            if (i12 == 1) {
                GLES20.glUniform1f(i11, getGradientValue()[0]);
            } else if (i12 == 2) {
                GLES20.glUniform2fv(i11, 1, getGradientValue(), 0);
            }
        }
        for (int i13 = 0; i13 < getVSinkPinNum(); i13++) {
            C28377a c28377a = this.f107716t.get(Integer.valueOf(i13));
            if (c28377a.f107721c >= 0) {
                GLES20.glActiveTexture(33986);
                GLES20.glBindTexture(3553, c28377a.f107719a[0]);
                GLES20.glUniform1i(c28377a.f107721c, 2);
            }
        }
        if (this.f107715s) {
            setGradientFactorValue(getGradientFactorValue() + this.f107704h);
            if (this.f107707k > this.f107702f) {
                this.f107707k = this.f107701e;
            }
        }
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgTexFilter
    public void onInitialized() {
        if (!TextUtils.isEmpty(this.f107710n)) {
            try {
                this.f107709m = getUniformLocation(this.f107710n);
            } catch (RuntimeException unused) {
            }
        }
        for (int i11 = 0; i11 < getVSinkPinNum(); i11++) {
            if (!TextUtils.isEmpty(this.f107710n)) {
                try {
                    C28377a c28377a = this.f107716t.get(Integer.valueOf(i11));
                    c28377a.f107721c = getUniformLocation(c28377a.f107720b);
                } catch (RuntimeException unused2) {
                }
            }
        }
    }

    public void setEffectAuto(boolean z11) {
        this.f107715s = z11;
    }

    public void setGradientFactorFrameCount(int i11) {
        this.f107703g = i11;
        this.f107704h = this.f107702f / i11;
    }

    public void setGradientFactorType(int i11) {
        this.f107708l = i11;
    }

    public void setGradientFactorValue(float f11) {
        this.f107707k = f11;
    }

    public void setGradientName(String str) {
        this.f107710n = str;
    }

    public void setGradientType(int i11) {
        this.f107711o = i11;
    }

    public void setMAXGradientFactorValue(float f11) {
        this.f107702f = f11;
    }

    public void setVertex(String str) {
        this.f107699c = str;
        init(str, this.f107700d);
    }

    public void startFilterTime() {
        final float f11 = this.f107702f / this.f107706j;
        this.f107714r = 0;
        this.f107713q = new TimerTask() { // from class: com.ksyun.media.streamer.filter.imgtex.ImgEffectFilterBase.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                ImgEffectFilterBase.this.setGradientFactorValue(r0.f107714r * f11);
                ImgEffectFilterBase.m114267b(ImgEffectFilterBase.this);
                if (ImgEffectFilterBase.this.f107714r >= ImgEffectFilterBase.this.f107706j) {
                    ImgEffectFilterBase.this.f107714r = 0;
                }
            }
        };
        Timer timer = new Timer();
        this.f107712p = timer;
        timer.schedule(this.f107713q, 0L, 20L);
    }

    public void stopFilterTime() {
        Timer timer = this.f107712p;
        if (timer != null) {
            timer.cancel();
            this.f107712p = null;
            setGradientFactorValue(0.0f);
            this.f107714r = 0;
        }
    }

    public ImgEffectFilterBase(GLRender gLRender) {
        super(gLRender);
        this.f107699c = "uniform mat4 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n    gl_Position = aPosition;\n    vTextureCoord = (uTexMatrix * aTextureCoord).xy;\n}\n";
        this.f107701e = 0.0f;
        this.f107702f = 1.0f;
        this.f107703g = 30;
        this.f107704h = 1.0f / 30;
        this.f107705i = 1000.0f;
        this.f107706j = 1000.0f / 20.0f;
        this.f107707k = 0.0f;
        this.f107708l = 1;
        this.f107709m = -1;
        this.f107711o = 1;
        int i11 = 0;
        this.f107715s = false;
        init("uniform mat4 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n    gl_Position = aPosition;\n    vTextureCoord = (uTexMatrix * aTextureCoord).xy;\n}\n", this.f107700d);
        this.f107716t = new LinkedHashMap();
        while (i11 < getVSinkPinNum()) {
            Map<Integer, C28377a> map = this.f107716t;
            Integer numValueOf = Integer.valueOf(i11);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("vTexture");
            i11++;
            sb2.append(String.valueOf(i11));
            map.put(numValueOf, new C28377a(sb2.toString()));
        }
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgTexFilter, com.ksyun.media.streamer.filter.imgtex.ImgFilterBase
    public int getSinkPinNum() {
        return getVSinkPinNum() + 1;
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgTexFilterBase
    public void onDisconnect(boolean z11) {
        super.onDisconnect(z11);
        this.f107707k = this.f107701e;
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgTexFilter
    public void onDrawArraysAfter() {
        GLES20.glActiveTexture(33986);
        GLES20.glBindTexture(3553, 0);
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgTexFilter, com.ksyun.media.streamer.filter.imgtex.ImgTexFilterBase
    public void onRelease() {
        super.onRelease();
        for (int i11 = 0; i11 < getVSinkPinNum(); i11++) {
            C28377a c28377a = this.f107716t.get(Integer.valueOf(i11));
            if (c28377a.f107721c >= 0) {
                GLES20.glDeleteTextures(1, c28377a.f107719a, 0);
                c28377a.f107719a[0] = -1;
            }
        }
    }

    public void setFragment(String str) {
        this.f107700d = str;
        init(this.f107699c, str);
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgTexFilter
    public void onFormatChanged(ImgTexFormat imgTexFormat) {
    }
}
