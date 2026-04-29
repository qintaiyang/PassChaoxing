package com.baidu.entity.p099pb;

import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import cx.a;
import cx.b;
import cx.c;
import java.io.IOException;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class action_t extends c {
    public static final int KEY_FIELD_NUMBER = 1;
    public static final int TEXT_FIELD_NUMBER = 3;
    public static final int VALUE_FIELD_NUMBER = 2;
    private int cachedSize;
    private boolean hasKey;
    private boolean hasText;
    private boolean hasValue;
    private int key_ = 0;
    private a text_;
    private a value_;

    public static action_t parseFrom(b bVar) throws IOException {
        return new action_t().m26977mergeFrom(bVar);
    }

    public action_t clearKey() {
        this.hasKey = false;
        this.key_ = 0;
        return this;
    }

    public action_t clearText() {
        this.hasText = false;
        this.text_ = a.c;
        return this;
    }

    public action_t clearValue() {
        this.hasValue = false;
        this.value_ = a.c;
        return this;
    }

    public final boolean isInitialized() {
        return true;
    }

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public action_t m26977mergeFrom(b bVar) throws IOException {
        while (true) {
            int iH = bVar.H();
            if (iH == 0) {
                break;
            }
            if (iH == 8) {
                setKey(bVar.s());
            } else if (iH == 18) {
                setValue(bVar.l());
            } else if (iH == 26) {
                setText(bVar.l());
            } else if (!parseUnknownField(bVar, iH)) {
                break;
            }
        }
        return this;
    }

    public action_t setKey(int i9) {
        this.hasKey = true;
        this.key_ = i9;
        return this;
    }

    public action_t setText(a aVar) {
        this.hasText = true;
        this.text_ = aVar;
        return this;
    }

    public action_t setValue(a aVar) {
        this.hasValue = true;
        this.value_ = aVar;
        return this;
    }

    public static action_t parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (action_t) new action_t().mergeFrom(bArr);
    }

    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public int getKey() {
        return this.key_;
    }

    public a getText() {
        return this.text_;
    }

    public a getValue() {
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
        a aVar = a.c;
        this.value_ = aVar;
        this.text_ = aVar;
        this.cachedSize = -1;
    }

    public final action_t clear() {
        clearKey();
        clearValue();
        clearText();
        this.cachedSize = -1;
        return this;
    }

    public int getSerializedSize() {
        int iF;
        if (hasKey()) {
            iF = CodedOutputStreamMicro.t(1, getKey());
        } else {
            iF = 0;
        }
        if (hasValue()) {
            iF += CodedOutputStreamMicro.f(2, getValue());
        }
        if (hasText()) {
            iF += CodedOutputStreamMicro.f(3, getText());
        }
        this.cachedSize = iF;
        return iF;
    }

    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasKey()) {
            codedOutputStreamMicro.r0(1, getKey());
        }
        if (hasValue()) {
            codedOutputStreamMicro.d0(2, getValue());
        }
        if (hasText()) {
            codedOutputStreamMicro.d0(3, getText());
        }
    }
}
