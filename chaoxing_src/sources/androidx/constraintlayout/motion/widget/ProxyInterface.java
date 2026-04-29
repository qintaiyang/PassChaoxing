package androidx.constraintlayout.motion.widget;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
interface ProxyInterface {
    int designAccess(int cmd, String type, Object viewObject, float[] in2, int inLength, float[] out, int outLength);

    float getKeyFramePosition(Object view, int type, float x11, float y11);

    Object getKeyframeAtLocation(Object viewObject, float x11, float y11);

    Boolean getPositionKeyframe(Object keyFrame, Object view, float x11, float y11, String[] attribute, float[] value);

    long getTransitionTimeMs();

    void setAttributes(int dpi, String constraintSetId, Object opaqueView, Object opaqueAttributes);

    void setKeyFrame(Object view, int position, String name, Object value);

    boolean setKeyFramePosition(Object view, int position, int type, float x11, float y11);

    void setToolPosition(float position);
}
