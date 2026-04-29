package p1079xa;

import android.graphics.Bitmap;
import android.opengl.GLUtils;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xa.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41352i extends AbstractC41348e {

    /* renamed from: h */
    public static final int f150300h = 1;

    /* renamed from: i */
    public static final int f150301i = 2;

    /* renamed from: c */
    public int f150303c;

    /* renamed from: d */
    public int[] f150304d;

    /* renamed from: e */
    public Bitmap[] f150305e;

    /* renamed from: g */
    public a f150307g;

    /* renamed from: b */
    public int f150302b = 0;

    /* renamed from: f */
    public int f150306f = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: xa.i$a */
    public interface a {
        /* renamed from: a */
        void m167443a(int i11, GL10 gl2);
    }

    @Override // p1079xa.AbstractC41348e
    /* renamed from: b */
    public boolean mo167383b() {
        return (this.f150302b & 1) == 1;
    }

    @Override // p1079xa.AbstractC41348e
    /* renamed from: d */
    public void mo167385d(GL10 gl2) {
        int i11 = this.f150303c;
        int[] iArr = new int[i11];
        this.f150304d = iArr;
        gl2.glGenTextures(i11, iArr, 0);
    }

    @Override // p1079xa.AbstractC41348e
    /* renamed from: e */
    public void mo167386e(GL10 gl2) {
        m167442j(gl2, this.f150305e);
        if ((this.f150302b & 2) == 0) {
            for (Bitmap bitmap : this.f150305e) {
                if (bitmap != null && !bitmap.isRecycled()) {
                    bitmap.recycle();
                }
            }
        }
        this.f150305e = null;
        this.f150306f = 0;
        this.f150307g = null;
        this.f150302b &= -2;
    }

    /* renamed from: f */
    public void m167438f(int start, Bitmap[] textures, a textureConfig) {
        int i11 = this.f150302b;
        if ((i11 & 1) == 1) {
            throw new IllegalStateException("Wait for the other texture loading.");
        }
        this.f150305e = textures;
        this.f150306f = start;
        this.f150307g = textureConfig;
        this.f150302b = i11 | 1;
    }

    /* renamed from: g */
    public void m167439g(int i11, GL10 gl2) {
        a aVar = this.f150307g;
        if (aVar != null) {
            aVar.m167443a(i11, gl2);
            return;
        }
        gl2.glTexParameterx(3553, BmLocated.HALF_RIGHT_BOTTOM, 9729);
        gl2.glTexParameterx(3553, 10241, 9729);
        gl2.glTexParameterx(3553, 10242, 33071);
        gl2.glTexParameterx(3553, 10243, 33071);
    }

    /* renamed from: h */
    public void m167440h(boolean b11) {
        if (b11) {
            this.f150302b |= 2;
        } else {
            this.f150302b &= -3;
        }
    }

    /* renamed from: i */
    public int m167441i(int index) {
        int[] iArr = this.f150304d;
        if (iArr != null) {
            return iArr[index];
        }
        throw new IllegalStateException("Call GLTextureLoader#getTextureName after GLTextureLoader#onCreate.");
    }

    /* renamed from: j */
    public void m167442j(GL10 gl2, Bitmap[] textures) {
        int i11 = this.f150306f;
        int length = textures.length + i11;
        if (i11 > this.f150303c) {
            throw new ArrayIndexOutOfBoundsException("textures start+length (" + i11 + ") larger than size(" + this.f150303c + ").");
        }
        for (int i12 = i11; i12 < length; i12++) {
            if (textures[i12] != null) {
                gl2.glBindTexture(3553, m167441i(i12));
                m167439g(i12 - i11, gl2);
                GLUtils.texImage2D(3553, 0, textures[i12], 0);
            }
        }
    }

    public C41352i(int size) {
        this.f150303c = size;
    }

    @Override // p1079xa.AbstractC41348e
    /* renamed from: a */
    public /* bridge */ /* synthetic */ boolean mo167382a() {
        return super.mo167382a();
    }
}
