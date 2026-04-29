package com.googlecode.mp4parser.boxes.cenc;

import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.SampleImpl;
import com.googlecode.mp4parser.util.CastUtils;
import com.googlecode.mp4parser.util.RangeStartMap;
import com.mp4parser.iso23001.part7.CencSampleAuxiliaryDataFormat;
import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.AbstractList;
import java.util.List;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CencDecryptingSampleList extends AbstractList<Sample> {
    String encryptionAlgo;
    RangeStartMap<Integer, SecretKey> keys;
    List<Sample> parent;
    List<CencSampleAuxiliaryDataFormat> sencInfo;

    public CencDecryptingSampleList(SecretKey secretKey, List<Sample> list, List<CencSampleAuxiliaryDataFormat> list2) {
        this(new RangeStartMap(0, secretKey), list, list2, "cenc");
    }

    public CencDecryptingSampleList(RangeStartMap<Integer, SecretKey> rangeStartMap, List<Sample> list, List<CencSampleAuxiliaryDataFormat> list2, String str) {
        new RangeStartMap();
        this.sencInfo = list2;
        this.keys = rangeStartMap;
        this.parent = list;
        this.encryptionAlgo = str;
    }

    @Override // java.util.AbstractList, java.util.List
    public Sample get(int i11) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        if (this.keys.get(Integer.valueOf(i11)) == null) {
            return this.parent.get(i11);
        }
        Sample sample = this.parent.get(i11);
        ByteBuffer byteBufferAsByteBuffer = sample.asByteBuffer();
        byteBufferAsByteBuffer.rewind();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBufferAsByteBuffer.limit());
        CencSampleAuxiliaryDataFormat cencSampleAuxiliaryDataFormat = this.sencInfo.get(i11);
        Cipher cipher = getCipher(this.keys.get(Integer.valueOf(i11)), cencSampleAuxiliaryDataFormat.f109553iv);
        try {
            CencSampleAuxiliaryDataFormat.Pair[] pairArr = cencSampleAuxiliaryDataFormat.pairs;
            if (pairArr == null || pairArr.length <= 0) {
                int iLimit = byteBufferAsByteBuffer.limit();
                byte[] bArr = new byte[iLimit];
                byteBufferAsByteBuffer.get(bArr);
                if ("cbc1".equals(this.encryptionAlgo)) {
                    int i12 = (iLimit / 16) * 16;
                    byteBufferAllocate.put(cipher.doFinal(bArr, 0, i12));
                    byteBufferAllocate.put(bArr, i12, iLimit - i12);
                } else if ("cenc".equals(this.encryptionAlgo)) {
                    byteBufferAllocate.put(cipher.doFinal(bArr));
                }
            } else {
                for (CencSampleAuxiliaryDataFormat.Pair pair : pairArr) {
                    int iClear = pair.clear();
                    int iL2i = CastUtils.l2i(pair.encrypted());
                    byte[] bArr2 = new byte[iClear];
                    byteBufferAsByteBuffer.get(bArr2);
                    byteBufferAllocate.put(bArr2);
                    if (iL2i > 0) {
                        byte[] bArr3 = new byte[iL2i];
                        byteBufferAsByteBuffer.get(bArr3);
                        byteBufferAllocate.put(cipher.update(bArr3));
                    }
                }
                if (byteBufferAsByteBuffer.remaining() > 0) {
                    System.err.println("Decrypted sample but still data remaining: " + sample.getSize());
                }
                byteBufferAllocate.put(cipher.doFinal());
            }
            byteBufferAsByteBuffer.rewind();
            byteBufferAllocate.rewind();
            return new SampleImpl(byteBufferAllocate);
        } catch (BadPaddingException e11) {
            throw new RuntimeException(e11);
        } catch (IllegalBlockSizeException e12) {
            throw new RuntimeException(e12);
        }
    }

    public Cipher getCipher(SecretKey secretKey, byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        byte[] bArr2 = new byte[16];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        try {
            if ("cenc".equals(this.encryptionAlgo)) {
                Cipher cipher = Cipher.getInstance("AES/CTR/NoPadding");
                cipher.init(2, secretKey, new IvParameterSpec(bArr2));
                return cipher;
            }
            if (!"cbc1".equals(this.encryptionAlgo)) {
                throw new RuntimeException("Only cenc & cbc1 is supported as encryptionAlgo");
            }
            Cipher cipher2 = Cipher.getInstance("AES/CBC/NoPadding");
            cipher2.init(2, secretKey, new IvParameterSpec(bArr2));
            return cipher2;
        } catch (InvalidAlgorithmParameterException e11) {
            throw new RuntimeException(e11);
        } catch (InvalidKeyException e12) {
            throw new RuntimeException(e12);
        } catch (NoSuchAlgorithmException e13) {
            throw new RuntimeException(e13);
        } catch (NoSuchPaddingException e14) {
            throw new RuntimeException(e14);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.parent.size();
    }
}
