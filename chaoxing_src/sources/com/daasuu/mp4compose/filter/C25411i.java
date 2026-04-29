package com.daasuu.mp4compose.filter;

import android.content.res.Resources;
import android.opengl.GLES20;
import com.chaoxing.mobile.fanya.p229ui.TeacherCourseMangeActivity;
import java.util.HashMap;
import p606gv.C33413a;
import p696jv.C35222a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.daasuu.mp4compose.filter.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25411i {

    /* renamed from: i */
    public static final String f96854i = "sTexture";

    /* renamed from: j */
    public static final String f96855j = "attribute highp vec4 aPosition;\nattribute highp vec4 aTextureCoord;\nvarying highp vec2 vTextureCoord;\nvoid main() {\ngl_Position = aPosition;\nvTextureCoord = aTextureCoord.xy;\n}\n";

    /* renamed from: k */
    public static final String f96856k = "precision mediump float;\nvarying highp vec2 vTextureCoord;\nuniform lowp sampler2D sTexture;\nvoid main() {\ngl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n";

    /* renamed from: l */
    public static final float[] f96857l = {-1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f, -1.0f, -1.0f, 0.0f, 0.0f, 0.0f, 1.0f, -1.0f, 0.0f, 1.0f, 0.0f};

    /* renamed from: m */
    public static final int f96858m = 4;

    /* renamed from: n */
    public static final int f96859n = 3;

    /* renamed from: o */
    public static final int f96860o = 2;

    /* renamed from: p */
    public static final int f96861p = 20;

    /* renamed from: q */
    public static final int f96862q = 0;

    /* renamed from: r */
    public static final int f96863r = 12;

    /* renamed from: a */
    public final String f96864a;

    /* renamed from: b */
    public String f96865b;

    /* renamed from: c */
    public int f96866c;

    /* renamed from: d */
    public int f96867d;

    /* renamed from: e */
    public int f96868e;

    /* renamed from: f */
    public int f96869f;

    /* renamed from: g */
    public final HashMap<String, Integer> f96870g;

    /* renamed from: h */
    public float[] f96871h;

    public C25411i() {
        this(f96855j, f96856k);
    }

    /* renamed from: g */
    public void m103947g(float f11, float f12, float f13, float f14) {
        this.f96871h = new float[]{f11, f12, f13, f14};
    }

    public C25411i(Resources resources, int i11, int i12) {
        this(resources.getString(i11), resources.getString(i12));
    }

    /* renamed from: b */
    public float[] m103943b() {
        return this.f96871h;
    }

    /* renamed from: c */
    public final int m103944c(String str) {
        Integer num = this.f96870g.get(str);
        if (num != null) {
            return num.intValue();
        }
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.f96866c, str);
        if (iGlGetAttribLocation == -1) {
            iGlGetAttribLocation = GLES20.glGetUniformLocation(this.f96866c, str);
        }
        if (iGlGetAttribLocation != -1) {
            this.f96870g.put(str, Integer.valueOf(iGlGetAttribLocation));
            return iGlGetAttribLocation;
        }
        throw new IllegalStateException("Could not get attrib or uniform location for " + str);
    }

    /* renamed from: d */
    public final int m103945d() {
        return this.f96869f;
    }

    /* renamed from: f */
    public void mo103946f() {
        GLES20.glDeleteProgram(this.f96866c);
        this.f96866c = 0;
        GLES20.glDeleteShader(this.f96867d);
        this.f96867d = 0;
        GLES20.glDeleteShader(this.f96868e);
        this.f96868e = 0;
        GLES20.glDeleteBuffers(1, new int[]{this.f96869f}, 0);
        this.f96869f = 0;
        this.f96870g.clear();
    }

    /* renamed from: h */
    public void m103948h(String str) {
        this.f96865b = str;
    }

    /* renamed from: k */
    public final void m103950k() {
        GLES20.glUseProgram(this.f96866c);
    }

    public C25411i(String str, String str2) {
        this.f96870g = new HashMap<>();
        this.f96871h = new float[]{0.0f, 0.0f, 0.0f, 1.0f};
        this.f96864a = str;
        this.f96865b = str2;
    }

    /* renamed from: a */
    public void mo103942a(int i11, C33413a c33413a) {
        m103950k();
        GLES20.glBindBuffer(TeacherCourseMangeActivity.f44979D, this.f96869f);
        GLES20.glEnableVertexAttribArray(m103944c("aPosition"));
        GLES20.glVertexAttribPointer(m103944c("aPosition"), 3, 5126, false, 20, 0);
        GLES20.glEnableVertexAttribArray(m103944c("aTextureCoord"));
        GLES20.glVertexAttribPointer(m103944c("aTextureCoord"), 2, 5126, false, 20, 12);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, i11);
        GLES20.glUniform1i(m103944c(f96854i), 0);
        mo103902e();
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(m103944c("aPosition"));
        GLES20.glDisableVertexAttribArray(m103944c("aTextureCoord"));
        GLES20.glBindTexture(3553, 0);
        GLES20.glBindBuffer(TeacherCourseMangeActivity.f44979D, 0);
    }

    /* renamed from: j */
    public void mo103949j() {
        mo103946f();
        this.f96867d = C35222a.m140153d(this.f96864a, 35633);
        int iM140153d = C35222a.m140153d(this.f96865b, 35632);
        this.f96868e = iM140153d;
        this.f96866c = C35222a.m140152c(this.f96867d, iM140153d);
        this.f96869f = C35222a.m140151b(f96857l);
        m103944c("aPosition");
        m103944c("aTextureCoord");
        m103944c(f96854i);
    }

    /* renamed from: e */
    public void mo103902e() {
    }

    /* renamed from: i */
    public void mo103909i(int i11, int i12) {
    }
}
