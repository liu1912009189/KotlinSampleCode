package com.example.kotlin.highOrderFun04;

import java.util.ArrayList;

/**
 * Created by liule on 2020/11/13.
 * ----2020/11/13-------liule----xxxxxxxxx--
 */


public class   EventManger {
    private ArrayList<EventLister>eventListers = new ArrayList<>();
   public interface EventLister{
        void onEvent(int e);
    }
    public void addEventListener(EventLister l){
        System.out.println(l);
        eventListers.add(l);
    }

    public void addStateListener(StateManager.StateChangedListener l){}

    public void removeEventListner(EventLister l){
        System.out.println(l);
        eventListers.remove(l);
    }

    public int getCount(){
        return eventListers.size();
    }

    public void clear(){
        eventListers.clear();
    }
    public void s(AbsClass s){
       s.test();
    }
}
