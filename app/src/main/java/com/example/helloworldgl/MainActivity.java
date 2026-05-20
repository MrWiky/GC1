package com.example.helloworldgl;

import android.app.Activity;
import android.opengl.GLSurfaceView;
import android.os.Bundle;

public class MainActivity extends Activity {

    private GLSurfaceView glView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        glView = new GLSurfaceView(this);
        glView.setEGLContextClientVersion(1); // OpenGL ES 1.x
        glView.setRenderer(new HelloWorldRenderer());

        setContentView(glView);
    }
}