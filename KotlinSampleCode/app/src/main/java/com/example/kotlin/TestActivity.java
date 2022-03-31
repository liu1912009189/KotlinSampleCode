package com.example.kotlin;

import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;

import com.example.kotlin.classAndInterface.Person5;
import com.example.kotlin.classAndInterface.Person6;
import com.example.kotlin.typeAdvance.Book;
import com.example.kotlin.typeAdvance.Person8;
import com.example.kotlin.typeAdvance.Singleton;
import com.example.mylibrary.ApiJava;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by liule on 2020/9/10.
 * ----2020/9/10-------liule----xxxxxxxxx--
 */
public class TestActivity extends AppCompatActivity {

    @RequiresApi(api = Build.VERSION_CODES.R)
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
         long a = 3;
         double b = 3.0;
         double c = a + b;
        Person5 person5 = new Person5();

        Person6 person6 = new Person6();
        String gentle = person6.getGentle();
        Log.e(this.getClass().getSimpleName(), gentle);

        int[] d = new int[5];
        for (int element : d) {
            System.out.println(element);
        }
        if("ff"== "s");
        TextView e = new TextView(this);
//        e.setOnClickListener((v)->{
//
//        });
        //java sam
        View.OnTouchListener onTouchListener = (v, s) -> {
            return super.onTouchEvent(s);
        };

        e.setOnTouchListener(onTouchListener);
        //java
        ArrayList<Integer> integers = new ArrayList<>(List.of(1,2,3,4));
        integers.forEach((es)->{
            System.out.println(es);
        });
         integers.stream().filter((es) -> es % 2 == 0);

         Runnable runnable = new Runnable() {
             @Override
             public void run() {

             }
         };


         //java接口 java方法
        EventManger eventManger = new EventManger();
        EventManger.EventLister eventLister = (s) -> {
        };
        eventManger.addEventListener(eventLister);
        //java接口 kotlin方法
        StateManager stateManager = new StateManager();
        stateManager.addEventListener(eventLister);
        //kotlin接口 java方法
        StateManager.StateChangedListener listener = (l)->{};
        eventManger.addStateListener(listener);
        //kotlin接口 kotlin方法
        stateManager.addChangeListener(listener);
        //kotlin构造重载
        Person8 p = new Person8(18, "liule");

        //java中访问internal
        ApiJava apiJava = new ApiJava();
        apiJava.a();

//        CoreApiWrapperKotlin apiKotlin = new CoreApiWrapperKotlin();
//        apiKotlin.%abd();

        //Java中访问kotlin中的单例
        Singleton.getX();
        Singleton.INSTANCE.y();
       System.out.println(Singleton.z);
//        Config.Inner inner = new Config.Inner();
        //data class
        Book book = new Book(1L,"lule","");
        book.component1();
        //enum
        StateJava stateJava = StateJava.Idle;
        System.out.println(stateJava.name());
    }

    enum StateJava{
        Idle,
        Busy
    }
}


