package com.googlecode.mp4parser.boxes.apple;

import com.coremedia.iso.BoxParser;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.sampleentry.AbstractSampleEntry;
import com.googlecode.mp4parser.DataSource;
import com.googlecode.mp4parser.util.CastUtils;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class QuicktimeTextSampleEntry extends AbstractSampleEntry {
    public static final String TYPE = "text";
    int backgroundB;
    int backgroundG;
    int backgroundR;
    int dataReferenceIndex;
    long defaultTextBox;
    int displayFlags;
    short fontFace;
    String fontName;
    short fontNumber;
    int foregroundB;
    int foregroundG;
    int foregroundR;
    long reserved1;
    byte reserved2;
    short reserved3;
    int textJustification;

    public QuicktimeTextSampleEntry() {
        super("text");
        this.foregroundR = 65535;
        this.foregroundG = 65535;
        this.foregroundB = 65535;
        this.fontName = "";
    }

    @Override // com.googlecode.mp4parser.BasicContainer
    public void addBox(Box box) {
        throw new RuntimeException("QuicktimeTextSampleEntries may not have child boxes");
    }

    public int getBackgroundB() {
        return this.backgroundB;
    }

    public int getBackgroundG() {
        return this.backgroundG;
    }

    public int getBackgroundR() {
        return this.backgroundR;
    }

    public long getDefaultTextBox() {
        return this.defaultTextBox;
    }

    public int getDisplayFlags() {
        return this.displayFlags;
    }

    public short getFontFace() {
        return this.fontFace;
    }

    public String getFontName() {
        return this.fontName;
    }

    public short getFontNumber() {
        return this.fontNumber;
    }

    public int getForegroundB() {
        return this.foregroundB;
    }

    public int getForegroundG() {
        return this.foregroundG;
    }

    public int getForegroundR() {
        return this.foregroundR;
    }

    public long getReserved1() {
        return this.reserved1;
    }

    public byte getReserved2() {
        return this.reserved2;
    }

    public short getReserved3() {
        return this.reserved3;
    }

    public int getTextJustification() {
        return this.textJustification;
    }

    public void setBackgroundB(int i11) {
        this.backgroundB = i11;
    }

    public void setBackgroundG(int i11) {
        this.backgroundG = i11;
    }

    public void setBackgroundR(int i11) {
        this.backgroundR = i11;
    }

    @Override // com.googlecode.mp4parser.BasicContainer, com.coremedia.iso.boxes.Container
    public void setBoxes(List<Box> list) {
        throw new RuntimeException("QuicktimeTextSampleEntries may not have child boxes");
    }

    public void setDefaultTextBox(long j11) {
        this.defaultTextBox = j11;
    }

    public void setDisplayFlags(int i11) {
        this.displayFlags = i11;
    }

    public void setFontFace(short s11) {
        this.fontFace = s11;
    }

    public void setFontName(String str) {
        this.fontName = str;
    }

    public void setFontNumber(short s11) {
        this.fontNumber = s11;
    }

    public void setForegroundB(int i11) {
        this.foregroundB = i11;
    }

    public void setForegroundG(int i11) {
        this.foregroundG = i11;
    }

    public void setForegroundR(int i11) {
        this.foregroundR = i11;
    }

    public void setReserved1(long j11) {
        this.reserved1 = j11;
    }

    public void setReserved2(byte b11) {
        this.reserved2 = b11;
    }

    public void setReserved3(short s11) {
        this.reserved3 = s11;
    }

    public void setTextJustification(int i11) {
        this.textJustification = i11;
    }

    @Override // com.coremedia.iso.boxes.sampleentry.AbstractSampleEntry, com.googlecode.mp4parser.AbstractContainerBox, com.coremedia.iso.boxes.Box
    public void getBox(WritableByteChannel writableByteChannel) throws IOException {
        int length;
        writableByteChannel.write(getHeader());
        String str = this.fontName;
        if (str != null) {
            length = str.length();
        } else {
            length = 0;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length + 52);
        byteBufferAllocate.position(6);
        IsoTypeWriter.writeUInt16(byteBufferAllocate, this.dataReferenceIndex);
        byteBufferAllocate.putInt(this.displayFlags);
        byteBufferAllocate.putInt(this.textJustification);
        IsoTypeWriter.writeUInt16(byteBufferAllocate, this.backgroundR);
        IsoTypeWriter.writeUInt16(byteBufferAllocate, this.backgroundG);
        IsoTypeWriter.writeUInt16(byteBufferAllocate, this.backgroundB);
        IsoTypeWriter.writeUInt64(byteBufferAllocate, this.defaultTextBox);
        IsoTypeWriter.writeUInt64(byteBufferAllocate, this.reserved1);
        byteBufferAllocate.putShort(this.fontNumber);
        byteBufferAllocate.putShort(this.fontFace);
        byteBufferAllocate.put(this.reserved2);
        byteBufferAllocate.putShort(this.reserved3);
        IsoTypeWriter.writeUInt16(byteBufferAllocate, this.foregroundR);
        IsoTypeWriter.writeUInt16(byteBufferAllocate, this.foregroundG);
        IsoTypeWriter.writeUInt16(byteBufferAllocate, this.foregroundB);
        String str2 = this.fontName;
        if (str2 != null) {
            IsoTypeWriter.writeUInt8(byteBufferAllocate, str2.length());
            byteBufferAllocate.put(this.fontName.getBytes());
        }
        writableByteChannel.write((ByteBuffer) byteBufferAllocate.rewind());
    }

    @Override // com.googlecode.mp4parser.AbstractContainerBox, com.coremedia.iso.boxes.Box
    public long getSize() {
        int length;
        int i11;
        long containerSize = getContainerSize() + 52;
        String str = this.fontName;
        if (str != null) {
            length = str.length();
        } else {
            length = 0;
        }
        long j11 = containerSize + length;
        if (!this.largeBox && 8 + j11 < 4294967296L) {
            i11 = 8;
        } else {
            i11 = 16;
        }
        return j11 + i11;
    }

    @Override // com.coremedia.iso.boxes.sampleentry.AbstractSampleEntry, com.googlecode.mp4parser.AbstractContainerBox, com.coremedia.iso.boxes.Box
    public void parse(DataSource dataSource, ByteBuffer byteBuffer, long j11, BoxParser boxParser) throws IOException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(CastUtils.l2i(j11));
        dataSource.read(byteBufferAllocate);
        byteBufferAllocate.position(6);
        this.dataReferenceIndex = IsoTypeReader.readUInt16(byteBufferAllocate);
        this.displayFlags = byteBufferAllocate.getInt();
        this.textJustification = byteBufferAllocate.getInt();
        this.backgroundR = IsoTypeReader.readUInt16(byteBufferAllocate);
        this.backgroundG = IsoTypeReader.readUInt16(byteBufferAllocate);
        this.backgroundB = IsoTypeReader.readUInt16(byteBufferAllocate);
        this.defaultTextBox = IsoTypeReader.readUInt64(byteBufferAllocate);
        this.reserved1 = IsoTypeReader.readUInt64(byteBufferAllocate);
        this.fontNumber = byteBufferAllocate.getShort();
        this.fontFace = byteBufferAllocate.getShort();
        this.reserved2 = byteBufferAllocate.get();
        this.reserved3 = byteBufferAllocate.getShort();
        this.foregroundR = IsoTypeReader.readUInt16(byteBufferAllocate);
        this.foregroundG = IsoTypeReader.readUInt16(byteBufferAllocate);
        this.foregroundB = IsoTypeReader.readUInt16(byteBufferAllocate);
        if (byteBufferAllocate.remaining() > 0) {
            byte[] bArr = new byte[IsoTypeReader.readUInt8(byteBufferAllocate)];
            byteBufferAllocate.get(bArr);
            this.fontName = new String(bArr);
            return;
        }
        this.fontName = null;
    }
}
