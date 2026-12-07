package ltechnologies.onionphone.securefilemanager.extensions

import android.database.Cursor

fun Cursor.getStringValue(key: String): String {
    val idx = getColumnIndex(key)
    return if (idx < 0) "" else getString(idx)
}

fun Cursor.getIntValue(key: String) = run {
    val idx = getColumnIndex(key)
    if (idx < 0) 0 else getInt(idx)
}

fun Cursor.getLongValue(key: String) = run {
    val idx = getColumnIndex(key)
    if (idx < 0) 0L else getLong(idx)
}
