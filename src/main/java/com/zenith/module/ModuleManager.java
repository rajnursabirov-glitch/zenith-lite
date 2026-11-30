package com.zenith.module;

import com.zenith.module.impl.*;
import java.util.ArrayList;
import java.util.List;

public class ModuleManager {
    private final List<Module> modules = new ArrayList<>();

    public void init() {
        modules.add(new Fly());
        modules.add(new Speed());
        modules.add(new KillAura());
        modules.add(new XRay());
        modules.add(new ESP());
        modules.add(new Fullbright());
        modules.add(new NoFall());
        modules.add(new Sprint());
        modules.add(new AutoTotem());
    }

    public void onTick() {
        for (Module m : modules) if (m.isEnabled()) m.onTick();
    }

    public <T extends Module> T get(Class<T> clazz) {
        for (Module m : modules) if (clazz.isInstance(m)) return clazz.cast(m);
        return null;
    }

    public List<Module> getModules() { return modules; }
}
