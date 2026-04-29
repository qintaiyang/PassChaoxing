package p1079xa;

import com.chaoxing.mobile.fanya.p229ui.TeacherCourseMangeActivity;
import java.nio.ByteBuffer;
import javax.microedition.khronos.opengles.GL10;
import javax.microedition.khronos.opengles.GL11;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xa.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41354k extends AbstractC41348e {

    /* renamed from: g */
    public static final int f150308g = 1;

    /* renamed from: b */
    public int f150309b = 0;

    /* renamed from: c */
    public int f150310c;

    /* renamed from: d */
    public int f150311d;

    /* renamed from: e */
    public ByteBuffer f150312e;

    /* renamed from: f */
    public ByteBuffer f150313f;

    @Override // p1079xa.AbstractC41348e
    /* renamed from: b */
    public boolean mo167383b() {
        return (this.f150309b & 1) == 1;
    }

    @Override // p1079xa.AbstractC41348e
    /* renamed from: d */
    public void mo167385d(GL10 gl2) {
        int[] iArr = new int[2];
        ((GL11) gl2).glGenBuffers(2, iArr, 0);
        this.f150310c = iArr[0];
        this.f150311d = iArr[1];
    }

    @Override // p1079xa.AbstractC41348e
    /* renamed from: e */
    public void mo167386e(GL10 gl2) {
        ByteBuffer byteBuffer;
        ByteBuffer byteBuffer2 = this.f150312e;
        if (byteBuffer2 != null && (byteBuffer = this.f150313f) != null) {
            m167452i(gl2, byteBuffer2, byteBuffer);
            this.f150312e = null;
            this.f150313f = null;
            this.f150309b &= -2;
            return;
        }
        throw new IllegalStateException(getClass().getSimpleName() + "#setVertexBuff() and " + getClass().getSimpleName() + "#setVertexIndexBuff() should be called.");
    }

    /* renamed from: f */
    public void m167449f(ByteBuffer vertexBuff, ByteBuffer indexBuff) {
        int i11 = this.f150309b;
        if ((i11 & 1) == 1) {
            throw new IllegalStateException("Wait for the other VBO loading.");
        }
        this.f150312e = vertexBuff;
        this.f150313f = indexBuff;
        this.f150309b = i11 | 1;
    }

    /* renamed from: g */
    public int m167450g() {
        return this.f150311d;
    }

    /* renamed from: h */
    public int m167451h() {
        return this.f150310c;
    }

    /* renamed from: i */
    public void m167452i(GL10 gl2, ByteBuffer vertex, ByteBuffer index) {
        GL11 gl11 = (GL11) gl2;
        gl11.glBindBuffer(TeacherCourseMangeActivity.f44979D, this.f150310c);
        this.f150312e.position(0);
        gl11.glBufferData(TeacherCourseMangeActivity.f44979D, this.f150312e.capacity(), this.f150312e, 35044);
        gl11.glBindBuffer(TeacherCourseMangeActivity.f44980E, this.f150311d);
        this.f150313f.position(0);
        gl11.glBufferData(TeacherCourseMangeActivity.f44980E, this.f150313f.capacity(), this.f150313f, 35044);
    }

    @Override // p1079xa.AbstractC41348e
    /* renamed from: a */
    public /* bridge */ /* synthetic */ boolean mo167382a() {
        return super.mo167382a();
    }
}
