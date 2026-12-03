package org.ifinalframework.plugins.tasks;

import com.intellij.openapi.Disposable
import com.intellij.openapi.components.service
import com.intellij.openapi.project.Project
import com.intellij.tasks.LocalTask
import com.intellij.tasks.TaskListenerAdapter
import git4idea.branch.GitBrancher
import git4idea.repo.GitRepositoryManager
import org.ifinalframework.plugins.aio.service.NotificationService


/**
 * TaskDeletedListener
 *
 * @author iimik
 * @since 0.0.25
 **/
class TaskDeletedListener(val project: Project) : TaskListenerAdapter(), Disposable {
    override fun taskRemoved(task: LocalTask) {

        val branches = task.branches
        if (branches.isEmpty()) return

        val repoManager =
            GitRepositoryManager.getInstance(project)

        val repositories = repoManager.repositories

        val deletedBranches = ArrayList<String>()

        branches
            .filter { !it.original }
            .forEach { branch ->

                deletedBranches.add(branch.name)

                GitBrancher.getInstance(project)
                    .deleteBranch(
                        branch.name,
                        repositories
                    )
            }


        val sb = StringBuilder()
        sb.append("task removed: $task\n")

        deletedBranches.forEach { sb.append(it).append("\n") }

        service<NotificationService>().info(sb.toString())

    }

    override fun dispose() {
    }
}