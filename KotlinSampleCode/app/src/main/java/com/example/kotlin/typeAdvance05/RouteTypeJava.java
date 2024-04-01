package com.example.kotlin.typeAdvance05;

import androidx.annotation.IntDef;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/**
 * Created by liule on 1/24/24.
 * ----1/24/24-------liule----xxxxxxxxx--
 */
@IntDef({RouteTypeSub.BUSY, RouteTypeSub.WALK, RouteTypeSub.CAR})
@Retention(RetentionPolicy.SOURCE)
public @interface RouteTypeJava {
}

