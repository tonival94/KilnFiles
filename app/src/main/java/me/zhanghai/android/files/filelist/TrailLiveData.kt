/*
 * Copyright (c) 2018 Hai Zhang <dreaming.in.code.zh@gmail.com>
 * All Rights Reserved.
 */

package me.zhanghai.android.files.filelist

import android.os.Parcelable
import androidx.lifecycle.LiveData
import java8.nio.file.Path
import me.zhanghai.android.files.settings.Settings
import me.zhanghai.android.files.util.valueCompat

class TrailLiveData : LiveData<TrailData>() {
    fun navigateTo(lastState: Parcelable, path: Path) {
        val oldTrailData = value
        if (oldTrailData == null) {
            resetTo(path)
            return
        }
        value = oldTrailData.navigateTo(lastState, path).keepOrDropLeftFolders()
    }

    fun resetTo(path: Path) {
        value = TrailData.of(path)
    }

    fun navigateUp(): Boolean {
        val oldTrailData = value ?: return false
        val trailData = oldTrailData.navigateUp() ?: return false
        value = trailData.keepOrDropLeftFolders()
        return true
    }

    private fun TrailData.keepOrDropLeftFolders(): TrailData =
        if (Settings.FILE_LIST_BREADCRUMB_KEEP_LEFT_FOLDERS.valueCompat) {
            this
        } else {
            withoutFoldersAfterCurrent()
        }

    fun reload() {
        value = value
    }
}
