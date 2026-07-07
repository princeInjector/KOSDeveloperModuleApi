package com.kos.engine.module;

import android.app.Activity;
import android.app.Application;

public interface KosDeveloperModule {
    void onLoad(ModuleContext context);

    default void beforeApplicationOnCreate(ModuleContext context) {
    }

    default void afterApplicationOnCreate(ModuleContext context, Application app) {
    }

    default void onActivityCreated(ModuleContext context, Activity activity) {
    }
}
