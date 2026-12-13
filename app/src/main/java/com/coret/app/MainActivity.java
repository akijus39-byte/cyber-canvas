package com.coret.app;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class MainActivity extends Activity {
  private WebView wv;
  private ValueCallback<Uri[]> fileCb;
  private static final int FILE_REQ = 1001;

  @Override
  protected void onCreate(Bundle s) {
    super.onCreate(s);
    wv = new WebView(this);
    WebSettings st = wv.getSettings();
    st.setJavaScriptEnabled(true);
    st.setDomStorageEnabled(true);
    st.setAllowFileAccess(true);
    st.setAllowContentAccess(true);
    st.setLoadWithOverviewMode(true);
    st.setUseWideViewPort(true);
    st.setBuiltInZoomControls(false);
    st.setDisplayZoomControls(false);
    wv.setWebViewClient(new WebViewClient());
    wv.setWebChromeClient(new WebChromeClient() {
      @Override
      public boolean onShowFileChooser(WebView view, ValueCallback<Uri[]> cb, FileChooserParams params) {
        if (fileCb != null) fileCb.onReceiveValue(null);
        fileCb = cb;
        Intent i = new Intent(Intent.ACTION_GET_CONTENT);
        i.addCategory(Intent.CATEGORY_OPENABLE);
        i.setType("image/*");
        try { startActivityForResult(Intent.createChooser(i, "Pilih gambar"), FILE_REQ); }
        catch (Exception e) { fileCb = null; return false; }
        return true;
      }
    });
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
  protected void onActivityResult(int req, int res, Intent data) {
    super.onActivityResult(req, res, data);
    if (req == FILE_REQ && fileCb != null) {
      Uri[] uris = null;
      if (res == Activity.RESULT_OK && data != null && data.getData() != null) {
        uris = new Uri[]{ data.getData() };
      }
      fileCb.onReceiveValue(uris);
      fileCb = null;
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
