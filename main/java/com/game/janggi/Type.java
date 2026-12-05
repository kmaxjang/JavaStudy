package com.game.janggi;

public enum Type {
  King(1), //
  Jol(2), //
  Sa(3), //
  Sang(4), //
  Ma(5), //
  Po(6), //
  Cha(7);

  public final int code;

  private Type(int code) {
    this.code = code;
  }
  
}
