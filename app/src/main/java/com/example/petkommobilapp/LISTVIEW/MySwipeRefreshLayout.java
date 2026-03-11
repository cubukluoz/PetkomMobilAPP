package com.example.petkommobilapp.LISTVIEW;

import android.content.Context;
import android.util.AttributeSet;

import androidx.annotation.NonNull;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

public class MySwipeRefreshLayout extends SwipeRefreshLayout {
    public MySwipeRefreshLayout(Context context) {
        super(context);
    }

    public MySwipeRefreshLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override
    public boolean canChildScrollUp() {
        // Customize how child views should be able to scroll up
        return super.canChildScrollUp();
    }
}
