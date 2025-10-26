package org.generator.utils;


import org.generator.service.FileGenerator;
import org.springframework.stereotype.Component;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

@Component
public class ZipUtils {


    public byte[] compressFile(List<FileGenerator> files) throws IOException {

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        ZipOutputStream zos = new ZipOutputStream(outputStream);

        for (FileGenerator f : files){
            //Create the ZIP Entry
            ZipEntry entry = new ZipEntry(f.getFileName());
            zos.putNextEntry(entry);

            //  Write the Content
            byte[] contentBytes = f.getContent().getBytes();
            zos.write(contentBytes);

            //close the entry
            zos.closeEntry();

        }

        zos.close();
        return outputStream.toByteArray();
    }


}
