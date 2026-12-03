package org.ifinalframework.plugins.tasks;

import com.intellij.openapi.project.Project
import com.intellij.openapi.startup.ProjectActivity
import com.intellij.tasks.TaskManager


/**
 * TaskDeleteProjectActivity
 *
 * @author iimik
 * @since 0.0.25
 **/
class TaskDeleteProjectActivity: ProjectActivity {
    override suspend fun execute(project: Project) {
        val listener = TaskDeletedListener(project)
        TaskManager.getManager(project)
            .addTaskListener(listener, listener)
    }
}