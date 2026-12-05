package com.game.janggi;

public enum Group {
  Han(1),
  Cho(2);

  public final int code;

  private Group(int code) {
    this.code = code;
  }
  
  public Group enemy(){
    return (this == Han)? Cho: Han;
  }
}
