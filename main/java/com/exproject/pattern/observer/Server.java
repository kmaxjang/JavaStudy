package com.exproject.pattern.observer;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Server {

  private List<Observer> playerlist = new ArrayList<Observer>();

  public void add(Observer ob) {
    System.out.println("등록");
    playerlist.add(ob);
  }

  public void remove(Observer ob) {
    playerlist.remove(ob);
  }

  private void update() {
    PlayData playdata = new PlayData() {

      @Override
      public String getLastMove() {
        return null;
      }

      @Override
      public int getCount() {
        return 0;
      }

      @Override
      public boolean isTurn() {
        return false;
      }

      @Override
      public Iterator<String> getMoveList() {
        return null;
      }

      @Override
      public Iterator<String> getNowPath() {
        return null;
      }

      @Override
      public String isGameOver() {

        return null;
      }
    };

    for (Observer ob : playerlist) {
      ob.update(playdata);
    }
  }
}
