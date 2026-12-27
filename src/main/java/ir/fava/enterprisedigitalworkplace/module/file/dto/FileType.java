package ir.fava.enterprisedigitalworkplace.module.file.dto;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class FileType {


    public static final Set<FileType> FILE_TYPES = new HashSet<>(Arrays.asList(
            new FileType("jrxml", new String[]{"application/xml"}),
            new FileType("aac", new String[]{"audio/aac"}),
            new FileType("abw", new String[]{"application/x-abiword"}),
            new FileType("arc", new String[]{"application/x-freearc"}),
            new FileType("avi", new String[]{"video/x-msvideo"}),
            new FileType("azw", new String[]{"application/vnd.amazon.ebook"}),
            new FileType("bin", new String[]{"application/octet-stream"}),
            new FileType("bmp", new String[]{"image/bmp"}),
            new FileType("bz", new String[]{"application/x-bzip"}),
            new FileType("bz2", new String[]{"application/x-bzip2"}),
            new FileType("csh", new String[]{"application/x-csh"}),
            new FileType("css", new String[]{"text/css"}),
            new FileType("csv", new String[]{"text/csv"}),
            new FileType("doc", new String[]{"application/msword"}),
            new FileType("docx", new String[]{"application/vnd.openxmlformats-officedocument.wordprocessingml.document"}),
            new FileType("eot", new String[]{"application/vnd.ms-fontobject"}),
            new FileType("epub", new String[]{"application/epub+zip"}),
            new FileType("gz", new String[]{"application/gzip"}),
            new FileType("gif", new String[]{"image/gif"}),
            new FileType("htm .html", new String[]{"text/html"}),
            new FileType("ico", new String[]{"image/vnd.microsoft.icon"}),
            new FileType("ics", new String[]{"text/calendar"}),
            new FileType("jar", new String[]{"application/java-archive"}),
            new FileType("jpeg", new String[]{"image/jpeg"}),
            new FileType("jpg", new String[]{"image/jpeg"}),
            new FileType("js", new String[]{"text/javascript"}),
            new FileType("json", new String[]{"application/json"}),
            new FileType("jsonld", new String[]{"application/ld+json"}),
            new FileType("mid", new String[]{"audio/midi audio/x-midi"}),
            new FileType("midi", new String[]{"audio/midi audio/x-midi"}),
            new FileType("mjs", new String[]{"text/javascript"}),
            new FileType("mp3", new String[]{"audio/mpeg"}),
            new FileType("mpeg", new String[]{"video/mpeg"}),
            new FileType("mp4", new String[]{"video/mp4", "application/mp4"}),
            new FileType("mpkg", new String[]{"application/vnd.apple.installer+xml"}),
            new FileType("odp", new String[]{"application/vnd.oasis.opendocument.presentation"}),
            new FileType("ods", new String[]{"application/vnd.oasis.opendocument.spreadsheet"}),
            new FileType("odt", new String[]{"application/vnd.oasis.opendocument.text"}),
            new FileType("oga", new String[]{"audio/ogg"}),
            new FileType("ogv", new String[]{"video/ogg"}),
            new FileType("ogx", new String[]{"application/ogg"}),
            new FileType("opus", new String[]{"audio/opus"}),
            new FileType("otf", new String[]{"font/otf"}),
            new FileType("png", new String[]{"image/png"}),
//            new FileType("PNG", "image/png"),
            new FileType("pdf", new String[]{"application/pdf"}),
            new FileType("php", new String[]{"application/php"}),
            new FileType("ppt", new String[]{"application/vnd.ms-powerpoint"}),
            new FileType("pptx", new String[]{"application/vnd.openxmlformats-officedocument.presentationml.presentation"}),
            new FileType("rar", new String[]{"application/x-rar-compressed"}),
            new FileType("rtf", new String[]{"application/rtf"}),
            new FileType("sh", new String[]{"application/x-sh"}),
            new FileType("svg", new String[]{"image/svg+xml"}),
            new FileType("swf", new String[]{"application/x-shockwave-flash"}),
            new FileType("tar", new String[]{"application/x-tar"}),
            new FileType("tif", new String[]{"image/tiff"}),
            new FileType("tiff", new String[]{"image/tiff"}),
            new FileType("ts", new String[]{"video/mp2t"}),
            new FileType("ttf", new String[]{"font/ttf"}),
            new FileType("txt", new String[]{"text/plain"}),
            new FileType("vsd", new String[]{"application/vnd.visio"}),
            new FileType("wav", new String[]{"audio/wav"}),
            new FileType("weba", new String[]{"audio/webm"}),
            new FileType("webm", new String[]{"video/webm"}),
            new FileType("webp", new String[]{"image/webp"}),
            new FileType("woff", new String[]{"font/woff"}),
            new FileType("woff2", new String[]{"font/woff2"}),
            new FileType("xhtml", new String[]{"application/xhtml+xml"}),
            new FileType("xls", new String[]{"application/vnd.ms-excel"}),
            new FileType("xlsx", new String[]{"application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"}),
            new FileType("xml", new String[]{"application/xml text/xml"}),
            new FileType("xul", new String[]{"application/vnd.mozilla.xul+xml"}),
            new FileType("zip", new String[]{"application/zip"}),
            new FileType("3gp", new String[]{"video/3gpp audio/3gpp"}),
            new FileType("3g2", new String[]{"video/3gpp2 audio/3gpp2"}),
            new FileType("7z", new String[]{"application/x-7z-compressed"}),
            new FileType("jrxml", new String[]{"application/xml"})
    ));

    private String extension;

    private String[] mimeType;

    public FileType() {
    }

    public FileType(String extension, String[] mimeType) {
        this.extension = extension;
        this.mimeType = mimeType;
    }

    public static FileType getByExtension(String extension) {

        return FILE_TYPES.stream().filter(fileType -> fileType.extension.equals(extension)).findAny().orElse(null);
    }


    public String getExtension() {
        return extension;
    }

    public void setExtension(String extension) {
        this.extension = extension;
    }

    public String[] getMimeType() {
        return mimeType;
    }

    public void setMimeType(String[] mimeType) {
        this.mimeType = mimeType;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        FileType fileType = (FileType) o;
        return extension.equals(fileType.extension);
    }

    @Override
    public int hashCode() {
        return Objects.hash(extension);
    }
}
