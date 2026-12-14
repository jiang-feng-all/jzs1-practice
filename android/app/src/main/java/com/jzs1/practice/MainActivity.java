package com.jzs1.practice;

import android.os.Bundle;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
    @Override
    public void onBackPressed() {
        // 优先让网页处理返回（切回上一题）；网页不处理时才退出
        runOnUiThread(() -> {
            if (getBridge() != null && getBridge().getWebView() != null) {
                getBridge().getWebView().evaluateJavascript(
                    "(function(){try{return typeof window.onAndroidBack==='function'?window.onAndroidBack():false}catch(e){return false}})()",
                    handled -> {
                        if (!Boolean.parseBoolean(String.valueOf(handled))) {
                            MainActivity.super.onBackPressed();
                        }
                    });
            } else {
                MainActivity.super.onBackPressed();
            }
        });
    }
}
