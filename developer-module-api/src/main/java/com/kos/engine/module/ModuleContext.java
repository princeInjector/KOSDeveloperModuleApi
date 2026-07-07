package com.kos.engine.module;

import android.content.Context;
import android.os.Bundle;

public class ModuleContext {
    private final String targetPackage;
    private final String targetProcess;
    private final int userId;
    private final Context targetContext;
    private final ClassLoader targetClassLoader;
    private final ClassLoader moduleClassLoader;
    private final String modulePackage;
    private final String moduleSourcePath;
    private final String moduleNativeLibraryPath;
    private final Bundle metadata;

    public ModuleContext(
            String targetPackage,
            String targetProcess,
            int userId,
            Context targetContext,
            ClassLoader targetClassLoader,
            ClassLoader moduleClassLoader,
            String modulePackage,
            String moduleSourcePath,
            String moduleNativeLibraryPath,
            Bundle metadata) {
        this.targetPackage = targetPackage;
        this.targetProcess = targetProcess;
        this.userId = userId;
        this.targetContext = targetContext;
        this.targetClassLoader = targetClassLoader;
        this.moduleClassLoader = moduleClassLoader;
        this.modulePackage = modulePackage;
        this.moduleSourcePath = moduleSourcePath;
        this.moduleNativeLibraryPath = moduleNativeLibraryPath;
        this.metadata = metadata == null ? new Bundle() : new Bundle(metadata);
    }

    public String getTargetPackage() {
        return targetPackage;
    }

    public String getTargetProcess() {
        return targetProcess;
    }

    public int getUserId() {
        return userId;
    }

    public Context getTargetContext() {
        return targetContext;
    }

    public ClassLoader getTargetClassLoader() {
        return targetClassLoader;
    }

    public ClassLoader getModuleClassLoader() {
        return moduleClassLoader;
    }

    public String getModulePackage() {
        return modulePackage;
    }

    public String getModuleSourcePath() {
        return moduleSourcePath;
    }

    public String getModuleNativeLibraryPath() {
        return moduleNativeLibraryPath;
    }

    public Bundle getMetadata() {
        return new Bundle(metadata);
    }
}
