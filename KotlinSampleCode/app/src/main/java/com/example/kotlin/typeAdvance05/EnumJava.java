package com.example.kotlin.typeAdvance05;

import java.util.concurrent.Callable;

/**
 * Created by liule on 1/23/24.
 * ----1/23/24-------liule----xxxxxxxxx--
 */
public enum EnumJava implements Runnable, Callable {
    IDEL(0),BUZY(1){
        @Override
        public void run() {
            super.run();
        }
    };
    int s;
    int y;
   private EnumJava(int s){
        this.s = s;
    }

    @Override
    public void run() {
        
    }

    @Override
    public Object call() throws Exception {
        return null;
    }
}

