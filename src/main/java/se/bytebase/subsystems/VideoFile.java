package se.bytebase.subsystems;

public class VideoFile {
  private String filename;
  private String codecType;

  public VideoFile(String filename) {
    this.filename = filename;
    this.codecType = filename.substring(filename.indexOf(".") + 1);
  }

  public String getFilename() {
    return filename;
  }

  public String getCodecType() {
    return codecType;
  }
}
