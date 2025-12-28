package com.example.mahincalling.ui.history

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.database.Cursor
import android.provider.CallLog
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CallMade
import androidx.compose.material.icons.filled.CallMissed
import androidx.compose.material.icons.filled.CallReceived
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.mahincalling.ui.history.model.CallLog as CallLogEntry
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun HistoryScreen() {
    val context = LocalContext.current
    var callLogs by remember { mutableStateOf(emptyList<CallLogEntry>()) }

    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted: Boolean ->
        if (isGranted) {
            callLogs = getCallLogs(context)
        } else {
            // Permission Denied
        }
    }

    LaunchedEffect(Unit) {
        when (PackageManager.PERMISSION_GRANTED) {
            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.READ_CALL_LOG
            ) -> {
                callLogs = getCallLogs(context)
            }
            else -> {
                launcher.launch(Manifest.permission.READ_CALL_LOG)
            }
        }
    }

    LazyColumn {
        items(callLogs) { callLog ->
            CallLogItem(callLog = callLog)
        }
    }
}

@Composable
fun CallLogItem(callLog: CallLogEntry) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = callLog.number)
                Text(text = callLog.date)
                Text(text = "${callLog.duration}s")
            }
            Icon(
                imageVector = when (callLog.type) {
                    "Outgoing" -> Icons.Filled.CallMade
                    "Incoming" -> Icons.Filled.CallReceived
                    else -> Icons.Filled.CallMissed
                },
                contentDescription = callLog.type
            )
        }
    }
}

private fun getCallLogs(context: Context): List<CallLogEntry> {
    val callLogs = mutableListOf<CallLogEntry>()
    val contentResolver = context.contentResolver
    val cursor: Cursor? = contentResolver.query(
        CallLog.Calls.CONTENT_URI,
        null,
        null,
        null,
        CallLog.Calls.DATE + " DESC"
    )

    cursor?.use {
        val numberIndex = it.getColumnIndex(CallLog.Calls.NUMBER)
        val dateIndex = it.getColumnIndex(CallLog.Calls.DATE)
        val typeIndex = it.getColumnIndex(CallLog.Calls.TYPE)
        val durationIndex = it.getColumnIndex(CallLog.Calls.DURATION)

        while (it.moveToNext()) {
            val number = it.getString(numberIndex)
            val dateMillis = it.getLong(dateIndex)
            val type = when (it.getInt(typeIndex)) {
                CallLog.Calls.OUTGOING_TYPE -> "Outgoing"
                CallLog.Calls.INCOMING_TYPE -> "Incoming"
                CallLog.Calls.MISSED_TYPE -> "Missed"
                else -> "Unknown"
            }
            val duration = it.getString(durationIndex)
            val sdf = SimpleDateFormat("dd/MM/yyyy HH:mm:ss", Locale.getDefault())
            val date = sdf.format(Date(dateMillis))

            callLogs.add(CallLogEntry(number, date, type, duration))
        }
    }
    return callLogs
}