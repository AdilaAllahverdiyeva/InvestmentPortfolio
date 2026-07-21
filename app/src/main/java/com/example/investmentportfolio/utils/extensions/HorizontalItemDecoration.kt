package com.example.investmentportfolio.utils.extensions

import android.graphics.Rect
import android.view.View
import androidx.recyclerview.widget.RecyclerView

class HorizontalItemDecoration(
    private val startEnd: Int,
    private val space: Int
) : RecyclerView.ItemDecoration() {

    override fun getItemOffsets(
        outRect: Rect,
        view: View,
        parent: RecyclerView,
        state: RecyclerView.State
    ) {
        val position = parent.getChildAdapterPosition(view)
        val last = state.itemCount - 1

        when (position) {
            0 -> {
                outRect.left = startEnd
                outRect.right = space / 2
            }
            last -> {
                outRect.left = space / 2
                outRect.right = startEnd
            }
            else -> {
                outRect.left = space / 2
                outRect.right = space / 2
            }
        }
    }
}