package com.baidu.speech.core;

import android.util.Log;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class BDSCharacterCoder {
    private static String[] encodingNames = {"UTF-8", "GB18030"};

    public static int convertCharacterEncoding(byte[] bArr, int i11, byte[] bArr2, int i12) {
        String[] strArr = encodingNames;
        if (i11 >= strArr.length || i12 >= strArr.length) {
            Log.e("BDSCharacterCoder", "requested source or target encoding is invalid, min: 0, max: " + encodingNames.length + " requested source: " + i11 + " requested target: " + i12);
            return 0;
        }
        Charset charsetForName = Charset.forName(strArr[i11]);
        Charset charsetForName2 = Charset.forName(encodingNames[i12]);
        CharsetDecoder charsetDecoderNewDecoder = charsetForName.newDecoder();
        CharsetEncoder charsetEncoderNewEncoder = charsetForName2.newEncoder();
        char[] cArr = new char[bArr.length];
        CharBuffer charBufferWrap = CharBuffer.wrap(cArr);
        CoderResult coderResultDecode = charsetDecoderNewDecoder.decode(ByteBuffer.wrap(bArr), charBufferWrap, true);
        CharBuffer charBufferWrap2 = CharBuffer.wrap(cArr, 0, charBufferWrap.position());
        boolean zIsError = coderResultDecode.isError();
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr2);
        boolean z11 = zIsError || charsetEncoderNewEncoder.encode(charBufferWrap2, byteBufferWrap, true).isError();
        int iPosition = byteBufferWrap.position();
        return z11 ? iPosition * (-1) : iPosition;
    }
}
