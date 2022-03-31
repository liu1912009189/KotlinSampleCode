package com.example.kotlin;

import java.util.ArrayList;

/**
 * Created by liule on 2020/11/13.
 * ----2020/11/13-------liule----xxxxxxxxx--
 */
public class EventManger {
    private ArrayList<EventLister>eventListers = new ArrayList<>();
   public interface EventLister{
        void onEvent(int e);
    }
    public void addEventListener(EventLister l){
        eventListers.add(l);
    }

    public void addStateListener(StateManager.StateChangedListener l){}

    public void removeEventListner(EventLister l){
        eventListers.remove(l);
    }

    public int getCount(){
        return eventListers.size();
    }
}
