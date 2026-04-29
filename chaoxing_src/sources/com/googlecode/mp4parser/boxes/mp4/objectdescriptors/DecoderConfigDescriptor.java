package com.googlecode.mp4parser.boxes.mp4.objectdescriptors;

import com.coremedia.iso.Hex;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Descriptor(tags = {4})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class DecoderConfigDescriptor extends BaseDescriptor {
    private static Logger log = Logger.getLogger(DecoderConfigDescriptor.class.getName());
    AudioSpecificConfig audioSpecificInfo;
    long avgBitRate;
    int bufferSizeDB;
    byte[] configDescriptorDeadBytes;
    DecoderSpecificInfo decoderSpecificInfo;
    long maxBitRate;
    int objectTypeIndication;
    List<ProfileLevelIndicationDescriptor> profileLevelIndicationDescriptors = new ArrayList();
    int streamType;
    int upStream;

    public AudioSpecificConfig getAudioSpecificInfo() {
        return this.audioSpecificInfo;
    }

    public long getAvgBitRate() {
        return this.avgBitRate;
    }

    public int getBufferSizeDB() {
        return this.bufferSizeDB;
    }

    public DecoderSpecificInfo getDecoderSpecificInfo() {
        return this.decoderSpecificInfo;
    }

    public long getMaxBitRate() {
        return this.maxBitRate;
    }

    public int getObjectTypeIndication() {
        return this.objectTypeIndication;
    }

    public List<ProfileLevelIndicationDescriptor> getProfileLevelIndicationDescriptors() {
        return this.profileLevelIndicationDescriptors;
    }

    public int getStreamType() {
        return this.streamType;
    }

    public int getUpStream() {
        return this.upStream;
    }

    public int serializedSize() {
        AudioSpecificConfig audioSpecificConfig = this.audioSpecificInfo;
        return (audioSpecificConfig == null ? 0 : audioSpecificConfig.serializedSize()) + 15;
    }

    public void setAudioSpecificInfo(AudioSpecificConfig audioSpecificConfig) {
        this.audioSpecificInfo = audioSpecificConfig;
    }

    public void setAvgBitRate(long j11) {
        this.avgBitRate = j11;
    }

    public void setBufferSizeDB(int i11) {
        this.bufferSizeDB = i11;
    }

    public void setMaxBitRate(long j11) {
        this.maxBitRate = j11;
    }

    public void setObjectTypeIndication(int i11) {
        this.objectTypeIndication = i11;
    }

    public void setStreamType(int i11) {
        this.streamType = i11;
    }

    public void setUpStream(int i11) {
        this.upStream = i11;
    }

    @Override // com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BaseDescriptor
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("DecoderConfigDescriptor");
        sb2.append("{objectTypeIndication=");
        sb2.append(this.objectTypeIndication);
        sb2.append(", streamType=");
        sb2.append(this.streamType);
        sb2.append(", upStream=");
        sb2.append(this.upStream);
        sb2.append(", bufferSizeDB=");
        sb2.append(this.bufferSizeDB);
        sb2.append(", maxBitRate=");
        sb2.append(this.maxBitRate);
        sb2.append(", avgBitRate=");
        sb2.append(this.avgBitRate);
        sb2.append(", decoderSpecificInfo=");
        sb2.append(this.decoderSpecificInfo);
        sb2.append(", audioSpecificInfo=");
        sb2.append(this.audioSpecificInfo);
        sb2.append(", configDescriptorDeadBytes=");
        byte[] bArr = this.configDescriptorDeadBytes;
        if (bArr == null) {
            bArr = new byte[0];
        }
        sb2.append(Hex.encodeHex(bArr));
        sb2.append(", profileLevelIndicationDescriptors=");
        List<ProfileLevelIndicationDescriptor> list = this.profileLevelIndicationDescriptors;
        sb2.append(list == null ? "null" : Arrays.asList(list).toString());
        sb2.append('}');
        return sb2.toString();
    }

    @Override // com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BaseDescriptor
    public void parseDetail(ByteBuffer byteBuffer) throws IllegalAccessException, InstantiationException, IOException {
        Integer numValueOf;
        Integer numValueOf2;
        int size;
        this.objectTypeIndication = IsoTypeReader.readUInt8(byteBuffer);
        int uInt8 = IsoTypeReader.readUInt8(byteBuffer);
        this.streamType = uInt8 >>> 2;
        this.upStream = (uInt8 >> 1) & 1;
        this.bufferSizeDB = IsoTypeReader.readUInt24(byteBuffer);
        this.maxBitRate = IsoTypeReader.readUInt32(byteBuffer);
        this.avgBitRate = IsoTypeReader.readUInt32(byteBuffer);
        if (byteBuffer.remaining() > 2) {
            int iPosition = byteBuffer.position();
            BaseDescriptor baseDescriptorCreateFrom = ObjectDescriptorFactory.createFrom(this.objectTypeIndication, byteBuffer);
            int iPosition2 = byteBuffer.position() - iPosition;
            Logger logger = log;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(baseDescriptorCreateFrom);
            sb2.append(" - DecoderConfigDescr1 read: ");
            sb2.append(iPosition2);
            sb2.append(", size: ");
            if (baseDescriptorCreateFrom != null) {
                numValueOf2 = Integer.valueOf(baseDescriptorCreateFrom.getSize());
            } else {
                numValueOf2 = null;
            }
            sb2.append(numValueOf2);
            logger.finer(sb2.toString());
            if (baseDescriptorCreateFrom != null && iPosition2 < (size = baseDescriptorCreateFrom.getSize())) {
                byte[] bArr = new byte[size - iPosition2];
                this.configDescriptorDeadBytes = bArr;
                byteBuffer.get(bArr);
            }
            if (baseDescriptorCreateFrom instanceof DecoderSpecificInfo) {
                this.decoderSpecificInfo = (DecoderSpecificInfo) baseDescriptorCreateFrom;
            }
            if (baseDescriptorCreateFrom instanceof AudioSpecificConfig) {
                this.audioSpecificInfo = (AudioSpecificConfig) baseDescriptorCreateFrom;
            }
        }
        while (byteBuffer.remaining() > 2) {
            long jPosition = byteBuffer.position();
            BaseDescriptor baseDescriptorCreateFrom2 = ObjectDescriptorFactory.createFrom(this.objectTypeIndication, byteBuffer);
            long jPosition2 = byteBuffer.position() - jPosition;
            Logger logger2 = log;
            StringBuilder sb3 = new StringBuilder();
            sb3.append(baseDescriptorCreateFrom2);
            sb3.append(" - DecoderConfigDescr2 read: ");
            sb3.append(jPosition2);
            sb3.append(", size: ");
            if (baseDescriptorCreateFrom2 != null) {
                numValueOf = Integer.valueOf(baseDescriptorCreateFrom2.getSize());
            } else {
                numValueOf = null;
            }
            sb3.append(numValueOf);
            logger2.finer(sb3.toString());
            if (baseDescriptorCreateFrom2 instanceof ProfileLevelIndicationDescriptor) {
                this.profileLevelIndicationDescriptors.add((ProfileLevelIndicationDescriptor) baseDescriptorCreateFrom2);
            }
        }
    }

    public ByteBuffer serialize() {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(serializedSize());
        IsoTypeWriter.writeUInt8(byteBufferAllocate, 4);
        IsoTypeWriter.writeUInt8(byteBufferAllocate, serializedSize() - 2);
        IsoTypeWriter.writeUInt8(byteBufferAllocate, this.objectTypeIndication);
        IsoTypeWriter.writeUInt8(byteBufferAllocate, (this.streamType << 2) | (this.upStream << 1) | 1);
        IsoTypeWriter.writeUInt24(byteBufferAllocate, this.bufferSizeDB);
        IsoTypeWriter.writeUInt32(byteBufferAllocate, this.maxBitRate);
        IsoTypeWriter.writeUInt32(byteBufferAllocate, this.avgBitRate);
        AudioSpecificConfig audioSpecificConfig = this.audioSpecificInfo;
        if (audioSpecificConfig != null) {
            byteBufferAllocate.put(audioSpecificConfig.serialize().array());
        }
        return byteBufferAllocate;
    }
}
