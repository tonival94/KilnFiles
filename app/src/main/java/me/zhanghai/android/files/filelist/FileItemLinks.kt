/*
 * Copyright (c) 2026 Kiln Files contributors
 * All Rights Reserved.
 */

package me.zhanghai.android.files.filelist

import java8.nio.file.Path
import me.zhanghai.android.files.file.FileItem

/**
 * The directory that contains the target of this file if it is a working symbolic link, or `null`
 * otherwise.
 */
val FileItem.symbolicLinkTargetParent: Path?
    get() {
        if (!attributesNoFollowLinks.isSymbolicLink || isSymbolicLinkBroken) {
            return null
        }
        val target = symbolicLinkTarget ?: return null
        return try {
            path.resolveSibling(target).normalize().parent
        } catch (e: Exception) {
            null
        }
    }
