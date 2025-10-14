package com.rashed.tcptxn.serializer;


import org.springframework.integration.ip.tcp.serializer.AbstractByteArraySerializer;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

/*****************************************
 * @author - Md. Rashedul Ghani
 * @email - r23ghani@gmail.com
 * @date - 10/14/2025 at 11:54 AM
 ******************************************
 */

public class AsciiLengthHandlerSerializer extends AbstractByteArraySerializer {

    private final int headerLength;

    public AsciiLengthHandlerSerializer(final int headerLength) {this.headerLength = headerLength;}

    @Override
    public byte[] deserialize(InputStream inputStream) throws IOException {
        byte[] header = new byte[headerLength];
        readFully(inputStream, header);
        String lengthAscii = new String(header, StandardCharsets.US_ASCII).trim();
        int length = Integer.parseInt(lengthAscii);

        byte[] result = new byte[length];
        readFully(inputStream, result);
        return result;
    }

    @Override
    public void serialize(byte[] object, OutputStream outputStream) throws IOException {
        String len = String.format("%0" + headerLength + "d", object.length);
        outputStream.write(len.getBytes(StandardCharsets.US_ASCII));
        outputStream.write(object);
        outputStream.flush();
    }

    void readFully(InputStream inputStream, byte[] buffer) throws IOException {
        int total = 0;
        while( total < buffer.length ) {
            int read = inputStream.read(buffer, total, buffer.length - total);
            if( read == -1 ) { throw new IOException("Stream closed before full message read!"); }
            total += read;
        }
    }
}
