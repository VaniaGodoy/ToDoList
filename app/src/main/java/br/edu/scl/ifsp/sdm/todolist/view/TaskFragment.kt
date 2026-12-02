
package br.edu.scl.ifsp.sdm.todolist.view

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.fragment.app.setFragmentResult
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import br.edu.scl.ifsp.sdm.todolist.R
import br.edu.scl.ifsp.sdm.todolist.databinding.FragmentTaskBinding
import br.edu.scl.ifsp.sdm.todolist.model.entity.Task
import br.edu.scl.ifsp.sdm.todolist.model.entity.Task.Companion.TASK_DONE_FALSE
import br.edu.scl.ifsp.sdm.todolist.model.entity.Task.Companion.TASK_DONE_TRUE
import br.edu.scl.ifsp.sdm.todolist.view.MainFragment.Companion.EXTRA_TASK
import br.edu.scl.ifsp.sdm.todolist.view.MainFragment.Companion.TASK_FRAGMENT_REQUEST_KEY

class TaskFragment : Fragment() {

    private lateinit var ftb: FragmentTaskBinding

    private val navigationArgs: TaskFragmentArgs by navArgs()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        (activity as? AppCompatActivity)?.supportActionBar?.subtitle =
            getString(R.string.task_details)

        ftb = FragmentTaskBinding.inflate(inflater, container, false)

        val receivedTask = navigationArgs.task
        val editTask = navigationArgs.editTask

        ftb.run {

            receivedTask?.also { task ->
                nameEt.setText(task.name)
                doneCb.isChecked = task.done == TASK_DONE_TRUE
            }

            val fieldsEnabled = receivedTask == null || editTask

            nameEt.isEnabled = fieldsEnabled
            doneCb.isEnabled = fieldsEnabled

            saveBt.visibility =
                if (fieldsEnabled) View.VISIBLE else View.GONE

            saveBt.setOnClickListener {

                setFragmentResult(
                    TASK_FRAGMENT_REQUEST_KEY,
                    Bundle().apply {
                        putParcelable(
                            EXTRA_TASK,
                            Task(
                                receivedTask?.time
                                    ?: System.currentTimeMillis(),
                                nameEt.text.toString(),
                                if (doneCb.isChecked)
                                    TASK_DONE_TRUE
                                else
                                    TASK_DONE_FALSE
                            )
                        )
                    }
                )

                findNavController().navigateUp()
            }
        }

        return ftb.root
    }
}
