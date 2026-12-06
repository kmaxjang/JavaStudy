package com.game.janggi.ex.mod;

import com.game.janggi.Group;
import com.game.janggi.Type;

// 장기말 정의 인터페이스

public interface Piece {

  public Group group();

  public Type type();

  public int code();
}
