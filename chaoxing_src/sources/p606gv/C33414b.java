package p606gv;

import android.opengl.GLES20;
import com.chaoxing.mobile.fanya.p229ui.TeacherCourseMangeActivity;
import com.daasuu.mp4compose.filter.C25411i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: gv.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33414b extends C25411i {

    /* renamed from: t */
    public static final int f128039t = 36197;

    /* renamed from: u */
    public static final String f128040u = "uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nuniform float uCRatio;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying highp vec2 vTextureCoord;\nvoid main() {\nvec4 scaledPos = aPosition;\nscaledPos.x = scaledPos.x * uCRatio;\ngl_Position = uMVPMatrix * scaledPos;\nvTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n";

    /* renamed from: s */
    public final int f128041s;

    public C33414b(int i11) {
        super("uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nuniform float uCRatio;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying highp vec2 vTextureCoord;\nvoid main() {\nvec4 scaledPos = aPosition;\nscaledPos.x = scaledPos.x * uCRatio;\ngl_Position = uMVPMatrix * scaledPos;\nvTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n", m135358l(i11));
        this.f128041s = i11;
    }

    /* renamed from: l */
    public static String m135358l(int i11) {
        if (i11 != 36197) {
            return C25411i.f96856k;
        }
        return "#extension GL_OES_EGL_image_external : require\n" + C25411i.f96856k.replace("sampler2D", "samplerExternalOES");
    }

    @Override // com.daasuu.mp4compose.filter.C25411i
    /* renamed from: j */
    public void mo103949j() {
        super.mo103949j();
        m103944c("uMVPMatrix");
        m103944c("uSTMatrix");
        m103944c("uCRatio");
        m103944c("aPosition");
        m103944c("aTextureCoord");
    }

    /* renamed from: m */
    public void m135359m(int i11, float[] fArr, float[] fArr2, float f11) {
        m103950k();
        GLES20.glUniformMatrix4fv(m103944c("uMVPMatrix"), 1, false, fArr, 0);
        GLES20.glUniformMatrix4fv(m103944c("uSTMatrix"), 1, false, fArr2, 0);
        GLES20.glUniform1f(m103944c("uCRatio"), f11);
        GLES20.glBindBuffer(TeacherCourseMangeActivity.f44979D, m103945d());
        GLES20.glEnableVertexAttribArray(m103944c("aPosition"));
        GLES20.glVertexAttribPointer(m103944c("aPosition"), 3, 5126, false, 20, 0);
        GLES20.glEnableVertexAttribArray(m103944c("aTextureCoord"));
        GLES20.glVertexAttribPointer(m103944c("aTextureCoord"), 2, 5126, false, 20, 12);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(this.f128041s, i11);
        GLES20.glUniform1i(m103944c(C25411i.f96854i), 0);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(m103944c("aPosition"));
        GLES20.glDisableVertexAttribArray(m103944c("aTextureCoord"));
        GLES20.glBindBuffer(TeacherCourseMangeActivity.f44979D, 0);
        GLES20.glBindTexture(3553, 0);
    }
}
