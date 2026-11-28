package com.game.janggi.ex.ex1;

import com.game.janggi.ex.interfacemod.Board;
import com.game.janggi.ex.interfacemod.Piece;
import com.game.janggi.ex.interfacemod.Type;
import com.game.janggi.ex.util.Point;

public class Board implements Board {
  // 한 궁좌표
  // 초 궁좌표 y=+7
  public final Point[] castle = {
    Point.in(3, 0), // RIGHTDOWN
    Point.in(5, 0), // LEFTDOWN
    Point.in(5, 2), // LEFTUP
    Point.in(3, 2), // RIGHTUP
    Point.in(4, 1) // CENTER
  };

  private int[] defaultpieceset = {
    2700, 2330, 2350, 2780, //
    2612, 2141, 2672, //
    2203, 2223, 2243, 2263, 2283, //
    1206, 1226, 1246, 1266, 1286, //
    1617, 1148, 1677, //
    1709, 1339, 1359, 1789
  };
  
  private enum SagPlan{
    MSMS(MA,SAG,MA,SAG),
    MSSM(MA,SAG,SAG,MA),
    SMMS(SAG,MA,MA,SAG),
    SMSM(SAG,MA,SAG,MA);
    
    private int[] plan ={ 1010, 1020, 1060,1070};
    
    private SagPlan(Type.. type){
    int i=0;
      for(Type ms: type){
        plan[i] += ms.code*100;
        i++;
      }
    }
    
    public int[] getPlan(Group group){
    int[] tmp = new int[plan.length];
    for(int i=0; i< plan.length; i++){
      tmp[i] = plan[i]+(group == Group.HAN) 1009: 0;
    }
    return tmp; 
    }
  }

  public Board() {}
    
}
