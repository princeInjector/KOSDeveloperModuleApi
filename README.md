# KOS Developer Module API

Public compile-time API for KOS Developer Space modules.

This repository contains only the small API surface module authors need:

- `com.kos.engine.module.KosDeveloperModule`
- `com.kos.engine.module.ModuleContext`

It does not contain Bcore or private KOS engine source.

## Install

Add the public Maven repository:

```kotlin
dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
        maven("https://raw.githubusercontent.com/princeInjector/KOSDeveloperModuleApi/main/maven")
    }
}
```

Add the API dependency as `compileOnly`:

```kotlin
dependencies {
    compileOnly("com.kos:developer-module-api:1.0")
}
```

Keep this as `compileOnly`. KOS provides the API classes inside Developer Space at runtime; module APKs only need the public signatures at compile time.

## Minimal Module

```java
package com.example.module;

import android.app.Application;
import android.util.Log;

import com.kos.engine.module.KosDeveloperModule;
import com.kos.engine.module.ModuleContext;

public class ExampleModule implements KosDeveloperModule {
    private static final String TAG = "ExampleModule";

    @Override
    public void onLoad(ModuleContext context) {
        Log.i(TAG, "Loaded for " + context.getTargetPackage());
    }

    @Override
    public void afterApplicationOnCreate(ModuleContext context, Application app) {
        Log.i(TAG, "Application ready: " + app.getClass().getName());
    }
}
```

## Manifest Metadata

```xml
<meta-data android:name="com.kos.module" android:value="true" />
<meta-data android:name="com.kos.module.api" android:value="1" />
<meta-data android:name="com.kos.module.entry" android:value="com.example.module.ExampleModule" />
<meta-data android:name="com.kos.module.targets" android:value="com.target.app" />
<meta-data android:name="com.kos.module.loadPhase" android:value="after_app_create" />
```

## Publish

This repository publishes a static Maven repository into `maven/`.

```powershell
.\gradlew.bat :developer-module-api:publishReleasePublicationToPublicRepoRepository
```

After committing and pushing the generated `maven/` directory, consumers can resolve:

```kotlin
compileOnly("com.kos:developer-module-api:1.0")
```
