package com.bytezone.dm3270.utilities;

public class CharsetHelper {

  private static Charset currentCharset = Charset.CP1047;

  public static String getCharset() {
    return currentCharset.name();
  }

  public static void setCharset(Charset charset) {
    currentCharset = charset;
  }
}
