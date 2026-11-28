package com.game.janggi.ex.interfacemod;

import java.util.Iterator;

import com.game.janggi.ex.util.Point;
import com.game.janggi.ex.interfacemod.Piece;

public interface Board {

public Iterator<Point> getPiecePointList();

public Piece getPiece(Point);

}
