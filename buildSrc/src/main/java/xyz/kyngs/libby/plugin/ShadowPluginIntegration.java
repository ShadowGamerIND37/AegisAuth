/*
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */

package xyz.kyngs.libby.plugin;

import org.gradle.api.Project;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/**
 * Extracts the relocations configured on the shadowJar task.
 * <p>
 * This is done reflectively through the class loader of the task itself, because this plugin
 * lives in buildSrc, whose class loader is a parent of the build script class loader and
 * therefore cannot see the classes of the shadow plugin applied to the project.
 */
public class ShadowPluginIntegration {
    protected static List<LibbyTask.Relocation> extractShadowJarRelocations(Project project) {
        var task = project.getTasks().findByName("shadowJar");
        if (task == null) return null;

        try {
            var taskClass = task.getClass();
            var loader = taskClass.getClassLoader();
            var name = taskClass.getName();
            var tasksIndex = name.lastIndexOf(".tasks.");
            if (tasksIndex < 0) throw new RuntimeException("Unexpected shadowJar task class: " + name);
            var base = name.substring(0, tasksIndex);
            var simpleRelocatorClass = loader.loadClass(base + ".relocation.SimpleRelocator");

            Method getRelocators = taskClass.getMethod("getRelocators");
            @SuppressWarnings("unchecked")
            var relocators = (List<Object>) getRelocators.invoke(task);

            var relocations = new ArrayList<LibbyTask.Relocation>();

            for (Object relocator : relocators) {
                if (simpleRelocatorClass.isInstance(relocator)) {
                    String pattern = (String) simpleRelocatorClass.getMethod("getPattern").invoke(relocator);
                    String shaded = (String) simpleRelocatorClass.getMethod("getShadedPattern").invoke(relocator);
                    relocations.add(new LibbyTask.Relocation(pattern, shaded));
                }
            }

            return relocations;
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException("Failed to extract the relocations of the shadowJar task", e);
        }
    }
}
