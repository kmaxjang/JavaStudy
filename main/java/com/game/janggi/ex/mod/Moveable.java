package com.game.janggi.ex.mod;

import java.util.Iterator;
import com.game.janggi.ex.util.Point;

public interface Moveable {

  public Iterator<MoveChose> moveable(Point nowpoint, Piece piece, Board board);
}
