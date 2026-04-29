package com.baidu.entity.p132pb;

import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import cx.AbstractC32311c;
import cx.C32309a;
import cx.C32310b;
import java.io.IOException;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class action_t extends AbstractC32311c {
    public static final int KEY_FIELD_NUMBER = 1;
    public static final int TEXT_FIELD_NUMBER = 3;
    public static final int VALUE_FIELD_NUMBER = 2;
    private int cachedSize;
    private boolean hasKey;
    private boolean hasText;
    private boolean hasValue;
    private int key_ = 0;
    private C32309a text_;
    private C32309a value_;

    public static action_t parseFrom(C32310b c32310b) throws IOException {
        return new action_t().mergeFrom(c32310b);
    }

    public action_t clearKey() {
        this.hasKey = false;
        this.key_ = 0;
        return this;
    }

    public action_t clearText() {
        this.hasText = false;
        this.text_ = C32309a.f124847c;
        return this;
    }

    public action_t clearValue() {
        this.hasValue = false;
        this.value_ = C32309a.f124847c;
        return this;
    }

    public final boolean isInitialized() {
        return true;
    }

    @Override // cx.AbstractC32311c
    public action_t mergeFrom(C32310b c32310b) throws IOException {
        while (true) {
            int iM131698H = c32310b.m131698H();
            if (iM131698H == 0) {
                break;
            }
            if (iM131698H == 8) {
                setKey(c32310b.m131722s());
            } else if (iM131698H == 18) {
                setValue(c32310b.m131715l());
            } else if (iM131698H == 26) {
                setText(c32310b.m131715l());
            } else if (!parseUnknownField(c32310b, iM131698H)) {
                break;
            }
        }
        return this;
    }

    public action_t setKey(int i11) {
        this.hasKey = true;
        this.key_ = i11;
        return this;
    }

    public action_t setText(C32309a c32309a) {
        this.hasText = true;
        this.text_ = c32309a;
        return this;
    }

    public action_t setValue(C32309a c32309a) {
        this.hasValue = true;
        this.value_ = c32309a;
        return this;
    }

    public static action_t parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (action_t) new action_t().mergeFrom(bArr);
    }

    @Override // cx.AbstractC32311c
    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public int getKey() {
        return this.key_;
    }

    public C32309a getText() {
        return this.text_;
    }

    public C32309a getValue() {
        return this.value_;
    }

    public boolean hasKey() {
        return this.hasKey;
    }

    public boolean hasText() {
        return this.hasText;
    }

    public boolean hasValue() {
        return this.hasValue;
    }

    public action_t() {
        C32309a c32309a = C32309a.f124847c;
        this.value_ = c32309a;
        this.text_ = c32309a;
        this.cachedSize = -1;
    }

    public final action_t clear() {
        clearKey();
        clearValue();
        clearText();
        this.cachedSize = -1;
        return this;
    }

    @Override // cx.AbstractC32311c
    public int getSerializedSize() {
        int iM108310f;
        if (hasKey()) {
            iM108310f = CodedOutputStreamMicro.m108324t(1, getKey());
        } else {
            iM108310f = 0;
        }
        if (hasValue()) {
            iM108310f += CodedOutputStreamMicro.m108310f(2, getValue());
        }
        if (hasText()) {
            iM108310f += CodedOutputStreamMicro.m108310f(3, getText());
        }
        this.cachedSize = iM108310f;
        return iM108310f;
    }

    @Override // cx.AbstractC32311c
    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasKey()) {
            codedOutputStreamMicro.m108373r0(1, getKey());
        }
        if (hasValue()) {
            codedOutputStreamMicro.m108359d0(2, getValue());
        }
        if (hasText()) {
            codedOutputStreamMicro.m108359d0(3, getText());
        }
    }
}
