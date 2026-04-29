package com.coremedia.iso;

import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.Container;
import com.googlecode.mp4parser.DataSource;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.logging.Logger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class AbstractBoxParser implements BoxParser {
    private static Logger LOG = Logger.getLogger(AbstractBoxParser.class.getName());
    ThreadLocal<ByteBuffer> header = new ThreadLocal<ByteBuffer>() { // from class: com.coremedia.iso.AbstractBoxParser.1
        @Override // java.lang.ThreadLocal
        public ByteBuffer initialValue() {
            return ByteBuffer.allocate(32);
        }
    };

    public abstract Box createBox(String str, byte[] bArr, String str2);

    @Override // com.coremedia.iso.BoxParser
    public Box parseBox(DataSource dataSource, Container container) throws IOException {
        long size;
        byte[] bArr;
        AbstractBoxParser abstractBoxParser = this;
        long jPosition = dataSource.position();
        abstractBoxParser.header.get().rewind().limit(8);
        while (true) {
            int i11 = dataSource.read(abstractBoxParser.header.get());
            if (i11 == 8) {
                abstractBoxParser.header.get().rewind();
                long uInt32 = IsoTypeReader.readUInt32(abstractBoxParser.header.get());
                if (uInt32 < 8 && uInt32 > 1) {
                    LOG.severe("Plausibility check failed: size < 8 (size = " + uInt32 + "). Stop parsing!");
                    return null;
                }
                String str = IsoTypeReader.read4cc(abstractBoxParser.header.get());
                if (uInt32 == 1) {
                    abstractBoxParser.header.get().limit(16);
                    dataSource.read(abstractBoxParser.header.get());
                    abstractBoxParser.header.get().position(8);
                    size = IsoTypeReader.readUInt64(abstractBoxParser.header.get()) - 16;
                } else {
                    size = uInt32 == 0 ? dataSource.size() - dataSource.position() : uInt32 - 8;
                }
                if ("uuid".equals(str)) {
                    abstractBoxParser.header.get().limit(abstractBoxParser.header.get().limit() + 16);
                    dataSource.read(abstractBoxParser.header.get());
                    bArr = new byte[16];
                    for (int iPosition = abstractBoxParser.header.get().position() - 16; iPosition < abstractBoxParser.header.get().position(); iPosition++) {
                        bArr[iPosition - (abstractBoxParser.header.get().position() - 16)] = abstractBoxParser.header.get().get(iPosition);
                    }
                    size -= 16;
                } else {
                    bArr = null;
                }
                long j11 = size;
                Box boxCreateBox = abstractBoxParser.createBox(str, bArr, container instanceof Box ? ((Box) container).getType() : "");
                boxCreateBox.setParent(container);
                abstractBoxParser.header.get().rewind();
                boxCreateBox.parse(dataSource, abstractBoxParser.header.get(), j11, abstractBoxParser);
                return boxCreateBox;
            }
            if (i11 < 0) {
                dataSource.position(jPosition);
                throw new EOFException();
            }
            abstractBoxParser = this;
        }
    }
}
