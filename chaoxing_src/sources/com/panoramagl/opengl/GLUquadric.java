package com.panoramagl.opengl;

import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class GLUquadric {
    public int drawStyle;
    public Method errorCallback;
    public int normals;
    public int orientation;
    public int textureCoords;

    public GLUquadric() {
        this(0, 0, 0, 0, null);
    }

    public boolean equals(GLUquadric gLUquadric) {
        return this.normals == gLUquadric.normals && this.textureCoords == gLUquadric.textureCoords && this.orientation == gLUquadric.orientation && this.drawStyle == gLUquadric.drawStyle;
    }

    public void finalize() throws Throwable {
        this.errorCallback = null;
        super.finalize();
    }

    public GLUquadric(int i11, int i12, int i13, int i14) {
        this(i11, i12, i13, i14, null);
    }

    public boolean equals(Object obj) {
        if (obj instanceof GLUquadric) {
            return equals((GLUquadric) obj);
        }
        return false;
    }

    public GLUquadric(int i11, int i12, int i13, int i14, Method method) {
        this.normals = i11;
        this.textureCoords = i12;
        this.orientation = i13;
        this.drawStyle = i14;
        this.errorCallback = method;
    }
}
