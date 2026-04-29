package com.tencent.cloud.stream.tts.core.exception;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class SynthesizerException extends Exception {
    private int code;
    private String message;

    private SynthesizerException(int code, String message) {
        this.code = code;
        this.message = message;
    }

    public int getCode() {
        return this.code;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "code: " + this.code + ", message: " + this.message;
    }

    public SynthesizerException(SynthesizerExceptionType type) {
        this(type.code, type.message);
    }

    public SynthesizerException(SynthesizerExceptionType type, String message) {
        this(type.code, message);
    }
}
