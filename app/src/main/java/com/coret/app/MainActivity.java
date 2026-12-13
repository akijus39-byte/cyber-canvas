package com.coret.app;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class MainActivity extends Activity {
  private WebView wv;

  @Override
  protected void onCreate(Bundle s) {
    super.onCreate(s);
    wv = new WebView(this);
    WebSettings st = wv.getSettings();
    st.setJavaScriptEnabled(true);
    st.setDomStorageEnabled(true);
    st.setAllowFileAccess(true);
    st.setLoadWithOverviewMode(true);
    st.setUseWideViewPort(true);
    st.setBuiltInZoomControls(false);
    st.setDisplayZoomControls(false);
    wv.setWebViewClient(new WebViewClient());
    wv.setOnLongClickListener(v -> true);
    wv.setLongClickable(false);
    setContentView(wv);
    hideNav();
    if (s != null) {
      wv.restoreState(s);
    } else {
      wv.loadUrl("file:///android_asset/www/index.html");
    }
  }

  @Override
  public void onWindowFocusChanged(boolean hasFocus) {
    super.onWindowFocusChanged(hasFocus);
    if (hasFocus) hideNav();
  }

  private void hideNav() {
    View d = getWindow().getDecorView();
    d.setSystemUiVisibility(
      View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
      | View.SYSTEM_UI_FLAG_FULLSCREEN
      | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
      | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
      | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
      | View.SYSTEM_UI_FLAG_LAYOUT_STABLE);
  }

  @Override
  protected void onSaveInstanceState(Bundle out) {
    super.onSaveInstanceState(out);
    if (wv != null) wv.saveState(out);
  }

  @Override
  public void onBackPressed() {
    if (wv != null && wv.canGoBack()) wv.goBack();
    else super.onBackPressed();
  }
}
