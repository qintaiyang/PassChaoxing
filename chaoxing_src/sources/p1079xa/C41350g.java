package p1079xa;

import java.util.ArrayList;
import java.util.Iterator;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xa.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41350g extends C41349f {

    /* renamed from: A */
    public final ArrayList<C41349f> f150298A = new ArrayList<>(12);

    /* renamed from: T */
    public void m167433T(C41349f glShape) {
        this.f150298A.add(glShape);
    }

    /* renamed from: U */
    public int m167434U() {
        return this.f150298A.size();
    }

    /* renamed from: V */
    public C41349f m167435V(int index) {
        return this.f150298A.get(index);
    }

    @Override // p1079xa.C41349f
    /* renamed from: A */
    public void mo167396A(GL10 gl2, int width, int height) {
        super.mo167396A(gl2, width, height);
        Iterator<C41349f> it = this.f150298A.iterator();
        while (it.hasNext()) {
            C41349f next = it.next();
            gl2.glPushMatrix();
            next.m167426v(gl2, width, height);
            gl2.glPopMatrix();
        }
    }

    @Override // p1079xa.C41349f
    /* renamed from: B */
    public void mo24909B(int width, int height) {
        super.mo24909B(width, height);
        Iterator<C41349f> it = this.f150298A.iterator();
        while (it.hasNext()) {
            it.next().mo24909B(width, height);
        }
    }

    @Override // p1079xa.C41349f
    /* renamed from: M */
    public void mo167406M() {
        super.mo167406M();
        Iterator<C41349f> it = this.f150298A.iterator();
        while (it.hasNext()) {
            it.next().mo167406M();
        }
    }

    /* renamed from: W */
    public void mo24949W(GL10 gl2, int index, C41349f shape) {
        shape.m167414h(gl2);
    }

    @Override // p1079xa.C41349f
    /* renamed from: y */
    public void mo167429y(GL10 gl2) {
        super.mo167429y(gl2);
        Iterator<C41349f> it = this.f150298A.iterator();
        while (it.hasNext()) {
            C41349f next = it.next();
            gl2.glPushMatrix();
            next.mo167429y(gl2);
            gl2.glPopMatrix();
        }
    }

    @Override // p1079xa.C41349f
    /* renamed from: z */
    public void mo24649z(GL10 gl2) {
        super.mo24649z(gl2);
        int iM167434U = m167434U();
        for (int i11 = 0; i11 < iM167434U; i11++) {
            gl2.glPushMatrix();
            mo24949W(gl2, i11, m167435V(i11));
            gl2.glPopMatrix();
        }
    }
}
