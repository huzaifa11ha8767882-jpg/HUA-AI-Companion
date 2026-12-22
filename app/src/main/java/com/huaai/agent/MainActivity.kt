package com.huaai.agent

import android.app.Activity
import android.app.AlertDialog
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {

    private lateinit var statusText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        createDashboard()
    }

    private fun createDashboard() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(28, 40, 28, 28)
            setBackgroundColor(Color.rgb(10, 16, 32))
        }

        val heading = TextView(this).apply {
            text = "HUA AI AGENT"
            textSize = 28f
            setTextColor(Color.rgb(66, 234, 255))
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "Your personal AI assistant"
            textSize = 15f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }

        statusText = TextView(this).apply {
            text = "Agent Status: Ready"
            textSize = 17f
            setTextColor(Color.GREEN)
            gravity = Gravity.CENTER
            setPadding(0, 35, 0, 30)
        }

        val approvalButton = Button(this).apply {
            text = "TEST TASK APPROVAL"
            setOnClickListener {
                requestTaskApproval(
                    "This is a demonstration task. No phone action will be performed."
                )
            }
        }

        val securityInfo = TextView(this).apply {
            text = """
                SECURITY RULES

                • Approval required before every new task.
                • No PIN or password access.
                • No fingerprint data access.
                • Banking and financial apps blocked.
                • No action without your permission.
            """.trimIndent()
            textSize = 15f
            setTextColor(Color.WHITE)
            setPadding(8, 35, 8, 20)
        }

        root.addView(heading)
        root.addView(subtitle)
        root.addView(statusText)
        root.addView(approvalButton)
        root.addView(securityInfo)

        setContentView(root)
    }

    private fun requestTaskApproval(taskDescription: String) {
        AlertDialog.Builder(this)
            .setTitle("HUA AI Permission Request")
            .setMessage("$taskDescription\n\nDo you approve this task?")
            .setPositiveButton("APPROVE") { _, _ ->
                statusText.text = "Demo approved. No action performed."
                Toast.makeText(
                    this,
                    "Approval demonstration successful",
                    Toast.LENGTH_SHORT
                ).show()
            }
            .setNegativeButton("DENY") { dialog, _ ->
                dialog.dismiss()
                statusText.text = "Task denied."
            }
            .setCancelable(false)
            .show()
    }
}
