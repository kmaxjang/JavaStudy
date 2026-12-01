package com.game.janggi.ex.mod;

import java.util.Iterator;

public interface PieceMove {

  public Iterator<MoveChose> moveable(Board board);
}
