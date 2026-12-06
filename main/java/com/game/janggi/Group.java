package com.game.janggi;

public enum Group {
  Han(10,1.5f),
  Cho(20, 0);

  public final int code;
  public final float score;

  private Group(int code, float score) {
    this.code = code;
    this.score = score;
  }
  
  public Group enemy(){
    return (this == Han)? Cho: Han;
  }
}
