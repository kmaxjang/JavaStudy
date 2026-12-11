package com.game.janggi.ex3.game.util;

import com.game.janggi.ex.util.Point;

public interface Piecebuild {

  // 방향 기본
  int LIFT = -1, UP = -1;
  int RIGHT = 1, DOWN = 1;

  // 방향 (12시 0)
  Point leftup = Point.in(LIFT, UP), //
      up = Point.in(0, UP), //
      rightup = Point.in(RIGHT, UP), //
      left = Point.in(LIFT, 0), //
      right = Point.in(RIGHT, 0), //
      leftdown = Point.in(LIFT, DOWN), //
      down = Point.in(0, DOWN), //
      rightdown = Point.in(RIGHT, DOWN);

  // 방향모음
  Point[] way = {up, right, down, left};
  Point[] way_diagonal = {rightup, rightdown, leftdown, leftup};
  Point[] way_all = {up, rightup, right, rightdown, down, leftdown, left, leftup};

  // 궁좌표 (초 0~ 한 4~)
  Point[] palace_point = {Point.in(4, 0), Point.in(5, 1), Point.in(4, 2), Point.in(3, 1),
      Point.in(4, 6), Point.in(5, 7), Point.in(4, 8), Point.in(3, 7)};
  Point[] palace_edge_point = {Point.in(5, 0), Point.in(5, 2), Point.in(3, 2), Point.in(3, 0),
      Point.in(5, 6), Point.in(5, 8), Point.in(3, 8), Point.in(3, 6)};
  Point[] palace_center_point = {Point.in(4, 1), Point.in(4, 7)};

}
