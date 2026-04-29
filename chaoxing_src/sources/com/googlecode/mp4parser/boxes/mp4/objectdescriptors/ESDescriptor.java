package com.googlecode.mp4parser.boxes.mp4.objectdescriptors;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Descriptor(tags = {3})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ESDescriptor extends BaseDescriptor {
    private static Logger log = Logger.getLogger(ESDescriptor.class.getName());
    int URLFlag;
    String URLString;
    DecoderConfigDescriptor decoderConfigDescriptor;
    int dependsOnEsId;
    int esId;
    int oCREsId;
    int oCRstreamFlag;
    int remoteODFlag;
    SLConfigDescriptor slConfigDescriptor;
    int streamDependenceFlag;
    int streamPriority;
    int URLLength = 0;
    List<BaseDescriptor> otherDescriptors = new ArrayList();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ESDescriptor eSDescriptor = (ESDescriptor) obj;
        if (this.URLFlag != eSDescriptor.URLFlag || this.URLLength != eSDescriptor.URLLength || this.dependsOnEsId != eSDescriptor.dependsOnEsId || this.esId != eSDescriptor.esId || this.oCREsId != eSDescriptor.oCREsId || this.oCRstreamFlag != eSDescriptor.oCRstreamFlag || this.remoteODFlag != eSDescriptor.remoteODFlag || this.streamDependenceFlag != eSDescriptor.streamDependenceFlag || this.streamPriority != eSDescriptor.streamPriority) {
            return false;
        }
        String str = this.URLString;
        if (str == null ? eSDescriptor.URLString != null : !str.equals(eSDescriptor.URLString)) {
            return false;
        }
        DecoderConfigDescriptor decoderConfigDescriptor = this.decoderConfigDescriptor;
        if (decoderConfigDescriptor == null ? eSDescriptor.decoderConfigDescriptor != null : !decoderConfigDescriptor.equals(eSDescriptor.decoderConfigDescriptor)) {
            return false;
        }
        List<BaseDescriptor> list = this.otherDescriptors;
        if (list == null ? eSDescriptor.otherDescriptors != null : !list.equals(eSDescriptor.otherDescriptors)) {
            return false;
        }
        SLConfigDescriptor sLConfigDescriptor = this.slConfigDescriptor;
        SLConfigDescriptor sLConfigDescriptor2 = eSDescriptor.slConfigDescriptor;
        return sLConfigDescriptor == null ? sLConfigDescriptor2 == null : sLConfigDescriptor.equals(sLConfigDescriptor2);
    }

    public DecoderConfigDescriptor getDecoderConfigDescriptor() {
        return this.decoderConfigDescriptor;
    }

    public int getDependsOnEsId() {
        return this.dependsOnEsId;
    }

    public int getEsId() {
        return this.esId;
    }

    public List<BaseDescriptor> getOtherDescriptors() {
        return this.otherDescriptors;
    }

    public int getRemoteODFlag() {
        return this.remoteODFlag;
    }

    public SLConfigDescriptor getSlConfigDescriptor() {
        return this.slConfigDescriptor;
    }

    public int getStreamDependenceFlag() {
        return this.streamDependenceFlag;
    }

    public int getStreamPriority() {
        return this.streamPriority;
    }

    public int getURLFlag() {
        return this.URLFlag;
    }

    public int getURLLength() {
        return this.URLLength;
    }

    public String getURLString() {
        return this.URLString;
    }

    public int getoCREsId() {
        return this.oCREsId;
    }

    public int getoCRstreamFlag() {
        return this.oCRstreamFlag;
    }

    public int hashCode() {
        int i11 = ((((((((((this.esId * 31) + this.streamDependenceFlag) * 31) + this.URLFlag) * 31) + this.oCRstreamFlag) * 31) + this.streamPriority) * 31) + this.URLLength) * 31;
        String str = this.URLString;
        int iHashCode = (((((((i11 + (str != null ? str.hashCode() : 0)) * 31) + this.remoteODFlag) * 31) + this.dependsOnEsId) * 31) + this.oCREsId) * 31;
        DecoderConfigDescriptor decoderConfigDescriptor = this.decoderConfigDescriptor;
        int iHashCode2 = (iHashCode + (decoderConfigDescriptor != null ? decoderConfigDescriptor.hashCode() : 0)) * 31;
        SLConfigDescriptor sLConfigDescriptor = this.slConfigDescriptor;
        int iHashCode3 = (iHashCode2 + (sLConfigDescriptor != null ? sLConfigDescriptor.hashCode() : 0)) * 31;
        List<BaseDescriptor> list = this.otherDescriptors;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public int serializedSize() {
        int i11 = this.streamDependenceFlag > 0 ? 7 : 5;
        if (this.URLFlag > 0) {
            i11 += this.URLLength + 1;
        }
        if (this.oCRstreamFlag > 0) {
            i11 += 2;
        }
        return i11 + this.decoderConfigDescriptor.serializedSize() + this.slConfigDescriptor.serializedSize();
    }

    public void setDecoderConfigDescriptor(DecoderConfigDescriptor decoderConfigDescriptor) {
        this.decoderConfigDescriptor = decoderConfigDescriptor;
    }

    public void setDependsOnEsId(int i11) {
        this.dependsOnEsId = i11;
    }

    public void setEsId(int i11) {
        this.esId = i11;
    }

    public void setRemoteODFlag(int i11) {
        this.remoteODFlag = i11;
    }

    public void setSlConfigDescriptor(SLConfigDescriptor sLConfigDescriptor) {
        this.slConfigDescriptor = sLConfigDescriptor;
    }

    public void setStreamDependenceFlag(int i11) {
        this.streamDependenceFlag = i11;
    }

    public void setStreamPriority(int i11) {
        this.streamPriority = i11;
    }

    public void setURLFlag(int i11) {
        this.URLFlag = i11;
    }

    public void setURLLength(int i11) {
        this.URLLength = i11;
    }

    public void setURLString(String str) {
        this.URLString = str;
    }

    public void setoCREsId(int i11) {
        this.oCREsId = i11;
    }

    public void setoCRstreamFlag(int i11) {
        this.oCRstreamFlag = i11;
    }

    @Override // com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BaseDescriptor
    public String toString() {
        return "ESDescriptor{esId=" + this.esId + ", streamDependenceFlag=" + this.streamDependenceFlag + ", URLFlag=" + this.URLFlag + ", oCRstreamFlag=" + this.oCRstreamFlag + ", streamPriority=" + this.streamPriority + ", URLLength=" + this.URLLength + ", URLString='" + this.URLString + "', remoteODFlag=" + this.remoteODFlag + ", dependsOnEsId=" + this.dependsOnEsId + ", oCREsId=" + this.oCREsId + ", decoderConfigDescriptor=" + this.decoderConfigDescriptor + ", slConfigDescriptor=" + this.slConfigDescriptor + '}';
    }

    @Override // com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BaseDescriptor
    public void parseDetail(ByteBuffer byteBuffer) throws IllegalAccessException, InstantiationException, IOException {
        int i11;
        int i12;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        this.esId = IsoTypeReader.readUInt16(byteBuffer);
        int uInt8 = IsoTypeReader.readUInt8(byteBuffer);
        int i13 = uInt8 >>> 7;
        this.streamDependenceFlag = i13;
        this.URLFlag = (uInt8 >>> 6) & 1;
        this.oCRstreamFlag = (uInt8 >>> 5) & 1;
        this.streamPriority = uInt8 & 31;
        if (i13 == 1) {
            this.dependsOnEsId = IsoTypeReader.readUInt16(byteBuffer);
        }
        if (this.URLFlag == 1) {
            int uInt82 = IsoTypeReader.readUInt8(byteBuffer);
            this.URLLength = uInt82;
            this.URLString = IsoTypeReader.readString(byteBuffer, uInt82);
        }
        if (this.oCRstreamFlag == 1) {
            this.oCREsId = IsoTypeReader.readUInt16(byteBuffer);
        }
        int sizeBytes = getSizeBytes() + 4;
        int i14 = 0;
        if (this.streamDependenceFlag == 1) {
            i11 = 2;
        } else {
            i11 = 0;
        }
        int i15 = sizeBytes + i11;
        if (this.URLFlag == 1) {
            i12 = this.URLLength + 1;
        } else {
            i12 = 0;
        }
        int i16 = i15 + i12;
        if (this.oCRstreamFlag == 1) {
            i14 = 2;
        }
        int i17 = i16 + i14;
        int iPosition = byteBuffer.position();
        if (getSize() > i17 + 2) {
            BaseDescriptor baseDescriptorCreateFrom = ObjectDescriptorFactory.createFrom(-1, byteBuffer);
            long jPosition = byteBuffer.position() - iPosition;
            Logger logger = log;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(baseDescriptorCreateFrom);
            sb2.append(" - ESDescriptor1 read: ");
            sb2.append(jPosition);
            sb2.append(", size: ");
            if (baseDescriptorCreateFrom != null) {
                numValueOf3 = Integer.valueOf(baseDescriptorCreateFrom.getSize());
            } else {
                numValueOf3 = null;
            }
            sb2.append(numValueOf3);
            logger.finer(sb2.toString());
            if (baseDescriptorCreateFrom != null) {
                int size = baseDescriptorCreateFrom.getSize();
                byteBuffer.position(iPosition + size);
                i17 += size;
            } else {
                i17 = (int) (i17 + jPosition);
            }
            if (baseDescriptorCreateFrom instanceof DecoderConfigDescriptor) {
                this.decoderConfigDescriptor = (DecoderConfigDescriptor) baseDescriptorCreateFrom;
            }
        }
        int iPosition2 = byteBuffer.position();
        if (getSize() > i17 + 2) {
            BaseDescriptor baseDescriptorCreateFrom2 = ObjectDescriptorFactory.createFrom(-1, byteBuffer);
            long jPosition2 = byteBuffer.position() - iPosition2;
            Logger logger2 = log;
            StringBuilder sb3 = new StringBuilder();
            sb3.append(baseDescriptorCreateFrom2);
            sb3.append(" - ESDescriptor2 read: ");
            sb3.append(jPosition2);
            sb3.append(", size: ");
            if (baseDescriptorCreateFrom2 != null) {
                numValueOf2 = Integer.valueOf(baseDescriptorCreateFrom2.getSize());
            } else {
                numValueOf2 = null;
            }
            sb3.append(numValueOf2);
            logger2.finer(sb3.toString());
            if (baseDescriptorCreateFrom2 != null) {
                int size2 = baseDescriptorCreateFrom2.getSize();
                byteBuffer.position(iPosition2 + size2);
                i17 += size2;
            } else {
                i17 = (int) (i17 + jPosition2);
            }
            if (baseDescriptorCreateFrom2 instanceof SLConfigDescriptor) {
                this.slConfigDescriptor = (SLConfigDescriptor) baseDescriptorCreateFrom2;
            }
        } else {
            log.warning("SLConfigDescriptor is missing!");
        }
        while (getSize() - i17 > 2) {
            int iPosition3 = byteBuffer.position();
            BaseDescriptor baseDescriptorCreateFrom3 = ObjectDescriptorFactory.createFrom(-1, byteBuffer);
            long jPosition3 = byteBuffer.position() - iPosition3;
            Logger logger3 = log;
            StringBuilder sb4 = new StringBuilder();
            sb4.append(baseDescriptorCreateFrom3);
            sb4.append(" - ESDescriptor3 read: ");
            sb4.append(jPosition3);
            sb4.append(", size: ");
            if (baseDescriptorCreateFrom3 != null) {
                numValueOf = Integer.valueOf(baseDescriptorCreateFrom3.getSize());
            } else {
                numValueOf = null;
            }
            sb4.append(numValueOf);
            logger3.finer(sb4.toString());
            if (baseDescriptorCreateFrom3 != null) {
                int size3 = baseDescriptorCreateFrom3.getSize();
                byteBuffer.position(iPosition3 + size3);
                i17 += size3;
            } else {
                i17 = (int) (i17 + jPosition3);
            }
            this.otherDescriptors.add(baseDescriptorCreateFrom3);
        }
    }

    public ByteBuffer serialize() {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(serializedSize());
        IsoTypeWriter.writeUInt8(byteBufferAllocate, 3);
        IsoTypeWriter.writeUInt8(byteBufferAllocate, serializedSize() - 2);
        IsoTypeWriter.writeUInt16(byteBufferAllocate, this.esId);
        IsoTypeWriter.writeUInt8(byteBufferAllocate, (this.streamDependenceFlag << 7) | (this.URLFlag << 6) | (this.oCRstreamFlag << 5) | (this.streamPriority & 31));
        if (this.streamDependenceFlag > 0) {
            IsoTypeWriter.writeUInt16(byteBufferAllocate, this.dependsOnEsId);
        }
        if (this.URLFlag > 0) {
            IsoTypeWriter.writeUInt8(byteBufferAllocate, this.URLLength);
            IsoTypeWriter.writeUtf8String(byteBufferAllocate, this.URLString);
        }
        if (this.oCRstreamFlag > 0) {
            IsoTypeWriter.writeUInt16(byteBufferAllocate, this.oCREsId);
        }
        ByteBuffer byteBufferSerialize = this.decoderConfigDescriptor.serialize();
        ByteBuffer byteBufferSerialize2 = this.slConfigDescriptor.serialize();
        byteBufferAllocate.put(byteBufferSerialize.array());
        byteBufferAllocate.put(byteBufferSerialize2.array());
        return byteBufferAllocate;
    }
}
