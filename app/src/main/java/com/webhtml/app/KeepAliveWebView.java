package com.webhtml.app;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.webkit.WebView;

public class KeepAliveWebView extends WebView {

    private boolean backgroundActive = false;

    public KeepAliveWebView(Context context) {
        super(context);
    }

    public KeepAliveWebView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public KeepAliveWebView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    public void setBackgroundActive(boolean active) {
        this.backgroundActive = active;
        if (!active) {
            super.onWindowVisibilityChanged(getVisibility());
        }
    }

    @Override
    protected void onWindowVisibilityChanged(int visibility) {
        if (backgroundActive) {
            super.onWindowVisibilityChanged(View.VISIBLE);
        } else {
            super.onWindowVisibilityChanged(visibility);
        }
    }

    @Override
    public boolean isShown() {
        if (backgroundActive) {
            return true;
        }
        return super.isShown();
    }
}
