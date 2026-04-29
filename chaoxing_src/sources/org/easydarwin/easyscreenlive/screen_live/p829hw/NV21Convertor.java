package org.easydarwin.easyscreenlive.screen_live.p829hw;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class NV21Convertor {
    private byte[] mBuffer;
    ByteBuffer mCopy;
    private int mHeight;
    private boolean mPanesReversed = false;
    private boolean mPlanar;
    private int mSize;
    private int mSliceHeight;
    private int mStride;
    private int mWidth;
    private int mYPadding;

    public void convert(byte[] data, ByteBuffer buffer) {
        buffer.put(convert(data), 0, buffer.capacity() < data.length ? buffer.capacity() : data.length);
    }

    public int getBufferSize() {
        return (this.mSize * 3) / 2;
    }

    public boolean getPlanar() {
        return this.mPlanar;
    }

    public int getSliceHeigth() {
        return this.mSliceHeight;
    }

    public int getStride() {
        return this.mStride;
    }

    public boolean getUVPanesReversed() {
        return this.mPanesReversed;
    }

    public int getYPadding() {
        return this.mYPadding;
    }

    public void setColorPanesReversed(boolean b11) {
        this.mPanesReversed = b11;
    }

    public void setEncoderColorFormat(int colorFormat) {
        if (colorFormat != 39 && colorFormat != 2130706688) {
            switch (colorFormat) {
                case 19:
                case 20:
                    setPlanar(true);
                    break;
            }
            return;
        }
        setPlanar(false);
    }

    public void setPlanar(boolean planar) {
        this.mPlanar = planar;
    }

    public void setSize(int width, int height) {
        this.mHeight = height;
        this.mWidth = width;
        this.mSliceHeight = height;
        this.mStride = width;
        this.mSize = width * height;
    }

    public void setSliceHeigth(int height) {
        this.mSliceHeight = height;
    }

    public void setStride(int width) {
        this.mStride = width;
    }

    public void setYPadding(int padding) {
        this.mYPadding = padding;
    }

    public byte[] convert(byte[] data) {
        byte[] bArr = this.mBuffer;
        if (bArr == null || bArr.length != (((this.mSliceHeight * 3) * this.mStride) / 2) + this.mYPadding) {
            this.mBuffer = new byte[(((this.mSliceHeight * 3) * this.mStride) / 2) + this.mYPadding];
        }
        if (!this.mPlanar) {
            if (this.mSliceHeight != this.mHeight || this.mStride != this.mWidth) {
                return data;
            }
            if (!this.mPanesReversed) {
                int i11 = this.mSize;
                while (true) {
                    int i12 = this.mSize;
                    if (i11 >= i12 + (i12 / 2)) {
                        break;
                    }
                    byte[] bArr2 = this.mBuffer;
                    int i13 = i11 + 1;
                    bArr2[0] = data[i13];
                    data[i13] = data[i11];
                    data[i11] = bArr2[0];
                    i11 += 2;
                }
            }
            if (this.mYPadding <= 0) {
                return data;
            }
            System.arraycopy(data, 0, this.mBuffer, 0, this.mSize);
            int i14 = this.mSize;
            System.arraycopy(data, i14, this.mBuffer, this.mYPadding + i14, i14 / 2);
            return this.mBuffer;
        }
        if (this.mSliceHeight != this.mHeight || this.mStride != this.mWidth) {
            return data;
        }
        if (!this.mPanesReversed) {
            int i15 = 0;
            while (true) {
                int i16 = this.mSize;
                if (i15 >= i16 / 4) {
                    break;
                }
                byte[] bArr3 = this.mBuffer;
                int i17 = i15 * 2;
                bArr3[i15] = data[i16 + i17 + 1];
                bArr3[(i16 / 4) + i15] = data[i16 + i17];
                i15++;
            }
        } else {
            int i18 = 0;
            while (true) {
                int i19 = this.mSize;
                if (i18 >= i19 / 4) {
                    break;
                }
                byte[] bArr4 = this.mBuffer;
                int i21 = i18 * 2;
                bArr4[i18] = data[i19 + i21];
                bArr4[(i19 / 4) + i18] = data[i19 + i21 + 1];
                i18++;
            }
        }
        if (this.mYPadding == 0) {
            byte[] bArr5 = this.mBuffer;
            int i22 = this.mSize;
            System.arraycopy(bArr5, 0, data, i22, i22 / 2);
            return data;
        }
        System.arraycopy(data, 0, this.mBuffer, 0, this.mSize);
        byte[] bArr6 = this.mBuffer;
        int i23 = this.mSize;
        System.arraycopy(bArr6, 0, bArr6, this.mYPadding + i23, i23 / 2);
        return this.mBuffer;
    }
}
